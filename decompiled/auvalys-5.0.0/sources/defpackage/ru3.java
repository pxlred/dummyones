package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ru3 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ um Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ f13 i0;
    public final /* synthetic */ x13 j0;
    public final /* synthetic */ um k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ String m0;
    public final /* synthetic */ hl3 n0;
    public final /* synthetic */ List o0;
    public final /* synthetic */ boolean p0;
    public final /* synthetic */ k76 q0;

    public /* synthetic */ ru3(um umVar, boolean z, boolean z2, f13 f13Var, x13 x13Var, um umVar2, String str, String str2, hl3 hl3Var, List list, boolean z3, k76 k76Var, byte b) {
        this.X = b;
        this.Y = umVar;
        this.Z = z;
        this.h0 = z2;
        this.i0 = f13Var;
        this.j0 = x13Var;
        this.k0 = umVar2;
        this.l0 = str;
        this.m0 = str2;
        this.n0 = hl3Var;
        this.o0 = list;
        this.p0 = z3;
        this.q0 = k76Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    ll5 ll5VarP = e32.P(b33Var, l68.c);
                    nb0 nb0Var = t.n0;
                    b85 b85VarC = de0.c(nb0Var, false);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarP);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, b85VarC);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    um umVar = this.Y;
                    boolean zI = b33Var.i(umVar);
                    Object objP = b33Var.P();
                    if (zI || objP == kf1.a) {
                        objP = new l60(umVar, (byte) 1);
                        b33Var.k0(objP);
                    }
                    f13 f13Var = (f13) objP;
                    float f = this.Z ? 0.48f : 0.3f;
                    boolean z = this.h0;
                    f13 f13Var2 = this.i0;
                    cw3.a(f13Var, f, false, z ? f13Var2 : null, b33Var, 0, 4);
                    st3.c(rr5.f0(bi1.O(bi1.O(il5.b, bi1.k), bi1.n), 16.0f), nb0Var, rw.Y(2088457253, new qc(this.j0, this.k0, umVar, this.l0, this.m0, this.n0, this.o0, f13Var2, this.p0, this.q0), b33Var), b33Var, 3120, 4);
                    b33Var.q(true);
                    break;
                }
                break;
            default:
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    b33Var2.V();
                    break;
                } else {
                    cw3.b(0, b33Var2);
                    st3.d(cw3.a.a(cw3.j(b33Var2)), rw.Y(562286977, new ru3(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, (byte) 0), b33Var2), b33Var2, 56);
                    break;
                }
        }
        return dj9Var;
    }
}
