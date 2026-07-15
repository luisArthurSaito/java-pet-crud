package repository;

import java.util.ArrayList;
import java.util.List;

import model.Pet;

public class PetRepository {

	private List<Pet> pets = new ArrayList<>();
	private int idContador = 1;

	public void salvar(Pet pet) {
		pet.setId(idContador);
		idContador++;
		pets.add(pet);
	}

	public List<Pet> listar() {
		return new ArrayList<>(pets);
	}

	public Pet buscarPorId(int idPet) {
		for (Pet pet : pets) {
			if (pet.getId() == idPet) {
				return pet;
			}
		}

		return null;
	}

	public Pet buscarPorCpfTutor(String cpfTutor) {
		for (Pet pet : pets) {
			if (pet.getTutor().getCpf().equals(cpfTutor)) {
				return pet;
			}
		}

		return null;
	}

	public Pet buscarPorEmailTutor(String emailTutor) {
		for (Pet pet : pets) {
			if (pet.getTutor().getEmail().equalsIgnoreCase(emailTutor)) {
				return pet;
			}
		}

		return null;
	}

	public Pet buscarPorTelefoneTutor(String telefoneTutor) {
		for (Pet pet : pets) {
			if (pet.getTutor().getTelefone().equalsIgnoreCase(telefoneTutor)) {
				return pet;
			}
		}

		return null;
	}

	public void remover(Pet pet) {
		pets.remove(pet);
	}

	public void atualizar(Pet pet, Pet petAtualizado) {
		pet.setNomePet(petAtualizado.getNomePet());
		pet.setEspecie(petAtualizado.getEspecie());
		pet.setRaca(petAtualizado.getRaca());
		pet.setIdade(petAtualizado.getIdade());
	}

}
