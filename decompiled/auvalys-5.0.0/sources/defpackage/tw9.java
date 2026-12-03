package defpackage;

import java.math.RoundingMode;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tw9 implements ht7 {
    public final j86 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public tw9(j86 j86Var, int i, long j, long j2) {
        this.a = j86Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / j86Var.c;
        this.d = j3;
        this.e = h(j3);
    }

    @Override // defpackage.ht7
    public final boolean b() {
        return true;
    }

    @Override // defpackage.ht7
    public final gt7 e(long j) {
        j86 j86Var = this.a;
        long j2 = this.d - 1;
        long jI = ao9.i((j86Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = j86Var.c;
        long j3 = this.c;
        long jH = h(jI);
        jt7 jt7Var = new jt7(jH, (i * jI) + j3);
        if (jH >= j || jI == j2) {
            return new gt7(jt7Var, jt7Var);
        }
        long j4 = jI + 1;
        return new gt7(jt7Var, new jt7(h(j4), (i * j4) + j3));
    }

    @Override // defpackage.ht7
    public final long g() {
        return this.e;
    }

    public final long h(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = ao9.a;
        return ao9.S(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
