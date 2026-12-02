package challenge._2026;

import base.Solution;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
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
      if (next == -1) {
        continue;
      }
      int nextStepsTaken;
      if (next <= currIndex) {
        nextStepsTaken = ((6 - currIndex) + next);
      } else {
        nextStepsTaken = (next - currIndex);
      }
      steps += nextStepsTaken;
      log.debug(
          "Moving to [" + s + "] with steps: [" + nextStepsTaken + "] | running total: [" + steps
              + "]");
      currIndex = next;
    }
    log.info(steps);
  }

  public void partTwo() {
    log.info("# Part 2 #");
    String robotPathString = "roygbv";
    List<String> robotPath = new ArrayList<>(List.of(robotPathString.split("")));

    List<String> program = new ArrayList<>(List.of(wholeLines.split("")));
    program.removeLast();
    Map<String, Integer> instructionCounts = new HashMap<>();
    for (String step : program) {
      if (instructionCounts.containsKey(step)){
        instructionCounts.put(step, instructionCounts.get(step) + 1);
        //105+148+116+239+294
      } else {
        instructionCounts.put(step, 1);
      }
    }
    // Each repeat (R -> R) = 6 steps
    // Each transition (R -> V) = 5 steps
    

    log.info("R: " + (instructionCounts.get("r") - 1));
    log.info("V: " + (instructionCounts.get("v") - 1));
//    log.info("B: " + (instructionCounts.get("b") - 1));
    log.info("G: " + (instructionCounts.get("g") - 1));
    log.info("Y: " + (instructionCounts.get("y") - 1));
    log.info("O: " + (instructionCounts.get("o") - 1));

    int rs = (instructionCounts.get("r") * 6);
    int vs = ((instructionCounts.get("v")-1) * 6);
//    int bs = ((instructionCounts.get("b")-1) * 6);
    int gs = ((instructionCounts.get("g")-1) * 6);
    int ys = ((instructionCounts.get("y")-1) * 6);
    int os = ((instructionCounts.get("o")-1) * 6);

    log.info(rs + vs + gs + ys + os + 19);
  }


  public void lore() {
    log.info(lore);
  }
}