package challenge._2026;

import base.Solution;
import java.util.ArrayList;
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

    String join = String.join("", lines);
//    Integer i = parseBarcode(join);
//    log.info(i);
    // ...
  }

  private Integer parseBarcode(String s) {
    Set<String> uniqueCharsInCode = getUniqueCharsInCode(s);
    if (uniqueCharsInCode.size() <= 1) {
      return 1;
    }
    int patternSizeToTry = uniqueCharsInCode.size();
    while (patternSizeToTry <= s.length()) {
      List<String> possible = generatePossiblePatterns(uniqueCharsInCode, patternSizeToTry);
      for (String string : possible) {
        if (doesPatternMakeCode(string, s)) {
          return string.length();
        }
      }
      patternSizeToTry++;
    }
    log.error("oops");
    return -999999;
  }

  private Set<String> getUniqueCharsInCode(String code) {
    HashSet<String> uniqueChars = new HashSet<>(List.of(code.split("")));
    uniqueChars.remove("?");
    return uniqueChars;
  }

  private List<String> generatePossiblePatterns(Set<String> options, int ofSize) {
    List<String> patterns = new ArrayList<>();
    if (options.isEmpty() || ofSize < options.size()) {
      return patterns;
    }

    generatePatterns(options.stream().sorted().toList(), ofSize, new HashSet<>(),
        new StringBuilder(), patterns);
    return patterns;
  }

  private void generatePatterns(List<String> options, int ofSize, Set<String> usedOptions,
      StringBuilder pattern, List<String> patterns) {
    if (pattern.length() == ofSize) {
      if (usedOptions.containsAll(options)) {
        patterns.add(pattern.toString());
      }
      return;
    }

    for (String option : options) {
      int previousLength = pattern.length();
      pattern.append(option);
      boolean newlyUsed = usedOptions.add(option);

      generatePatterns(options, ofSize, usedOptions, pattern, patterns);

      if (newlyUsed) {
        usedOptions.remove(option);
      }
      pattern.setLength(previousLength);
    }
  }

  private boolean doesPatternMakeCode(String pattern, String code) {
    String[] testCode = buildPatternIntoCode(pattern, code);
    String[] split = code.split("");
    for (int i = 0; i < split.length; i++) {
      if (split[i].equals("?")) {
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