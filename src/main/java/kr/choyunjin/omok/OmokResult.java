package kr.choyunjin.omok;

public class OmokResult {
    public Point[] points;
    public Dol winner;

    public OmokResult(Point[] points, Dol winner) {
        this.points = points;
        this.winner = winner;
    }
}