package com.tp9.ex1;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class MainCalc {
	public static void main(String[] args) {
		Calculator calc = new Calculator();

		try {
			// Tentative d'une division valide
			System.out.println("10 / 2 = " + calc.div(10, 2));

			// Tentative d'une division par zéro → déclenche ArithmeticException
			System.out.println("10 / 0 = " + calc.div(10, 0));

		} catch (ArithmeticException ex) {
			// Capturer l'exception et afficher le message d’erreur
			try (FileWriter fw = new FileWriter("error.log", true)) {
				
				// Construction du message d'erreur
				String timestamp = LocalDateTime.now().toString();
				String message = String.format("[%s] Erreur : %s%n", timestamp, ex.getMessage());
				fw.write(message);

			} catch (IOException ioException) {
				System.err.println("Impossible d'écrire dans le fichier de log : " + ioException.getMessage());
			}
			System.err.println("Erreur de calcul : " + ex.getMessage());

		} finally {
			// Ce bloc s'exécute toujours, que l'exception soit levée ou non
			System.out.println("Fin du calcul.");
		}
	}
}
