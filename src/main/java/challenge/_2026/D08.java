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
    String seed = lines.getFirst().split("Seed: ")[1];
    int start = Integer.parseInt(lines.get(1).split("Password start: ")[1]);
    int length = Integer.parseInt(lines.get(2).split("Password length: ")[1]);

    String pass = seed;
    int step = 1;
    while (pass.length() <= start + length) {
      log.info(pass);
      pass = expand(pass, step);
      step++;
    }
    log.info(pass.substring(start - 1, (start - 1 + length)));
  }

  public void partTwo() {
    log.info("# Part 2 #");

  }

  private String expand(String pass, int step) {
    String sub = pass.substring(step - 1, (step * 2) - 1);
    StringBuilder sb = new StringBuilder();
    sb.append(sub).reverse();
    return pass + sb;
  }

  public void lore() {
    log.info(lore);
  }
}