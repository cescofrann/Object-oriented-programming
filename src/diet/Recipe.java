package diet;

import java.util.ArrayList;

/**
 * Represents a recipe of the diet.
 * 
 * A recipe consists of a a set of ingredients that are given amounts of raw materials.
 * The overall nutritional values of a recipe can be computed
 * on the basis of the ingredients' values and are expressed per 100g
 * 
 *
 */
public class Recipe implements NutritionalElement {
	private final String name;
	private Food food;
	private ArrayList<Ingredient> ingredienti = new ArrayList<>();

	private class Ingredient{
		NutritionalElement material;
		double quantity;
		public Ingredient(NutritionalElement material, double quantity) {
			this.material = material;
			this.quantity = quantity;
		}
	}
	/**
	 * Adds the given quantity of an ingredient to the recipe.
	 * The ingredient is a raw material.
	 * 
	 * @param material the name of the raw material to be used as ingredient
	 * @param quantity the amount in grams of the raw material to be used
	 * @return the same Recipe object, it allows method chaining.
	 */
	public Recipe addIngredient(String material, double quantity) {
		Ingredient i = new Ingredient(food.getRawMaterial(material), quantity);
		ingredienti.add(i);
		return this;
	}

	@Override
	public String getName() {
		return name;
	}

	
	@Override
	public double getCalories() {
		double k=0;
		for (Ingredient i : ingredienti) {
			k+= i.material.getCalories()*i.quantity/100;
		}
		return k;
	}
	

	@Override
	public double getProteins() {
		double k=0;
		for (Ingredient i : ingredienti) {
			k+= i.material.getProteins()*i.quantity/100;
		}
		return k;
	}

	@Override
	public double getCarbs() {
		double k=0;
		for (Ingredient i : ingredienti) {
			k+= i.material.getCarbs()*i.quantity/100;
		}
		return k;
	}

	@Override
	public double getFat() {
		double k=0;
		for (Ingredient i : ingredienti) {
			k+= i.material.getFat()*i.quantity/100;
		}
		return k;
	}

	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Recipe} class it must always return {@code true}:
	 * a recipe expresses nutritional values per 100g
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return true;
	}

	public Recipe(String name, Food food) {
		this.name = name;
		this.food = food;
	}
	
}
