package com.example.tarefas.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.tarefas.enums.EstadoTarefa;
import com.example.tarefas.models.Tarefa;

@Controller
@RequestMapping("/tarefas")
public class TarefaController {

    private List<Tarefa> listaDeTarefas = new ArrayList<>();

    // exibir todas as tarefas - GET /tarefas (lista)
    @GetMapping({ "", "/", "/listar" })
    public String listarTarefas(Model model) {
        model.addAttribute("tarefas", listaDeTarefas); // adiciona a lista ao modelo para ser exibida na view
        return "tarefa-lista";
    }

    // exibir o formulario de nova tarefa - GET /tarefas/cadastrar
    @GetMapping("/cadastrar")
    public String cadastrar(Model model) {
        model.addAttribute("tarefa", new Tarefa()); 
        return "tarefa-cadastrar";
    }

    // salvar uma nova tarefa a lista - POST /tarefas/salvar
    @PostMapping("/salvar")
    public String salvar(Tarefa tarefa) {
        tarefa.setId((long) (listaDeTarefas.size() + 1));
        tarefa.setEstado(EstadoTarefa.EM_ANDAMENTO);
        this.listaDeTarefas.add(tarefa);
        return "redirect:/tarefas";
    }

    // exibir o formulario para editar uma tarefa - GET /tarefas/editar/{id}
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Tarefa tarefa = this.listaDeTarefas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
        model.addAttribute("tarefa", tarefa);
        return "tarefa-editar";
    }

    // atualizar a tarefa existente - POST /tarefas/atualizar
    @PostMapping("/atualizar")
    public String atualizar(Tarefa tarefa) {
        for (int i = 0; i < this.listaDeTarefas.size(); i++) {
            if (this.listaDeTarefas.get(i).getId().equals(tarefa.getId())) {
                this.listaDeTarefas.set(i, tarefa);
                break;
            }
        }
        return "redirect:/tarefas";
    }

    // remover a tarefa da lista - GET /tarefas/remover/{id}
    @GetMapping("/remover/{id}")
    public String remover(@PathVariable Long id) {
        this.listaDeTarefas.removeIf(tarefa -> tarefa.getId().equals(id));
        return "redirect:/tarefas";
    }

    // exibir a descrição da tarefa - GET /tarefas/descricao/{id}
    @GetMapping("/descricao/{id}")
    public String descricao(@PathVariable Long id, Model model) {
        Tarefa tarefa = this.listaDeTarefas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
        model.addAttribute("tarefa", tarefa);
        return "tarefa-descricao";  
    }

    // exibir apenas as tarefas em andamento - GET /tarefas/em-andamento
    @GetMapping("/em-andamento")
    public String tarefasEmAndamento(Model model) {
        List<Tarefa> tarefasEmAndamento = this.listaDeTarefas.stream()
                .filter(t -> t.getEstado() == com.example.tarefas.enums.EstadoTarefa.EM_ANDAMENTO) 
                .toList();
        model.addAttribute("tarefas", tarefasEmAndamento);
        return "tarefa-lista";  
    }

}
