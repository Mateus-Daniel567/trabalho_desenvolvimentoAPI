package br.com.trabalhoapi.desenvolvimentoAPI.repository;

import br.com.trabalhoapi.desenvolvimentoAPI.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
