import java.util.ArrayList;
import java.util.List;

public class NodoArbolBMas {

    //Atributos.
    private boolean esHoja;
    private List<Integer> llaves;
    private List<NodoArbolBMas> hijos; //Vacía si es una hoja.
    private List<String> datos;
    private NodoArbolBMas link;
    //Métodos.
    //Constructor. Debe modificarse para que el nodo sea capaz de almacenar los datos.
    public NodoArbolBMas(boolean esHoja) {
        if (esHoja) {
            datos = new ArrayList<>();
        } else {
            datos = null;
        }
        link = null;
        this.esHoja = esHoja;
        this.llaves = new ArrayList<>();
        this.hijos = new ArrayList<>();

    } 

    //Getters.
    public boolean esHoja() {
        return esHoja;
    }

    public List<Integer> getLlaves() {
        return llaves;
    }

    public List<NodoArbolBMas> getHijos() {
        return hijos;
    }

    public List<String> getDatos() {
        return datos;
    }
    public NodoArbolBMas getLink() {
        return link;
    }

    //Setters.
    public void setLlaves(List<Integer> llaves) {
        this.llaves = llaves;
    }

    public void setHijos(List<NodoArbolBMas> hijos) {
        this.hijos = hijos;
    }

    public void setLink(NodoArbolBMas link) {
        this.link = link;
    }

    public void setDatos(List<String> datos) {
        this.datos = datos;
    }
}