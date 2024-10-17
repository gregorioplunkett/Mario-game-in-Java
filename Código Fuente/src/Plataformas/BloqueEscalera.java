package Plataformas;

import Fabricas.Sprite;
import Logica.VisitorPersonaje;

public class BloqueEscalera extends Plataforma{		
	public BloqueEscalera(Sprite sprite, int x, int y){
		super(sprite,x,y);
	}

	public void accept(VisitorPersonaje visitor) {
		visitor.visitarBloqueEscalera(this);
	}
}
