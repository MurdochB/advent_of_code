package challenge._2026;

import base.Solution;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class D08 extends Solution {

  private final Logger log = LogManager.getLogger(D08.class);

  private static final String INPUT_FILE = "2026/inputs/08.txt";
  private static final String LORE_FILE = "2026/lore/08.txt";

  private D08(String inputFile, String loreFile) {
    super(inputFile, loreFile);
  }

  static void main() {
    D08 solution = new D08(INPUT_FILE, LORE_FILE);
    solution.run();
  }

  public void partOne() {
    log.info("# Part 1 #");
    this.lore();

    PassDetails details = parseInput();

    String pass = details.seed;
    int step = 1;
    while (pass.length() <= details.start + details.length) {
      pass = expand(pass, step);
      step++;
    }
    log.info(pass.substring(details.start - 1, (details.start - 1 + details.length)));
  }

  private String expand(String pass, int step) {
    String sub = pass.substring(step - 1, (step * 2) - 1);
    StringBuilder sb = new StringBuilder();
    sb.append(sub).reverse();
    return pass + sb;
  }

  public void partTwo() {
    log.info("# Part 2 #");

    PassDetails details = parseInput();
    long revisedStart = details.start + 100000000000000L;
    StringBuilder pass = new StringBuilder();
    for (long i = revisedStart; i < revisedStart + details.length; i++) {
      pass.append(letterAtPos(i));
    }
    log.info(pass);
  }

  private String letterAtPos(long pos) {
    // pos 1 -> 8 are the initial seed
    // pos 9            is copied from pos 1
    // pos 10,11        is copied from pos 3,2
    // pos 12,13,14     is copied from pos 5,4,3
    // pos 15,16,17,18  is copied from pos 7,6,5,4
    // etc...
    // Builds to be triangular numbers,
    log.info("1 " + reverseTriangle(1));
    log.info("2 " + reverseTriangle(2));
    log.info("3 " + reverseTriangle(3));
    log.info("4 " + reverseTriangle(4));
    log.info("5 " + reverseTriangle(5));
    log.info("6 " + reverseTriangle(6));
    log.info("7 " + reverseTriangle(7));
    log.info("8 " + reverseTriangle(8));
    log.info("9 " + reverseTriangle(9));
    log.info("10 " + reverseTriangle(10));
    log.info("11 " + reverseTriangle(11));

    return String.valueOf(pos);
  }

  private double reverseTriangle(double n) {
    return Math.ceil(Math.sqrt((2L * n + (double) 1 / 4)) - 0.5);
  }

  private PassDetails parseInput() {
    String seed = lines.getFirst().split("Seed: ")[1];
    int start = Integer.parseInt(lines.get(1).split("Password start: ")[1]);
    int length = Integer.parseInt(lines.get(2).split("Password length: ")[1]);
    return new PassDetails(seed, start, length);
  }

  private record PassDetails(String seed, int start, int length) {

  }

  public void lore() {
    log.info(lore);
  }
}