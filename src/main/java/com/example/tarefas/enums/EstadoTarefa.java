package com.example.tarefas.enums;

public enum EstadoTarefa {

    EM_ANDAMENTO("Em andamento"),
    FEITO("Feito"),
    CANCELADO("Cancelado");

    private String descricao;

    //Contrutor
    EstadoTarefa(String descricao){

        this.descricao = descricao;
    }

    public String getDescricao(){
        return this.descricao;
    }
}
