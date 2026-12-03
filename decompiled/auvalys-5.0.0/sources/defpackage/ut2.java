package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ut2 implements fl7 {
    public static final ut2 a = new ut2();

    @Override // defpackage.fl7
    public final ll5 a(ll5 ll5Var, float f, boolean z) {
        if (f <= 0.0d) {
            eq3.a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return ll5Var.c(new e84(f, true));
    }
}
