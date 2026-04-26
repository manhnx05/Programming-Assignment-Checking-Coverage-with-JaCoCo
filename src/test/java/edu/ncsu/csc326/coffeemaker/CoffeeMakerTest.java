package edu.ncsu.csc326.coffeemaker;

import edu.ncsu.csc326.coffeemaker.exceptions.InventoryException;
import edu.ncsu.csc326.coffeemaker.exceptions.RecipeException;
import junit.framework.TestCase;

/**
 * 
 * Unit tests for CoffeeMaker class.
 */
public class CoffeeMakerTest extends TestCase {

	private Recipe r1;
	private Recipe r2;
	private Recipe r3;
	private Recipe r4;
	private Recipe r5;
	private CoffeeMaker cm;

	protected void setUp() throws Exception {
		cm = new CoffeeMaker();

		// Set up for r1
		r1 = new Recipe();
		r1.setName("Coffee");
		r1.setAmtChocolate("0");
		r1.setAmtCoffee("3");
		r1.setAmtMilk("1");
		r1.setAmtSugar("1");
		r1.setPrice("50");

		// Set up for r2
		r2 = new Recipe();
		r2.setName("Mocha");
		r2.setAmtChocolate("20");
		r2.setAmtCoffee("3");
		r2.setAmtMilk("1");
		r2.setAmtSugar("1");
		r2.setPrice("75");

		// Set up for r3
		r3 = new Recipe();
		r3.setName("Latte");
		r3.setAmtChocolate("0");
		r3.setAmtCoffee("3");
		r3.setAmtMilk("3");
		r3.setAmtSugar("1");
		r3.setPrice("100");

		// Set up for r4
		r4 = new Recipe();
		r4.setName("Hot Chocolate");
		r4.setAmtChocolate("4");
		r4.setAmtCoffee("0");
		r4.setAmtMilk("1");
		r4.setAmtSugar("1");
		r4.setPrice("65");

		// Set up for r5
		r5 = new Recipe();
		r5.setName("Super Hot Chocolate");
		r5.setAmtChocolate("6");
		r5.setAmtCoffee("0");
		r5.setAmtMilk("1");
		r5.setAmtSugar("1");
		r5.setPrice("100");

		super.setUp();
	}

	// ADD RECIPE
	public void testAddRecipe() {
		assertTrue(cm.addRecipe(r1));
		assertEquals(r1, cm.getRecipes()[0]);
	}

	public void testAddDuplicateRecipe() {
		cm.addRecipe(r1);
		assertFalse(cm.addRecipe(r1));
	}

	public void testAddMoreThanFourRecipes() {
		cm.addRecipe(r1);
		cm.addRecipe(r2);
		cm.addRecipe(r3);
		cm.addRecipe(r4);
		assertFalse(cm.addRecipe(r5));
	}

	// DELETE RECIPE
	public void testDeleteRecipe() {
		cm.addRecipe(r1);
		String deletedName = cm.deleteRecipe(0);
		assertEquals("Coffee", deletedName);
		assertNull(cm.getRecipes()[0]);
	}

	public void testDeleteRecipeNull() {
		assertNull(cm.deleteRecipe(0));
	}

	// EDIT RECIPE
	public void testEditRecipe() {
		cm.addRecipe(r1);
		Recipe newRecipe = new Recipe();
		newRecipe.setName("Coffee");
		try {
			newRecipe.setAmtChocolate("10");
			newRecipe.setAmtCoffee("10");
			newRecipe.setAmtMilk("10");
			newRecipe.setAmtSugar("10");
			newRecipe.setPrice("100");
		} catch (RecipeException e) {
			fail("RecipeException should not be thrown");
		}

		String oldName = cm.editRecipe(0, newRecipe);
		assertEquals("Coffee", oldName);

		Recipe edited = cm.getRecipes()[0];
		assertEquals(10, edited.getAmtCoffee());
		assertEquals(100, edited.getPrice());
		assertNotNull(edited.getName());
		assertFalse("".equals(edited.getName()));
	}

	public void testEditRecipeNull() {
		assertNull(cm.editRecipe(0, r2));
	}

	// ADD INVENTORY
	public void testAddInventoryNormal() throws InventoryException {
		cm.addInventory("4", "7", "5", "9");
		String inv = cm.checkInventory();
		assertTrue(inv.contains("Coffee: 19"));
		assertTrue(inv.contains("Milk: 22"));
		assertTrue(inv.contains("Sugar: 20"));
		assertTrue(inv.contains("Chocolate: 24"));
	}

	public void testAddInventoryExceptionCoffee() {
		try {
			cm.addInventory("-1", "1", "1", "1");
			fail("InventoryException should be thrown");
		} catch (InventoryException e) {
			// success
		}
	}

	public void testAddInventoryExceptionCoffeeNotInteger() {
		try {
			cm.addInventory("a", "1", "1", "1");
			fail("InventoryException should be thrown");
		} catch (InventoryException e) {
			// success
		}
	}

	public void testAddInventoryExceptionMilk() {
		try {
			cm.addInventory("1", "-1", "1", "1");
			fail("InventoryException should be thrown");
		} catch (InventoryException e) {
			// success
		}
	}

	public void testAddInventoryExceptionMilkNotInteger() {
		try {
			cm.addInventory("1", "a", "1", "1");
			fail("InventoryException should be thrown");
		} catch (InventoryException e) {
			// success
		}
	}

	public void testAddInventoryExceptionSugar() {
		try {
			cm.addInventory("1", "1", "-1", "1");
			fail("InventoryException should be thrown");
		} catch (InventoryException e) {
			// success
		}
	}

	public void testAddInventoryExceptionSugarNotInteger() {
		try {
			cm.addInventory("1", "1", "a", "1");
			fail("InventoryException should be thrown");
		} catch (InventoryException e) {
			// success
		}
	}

	public void testAddInventoryExceptionChocolate() {
		try {
			cm.addInventory("1", "1", "1", "-1");
			fail("InventoryException should be thrown");
		} catch (InventoryException e) {
			// success
		}
	}

	public void testAddInventoryExceptionChocolateNotInteger() {
		try {
			cm.addInventory("1", "1", "1", "a");
			fail("InventoryException should be thrown");
		} catch (InventoryException e) {
			// success
		}
	}

	// MAKE COFFEE
	public void testMakeCoffeeNormal() {
		cm.addRecipe(r1);
		int change = cm.makeCoffee(0, 75);
		assertEquals(25, change);
		String inv = cm.checkInventory();
		assertTrue(inv.contains("Coffee: 12"));
		assertTrue(inv.contains("Milk: 14"));
		assertTrue(inv.contains("Sugar: 14"));
		assertTrue(inv.contains("Chocolate: 15"));
	}

	public void testMakeCoffeeExactMoney() {
		cm.addRecipe(r1);
		int change = cm.makeCoffee(0, 50);
		assertEquals(0, change);
		String inv = cm.checkInventory();
		assertTrue(inv.contains("Coffee: 12"));
		assertTrue(inv.contains("Milk: 14"));
		assertTrue(inv.contains("Sugar: 14"));
		assertTrue(inv.contains("Chocolate: 15"));
	}

	public void testMakeCoffeeNotEnoughMoney() {
		cm.addRecipe(r1);
		int change = cm.makeCoffee(0, 25);
		assertEquals(25, change);
		// inventory should not change
		String inv = cm.checkInventory();
		assertTrue(inv.contains("Coffee: 15"));
		assertTrue(inv.contains("Milk: 15"));
		assertTrue(inv.contains("Sugar: 15"));
		assertTrue(inv.contains("Chocolate: 15"));
	}

	public void testMakeCoffeeNotEnoughCoffee() {
		Recipe r = new Recipe();
		r.setName("Too Much Coffee");
		try {
			r.setAmtCoffee("20");
			r.setAmtMilk("1");
			r.setAmtSugar("1");
			r.setAmtChocolate("1");
			r.setPrice("50");
		} catch (RecipeException e) {
		}
		cm.addRecipe(r);
		int change = cm.makeCoffee(0, 50);
		assertEquals(50, change);
	}

	public void testMakeCoffeeNotEnoughMilk() {
		Recipe r = new Recipe();
		r.setName("Too Much Milk");
		try {
			r.setAmtCoffee("1");
			r.setAmtMilk("20");
			r.setAmtSugar("1");
			r.setAmtChocolate("1");
			r.setPrice("50");
		} catch (RecipeException e) {
		}
		cm.addRecipe(r);
		int change = cm.makeCoffee(0, 50);
		assertEquals(50, change);
	}

	public void testMakeCoffeeNotEnoughSugar() {
		Recipe r = new Recipe();
		r.setName("Too Much Sugar");
		try {
			r.setAmtCoffee("1");
			r.setAmtMilk("1");
			r.setAmtSugar("20");
			r.setAmtChocolate("1");
			r.setPrice("50");
		} catch (RecipeException e) {
		}
		cm.addRecipe(r);
		int change = cm.makeCoffee(0, 50);
		assertEquals(50, change);
	}

	public void testMakeCoffeeNotEnoughChocolate() {
		cm.addRecipe(r2); // Requires 20 chocolate
		int change = cm.makeCoffee(0, 100);
		assertEquals(100, change);
		String inv = cm.checkInventory();
		assertTrue(inv.contains("Coffee: 15"));
		assertTrue(inv.contains("Milk: 15"));
		assertTrue(inv.contains("Sugar: 15"));
		assertTrue(inv.contains("Chocolate: 15"));
	}

	public void testMakeCoffeeRecipeNull() {
		int change = cm.makeCoffee(0, 50);
		assertEquals(50, change);
	}

	// TEST RECIPE SETTERS
	public void testRecipeSettersInvalid() {
		Recipe r = new Recipe();
		try {
			r.setAmtChocolate("-1");
			fail();
		} catch (RecipeException e) {
		}
		try {
			r.setAmtChocolate("abc");
			fail();
		} catch (RecipeException e) {
		}
		try {
			r.setAmtCoffee("-1");
			fail();
		} catch (RecipeException e) {
		}
		try {
			r.setAmtCoffee("abc");
			fail();
		} catch (RecipeException e) {
		}
		try {
			r.setAmtMilk("-1");
			fail();
		} catch (RecipeException e) {
		}
		try {
			r.setAmtMilk("abc");
			fail();
		} catch (RecipeException e) {
		}
		try {
			r.setAmtSugar("-1");
			fail();
		} catch (RecipeException e) {
		}
		try {
			r.setAmtSugar("abc");
			fail();
		} catch (RecipeException e) {
		}
		try {
			r.setPrice("-1");
			fail();
		} catch (RecipeException e) {
		}
		try {
			r.setPrice("abc");
			fail();
		} catch (RecipeException e) {
		}
	}

	public void testRecipeSetName() {
		Recipe r = new Recipe();
		r.setName("Test");
		assertEquals("Test", r.getName());
		r.setName(null); // Should not change
		assertEquals("Test", r.getName());
	}

	public void testRecipeToString() {
		Recipe r = new Recipe();
		r.setName("Test");
		assertEquals("Test", r.toString());
	}

	public void testRecipeEqualsAndHashCode() throws RecipeException {
		Recipe r1 = new Recipe();
		r1.setName("Test");
		Recipe r2 = new Recipe();
		r2.setName("Test");

		assertTrue(r1.equals(r2));
		assertEquals(r1.hashCode(), r2.hashCode());

		Recipe r3 = new Recipe();
		r3.setName("Different");
		assertFalse(r1.equals(r3));

		assertFalse(r1.equals(null));
		assertFalse(r1.equals("SomeString"));
	}
}
