package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class mh0 implements gx, ab5, pf5 {
    public final /* synthetic */ long X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ mh0(long j, Object obj) {
        this.Y = obj;
        this.X = j;
    }

    @Override // defpackage.gx
    public tk4 apply(Object obj) {
        return ((sh0) ((ph0) this.Y).c).d((rh0) obj, this.X);
    }

    @Override // defpackage.ab5
    public void d(ph3 ph3Var, int i) {
        db5 db5Var = (db5) this.Y;
        ph3Var.b0(db5Var.c, i, this.X);
    }

    @Override // defpackage.pf5
    public Object i(tc5 tc5Var, md5 md5Var, int i) {
        return tc5Var.w(md5Var, fm3.n((fc5) this.Y), 0, this.X);
    }
}
