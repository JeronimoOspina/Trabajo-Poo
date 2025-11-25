import java.util.Objects;

public class Soldado {
    public String nombre;
    public int edad;
    public RangoSoldado rango;
    public String estadoSalud;
    public static int edadMinimaServicio = 18;

    public Soldado(String nombre, int edad, RangoSoldado rango, String estadoSalud) {
        this.nombre = nombre;
        this.edad = edad;
        this.rango = rango;
        this.estadoSalud = estadoSalud;
    }

    public void entrenar() {
        System.out.println(nombre + " está entrenando.");
    }

    public void asignarRango(RangoSoldado nuevoRango) {
        this.rango = nuevoRango;
    }

    public void marcarComoHerido() {
        this.estadoSalud = "HERIDO";
    }

    public boolean esAptoParaMision() {
        return edad >= edadMinimaServicio && "APTO".equals(estadoSalud);
    }

    public String descripcion() {
        return "Soldado: " + nombre + ", Edad: " + edad + ", Rango: " + rango + ", Estado: " + estadoSalud;
    }

    public static void cambiarEdadMinimaServicio(int nuevaEdad) {
        edadMinimaServicio = nuevaEdad;
    }
}
