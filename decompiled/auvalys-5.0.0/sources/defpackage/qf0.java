package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qf0 {
    public static final fk7[] a;
    public static final fk7 b;

    static {
        fk7[] fk7VarArr = new fk7[8];
        for (int i = 0; i < 8; i++) {
            boolean z = (i & 4) != 0;
            boolean z2 = (i & 2) != 0;
            boolean z3 = (i & 1) != 0;
            float f = z2 ? 5.0f : 18.0f;
            float f2 = z3 ? 5.0f : 18.0f;
            fk7VarArr[i] = z ? hk7.c(18.0f, f, f2, 18.0f) : hk7.c(f, 18.0f, 18.0f, f2);
        }
        a = fk7VarArr;
        b = hk7.b(18.0f);
    }

    public static fk7 a(ix0 ix0Var) {
        ix0Var.getClass();
        if (ix0Var.c == hx0.Z) {
            return b;
        }
        return a[(ix0Var.b ? 4 : 0) + (ix0Var.f ? 2 : 0) + (ix0Var.g ? 1 : 0)];
    }
}
