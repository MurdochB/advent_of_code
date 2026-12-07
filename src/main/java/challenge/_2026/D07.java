package challenge._2026;

import base.Solution;
import base.utils.Coord;
import base.utils.Direction;
import base.utils.LongCoord;
import base.utils.LongDirection;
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

    Map<String, LongCoord> namedCoords = new HashMap<>();
    while (!namedCoords.containsKey("SHOVEL")) {
      for (String line : lines) {
        Optional<SplitPair<String, LongCoord>> parse = parse(namedCoords, line);
        parse.ifPresent(p -> namedCoords.putIfAbsent(p.getLeft(), p.getRight()));
      }
    }
    log.info(namedCoords.get("SHOVEL"));
  }

  public void partTwo() {
    log.info("# Part 2 #");

    Map<String, LongCoord> namedCoords = new HashMap<>();
    while (!namedCoords.containsKey("X")) {
      List<String> cantProcess = new ArrayList<>();
      for (String line : lines) {
        Optional<SplitPair<String, LongCoord>> parse = parse(namedCoords, line);
        parse.ifPresent(p -> namedCoords.putIfAbsent(p.getLeft(), p.getRight()));
        if (parse.isEmpty()) {
          cantProcess.add(line);
        }
      }
      log.info(namedCoords.size());
    }
    log.info(namedCoords.get("X"));
  }

  private Optional<SplitPair<String, LongCoord>> parse(Map<String, LongCoord> known, String line) {
    if (line.contains(" is at ")) {
      return handleIsAt(line);
    } else if (line.contains(" from ")) {
      return handleFrom(known, line);
    } else if (line.contains(" is between ")) {
      return handleBetween(known, line);
    }
    return Optional.empty();
  }

  private Optional<SplitPair<String, LongCoord>> handleIsAt(String in){
    // A is at 10,15
    String[] split = in.split(" is at ");
    String[] split1 = split[1].split(",");
    LongCoord c = new LongCoord(Long.parseLong(split1[0]), Long.parseLong(split1[1]));
    return Optional.of(new SplitPair<>(split[0], c));
  }

  private Optional<SplitPair<String, LongCoord>> handleFrom(Map<String, LongCoord> known, String in){
    // A is -1,-1 from B
    String[] split = in.split(" is ");
    String[] split1 = split[1].split(" from ");
    String[] split2 = split1[0].split(",");

    LongCoord c0 = known.get(split[0]);
    LongCoord c1 = known.get(split1[1]);
    if (c1 == null && c0 != null) {
      LongDirection dir = new LongDirection(Long.parseLong(split2[0]), Long.parseLong(split2[1]));
      LongCoord newC = c0.relative(flipDir(dir));
      return Optional.of(new SplitPair<>(split1[1], newC));
    }
    if (c1 != null && c0 == null) {
      LongDirection dir = new LongDirection(Long.parseLong(split2[0]), Long.parseLong(split2[1]));
      LongCoord c = c1.relative(dir);
      return Optional.of(new SplitPair<>(split[0], c));
    }
    return Optional.empty();
  }

  private Optional<SplitPair<String, LongCoord>> handleBetween(Map<String, LongCoord> known, String in){
    // A is between B and C
    String[] split = in.split(" is between ");
    String[] split1 = split[1].split(" and ");
    LongCoord c0 = known.get(split[0]);
    LongCoord c1 = known.get(split1[0]);
    LongCoord c2 = known.get(split1[1]);
    if (c0 != null) {
      if (c1 != null && c2 == null) {
        LongDirection dir = c1.distance(c0);
        return Optional.of(new SplitPair<>(split1[1], c0.relative(dir)));
      }
      if (c1 == null && c2 != null) {
        LongDirection dir = c2.distance(c0);
        return Optional.of(new SplitPair<>(split1[0], c0.relative(dir)));
      }
    }
    if (c1 == null) {
      return Optional.empty();
    }
    if (c2 == null) {
      return Optional.empty();
    }
    return Optional.of(new SplitPair<>(split[0], c1.between(c2)));
  }

  public LongDirection flipDir(LongDirection dir) {
    long c = dir.dC();
    long r = dir.dR();
    return new LongDirection(-c, -r);
  }

  public void lore() {
    log.info(lore);
  }
}