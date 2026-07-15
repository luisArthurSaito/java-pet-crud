package validation;

import model.Pet;

public class TutorValidation {

	public boolean validar(Pet pet) {

		if (pet.getTutor() == null) {

			System.out.println("[ERRO] Tutor obrigatório!");
			return false;
		}

		if (pet.getTutor().getNomeTutor() == null || pet.getTutor().getNomeTutor().isBlank()) {

			System.out.println("[ERRO] Nome inválido!");
			return false;
		}

		if (pet.getTutor().getCpf() == null || pet.getTutor().getCpf().isBlank()) {

			System.out.println("[ERRO] CPF inválido!");
			return false;
		}

		if (pet.getTutor().getEmail() == null || pet.getTutor().getEmail().isBlank()) {

			System.out.println("[ERRO] Email inválido!");
			return false;
		}

		if (pet.getTutor().getTelefone() == null || pet.getTutor().getTelefone().isBlank()) {

			System.out.println("[ERRO] Telefone inválido!");
			return false;
		}

		return true;
	}

}
