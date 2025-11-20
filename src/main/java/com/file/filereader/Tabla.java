package com.file.filereader;
import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
//import java.util.Scanner; perteneciente a la logica anterior al intentar hacerlo reutilizable

public class Tabla {
	    public List<String[]> leerArchivos(int nfilas) throws Exception {
	        List<String> arrayDatos = new ArrayList<>();
	        try (CSVReader cr = new CSVReader(new FileReader("Productos.csv"))) {
	            String[] columnas;
	            cr.readNext();

	            while ((columnas = cr.readNext()) != null) {
	                String[] datosFila;
	                //perdi mi codigo original porque no se guardo bien asi que hay modificaciones mas complicadas que tuve que sacar a partir de lo que quedo
	                if (columnas.length == 1 && columnas[0].contains(",")) {
	                    String datoSolo = columnas[0];
	                    //Separa bien las cabeceras. si comienza con comillas y termina con comillas las quita restandole el largo.
	                    if (datoSolo.startsWith("\"") && datoSolo.endsWith("\"")) {
	                        datoSolo = datoSolo.substring(1, datoSolo.length() - 1);
	                    }

	                    //Repaseo. La logica anterior era usar un slice y un split para saltearse en el array los elementos y reemplazarlos.
	                    try (CSVReader innerReader = new CSVReader(new StringReader(datoSolo))) {
	                        datosFila = innerReader.readNext();
	                    }

	                } else {
	                	//Si falla se vuelve a intentar
	                    datosFila = columnas;
	                }

	                //Como el while
	                if (datosFila != null) {
	                    for (int i = 0; i < datosFila.length; i++) {

	                        //Si el tamaño del array se pasa en la iteracion numero 6(osea cuando vaya en la columna 7) se omite
	                        if (datosFila.length >= 15 && i == 6) {
	                            continue;
	                        }

	                        //Si por alguna razon como es el caso hay un espacio entre comas que no tenga nada se le agrega un espacio como elemento del arrayt
	                        String arrayNuevo = (datosFila[i] != null) ? datosFila[i].trim() : "";
	                        arrayDatos.add(arrayNuevo);
	                    }
	                }
	            }

	        } catch (Exception e) {
	            System.err.println("un error");
	        }
	        //Convierte la lista en arrays separados que se van juntando como si fueran filas.
	        String[] conjunto = arrayDatos.toArray(new String[0]);
	        List<String[]> grupos = new ArrayList<>();
	        for (int i = 0; i < conjunto.length; i += nfilas) {
	            int fin = Math.min(i + nfilas, conjunto.length);
	            grupos.add(Arrays.copyOfRange(conjunto, i, fin));
	        }

	        return grupos;
	    }
	    
	    public void imprimirArrays(int nfilas) {
	        try {
	            List<String[]> listaDeArrays = leerArchivos(nfilas);
	            System.out.println("Todos los arrays");
	            
	            int contadorGrupo = 0;
	            for (String[] grupo : listaDeArrays) {
	                String grupoCompleto = Arrays.toString(grupo);
	                System.out.println("Array " + contadorGrupo + " (size " + grupo.length + "): " + grupoCompleto);
	                contadorGrupo++;
	            }
	        } catch (Exception e) {
	            System.err.println("Error");
	        }
	    }
	    
	    public void detectarTipo(int nfilas) { 
	        List <String[]> listaDeGrupos;
	        try {
	            listaDeGrupos = leerArchivos(nfilas);
	        } catch (Exception e) {
	            System.err.println("Error al leer los archivos en detectarTipo: " + e.getMessage());
	            return;
	        }
	        
	        System.out.println("Tipos de Productos:");
	        //otro contador
	        int contadorGrupo = 0;
	        for (String[] grupoCompleto : listaDeGrupos) {
	             String tipoElemento = grupoCompleto[1].trim();
	             System.out.println("Grupo " + contadorGrupo + " (Tipo): " + tipoElemento);
	                
	            }
	            contadorGrupo++;
	        }
	    
	    public void clasificadorElementos(int nfilas) {
	        List<String[]> listaDeGrupos;
	        //Reciclacion de la logica de todas las funciones que hice
	        try {
	            listaDeGrupos = leerArchivos(nfilas);
	        } catch (Exception e) {
	            System.err.println("Error");
	            return;
	        }
	        //Contadores
	        int contadorItem = 0;
	        int contadorProducts = 0;
	        
	        //Ciclo que itera cada elemento y lo iguala a la palabra especifica. Dependiendo de la palabra suma uno al contador
	        for (String[] grupoCompleto : listaDeGrupos) {
	                String tipoElemento = grupoCompleto[1].trim();               
	                if ("PRODUCT".equalsIgnoreCase(tipoElemento)) {
	                    contadorProducts++;
	                
	                } else if ("ITEM".equalsIgnoreCase(tipoElemento)) {
	                    contadorItem++;
	                }
	        }
	        System.out.println("Numero de Productos" + contadorProducts);
	        System.out.println("Numero de Items" + contadorItem);
	    }
	    
	    public static void main(String[] args) {
	    	//variable que estableci porque vi el excel del .csv
	        int nfila = 14; 
	        //genera una instancia de clase
	        Tabla tablita = new Tabla();
	        //Funciones del objeto
	        tablita.imprimirArrays(nfila);
	        tablita.detectarTipo(nfila);
	        tablita.clasificadorElementos(nfila);
	        
	 
	    }
	}

