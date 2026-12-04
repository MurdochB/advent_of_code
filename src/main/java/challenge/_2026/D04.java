package challenge._2026;

import base.Solution;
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

    String bigBarcode = String.join("", lines);
    Integer barcode = parseBarcode(bigBarcode);
    log.info(barcode);
  }

  private Integer parseBarcode(String s) {
    for (int i = 1; i < s.length(); i++) {
      if (candidateExists(s, i)) {
        return i;
      }
    }
    return s.length();
  }

  private boolean candidateExists(String barcode, int len) {
    String[] code = new String[len];
    for (int i = 0; i < barcode.length(); i++) {
      String next = barcode.substring(i, i + 1);
      if (next.equals("?")) {
        continue;
      }
      String existing = code[i % len];
      if (existing == null) {
        code[i % len] = next;
      } else if (!next.equals(existing)) {
        return false;
      }
    }
    return true;
  }

  public void lore() {
    log.info(lore);
  }
}