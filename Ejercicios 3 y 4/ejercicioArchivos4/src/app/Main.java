/*************************************************************************************************
ARCHIVO		: Main.java
FECHA		: 16/10/2025
DESCRIPCIÓN	: 
*************************************************************************************************/

package app;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        File archivo = seleccionarArchivo();

        while (archivo == null || !archivo.exists() || !archivo.isFile()) {
            JOptionPane.showMessageDialog(null, "❌ Archivo inválido. Por favor seleccione un archivo válido.");
            archivo = seleccionarArchivo();
        }

        analizarArchivo(archivo);
    }

    // Método para abrir el JFileChooser y seleccionar archivo
    private static File seleccionarArchivo() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccione un archivo de texto");
        int resultado = chooser.showOpenDialog(null);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile();
        } else {
            JOptionPane.showMessageDialog(null, "No se seleccionó ningún archivo. El programa terminará.");
            System.exit(0);
            return null;
        }
    }

    // Método principal de análisis del archivo
    private static void analizarArchivo(File archivo) {
        int totalLineas = 0;
        int totalPalabras = 0;
        int totalCaracteres = 0;
        Map<String, Integer> frecuenciaPalabras = new HashMap<>();

        Pattern patronPalabra = Pattern.compile("[\\p{L}\\p{N}]+"); // Palabras = letras o dígitos

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                totalLineas++;

                // Contar caracteres (sin saltos de línea)
                totalCaracteres += linea.length();

                // Buscar palabras con regex
                Matcher matcher = patronPalabra.matcher(linea);
                while (matcher.find()) {
                    String palabra = matcher.group().toLowerCase(); // minúsculas para evitar duplicados
                    totalPalabras++;

                    frecuenciaPalabras.put(palabra, frecuenciaPalabras.getOrDefault(palabra, 0) + 1);
                }
            }

            // Mostrar resultados
            System.out.println("\n===== RESULTADOS DEL ANÁLISIS =====");
            System.out.println("📄 Archivo: " + archivo.getName());
            System.out.println("📏 Total de líneas: " + totalLineas);
            System.out.println("📝 Total de palabras: " + totalPalabras);
            System.out.println("🔡 Total de caracteres (sin contar fin de línea): " + totalCaracteres);

            double promedio = (totalLineas > 0) ? (double) totalPalabras / totalLineas : 0;
            System.out.printf("📊 Promedio de palabras por línea: %.2f\n", promedio);

            // Mostrar palabras más frecuentes
            mostrarPalabrasFrecuentes(frecuenciaPalabras);

        } catch (FileNotFoundException e) {
            System.out.println("❌ Archivo no encontrado: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("❌ Error al leer el archivo: " + e.getMessage());
        }
    }

    // Método para mostrar las palabras más frecuentes
    private static void mostrarPalabrasFrecuentes(Map<String, Integer> frecuenciaPalabras) {
        if (frecuenciaPalabras.isEmpty()) {
            System.out.println("⚠️ No se encontraron palabras en el archivo.");
            return;
        }

        // Ordenar por frecuencia descendente
        List<Map.Entry<String, Integer>> lista = new ArrayList<>(frecuenciaPalabras.entrySet());
        lista.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        // Encontrar la frecuencia máxima
        int maxFrecuencia = lista.get(0).getValue();

        System.out.println("\n🔥 Palabras más frecuentes:");
        for (Map.Entry<String, Integer> entrada : lista) {
            if (entrada.getValue() == maxFrecuencia) {
                System.out.println(" - \"" + entrada.getKey() + "\" aparece " + entrada.getValue() + " veces");
            } else {
                break;
            }
        }
    }
}