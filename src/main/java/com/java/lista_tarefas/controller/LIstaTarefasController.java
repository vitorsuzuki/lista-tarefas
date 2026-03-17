package com.java.lista_tarefas.controller;

import com.java.lista_tarefas.infrastructure.entity.ListaTarefas;
import com.java.lista_tarefas.service.ListaTarefasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/listatarefas")
@RequiredArgsConstructor
public class LIstaTarefasController {

    private final ListaTarefasService listaTarefasService;

    @PostMapping
    public ResponseEntity<ListaTarefas> criarTarefa(@RequestBody ListaTarefas listaTarefas){
        return ResponseEntity.accepted().body(listaTarefasService.criarTarefa(listaTarefas));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarTarefa(@RequestParam Long id, @RequestParam String nomeTarefa){
        listaTarefasService.deletarTarefa(id, nomeTarefa);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<ListaTarefas>> buscarTarefa(@RequestParam String nomeTarefa){
        return ResponseEntity.ok().body(listaTarefasService.buscarTarefa(nomeTarefa));
    }

    @PutMapping
    public ResponseEntity<ListaTarefas> alterarTarefa(@RequestBody ListaTarefas tarefas, @RequestParam String nomeTarefa, @RequestParam Boolean concluida){
        return ResponseEntity.accepted().body(listaTarefasService.alterarTarefa(tarefas, nomeTarefa, concluida));
    }
}
