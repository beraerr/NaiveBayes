import java.util.*;

public class NaiveBayesClassifier {
    private Map<String, Integer> classCounts;
    private Map<Integer, Set<String>> attributeValues;
    private Map<String, Map<Integer, Map<String, Integer>>> conditionCounts;
    private int totalInstances;
    private int numAttributes;

    public NaiveBayesClassifier() {
        classCounts = new HashMap<>();
        attributeValues = new HashMap<>();
        conditionCounts = new HashMap<>();
    }

    public void train(List<Mushroom> data) {
        totalInstances = data.size();
        if (data.isEmpty()) return;
        numAttributes = data.get(0).getAttributes().length;

        // init
        for (int i = 0; i < numAttributes; i++) {
            attributeValues.put(i, new HashSet<>());
        }

        // count attributes
        for (Mushroom m : data) {
            String label = m.getLabel();
            classCounts.put(label, classCounts.getOrDefault(label, 0) + 1); //increase by 1
            conditionCounts.putIfAbsent(label, new HashMap<>());
            Map<Integer, Map<String, Integer>> attrMap = conditionCounts.get(label);

            String[] attrs = m.getAttributes();
            for (int i = 0; i < attrs.length; i++) {
                String val = attrs[i];
                attributeValues.get(i).add(val); //how many times we saw this val
                attrMap.putIfAbsent(i, new HashMap<>()); //if we didn't see yet, just create
                Map<String, Integer> valCount = attrMap.get(i);
                valCount.put(val, valCount.getOrDefault(val, 0) + 1); //increase the counter of specific value
            }
        }
    }

    public List<String> predict(List<Mushroom> instances) {
        List<String> results = new ArrayList<>();
        for (Mushroom m : instances) {
            results.add(predictOne(m));
        }
        return results;
    }

    private String predictOne(Mushroom m) {
        double bestLogProb = Double.NEGATIVE_INFINITY;
        String bestClass = null;

        for (String label : classCounts.keySet()) {
            //log P(c)
            //P(c) = specific label count / total
            double logProb = Math.log((double) classCounts.get(label) / totalInstances);
            for (int i = 0; i < numAttributes; i++) {
                String val = m.getAttributes()[i];
                int count = conditionCounts.get(label).get(i).getOrDefault(val, 0); //counting i'th values
                int vocabSize = attributeValues.get(i).size(); //how many distinct values feature i can take, for smoothing
                int classCount = classCounts.get(label); //how  many training example belongs to this class
                // smoothing
                double prob = (count + 1.0) / (classCount + vocabSize);
                logProb += Math.log(prob);
            }
            if (logProb > bestLogProb) {
                bestLogProb = logProb;
                bestClass = label;
            }
        }
        return bestClass;
    }
}