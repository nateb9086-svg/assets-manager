package pluralsight.com;

public class Vehicle extends Asset {
    String makeModel;
    int year;
    int odemeter;

    public Vehicle(String makeModel, int year, int odemeter) {
        this.makeModel = makeModel;
        this.year = year;
        this.odemeter = odemeter;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdemeter() {
        return odemeter;
    }

    public void setOdemeter(int odemeter) {
        this.odemeter = odemeter;
    }

    int age = java.time.Year.now().getValue() - year;


}
