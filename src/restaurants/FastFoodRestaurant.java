package restaurants;

public class FastFoodRestaurant extends Restaurant {

    
    private int prepTimeAvg;           
    private double fastDeliveryExtraCost; 

    
    public FastFoodRestaurant(String id, String name, String type, double rating,
                               boolean open, double baseFee, int prepTime, double extraCost) {
        super(id, name, type, rating, open, baseFee);
        this.prepTimeAvg = prepTime;
        this.fastDeliveryExtraCost = extraCost;
    }

    
    @Override
    public double calculateFinalPrice(double baseAmount) {
        return super.calculateFinalPrice(baseAmount) + fastDeliveryExtraCost;
    }

    
    public int getPrepTimeAvg()              { return prepTimeAvg; }
    public double getFastDeliveryExtraCost() { return fastDeliveryExtraCost; }

    
    @Override
    public String toString() {
        return super.toString() +
               " | Prep Time: " + prepTimeAvg + " min" +
               " | Fast Delivery Extra: ₪" + fastDeliveryExtraCost;
    }
}