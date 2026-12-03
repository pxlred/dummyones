package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class fi1 {
    public static final yp5 a;

    static {
        di7 di7Var = l91.e;
        int i = di7Var.c;
        ci1 ci1Var = new ci1(di7Var, di7Var, 1);
        int i2 = di7Var.c;
        xy5 xy5Var = l91.x;
        int i3 = (xy5Var.c << 6) | i2;
        ei1 ei1Var = new ei1(di7Var, xy5Var, 0);
        int i4 = (i2 << 6) | xy5Var.c;
        ei1 ei1Var2 = new ei1(xy5Var, di7Var, 0);
        yp5 yp5Var = ls3.a;
        yp5 yp5Var2 = new yp5();
        yp5Var2.i(i | (i << 6), ci1Var);
        yp5Var2.i(i3, ei1Var);
        yp5Var2.i(i4, ei1Var2);
        a = yp5Var2;
    }
}
