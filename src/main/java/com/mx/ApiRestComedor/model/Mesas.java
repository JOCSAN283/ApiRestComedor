package com.mx.ApiRestComedor.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "MESAS")
public class Mesas {

	@Id
	@Column(name = "ID")
	private Integer id;
	
	@Column(name = "NUM_MESA")
	private Integer numMesa;
	
	@Column(name = "NUM_SILLAS")
	private Integer numSillas;
	
	//Cardinalidad -- Muchas mesas pertenecen a un mesero
		@ManyToOne(fetch = FetchType.EAGER)
		@JoinColumn(name="ID_MESERO")
		private Meseros mesero;

	
	
}
