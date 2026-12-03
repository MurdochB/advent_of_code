package challenge._2026;

import static base.utils.Direction.N;
import static base.utils.Direction.E;
import static base.utils.Direction.S;
import static base.utils.Direction.W;
import static base.utils.Direction.SE;
import static base.utils.FileUtil.inputToGrid;

import base.Solution;
import base.utils.Coord;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class D03 extends Solution {

  private final Logger log = LogManager.getLogger(D03.class);

  private static final String INPUT_FILE = "2026/inputs/03.txt";
  private static final String LORE_FILE = "2026/lore/03.txt";

  private D03(String inputFile, String loreFile) {
    super(inputFile, loreFile);
  }

  public static void main(String[] args) {
    D03 solution = new D03(INPUT_FILE, LORE_FILE);
    solution.run();
  }

  public void partOne() {
    log.info("# Part 1 #");
    this.lore();

    String[][] forest = inputToGrid(lines);
    int maxWidth = forest.length;
    int maxHeight = forest[0].length;
    int maxDistance = Math.max(maxWidth, maxHeight);

    int artificial = 0;

    List<Coord> allTrees = findAllChars(forest, "#");

    for (Coord t : allTrees) {
      artificial += squaresMadeByTree(t, forest, allTrees, maxDistance);
    }
    log.info(artificial);
  }

  public void partTwo() {
    log.info("# Part 2 #");

    String[][] forest = inputToGrid(lines);
    int maxWidth = forest.length;
    int maxHeight = forest[0].length;
    int maxDistance = Math.max(maxWidth, maxHeight);

    int artificial = 0;

    List<Coord> allTrees = findAllChars(forest, "#");

    for (Coord t : allTrees) {
      artificial += rotatedSquaresMadeByTree(t, forest, allTrees, maxDistance);
    }
    log.info(artificial);

  }

  private int squaresMadeByTree(Coord tree, String[][] forest, List<Coord> allTrees,
      int maxSquareSize) {
    int count = 0;
    for (int i = 1; i < maxSquareSize; i++) {
      Coord e = tree.relative(E, i);
      Coord s = tree.relative(S, i);
      Coord se = tree.relative(SE, i);
      if (anyOutOfBounds(forest, e, s, se)) {
        return count;
      }
      if (allTrees.contains(e) && allTrees.contains(s) && allTrees.contains(se)) {
        count++;
      }
    }
    return count;
  }

  private int rotatedSquaresMadeByTree(Coord tree, String[][] forest, List<Coord> allTrees,
      int maxSquareSize) {
    int count = 0;
    for (int i = 1; i < maxSquareSize; i++) {
      for (int j = 0; j < maxSquareSize; j++) {
        Coord e = tree.relative(E, i);
        e = e.relative(S, j);
        Coord se = e.relative(S, i);
        se = se.relative(W, j);
        Coord s = se.relative(W, i);
        s = s.relative(N, j);

        if (anyOutOfBounds(forest, e, s, se)) {
          continue;
        }
        if (allTrees.contains(e) && allTrees.contains(s) && allTrees.contains(se)) {
          count++;
        }
      }

    }
    return count;
  }

  private List<Coord> findAllChars(String[][] grid, String charToFind) {
    List<Coord> found = new ArrayList<>();
    for (int r = 0; r < grid.length; r++) {
      for (int c = 0; c < grid[0].length; c++) {
        if (grid[r][c].equals(charToFind)) {
          found.add(new Coord(r, c));
        }
      }
    }
    return found;
  }

  private boolean anyOutOfBounds(String[][] grid, Coord... coords) {
    for (Coord coord : coords) {
      if (!isCoordInGrid(grid, coord)) {
        return true;
      }
    }
    return false;
  }


  private boolean isCoordInGrid(String[][] grid, Coord coord) {
    return !(coord.r() < 0 || coord.r() >= grid.length ||
        coord.c() < 0 || coord.c() >= grid.length);
  }

  public void lore() {
    log.info(lore);
  }
}