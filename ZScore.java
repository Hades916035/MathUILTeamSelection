import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ZScore {
    public static void main(String[] args) {
        Map<String, Integer> scores = new HashMap<>();

        String vcm1Filename = "Mathematics VCM1.txt";
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> vcm1Scores = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(vcm1Filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    try {
                        int score = Integer.parseInt(line);
                        vcm1Scores.add(score);
                    } catch (NumberFormatException e) {
                        names.add(line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        }
        
        for (int i = 0; i < names.size() && i < vcm1Scores.size(); i++) {
            scores.put(names.get(i), vcm1Scores.get(i));
        }

        String filename = "Mathematics 5A VCM1 Results.txt";
        ArrayList<Integer> scoresList = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                // split by tab char
                String[] columns = line.split("\t");
                if (columns.length > 0) {
                    // last column is a int
                    String lastColumn = columns[columns.length - 1].trim();
                    try {
                        int score = Integer.parseInt(lastColumn);
                        scoresList.add(score);
                    } catch (NumberFormatException e) {
                        // last column is not a valid int
                        System.err.println("Skipping line with invalid last column: " + lastColumn);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        }
        

        // mean
        double mean = calculateMean(scoresList);
        // System.out.println("Mean: " + mean);

        // standard deviation
        double standardDeviation = calculateStandardDeviation(scoresList);
        // System.out.println("Standard Deviation: " + standardDeviation);


        // z-score
        for (String name : scores.keySet()) {
            int score = scores.get(name);
            double zScore = (score - mean) / standardDeviation;
            System.out.println(name + ": " + zScore);
        }
    }

    public static double calculateMean(ArrayList<Integer> scoresList) {
        double sum = 0;
        for (int score : scoresList) {
            sum += score;
        }
        return sum / scoresList.size();
    }

    public static double calculateStandardDeviation(ArrayList<Integer> scoresList) {
        double mean = calculateMean(scoresList);
        double sum = 0;
        for (int score : scoresList) {
            sum += Math.pow(score - mean, 2);
        }
        return Math.sqrt(sum / scoresList.size());
    }
}