package com.example;

public class Rota {

    IDistancia distancia;
    DistanciaAdapter persistencia;

    public Rota() {
        distancia = new DistanciaMilhas();
        persistencia = new DistanciaAdapter(distancia);
    }

    public void setDistancia(String valorMilhas) {
        distancia.setDistancia(valorMilhas);
        persistencia.salvarDistancia();
    }

    public String getDistancia() {
        return persistencia.recuperarDistancia();
    }

    // Apenas para mostrar a conversão
    public float getQuilometros() {
        return persistencia.getQuilometros();
    }
}
