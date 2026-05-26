package br.com.fuctura.biblioteca.Controller;

import br.com.fuctura.biblioteca.Entity.Categoria;
import br.com.fuctura.biblioteca.Service.CategoriaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping("/{id}")
    public Categoria FindById(@PathVariable Integer id){
        Categoria cat = categoriaService.findById(id);
        return cat;
    }
}
