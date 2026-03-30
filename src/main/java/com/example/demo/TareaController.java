package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

    @RestController
    @RequestMapping("/tareas")

public class TareaController {

    private List<Tarea> tareas = new ArrayList<>(List.of(
        new Tarea(1, "Construir API en Java", false),
        new Tarea(2, "Revisar la documentacion", false)
    ));

    // GET Obtener las tareas
    @GetMapping
    public List<Tarea> obtenerTareas() {
        return tareas;
    }

    // POST: Agregar nueva tarea
    @PostMapping
    public Tarea agregarTarea(@RequestBody Tarea nuevaTarea) {
        Tarea tareaConId = new Tarea(tareas.size() + 1, nuevaTarea.getTitulo(), false);
        tareas.add(tareaConId);
        return tareaConId;
    }
  

}
