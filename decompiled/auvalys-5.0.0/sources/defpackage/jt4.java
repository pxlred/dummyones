package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jt4 implements y13 {
    public final /* synthetic */ List X;
    public final /* synthetic */ t98 Y;
    public final /* synthetic */ Set Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ cp i0;
    public final /* synthetic */ im1 j0;
    public final /* synthetic */ v13 k0;
    public final /* synthetic */ zq5 l0;
    public final /* synthetic */ k76 m0;
    public final /* synthetic */ zq5 n0;

    public jt4(List list, t98 t98Var, Set set, boolean z, cp cpVar, im1 im1Var, v13 v13Var, zq5 zq5Var, k76 k76Var, zq5 zq5Var2) {
        this.X = list;
        this.Y = t98Var;
        this.Z = set;
        this.h0 = z;
        this.i0 = cpVar;
        this.j0 = im1Var;
        this.k0 = v13Var;
        this.l0 = zq5Var;
        this.m0 = k76Var;
        this.n0 = zq5Var2;
    }

    @Override // defpackage.y13
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        String str;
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
            oc9 oc9Var = (oc9) this.X.get(iIntValue);
            b33Var.b0(817613610);
            String str2 = oc9Var.a;
            boolean z = tt3.o0(this.Y.get(str2), Boolean.TRUE) || this.Z.contains(str2);
            zq5 zq5Var = this.l0;
            boolean zO0 = tt3.o0((String) zq5Var.getValue(), str2);
            boolean z2 = this.h0;
            boolean z3 = (!z2 || z || zO0) ? false : true;
            String str3 = oc9Var.b;
            List list = oc9Var.c;
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((fv) it.next()).a);
            }
            String strN = y76.N(arrayList);
            if (rp8.e0(strN)) {
                strN = null;
            }
            String strL = nc1.l(oc9Var.e);
            if (strL.length() <= 0) {
                strL = null;
            }
            String strQ0 = i81.Q0(rt.J0(new String[]{strN, strL}), " • ", null, null, null, 62);
            cp cpVar = z ? this.i0 : null;
            ll5 ll5VarK0 = il5.b;
            if (z3) {
                ll5VarK0 = mj7.k0(ll5VarK0, 0.42f);
            }
            ll5 ll5Var = ll5VarK0;
            boolean z4 = (z || ((String) zq5Var.getValue()) != null || z2) ? false : true;
            ce1 ce1VarY = rw.Y(-793650036, new dy1(oc9Var, (byte) 6), b33Var);
            ce1 ce1VarY2 = rw.Y(1153794485, new ht4(zO0, z, this.m0), b33Var);
            boolean zH = b33Var.h(z2) | b33Var.h(z) | b33Var.i(oc9Var) | b33Var.i(this.j0) | b33Var.i(this.k0);
            Object objP = b33Var.P();
            if (zH || objP == kf1.a) {
                str = str3;
                it4 it4Var = new it4(z, this.h0, oc9Var, this.j0, this.l0, this.n0, this.k0, this.Y);
                b33Var.k0(it4Var);
                objP = it4Var;
            } else {
                str = str3;
            }
            gf8.H(str, strQ0, ll5Var, null, z4, null, null, cpVar, null, ce1VarY, ce1VarY2, null, (f13) objP, b33Var, 805306368, 6, 2408);
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }
}
