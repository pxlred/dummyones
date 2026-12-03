package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yb0 {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;

    public yb0(double d, double d2, double d3, double d4, double d5) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
    }

    public final double a(double d) {
        double d2 = (6.283185307179586d * d) / 48000.0d;
        double dCos = Math.cos(d2);
        double dSin = Math.sin(d2);
        double d3 = 2.0d * d2;
        double dCos2 = Math.cos(d3);
        double dSin2 = Math.sin(d3);
        double d4 = this.b;
        double d5 = (d4 * dCos) + this.a;
        double d6 = this.c;
        double d7 = (d6 * dCos2) + d5;
        double d8 = -((d6 * dSin2) + (d4 * dSin));
        double d9 = this.d;
        double d10 = this.e;
        double d11 = (dCos2 * d10) + (dCos * d9) + 1.0d;
        double d12 = -((d10 * dSin2) + (d9 * dSin));
        return Math.log10(Math.max(((d8 * d8) + (d7 * d7)) / ((d12 * d12) + (d11 * d11)), 1.0E-24d)) * 10.0d;
    }
}
