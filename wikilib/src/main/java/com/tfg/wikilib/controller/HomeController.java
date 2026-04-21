package com.tfg.wikilib.controller;

import com.tfg.wikilib.model.Publicacion;
import com.tfg.wikilib.repository.CategoriaRepository;
import com.tfg.wikilib.service.PublicacionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class HomeController {

    private final PublicacionService publicacionService;
    private final CategoriaRepository categoriaRepository;

    public HomeController(PublicacionService publicacionService,
                          CategoriaRepository categoriaRepository) {
        this.publicacionService = publicacionService;
        this.categoriaRepository = categoriaRepository;
    }

    // Redirige la raíz al catálogo
    @GetMapping("/")
    public String home() {
        return "redirect:/catalogo";
    }

    // Catálogo público con búsqueda por título y filtro por categoría
    @GetMapping("/catalogo")
    public String catalogo(@RequestParam(required = false) String buscar,
                           @RequestParam(required = false) Long categoria,
                           Model model) {

        List<Publicacion> publicaciones;

        if (buscar != null && !buscar.isBlank()) {
            publicaciones = publicacionService.buscarPorTitulo(buscar);
            model.addAttribute("buscar", buscar);
        } else if (categoria != null) {
            publicaciones = publicacionService.buscarPorCategoria(categoria);
            model.addAttribute("categoriaSeleccionada", categoria);
        } else {
            publicaciones = publicacionService.obtenerTodas();
        }

        model.addAttribute("publicaciones", publicaciones);
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "home/catalogo";
    }

    // Ver el detalle de una publicación concreta
    @GetMapping("/publicacion/{id}")
    public String verPublicacion(@PathVariable Long id, Model model) {
        Publicacion publicacion = publicacionService.buscarPorId(id);
        model.addAttribute("publicacion", publicacion);
        return "home/publicacion";
    }
}