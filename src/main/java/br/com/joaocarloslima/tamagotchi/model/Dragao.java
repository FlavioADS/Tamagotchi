package br.com.joaocarloslima.tamagotchi.model;

public class Dragao extends Animal {

    public Dragao() {
    }
    
    public Dragao(int energia, int fome, int felicidade) {
        super(energia, fome, felicidade);
    }

    @Override
    public void brincar() {
        felicidade += 12;
        energia -= 15;
        fome += 15;
        ajustarAtributos();
    }

    @Override
    public void comer() {
        fome -= 30;
        energia += 20;
        ajustarAtributos();
    }

    @Override
    public void dormir() {
        energia += 10;
        fome += 10;
        ajustarAtributos();
    }

    @Override
    public void turno() {
        energia -= 15;
        fome += 10;
        felicidade -= 7;
        ajustarAtributos();
    }
}
