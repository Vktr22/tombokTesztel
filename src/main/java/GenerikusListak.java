//lista.add("alma");
import java.util.ArrayList;
import java.util.List;
//feltolti 10 2 jegyu szamokkal a listat -- a konstruktor toltse fel
//irj egy metódust - szedjél ki a listából minden páratlan számot(csak páros legyen) úgy, h ne használj másik listát, az eredetiből
//teszt, h 10db-e a lista elemszama?
public class GenerikusListak {


    private List<Integer> lista;
    //private int listaElemszama;       



    public GenerikusListak(List<Integer> lista) {

        //this.listaElemszama = listaElemszama;
        lista = new ArrayList<>();

        feltolt();
        getParos();
    }

    public GenerikusListak() {

    }

    public List<Integer> getLista() {
        return lista;
    }

    private void feltolt() {
        int feltetelszam = 10- lista.size();
        for (int i = feltetelszam; i < 10; i++) {
            int veletlenKetjegyu = (int) (Math.random()*89)+10;
            lista.add(veletlenKetjegyu);
        }
    }

    //irj egy metódust - szedjél ki a listából minden páratlan számot(csak páros legyen) úgy, h ne használj másik listát, az eredetiből

    public List<Integer> getParos() {
        for (int i = lista.size() - 1; i >= 0; i--) {
            if (lista.get(i) % 2 != 0) {    //feltétel másképp
                lista.remove(i);
            }
        }
        return lista;
    }



}
