package Logica;

public class Timer implements Runnable{

	private int segundos;
	 private TimerListener listener;
	 
	
	public Timer(int segundos) {
		this.segundos = segundos;
		System.out.println("Timer creado con " + segundos + " segundos"); // Debug
	}
	
	public void setSegundos(int segundos) {
		this.segundos = segundos;
	}
	
	public int getSegundos() {
		return segundos;
	}
	
	public void setListener(TimerListener listener) {
        this.listener = listener;
        System.out.println("Timer creado con " + segundos + " segundos"); // Debug
    }
	
	public void run() {
	    
	    for(int i = segundos; i >= 0; i--) {	        
	        if (listener != null) {
	            listener.onTimeChange(i);
	        } else {
	            System.out.println("No hay listener registrado");
	        }
	        
	        try {
	            Thread.sleep(1000);
	        } catch (Exception e) {
	            System.out.println("Error en timer: " + e);
	        }
	    }
	    System.out.println("Timer terminó");
	}
}
	
