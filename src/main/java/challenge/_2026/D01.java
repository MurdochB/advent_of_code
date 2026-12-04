package challenge._2026;

import base.Solution;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class D01 extends Solution {

  private final Logger log = LogManager.getLogger(D01.class);

  private static final String INPUT_FILE = "2026/inputs/01.txt";
  private static final String LORE_FILE = "2026/lore/01.txt";

  private D01(String inputFile, String loreFile) {
    super(inputFile, loreFile);
  }

  static void main() {
    D01 solution = new D01(INPUT_FILE, LORE_FILE);
    solution.run();
  }

  public void partOne() {
    log.info("# Part 1 #");
    this.lore();

    Map<Integer, Integer> partMap = buildPartMap();
    int value = partMap.entrySet().stream()
        .sorted(Entry.<Integer, Integer>comparingByValue().reversed())
        .limit(3)
        .mapToInt(Entry::getKey)
        .reduce(1, (a, b) -> a * b);
    log.info(value);
  }

  public void partTwo() {
    log.info("# Part 2 #");

    Map<Integer, Integer> partMap = buildPartMap();
    int value = partMap.entrySet().stream()
        .sorted(Entry.comparingByValue())
        .limit(3)
        .mapToInt(Entry::getKey)
        .reduce(1, (a, b) -> a * b);
    log.info(value);
  }

  private Map<Integer, Integer> buildPartMap() {
    // Builds a map of each 'part ID' -> occurrences
    return lines.stream()
        .map(Integer::parseInt)
        .collect(Collectors.toMap(Function.identity(), ignored -> 1, Integer::sum));
  }

  public void lore() {
    log.info(lore);
  }
}