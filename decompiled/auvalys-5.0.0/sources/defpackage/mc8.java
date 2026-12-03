package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mc8 implements x13 {
    public final /* synthetic */ zq5 A0;
    public final /* synthetic */ zq5 B0;
    public final /* synthetic */ a86 C0;
    public final /* synthetic */ rk4 X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ h13 Z;
    public final /* synthetic */ String h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ ku7 k0;
    public final /* synthetic */ h13 l0;
    public final /* synthetic */ boolean m0;
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ boolean o0;
    public final /* synthetic */ boolean p0;
    public final /* synthetic */ Context q0;
    public final /* synthetic */ im1 r0;
    public final /* synthetic */ wp7 s0;
    public final /* synthetic */ List t0;
    public final /* synthetic */ String u0;
    public final /* synthetic */ List v0;
    public final /* synthetic */ pj8 w0;
    public final /* synthetic */ wb4 x0;
    public final /* synthetic */ v13 y0;
    public final /* synthetic */ r98 z0;

    public mc8(rk4 rk4Var, h13 h13Var, h13 h13Var2, String str, boolean z, int i, ku7 ku7Var, h13 h13Var3, boolean z2, boolean z3, boolean z4, boolean z5, Context context, im1 im1Var, wp7 wp7Var, List list, String str2, List list2, pj8 pj8Var, wb4 wb4Var, v13 v13Var, r98 r98Var, zq5 zq5Var, zq5 zq5Var2, a86 a86Var) {
        this.X = rk4Var;
        this.Y = h13Var;
        this.Z = h13Var2;
        this.h0 = str;
        this.i0 = z;
        this.j0 = i;
        this.k0 = ku7Var;
        this.l0 = h13Var3;
        this.m0 = z2;
        this.n0 = z3;
        this.o0 = z4;
        this.p0 = z5;
        this.q0 = context;
        this.r0 = im1Var;
        this.s0 = wp7Var;
        this.t0 = list;
        this.u0 = str2;
        this.v0 = list2;
        this.w0 = pj8Var;
        this.x0 = wb4Var;
        this.y0 = v13Var;
        this.z0 = r98Var;
        this.A0 = zq5Var;
        this.B0 = zq5Var2;
        this.C0 = a86Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x019a  */
    @Override // defpackage.x13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Object obj, Object obj2, Object obj3) {
        xb8 xb8Var;
        Integer numValueOf;
        int i;
        ku7 ku7Var;
        Object obj4;
        Object obj5;
        int i2;
        ll5 ll5Var;
        ku7 ku7Var2;
        Object obj6;
        int i3;
        boolean zI;
        Object objP;
        ll5 ll5Var2 = (ll5) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ll5Var2.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(ll5Var2) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            rk4 rk4Var = this.X;
            xb8 xb8Var2 = rk4Var.b;
            String str = xb8Var2.a;
            Object obj7 = this.Z;
            boolean zG = b33Var.g(obj7) | b33Var.i(rk4Var) | b33Var.i(xb8Var2);
            Object obj8 = this.Y;
            boolean zG2 = zG | b33Var.g(obj8);
            Object objP2 = b33Var.P();
            Object obj9 = kf1.a;
            if (zG2 || objP2 == obj9) {
                objP2 = new nw(obj7, rk4Var, xb8Var2, obj8, (byte) 2);
                xb8Var = xb8Var2;
                b33Var.k0(objP2);
            } else {
                xb8Var = xb8Var2;
            }
            f13 f13Var = (f13) objP2;
            boolean zO0 = tt3.o0(str, this.h0);
            x42 x42Var = (x42) ((Map) this.w0.getValue()).get(str);
            if (x42Var == null) {
                x42Var = x42.X;
            }
            boolean z = this.i0;
            ce1 ce1VarY = null;
            int i4 = this.j0;
            if (z) {
                Integer num = rk4Var.d;
                numValueOf = Integer.valueOf(num != null ? num.intValue() : i4 + 1);
            } else {
                numValueOf = null;
            }
            ku7 ku7Var3 = this.k0;
            boolean zB = ku7Var3.b();
            boolean zContains = ku7Var3.c().contains(rk4Var.a);
            boolean z2 = !((Boolean) this.l0.b(xb8Var)).booleanValue();
            if (this.m0) {
                b33Var.b0(1102813156);
                i = i4;
                ku7Var = ku7Var3;
                obj4 = obj9;
                dr4 dr4Var = new dr4(this.y0, this.x0, rk4Var, this.A0, this.B0, this.C0, this.z0);
                rk4Var = rk4Var;
                ce1VarY = rw.Y(1224710120, dr4Var, b33Var);
                b33Var.q(false);
            } else {
                i = i4;
                ku7Var = ku7Var3;
                obj4 = obj9;
                b33Var.b0(1105822667);
                b33Var.q(false);
            }
            ce1 ce1Var = ce1VarY;
            ku7 ku7Var4 = ku7Var;
            boolean zI2 = b33Var.i(ku7Var4) | b33Var.i(rk4Var) | b33Var.i(this.q0) | b33Var.i(this.r0);
            wp7 wp7Var = this.s0;
            boolean zI3 = zI2 | b33Var.i(wp7Var) | b33Var.i(this.t0) | b33Var.g(this.u0);
            List list = this.v0;
            boolean zI4 = zI3 | b33Var.i(list);
            Object objP3 = b33Var.P();
            if (zI4) {
                obj5 = obj4;
            } else {
                obj5 = obj4;
                if (objP3 != obj5) {
                    ll5Var = ll5Var2;
                    i2 = iIntValue;
                    ku7Var2 = ku7Var4;
                    obj6 = obj5;
                }
                f13 f13Var2 = (f13) objP3;
                i3 = i;
                zI = b33Var.i(ku7Var2) | b33Var.i(rk4Var) | b33Var.e(i3) | b33Var.i(list);
                objP = b33Var.P();
                if (!zI || objP == obj6) {
                    objP = new lc8(ku7Var2, rk4Var, i3, list);
                    b33Var.k0(objP);
                }
                o42.E(xb8Var, ll5Var, zO0, this.n0, x42Var, false, this.o0, numValueOf, zB, zContains, z2, false, ce1Var, this.p0, f13Var2, (f13) objP, f13Var, b33Var, (i2 << 3) & 112, 0, 4384);
            }
            ll5Var = ll5Var2;
            i2 = iIntValue;
            ku7Var2 = ku7Var4;
            obj6 = obj5;
            Object kc8Var = new kc8(this.k0, rk4Var, list, this.q0, this.r0, wp7Var, this.t0, this.u0);
            b33Var.k0(kc8Var);
            objP3 = kc8Var;
            f13 f13Var22 = (f13) objP3;
            i3 = i;
            zI = b33Var.i(ku7Var2) | b33Var.i(rk4Var) | b33Var.e(i3) | b33Var.i(list);
            objP = b33Var.P();
            if (!zI) {
                objP = new lc8(ku7Var2, rk4Var, i3, list);
                b33Var.k0(objP);
                o42.E(xb8Var, ll5Var, zO0, this.n0, x42Var, false, this.o0, numValueOf, zB, zContains, z2, false, ce1Var, this.p0, f13Var22, (f13) objP, f13Var, b33Var, (i2 << 3) & 112, 0, 4384);
            }
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
