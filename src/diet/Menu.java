package diet;

import java.util.ArrayList;
import java.util.Optional;

/**
 * Represents a complete menu.
 * 
 * It can be made up of both packaged products and servings of given recipes.
 *
 */
public class Menu implements NutritionalElement {
	private final String NAME;
	private Food food;

	private ArrayList<NutritionalElement> lista = new ArrayList<>();
	private double cal=0, pro=0, fat=0, carbs=0;
	public Menu(String name, Food food) {
		this.NAME=name;
		this.food=food;
	}

	/**
	 * Adds a given serving size of a recipe.
	 * The recipe is a name of a recipe defined in the {@code food}
	 * argument of the constructor.
	 * 
	 * @param recipe the name of the recipe to be used as ingredient
	 * @param quantity the amount in grams of the recipe to be used
	 * @return the same Menu to allow method chaining
	 */
    public Menu addRecipe(String recipe, double quantity) {
		NutritionalElement r = food.getRecipe(recipe);
		lista.add(r);
		aggiornaValNut(r, Optional.of(quantity));
		return this;
	}

	private void aggiornaValNut(NutritionalElement r, Optional<Double> quantity){
		if(quantity.isPresent()){
			double q = quantity.get().doubleValue();
			fat+= r.getFat()*q/100;
			pro+= r.getProteins()*q/100;
			cal+= r.getCalories()*q/100;
			carbs+= r.getCarbs()*q/100;
		}else{
			fat+= r.getFat();
			pro+= r.getProteins();
			cal+= r.getCalories();
			carbs+= r.getCarbs();
		}
	}
	/**
	 * Adds a unit of a packaged product.
	 * The product is a name of a product defined in the {@code food}
	 * argument of the constructor.
	 * 
	 * @param product the name of the product to be used as ingredient
	 * @return the same Menu to allow method chaining
	 */
    public Menu addProduct(String product) {
		NutritionalElement p = food.getProduct(product);
		lista.add(p);
		aggiornaValNut(p, Optional.empty());
		return this;
	}

	@Override
	public String getName() {
		return NAME;
	}

	/**
	 * Total KCal in the menu
	 */
	@Override
	public double getCalories() {
		return cal;
	}

	/**
	 * Total proteins in the menu
	 */
	@Override
	public double getProteins() {
		return pro;
	}

	/**
	 * Total carbs in the menu
	 */
	@Override
	public double getCarbs() {
		return carbs;
	}

	/**
	 * Total fats in the menu
	 */
	@Override
	public double getFat() {
		return fat;
	}

	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Menu} class it must always return {@code false}:
	 * nutritional values are provided for the whole menu.
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return false;
	}
}