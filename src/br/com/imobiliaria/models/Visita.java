package br.com.imobiliaria.models;

import java.time.LocalDateTime;


public class Visita {
    private Integer id;
    private Corretor corretor;
    private Cliente cliente;
    private Imovel imovel;
    private LocalDateTime dataHora;

    public Visita(Integer id, Corretor corretor, Cliente cliente, Imovel imovel, LocalDateTime dataHora) {
        this.id = id;
        this.corretor = corretor;
        this.cliente = cliente;
        this.imovel = imovel;
        this.dataHora = dataHora;
    }

    public Integer getId() {
        return id;
    }

    public Corretor getCorretor() {
        return corretor;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Imovel getImovel() {
        return imovel;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setCorretor(Corretor corretor) {
        this.corretor = corretor;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setImovel(Imovel imovel) {
        this.imovel = imovel;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
}

