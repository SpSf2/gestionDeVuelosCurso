package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) {
        // PUNTO A)
    	List<Vuelo> vuelos = new ArrayList<Vuelo>();
    	// para todos lo vuelos creamos una lista de espera de 10 pasajeros
    	
    	List<Pasajero> listaEspera = Arrays.asList(
    			
    			Pasajero.builder()
                     .nombre("Jorge")
                     .primerApellido("Alborch")
                     .segundoApellido("Villar")
                     .fechaNacimiento(LocalDate.of(1973, Month.JULY, 23))
                     .genero(Genero.HOMBRE)
                     .build(),
                     
                Pasajero.builder()
                     .nombre("Andres")
                     .primerApellido("Alonso")
                     .segundoApellido("Pelaez")
                     .fechaNacimiento(LocalDate.of(1993, Month.JULY, 10))
                     .genero(Genero.HOMBRE)
                     .build(),
                     
                Pasajero.builder()
                     .nombre("jeronimo")
                     .primerApellido("Arenal")
                     .segundoApellido("Gomez")
                     .fechaNacimiento(LocalDate.of(1968, Month.SEPTEMBER, 7))
                     .genero(Genero.HOMBRE)
                     .build(), 
                     
                Pasajero.builder()
                     .nombre("Carolina")
                     .primerApellido("Garzon")
                     .segundoApellido("Becerra")
                     .fechaNacimiento(LocalDate.of(2001, Month.JUNE, 7))
                     .genero(Genero.HOMBRE)
                     .build(),      
                           
                Pasajero.builder()
                     .nombre("Alberto")
                     .primerApellido("Gonzalez")
                     .segundoApellido("Sanchez")
                     .fechaNacimiento(LocalDate.of(1999, Month.NOVEMBER, 22))
                     .genero(Genero.HOMBRE)
                     .build(),      
                     
                Pasajero.builder()
                     .nombre("Javier")
                     .primerApellido("Gonzalez")
                     .segundoApellido("Sanchez")
                     .fechaNacimiento(LocalDate.of(1995, Month.MARCH, 15))
                     .genero(Genero.HOMBRE)
                     .build(),      
                     
                Pasajero.builder()
                     .nombre("Daniel")
                     .primerApellido("Gonzalez")
                     .segundoApellido("Pereira")
                     .fechaNacimiento(LocalDate.of(1999, Month.APRIL, 30))
                     .genero(Genero.HOMBRE)
                     .build(),   
                     
                Pasajero.builder()
                     .nombre("Duglas")
                     .primerApellido("Gonzalez")
                     .segundoApellido("Villamizar")
                     .fechaNacimiento(LocalDate.of(1975, Month.JANUARY, 11))
                     .genero(Genero.HOMBRE)
                     .build(),      
                     
                Pasajero.builder()
                     .nombre("Javier")
                     .primerApellido("Jurado")
                     .segundoApellido("Moran")
                     .fechaNacimiento(LocalDate.of(2001, Month.JUNE, 29))
                     .genero(Genero.HOMBRE)
                     .build(),      
                     
                Pasajero.builder()
                     .nombre("Jorge")
                     .primerApellido("Pascual")
                     .segundoApellido("Ramirez")
                     .fechaNacimiento(LocalDate.of(1984, Month.DECEMBER, 1))
                     .genero(Genero.HOMBRE)
                     .build(),
                     
                Pasajero.builder()
                     .nombre("Rodrigo")
                     .primerApellido("Rivero")
                     .segundoApellido("Fernandez")
                     .fechaNacimiento(LocalDate.of(1977, Month.OCTOBER, 19))
                     .genero(Genero.HOMBRE)
                     .build()     
                     
                               
    			);
    	
    	//Vuelo a Valencia
    	Vuelo vuelo1 = Vuelo.builder()
    			.destino(Destino.VAL)
    			.precio(new BigDecimal(150.00))
    			.fechaSalida(LocalDate.of(2026, Month.MAY, LocalDate.now().getDayOfMonth()))
				.horaSalida(LocalTime.of(15,30))
				.fechaLlegada(LocalDate.of(2026, Month.MAY, LocalDate.now().getDayOfMonth()))
				.horaLlegada(LocalTime.of(15,30))
				.totalPlazas(3)
				.build();
    	
    	//lista de pasajeros del vuelo 1. Se utilizará el metodo add para meter pasajeros aqui
    	List<Pasajero> pasajerosVuelo1 = new ArrayList<Pasajero>();
    	
    	// este es el metodo refactorizado.  Le hemos pasado todo lo que esta en parentesis que esta en el codigo abajo de los print
    	// el cual fue generado en la refactorización que hicimos
    	crearListadoPasajeros(listaEspera, vuelo1, pasajerosVuelo1, vuelos);
    	vuelos.add(vuelo1);
    	
    	System.out.println("\nLista de Pasajeros del Vuelo 1");
    	pasajerosVuelo1.forEach(System.out::println);
    	
    	//Vuelo a Barcelona
    	Vuelo vuelo2 = Vuelo.builder()
    			.destino(Destino.BAR)
    			.precio(new BigDecimal(170.00))
    			.fechaSalida(LocalDate.of(2026, Month.MAY, LocalDate.now().getDayOfMonth()))
				.horaSalida(LocalTime.of(14,30))
				.fechaLlegada(LocalDate.of(2026, Month.MAY, LocalDate.now().getDayOfMonth()))
				.horaLlegada(LocalTime.of(23,30))
				.totalPlazas(3)
				.build();
    	
    	//lista de pasajeros del vuelo 2. 
    	    	List<Pasajero> pasajerosVuelo2 = new ArrayList<Pasajero>();
    	// Se invoca al metodo refactorizado con los datos del vuelo 2
    	crearListadoPasajeros(listaEspera, vuelo2, pasajerosVuelo2, vuelos);
    	vuelos.add(vuelo2);
    	
    	System.out.println("\nLista de Pasajeros del Vuelo 2");
    	pasajerosVuelo2.forEach(System.out::println);
    	
    	Vuelo vuelo3 = Vuelo.builder()
    			.destino(Destino.POR)
    			.precio(new BigDecimal(270.00))
    			.fechaSalida(LocalDate.of(2026, Month.MAY, 
    			(LocalDate.now().getDayOfMonth())).plusDays(1))
    			.horaSalida(LocalTime.of(14, 30))
    			.fechaLlegada(LocalDate.of(2026, Month.MAY, 
    			(LocalDate.now().getDayOfMonth())).plusDays(2))
    			.horaLlegada(LocalTime.of(23, 45))
    			.totalPlazas(3)
    			.build();

    			List<Pasajero> pasajerosVuelo3 = new ArrayList<Pasajero>();

    			crearListadoPasajeros(listaEspera, vuelo3, pasajerosVuelo3, vuelos);
    			vuelos.add(vuelo3);

    			// Imprimimos la lista de pasajeros del Vuelo 3

    			System.out.println("\nLista de Pasajeros del Vuelo 3");
    			pasajerosVuelo3.forEach(System.out::println);
    	
    	
    	
    	
    }	
       
    
        
    
    /*
    // Este es el código que se generó con la refactorización
	private static void crearListadoPasajeros(List<Pasajero> listaEspera, Vuelo vuelo,
			List<Pasajero> pasajerosVuelo) {
		while (pasajerosVuelo.size() <= vuelo.getTotalPlazas() -1) { //se resta 1 porque empieza en 0 y termina en 3 osea 4
    		
    		int indiceAleatorio = (int) (Math.random() * listaEspera.size() - 1);
    		
    		Pasajero p = listaEspera.get(indiceAleatorio);
    		
    		//Comprobar que el pasajero p no esta en la lista de espera:
    		if (!pasajerosVuelo.contains(p)) {
    			pasajerosVuelo.add(p);// y agregarlo a la lista antes de agregarlo al vuelo
    		}
    	}
	// Agregar listado de pasajeros al vuelo que sea
	vuelo.setPasajeros(pasajerosVuelo);
	// se ha modificado el metodo para que solo se cambie la variable vuelo1 en todos los sitios y se agregue el vuelo siguiente a agregar
	// ejm: vuelo3, 3 en todas las palabras vuelo, Vuelo, se ejecuta el codigo y el vuelo3 recibe los pasajeros. Asi para cada vez que 
	// agregue un vuelo  */
    
    // Modificación del metodo refactorizado para que no se repitan los pasajeros en los diferentes vuelos y que aleatoriamente se puedan
    // agregar menos pasajeros de los que el vuelo admite
    
    /* Solución de Dani buena para su código. porque a partir de una array, la lista resultante es de tamaño fijo, puedes cambiar 
     * elementos pero no puedes cambiar el tamaño, osea no se puede eliminar campos, registros, etc. 
	    private static void crearListadoPasajeros(List<Pasajero> listaEspera, Vuelo vuelo,
	            List<Pasajero> pasajerosVuelo) {
	    int numPasajeros = (int) (Math.random() * vuelo.getTotalPlazas()) + 1;
	    while (pasajerosVuelo.size() < numPasajeros) {
	            
	            int indiceAleatorio = (int) (Math.random() * listaEspera.size());
	            Pasajero pasajeroAleatorio = listaEspera.get(indiceAleatorio);
	            pasajerosVuelo.add(pasajeroAleatorio);
	            listaEspera.remove(indiceAleatorio);
	    }
	    //Agregar listado de pasajeros resultante al vuelo. 
	    vuelo.setPasajeros(pasajerosVuelo); */
    			
    /* Solucion del Profesor y la Jorge Pascual, implica pasar como parametro al metodo siguiente
	 * la lista con los vuelos construidos hasta el momento de la llamada al metodo */

	private static void crearListadoPasajeros(List<Pasajero> listaEspera, Vuelo vuelo,
			List<Pasajero> pasajerosVuelo, List<Vuelo> vuelos) {
		
		int numPasajeros = (int) (Math.random() * vuelo.getTotalPlazas()) + 1;
		
		while (pasajerosVuelo.size() < numPasajeros) {

			int indiceAleatorio = (int) (Math.random() * listaEspera.size());
			Pasajero pasajeroAleatorio = listaEspera.get(indiceAleatorio);
			
			// Comprobar que el pasajero obtenido aleatoriamente de la lista de Espera 
			// no este en ninguna de las listas de pasajero de la lista de vuelos
			
			boolean pasajeroExistenteEnAlgunVueloYa =  vuelos.stream()
					.flatMap(v -> v.getPasajeros().stream())
					.anyMatch(pasajero -> pasajero.equals(pasajeroAleatorio));
			
			if (pasajerosVuelo.contains(pasajeroAleatorio) == false && 
					pasajeroExistenteEnAlgunVueloYa == false) {
				pasajerosVuelo.add(pasajeroAleatorio);
			}
			
		}
		
		// Agregar listado de pasajeros resultante al vuelo.
		vuelo.setPasajeros(pasajerosVuelo);
	}
}



