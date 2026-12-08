package challenge._2026;

import base.Solution;
import base.utils.LongCoord;
import base.utils.LongDirection;
import base.utils.Pair;
import base.utils.SplitPair;
import com.microsoft.z3.Context;
import com.microsoft.z3.Model;
import com.microsoft.z3.RatNum;
import com.microsoft.z3.RealExpr;
import com.microsoft.z3.Solver;
import com.microsoft.z3.Status;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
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

  private Optional<SplitPair<String, LongCoord>> handleIsAt(String in) {
    // A is at 10,15
    String[] split = in.split(" is at ");
    String[] split1 = split[1].split(",");
    LongCoord c = new LongCoord(Long.parseLong(split1[0]), Long.parseLong(split1[1]));
    return Optional.of(new SplitPair<>(split[0], c));
  }

  private Optional<SplitPair<String, LongCoord>> handleFrom(Map<String, LongCoord> known,
      String in) {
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

  private Optional<SplitPair<String, LongCoord>> handleBetween(Map<String, LongCoord> known,
      String in) {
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

  public void partTwo() {
    log.info("# Part 2 #");

    solve(lines);
  }

  private void solve(List<String> in) {
    try (Context ctx = new Context()) {
      Solver solver = ctx.mkSolver();
      Map<String, Pair<RealExpr>> knownExpr = new HashMap<>();
      RatNum two = ctx.mkReal(2);

      Function<String, Pair<RealExpr>> getExpr = name -> knownExpr.computeIfAbsent(name,
          s -> new Pair<>(ctx.mkRealConst(s + "_x"), ctx.mkRealConst(s + "_y")));

      for (String line : in) {
        String[] split = line.split(" ");
        String id = split[0];
        Pair<RealExpr> exprs = getExpr.apply(id);

        if (line.contains(" is at ")) {
          // A is at 123,456
          String[] splitter = line.split(" is at ");
          LongCoord c = coordFromString(splitter[1]);
          solver.add(ctx.mkEq(exprs.getLeft(), ctx.mkReal(c.c())));
          solver.add(ctx.mkEq(exprs.getRight(), ctx.mkReal(c.r())));

        } else if (line.contains(" from ")) {
          // A is -1,-1 from B
          String[] splitter = line.split(" is ");
          String[] splitter1 = splitter[1].split(" from ");

          LongCoord c = coordFromString(splitter1[0]);
          String otherId = splitter1[1];
          Pair<RealExpr> otherExprs = getExpr.apply(otherId);

          solver.add(ctx.mkEq(exprs.getLeft(), ctx.mkAdd(otherExprs.getLeft(), ctx.mkReal(c.c()))));
          solver.add(
              ctx.mkEq(exprs.getRight(), ctx.mkAdd(otherExprs.getRight(), ctx.mkReal(c.r()))));
        } else if (line.contains(" is between ")) {
          // SHOVEL is between F and C
          String[] splitter = line.split(" is between ");
          String[] splitter1 = splitter[1].split(" and ");
          String first = splitter1[0];
          String second = splitter1[1];
          final Pair<RealExpr> oneExpr = getExpr.apply(first);
          final Pair<RealExpr> twoExpr = getExpr.apply(second);

          solver.add(ctx.mkEq(ctx.mkMul(exprs.getLeft(), two),
              ctx.mkAdd(oneExpr.getLeft(), twoExpr.getLeft())));
          solver.add(ctx.mkEq(ctx.mkMul(exprs.getRight(), two),
              ctx.mkAdd(oneExpr.getRight(), twoExpr.getRight())));
        }

      }

      Status status = solver.check();
      if (status != Status.SATISFIABLE) {
        throw new IllegalArgumentException();
      }

      Model model = solver.getModel();
      Pair<RealExpr> shovel = knownExpr.get("SHOVEL");
      Pair<RealExpr> x = knownExpr.get("X");

      final var shovelX = model.eval(shovel.getLeft(), true);
      final var shovelY = model.eval(shovel.getRight(), true);
      LongCoord shovelCoord = new LongCoord(Long.parseLong(shovelX.toString()),
          Long.parseLong(shovelY.toString()));
      log.info("SHOVEL: " + shovelCoord);

      final var xX = model.eval(x.getLeft(), true);
      final var xY = model.eval(x.getRight(), true);
      LongCoord xCoord = new LongCoord(Long.parseLong(xX.toString()),
          Long.parseLong(xY.toString()));
      log.info("X: " + xCoord);
    }
  }

  private LongCoord coordFromString(String in) {
    // string in the form: 123,456
    String[] split = in.split(",");
    return new LongCoord(Long.parseLong(split[0]), Long.parseLong(split[1]));
  }

  public void lore() {
    log.info(lore);
  }
}