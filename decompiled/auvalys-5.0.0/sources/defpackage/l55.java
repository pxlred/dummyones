package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class l55 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ m55 Y;

    public /* synthetic */ l55(m55 m55Var, byte b) {
        this.X = b;
        this.Y = m55Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        m55 m55Var = this.Y;
        switch (b) {
            case 0:
                m55Var.t1();
                return dj9.a;
            case 1:
                return new dy5(m55Var.G0);
            default:
                x64 x64Var = (x64) m55Var.E0.getValue();
                return new dy5(x64Var != null ? x64Var.m0(0L) : 9205357640488583168L);
        }
    }
}
