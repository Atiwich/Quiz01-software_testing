import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class classify {
    private static final int[] MIN = { 25.0, 24.0, 22.9, 18.5 };
    private static final String[] WEIGHT = { "obese", "overweight", "normal", "underweight" };

    public String gradeOf(int BMI) {
        if (BMI < 0 || BMI > 100) {
            throw new IllegalArgumentException(
                    "score must be 0-100");

        }
        for (int i = 0; i < MIN.length; i++) {
            if (BMI >= MIN[i])
                return WEIGHT[i];
        }
        return "underweight";
    }
}
