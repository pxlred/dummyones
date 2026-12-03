package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ql2 {
    public final sc9 a;
    public final int[] b;

    public ql2(sc9 sc9Var, int... iArr) {
        if (iArr.length == 0) {
            r55.N("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.a = sc9Var;
        this.b = iArr;
    }
}
