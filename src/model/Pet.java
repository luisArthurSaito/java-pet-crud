package model;

public class Pet {

	private int id;
	private String nomePet;
	private String especie;
	private String raca;
	private int idade;
	private Tutor tutor;

	public Pet(String nomePet, String especie, String raca, int idade, Tutor tutor) {
		this.nomePet = nomePet;
		this.especie = especie;
		this.raca = raca;
		this.idade = idade;
		this.tutor = tutor;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNomePet() {
		return nomePet;
	}

	public void setNomePet(String nomePet) {
		this.nomePet = nomePet;
	}

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public String getRaca() {
		return raca;
	}

	public void setRaca(String raca) {
		this.raca = raca;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public Tutor getTutor() {
		return tutor;
	}

	public void setTutor(Tutor tutor) {
		this.tutor = tutor;
	}

	public String toString() {
		return "\nID: " + id + "\n" + "Nome do Pet: " + nomePet + "\n" + "Espécie: " + especie + "\n" + "Raça: " + raca
				+ "\n" + "Idade: " + idade + "\n\n" + tutor;
	}

}
