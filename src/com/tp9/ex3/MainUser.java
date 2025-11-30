package com.tp9.ex3;

import java.io.FileWriter;
import java.io.IOException;
import java.time.*;

public class MainUser {

	public static void main(String[] args) {
		User[] users = { new User("Alice", 30), // valide
				new User("", 25), // nom vide → invalide
				new User("Bob", 16) // âge < 18 → invalide
		};

		// Parcourir chaque utilisateur et tenter la validation
		for (User u : users) {
			try {
				u.validate(); // peut lancer InvalidUserException
				System.out.println("Utilisateur validé : " + u);
			} catch (InvalidUserException e) {
				try (FileWriter fw = new FileWriter("error.log", true)) {
					
					// Construction du message d'erreur
					String timestamp = LocalDateTime.now().toString();
					String message = String.format("[%s] Erreur : %s%n", timestamp, e.getMessage());
					fw.write(message);

				} catch (IOException ioException) {
					System.err.println("Impossible d'écrire dans le fichier de log : " + ioException.getMessage());
				}
				// Gestion de l'erreur de validation
				System.err.println("Validation échouée : " + e.getMessage());
			}
		}

	}

}
