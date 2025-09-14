package builder;

public class House {
    private String walls;
    private String roof;
    private int doors;
    private int windows;

    public void setWalls(String walls){
        this.walls = walls;
    }
    public void setRoof(String roof){
        this.roof = roof;
    }
    public void setDoors(int doors){
        this.doors = doors;
    }
    public void setWindows(int windows){
        this.windows = windows;
    }
    @Override
    public String toString() {
        return "House {" +
                "walls='" + walls + '\'' +
                ", roof='" + roof + '\'' +
                ", doors=" + doors +
                ", windows=" + windows +
                '}';
    }
}
