public class Computador {
    Procesador pro;

    public Computador(){
        pro = new Procesador("Inteliii5");

    }

    public void info(){
        System.out.println("procesador: "+ pro.modelo);
    }
}
