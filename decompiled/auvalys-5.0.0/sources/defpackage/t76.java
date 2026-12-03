package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class t76 {
    public static final long a = hk8.m(0, Float.NaN);
    public static final /* synthetic */ int b = 0;

    public static final s76 a(s76 s76Var, int i, int i2, long j, o69 o69Var, ne6 ne6Var, aj4 aj4Var, int i3, int i4, n79 n79Var) {
        long j2;
        int i5 = i;
        int i6 = i2;
        long j3 = j;
        o69 o69Var2 = o69Var;
        ne6 ne6Var2 = ne6Var;
        aj4 aj4Var2 = aj4Var;
        int i7 = i3;
        int i8 = i4;
        n79 n79Var2 = n79Var;
        if (i5 == 0 || i5 == s76Var.a) {
            if ((j3 & 1095216660480L) == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                if (e89.a(j3, s76Var.c)) {
                }
            }
            if ((o69Var2 == null || o69Var2.equals(s76Var.d)) && ((i6 == 0 || i6 == s76Var.b) && ((ne6Var2 == null || ne6Var2.equals(s76Var.e)) && ((aj4Var2 == null || aj4Var2.equals(s76Var.f)) && ((i7 == 0 || i7 == s76Var.g) && ((i8 == 0 || i8 == s76Var.h) && (n79Var2 == null || n79Var2.equals(s76Var.i)))))))) {
                return s76Var;
            }
        } else {
            j2 = 0;
        }
        if ((j3 & 1095216660480L) == j2) {
            j3 = s76Var.c;
        }
        if (o69Var2 == null) {
            o69Var2 = s76Var.d;
        }
        if (i5 == 0) {
            i5 = s76Var.a;
        }
        if (i6 == 0) {
            i6 = s76Var.b;
        }
        ne6 ne6Var3 = s76Var.e;
        if (ne6Var3 != null && ne6Var2 == null) {
            ne6Var2 = ne6Var3;
        }
        if (aj4Var2 == null) {
            aj4Var2 = s76Var.f;
        }
        if (i7 == 0) {
            i7 = s76Var.g;
        }
        if (i8 == 0) {
            i8 = s76Var.h;
        }
        if (n79Var2 == null) {
            n79Var2 = s76Var.i;
        }
        return new s76(i5, i6, j3, o69Var2, ne6Var2, aj4Var2, i7, i8, n79Var2);
    }
}
