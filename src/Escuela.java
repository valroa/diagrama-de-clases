public class Escuela {

    String nombre;
    Estudiante estu;

    public Escuela(String nombre, Estudiante estu) {
        this.nombre = nombre;
        this.estu = estu;
    }

    public void info(){
        System.out.println("escuela: "+ nombre);
        System.out.println("estudiante: "+ estu.nombre );
    }
}
