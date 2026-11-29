package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// TODO: add the fields:
	private Collectible [] Collectibles; //       - an array of Collectibles (it may be larger than the number of items actually stored)
	private int count = 0; //       - an int that counts how many items are actually stored

	public NaiveInventory() {
		// TODO: implement
		Collectibles = new Collectible[ INITIAL_CAPACITY];
	}

	@Override
	public void collect(Collectible collectible) {
		// TODO: implement
		if (count < Collectibles.length)
			Collectibles[count] = collectible;
		else {
			Collectible [] new_Collectibles = new Collectible[2*Collectibles.length];
			for (int i=0;i<Collectibles.length; i++)
				new_Collectibles[i] = Collectibles[i];
			new_Collectibles[count] = collectible;
			this.Collectibles = new_Collectibles;
			}
		count++;
		}

	@Override
	public float getTotalWeight() {
		// TODO: implement
		float weight = 0;
		for (int i=0;i<count; i++)
		 	weight = weight + Collectibles[i].getWeight();
		return weight;
	}

	@Override
	public int getCurrentCount() {
		// TODO: implement
		return this.count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		// TODO: implement
		return this.Collectibles;
	}
}
