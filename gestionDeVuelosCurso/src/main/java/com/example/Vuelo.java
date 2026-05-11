package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

public class Vuelo {
	private  Destino destino;
	private BigDecimal precio;
	private LocalDate fechaSalida;
	private LocalDate fechaLlegada;
	private LocalTime horaSalida;
	private LocalTime horaLlegada;
	private int totalPlazas;
	private List<Pasajero> pasajeros;
	
}
