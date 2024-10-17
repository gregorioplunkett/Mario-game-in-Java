package Plataformas;

import Fabricas.Sprite;

import Logica.HitBox;
import Logica.VisitorPersonaje;

public class LadrilloSolido extends BloqueSolido {
	
	public LadrilloSolido(Sprite sprite, int x, int y){
		super(sprite,x,y);
	}

    public void Destruirse(){
        
    }
    
	public void accept(VisitorPersonaje visitor) {
		visitor.visitarLadrilloSolido(this);
	}
}
