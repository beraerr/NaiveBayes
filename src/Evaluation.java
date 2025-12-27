import java.util.List;

public class Evaluation {
    private int tp, tn, fp, fn;
    private int total;

    public Evaluation(List<Mushroom> actual, List<String> predicted) {
        total = actual.size();
        tp = tn = fp = fn = 0;
        for (int i = 0; i < actual.size(); i++) {
            String trueLabel = actual.get(i).getLabel();
            String predLabel = predicted.get(i);
            if (trueLabel.equals("e")) {
                if (predLabel.equals("e")) tp++;
                else fn++;
            } else {
                if (predLabel.equals("e")) fp++;
                else tn++;
            }
        }
    }

    public void printResults() {
        double accuracy = (double) (tp + tn) / total;
        double precision = tp + fp == 0 ? 0 : (double) tp / (tp + fp);
        double recall = tp + fn == 0 ? 0 : (double) tp / (tp + fn);
        double f1 = precision + recall == 0 ? 0 : 2 * precision * recall / (precision + recall);

        System.out.printf("Accuracy: %.4f\n", accuracy);
        System.out.printf("Precision: %.4f\n", precision);
        System.out.printf("Recall: %.4f\n", recall);
        System.out.printf("F1-Score: %.4f\n", f1);
    }
}