
package br.com.doemais.controller;

import br.com.doemais.entity.Campanha;
import br.com.doemais.service.CampanhaService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/campanhas")
@CrossOrigin(origins = "http://localhost:4200")
public class CampanhaController {

    private final CampanhaService service;

    public CampanhaController(CampanhaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Campanha> listar() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public Campanha buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Campanha cadastrar(@Valid @RequestBody Campanha campanha) {
        return service.salvar(campanha);
    }

    @PutMapping("/{id}")
    public Campanha atualizar(@PathVariable Long id, @Valid @RequestBody Campanha campanha) {
        return service.atualizar(id, campanha);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
