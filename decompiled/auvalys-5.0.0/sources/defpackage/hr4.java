package defpackage;

import ai.onnxruntime.R;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hr4 implements y13 {
    public final /* synthetic */ List X;
    public final /* synthetic */ m27 Y;
    public final /* synthetic */ wb4 Z;
    public final /* synthetic */ long h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ th6 j0;
    public final /* synthetic */ r98 k0;
    public final /* synthetic */ z83 l0;
    public final /* synthetic */ im1 m0;
    public final /* synthetic */ zq5 n0;
    public final /* synthetic */ k76 o0;
    public final /* synthetic */ b86 p0;

    public hr4(List list, m27 m27Var, wb4 wb4Var, long j, boolean z, th6 th6Var, r98 r98Var, z83 z83Var, im1 im1Var, zq5 zq5Var, k76 k76Var, b86 b86Var) {
        this.X = list;
        this.Y = m27Var;
        this.Z = wb4Var;
        this.h0 = j;
        this.i0 = z;
        this.j0 = th6Var;
        this.k0 = r98Var;
        this.l0 = z83Var;
        this.m0 = im1Var;
        this.n0 = zq5Var;
        this.o0 = k76Var;
        this.p0 = b86Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    @Override // defpackage.y13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        cp cpVar;
        ll5 ll5Var;
        String str;
        String str2;
        ce1 ce1Var;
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
            o27 o27Var = (o27) this.X.get(iIntValue);
            b33Var.b0(1626833796);
            m27 m27Var = this.Y;
            String str3 = (String) m27Var.a.getValue();
            String str4 = o27Var.a;
            String str5 = o27Var.c;
            boolean zO0 = tt3.o0(str3, str4);
            du4 du4Var = o27Var.g;
            String str6 = o27Var.b;
            String str7 = o27Var.c;
            f13 f13Var = null;
            if (du4Var == null) {
                b33Var.b0(1627013563);
                b33Var.q(false);
                cpVar = null;
            } else {
                b33Var.b0(1715052294);
                String string = rp8.D0(du4Var.c).toString();
                if (rp8.e0(string)) {
                    String str8 = du4Var.b;
                    if (str8 == null) {
                        string = null;
                        if (string == null) {
                            string = "";
                        }
                    } else {
                        if (rp8.e0(str8)) {
                            str8 = null;
                        }
                        if (str8 != null) {
                            string = "@".concat(str8);
                        }
                        if (string == null) {
                        }
                    }
                }
                String strJ = un9.j(R.string.live_b56_requested_by, new Object[]{string}, b33Var);
                if (!rp8.e0(str5)) {
                    strJ = um2.j(strJ, " · ", str5);
                }
                cp cpVar2 = new cp(strJ);
                b33Var.q(false);
                cpVar = cpVar2;
            }
            ll5 ll5VarH = il5.b;
            ll5 p5aVar = zO0 ? new p5a(1.0f) : o94.a(o94Var, ll5VarH);
            boolean zH = b33Var.h(zO0);
            wb4 wb4Var = this.Z;
            boolean zG = zH | b33Var.g(wb4Var);
            Object objP = b33Var.P();
            Object obj5 = kf1.a;
            if (zG || objP == obj5) {
                objP = new yq4(zO0, m27Var, wb4Var);
                b33Var.k0(objP);
            }
            ll5 ll5VarC = yd5.C(p5aVar, (h13) objP);
            if (zO0) {
                ll5VarH = bi1.h(rr5.B(ll5VarH, hk7.b(12.0f)), this.h0, oz.z);
            }
            ll5 ll5VarC2 = ll5VarC.c(ll5VarH);
            boolean z2 = this.i0;
            if (z2) {
                b33Var.b0(1628580335);
                str = str6;
                ll5Var = ll5VarC2;
                str2 = str7;
                ce1 ce1VarY = rw.Y(-1319183151, new fr4(o27Var, this.k0, this.Z, this.l0, this.j0, this.m0, this.n0, this.o0, this.Y, this.p0), b33Var);
                b33Var.q(false);
                ce1Var = ce1VarY;
            } else {
                ll5Var = ll5VarC2;
                str = str6;
                str2 = str7;
                b33Var.b0(1633357125);
                b33Var.q(false);
                ce1Var = null;
            }
            if (z2) {
                b33Var.b0(1633488255);
                boolean zI = b33Var.i(o27Var);
                Object objP2 = b33Var.P();
                if (zI || objP2 == obj5) {
                    objP2 = new zq4(o27Var, this.n0, (byte) 1);
                    b33Var.k0(objP2);
                }
                f13Var = (f13) objP2;
                z = false;
            } else {
                z = false;
                b33Var.b0(1633512620);
            }
            b33Var.q(z);
            ce1 ce1VarY2 = rw.Y(1370437301, new dy1(du4Var, (byte) 3), b33Var);
            ce1 ce1VarY3 = rw.Y(1092739845, new dy1(o27Var, (byte) 4), b33Var);
            boolean zH2 = b33Var.h(z2);
            Object obj6 = this.j0;
            boolean zI2 = zH2 | b33Var.i(obj6) | b33Var.i(o27Var);
            Object objP3 = b33Var.P();
            if (zI2 || objP3 == obj5) {
                objP3 = new gr4(z2, o27Var, obj6, (byte) 0);
                b33Var.k0(objP3);
            }
            gf8.H(str, str2, ll5Var, null, false, null, null, cpVar, ce1VarY2, ce1VarY3, ce1Var, f13Var, (f13) objP3, b33Var, 905969664, 0, 120);
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
