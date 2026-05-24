package com.exemplo.tarefas.controller;

import com.exemplo.tarefas.model.Tarefa;
import com.exemplo.tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TarefaController {

    @Autowired
    private TarefaRepository tarefaRepository;

    // Página inicial
    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listaTarefas", tarefaRepository.findAll());

        // --- ADICIONE ESTA LINHA ABAIXO ---
        model.addAttribute("tarefa", new Tarefa());
        // -------------------------------

        return "index";
    }

    // Formulário para salvar nova tarefa
    @PostMapping("/salvar")
    public String salvarTarefa(@ModelAttribute("tarefa") Tarefa tarefa) {
        tarefaRepository.save(tarefa);
        return "redirect:/";
    }

    // Deletar tarefa
    @GetMapping("/deletar/{id}")
    public String deletarTarefa(@PathVariable(value = "id") Long id) {
        tarefaRepository.deleteById(id);
        return "redirect:/";
    }

    // Alternar status (Concluído/Pendente)
    @GetMapping("/alternar/{id}")
    public String alternarStatus(@PathVariable(value = "id") Long id) {
        Tarefa tarefa = tarefaRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("ID inválido:" + id));
        tarefa.setConcluida(!tarefa.isConcluida());
        tarefaRepository.save(tarefa);
        return "redirect:/";
    }
}