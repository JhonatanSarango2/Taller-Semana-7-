import java.util.ArrayList;

public class GestionCaballeros {
    private ArrayList<Caballero> listaCaballeros;

    public GestionCaballeros() {
        listaCaballeros = new ArrayList<Caballero>();
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        agregarCaballero(new Caballero(101, "Seiya", "Bronce", "Pegaso", 9, "Proteger Atena", 4, 150000));
        agregarCaballero(new Caballero(102, "Shiryu", "Bronce", "Dragón", 8, "Defender el Santuario", 3, 120000));
        agregarCaballero(new Caballero(103, "Hyoga", "Bronce", "Cisne", 8, "Custodiar el templo", 3, 90000));
        agregarCaballero(new Caballero(104, "Shaka", "Oro", "Virgo", 10, "Guardar la casa de Virgo", 5, 500000));
        agregarCaballero(new Caballero(105, "Aioria", "Oro", "Leo", 10, "Proteger la casa de Leo", 5, 400000));
    }

    public ArrayList<Caballero> getListaCaballeros() {
        return listaCaballeros;
    }

    public boolean agregarCaballero(Caballero c) {
        if (buscarPorCodigoSecuencial(c.getCodigo()) == null) {
            listaCaballeros.add(c);
            return true;
        }
        return false;
    }

    public boolean modificarCaballero(int codigo, String nombre, String rango, String constelacion,
                                      int nivelPoder, String mision, int nivelDificultad, double recompensa) {
        Caballero c = buscarPorCodigoSecuencial(codigo);
        if (c != null) {
            c.setNombre(nombre);
            c.setRango(rango);
            c.setConstelacion(constelacion);
            c.setNivelPoder(nivelPoder);
            c.setMision(mision);
            c.setNivelDificultad(nivelDificultad);
            c.setRecompensa(recompensa);
            return true;
        }
        return false;
    }


    public boolean borrarPorCodigo(int codigo) {
        Caballero c = buscarPorCodigoSecuencial(codigo);
        if (c != null) {
            listaCaballeros.remove(c);
            return true;
        }
        return false;
    }

    public boolean borrarPorNombre(String nombre) {
        Caballero c = buscarPorNombreSecuencial(nombre);
        if (c != null) {
            listaCaballeros.remove(c);
            return true;
        }
        return false;
    }

    public Caballero buscarPorCodigoSecuencial(int codigo) {
        for (Caballero c : listaCaballeros) {
            if (c.getCodigo() == codigo) {
                return c;
            }
        }
        return null;
    }

    public Caballero buscarPorNombreSecuencial(String nombre) {
        for (Caballero c : listaCaballeros) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }

    public ArrayList<Caballero> ordenarPorPoderDescendente() {
        ArrayList<Caballero> copia = new ArrayList<Caballero>(listaCaballeros);
        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - 1 - i; j++) {
                if (copia.get(j).getNivelPoder() < copia.get(j + 1).getNivelPoder()) {
                    Caballero aux = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, aux);
                }
            }
        }
        return copia;
    }

    private ArrayList<Caballero> ordenarPorCodigoAscendente() {
        ArrayList<Caballero> copia = new ArrayList<Caballero>(listaCaballeros);
        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - 1 - i; j++) {
                if (copia.get(j).getCodigo() > copia.get(j + 1).getCodigo()) {
                    Caballero aux = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, aux);
                }
            }
        }
        return copia;
    }

    public Caballero buscarPorCodigoBinario(int codigo) {
        ArrayList<Caballero> ordenada = ordenarPorCodigoAscendente();
        int inicio = 0;
        int fin = ordenada.size() - 1;
        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            if (ordenada.get(medio).getCodigo() == codigo) {
                return ordenada.get(medio);
            } else if (ordenada.get(medio).getCodigo() < codigo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return null;
    }

    public Caballero buscarMasPoderosoRecursivo(int indice) {
        if (listaCaballeros.size() == 0) {
            return null;
        }
        if (indice == listaCaballeros.size() - 1) {
            return listaCaballeros.get(indice);
        }
        Caballero actual = listaCaballeros.get(indice);
        Caballero mejor = buscarMasPoderosoRecursivo(indice + 1);
        if (actual.getNivelPoder() >= mejor.getNivelPoder()) {
            return actual;
        } else {
            return mejor;
        }
    }

    public int contarPorRangoRecursivo(String rango, int indice) {
        if (indice == listaCaballeros.size()) {
            return 0;
        }
        int contador = 0;
        if (listaCaballeros.get(indice).getRango().equalsIgnoreCase(rango)) {
            contador = 1;
        }
        return contador + contarPorRangoRecursivo(rango, indice + 1);
    }

    public double sumaRecompensasPorRangoRecursiva(String rango, int indice) {
        if (indice == listaCaballeros.size()) {
            return 0;
        }
        double suma = 0;
        if (listaCaballeros.get(indice).getRango().equalsIgnoreCase(rango)) {
            suma = listaCaballeros.get(indice).getRecompensa();
        }
        return suma + sumaRecompensasPorRangoRecursiva(rango, indice + 1);
    }

    public double calcularAporteFondo(double recompensa) {
        return recompensa * 0.10;
    }

    public double calcularImpuesto(double recompensa) {
        if (recompensa <= 100000) {
            return 0;
        } else if (recompensa <= 200000) {
            return (recompensa - 100000) * 0.12;
        } else if (recompensa <= 400000) {
            return (recompensa - 200000) * 0.25;
        } else {
            return (recompensa - 400000) * 0.35;
        }
    }

    public double calcularRecompensaNeta(double recompensa) {
        return recompensa - calcularAporteFondo(recompensa) - calcularImpuesto(recompensa);
    }

    public String generarInforme(Caballero c) {
        double aporte = calcularAporteFondo(c.getRecompensa());
        double impuesto = calcularImpuesto(c.getRecompensa());
        double neto = calcularRecompensaNeta(c.getRecompensa());
        return "Nombre: " + c.getNombre() + "\n" +
                "Rango: " + c.getRango() + "\n" +
                "Constelación: " + c.getConstelacion() + "\n" +
                "Nivel de poder: " + c.getNivelPoder() + "\n" +
                "Misión: " + c.getMision() + "\n" +
                "Recompensa: " + c.getRecompensa() + "\n" +
                "Aporte Fondo Santuario: " + aporte + "\n" +
                "Impuesto Reino de Atena: " + impuesto + "\n" +
                "Recompensa neta: " + neto + "\n-------------------------\n";
    }
}
