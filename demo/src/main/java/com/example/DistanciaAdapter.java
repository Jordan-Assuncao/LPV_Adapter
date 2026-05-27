package com.example;


public class DistanciaAdapter extends DistanciaQuilometros {

    private IDistancia distanciaMilhas;

    public DistanciaAdapter(IDistancia distanciaMilhas) {
        this.distanciaMilhas = distanciaMilhas;
    }

    public String recuperarDistancia() {

        float milhas = this.getQuilometros() / 1.609f;

        distanciaMilhas.setDistancia(String.format("%.2f mi", milhas));

        return distanciaMilhas.getDistancia();
    }

    public void salvarDistancia() {

        String texto =
                distanciaMilhas.getDistancia()
                        .replace("mi", "")
                        .trim();

        float milhas = Float.parseFloat(texto);

        this.setQuilometros(milhas * 1.609f);
    }
}