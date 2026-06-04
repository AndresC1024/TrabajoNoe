package com.coy.actemperatura.service;

import org.springframework.stereotype.Service;
import com.coy.actemperatura.model.Conversion;

@Service
public class TemperaturaService {
	public Conversion celsiusAFahrenheit(double celsius) {
		return new Conversion(celsius, (celsius * 9.0 / 5.0) + 32);
	}
}
