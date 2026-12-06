package challenge._2026;

import base.Solution;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class D06 extends Solution {

  private final Logger log = LogManager.getLogger(D06.class);

  private static final String INPUT_FILE = "2026/inputs/06.txt";
  private static final String LORE_FILE = "2026/lore/06.txt";

  private D06(String inputFile, String loreFile) {
    super(inputFile, loreFile);
  }

  static void main() {
    D06 solution = new D06(INPUT_FILE, LORE_FILE);
    solution.run();
  }

  public void partOne() {
    log.info("# Part 1 #");
    this.lore();

    Map<String, Set<String>> wires = buildWireMap(lines);

    while (wires.size() > 1) {
      Set<String> toRemove = new HashSet<>();
      for (Entry<String, Set<String>> entry : wires.entrySet()) {
        if (entry.getValue().size() < 4) {
          toRemove.add(entry.getKey());
        }
      }
      for (String removeMe : toRemove) {
        wires.remove(removeMe);
      }
      for (Entry<String, Set<String>> entry : wires.entrySet()) {
        entry.getValue().removeAll(toRemove);
      }
    }
    for (String finalWire : wires.keySet()) {
      log.info(finalWire);
    }

  }

  public void partTwo() {
    log.info("# Part 2 #");

    Map<String, Set<String>> wires = buildWireMap(lines);

  }

  private Map<String, Set<String>> buildWireMap(List<String> in) {
    Map<String, Set<String>> wires = new HashMap<>();
    for (String line : in) {
      Map<String, Set<String>> thisWire = parseWire(line);
      for (String k : thisWire.keySet()) {
        if (wires.containsKey(k)) {
          Set<String> merge = thisWire.get(k);
          merge.addAll(wires.get(k));
          wires.put(k, merge);
        } else {
          wires.put(k, thisWire.get(k));
        }
      }
    }
    return wires;
  }

  private Map<String, Set<String>> parseWire(String in) {
    Map<String, Set<String>> out = new HashMap<>();
    String[] split = in.split("-");
    String[] split1 = split[1].split(",");
    Set<String> connections = new HashSet<>(List.of(split1));
    out.put(split[0], connections);
    for (String connection : connections) {
      out.put(connection, new HashSet<>(List.of(split[0])));
    }
    return out;
  }

  public void lore() {
    log.info(lore);
  }
}