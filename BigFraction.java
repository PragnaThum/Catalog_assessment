import java.math.BigInteger;

public class BigFraction implements Comparable<BigFraction> {
    public BigInteger num, den; // numerator, denominator

    public BigFraction(BigInteger num, BigInteger den) {
        if (den.signum() == 0) throw new ArithmeticException("Divide by zero");
        if (den.signum() < 0) { num = num.negate(); den = den.negate(); }
        BigInteger gcd = num.gcd(den);
        this.num = num.divide(gcd);
        this.den = den.divide(gcd);
    }

    public BigFraction(BigInteger num) { this(num, BigInteger.ONE); }
    public BigFraction(long num) { this(BigInteger.valueOf(num), BigInteger.ONE); }

    public BigFraction add(BigFraction o) {
        BigInteger nq = this.num.multiply(o.den).add(o.num.multiply(this.den));
        BigInteger dq = this.den.multiply(o.den);
        return new BigFraction(nq, dq);
    }

    public BigFraction subtract(BigFraction o) {
        BigInteger nq = this.num.multiply(o.den).subtract(o.num.multiply(this.den));
        BigInteger dq = this.den.multiply(o.den);
        return new BigFraction(nq, dq);
    }

    public BigFraction multiply(BigFraction o) {
        return new BigFraction(num.multiply(o.num), den.multiply(o.den));
    }

    public BigFraction divide(BigFraction o) {
        return new BigFraction(num.multiply(o.den), den.multiply(o.num));
    }

    public BigFraction negate() { return new BigFraction(num.negate(), den); }

    @Override
    public int compareTo(BigFraction o) {
        return this.num.multiply(o.den).compareTo(o.num.multiply(this.den));
    }

    public BigInteger floor() { return num.divide(den); }
    public String toString() {
        if (den.equals(BigInteger.ONE)) return num.toString();
        return num.toString() + "/" + den.toString();
    }
}
