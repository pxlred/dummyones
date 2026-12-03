package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d44 extends t1 {
    public final h34 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d44(u24 u24Var, h34 h34Var, String str) {
        super(u24Var, str);
        h34Var.getClass();
        this.f = h34Var;
        this.a.add("primitive");
    }

    @Override // defpackage.t1
    public final h34 F(String str) {
        str.getClass();
        if (str == "primitive") {
            return this.f;
        }
        qi0.n("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // defpackage.t1
    public final h34 T() {
        return this.f;
    }

    @Override // defpackage.rf1
    public final int f(tx7 tx7Var) {
        tx7Var.getClass();
        return 0;
    }
}
