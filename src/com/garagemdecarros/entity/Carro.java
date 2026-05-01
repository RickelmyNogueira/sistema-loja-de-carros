package com.garagemdecarros.entity;

public class Carro {

    public String nome;
    public String marca;
    public String cor;
    public String pais;
    public Double preco;
    public int ano;
    public Double quilometragem;

    public Carro(String nome, String marca, String cor, String pais, Double preco, int ano, Double quilometragem) {
        this.nome = nome;
        this.marca = marca;
        this.cor = cor;
        this.pais = pais;
        this.preco = preco;
        this.ano = ano;
        this.quilometragem = quilometragem;
    }

    public String getNome(){
        return nome;
    }
    public String getMarca(){
        return marca;
    }
    public String getCor(){
        return cor;
    }
    public String getPais(){
        return pais;
    }
    public Double getPreco(){
        return preco;
    }
    public int getAno(){
        return ano;
    }
    public Double getQuilometragem(){
        return quilometragem;
    }

    @Override
    public String toString() { return "\nNome: "+nome+"\nMarca: "+marca+"\nCor: "+cor+"\nPaís:"+pais+"\nPreço: "+preco+"\nAno: "+ano+"\nQuilometragem: "+quilometragem;}
}