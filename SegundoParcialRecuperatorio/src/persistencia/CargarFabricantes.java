
package persistencia;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import models.Fabricante;


public class CargarFabricantes {

    public static List<Fabricante> cargar() throws IOException {
        List<Fabricante> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("fabricantes.csv"))) {
            br.readLine();
            String linea;

            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    String[] partes = linea.split(",", -1);

                    if (partes.length != 5) {
                        throw new IOException("Fila CSV incorrecta");
                    }
                    lista.add(new Fabricante(Integer.parseInt(partes[0]), partes[1], partes[2], Integer.parseInt(partes[3]), partes[4]));
                }
            }
            return lista;
        }
    }
}

