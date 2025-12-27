import java.util.List;

public class Main {
    public static void main(String[] args) {
        String trainFile = "agaricus-lepiota.data";
        String testFile = "agaricus-lepiota.test.data";

        List<Mushroom> trainingData = DataReader.readData(trainFile);
        List<Mushroom> testData = DataReader.readData(testFile);

        NaiveBayesClassifier classifier = new NaiveBayesClassifier();
        classifier.train(trainingData);

        List<String> predictions = classifier.predict(testData);

        Evaluation eval = new Evaluation(testData, predictions);
        eval.printResults();
    }

//    public static void main(String[] args){
//        long[] test = generateNeighbours(0b1010, 4);
//        for(int i =0; i<test.length; i++){
//            System.out.println(Long.toBinaryString(test[i]));
//        }
//    }
//
//    public static long[] generateNeighbours(long solution, int n){
//        long[] result = new long[n];
//
//        for(int i = 0; i<n; i++){
//            result[i] = solution ^ (i+1);
//        }
//        return result;
//    }
}

