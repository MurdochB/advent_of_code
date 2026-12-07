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

    Map<String, Set<String>> corners = new HashMap<>();
    Map<String, Set<String>> borders = new HashMap<>();

    Set<String> onlyBorders = new HashSet<>();

    for (Entry<String, Set<String>> entry : wires.entrySet()) {
      if (entry.getValue().size() < 3) {
        corners.put(entry.getKey(), entry.getValue());
        onlyBorders.add(entry.getKey());
      } else if (entry.getValue().size() < 4) {
        borders.put(entry.getKey(), entry.getValue());
        onlyBorders.add(entry.getKey());
      }
    }

    /*
    4--9--2
    |  |  |
    1--6--5
    |  |  |
    3--8--7
     */
    /*
        1---2---3---4---5
        |   |   |   |   |
        6---7---8---9---10
        |   |   |   |   |
        11--12--13--14--15
        |   |   |   |   |
        16--17--18--19--20
        |   |   |   |   |
        21--22--23--24--25

        1-2,6
        2-1,7,3
        3-2,8,4
        4-3,9,5
        5-4,10
        6-1,7,11
        7-2,6,8,12
        8-3,7,9,13
        9-10,14,8,4
        10-9,5,15
        11-6,12,16
        12-11,7,13,17
        13-18,14,8,12
        14-9,13,15,19
        15-10,14,20
        16-11,17,21
        17-12,16,18,22
        18-13,17,19,23
        19-14,18,20,24
        20-15,19,25
        21-16,22
        22-21,17,23
        23-22,18,24
        24-23,19,25
        25-24,20



     */

    // for each orientation:
    // AB  AC  AD  AB  AC  AD
    // CD  BD  CB  DC  DB  BC
    //
    // BA  BC  BD  BA  BC  BD
    // CD  AD  CA  DC  DA  AC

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