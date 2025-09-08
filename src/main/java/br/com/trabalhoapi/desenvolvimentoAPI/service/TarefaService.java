package br.com.trabalhoapi.desenvolvimentoAPI.service;

import br.com.trabalhoapi.desenvolvimentoAPI.model.Tarefa;
import br.com.trabalhoapi.desenvolvimentoAPI.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

    public Tarefa buscarPorId(Long id) {
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa com ID " + id + " não encontrada."));
    }

    public Tarefa salvar(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    public Tarefa atualizar(Long id, Tarefa tarefaAtualizada) {
        return tarefaRepository.findById(id)
                .map(tarefa -> {
                    tarefa.setTitulo(tarefaAtualizada.getTitulo());
                    tarefa.setDescricao(tarefaAtualizada.getDescricao());
                    tarefa.setResponsavel(tarefaAtualizada.getResponsavel());
                    tarefa.setDataEntrega(tarefaAtualizada.getDataEntrega());
                    return tarefaRepository.save(tarefa);
                })
                .orElseThrow(() -> new RuntimeException("Tarefa com ID " + id + " não encontrada."));
    }

    public void deletar(Long id) {
        if (!tarefaRepository.existsById(id)) {
            throw new RuntimeException("Tarefa com ID " + id + " não encontrada.");
        }
        tarefaRepository.deleteById(id);
    }

    public boolean existePorId(Long id) {
        return tarefaRepository.existsById(id);
    }
}
