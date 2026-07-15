package validation;

import model.Pet;

public class PetValidation {

	public boolean validar(Pet pet) {

		if (pet.getNomePet() == null || pet.getNomePet().isBlank()) {
			System.out.println("[ERRO] Nome inválido!");
			return false;
		}

		if (pet.getEspecie() == null || pet.getEspecie().isBlank()) {
			System.out.println("[ERRO] Campo inválido!");
			return false;
		}

		if (pet.getRaca() == null || pet.getRaca().isBlank()) {
			System.out.println("[ERRO] Campo inválido!");
			return false;
		}

		return true;
	}

}
