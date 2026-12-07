package challenge._2026;

import base.Solution;
import base.utils.Coord;
import base.utils.Direction;
import base.utils.SplitPair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class D07 extends Solution {

  private final Logger log = LogManager.getLogger(D07.class);

  private static final String INPUT_FILE = "2026/inputs/07.txt";
  private static final String LORE_FILE = "2026/lore/07.txt";

  private D07(String inputFile, String loreFile) {
    super(inputFile, loreFile);
  }

  static void main() {
    D07 solution = new D07(INPUT_FILE, LORE_FILE);
    solution.run();
  }

  public void partOne() {
    log.info("# Part 1 #");
    this.lore();

    Map<String, Coord> namedCoords = new HashMap<>();
    while (!namedCoords.containsKey("SHOVEL")) {
      for (String line : lines) {
        Optional<SplitPair<String, Coord>> parse = parse(namedCoords, line);
        parse.ifPresent(p -> namedCoords.putIfAbsent(p.getLeft(), p.getRight()));
      }
    }
    log.info(namedCoords.get("SHOVEL"));
  }

  public void partTwo() {
    log.info("# Part 2 #");

    Map<String, Coord> namedCoords = new HashMap<>();
    while (!namedCoords.containsKey("X")) {
      log.info(namedCoords.size());
      for (String line : lines) {
        Optional<SplitPair<String, Coord>> parse = parse(namedCoords, line);
        parse.ifPresent(p -> namedCoords.putIfAbsent(p.getLeft(), p.getRight()));
      }
    }
    log.info(namedCoords.get("X"));
  }

  private Optional<SplitPair<String, Coord>> parse(Map<String, Coord> known, String line) {
    if (line.contains(" is at ")) {
      String[] split = line.split(" is at ");
      String[] split1 = split[1].split(",");
      Coord c = new Coord(Integer.parseInt(split1[0]), Integer.parseInt(split1[1]));
      return Optional.of(new SplitPair<>(split[0], c));
    } else if (line.contains(" from ")) {
      String[] split = line.split(" is ");
      String[] split1 = split[1].split(" from ");
      String[] split2 = split1[0].split(",");
      Coord relativeCoord = known.get(split1[1]);
      if (relativeCoord == null) {
        return Optional.empty();
      }
      Direction dir = new Direction(Integer.parseInt(split2[0]), Integer.parseInt(split2[1]));
      Coord c = relativeCoord.relative(dir);
      return Optional.of(new SplitPair<>(split[0], c));
    } else if (line.contains(" is between ")) {
      String[] split = line.split(" is between ");
      String[] split1 = split[1].split(" and ");
      Coord c1 = known.get(split1[0]);
      Coord c2 = known.get(split1[1]);
      if (c1 == null) {
        return Optional.empty();
      }
      if (c2 == null) {
        return Optional.empty();
      }
      return Optional.of(new SplitPair<>(split[0], c1.between(c2)));
    }
    return Optional.empty();
  }

  public void lore() {
    log.info(lore);
  }
}