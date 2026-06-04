package com.coy.acmoneda.service;

import org.springframework.stereotype.Service;
import com.coy.acmoneda.model.ConversionMoneda;

@Service
public class MonedaService {
	private static final double TASA_USD_A_COP = 4200.0;
	public ConversionMoneda convertirDolaresAPesos(double dolares) {
		return new ConversionMoneda(dolares, dolares * TASA_USD_A_COP, TASA_USD_A_COP);
	}
}
