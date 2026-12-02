
public class DataTypeRange {
    public static void main(String[] args) {

        System.out.println("Size and Range of Primitive Data Types");

        System.out.println("byte:");
        System.out.println("Size: " + Byte.SIZE + " bits");
        System.out.println("Minimum: " + Byte.MIN_VALUE);
        System.out.println("Maximum: " + Byte.MAX_VALUE);

        System.out.println("\nshort:");
        System.out.println("Size: " + Short.SIZE + " bits");
        System.out.println("Minimum: " + Short.MIN_VALUE);
        System.out.println("Maximum: " + Short.MAX_VALUE);

        System.out.println("\nint:");
        System.out.println("Size: " + Integer.SIZE + " bits");
        System.out.println("Minimum: " + Integer.MIN_VALUE);
        System.out.println("Maximum: " + Integer.MAX_VALUE);

        System.out.println("\nlong:");
        System.out.println("Size: " + Long.SIZE + " bits");
        System.out.println("Minimum: " + Long.MIN_VALUE);
        System.out.println("Maximum: " + Long.MAX_VALUE);

        System.out.println("\nfloat:");
        System.out.println("Size: " + Float.SIZE + " bits");
        System.out.println("Minimum: " + Float.MIN_VALUE);
        System.out.println("Maximum: " + Float.MAX_VALUE);
        System.out.println("\ndouble:");

        System.out.println("Size: " + Double.SIZE + " bits");
        System.out.println("Minimum: " + Double.MIN_VALUE);
        System.out.println("Maximum: " + Double.MAX_VALUE);

        System.out.println("\nchar:");
        System.out.println("Size: " + Character.SIZE + " bits");
        System.out.println("Minimum: " + (int) Character.MIN_VALUE);
        System.out.println("Maximum: " + (int) Character.MAX_VALUE);

        System.out.println("\nboolean:");
        System.out.println("Values: true or false");
    }
}
