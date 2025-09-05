public class Temporizador implements Runnable {
    private Cronometro c;
    public  Temporizador (Cronometro c){
        this.c = c;
    }
    @Override
    public void run(){
        while (true){
            c.proximoSegundo();
            c.horaAtual();

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
               e.printStackTrace();
            }
        }

    }
}
