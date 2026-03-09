void main() {

    Carro car = new Carro();
    car.marca = "twingo";
    car.placa = "ROA765";
    car.puertas = 5;

    Moto mot = new Moto();
    mot.marca = "raider";
    mot.placa = "BA543";
    mot.color = "negro";

    System.out.println("carro");
    System.out.println("puertas: " + car.puertas);
    //me    todos de la clase mayor
    car.info();
    car.acelerar();
    car.sonido();
    //metodos de la clase menor
    car.abrir();

    System.out.println();

    System.out.println("moto");
    System.out.println("color: "+ mot.color);
    //metodos heredados
    mot.info();
    mot.acelerar();
    mot.sonido();
    //metodo propio
    mot.manu();
}