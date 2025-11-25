import java.util.ArrayList;
import java.util.List;

public class Batallon {
    public String nombre;
    public String ubicacion;
    public TipoBatallon tipo;
    public List<Peloton> pelotones;
    public static String codigoOTAN;

    public Batallon(String nombre, String ubicacion, TipoBatallon tipo) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.tipo = tipo;
        this.pelotones = new ArrayList<>();
    }

    public void agregarPeloton(Peloton p) {
        pelotones.add(p);
    }

    public void removerPelotonPorNombre(String nombre) {
        pelotones.removeIf(p -> p.nombre.equals(nombre));
    }

    public int contarPelotones() {
        return pelotones.size();
    }

    public int contarTotalSoldados() {
        return pelotones.stream().mapToInt(Peloton::contarTotalSoldados).sum();
    }

    public String generarReporteResumen() {
        return "Batallón: " + nombre + ", Ubicación: " + ubicacion + ", Tipo: " + tipo + ", Total Pelotones: " + contarPelotones() + ", Total Soldados: " + contarTotalSoldados();
    }

    public static void cambiarCodigoOTAN(String nuevoCodigo) {
        codigoOTAN = nuevoCodigo;
    }
}
