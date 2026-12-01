package challenge._2026;

import base.Solution;
import java.util.HashMap;
import java.util.List;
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

  public static void main(String[] args) {
    D01 solution = new D01(INPUT_FILE, LORE_FILE);
    solution.run();
  }

  public void partOne() {
    log.info("# Part 1 #");
    this.lore();

    Map<Integer, Integer> partMap = buildPartMap();

    List<Entry<Integer, Integer>> list = partMap.entrySet().stream()
        .sorted(Entry.comparingByValue()).toList().reversed();
    int val = list.get(0).getKey() * list.get(1).getKey() * list.get(2).getKey();
    System.out.println(val);
  }

  public void partTwo() {
    log.info("# Part 2 #");

    Map<Integer, Integer> partMap = buildPartMap();
    List<Entry<Integer, Integer>> list = partMap.entrySet().stream()
        .sorted(Entry.comparingByValue()).toList();
    int val = list.get(0).getKey() * list.get(1).getKey() * list.get(2).getKey();
    System.out.println(val);
  }

  private Map<Integer, Integer> buildPartMap() {
    return lines.stream()
        .map(Integer::parseInt)
        .collect(Collectors.toMap(Function.identity(), ignored -> 1, Integer::sum));
  }

  public void lore() {
    log.info(lore);
  }
}