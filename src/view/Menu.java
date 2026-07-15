package view;

import java.util.List;

import model.Pet;
import model.Tutor;
import service.PetService;
import util.Console;

public class Menu {

	private Console console;
	private PetService service;

	public Menu(Console console, PetService service) {
		this.console = console;
		this.service = service;
	}

	public void iniciar() {
		int opcao;

		do {

			System.out.println("\n-------- SISTEMA DE CADASTRO DE PETS --------");
			System.out.println("1 - Cadastrar Pet");
			System.out.println("2 - Listar Pets");
			System.out.println("3 - Buscar Pet");
			System.out.println("4 - Atualizar Pet");
			System.out.println("5 - Remover Pet");
			System.out.println("0 - Sair");

			opcao = console.lerInteiro("Escolha uma opção: ");

			switch (opcao) {

			case 1:
				cadastrar();
				break;

			case 2:
				listar();
				break;

			case 3:
				buscar();
				break;

			case 4:
				atualizar();
				break;

			case 5:
				remover();
				break;

			case 0:
				System.out.println("Programa encerrado.");
				break;

			default:
				System.out.println("[ERRO] Opção inválida!");
			}

		} while (opcao != 0);

	}

	private void cadastrar() {

		System.out.println("\n------ CADASTRO ------");

		System.out.println(">> Dados do Pet: ");
		String nomePet = console.lerNome("Nome: ");
		String especie = console.lerTexto("Espécie: ");
		String raca = console.lerTexto("Raça: ");
		int idade = console.lerInteiro("Idade: ");

		System.out.println("\n>> Dados do Tutor: ");
		String nomeTutor = console.lerNome("Nome: ");
		String cpf = console.lerCpf("CPF: ");
		String email = console.lerEmail("Email: ");
		String telefone = console.lerTelefone("Telefone: ");

		Tutor tutor = new Tutor(nomeTutor, cpf, email, telefone);

		Pet pet = new Pet(nomePet, especie, raca, idade, tutor);

		boolean sucesso = service.cadastrarPet(pet);

		if (sucesso) {
			System.out.println("\nCadastro concluído com sucesso!");
		}

		else {
			System.out.println("\n[ERRO] Não foi possível cadastrar o pet!");
		}

	}

	private void buscar() {
		System.out.println("\n------ BUSCAR PET ------");
		System.out.println("1. Buscar pet por ID");
		System.out.println("2. Buscar pet por CPF do Tutor");
		int escolha = console.lerInteiro("Escolha uma opção: ");

		switch (escolha) {
		case 1:
			int idPet = console.lerInteiro("Digite o ID do pet: ");
			Pet pet = service.buscarPorId(idPet);

			if (pet == null) {
				System.out.println("[ERRO] Pet não encontrado!");
			}

			else {
				System.out.println(pet);
			}

			break;

		case 2:
			String cpfTutor = console.lerCpf("Digite o CPF do Tutor: ");
			Pet petCpf = service.buscarPorCpfTutor(cpfTutor);

			if (petCpf == null) {
				System.out.println("[ERRO] Nenhum pet encontrado!");
			}

			else {
				System.out.println(petCpf);
			}

			break;

		default:
			System.out.println("[ERRO] Opção inválida!");
		}

	}

	private void listar() {

		List<Pet> pets = service.listarPets();

		if (pets.isEmpty()) {
			System.out.println("[ERRO] Nenhum pet cadastrado!");
			return;
		}

		System.out.println("\n------ PETS CADASTRADOS ------");

		for (Pet pet : pets) {

			System.out.println("-----------------------------");
			System.out.println("ID: " + pet.getId());
			System.out.println("Nome do Pet: " + pet.getNomePet());
			System.out.println("Espécie: " + pet.getEspecie());
			System.out.println("Raça: " + pet.getRaca());
			System.out.println("Idade: " + pet.getIdade());
			System.out.println();
			System.out.println("Tutor: " + pet.getTutor().getNomeTutor());
			System.out.println("CPF: " + pet.getTutor().getCpf());
			System.out.println("Email: " + pet.getTutor().getEmail());
			System.out.println("Telefone: " + pet.getTutor().getTelefone());
			System.out.println("-----------------------------");
		}
	}

	private void atualizar() {

		System.out.println("\n------ ATUALIZAR PET ------");
		System.out.println();

		int idPet = console.lerInteiro("Digite o ID do pet: ");

		Pet petAtual = service.buscarPorId(idPet);

		if (petAtual == null) {
			System.out.println("[ERRO] Pet não encontrado!");
			return;
		}

		String nomePet = console.lerNome("Novo nome do Pet: ");
		String especie = console.lerTexto("Nova espécie: ");
		String raca = console.lerTexto("Nova raça: ");
		int idade = console.lerInteiro("Nova idade: ");

		Pet petAtualizado = new Pet(nomePet, especie, raca, idade, petAtual.getTutor());

		boolean atualizado = service.atualizar(idPet, petAtualizado);

		if (atualizado) {
			System.out.println("Pet atualizado com sucesso!");
		}

		else {
			System.out.println("[ERRO] Não foi possível atualizar o pet!");
		}
	}

	private void remover() {

		System.out.println("\n------ REMOVER PET ------");
		System.out.println();

		int idPet = console.lerInteiro("Digite o ID do pet: ");

		boolean removido = service.removerPet(idPet);

		if (removido) {
			System.out.println("Pet removido com sucesso!");
		}

		else {
			System.out.println("[ERRO] Pet não encontrado!");
		}
	}

}
