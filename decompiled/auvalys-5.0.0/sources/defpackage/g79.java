package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g79 {
    public final e86 a = n62.N(null);
    public cp b;
    public final r98 c;

    public g79(cp cpVar) {
        e59 e59Var = new e59((byte) 8);
        cpVar.getClass();
        ap apVar = new ap(cpVar);
        ArrayList arrayList = apVar.Z;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            List list = (List) e59Var.b(((zo) arrayList.get(i)).a(Integer.MIN_VALUE));
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                bp bpVar = (bp) list.get(i2);
                arrayList3.add(new zo(bpVar.a, bpVar.b, bpVar.c, bpVar.d));
            }
            n81.v0(arrayList2, arrayList3);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        this.b = apVar.h();
        this.c = new r98();
    }

    public static bp c(bp bpVar, c79 c79Var) {
        int iC = c79Var.b.c(r3.f - 1, false);
        if (bpVar.b < iC) {
            return bp.a(bpVar, null, Math.min(bpVar.c, iC), 11);
        }
        return null;
    }

    public final void a(int i, lf1 lf1Var) {
        char c;
        boolean z;
        Object obj;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1154651354);
        char c2 = 2;
        int i2 = i | (b33Var.i(this) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            fl9 fl9Var = (fl9) b33Var.k(jg1.u);
            cp cpVar = this.b;
            List listA = cpVar.a(cpVar.Y.length());
            int size = listA.size();
            int i3 = 0;
            while (i3 < size) {
                bp bpVar = (bp) listA.get(i3);
                int i4 = bpVar.b;
                Object obj2 = bpVar.a;
                if (i4 != bpVar.c) {
                    b33Var.b0(725516538);
                    Object objP = b33Var.P();
                    zh0 zh0Var = kf1.a;
                    Object objH = objP;
                    if (objP == zh0Var) {
                        objH = fo0.h(b33Var);
                    }
                    aq5 aq5Var = (aq5) objH;
                    ce1 ce1VarY = rw.Y(1731209863, new kq6((Object) this, (Object) bpVar, (Object) aq5Var, (Object) fl9Var, (byte) 20), b33Var);
                    b33Var.b0(727333386);
                    ce1VarY.l(b33Var, 6);
                    b33Var.q(false);
                    nj4 nj4Var = (nj4) obj2;
                    h79 h79VarB = nj4Var.b();
                    c = c2;
                    if (h79VarB == null || (h79VarB.a == null && h79VarB.b == null && h79VarB.c == null && h79VarB.d == null)) {
                        b33Var.b0(729535006);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(727506335);
                        Object objP2 = b33Var.P();
                        Object obj3 = objP2;
                        if (objP2 == zh0Var) {
                            sj4 sj4Var = new sj4(aq5Var);
                            b33Var.k0(sj4Var);
                            obj3 = sj4Var;
                        }
                        sj4 sj4Var2 = (sj4) obj3;
                        Object objP3 = b33Var.P();
                        if (objP3 == zh0Var) {
                            z = true;
                            c07 c07Var = new c07((Object) sj4Var2, (ek1) (false ? 1 : 0), (byte) 11);
                            b33Var.k0(c07Var);
                            obj = c07Var;
                        } else {
                            z = true;
                            obj = objP3;
                        }
                        mj7.W(b33Var, (v13) obj, dj9.a);
                        b86 b86Var = sj4Var2.b;
                        b86 b86Var2 = sj4Var2.b;
                        Boolean boolValueOf = Boolean.valueOf((b86Var.h() & 2) != 0 ? z : false);
                        Boolean boolValueOf2 = Boolean.valueOf((b86Var2.h() & 1) != 0 ? z : false);
                        Boolean boolValueOf3 = Boolean.valueOf((b86Var2.h() & 4) != 0 ? z : false);
                        h79 h79VarB2 = nj4Var.b();
                        ke8 ke8Var = h79VarB2 != null ? h79VarB2.a : null;
                        h79 h79VarB3 = nj4Var.b();
                        ke8 ke8Var2 = h79VarB3 != null ? h79VarB3.b : null;
                        h79 h79VarB4 = nj4Var.b();
                        ke8 ke8Var3 = h79VarB4 != null ? h79VarB4.c : null;
                        h79 h79VarB5 = nj4Var.b();
                        Object[] objArr = {boolValueOf, boolValueOf2, boolValueOf3, ke8Var, ke8Var2, ke8Var3, h79VarB5 != null ? h79VarB5.d : null};
                        boolean zI = b33Var.i(this) | b33Var.g(bpVar);
                        Object objP4 = b33Var.P();
                        Object obj4 = objP4;
                        if (zI || objP4 == zh0Var) {
                            rm8 rm8Var = new rm8(this, bpVar, sj4Var2);
                            b33Var.k0(rm8Var);
                            obj4 = rm8Var;
                        }
                        b(objArr, (h13) obj4, b33Var, (i2 << 6) & 896);
                        b33Var.q(false);
                    }
                    b33Var.q(false);
                } else {
                    c = c2;
                    b33Var.b0(729548894);
                    b33Var.q(false);
                }
                i3++;
                c2 = c;
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gk5(this, i, (byte) 25);
        }
    }

    public final void b(Object[] objArr, h13 h13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2083052099);
        int i2 = (i & 48) == 0 ? (b33Var.i(h13Var) ? 32 : 16) | i : i;
        if ((i & 384) == 0) {
            i2 |= b33Var.i(this) ? 256 : 128;
        }
        b33Var.Z(-358306546, Integer.valueOf(objArr.length));
        int i3 = i2 | (b33Var.e(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i3 |= b33Var.i(obj) ? 4 : 0;
        }
        b33Var.q(false);
        if ((i3 & 14) == 0) {
            i3 |= 2;
        }
        byte b = 1;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            tl2 tl2Var = new tl2(2);
            ArrayList arrayList = tl2Var.X;
            arrayList.add(h13Var);
            tl2Var.j(objArr);
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean zI = b33Var.i(this) | ((i3 & 112) == 32);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new xa0(this, h13Var, b);
                b33Var.k0(objP);
            }
            mj7.T(array, (h13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) this, (Object) objArr, (w13) h13Var, i, (byte) 27);
        }
    }
}
