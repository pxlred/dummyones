package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yp7 {
    public final f13 a;
    public final f13 b;
    public final boolean c;

    public yp7(f13 f13Var, f13 f13Var2, boolean z) {
        this.a = f13Var;
        this.b = f13Var2;
        this.c = z;
    }

    public final String toString() {
        Object objA = this.a.a();
        Object objA2 = this.b.a();
        StringBuilder sb = new StringBuilder("ScrollAxisRange(value=");
        sb.append(objA);
        sb.append(", maxValue=");
        sb.append(objA2);
        sb.append(", reverseScrolling=");
        return u06.t(sb, this.c, ")");
    }
}
