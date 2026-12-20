package com.petsalud.backendpetsalud.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.petsalud.backendpetsalud.entity.Producto;
import com.petsalud.backendpetsalud.entity.Usuario;
import com.petsalud.backendpetsalud.entity.Venta;
import com.petsalud.backendpetsalud.repository.ProductoRepository;
import com.petsalud.backendpetsalud.repository.UsuarioRepository;
import com.petsalud.backendpetsalud.repository.VentaRepository;

@ExtendWith(MockitoExtension.class)
class VentaServiceTest {
    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private VentaRepository ventaRepository;

    @InjectMocks
    private VentaServiceImpl ventaService;

    private Usuario usuario;
    private Producto producto;

    @BeforeEach
    void preparar() {
        usuario = new Usuario();
        producto = new Producto();
        //Debe tener stock y precio para la venta
        producto.setStock(5);
        producto.setPrecio(new BigDecimal("1250.00"));
    }

    @Test
    void validarRegistroVenta() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(productoRepository.findAllById(List.of(1L))).thenReturn(List.of(producto));//Lista de productos
        when(ventaRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Venta ventaAgregada = ventaService.realizarVenta(1L, List.of(1L));

        assertSame(usuario, ventaAgregada.getUsuario());
        assertSame(producto, ventaAgregada.getProductos().get(0));
    }

    @Test
    void controlDeStock() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(productoRepository.findAllById(List.of(1L))).thenReturn(List.of(producto));
        when(ventaRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

        ventaService.realizarVenta(1L, List.of(1L));

        assertEquals(4, producto.getStock());
        verify(productoRepository).save(producto);
    }
}
