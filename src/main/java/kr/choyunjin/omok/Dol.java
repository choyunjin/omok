package kr.choyunjin.omok;

public class Dol {
    public static final int VALUE_RADIX = 36;

    private final int value;

    public Dol(int value) {
        this.value = value;
    }

    public int value() {
        return this.value;
    }

    public String displayValue() {
        return Integer.toString(this.value, Dol.VALUE_RADIX).toUpperCase();
    }

    @Override
    public boolean equals(Object rhsObj) {
        if (rhsObj instanceof Dol rhs) {
            return rhs.value == this.value;
        } else {
            return this == rhsObj;
        }
    }

    @Override
    public int hashCode() {
        return this.value;
    }
}