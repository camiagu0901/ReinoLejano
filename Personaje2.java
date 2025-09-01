class Personaje2 extends Personaje  {
    public Personaje2(String nombre, int edad, String rol) {
        super(nombre, edad, rol);
    }
    
    @Override
    public void Secreto() {
        System.out.println("Mi secreto es que soy una bestia");
    }
}