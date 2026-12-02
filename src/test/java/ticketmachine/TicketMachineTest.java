package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
	//S3 : on imprime pas le ticket si le montant inséré est insuffisant
	void notPrintTicketInsufficientBalance(){
		machine.insertMoney(40);
		assertFalse(machine.printTicket(),"Le ticket ne doit pas etre imprime");
	}

	@Test 
	//S4 : on imprime le ticket si le montant inséré est suffisant
	void printTicketSufficientBalance(){
		machine.insertMoney(PRICE);

		assertTrue(machine.printTicket(),"Le ticket peut etre imprime lorsque si la balance est suffisante");
	}

	@Test 
	//Quand on imprime un ticket la balance est décrémentée du prix du ticket
	void printTicketDecrementBalance(){
		machine.insertMoney(70);
		machine.printTicket();

		assertEquals(20, machine.getBalance(), "La balance doit diminue du prix du ticket");
	}

	@Test
	//S6 :  le montant collecté est mis à jour quand on imprime un ticket (pas avant)
	void printTicketUpdateTotalCollected(){
		machine.insertMoney(80);

		assertEquals(0, machine.getTotal(), "Le total ne doit pas etre modifie avant l_impression");

		machine.printTicket();

		assertEquals(50, machine.getTotal(), "Le total collecte doit etre mis a jour après impression");
	}

	@Test
	void refundReturnCorrectAmount(){
		machine.insertMoney(30);

		assertEquals(30, machine.refund(),"Le remboursement est incorrect");
	}

	@Test
// S8 : refund() remet la balance à zéro
void refundResetsBalance() {
		machine.insertMoney(30);

		machine.refund();

		assertEquals(0, machine.getBalance(),
		"La balance devrait être remise à zéro après remboursement");
	}

	@Test
	// S9 : on ne peut pas insérer un montant négatif
	void cannotInsertNegativeAmount() {
		assertThrows(IllegalArgumentException.class,
		() -> machine.insertMoney(-10));
	}
}
