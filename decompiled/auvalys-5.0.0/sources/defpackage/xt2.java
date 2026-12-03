package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xt2 extends q1 {
    public final /* synthetic */ byte Z = 1;
    public final Iterable h0;

    public xt2(fm3 fm3Var, int i) {
        super(fm3Var.size(), i);
        this.h0 = fm3Var;
    }

    @Override // defpackage.q1
    public final Object a(int i) {
        byte b = this.Z;
        Iterable iterable = this.h0;
        switch (b) {
            case 0:
                return ((yt2) iterable).X[i].iterator();
            default:
                return ((fm3) iterable).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt2(yt2 yt2Var, int i) {
        super(i, 0);
        this.h0 = yt2Var;
    }
}
