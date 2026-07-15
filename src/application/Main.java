package application;

import repository.PetRepository;
import service.PetService;
import util.Console;
import view.Menu;

public class Main {

	public static void main(String[] args) {
		
		Console console = new Console();
		PetRepository petRepository = new PetRepository();
		PetService petService = new PetService(petRepository);
		
		Menu menu = new Menu(console, petService);
		
		menu.iniciar();
		console.fecharScanner();
		
	}

}
