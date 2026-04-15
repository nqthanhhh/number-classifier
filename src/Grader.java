package src;
public class Grader {
    public String checkScores(int[] scores) {
        if (scores == null || scores.length == 0) {
            return "No scores";
        }

        String result = "";
        for (int score : scores) {
            if (score >= 5) {
                result += "Pass ";
            } else {
                result += "Fail ";
            }
        }
        return result.trim();
    }
}
