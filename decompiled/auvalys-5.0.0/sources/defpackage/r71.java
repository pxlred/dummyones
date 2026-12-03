package defpackage;

import ai.onnxruntime.R;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r71 implements v13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ r71(int i, int i2, String str, zq5 zq5Var, zq5 zq5Var2) {
        this.Y = i;
        this.Z = i2;
        this.h0 = str;
        this.i0 = zq5Var;
        this.j0 = zq5Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        Object obj3 = this.h0;
        dj9 dj9Var = dj9.a;
        int i = this.Z;
        Object obj4 = this.j0;
        Object obj5 = this.i0;
        byte b2 = 1;
        switch (b) {
            case 0:
                String str = (String) obj3;
                zq5 zq5Var = (zq5) obj5;
                zq5 zq5Var2 = (zq5) obj4;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    il5 il5Var = il5.b;
                    ll5 ll5VarB = bi1.B(b33Var, il5Var);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, ka1VarA);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    String strJ = un9.j(R.string.playlists_upload_i_of_n, new Object[]{Integer.valueOf(this.Y), Integer.valueOf(i)}, b33Var);
                    rb2 rb2Var = i89.b;
                    b89 b89Var = ((dh9) b33Var.k(rb2Var)).e;
                    rb2 rb2Var2 = i89.a;
                    z69.b(strJ, null, ((k76) b33Var.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, 0, 0, 131066);
                    z69.b(str, null, ((k76) b33Var.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(rb2Var)).d, b33Var, 0, 24576, 114682);
                    d6.j(b33Var, l68.h(il5Var, 12.0f));
                    long j = ((k76) b33Var.k(rb2Var2)).h;
                    long j2 = ((k76) b33Var.k(rb2Var2)).c;
                    ll5 ll5VarF = l68.f(il5Var, 1.0f);
                    Object objP = b33Var.P();
                    if (objP == kf1.a) {
                        objP = new q71(zq5Var, zq5Var2, b2);
                        b33Var.k0(objP);
                    }
                    dz6.c((f13) objP, ll5VarF, j, j2, 0, 0.0f, null, b33Var, 54, 112);
                    b33Var.q(true);
                    break;
                }
            case 1:
                ((Integer) obj2).getClass();
                k02.e(this.h0, this.Y, (ua4) obj5, (ce1) obj4, (lf1) obj, o42.t0(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                aa9.k((ca9) obj3, (ll5) obj5, (k99) obj4, this.Y, (lf1) obj, o42.t0(i | 1));
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ r71(ca9 ca9Var, ll5 ll5Var, k99 k99Var, int i, int i2) {
        this.h0 = ca9Var;
        this.i0 = ll5Var;
        this.j0 = k99Var;
        this.Y = i;
        this.Z = i2;
    }

    public /* synthetic */ r71(Object obj, int i, ua4 ua4Var, ce1 ce1Var, int i2) {
        this.h0 = obj;
        this.Y = i;
        this.i0 = ua4Var;
        this.j0 = ce1Var;
        this.Z = i2;
    }
}
