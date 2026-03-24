package com.baozi.controller;

import com.baozi.model.Pedido;
import com.baozi.repository.PedidoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository repo;

    public PedidoController(PedidoRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Pedido criar(@RequestBody Pedido p) {
        return repo.save(p);
    }

    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @GetMapping
    public List<Pedido> listar() {
        return repo.findAll();
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repo.deleteById(id);
    }
}