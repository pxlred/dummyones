package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nc8 implements y13 {
    public final /* synthetic */ v13 A0;
    public final /* synthetic */ r98 B0;
    public final /* synthetic */ zq5 C0;
    public final /* synthetic */ List X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ zq5 h0;
    public final /* synthetic */ a86 i0;
    public final /* synthetic */ h13 j0;
    public final /* synthetic */ h13 k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ boolean m0;
    public final /* synthetic */ ku7 n0;
    public final /* synthetic */ h13 o0;
    public final /* synthetic */ boolean p0;
    public final /* synthetic */ boolean q0;
    public final /* synthetic */ boolean r0;
    public final /* synthetic */ Context s0;
    public final /* synthetic */ im1 t0;
    public final /* synthetic */ wp7 u0;
    public final /* synthetic */ List v0;
    public final /* synthetic */ String w0;
    public final /* synthetic */ List x0;
    public final /* synthetic */ pj8 y0;
    public final /* synthetic */ wb4 z0;

    public nc8(List list, h13 h13Var, boolean z, zq5 zq5Var, a86 a86Var, h13 h13Var2, h13 h13Var3, String str, boolean z2, ku7 ku7Var, h13 h13Var4, boolean z3, boolean z4, boolean z5, Context context, im1 im1Var, wp7 wp7Var, List list2, String str2, List list3, pj8 pj8Var, wb4 wb4Var, v13 v13Var, r98 r98Var, zq5 zq5Var2) {
        this.X = list;
        this.Y = h13Var;
        this.Z = z;
        this.h0 = zq5Var;
        this.i0 = a86Var;
        this.j0 = h13Var2;
        this.k0 = h13Var3;
        this.l0 = str;
        this.m0 = z2;
        this.n0 = ku7Var;
        this.o0 = h13Var4;
        this.p0 = z3;
        this.q0 = z4;
        this.r0 = z5;
        this.s0 = context;
        this.t0 = im1Var;
        this.u0 = wp7Var;
        this.v0 = list2;
        this.w0 = str2;
        this.x0 = list3;
        this.y0 = pj8Var;
        this.z0 = wb4Var;
        this.A0 = v13Var;
        this.B0 = r98Var;
        this.C0 = zq5Var2;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        ll5 ll5VarA;
        boolean z;
        o94 o94Var = (o94) obj;
        int iIntValue = ((Number) obj2).intValue();
        lf1 lf1Var = (lf1) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (((b33) lf1Var).g(o94Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((b33) lf1Var).e(iIntValue) ? 32 : 16;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(i & 1, (i & 147) != 146)) {
            rk4 rk4Var = (rk4) this.X.get(iIntValue);
            b33Var.b0(-452461080);
            boolean zO0 = tt3.o0((String) this.h0.getValue(), rk4Var.a);
            zh0 zh0Var = kf1.a;
            if (zO0) {
                b33Var.b0(1925065504);
                p5a p5aVar = new p5a(1.0f);
                Object objP = b33Var.P();
                if (objP == zh0Var) {
                    objP = new kk(this.i0, (byte) 9);
                    b33Var.k0(objP);
                }
                ll5VarA = yd5.C(p5aVar, (h13) objP);
                b33Var.q(false);
            } else {
                b33Var.b0(1925067330);
                b33Var.q(false);
                ll5VarA = o94.a(o94Var, il5.b);
            }
            ll5 ll5Var = ll5VarA;
            ce1 ce1VarY = rw.Y(1653810603, new mc8(rk4Var, this.j0, this.k0, this.l0, this.m0, iIntValue, this.n0, this.o0, this.Z, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.h0, this.C0, this.i0), b33Var);
            h13 h13Var = this.Y;
            if (h13Var == null || !this.Z) {
                z = false;
                b33Var.b0(-447723351);
                ce1VarY.d(ll5Var, b33Var, 48);
                b33Var.q(false);
            } else {
                b33Var.b0(-447855380);
                boolean zG = b33Var.g(h13Var) | b33Var.i(rk4Var);
                Object objP2 = b33Var.P();
                if (zG || objP2 == zh0Var) {
                    objP2 = new w8(h13Var, rk4Var, (byte) 16);
                    b33Var.k0(objP2);
                }
                dt1.D(ll5Var, (f13) objP2, rw.Y(-343037412, new jg(ce1VarY, (byte) 1), b33Var), b33Var, 384);
                z = false;
                b33Var.q(false);
            }
            b33Var.q(z);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
