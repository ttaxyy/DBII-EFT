package com.petsalud.backendpetsalud.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.petsalud.backendpetsalud.dto.CitaRequest;
import com.petsalud.backendpetsalud.entity.Cita;
import com.petsalud.backendpetsalud.entity.Mascota;
import com.petsalud.backendpetsalud.entity.Usuario;
import com.petsalud.backendpetsalud.repository.CitaRepository;
import com.petsalud.backendpetsalud.repository.MascotaRepository;
import com.petsalud.backendpetsalud.repository.UsuarioRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CitaServiceTest {

    @Mock
    private MascotaRepository mascotaRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private CitaRepository citaRepository;

    @InjectMocks
    private CitaServiceImpl citaService;

    private Mascota mascota;
    private Usuario veterinario;
    private LocalDateTime fechaHora;
    private CitaRequest citaRequest;

    @BeforeEach
    void preparar() {
        mascota = new Mascota();
        veterinario = new Usuario();
        fechaHora = LocalDateTime.now();
        citaRequest = new CitaRequest(1L, 1L, fechaHora.minusDays(1), null);
    }

    @Test
    void agendarCitaTest() {
        //Arrange
        when(mascotaRepository.findById(1L)).thenReturn(Optional.of(mascota));
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(veterinario));
        when(citaRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        //Act
        Cita citaAgendada = citaService.agendarCita(citaRequest);
        //Assert
        assertEquals("Agendada", citaAgendada.getEstado());
    }

    @Test
    void actualizarEstadoCita() {
        when(citaRepository.findById(1L)).thenReturn(Optional.of(new Cita()));
        when(citaRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Cita citaActualizada = citaService.actualizarEstadoCita(1L, "Completada");

        assertEquals("Completada", citaActualizada.getEstado());
    }

    @Test
    void relacionUsuario() {
        when(mascotaRepository.findById(1L)).thenReturn(Optional.of(mascota));
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(veterinario));
        when(citaRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Cita citaAgendada = citaService.agendarCita(citaRequest);

        assertSame(mascota, citaAgendada.getMascota()); //Mascota con su propio propietario (usuario)
        assertSame(veterinario, citaAgendada.getVeterinario());
    }
}
