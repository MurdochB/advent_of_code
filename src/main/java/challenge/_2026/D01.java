package challenge._2026;

import base.Solution;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.Stream;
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

    Map<Integer, Integer> idToCount = new HashMap<>();
    for (String line : lines) {
      int i = Integer.parseInt(line);
      if (idToCount.containsKey(i)) {
        Integer i1 = idToCount.get(i) + 1;
        idToCount.put(i, i1);
      } else {
       idToCount.put(i, 1);
      }
    }
    List<Entry<Integer, Integer>> list = idToCount.entrySet().stream()
        .sorted(Entry.comparingByValue()).toList().reversed();
    int val = list.get(0).getKey() * list.get(1).getKey() * list.get(2).getKey();
    System.out.println(val);
    // ...
  }

  public void partTwo() {
    log.info("# Part 2 #");

    Map<Integer, Integer> idToCount = new HashMap<>();
    for (String line : lines) {
      int i = Integer.parseInt(line);
      if (idToCount.containsKey(i)) {
        Integer i1 = idToCount.get(i) + 1;
        idToCount.put(i, i1);
      } else {
        idToCount.put(i, 1);
      }
    }
    List<Entry<Integer, Integer>> list = idToCount.entrySet().stream()
        .sorted(Entry.comparingByValue()).toList();
    int val = list.get(0).getKey() * list.get(1).getKey() * list.get(2).getKey();
    System.out.println(val);
    // ...
  }

  public void lore() {
    log.info(lore);
  }
}