public class Personaje {
    private String nombre;
    private int edad;
    private String rol;

    protected Personaje(String nombre, int edad, String rol) {
        this.nombre = nombre;
        this.edad = edad;
        this.rol = rol;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getRol() {
        return rol;
    }

    public void Secreto() {
        System.out.println("Tengo un secreto");
    }

    public void mostrarInfo() {
        System.out.println("nombre: " + nombre);
        System.out.println("edad: " + edad);
        System.out.println("rol: " + rol);
    }
}



