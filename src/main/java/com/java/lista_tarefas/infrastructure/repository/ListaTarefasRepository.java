package com.java.lista_tarefas.infrastructure.repository;

import com.java.lista_tarefas.infrastructure.entity.ListaTarefas;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface ListaTarefasRepository extends JpaRepository<ListaTarefas, Long> {

    @Transactional
    void deleteByIdAndNomeTarefa(Long id, String nomeTarefa);

    List<ListaTarefas> findByNomeTarefa(String nomeTarefa);

    ListaTarefas findByNomeTarefaAndConcluida(String nomeTarefa, Boolean concluida);
}
