package br.com.joaocarloslima.tamagotchi.model;

public class Gato extends Animal {

    public Gato() {
    }

    public Gato(int energia, int fome, int felicidade) {
        super(energia, fome, felicidade);
    }

    @Override
    public void brincar() {
        felicidade += 10;
        energia -= 5;
        fome += 5;
        ajustarAtributos();
    }

    @Override
    public void comer() {
        fome -= 15;
        energia += 10;
        ajustarAtributos();
    }

    @Override
    public void dormir() {
        energia += 20;
        fome += 5;
        ajustarAtributos();
    }

    @Override
    public void turno() {
        energia -= 5;
        fome += 5;
        felicidade -= 3;
        ajustarAtributos();
    }
}