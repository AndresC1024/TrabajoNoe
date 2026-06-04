package com.coy.actemperatura.model;

import java.io.Serializable;
import java.util.Objects;

public class Conversion implements Serializable {
	private static final long serialVersionUID = 1L;
	private double celsius;
	private double fahrenheit;
	public Conversion() {}
	public Conversion(double celsius, double fahrenheit) { this.celsius = celsius; this.fahrenheit = fahrenheit; }
	public double getCelsius() { return celsius; }
	public void setCelsius(double celsius) { this.celsius = celsius; }
	public double getFahrenheit() { return fahrenheit; }
	public void setFahrenheit(double fahrenheit) { this.fahrenheit = fahrenheit; }
	@Override public int hashCode() { return Objects.hash(celsius, fahrenheit); }
	@Override public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Conversion o = (Conversion) obj;
		return Double.compare(celsius, o.celsius) == 0 && Double.compare(fahrenheit, o.fahrenheit) == 0;
	}
	@Override public String toString() { return "Conversion [celsius=" + celsius + ", fahrenheit=" + fahrenheit + "]"; }
}
