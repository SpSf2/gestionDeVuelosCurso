package com.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import lombok.Builder;

@Builder
public record Pasajero(String nombre, String primerApellido, String segundoApellido, LocalDate fechaNacimiento,
		Genero genero ) implements Comparable<Pasajero> {
	
	public long edad() {

		return ChronoUnit.YEARS.between(fechaNacimiento,
		LocalDate.now());
		}

	@Override
	public int compareTo(Pasajero pasajero) {
		int cmpPrimerApellido = primerApellido.compareTo(pasajero.primerApellido());
		int cmpSegundoApellido = segundoApellido.compareTo(pasajero.segundoApellido());
		int cmpNombre = nombre.compareTo(pasajero.nombre());
		return cmpPrimerApellido != 0 ? cmpPrimerApellido :
			cmpSegundoApellido != 0 ? cmpSegundoApellido : cmpNombre;
	}
}
