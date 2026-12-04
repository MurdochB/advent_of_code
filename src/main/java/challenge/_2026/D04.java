package challenge._2026;

import base.Solution;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class D04 extends Solution {

  private final Logger log = LogManager.getLogger(D04.class);

  private static final String INPUT_FILE = "2026/inputs/04.txt";
  private static final String LORE_FILE = "2026/lore/04.txt";

  private D04(String inputFile, String loreFile) {
    super(inputFile, loreFile);
  }

  static void main() {
    D04 solution = new D04(INPUT_FILE, LORE_FILE);
    solution.run();
  }

  public void partOne() {
    log.info("# Part 1 #");
    this.lore();
    int sum = lines.stream().mapToInt(this::parseBarcode).sum();
    log.info(sum);
  }


  public void partTwo() {
    log.info("# Part 2 #");

    // ...
  }

  private Integer parseBarcode(String s) {
    Set<String> uniqueCharsInCode = getUniqueCharsInCode(s);
    if (uniqueCharsInCode.size() <= 1) {
      return 1;
    }
    List<String> possible = generatePossiblePatterns(uniqueCharsInCode, s.length());
    for (String string : possible) {
      if (doesPatternMakeCode(string, s)) {
        return string.length();
      }
    }
    log.error("oops");
    return -999999;
  }

  private Set<String> getUniqueCharsInCode(String code) {
    HashSet<String> uniqueChars = new HashSet<>(List.of(code.split("")));
    uniqueChars.remove("?");
    return uniqueChars;
  }

  private List<String> generatePossiblePatterns(Set<String> options, int maxSize) {
    List<String> patterns = new ArrayList<>();

    return Collections.emptyList();
  }

  private boolean doesPatternMakeCode(String pattern, String code) {
    String[] testCode = buildPatternIntoCode(pattern, code);
    String[] split = code.split("");
    for (int i = 0; i < split.length; i++) {
      if (testCode[i].equals("?")) {
        continue;
      } else if (split[i].equals(testCode[i])) {
        continue;
      }
      return false;
    }
    return true;
  }

  private String[] buildPatternIntoCode(String pattern, String code) {
    StringBuilder builder = new StringBuilder(pattern);
    while (builder.toString().length() < code.length()) {
      builder.append(pattern);
    }
    return builder.toString().split("");
  }

  public void lore() {
    log.info(lore);
  }
}