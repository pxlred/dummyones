package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gg0 extends fk1 {
    public /* synthetic */ Object h0;
    public final /* synthetic */ hg0 i0;
    public int j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg0(hg0 hg0Var, fk1 fk1Var) {
        super(fk1Var);
        this.i0 = hg0Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        this.h0 = obj;
        this.j0 |= Integer.MIN_VALUE;
        Object objH = this.i0.H(null, 0, 0L, this);
        return objH == jm1.X ? objH : new iw0(objH);
    }
}
