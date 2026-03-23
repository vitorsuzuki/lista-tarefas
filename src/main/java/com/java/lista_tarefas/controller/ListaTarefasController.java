package com.java.lista_tarefas.controller;

import com.java.lista_tarefas.infrastructure.entity.ListaTarefas;
import com.java.lista_tarefas.service.ListaTarefasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/listatarefas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ListaTarefasController {

    private final ListaTarefasService listaTarefasService;

    @PostMapping("/dados")
    public ResponseEntity<ListaTarefas> criarTarefa(@RequestBody ListaTarefas listaTarefas){
        return ResponseEntity.accepted().body(listaTarefasService.criarTarefa(listaTarefas));
    }

    @GetMapping("/buscarTarefas")
    public ResponseEntity<List<ListaTarefas>> buscarTarefa(@RequestParam(required = false) String nomeTarefa){
        if(nomeTarefa == null || nomeTarefa.isEmpty()){
            return ResponseEntity.ok(listaTarefasService.listarTodas());
        }
        return ResponseEntity.ok().body(listaTarefasService.buscarTarefa(nomeTarefa));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarTarefa(@RequestParam Long id, @RequestParam String nomeTarefa){
        listaTarefasService.deletarTarefa(id, nomeTarefa);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ListaTarefas> alterarTarefa(@PathVariable Long id, @RequestBody ListaTarefas tarefas){
        return ResponseEntity.accepted().body(listaTarefasService.alterarTarefa(tarefas, id));
    }
}
