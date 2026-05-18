package com.evaluacion.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.evaluacion.app.model.Producto;

@Controller
public class ProductoController {

    @GetMapping("/ver-producto")
    public String verProducto(Model model) {
        Producto auto = new Producto(1, "Chevrolet Sail", "Automóviles", 5, 15500.00);
        model.addAttribute("item", auto);
        return "detalleProducto"; 
    }
}