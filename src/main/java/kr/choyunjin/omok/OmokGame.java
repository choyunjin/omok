package kr.choyunjin.omok;

public class OmokGame {
    private int mok;
    private int tableSize;
    private Dol[][] table;

    public OmokGame() {
        this(5);
    }

    public OmokGame(int mok) {
        this(mok, 19);
    }

    public OmokGame(int mok, int tableSize) {
        this.mok = mok;
        this.table = new Dol[tableSize][tableSize];
        this.tableSize = tableSize;
    }

    public int tableSize() {
        return this.tableSize;
    }

    public Dol getDol(int x, int y) {
        return this.table[x][y];
    }

    public void setDol(int x, int y, Dol dol) {
        this.table[x][y] = dol;
    }

    /**
     * 어떤 위치에 대하여 가로, 세로, 대각선으로
     * 앞 뒤 `mok`개 돌을 비교하여
     * 그 자리의 돌이 승자인지 여부를 반환함.
     */
    public OmokResult isWinner(int x, int y) {
        Point[] p = this.findPerpendicularVictory(x, y);
        Point[] d = this.findDiagonalVictory(x, y);

        if (p != null) return new OmokResult(p, this.table[x][y]);
        if (d != null) return new OmokResult(d, this.table[x][y]);
        else return null;
    }

    private Point[] makePoints(MakePoint makePoint) {
        Point[] points = new Point[this.mok];
        for (int i = 0; i < this.mok; i++) {
            points[i] = makePoint.makePoint(this.mok - 1 - i);
        }

        return points;
    }

    // 가로 + 세로.
    private Point[] findPerpendicularVictory(int x, int y) {
        int x0 = Math.max(x - (this.mok - 1), 0);
        int y0 = Math.max(y - (this.mok - 1), 0);
        int x1 = Math.min(x + (this.mok - 1), this.tableSize - 1);
        int y1 = Math.min(y + (this.mok - 1), this.tableSize - 1);

        // 가로축.
        for (int j = y0; j <= y1; j++) {
            WinnerChecker checker = new WinnerChecker(this.mok);
            for (int i = x0; i <= x1; i++) {
                if (checker.check(this.table[i][j])) {
                    // 변수 i, j가 수정될 여지가 있으면 컴파일 에러가 남.
                    final int ii = i, jj = j;
                    return this.makePoints(k -> new Point(ii - k, jj));
                }
            }
        }

        // 세로축.
        for (int i = x0; i <= x1; i++) {
            WinnerChecker checker = new WinnerChecker(this.mok);
            for (int j = y0; j <= y1; j++) {
                if (checker.check(this.table[i][j])) {
                    final int ii = i, jj = j;
                    return this.makePoints(k -> new Point(ii, jj - k));
                }
            }
        }

        return null;
    }

    // 대각선.
    private Point[] findDiagonalVictory(int x, int y) {
        int plus = Math.min(
            Math.min(x + (this.mok - 1), this.tableSize - 1) - x,
            Math.min(y + (this.mok - 1), this.tableSize - 1) - y
        );
        int minus = Math.min(
            x - Math.max(x - (this.mok - 1), 0),
            y - Math.max(y - (this.mok - 1), 0)
        );
        int len = plus + minus + 1;

        int x0 = x - minus;
        int x1 = x + plus;
        int y0 = y - minus;

        WinnerChecker checker1 = new WinnerChecker(this.mok); // 대각선(서북-동남).
        WinnerChecker checker2 = new WinnerChecker(this.mok); // 대각선(서남-동북).
        for (int i = 0; i < len; i++) {
            // 대각선(서북-동남).
            if (checker1.check(this.table[x0 + i][y0 + i])) {
                final int ii = i;
                return this.makePoints(k -> new Point(x0 + ii - k, y0 + ii - k));
            }

            // 대각선(서남-동북).
            if (checker2.check(this.table[x1 - i][y0 + i])) {
                final int ii = i;
                return this.makePoints(k -> new Point(x1 - ii - k, y0 + ii - k));
            }
        }

        return null;
    }
}