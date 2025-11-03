package calcolatore.p;

import java.util.Scanner;

public class Calcolatore {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Menu principale
		boolean flag = true;
		while (flag) {
			System.out.println("\nBenvenuto:");
			System.out.println("Scegli un'opzione: ");
			System.out.println("1. Avvia il programma");
			System.out.println("0. Esci");
			int sceltaMenu = input(scanner);

			switch (sceltaMenu) {
			case 1:
				// Sottomenu
				subMenu(scanner);
				break;
			case 0:
				// Uscita
				flag = false;
				System.out.println("\nGrazie e arrivederci");
				break;
			default:
				System.out.println("\nOpzione non valida. Riprova.");
				break;
			}
		}

		scanner.close();
	}

	// Sottomenu
	public static void subMenu(Scanner scanner) {
		boolean sottoMenuFlag = true;
		while (sottoMenuFlag) {
			System.out.println("\n\nCosa vuoi fare?:");
			System.out.println("Scegli una tra le opzioni: ");
			System.out.println("1. Converti in Binario");
			System.out.println("2. Converti in Decimale");
			System.out.println("0. Torna al menu d'avvio");
			int sottoMenuScelta = input(scanner);
			scanner.nextLine();

			switch (sottoMenuScelta) {
			case 1:
				// converti in binario
				toBinario(scanner);
				break;
			case 2:
				// converti in decimale
				toDecimal(scanner);
				break;
			case 0:
				// Torna al menu principale
				sottoMenuFlag = false;
				System.out.println("Sei tornato al menu principale");
				break;
			default:
				System.out.println("Opzione non valida. Riprova.");
				break;
			}
		}
	}

	// input numero intero
	public static int input(Scanner scanner) {
		while (!scanner.hasNextInt()) {
			System.out.println("Input non valido. Riprova.");
			scanner.next();
		}
		return scanner.nextInt();
	}

	// convertitore in binario
	public static void toBinario(Scanner scanner) {
		System.out.println("Inserisci un numero Decimale Intero");
		String binario = "";
		int decimaleInput = input(scanner);

		if (decimaleInput > 0) {
			int decimaleB = decimaleInput;
			while (decimaleInput != 0) {
				binario = (decimaleInput % 2) + binario;
				decimaleInput /= 2;
			}
			System.out.println(decimaleB + " in Binario è: " + binario);
		} else {
			System.out.println("Inserisci un numero valido");
		}
	}

	public static void toDecimal(Scanner scanner) {
		System.out.println("Inserisci un numero Binario");
		String binarioInput = scanner.nextLine();
		int decimale = 0;
		if (!isBinario(binarioInput) || binarioInput.length() > 16) {
			System.out.println("Input non valido");
		} else {
			while (binarioInput.length() < 16) {
				binarioInput = "0" + binarioInput;
			}
			int elevazione = 0;
			for (int i = 15; i >= 0; i--) {
				if (binarioInput.charAt(i) == '1') {
					decimale += Math.pow(2, elevazione);
				}
				elevazione++;
			}
			System.out.println("Il numero binario " + binarioInput + " in decimale è " + decimale);
		}
	}

	private static boolean isBinario(String input) {
		for (int i = 0; i < input.length(); i++) {
			char c = input.charAt(i);
			if (c != '0' && c != '1') {
				return false;
			}
		}
		return true;
	}
}
