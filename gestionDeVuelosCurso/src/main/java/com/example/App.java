package com.example;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Stream;

import static java.util.stream.Collectors.*;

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
    			.fechaSalida(LocalDate.of(2026, Month.JULY, LocalDate.now().getDayOfMonth()))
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
    	
    	/* Recorrer la lista de vuelos, recuperar y mostrar el vuelo que tiene más pasajeros:
    	 * Variante #1:
    	 // Optional<Vuelo> significa: “puede haber un vuelo, o puede no haber ninguno”. protege contra pointexceptionNull
    	Optional<Vuelo> optionalVuelo  = vuelos.stream()  // Convierte la lista vuelos en un flujo. Así puedes aplicar operaciones como max, filter, map, etc.
    		.max((v1, v2) -> Integer.valueOf(v1.getPasajeros().size()) 
    				.compareTo(v2.getPasajeros().size())); // Compara el número de pasajeros de v1 con el de v2.
    //Integer.valueOf(...) convierte ese número en un Integer objeto, para poder usar .compareTo(...) y hacer mas funciones u operaciones. de lo contrario seria imposible
    	*/
    	// Variante #2
    			Optional<Vuelo> optionalVuelo = vuelos.stream()
    				    .max(Comparator.comparingInt(v -> v.getPasajeros().size()));
    	
    	if (optionalVuelo.isPresent())
    		System.out.println("El Vuelo que más Pasajeros tiene es : " + optionalVuelo.get());
    	
    	// Recuperar y mostrar el vuelo que tiene el menor precio
    	
    	// EJERCICIO EXTRA: Recuperar y mostrar el vuelo que tiene el menor precio. 

        System.out.println("----- Vuelo más barato -----");

        vuelos.stream()
                   .min(Comparator.comparingDouble(v -> v.getPrecio().doubleValue()))
                   .ifPresent(v -> System.out.println("Destino: " + v.getDestino() + " | Precio: " + v.getPrecio()));
    	
        
        // Punto 1: Cual vuelo esta completo?
        List<Vuelo> vuelosCompleto = vuelos.stream()
        		.filter(v -> v.getPasajeros().size() == v.getTotalPlazas())
        		.toList();
        System.out.println("El vuelo que esta completo es: ");
        vuelosCompleto.forEach(System.out::println);
        
        // Vuelo que sale hoy:
        List<Vuelo> vuelosHoy = vuelos.stream()
        		.filter(v -> v.getFechaSalida().isEqual(LocalDate.now()))
        		.toList();
        System.out.println("Vuelo que sale hoy: " + vuelosHoy);
        
        // punto 3: vuelo de más de 10 horas:
        List<Vuelo> vuelosMasDe10Horas = vuelos.stream()
        		.filter(v -> ChronoUnit.HOURS.between(
        				LocalDateTime.of(v.getFechaSalida(), v.getHoraSalida()),
        				LocalDateTime.of(v.getFechaLlegada(), v.getHoraLlegada())) > 10)
        		.toList();
        System.out.println("Vuelo de más de 10 horas: " + vuelosMasDe10Horas);
        
         // Mismo codigo que el ejercicio 3 solo que ahora en el filtro en vez de poner
                // 10 horas pondremos 24.

                System.out.println("----- Vuelos con un día o más de duración -----");
                vuelos.stream()
                                .filter(v -> v.getDuracionEnHoras() > 23)
                                .forEach(v -> System.out.println("Destino: " + v.getDestino()
                                                + " | Duración: " + v.getDuracionEnHoras() + " horas"));
         
        // Punto 4:       
                
                
                
        // punto 5: Obtener una coleccion que almacene un listado de pasajeros agrupados por el destino del vuelo
         Map<Destino, List<Pasajero>> pasajerosPorDestino =  vuelos.stream()
        		 .collect(toMap(Vuelo::getDestino, Vuelo::getPasajeros));
         
        
        // Punto 6: Crear una colección que almacene los vuelos que estan programados para salir los últimos 10 días
       // del mes en curso
         List<Vuelo> vuelosUltimos10DiasMes = vuelos.stream()
        		 .filter(v -> v.getFechaSalida().with(TemporalAdjusters.lastDayOfMonth()).minusDays(10)
        				 .isBefore(v.getFechaSalida()))
        		 		  .toList();

         System.out.println("Vuelos que salen en los últimos 10 Días del mes: " + vuelosUltimos10DiasMes);
         
         // si queremos considerar el mes en curso para la solución del purto 6:
         List<Vuelo> ultimos10DiasMesActual = vuelos.stream()
        		 .filter(v ->  v.getFechaSalida().with(TemporalAdjusters.lastDayOfMonth()).minusDays(10)
        				 .isBefore(v.getFechaSalida()) && v.getFechaSalida().getMonth().equals(LocalDate.now().getMonth()))
        		 .toList();
        /* Solución de Jorge al punto 6:
         *     LocalDate ultimoDiaMesActual = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
    LocalDate fechaAnterior = ultimoDiaMesActual.minusDays(10);
    SortedMap<LocalDate, List<Vuelo>> vuelosUltimosDias = vuelos.stream().filter(
      v -> {
        LocalDate fecha = v.getFechaSalida();
        return fecha.isEqual(ultimoDiaMesActual) || fecha.isBefore(ultimoDiaMesActual) && fecha.isAfter(
            fechaAnterior);
      }).collect(
          Collectors.groupingBy(
            Vuelo::getFechaSalida,
            TreeMap::new,
            Collectors.toList()
          )
        );         */
         
         // Punto 7: Crear una colección que almacene los pasajeros por genero y por edad
         System.out.println("\nPasajeros ORDENANDOS POR GENERO Y EDAD");
         Map<Genero, Map<Long, List<Pasajero>>> pasajeroPorGeneroYEdad = vuelos.stream()
        		.flatMap(v -> v.getPasajeros().stream())
        		.collect(groupingBy(Pasajero::genero,
        				groupingBy(Pasajero::edad)));
         
         pasajeroPorGeneroYEdad.forEach((genero, mapaEdad) -> {
        	    System.out.println("GÉNERO: " + genero);
        	    mapaEdad.forEach((edad, listaPasajeros) -> {
        	        System.out.println("  Edad " + edad + ": " + listaPasajeros.size() + " pasajeros");
        	        listaPasajeros.forEach(p -> System.out.println("    - " + p));  // o p.toString() custom
        	    });
        	    System.out.println("---");
        	});
         
  // punto 8: Mostrar la colección anterior ordenada por el nombre y los apellidos de los pasajeros en orden natural.
         System.out.println("\nColección ordenada por Nombre  y Apellido en orden Natural");
         pasajeroPorGeneroYEdad.entrySet().forEach(entry -> {
        	 Genero genero = entry.getKey();
         System.out.println("Del Genero: " + genero);
         
         var valor = entry.getValue();
         valor.entrySet().forEach(entry2 -> {
        	 
        	 System.out.println("Con Edad: " + entry2.getKey());
        	 System.out.println("El Listado de pasajeros, ordenadois segun el orden natural es: ");
        	 entry2.getValue().stream().sorted().forEach(System.out::println);
         });
        	 
         });
         
  // Punto 9: Mostrar la colección del punto 7 ordenada en orden alfabético inverso por el primer apellido, sin modificar el orden natural de la clase Pasajero.
         System.out.println("\nEl Listado de pasajeros, ordenados  por el Primer Apellido en  orden inverso: ");
         pasajeroPorGeneroYEdad.entrySet().forEach(entry -> {
        	 Genero genero = entry.getKey();
         System.out.println("Del Genero: " + genero);  //mismo ejercicio 8, solo se cambia la ultima linea
         
         var valor = entry.getValue();
         valor.entrySet().forEach(entry2 -> {
        	 
        	 System.out.println("Con Edad: " + entry2.getKey());
        	 
        	 entry2.getValue().stream()
        	 	   .sorted(Comparator.comparing(Pasajero::primerApellido).reversed()) 
        	 	   .forEach(System.out::println);
         });
    	 
         });
         
   // Punto 10: Obtener una colección que almacene el nombre y el apellido de los pasajeros, agrupado por las horas de duración de su viaje.
         // Esta es una lista donde va un record, entonces en NombreApellidos clic crear record e ingresamos los parametros
         // public record NombreApellidos(String nombre, String primerApellido, String segundoApellido)
         Map<Long, List<NombreApellidos>> nombreApellidosDEPasajerosPorDuracionDelVuelo =  vuelos.stream()
        		 // vamos a la clase Vuelo y ya habiamos creado: Metodo para calculo de horas de viaje, si no crearlo
        		 .collect(groupingBy(Vuelo::getDuracionEnHoras,
        				 flatMapping((Vuelo v) -> v.getPasajeros().stream(),
        						 mapping(p -> new NombreApellidos(p.nombre(),
        								 			p.primerApellido(),
        								 			 p.segundoApellido()),
        								 toList()))));
         System.out.println("\nEl Listado de pasajeros, ordenados  por Horas de Duración del Vuelo: ");
         
    
       /*  Map<Long, List<NombreApellidos>> nombreApellidosDePasajerosPorDuracionDelVuelo = vuelos.stream()
        		 .collect(groupingBy(Vuelo::getDuracionEnHoras, 
        		 flatMapping((Vuelo v) -> v.getPasajeros().stream(), // res del prof.
        		 mapping(p -> new NombreApellidos(p.nombre(),
        		 p.primerApellido(), 
        		 p.segundoApellido()), 
        		 toList()))));*/
    
    // /* Pto 11 */

    	  System.out.println("\nPTO 11 Mostrar el listado de pasajeros ordenado de mayor a menor por la duración del viaje");

    	  Map<Long, List<NombreApellidos>> nombreApellidosDePasajerosPorDuracionDelVueloOrdenado;

    	  nombreApellidosDePasajerosPorDuracionDelVueloOrdenado = new TreeMap<>(Comparator.reverseOrder());

    	  nombreApellidosDePasajerosPorDuracionDelVueloOrdenado
    	  .putAll(nombreApellidosDEPasajerosPorDuracionDelVuelo);

    	  System.out.println(nombreApellidosDePasajerosPorDuracionDelVueloOrdenado);
    	  
    // Punto 12: Recuperar el vuelo que tiene la máxima duración y mostrar sus pasajeros agrupados por género y edad del pasajero
	
    	  Optional<Vuelo> optVuelo = vuelos.stream() //en vuelos estan todos los vuelos por eso arrancamos desde aqui conviertiendolo en flujo
    	  	.max(Comparator.comparingLong(Vuelo::getDuracionEnHoras));// compara el vuelo que tenga la max duración
    	    
    	  	if(optVuelo.isPresent()) {
    	  		Vuelo vueloMaximaDuracion = optVuelo.get();
    	  		
    	  		Map<Genero, Map<Long, List<Pasajero>>> pasPorGeneroYEdad = vueloMaximaDuracion.getPasajeros()
    	  			.stream()
    	  			.collect(groupingBy(Pasajero::genero,
    	  						groupingBy(Pasajero::edad)));
    	  		System.out.println("\nPto 12: Recuperar el vuelo que tiene la máxima duración y mostrar sus pasajeros agrupados por género y edad del pasajero");
    	  		System.out.println(pasPorGeneroYEdad);
    	  	
    // Variante del 12
    	  		System.out.println("\nVariante del 12");
    	  	vuelos.stream()
    	  		.max(Comparator.comparingLong(Vuelo::getDuracionEnHoras))
    	  		.ifPresent(vuelo -> {
    	  			vuelo.getPasajeros().stream()
    	  				.collect(groupingBy(Pasajero::genero,
    	  							groupingBy(Pasajero::edad)))
    	  				.entrySet().forEach(System.out::println);
    	  		});
    	  			
    // Punto 13: Enviar un mensaje a los pasajeros cuyo vuelo saldrá en las próximas 3 horas
    	  	vuelos.stream()
    	  	.filter(v -> LocalDateTime.now()
    	  			.plusHours(3)
    	  			.isAfter(LocalDateTime.of(v.getFechaSalida(), v.getHoraSalida())))
    	  	.flatMap(v -> v.getPasajeros().stream())
    	  	.forEach(p -> System.out.println("Buen viaje " + p.nombre() + " " + p.primerApellido()));
    // esto se lee así: si la hora aumentada en 3 esta después de la hora que agregamos en isAfter = true, entonces este vuelo no saldrá después de las 3 horas
    	  	// y se sacan los pasajeros que piden en una lista de pasajeros
    	  	
   // Pto 14: mismo 13 en 3 dias
    	  	
    	  	
  /* Pto 15: Crear una colección que almacene el listado de pasajeros agrupado por el día en que tiene lugar su vuelo, considerando que el vuelo tiene lugar en el
mes en curso. Al mostrar la colección resultante, mostrar el nombre del día
de la semana en español. */ 
    	 Map<DayOfWeek, List<Pasajero>> pasajerosPorDiaDelVuelo;
    	 
    	pasajerosPorDiaDelVuelo = vuelos.stream()
    		.filter(v -> v.getFechaSalida().getMonth().equals(LocalDate.now().getMonth()))
    	 	.collect(groupingBy(v -> v.getFechaSalida().getDayOfWeek(),
    	 			flatMapping(v -> v.getPasajeros().stream(),
    	 					toList())));
    	  	
    	 // Recorrer el Mapa anterior y mostrar el dia de la semana en que tiene lugar el vuelo en Español
    	 
    	 Locale locale = Locale.of("es", "ES");
    	 
    	 pasajerosPorDiaDelVuelo.entrySet().forEach(entry -> {
    		System.out.println("El día " + entry.getKey()
    				.getDisplayName(TextStyle.FULL, locale)); 
    		
    		System.out.println("Los Pasajeros que vuelan son los siguientes: ");
    		
    		entry.getValue().forEach(System.out::println);
    		
    	 });
    	  	
   // 16.Crear una colección de los vuelos que no están previstos para el mes en curso y
   // 	 mostrar el nombre del mes para el cual está prevista su fecha de salida, en español
    	 System.out.println("\nSolución al Punto 16");
    	 List<Vuelo> vuelosNoEsteMes = vuelos.stream()
    			 .filter(v -> ! v.getFechaSalida().getMonth().equals(LocalDate.now().getMonth()))
    			 .toList();
    	 
    	 vuelosNoEsteMes.forEach(v -> {
    		System.out.println("\nEl Vuelo con destino a " + v.getDestino() + ", sale el mes de: ");
    		System.out.println(v.getFechaSalida().getMonth().getDisplayName(TextStyle.FULL, locale)); 
    	 });
    	 
    	 
    	 
    	 
    	 
    	 
    	  }   		 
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



