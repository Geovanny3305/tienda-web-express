package com.tienda.tiendawebexpress.service;

import com.tienda.tiendawebexpress.model.Producto;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class ProductoService {

    public List<Producto> obtenerProductos() {
        return Arrays.asList(
                new Producto(1L, "Arroz Premium", 120, "Granos",
                        "Arroz de excelente calidad para el consumo familiar.",
                        "arroz.jpg"),

                new Producto(2L, "Café Molido", 250, "Bebidas",
                        "Café tradicional con aroma intenso.",
                        "cafe.jpg"),

                new Producto(3L, "Aceite Vegetal", 180, "Cocina",
                        "Aceite ideal para preparar comidas diarias.",
                        "aceite.jpg")
        );
    }

    public Producto buscarPorId(Long id) {
        return obtenerProductos()
                .stream()
                .filter(producto -> producto.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}