package tn.enis.calcul;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CalculMetierTest {

	@Test
	void testAddition() {
		CalculMetier metier = new CalculMetier();
		assertTrue(metier.addition(9, 10) == 19, "La somme est fausse");
	}

	@Test
	void testMultiplication() {
		CalculMetier metier = new CalculMetier();
		assertTrue(metier.multiplication(9, 10) == 90, "Le produit est faux");
	}

}
