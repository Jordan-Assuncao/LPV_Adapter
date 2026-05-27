package com.example;


public class DistanciaMilhas implements IDistancia {

    private String distancia;

    @Override
    public String getDistancia() {
        return this.distancia;
    }

    @Override
    public void setDistancia(String distancia) {
        this.distancia = distancia;
    }
}