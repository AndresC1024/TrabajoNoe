package com.coy.acmoneda.model;

import java.io.Serializable;
import java.util.Objects;

public class ConversionMoneda implements Serializable {
	private static final long serialVersionUID = 1L;
	private double dolares;
	private double pesos;
	private double tasa;
	public ConversionMoneda() {}
	public ConversionMoneda(double dolares, double pesos, double tasa) {
		this.dolares = dolares; this.pesos = pesos; this.tasa = tasa;
	}
	public double getDolares() { return dolares; }
	public void setDolares(double dolares) { this.dolares = dolares; }
	public double getPesos() { return pesos; }
	public void setPesos(double pesos) { this.pesos = pesos; }
	public double getTasa() { return tasa; }
	public void setTasa(double tasa) { this.tasa = tasa; }
	@Override public int hashCode() { return Objects.hash(dolares, pesos, tasa); }
	@Override public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		ConversionMoneda o = (ConversionMoneda) obj;
		return Double.compare(dolares, o.dolares) == 0 && Double.compare(pesos, o.pesos) == 0 && Double.compare(tasa, o.tasa) == 0;
	}
	@Override public String toString() { return "ConversionMoneda [dolares=" + dolares + ", pesos=" + pesos + ", tasa=" + tasa + "]"; }
}
