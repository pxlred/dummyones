package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ra5 implements ab5, re5 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ float Z;

    public /* synthetic */ ra5(Object obj, float f, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = f;
    }

    @Override // defpackage.re5
    public void a(md5 md5Var) {
        ((se5) this.Y).g.t.g(this.Z);
    }

    @Override // defpackage.ab5
    public void d(ph3 ph3Var, int i) {
        byte b = this.X;
        float f = this.Z;
        db5 db5Var = (db5) this.Y;
        switch (b) {
            case 0:
                ph3Var.v(db5Var.c, i, f);
                break;
            case 1:
                ph3Var.w(db5Var.c, i, f);
                break;
            default:
                int iG1 = db5Var.g1();
                mb5 mb5Var = db5Var.c;
                if (iG1 < 6) {
                    ph3Var.w(mb5Var, i, f);
                    break;
                } else {
                    ph3Var.o(mb5Var, i);
                    break;
                }
        }
    }
}
