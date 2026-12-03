/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallerreparacion;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 *
 * @author santi
 */

public class Taller {

    private ArrayList<Equipo> lista = new ArrayList<>();

    public void agregar(Equipo nuevo) throws TallerException {
        if (nuevo.cliente == null || nuevo.cliente.trim().isEmpty()
                || nuevo.modelo == null || nuevo.modelo.trim().isEmpty()) {
            throw new TallerException("El cliente y el modelo no pueden estar vacíos.");
        }

        if (nuevo.costoBase <= 0) {
            throw new TallerException("El costo base debe ser mayor a 0.");
        }

        for (Equipo e : lista) {
            if (e.getFolio() == nuevo.getFolio()) {
                throw new TallerException("Ese folio ya existe.");
            }
        }

        lista.add(nuevo);
        guardarArchivo("data/ordenes.csv");
    }

    public void mostrarTodo() {
        if (lista.isEmpty()) {
            System.out.println("No hay órdenes registradas.");
            return;
        }
        for (Equipo e : lista) {
            System.out.println(e.info());
        }
    }

    public Equipo buscar(int folio) throws TallerException {
        for (Equipo e : lista) {
            if (e.getFolio() == folio) {
                return e;
            }
        }
        throw new TallerException("No existe ninguna orden con el folio #" + folio);
    }

    public void cargarArchivo(String ruta) {
        File archivo = new File(ruta);
        if (!archivo.exists()) {
            System.out.println("Archivo no encontrado, se creará al guardar la primera orden.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] d = linea.split(",");
                int folio = Integer.parseInt(d[1].trim());
                String cliente = d[2].trim();
                String modelo = d[3].trim();
                double base = Double.parseDouble(d[4].trim());

                if (d[0].trim().equalsIgnoreCase("CELULAR")) {
                    boolean pantalla = Boolean.parseBoolean(d[5].trim());
                    agregar(new Celular(folio, cliente, modelo, base, pantalla));
                } else {
                    double pieza = Double.parseDouble(d[5].trim());
                    agregar(new Laptop(folio, cliente, modelo, base, pieza));
                }
            }
            System.out.println("Archivo cargado con éxito.");
        } catch (IOException | TallerException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Aviso al cargar archivo: " + e.getMessage());
        }
    }

    public void guardarArchivo(String ruta) {
        try {
            File archivo = new File(ruta);
            if (archivo.getParentFile() != null) {
                archivo.getParentFile().mkdirs();
            }

            try (PrintWriter pw = new PrintWriter(new FileWriter(archivo))) {
                for (Equipo e : lista) {
                    if (e instanceof Celular) {
                        Celular c = (Celular) e;
                        pw.println("CELULAR," + c.folio + "," + c.cliente + "," + c.modelo + "," + c.costoBase + "," + c.isCambioPantalla());
                    } else if (e instanceof Laptop) {
                        Laptop l = (Laptop) e;
                        pw.println("LAPTOP," + l.folio + "," + l.cliente + "," + l.modelo + "," + l.costoBase + "," + l.getCostoPieza());
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error al guardar en el archivo: " + e.getMessage());
        }
    }
}