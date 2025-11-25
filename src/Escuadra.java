import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Escuadra {
    public String nombre;
    public int numero;
    public TipoEscuadra tipo;
    public List<Soldado> soldados;
    public static int maxSoldadosPorEscuadra = 10;

    public Escuadra(String nombre, int numero, TipoEscuadra tipo) {
        this.nombre = nombre;
        this.numero = numero;
        this.tipo = tipo;
        this.soldados = new ArrayList<>();
    }

    public void agregarSoldado(Soldado s) {
        if (soldados.size() < maxSoldadosPorEscuadra) {
            soldados.add(s);
        } else {
            System.out.println("Escuadra llena.");
        }
    }

    public void removerSoldadoPorNombre(String nombre) {
        soldados.removeIf(s -> Objects.equals(s.nombre, nombre));
    }

    public int contarSoldados() {
        return soldados.size();
    }

    public boolean tieneCapacidadDisponible() {
        return soldados.size() < maxSoldadosPorEscuadra;
    }

    public List<Soldado> obtenerSoldadosAptos() {
        List<Soldado> aptos = new ArrayList<>();
        for (Soldado s : soldados) {
            if (s.esAptoParaMision()) {
                aptos.add(s);
            }
        }
        return aptos;
    }

    public static void cambiarMaximoSoldados(int nuevoMaximo) {
        maxSoldadosPorEscuadra = nuevoMaximo;
    }
}
