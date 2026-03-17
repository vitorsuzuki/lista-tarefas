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

    public ListaTarefas alterarTarefa(ListaTarefas tarefas, String nomeTarefa, Boolean concluida){
        ListaTarefas t1  = listaTarefasRepository.findByNomeTarefaAndConcluida(nomeTarefa, concluida);

        if(Objects.isNull(t1)){
            throw new RuntimeException("Nenhuma tarefa encontrada");
        }

        tarefas.setDataCriacao(LocalDateTime.now());
        tarefas.setId(t1.getId());
        return listaTarefasRepository.save(tarefas);
    }
}
