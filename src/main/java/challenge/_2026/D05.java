package challenge._2026;

import base.Solution;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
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

    String[] split = wholeLines.substring(1, wholeLines.length() - 2).split("] \\[");

    Set<Integer> seenValues = new HashSet<>();
    seenValues.add(0);

    for (int i = 0; i < 3; i++) {
      Set<Integer> nextToAdd = new HashSet<>();
      for (String s : split) {
        for (Integer seenValue : seenValues) {
          String candidate = pressButton(s, String.valueOf(seenValue));
          nextToAdd.add(Integer.parseInt(candidate));
        }
      }
      seenValues.addAll(nextToAdd);
    }
    int total = 0;
    for (Integer seenValue : seenValues) {
      total += seenValue;
    }
    log.info(total);

  }

  private String pressButton(String op, String in) {
    //[9] [*9] [/2] [1->9] [oct] [bksp]
    String opSwitch = "blank";
    if (op.contains("->")) {
      opSwitch = "convert";
    }
    if (op.contains("*")) {
      opSwitch = "mult";
    }
    if (op.contains("/")) {
      opSwitch = "div";
    }
    if (op.contains("oct")) {
      opSwitch = "oct";
    }
    if (op.contains("bksp")) {
      opSwitch = "bksp";
    }
    return switch (opSwitch) {
      case "bksp" -> bksp(in);
      case "oct" -> oct(in);
      case "mult" -> mult(op, in);
      case "div" -> div(op, in);
      case "convert" -> convert(op, in);
      case "blank" -> blank(op, in);
      default -> throw new IllegalStateException("Unexpected value: " + op);
    };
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

  private String bksp(String in) {
    if (in.length() == 1) {
      return "0";
    }
    return in.substring(0, in.length() - 1);
  }

  private String oct(String in) {
    return Integer.toOctalString(Integer.parseInt(in));
  }

  public void partTwo() {
    log.info("# Part 2 #");

  }

  public void lore() {
    log.info(lore);
  }
}