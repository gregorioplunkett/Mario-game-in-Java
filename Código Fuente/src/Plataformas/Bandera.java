package Plataformas;

import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.Sprite;
import Logica.*;

public class Bandera extends Plataforma {
    public boolean laBanderaEstaEnElSuelo;

    public Bandera(Sprite spriteDeBandera, int x, int y, int ancho, int alto) {
        super(spriteDeBandera, x, y, ancho, alto);
        laBanderaEstaEnElSuelo = false;
    }

    public void accept(VisitorPersonaje visitor, DireccionColision direccionDeColision) {
        visitor.visitarBandera(this, direccionDeColision);
    }

    public void realziarCaidaDeBandera() {
        Thread hiloDeCaida = new Thread(new Runnable() {
            public void run() {
            	realizarCaidaDeBandera();
            }
        });

        hiloDeCaida.start();

        try {
            hiloDeCaida.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void realizarCaidaDeBandera() {
        try {
            while (this.getY() < 520) {
                this.setPosY(getY() + 10);
                this.notificarObserver();
                Thread.sleep(30);
            }
            Thread.sleep(3900); //se deja tiempo para que la cancion termine
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        laBanderaEstaEnElSuelo = true;
    }

    public boolean EstaEnElSuelo() {
        return laBanderaEstaEnElSuelo;
    }
}
