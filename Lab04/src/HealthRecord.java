// 680610770 Phunyakrit Sangmuang
public class HealthRecord {
    private int height; // instance field: individual height (cm)

    // Class constants for height validation
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    // Static fields shared across all objects to track min/max height
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0; //count number of object
    private  static double averageHeight = 0.0; //track average height

    public HealthRecord(int height) {
        this.setHeight(height); // validate and update stats via setter
        counter++; // increment after updating average with current n
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        // Validate height; fall back to default if out of range
        if (MIN_PERMITTED_HEIGHT <= height && height <= MAX_PERMITTED_HEIGHT)
            this.height = height;
        else
            this.height = DEFAULT_HEIGHT;

        // Update class-wide tallest and shortest records
        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }

        averageHeight = (averageHeight * counter + this.height) / (double) (counter + 1);
    }

    public static int getTallestHeight() {
        return tallestHeight;
    }

    public static int getShortestHeight() {
        return shortestHeight;
    }

    public static double getAverageHeight(){
        return averageHeight;
    }
    // Returns individual record details
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    // Returns summary statistics for all HealthRecord instances
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + String.format("%.2f", getAverageHeight());
    }
}

