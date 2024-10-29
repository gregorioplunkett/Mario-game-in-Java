package Entidades;


import ControladoraDeColisiones.ControladorDeColisionesParaPersonajeJugable.DireccionColision;
import Fabricas.FabricaDeSprite;
import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class Spiny extends Enemigo {

    public Spiny(Sprite sprite, int x, int y,int ancho, int alto, FabricaDeSprite fabricaSpriteRecibida ) {
        super(sprite, x, y,ancho,alto );
        controladorDeMovimientoEnemigo.setVelocidad(1, 3);
        fabricaSprite = fabricaSpriteRecibida;
    }

    public void accept(VisitorPersonaje visitor,DireccionColision direccion) {
        visitor.visitarSpiny(this,direccion);
    }

    public boolean estaVivo() {
        return true;
    }

    public boolean perdioVida() {
        return false;
    }

    public void cambiarOrientacion() {
            if(controladorDeMovimientoEnemigo.getVelocidadHorizontal() < 0) 
                setSprite(fabricaSprite.getSpinyOrientacionIzquierda());
            else
                setSprite(fabricaSprite.getSpinyOrientacionDerecha());
    }

    public void moverEntidad() {
        controladorDeMovimientoEnemigo.mover();
        controladorDeMovimientoEnemigo.aplicarGravedad();
    }

}