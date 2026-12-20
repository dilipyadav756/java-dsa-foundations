package ENUM;

public enum planet {

        MERCURY(3.303e+23, 2.4397e6),
        VENUS(4.869e+24, 6.0518e6),
        EARTH(5.976e+24, 6.37814e6),
        MARS(6.421e+23, 3.3972e6);
    private final double mass;
    private final double radius;
    planet(double mass, double radius) {

        this.mass = mass;
        this.radius = radius;
    }
    public void display() {

        System.out.println("Planet: " + this);
        System.out.println("Mass: " + mass);
        System.out.println("Radius: " + radius);
    }
}




