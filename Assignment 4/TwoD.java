public class TwoD {
    int x;
    int y;

    public TwoD() {
        System.out.println("TwoD default constructor");
    }

    public TwoD(int x, int y) {
        System.out.println("TwoD constructor with two arguments");
        this.x = x;
        this.y = y;
    }

    public int readX() {
        return this.x;
    }

    public int readY() {
        return this.y;
    }

    public void writeX(int x) {
        this.x = x;
    }

    public void writeY(int y) {
        this.y = y;
    }

    public static void main(String[] args) {
        ThreeD obj1 = new ThreeD();
        obj1.writeX(2);
        obj1.writeY(4);
        obj1.writeZ(6);

        ThreeD obj2 = new ThreeD(12, 14, 16);

        double dist = obj1.distance(obj2);
        System.out.println("Distance between obj1 and obj2: " + dist);
    }
}

class ThreeD extends TwoD {
    int z;

    public ThreeD() {
        super();
    }

    public ThreeD(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public int readZ() {
        return this.z;
    }

    public void writeZ(int z) {
        this.z = z;
    }

    public double distance(ThreeD object) {
        int dx = this.x - object.x;
        int dy = this.y - object.y;
        int dz = this.z - object.z;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }
}
