package Plataformas;

import Fabricas.Sprite;
import Logica.HitBox;

public class LadrilloSolido extends BloqueSolido {
	
	public LadrilloSolido(HitBox hb, int an, int la, int x, int y, Sprite spr, boolean puedenRomperme){
		super(hb, an, la, x, y, spr, puedenRomperme);
	}

    public void Destruirse(){
        
    }
}
