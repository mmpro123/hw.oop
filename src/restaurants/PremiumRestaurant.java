package restaurants;

public class PremiumRestaurant extends Restaurant {

    
    private double minOrderCost;           
    private double extraCommissionPercent; 

    
    public PremiumRestaurant(String id, String name, String type, double rating,
                              boolean open, double baseFee, double minCost, double commission) {
        super(id, name, type, rating, open, baseFee);
        this.minOrderCost = minCost;
        this.extraCommissionPercent = commission;
    }

    
    @Override
    public double calculateFinalPrice(double baseAmount) {
        if (baseAmount < minOrderCost) {
            System.out.println("Note: Base amount ₪" + baseAmount +
                    " is below the minimum order cost of ₪" + minOrderCost + " for this premium restaurant.");
        }
        return super.calculateFinalPrice(baseAmount) + (baseAmount * (extraCommissionPercent / 100.0));
    }

    
    public double getMinOrderCost()            { return minOrderCost; }
    public double getExtraCommissionPercent()  { return extraCommissionPercent; }

    
    @Override
    public String toString() {
        return super.toString() +
               " | Min Order: ₪" + minOrderCost +
               " | Commission: " + extraCommissionPercent + "%";
    }
}