package Logica;

public class Timer implements Runnable{

    private int segundos;
    private TimerListener temporizadorListener;


    public Timer(int segundosRecibidos) {
        segundos = segundosRecibidos;
    }

    public void setSegundos(int segundosRecibidos) {
        segundos = segundosRecibidos;
    }

    public int getSegundos() {
        return segundos;
    }

    public void setListener(TimerListener listenerRecibidos) {
    	temporizadorListener = listenerRecibidos;
    }

    public void run() {
        while (segundos >= 0) { 
            if (temporizadorListener != null) {
            	temporizadorListener.onTimeChange(segundos);
            } else {
                System.out.println("No hay listener registrado");
            }
            try {
                segundos--;
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Error en timer: " + e);
            }
        }
    }
}
	
