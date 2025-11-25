import java.util.ArrayList;
import java.util.List;

public class Peloton {
    public String nombre;
    public String comandante;
    public TipoPeloton tipo;
    public List<Escuadra> escuadras;
    public static int maxEscuadras = 5;

    public Peloton(String nombre, String comandante, TipoPeloton tipo) {
        this.nombre = nombre;
        this.comandante = comandante;
        this.tipo = tipo;
        this.escuadras = new ArrayList<>();
    }

    public void agregarEscuadra(Escuadra e) {
        if (escuadras.size() < maxEscuadras) {
            escuadras.add(e);
        } else {
            System.out.println("Pelotón completo.");
        }
    }

    public void removerEscuadraPorNombre(String nombre) {
        escuadras.removeIf(e -> e.nombre.equals(nombre));
    }

    public int contarEscuadras() {
        return escuadras.size();
    }

    public int contarTotalSoldados() {
        return escuadras.stream().mapToInt(Escuadra::contarSoldados).sum();
    }

    public boolean esPelotonCompleto() {
        return escuadras.size() >= maxEscuadras;
    }

    public static void cambiarMaxEscuadras(int nuevoMax) {
        maxEscuadras = nuevoMax;
    }
}
