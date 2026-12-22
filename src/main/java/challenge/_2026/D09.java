package challenge._2026;

import static base.utils.Direction.CARDINAL_DIRECTIONS;
import static base.utils.Direction.E;
import static base.utils.Direction.N;
import static base.utils.Direction.S;
import static base.utils.Direction.W;
import static base.utils.FileUtil.inputToGrid;

import base.Solution;
import base.utils.Coord;
import base.utils.Direction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class D09 extends Solution {

  private final Logger log = LogManager.getLogger(D09.class);

  private static final String INPUT_FILE = "2026/inputs/09.txt";
  private static final String LORE_FILE = "2026/lore/09.txt";

  private D09(String inputFile, String loreFile) {
    super(inputFile, loreFile);
  }

  static void main() {
    D09 solution = new D09(INPUT_FILE, LORE_FILE);
    solution.run();
  }

  public void partOne() {
    log.info("# Part 1 #");
    this.lore();

    String[][] grid = inputToGrid(lines);
    Map<Coord, String> board = mapAllCoords(grid);

    printGrid(grid);
    Map<Coord, String> updates;
    do {
      updates = new HashMap<>();
      for (Entry<Coord, String> entry : board.entrySet()) {
        if (entry.getValue().equals(".")) {
          Coord thisCoord = entry.getKey();

          String n = getCoordVal(grid, thisCoord.relative(N));
          String e = getCoordVal(grid, thisCoord.relative(E));
          String s = getCoordVal(grid, thisCoord.relative(S));
          String w = getCoordVal(grid, thisCoord.relative(W));

          n = allowedDirections(n).contains(N) ? n : "#";
          e = allowedDirections(e).contains(E) ? e : "#";
          s = allowedDirections(s).contains(S) ? s : "#";
          w = allowedDirections(w).contains(W) ? w : "#";

          String newState = updatedState(n, e, s, w);
          if (!newState.equals(".")) {
            log.info("updating: " + entry.getKey() + " to: " + newState);
            updates.put(thisCoord, newState);
          }
        }
      }
      log.info(updates.size());
      board.putAll(updates);
      for (Entry<Coord, String> update : updates.entrySet()) {
        grid[update.getKey().r()][update.getKey().c()] = update.getValue();
      }
      printGrid(grid);
    } while (!updates.isEmpty());

    log.info(costOfPrinting(grid));
  }

  private String updatedState(String n, String e, String s, String w) {
    // if more than 2 are walls - can't do it
    if (countWalls(n, e, s, w) > 2) {
      return ".";
    }
    if (isAWall(n) && isAWall(e) && !isAWall(s) && !isAWall(w)) {
      return "7";
    }
    if (isAWall(n) && !isAWall(e) && !isAWall(s) && isAWall(w)) {
      return "F";
    }
    if (!isAWall(n) && isAWall(e) && isAWall(s) && !isAWall(w)) {
      return "J";
    }
    if (!isAWall(n) && !isAWall(e) && isAWall(s) && isAWall(w)) {
      return "L";
    }
    if (!isAWall(n) && !isAWall(s) && isAWall(e) && isAWall(w)){
      return "|";
    }
    if (isAWall(n) && isAWall(s) && !isAWall(e) && !isAWall(w)){
      return "-";
    }
    return ".";
  }

  public void partTwo() {
    log.info("# Part 2 #");

    String[][] grid = inputToGrid(lines);
    log.info(costOfPrinting(grid));
  }

  private long costOfPrinting(String[][] grid) {
    long total = 0L;
    for (int r = 0; r < grid.length; r++) {
      for (int c = 0; c < grid[0].length; c++) {
        int base = switch (grid[r][c]) {
          case "|" -> 2;
          case "-" -> 3;
          case "F" -> 5;
          case "7" -> 7;
          case "L" -> 11;
          case "J" -> 13;
          default -> 0;
        };
        long posFactor = (1 + r) + (1000L * c);
        // log.info("r " + r + " c " + c + " | " + grid[r][c] + " - " + posFactor + " * " + base + " = " + posFactor * base);
        total += posFactor * base;
      }
    }
    return total;
  }

  private Map<Coord, String> mapAllCoords(String[][] grid) {
    Map<Coord, String> gridMap = new HashMap<>();
    for (int r = 0; r < grid.length; r++) {
      for (int c = 0; c < grid[0].length; c++) {
        gridMap.put(new Coord(r, c), grid[r][c]);
      }
    }
    return gridMap;
  }

  private String getCoordVal(String[][] grid, Coord coord) {
    if (isCoordInGrid(grid, coord)) {
      return grid[coord.r()][coord.c()];
    }
    return "#";
  }

  private boolean isCoordInGrid(String[][] grid, Coord coord) {
    return !(coord.r() < 0 || coord.r() >= grid.length ||
        coord.c() < 0 || coord.c() >= grid.length);
  }

  private List<Direction> allowedDirections(String shape) {
    // given a wire shape, what directions can connect
    List<Direction> dirs = new ArrayList<>();
    switch (shape) {
      case "." -> dirs.addAll(List.of(CARDINAL_DIRECTIONS));
      case "|" -> dirs.addAll(List.of(N, S));
      case "-" -> dirs.addAll(List.of(E, W));
      case "F" -> dirs.addAll(List.of(S, E));
      case "7" -> dirs.addAll(List.of(S, W));
      case "J" -> dirs.addAll(List.of(N, W));
      case "L" -> dirs.addAll(List.of(N, E));
    }
    return dirs;
  }

  private int countWalls(String... wall) {
    int count = 0;
    for (String s : wall) {
      if (!isAWall(s)) {
        count++;
      }
    }
    return count;
  }

  private boolean isAWall(String in) {
    return in.equals("#");
  }

  private void printGrid(String[][] grid) {
    for (int r = 0; r < grid.length; r++) {
      StringBuilder sb = new StringBuilder();
      for (String s : grid[r]) {
        sb.append(s);
      }
      log.info(sb.toString());
    }
  }

  public void lore() {
    log.info(lore);
  }
}