class Personaje1 extends Personaje {
    public Personaje1(String nombre, int edad, String rol) {
        super(nombre, edad, rol);
    }

    @Override
    public void Secreto() {
        System.out.println("Mi secreto es que soy un hada");
    }
}