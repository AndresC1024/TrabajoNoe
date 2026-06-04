package com.coy.acmensajes.service;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.springframework.stereotype.Service;
import com.coy.acmensajes.model.Mensaje;

@Service
public class MensajeService {
	private final List<String> mensajes = Arrays.asList(
		"\u00a1T\u00fa puedes lograrlo, sigue adelante!",
		"El \u00e9xito es la suma de peque\u00f1os esfuerzos repetidos d\u00eda tras d\u00eda.",
		"No cuentes los d\u00edas, haz que los d\u00edas cuenten.",
		"Cada d\u00eda es una nueva oportunidad para mejorar.",
		"La perseverancia es la clave del \u00e9xito.",
		"Cree en ti mismo y todo ser\u00e1 posible.",
		"El \u00fanico modo de hacer un gran trabajo es amar lo que haces.",
		"Los sue\u00f1os no funcionan a menos que t\u00fa lo hagas.",
		"El fracaso es el condimento que le da sabor al \u00e9xito.",
		"No pares cuando est\u00e9s cansado, para cuando hayas terminado."
	);
	private final Random random = new Random();
	public Mensaje obtenerMensajeAleatorio() {
		return new Mensaje(mensajes.get(random.nextInt(mensajes.size())));
	}
}
