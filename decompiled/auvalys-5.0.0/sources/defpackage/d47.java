package defpackage;

import ai.onnxruntime.R;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d47 implements y13 {
    public final /* synthetic */ List X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ q27 h0;
    public final /* synthetic */ th6 i0;
    public final /* synthetic */ float j0;
    public final /* synthetic */ Integer k0;
    public final /* synthetic */ pj8 l0;
    public final /* synthetic */ int m0;
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ long o0;
    public final /* synthetic */ z83 p0;
    public final /* synthetic */ aj0 q0;
    public final /* synthetic */ r98 r0;
    public final /* synthetic */ wb4 s0;
    public final /* synthetic */ im1 t0;
    public final /* synthetic */ pj8 u0;
    public final /* synthetic */ zq5 v0;
    public final /* synthetic */ zq5 w0;

    public d47(List list, h13 h13Var, float f, q27 q27Var, th6 th6Var, float f2, Integer num, pj8 pj8Var, int i, boolean z, long j, z83 z83Var, aj0 aj0Var, r98 r98Var, wb4 wb4Var, im1 im1Var, pj8 pj8Var2, zq5 zq5Var, zq5 zq5Var2) {
        this.X = list;
        this.Y = h13Var;
        this.Z = f;
        this.h0 = q27Var;
        this.i0 = th6Var;
        this.j0 = f2;
        this.k0 = num;
        this.l0 = pj8Var;
        this.m0 = i;
        this.n0 = z;
        this.o0 = j;
        this.p0 = z83Var;
        this.q0 = aj0Var;
        this.r0 = r98Var;
        this.s0 = wb4Var;
        this.t0 = im1Var;
        this.u0 = pj8Var2;
        this.v0 = zq5Var;
        this.w0 = zq5Var2;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        f13 f13Var;
        Object y37Var;
        Integer num;
        boolean z;
        String str;
        boolean z2;
        boolean z3;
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
            n27 n27Var = (n27) this.X.get(iIntValue);
            b33Var.b0(1083774467);
            boolean z4 = n27Var instanceof jv5;
            il5 il5Var = il5.b;
            float f = this.Z;
            h13 h13Var = this.Y;
            Object obj5 = kf1.a;
            if (z4) {
                b33Var.b0(1558977028);
                String strI = un9.i(R.string.look_queue_up_next, b33Var);
                ll5 ll5VarA = o94.a(o94Var, il5Var);
                boolean zG = b33Var.g(h13Var) | ((((i & 112) ^ 48) > 32 && b33Var.e(iIntValue)) || (i & 48) == 32) | b33Var.d(f);
                Object objP = b33Var.P();
                if (zG || objP == obj5) {
                    objP = new v37(f, iIntValue, h13Var);
                    b33Var.k0(objP);
                }
                o47.n(strI, yd5.C(ll5VarA, (h13) objP), b33Var, 0, 0);
                b33Var.q(false);
                z3 = false;
            } else {
                if (!(n27Var instanceof yb8)) {
                    throw yf9.c(b33Var, 1558981120, false);
                }
                b33Var.b0(1084320469);
                yb8 yb8Var = (yb8) n27Var;
                s27 s27Var = yb8Var.b;
                String strA = s27Var.a();
                int i2 = s27Var.a;
                q27 q27Var = this.h0;
                boolean zO0 = tt3.o0((String) q27Var.a.getValue(), strA);
                boolean zBooleanValue = ((Boolean) this.u0.getValue()).booleanValue();
                Integer num2 = this.k0;
                boolean z5 = num2 != null && i2 == num2.intValue();
                int i3 = this.m0;
                boolean z6 = i3 >= 0 && yb8Var.a < i3;
                zq5 zq5Var = this.v0;
                boolean zContains = ((Set) zq5Var.getValue()).contains(Integer.valueOf(i2));
                boolean z7 = this.n0;
                boolean zH = b33Var.h(z7) | b33Var.i(s27Var);
                int i4 = i;
                th6 th6Var = this.i0;
                boolean zI = zH | b33Var.i(th6Var);
                Object objP2 = b33Var.P();
                if (zI || objP2 == obj5) {
                    objP2 = new w37(this.n0, s27Var, th6Var, zq5Var);
                    b33Var.k0(objP2);
                }
                f13 f13Var2 = (f13) objP2;
                Object obj6 = this.p0;
                boolean zI2 = b33Var.i(obj6) | b33Var.i(s27Var);
                Object objP3 = b33Var.P();
                if (zI2 || objP3 == obj5) {
                    objP3 = new em2(obj6, s27Var, zq5Var, (byte) 1);
                    b33Var.k0(objP3);
                }
                f13 f13Var3 = (f13) objP3;
                boolean zI3 = b33Var.i(s27Var);
                Object objP4 = b33Var.P();
                if (zI3 || objP4 == obj5) {
                    f13Var = f13Var3;
                    objP4 = new w8(s27Var, this.w0, (byte) 13);
                    b33Var.k0(objP4);
                } else {
                    f13Var = f13Var3;
                }
                f13 f13Var4 = (f13) objP4;
                Object obj7 = this.q0;
                boolean zI4 = b33Var.i(obj7);
                Object objP5 = b33Var.P();
                if (zI4 || objP5 == obj5) {
                    objP5 = new lr(obj7, (byte) 5);
                    b33Var.k0(objP5);
                }
                f13 f13Var5 = (f13) objP5;
                r98 r98Var = this.r0;
                Integer numValueOf = Integer.valueOf(r98Var.size());
                Object obj8 = this.s0;
                boolean zI5 = b33Var.i(th6Var) | b33Var.g(obj8) | b33Var.g(strA) | b33Var.i(obj6) | b33Var.i(this.t0);
                Object objP6 = b33Var.P();
                if (zI5 || objP6 == obj5) {
                    num = numValueOf;
                    z = true;
                    y37Var = new y37(this.s0, q27Var, r98Var, strA, this.p0, this.i0, this.t0);
                    str = strA;
                    b33Var.k0(y37Var);
                } else {
                    num = numValueOf;
                    y37Var = objP6;
                    str = strA;
                    z = true;
                }
                ll5 ll5VarC = xt8.c(il5Var, str, num, (PointerInputEventHandler) y37Var);
                ll5 p5aVar = zO0 ? new p5a(1.0f) : o94.a(o94Var, il5Var);
                boolean zG2 = b33Var.g(obj8) | b33Var.g(h13Var) | (((((i4 & 112) ^ 48) <= 32 || !b33Var.e(iIntValue)) && (i4 & 48) != 32) ? false : z) | b33Var.d(f) | b33Var.h(zO0);
                Object objP7 = b33Var.P();
                if (zG2 || objP7 == obj5) {
                    z2 = zO0;
                    Object z37Var = new z37(this.Y, iIntValue, this.Z, z2, q27Var, this.s0);
                    b33Var.k0(z37Var);
                    objP7 = z37Var;
                } else {
                    z2 = zO0;
                }
                o47.l(s27Var, this.i0, this.j0, zBooleanValue, z5, this.l0, z6, zContains, z7, z2, this.o0, f13Var2, f13Var, f13Var4, f13Var5, ll5VarC, yd5.C(p5aVar, (h13) objP7), b33Var, 64);
                z3 = false;
                b33Var.q(false);
            }
            b33Var.q(z3);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
