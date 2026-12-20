package com.petsalud.backendpetsalud.service;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.petsalud.backendpetsalud.dto.ExpedienteMedicoRequest;
import com.petsalud.backendpetsalud.entity.ExpedienteMedico;
import com.petsalud.backendpetsalud.entity.Mascota;
import com.petsalud.backendpetsalud.entity.Usuario;
import com.petsalud.backendpetsalud.repository.ExpedienteMedicoRepository;
import com.petsalud.backendpetsalud.repository.MascotaRepository;
import com.petsalud.backendpetsalud.repository.UsuarioRepository;

@ExtendWith (MockitoExtension.class)
public class ExpedienteMedicoServiceTest {
    @Mock
    private MascotaRepository mascotaRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock 
    private ExpedienteMedicoRepository expedienteMedicoRepository;

    @InjectMocks
    private ExpedienteMedicoServiceImpl expedienteMedicoService;

    private Mascota mascota;
    private Usuario veterinario;
    private ExpedienteMedicoRequest expMedicoRequest;

    @BeforeEach
    void preparar() {
        mascota = new Mascota();
        veterinario = new Usuario();
        expMedicoRequest = new ExpedienteMedicoRequest(null, null, "Continuar controles preventivos");
    }

    @Test 
    void validarRegistroMedico() {
        //Arrange
        when(mascotaRepository.findById(1L)).thenReturn(Optional.of(mascota));
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(veterinario));
        when(expedienteMedicoRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));
        //Act
        ExpedienteMedico registroAgregado = expedienteMedicoService.agregarRegistro(1L, 1L, expMedicoRequest);
        //Assert
        assertSame(mascota, registroAgregado.getMascota());
        assertSame(veterinario, registroAgregado.getVeterinario());
    }

    @Test 
    void validarAccesibilidadPorVeterinario() {
        when(mascotaRepository.findById(1L)).thenReturn(Optional.of(mascota));
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(veterinario));
        when(expedienteMedicoRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        ExpedienteMedico guardado = expedienteMedicoService.agregarRegistro(1L, 1L, expMedicoRequest);
        when(expedienteMedicoRepository.findById(1L)).thenReturn(Optional.of(guardado));

        ExpedienteMedico registroEncontrado = expedienteMedicoService.obtenerRegistroPorId(1L).orElseThrow();

        assertSame(guardado, registroEncontrado);
        assertSame(veterinario, registroEncontrado.getVeterinario());
    }
}
