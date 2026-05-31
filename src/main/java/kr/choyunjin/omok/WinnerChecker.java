package kr.choyunjin.omok;

class WinnerChecker {
    private final int mok;
    private int sameDolCount;
    private Dol lastDol;

    public WinnerChecker(int mok) {
        this.mok = mok;
        this.sameDolCount = 0;
        this.lastDol = null;
    }

    public boolean check(Dol dol) {
        if (lastDol != null && dol != null && lastDol.equals(dol)) {
            this.sameDolCount++;
            if (this.sameDolCount >= this.mok) {
                return true;
            }
        } else {
            this.sameDolCount = 0;
            this.lastDol = dol;
            if (this.lastDol != null) this.sameDolCount++;
        }

        return false;
    }
}