package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dv0 extends gr8 implements Comparable {
    public long o0;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        dv0 dv0Var = (dv0) obj;
        if (c(4) != dv0Var.c(4)) {
            return c(4) ? 1 : -1;
        }
        long j = this.k0 - dv0Var.k0;
        if (j == 0) {
            j = this.o0 - dv0Var.o0;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
