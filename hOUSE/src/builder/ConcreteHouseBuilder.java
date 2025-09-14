package builder;

public class ConcreteHouseBuilder implements HouseBuilder {
    private House house;
    public ConcreteHouseBuilder() {
        this.house = new House();
    }
    @Override
    public void buildWalls(){
        house.setWalls("Wood Walls");
    }
    @Override
    public void buildRoof(){
        house.setRoof("Stone Roof");
    }
    @Override
    public void buildDoors(){
        house.setDoors(2);
    }
    @Override
    public void buildWindows(){
        house.setWindows(6);
    }
    @Override
    public House getResult() {
        return house;
    }



}
