package challenge._2026;

import base.Solution;
import java.util.HashSet;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class D05 extends Solution {

  private final Logger log = LogManager.getLogger(D05.class);

  private static final String INPUT_FILE = "2026/inputs/05.txt";
  private static final String LORE_FILE = "2026/lore/05.txt";

  private D05(String inputFile, String loreFile) {
    super(inputFile, loreFile);
  }

  static void main() {
    D05 solution = new D05(INPUT_FILE, LORE_FILE);
    solution.run();
  }

  public void partOne() {
    log.info("# Part 1 #");
    this.lore();

    String[] buttons = parseButtons(wholeLines);

    Set<Integer> seenValues = new HashSet<>();
    seenValues.add(0);

    // For each button press
    for (int i = 0; i < 3; i++) {
      Set<Integer> nextToAdd = new HashSet<>();
      for (String button : buttons) {
        for (Integer seenValue : seenValues) {
          nextToAdd.add(Integer.parseInt(pressButton(button, String.valueOf(seenValue))));
        }
      }
      seenValues.addAll(nextToAdd);
    }
    int sum = seenValues.stream().mapToInt(Integer::intValue).sum();
    log.info(sum);

  }

  public void partTwo() {
    log.info("# Part 2 #");

    String[] buttons = parseButtons(wholeLines);

    Set<Integer> seenValues = new HashSet<>();
    seenValues.add(0);

    int prevSize = 0;
    while (prevSize != seenValues.size()) {
      prevSize = seenValues.size();
      Set<Integer> nextToAdd = new HashSet<>();
      for (String button : buttons) {
        for (Integer seenValue : seenValues) {
          nextToAdd.add(Integer.parseInt(safePressButton(button, String.valueOf(seenValue))));
        }
      }
      seenValues.addAll(nextToAdd);
    }
    int sum = seenValues.stream().mapToInt(Integer::intValue).sum();
    log.info(sum);
  }

  private String[] parseButtons(String input) {
    return input.substring(1, input.length() - 2).split("] \\[");
  }

  private String pressButton(String op, String in) {
    return switch (opType(op)) {
      case "bksp" -> bksp(in);
      case "oct" -> oct(in);
      case "mult" -> mult(op, in);
      case "div" -> div(op, in);
      case "convert" -> convert(op, in);
      case "blank" -> blank(op, in);
      default -> throw new IllegalStateException("Unexpected value: " + op);
    };
  }

  private String opType(String op) {
    String type = "blank";
    if (op.contains("->")) {
      type = "convert";
    }
    if (op.contains("*")) {
      type = "mult";
    }
    if (op.contains("/")) {
      type = "div";
    }
    if (op.contains("oct")) {
      type = "oct";
    }
    if (op.contains("bksp")) {
      type = "bksp";
    }
    return type;
  }

  private String bksp(String in) {
    if (in.length() == 1) {
      return "0";
    }
    return in.substring(0, in.length() - 1);
  }

  private String oct(String in) {
    return Integer.toOctalString(Integer.parseInt(in));
  }

  private String mult(String op, String in) {
    int i = Integer.parseInt(op.split("\\*")[1]);
    return String.valueOf(i * Integer.parseInt(in));
  }

  private String div(String op, String in) {
    int i = Integer.parseInt(op.split("/")[1]);
    return String.valueOf(Integer.parseInt(in) / i);
  }

  private String convert(String op, String in) {
    String[] split = op.split("->");
    return in.replace(split[0], split[1]);
  }

  private String blank(String op, String in) {
    if (in.equals("0")) {
      return op;
    }
    return in + op;
  }

  private String safePressButton(String op, String in) {
    String s = pressButton(op, in);
    if (s.length() > 4) {
      return in;
    }
    return s;
  }

  public void lore() {
    log.info(lore);
  }
}