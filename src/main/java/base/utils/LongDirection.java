package base.utils;

public class LongDirection extends LongCoord {

  public LongDirection(long dR, long dC) {
    super(dR, dC);
  }

  public static LongDirection halve(LongDirection dir) {
    long row = dir.dR();
    long col = dir.dC();
    return new LongDirection(row / 2L, col / 2L);
  }

  public long dR() {
    return this.r();
  }

  public long dC() {
    return this.c();
  }
}