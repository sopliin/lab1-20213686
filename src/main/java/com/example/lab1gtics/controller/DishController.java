package com.example.lab1gtics.controller;

import com.example.lab1gtics.entity.Dish;
import com.example.lab1gtics.entity.Order;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;

@Controller
public class DishController {

    @GetMapping(value={"/","/platos"})
    public String registro(Model model) {
        ArrayList<Dish> listaDishes = new ArrayList<>();
        listaDishes.add(new Dish("Ensalada Cesar", 12.5, 10, "Entrada"));
        listaDishes.add(new Dish("Sopa de Verduras", 9.0, 8, "Entrada"));
        listaDishes.add(new Dish("Lomo Saltado", 25.0, 20, "Plato principal"));
        listaDishes.add(new Dish("Arroz Chaufa", 18.5, 15, "Plato principal"));
        listaDishes.add(new Dish("Limonada", 6.0, 3, "Bebida"));
        model.addAttribute("listaDishes", listaDishes);
        return "formRegistro";
    }
    @PostMapping("/guardar")
    public String guardarPedido(
            @RequestParam(name = "nombre") String nombre,
            @RequestParam(name = "servicio") String servicio
    ) {
        return "formRegistro";
    }

}
