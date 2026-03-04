package Module3;

public class EncapsulationDemo {

    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static void main(String[] args) {

        EncapsulationDemo obj = new EncapsulationDemo();
        obj.setName("Andrea");

        System.out.println("Name: " + obj.getName());
    }
}

