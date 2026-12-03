package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class l99 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ xe Y;
    public final /* synthetic */ ll5 Z;
    public final /* synthetic */ k99 h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ int j0;

    public /* synthetic */ l99(ll5 ll5Var, xe xeVar, k99 k99Var, boolean z, int i) {
        this.X = (byte) 0;
        this.Z = ll5Var;
        this.Y = xeVar;
        this.h0 = k99Var;
        this.i0 = z;
        this.j0 = i;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = this.j0;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                aa9.c(o42.t0(i | 1), this.Y, (lf1) obj, this.Z, this.h0, this.i0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                aa9.p(o42.t0(i | 1), this.Y, (lf1) obj, this.Z, this.h0, this.i0);
                break;
            default:
                ((Integer) obj2).getClass();
                aa9.h(o42.t0(i | 1), this.Y, (lf1) obj, this.Z, this.h0, this.i0);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ l99(xe xeVar, ll5 ll5Var, k99 k99Var, boolean z, int i, byte b) {
        this.X = b;
        this.Y = xeVar;
        this.Z = ll5Var;
        this.h0 = k99Var;
        this.i0 = z;
        this.j0 = i;
    }
}
