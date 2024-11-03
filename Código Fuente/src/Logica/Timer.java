package Logica;

public class Timer implements Runnable{

    private int segundos;
    private TimerListener listener;


    public Timer(int segundos) {
        this.segundos = segundos;
    }

    public void setSegundos(int segundos) {
        this.segundos = segundos;
    }

    public int getSegundos() {
        return segundos;
    }

    public void setListener(TimerListener listener) {
        this.listener = listener;
    }

    public void run() {
        while (segundos >= 0) { 
            if (listener != null) {
                listener.onTimeChange(segundos);
            } else {
                System.out.println("No hay listener registrado");
            }
            System.out.println("Tiempo que pasa dentro del run de timer: " + segundos);
            try {
                segundos--;
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Error en timer: " + e);
            }
        }
    }
}
	
