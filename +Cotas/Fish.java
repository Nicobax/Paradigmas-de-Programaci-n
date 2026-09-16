public class Fish extends Animal {
    private String WaterType;

    public Fish(String breed, String WaterType, String colour){
        super(breed, colour);
        this.WaterType = WaterType;
    }

    public String getWaterType() {
        return WaterType;
    }

    public void setWaterType(String WaterType) {
        this.WaterType = WaterType;
    }
}
