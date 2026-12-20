package com.petsalud.backendpetsalud.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.petsalud.backendpetsalud.dto.MascotaRequest;
import com.petsalud.backendpetsalud.entity.Mascota;
import com.petsalud.backendpetsalud.entity.Usuario;
import com.petsalud.backendpetsalud.repository.MascotaRepository;
import com.petsalud.backendpetsalud.repository.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
class MascotaServiceTest {
    @Mock
    private MascotaRepository mascotaRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private MascotaServiceImpl mascotaService;

    private Mascota mascota;
    private MascotaRequest mascotaRequest;
    private Usuario propietario;

    @BeforeEach
    void preparar() {
        mascotaRequest = new MascotaRequest("Pelusa", "Perro", "Pastor Alemán",
                LocalDate.of(2024, 5, 10), "Hembra");
        mascota = Mascota.builder().id(1L).nombre("Pelusa").build();
        propietario = new Usuario();
    }

    @Test
    void asignacionPropietario() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(propietario));
        when(mascotaRepository.save(any(Mascota.class))).thenAnswer(inv -> inv.getArgument(0));

        Mascota mascotaRegistrada = mascotaService.registrarMascota(mascotaRequest, 1L);

        ArgumentCaptor<Mascota> captor = ArgumentCaptor.forClass(Mascota.class);
        verify(mascotaRepository).save(captor.capture());
        Mascota guardada = captor.getValue();

        assertSame(propietario, mascotaRegistrada.getPropietario());
        assertEquals(mascotaRequest.nombre(), guardada.getNombre());
        assertEquals(mascotaRequest.especie(), guardada.getEspecie());
        assertEquals(mascotaRequest.raza(), guardada.getRaza());
        assertEquals(mascotaRequest.fechaNacimiento(), guardada.getFechaNacimiento());
        assertEquals(mascotaRequest.sexo(), guardada.getSexo());
    }

    @Test
    void consistenciaFichas() {
        when(mascotaRepository.findById(1L)).thenReturn(Optional.of(mascota));

        Mascota mascotaEncontrada = mascotaService.obtenerMascotaPorId(1L).orElseThrow();

        assertSame(mascota, mascotaEncontrada);
    }
}
