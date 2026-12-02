package challenge._2026;

import base.Solution;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class D02 extends Solution {

  private final Logger log = LogManager.getLogger(D02.class);

  private static final String INPUT_FILE = "2026/inputs/02.txt";
  private static final String LORE_FILE = "2026/lore/02.txt";

  private D02(String inputFile, String loreFile) {
    super(inputFile, loreFile);
  }

  public static void main(String[] args) {
    D02 solution = new D02(INPUT_FILE, LORE_FILE);
    solution.run();
  }

  public void partOne() {
    log.info("# Part 1 #");
    this.lore();
    String robotPathString = "roygbv";
    List<String> robotPath = new ArrayList<>(List.of(robotPathString.split("")));

    int currIndex = 0;
    int steps = 0;
    for (String s : wholeLines.split("")) {
      int next = robotPath.indexOf(s);
      if (next == -1)
        continue;
      int nextStepsTaken;
      if (next <= currIndex) {
        nextStepsTaken = ((6 - currIndex) + next);
      } else {
        nextStepsTaken = (next - currIndex);
      }
      steps += nextStepsTaken;
      log.debug("Moving to [" + s + "] with steps: [" + nextStepsTaken + "] | running total: [" + steps + "]");
      currIndex = next;
    }
    log.info(steps);
  }

  public void partTwo() {
    log.info("# Part 2 #");

  }

  public void lore() {
    log.info(lore);
  }
}