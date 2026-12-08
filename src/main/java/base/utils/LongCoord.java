package base.utils;

public class LongCoord extends Pair<Long> {

  public LongCoord(long r, long c) {
    super(r, c);
  }

  public LongDirection distance(LongCoord other) {
    return new LongDirection(other.r() - r(), other.c() - c());
  }

  public long r() {
    return this.getLeft();
  }

  public long c() {
    return this.getRight();
  }

  public LongCoord relative(LongDirection d, long n) {
    return new LongCoord(r() + (n * d.dR()), c() + (n * d.dC()));
  }

  public LongCoord relative(LongDirection d) {
    return relative(d, 1);
  }

  public LongCoord between(LongCoord other) {
    return relative(LongDirection.halve(distance(other)));
  }

  public void setR(long r) {
    setLeft(r);
  }

  public void setC(long c) {
    setRight(c);
  }

  @Override
  public String toString() {
    return "r: " + this.r() + ", c:" + this.c();
  }
}