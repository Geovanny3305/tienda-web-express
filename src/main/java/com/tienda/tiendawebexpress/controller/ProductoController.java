package com.tienda.tiendawebexpress.controller;

import com.tienda.tiendawebexpress.model.CarritoItem;
import com.tienda.tiendawebexpress.model.Producto;
import com.tienda.tiendawebexpress.service.ProductoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("productos", productoService.obtenerProductos());
        return "index";
    }

    @GetMapping("/detalle/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("producto", productoService.buscarPorId(id));
        return "detalle";
    }

    @GetMapping("/agregar/{id}")
    public String agregarAlCarrito(@PathVariable Long id,
                                   HttpSession session,
                                   RedirectAttributes redirectAttributes) {

        Producto producto = productoService.buscarPorId(id);

        List<CarritoItem> carrito = (List<CarritoItem>) session.getAttribute("carrito");

        if (carrito == null) {
            carrito = new ArrayList<>();
        }

        boolean existe = false;

        for (CarritoItem item : carrito) {
            if (item.getProducto().getId().equals(id)) {
                item.aumentarCantidad();
                existe = true;
                break;
            }
        }

        if (!existe) {
            carrito.add(new CarritoItem(producto, 1));
        }

        session.setAttribute("carrito", carrito);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Producto agregado al carrito correctamente"
        );

        return "redirect:/";
    }

    @GetMapping("/carrito")
    public String verCarrito(HttpSession session, Model model) {
        List<CarritoItem> carrito = (List<CarritoItem>) session.getAttribute("carrito");

        if (carrito == null) {
            carrito = new ArrayList<>();
        }

        double total = carrito.stream()
                .mapToDouble(CarritoItem::getSubtotal)
                .sum();

        model.addAttribute("carrito", carrito);
        model.addAttribute("total", total);

        return "carrito";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id, HttpSession session) {
        List<CarritoItem> carrito = (List<CarritoItem>) session.getAttribute("carrito");

        if (carrito != null) {
            carrito.removeIf(item -> item.getProducto().getId().equals(id));
        }

        session.setAttribute("carrito", carrito);

        return "redirect:/carrito";
    }

    @GetMapping("/finalizar")
    public String finalizarPedido(HttpSession session, Model model) {
        session.removeAttribute("carrito");
        model.addAttribute("mensaje", "Pedido finalizado correctamente.");
        return "confirmacion";
    }
}