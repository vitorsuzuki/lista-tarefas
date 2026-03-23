package com.java.lista_tarefas.service;

import com.java.lista_tarefas.infrastructure.entity.ListaTarefas;
import com.java.lista_tarefas.infrastructure.repository.ListaTarefasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ListaTarefasService {

    private final ListaTarefasRepository listaTarefasRepository;

    public ListaTarefas criarTarefa(ListaTarefas tarefas){
        tarefas.setDataCriacao(LocalDateTime.now());
        if(tarefas.getConcluida() == null) {
            tarefas.setConcluida(false);
        }
        return listaTarefasRepository.save(tarefas);
    }

    public void deletarTarefa(Long id, String nomeTarefa){
        listaTarefasRepository.deleteByIdAndNomeTarefa(id, nomeTarefa);
    }

    public List<ListaTarefas> buscarTarefa(String nomeTarefa){
        return listaTarefasRepository.findByNomeTarefa(nomeTarefa);
    }

    public List<ListaTarefas> listarTodas(){
        return listaTarefasRepository.findAll();
    }

    public ListaTarefas alterarTarefa(ListaTarefas tarefas, Long id){
        ListaTarefas t1  = listaTarefasRepository.findById(id).orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));

        t1.setNomeTarefa(tarefas.getNomeTarefa());
        t1.setDescricao(tarefas.getDescricao());
        t1.setDataExpiracao(tarefas.getDataExpiracao());
        t1.setConcluida(tarefas.getConcluida());

        return listaTarefasRepository.save(t1);
    }
}
