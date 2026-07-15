package service;

import java.util.List;

import model.Pet;
import repository.PetRepository;
import validation.PetValidation;
import validation.TutorValidation;

public class PetService {

	private PetRepository repository;
	private PetValidation petValidation;
	private TutorValidation tutorValidation;

	public PetService(PetRepository repository) {
		this.repository = repository;
		this.petValidation = new PetValidation();
		this.tutorValidation = new TutorValidation();
	}

	public boolean cadastrarPet(Pet pet) {

		if (!petValidation.validar(pet)) {
			return false;
		}

		if (!tutorValidation.validar(pet)) {
			return false;
		}

		if (repository.buscarPorCpfTutor(pet.getTutor().getCpf()) != null) {
			return false;
		}

		if (repository.buscarPorEmailTutor(pet.getTutor().getEmail()) != null) {
			return false;
		}

		if (repository.buscarPorTelefoneTutor(pet.getTutor().getTelefone()) != null) {
			return false;
		}

		repository.salvar(pet);

		return true;
	}

	public List<Pet> listarPets() {
		return repository.listar();
	}

	public Pet buscarPorId(int idPet) {
		return repository.buscarPorId(idPet);
	}

	public Pet buscarPorCpfTutor(String cpfTutor) {
		return repository.buscarPorCpfTutor(cpfTutor);
	}

	public boolean removerPet(int idPet) {
		Pet pet = repository.buscarPorId(idPet);

		if (pet == null) {
			return false;
		}

		repository.remover(pet);
		return true;
	}

	public boolean atualizar(int idPet, Pet petAtualizado) {
		if (!petValidation.validar(petAtualizado)) {
			return false;
		}

		Pet pet = repository.buscarPorId(idPet);

		if (pet == null) {
			return false;
		}

		repository.atualizar(pet, petAtualizado);
		return true;
	}

}
