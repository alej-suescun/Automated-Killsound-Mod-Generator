/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alejsuescun.killsoundgenerator.modelo;

import java.awt.Component;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;
import javax.swing.JFileChooser;

/**
 * Clase con varios metodos estaticos para trabajar con archivos y carpetas
 * usa java.io y java.nio
 * @author alejSuescun
 */
public class ArchivosManager {

    /**
     * Metodo para generar un archivo txt basico sin UFT_8
     * @param path String que direccione a donde se quiere crear el archivo
     * @param title String con el titulo del archivo (Sin el .txt)
     * @param content String con el contenido del TXT
     */
    public static void crearArchivoTXT(String path, String title, String content) throws IllegalArgumentException{
        final String EXTENSION = ".txt";
        Path pathFinal;
        if (path.isBlank()) {
            throw new IllegalArgumentException("\tLa ruta proporcionada no puede estar vacia!");
        }
        
        if (!isGoodStringForFile(title)) {
            throw new IllegalArgumentException("\tEl titulo no puede estar vacio o no cumple los requisitos!");
        }
        
        pathFinal = Path.of(path, (title.concat(EXTENSION)));
        
        try {
            File archivoTXT = new File(pathFinal.toString());
            archivoTXT.createNewFile();
            
            try (BufferedWriter txtBW = new BufferedWriter(new FileWriter(archivoTXT))) {
                txtBW.write(content);
                System.out.println("\tSe creo el archivo \""+title+".txt\" en: \""+path+"\"");
            } catch (Exception e) {
                System.err.println("\tNo se pudo en escribir en: \""+pathFinal.toString()+"\", lo siguiente: \n\""
                        + content+"\"");
            }
        } catch (IOException e) {
            System.err.println(
                    "\tNo se pudo crear el documento de texto en: \""+pathFinal.toString()+"\"");
        }
    }
    
    /**
     * Metodo para crear carpetas
     * @param pathBase String con la ruta base de donde quiere crear las carpetas
     * @param nombreCarpetasArray Array de string con el nombre de las carpetas, estando de 0 a x el orden
     * @throws java.io.FileNotFoundException
     */
    public static void crearCarpetas(String pathBase, String[] nombreCarpetasArray) throws IllegalArgumentException, FileNotFoundException{
        if (pathBase.isBlank()) {
            throw new IllegalArgumentException("La ruta no puede estar vacia!");            
        }
        
        if (!verificarCarpetas(pathBase)) {
            throw new FileNotFoundException("La ruta base no existe!"); // No encontre de directorio cff
        }
        
        if (nombreCarpetasArray.length == 0) {
            throw new IllegalArgumentException("No se proporciono ninguna carpeta nueva!");
        }
        
        String[] nombreCarpetasArrayCorregido = new String[nombreCarpetasArray.length];
        for (int i = 0; i < nombreCarpetasArray.length; i++) {
            String nombreCarpeta = nombreCarpetasArray[i];
            if (isGoodStringForFile(nombreCarpeta)) {
                nombreCarpetasArrayCorregido[i] = nombreCarpeta;
            } else {
                System.err.println("El nombre \""+nombreCarpeta+"\" no es valido para una carpeta!");
            }
        }

        Path pathCarpetas = Path.of(nombreCarpetasArrayCorregido[0], Arrays.copyOfRange(nombreCarpetasArray, 1, nombreCarpetasArray.length));
        Path pathFull = Path.of(pathBase, pathCarpetas.toString());
        File carpetas = new File(pathFull.toString());
        if (carpetas.mkdirs()) {
            System.out.println("Se crearon las carpetas: \""+pathCarpetas.toString()+"\" en: \""+
                    pathBase+"\"");
        }
    }
    
    /**
     * Metodo para crear carpetas
     * @param PathBase String con la ruta base de la carpeta
     * @param nombreCarpeta Nombre de las carpetas
     * @throws IllegalArgumentException
     * @throws FileNotFoundException 
     */
    public static void crearCarpetas(String PathBase, String nombreCarpeta) throws IllegalArgumentException, FileNotFoundException{
        String[] nombreCarpetasArray = new String[1];
        
        if (!isGoodStringForFile(nombreCarpeta)) {
            System.err.println("El nombre \""+nombreCarpeta+"\" no es valido para una carpeta!");
            throw new IllegalArgumentException("El string no es valido para una carpeta");
        }
        
        nombreCarpetasArray[0] = nombreCarpeta;
        
        crearCarpetas(PathBase, nombreCarpetasArray);
    }
    
    /**
     * Metodo para verficar que existan carpetas usando Files.exists
     * @param path String con la direccion de las carpetas
     * @return booleano true si hay carpetas
     */
    public static boolean verificarCarpetas(String path) throws IllegalArgumentException{
        if (path.isBlank()) {
            throw new IllegalArgumentException("La ruta no puede estar vacia!");
        }
        
        try {
            Path pathCarpeta = Paths.get(path);
            return Files.exists(pathCarpeta) && Files.isDirectory(pathCarpeta);
        } catch (Exception e) {
            System.err.println("Ocurrio un error inesperado a la hora de verificar: \""+path+
                    "\"");
            return false;
        }
    }
    
    /**
     * Metodo para verficar que existan carpetas usando Files.exists
     * Concatenando la ruta base con una carpeta
     * @param pathBase String con la ruta base
     * @param nombreCarpeta String con el nombre de la carpeta
     * @return booleano true si hay carpetas
     */
    public static boolean verificarCarpetas(String pathBase, String nombreCarpeta){
        return verificarCarpetas(Path.of(pathBase, nombreCarpeta).toString());
    }
    
    
    /**
     * Metodo para abrir el selector de archivos de java
     * @param parent JFrame para que se pegue el JFileCHooser (VentanaPrincipal)
     * @return String con la ruta seleccionada por el usuario
     */
    public static String pedirRutaChooser(Component parent){
        String ruta = null;
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY); //Solo seleccionar carpeta
        
        int op = chooser.showDialog(parent, "Seleccionar");
        
        if (op == JFileChooser.APPROVE_OPTION) {
            ruta = chooser.getSelectedFile().getAbsolutePath();
            System.out.println("Ruta seleccionada: \""+ruta+"\"");
        } else {
            System.out.println("No se selecciono ninguna ruta");
        }
        
        return ruta;
    }
    
    /**
     * Metodo para abrir el selector de archivos de java
     * @param parent JFrame para que se pegue el JFileCHooser (VentanaPrincipal)
     * @return String con la ruta seleccionada por el usuario
     */
    public static File[] pedirRutaChooserVariosArchivos(Component parent){
        File[] ruta = null;
        JFileChooser chooser = new JFileChooser();
        chooser.setMultiSelectionEnabled(true); //Seleccionar varios archivos
        
        int op = chooser.showDialog(parent, "Seleccionar");
        
        if (op == JFileChooser.APPROVE_OPTION) {
            ruta = chooser.getSelectedFiles();
            System.out.println("Archivos seleccionados: ");
            for (File file : ruta) {
                System.out.println("    \""+file.getAbsolutePath()+"\"");
            }
        } else {
            System.out.println("No se selecciono ningun archivo");
        }
        
        return ruta;
    }
    
    /**
     * Metodo para abrir el selector de archivos de java
     * @param parent JFrame para que se pegue el JFileCHooser (VentanaPrincipal)
     * @param carpeta
     * @return String con la ruta seleccionada por el usuario
     */
    public static File[] pedirRutaChooserVariosArchivos(Component parent, boolean carpeta){
        if (!carpeta) {
            return pedirRutaChooserVariosArchivos(parent);
        }
        File[] ruta = null;
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY); //Solo seleccionar carpeta
        
        int op = chooser.showDialog(parent, "Seleccionar");
        
        if (op == JFileChooser.APPROVE_OPTION) {
            File carpetaSelec = chooser.getSelectedFile();
            System.out.println("Carpeta seleccionada \""+carpetaSelec.getAbsolutePath()+"\"");
            // miramos la carpeta con Files.walk (Java 8 para en adelante)
            // lo use pq era mas moderno
            ArrayList<File> arrayList = new ArrayList<>(1);

            try (Stream<Path> stream = Files.walk(carpetaSelec.toPath())) {
                stream.filter(Files::isRegularFile).map(Path::toFile).forEach(file -> {
                    System.out.println("    Archivo encontrado \""+file.getAbsolutePath()+"\"");
                    arrayList.add(file);
            });
            ruta = arrayList.toArray(File[]::new);
            } catch (IOException e) {
                System.out.println("Sucedio un error mientras se miraban los archivos de la carpeta");
            }
        } else {
            System.out.println("No se selecciono ningun archivo");
        }
        
        return ruta;
    }
    
    /**
     * Metodo para copiar y pegar archivos
     * @param pathArchivoOld String de donde esta el archivo
     * @param pathArchivoNew String de hacia donde mover el archivo
     */
    public static void copiarYpegarArchivo(String pathArchivoOld, String pathArchivoNew){
        System.out.println("    Copiando el archivo \""+pathArchivoOld+"\" en \""+pathArchivoNew+"\"");
        try {
            Path sourceFile  = Paths.get(pathArchivoOld);
            Path targetFile  = Paths.get(pathArchivoNew);
            
            Files.copy(sourceFile, targetFile, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("        Se copio el archivo \""+pathArchivoOld+"\" en \""+pathArchivoNew+"\"");
        } catch (IOException ex) {
            System.err.println("    No se pudo copiar archivo \""+pathArchivoOld+"\" en \""+pathArchivoNew+"\"");
        }

    }
    
    /**
     * Metodo para copiar y pegar un recurso del programa hacia otro lado
     * @param pathRecurso String de donde esta el recurso
     * @param pathArchivoNew String de hacia donde mover el archivo
     */
    public static void copiarYpegarRecurso(String pathRecurso, String pathArchivoNew){
        System.out.println("\tCopiando el recurso \""+pathRecurso+"\" en \""+pathArchivoNew+"\"");
        try {
            InputStream recurso = ArchivosManager.class.getResourceAsStream(pathRecurso);
            if (recurso == null) {
                System.err.println("\t\tNo se encontro el recurso: \""+pathRecurso+"\"");
                throw new IOException();
            }
            Path targetFile  = Paths.get(pathArchivoNew);
            
            Files.copy(recurso, targetFile, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("\tSe copio el recurso \""+pathRecurso+"\" en \""+pathArchivoNew+"\"");
        } catch (IOException ex) {
            System.err.println("\tNo se pudo copiar el recurso \""+pathRecurso+"\" en \""+pathArchivoNew+"\"");
        }

    }
    
    /**
     * Metodo que concatena dos rutas sin importar el sistema operativo
     * @param ruta1 String con la primera parte de la ruta
     * @param ruta2 String con la segunda parte de la ruta
     * @return String con las dos rutas concatenadas
     */
    public static String concatDosRutas(String ruta1, String ruta2){
        return Path.of(ruta1, ruta2).toString();
    }
    
    /**
     * Comparar dos strings para poder ordenarlos alfabeticamente incluyendo los numeros
     * @param a String 1
     * @param b String 2
     * @return entero, negativo si a va antes q b, 0 si son equivalente o
     * positivo si a va despues de b
     */
    public static int compararNatural(String a, String b) {
        int i = 0, j = 0;
        while (i < a.length() && j < b.length()) {
            char ca = a.charAt(i);
            char cb = b.charAt(j);

            if (Character.isDigit(ca) && Character.isDigit(cb)) {
                int inicioA = i, inicioB = j;
                while (i < a.length() && Character.isDigit(a.charAt(i))) i++;
                while (j < b.length() && Character.isDigit(b.charAt(j))) j++;

                java.math.BigInteger na = new java.math.BigInteger(a.substring(inicioA, i));
                java.math.BigInteger nb = new java.math.BigInteger(b.substring(inicioB, j));
                int cmp = na.compareTo(nb);
                if (cmp != 0) return cmp;
            } else {
                int cmp = Character.compare(Character.toLowerCase(ca), Character.toLowerCase(cb));
                if (cmp != 0) return cmp;
                i++;
                j++;
            }
        }
        return Integer.compare(a.length() - i, b.length() - j);
    }
    
    
    /**
     * Metodo para verificar si es string es valido para el titulo de un archivo
     * revisando que no tenga ninguno de los siguientes caracteres: /\|:*?"<>
     * @param str El string
     * @return booleano true si esta bien
     */
    public static boolean isGoodStringForFile(String str){
        return (!str.isBlank() && !str.matches(".*[/\\\\|:*?\"<>].*"));
    }
}
