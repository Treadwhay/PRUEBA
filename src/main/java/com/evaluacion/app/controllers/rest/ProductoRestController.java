package com.evaluacion.app.controllers.rest;

import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.evaluacion.app.model.Producto;

@RestController
@RequestMapping("/api/v1")
public class ProductoRestController {

    @GetMapping("/productos")
    public Map<String, Object> obtenerProductos() {
        Producto autoApi = new Producto(2, "Hyundai Accent", "Automóviles", 12, 18200.00);
    
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("status", "success");
        respuesta.put("data", autoApi);
        
        return respuesta;
    }
}