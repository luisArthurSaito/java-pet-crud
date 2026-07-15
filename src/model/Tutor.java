package model;

public class Tutor {

	private String nomeTutor;
	private String cpf;
	private String email;
	private String telefone;

	public Tutor(String nomeTutor, String cpf, String email, String telefone) {
		this.nomeTutor = nomeTutor;
		this.cpf = cpf;
		this.email = email;
		this.telefone = telefone;
	}

	public String getNomeTutor() {
		return nomeTutor;
	}

	public void setNomeTutor(String nomeTutor) {
		this.nomeTutor = nomeTutor;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String toString() {
		return "Tutor: " + nomeTutor + "\n" + "CPF: " + cpf + "\n" + "Email: " + email + "\n" + "Telefone: " + telefone;
	}

}
