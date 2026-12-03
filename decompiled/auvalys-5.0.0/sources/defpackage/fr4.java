package defpackage;

import ai.onnxruntime.R;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fr4 implements v13 {
    public final /* synthetic */ o27 X;
    public final /* synthetic */ r98 Y;
    public final /* synthetic */ wb4 Z;
    public final /* synthetic */ z83 h0;
    public final /* synthetic */ th6 i0;
    public final /* synthetic */ im1 j0;
    public final /* synthetic */ zq5 k0;
    public final /* synthetic */ k76 l0;
    public final /* synthetic */ m27 m0;
    public final /* synthetic */ b86 n0;

    public fr4(o27 o27Var, r98 r98Var, wb4 wb4Var, z83 z83Var, th6 th6Var, im1 im1Var, zq5 zq5Var, k76 k76Var, m27 m27Var, b86 b86Var) {
        this.X = o27Var;
        this.Y = r98Var;
        this.Z = wb4Var;
        this.h0 = z83Var;
        this.i0 = th6Var;
        this.j0 = im1Var;
        this.k0 = zq5Var;
        this.l0 = k76Var;
        this.m0 = m27Var;
        this.n0 = b86Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        lf1 lf1Var = (lf1) obj;
        int iIntValue = ((Number) obj2).intValue();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            il5 il5Var = il5.b;
            ll5 ll5VarB = bi1.B(b33Var, il5Var);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            o27 o27Var = this.X;
            boolean zI = b33Var.i(o27Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zI || objP == zh0Var) {
                objP = new zq4(o27Var, this.k0, (byte) 0);
                b33Var.k0(objP);
            }
            ll5 ll5VarM = l68.m(il5Var, 40.0f);
            k76 k76Var = this.l0;
            ah.f((f13) objP, ll5VarM, false, null, null, null, rw.Y(-1318406061, new rq4(k76Var, (byte) 1), b33Var), b33Var, 1572912, 60);
            String strI = un9.i(R.string.look_reorder, b33Var);
            ll5 ll5VarM2 = l68.m(il5Var, 40.0f);
            boolean zG = b33Var.g(strI);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new kk(strI, (byte) 4);
                b33Var.k0(objP2);
            }
            ll5 ll5VarB2 = nw7.b(ll5VarM2, false, (h13) objP2);
            String str = o27Var.a;
            r98 r98Var = this.Y;
            Integer numValueOf2 = Integer.valueOf(r98Var.size());
            wb4 wb4Var = this.Z;
            boolean zG2 = b33Var.g(wb4Var) | b33Var.i(o27Var);
            z83 z83Var = this.h0;
            boolean zI2 = zG2 | b33Var.i(z83Var);
            th6 th6Var = this.i0;
            boolean zI3 = zI2 | b33Var.i(th6Var);
            im1 im1Var = this.j0;
            boolean zI4 = zI3 | b33Var.i(im1Var);
            Object objP3 = b33Var.P();
            if (zI4 || objP3 == zh0Var) {
                er4 er4Var = new er4(wb4Var, this.m0, r98Var, o27Var, z83Var, th6Var, this.n0, im1Var);
                b33Var.k0(er4Var);
                objP3 = er4Var;
            }
            ll5 ll5VarC = xt8.c(ll5VarB2, str, numValueOf2, (PointerInputEventHandler) objP3);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarC);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            e86 e86Var = di3.a;
            fi3.a(wl1.f(null, "drag"), null, l68.m(il5Var, 22.0f), k76Var.f, b33Var, 432, 0);
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
