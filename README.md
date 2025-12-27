# Mushroom Classification with Naive Bayes

A simple implementation of a Naive Bayes classifier in Java, trained on the UCI Mushroom Dataset to predict whether a mushroom is edible or poisonous.

## What's This About?

The idea here is pretty straightforward: given a bunch of features describing a mushroom (cap shape, odor, gill color, etc.), we want to figure out if it's safe to eat or not. Naive Bayes is a good fit for this kind of problem because we're dealing with categorical features and a binary classification task.

## How Naive Bayes Works

Naive Bayes is based on Bayes' theorem with the "naive" assumption that all features are independent of each other given the class label. Yeah, that's almost never true in practice, but it works surprisingly well anyway.

For a mushroom with features x₁, x₂, ..., xₙ, we compute:

```
P(class | x₁, x₂, ..., xₙ) ∝ P(class) × P(x₁ | class) × P(x₂ | class) × ... × P(xₙ | class)
```

We do this for both classes (edible and poisonous) and pick whichever gives the higher probability.

### Laplace Smoothing

One problem: what if we see a feature value in the test set that never appeared in training? We'd multiply by zero and everything breaks. To fix this, we add 1 to every count (Laplace smoothing):

```
P(feature_value | class) = (count + 1) / (class_count + vocab_size)
```

where `vocab_size` is the number of distinct values that feature can take.

### Log Probabilities

Multiplying a bunch of small probabilities together leads to underflow issues. So instead, we work in log-space and add the log-probabilities:

```
log P(class | features) = log P(class) + Σ log P(feature_i | class)
```

## The Dataset

Using the Agaricus-Lepiota dataset from UCI. Each mushroom is described by 22 categorical attributes:

- cap-shape, cap-surface, cap-color
- bruises, odor
- gill-attachment, gill-spacing, gill-size, gill-color
- stalk-shape, stalk-root, stalk-surface-above-ring, stalk-surface-below-ring
- stalk-color-above-ring, stalk-color-below-ring
- veil-type, veil-color
- ring-number, ring-type
- spore-print-color
- population, habitat

Labels are either 'e' (edible) or 'p' (poisonous).

## Project Structure

```
├── src/
│   ├── Main.java                 # Entry point
│   ├── Mushroom.java             # Data class for a single mushroom
│   ├── DataReader.java           # Reads CSV data files
│   ├── NaiveBayesClassifier.java # The classifier itself
│   └── Evaluation.java           # Computes accuracy, precision, recall, F1
├── agaricus-lepiota.data         # Training data
├── agaricus-lepiota.test.data    # Test data
```

## Running It

Compile and run from the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

Or just open it in IntelliJ and hit run.

## Output

The program prints standard classification metrics:

- **Accuracy** - overall correctness
- **Precision** - of the mushrooms we said were edible, how many actually were
- **Recall** - of the actually edible mushrooms, how many did we catch
- **F1-Score** - harmonic mean of precision and recall

## Notes

- This was written for a machine learning course assignment
- The classifier assumes all features are categorical (which they are for this dataset)
- No external libraries needed, just plain Java

## References

- [UCI Mushroom Dataset](https://archive.ics.uci.edu/ml/datasets/mushroom)
- Mitchell, T. (1997). Machine Learning. McGraw-Hill. (Chapter 6 covers Naive Bayes)

