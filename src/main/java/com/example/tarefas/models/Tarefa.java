package com.example.tarefas.models;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.example.tarefas.enums.EstadoTarefa;

public class Tarefa {

    private Long id;
    private String titulo;
    private String descricao;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) // para garantir que a data seja formatada corretamente
    private LocalDate data;
    private EstadoTarefa estado;

    public Tarefa(){

    }

    

    public Tarefa(Long id, String titulo, String descricao, LocalDate data) { //para testar a classe, depois pode ser removido
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.data = data;
        this.estado = EstadoTarefa.EM_ANDAMENTO; // valor padrão
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getData() {
        return data;
    }
    public void setData(LocalDate data) {
        this.data = data;
    }



    public EstadoTarefa getEstado() {
        return estado;
    }
    public void setEstado(EstadoTarefa estado) {
        this.estado = estado;
    }

    
}
