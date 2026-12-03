package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ae5 implements ee5, re5 {
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ ae5(se5 se5Var, fc5 fc5Var, boolean z, boolean z2) {
        this.Z = se5Var;
        this.h0 = fc5Var;
        this.X = z;
        this.Y = z2;
    }

    @Override // defpackage.re5
    public void a(md5 md5Var) {
        se5 se5Var = (se5) this.Z;
        tk4 tk4VarW = se5Var.g.w(md5Var, fm3.n((fc5) this.h0), -1, -9223372036854775807L);
        tk4VarW.a(new m23(tk4VarW, new oh1(se5Var, md5Var, this.X, this.Y), (byte) 0), z22.X);
    }

    @Override // defpackage.ee5
    public void d(ld5 ld5Var, int i) {
        ld5Var.m(i, (sy7) this.Z, this.X, this.Y, ((md5) this.h0).c);
    }

    public /* synthetic */ ae5(sy7 sy7Var, boolean z, boolean z2, md5 md5Var) {
        this.Z = sy7Var;
        this.X = z;
        this.Y = z2;
        this.h0 = md5Var;
    }
}
