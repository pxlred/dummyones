package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ha1 {
    public static final double t = Math.sqrt(2.0d);
    public double c;
    public double d;
    public double e;
    public double f;
    public double g;
    public double h;
    public double j;
    public double l;
    public double m;
    public boolean r;
    public double s;
    public double a = 48000.0d;
    public int b = 2;
    public double i = 4.166666666666667E-4d;
    public final double[] k = new double[2];
    public double n = 1.0d;
    public double o = 1.0d;
    public final ga1 p = new ga1(0);
    public final ga1 q = new ga1(23);

    public static float c(double d) {
        double dAbs = Math.abs(d);
        if (dAbs <= 0.8d) {
            return (float) d;
        }
        double dTanh = (Math.tanh((dAbs - 0.8d) / 0.18d) * 0.18d) + 0.8d;
        if (d < 0.0d) {
            dTanh = -dTanh;
        }
        return (float) dTanh;
    }

    public final double a(double d, double d2) {
        return d < d2 ? Math.min(d2, d + this.i) : d > d2 ? Math.max(d2, d - this.i) : d;
    }

    public final void b() {
        rt.G0(this.k);
        this.p.a();
        this.q.a();
        this.r = false;
        this.s = 0.0d;
        this.d = this.c;
        this.f = this.e;
        this.h = this.g;
    }
}
