package util;

import java.util.Scanner;

public class Console {

	private final Scanner sc;

	public Console() {
		this.sc = new Scanner(System.in);
	}

	public String lerTexto(String mensagem) {
		while (true) {
			System.out.print(mensagem);

			String valor = sc.nextLine().trim();

			if (!valor.isEmpty()) {
				return valor;
			}

			System.out.println("[ERRO] O campo não pode estar vazio!");
		}

	}

	public String lerNome(String mensagem) {
		while (true) {
			String valor = lerTexto(mensagem);

			if (valor.matches("[A-Za-zÀ-ÿ ]+")) {
				return valor;
			}

			System.out.println("[ERRO] Digite apenas letras!");
		}
	}

	public int lerInteiro(String mensagem) {
		while (true) {
			System.out.print(mensagem);

			try {
				int valor = Integer.parseInt(sc.nextLine());

				if (valor > 0) {
					return valor;
				}

				System.out.println("[ERRO] Digite um número maior que zero!");

			} catch (NumberFormatException e) {
				System.out.println("[ERRO] Digite um número inteiro válido!");
			}
		}

	}

	public String lerCpf(String mensagem) {
		while (true) {
			String valor = lerTexto(mensagem);

			valor = valor.replace(".", "").replace("-", "");

			if (valor.matches("\\d{11}")) {
				return valor;
			}

			System.out.println("[ERRO] CPF inválido!");
		}
	}

	public String lerEmail(String mensagem) {
		while (true) {
			String valor = lerTexto(mensagem);

			if (valor.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
				return valor;
			}

			System.out.println("[ERRO] Email inválido!");
		}
	}

	public String lerTelefone(String mensagem) {
		while (true) {
			String valor = lerTexto(mensagem);

			valor = valor.replace("(", "").replace(")", "").replace("-", "").replace(" ", "");

			if (valor.matches("\\d{10,11}")) {
				return valor;
			}

			System.out.println("[ERRO] Telefone inválido!");
		}
	}

	public void fecharScanner() {
		sc.close();
	}
}
