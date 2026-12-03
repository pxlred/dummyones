package defpackage;

import ai.onnxruntime.R;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ot5 {
    public static final List a = r55.Z(Integer.valueOf(R.string.look_tab_home), Integer.valueOf(R.string.look_tab_search), Integer.valueOf(R.string.look_tab_library), Integer.valueOf(R.string.look_tab_you));
    public static final float b = 80.0f;

    public static final void a(zt5 zt5Var, boolean z, lx8 lx8Var, ll5 ll5Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        ll5 ll5Var2;
        Object ys5Var;
        um umVar;
        Integer num;
        fk7 fk7Var;
        Object obj;
        im1 im1Var;
        z83 z83Var;
        zq5 zq5Var;
        b89 b89Var;
        ArrayList arrayList;
        Object obj2;
        um umVar2;
        um umVar3;
        b86 b86Var = zt5Var.c;
        lx8Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1930825276);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var2.g(zt5Var) : b33Var2.i(zt5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.g(lx8Var) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if (b33Var2.S(i3 & 1, (i3 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            z83 z83Var2 = (z83) b33Var2.k(jg1.m);
            Object objP = b33Var2.P();
            Object obj3 = kf1.a;
            if (objP == obj3) {
                objP = mj7.s0(b33Var2);
                b33Var2.k0(objP);
            }
            im1 im1Var2 = (im1) objP;
            CopyOnWriteArraySet copyOnWriteArraySet = zt5.h;
            int i4 = i3 & 14;
            zq5 zq5VarT = n62.T(zt5Var, b33Var2);
            boolean z2 = b33Var2.k(jg1.o) == y64.Y;
            long jC = ((cu9) b33Var2.k(jg1.v)).c();
            fk7 fk7VarB = hk7.b(22.0f);
            fk7 fk7VarB2 = hk7.b(17.0f);
            Object objP2 = b33Var2.P();
            if (objP2 == obj3) {
                objP2 = rr5.a(b86Var.h());
                b33Var2.k0(objP2);
            }
            um umVar4 = (um) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == obj3) {
                objP3 = rr5.a(0.0f);
                b33Var2.k0(objP3);
            }
            um umVar5 = (um) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == obj3) {
                objP4 = rr5.a(0.0f);
                b33Var2.k0(objP4);
            }
            um umVar6 = (um) objP4;
            Object objP5 = b33Var2.P();
            if (objP5 == obj3) {
                objP5 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP5);
            }
            zq5 zq5Var2 = (zq5) objP5;
            Integer numValueOf = Integer.valueOf(b86Var.h());
            boolean zI = (i4 == 4 || ((i3 & 8) != 0 && b33Var2.i(zt5Var))) | b33Var2.i(umVar4);
            Object objP6 = b33Var2.P();
            if (zI || objP6 == obj3) {
                umVar = umVar4;
                num = numValueOf;
                fk7Var = fk7VarB;
                obj = obj3;
                im1Var = im1Var2;
                z83Var = z83Var2;
                zq5Var = zq5VarT;
                ys5Var = new ys5(zq5Var2, umVar, zt5Var, null, (byte) 0);
                b33Var2.k0(ys5Var);
            } else {
                num = numValueOf;
                fk7Var = fk7VarB;
                ys5Var = objP6;
                obj = obj3;
                umVar = umVar4;
                im1Var = im1Var2;
                z83Var = z83Var2;
                zq5Var = zq5VarT;
            }
            mj7.W(b33Var2, (v13) ys5Var, num);
            b89 b89Var2 = ((dh9) b33Var2.k(i89.b)).k;
            l79 l79VarH = qp8.h(0, 0, 1, b33Var2);
            b33Var2.b0(97252086);
            List list = a;
            ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(un9.i(((Number) it.next()).intValue(), b33Var2));
            }
            b33Var2.q(false);
            r02 r02Var = (r02) b33Var2.k(jg1.i);
            boolean zG = b33Var2.g(arrayList2) | b33Var2.g(b89Var2) | b33Var2.g(r02Var);
            Object objP7 = b33Var2.P();
            if (zG || objP7 == obj) {
                ArrayList arrayList3 = new ArrayList(j81.r0(arrayList2, 10));
                int size = arrayList2.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj4 = arrayList2.get(i5);
                    i5++;
                    arrayList3.add(Float.valueOf((int) (l79.a(l79VarH, (String) obj4, r35, 0L, 1020).c >> 32)));
                    arrayList2 = arrayList2;
                    b89Var2 = b89Var2;
                }
                b89Var = b89Var2;
                arrayList = arrayList2;
                b33Var2.k0(arrayList3);
                obj2 = arrayList3;
            } else {
                b89Var = b89Var2;
                arrayList = arrayList2;
                obj2 = objP7;
            }
            List list2 = (List) obj2;
            il5 il5Var = il5.b;
            ll5 ll5VarH = l68.h(rr5.j0(l68.f(il5Var, 1.0f), 20.0f, 6.0f, 20.0f, 0.0f, 8), z ? 52.0f : 62.0f);
            boolean zI2 = b33Var2.i(umVar5);
            Object objP8 = b33Var2.P();
            if (zI2 || objP8 == obj) {
                objP8 = new cc1(umVar5, (byte) 9);
                b33Var2.k0(objP8);
            }
            um umVar7 = umVar;
            ArrayList arrayList4 = arrayList;
            boolean z3 = z2;
            fk7 fk7Var2 = fk7Var;
            ll5 ll5VarF0 = rr5.f0(rr5.B(w43.c(yd5.C(ll5VarH, (h13) objP8), fk7Var2, m43.X, null, b33Var2, 24960, 116), fk7Var2), 5.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarF0);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, b85VarC);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            mp2 mp2Var = l68.c;
            im1 im1Var3 = im1Var;
            z83 z83Var3 = z83Var;
            boolean zI3 = b33Var2.i(im1Var3) | b33Var2.i(umVar5) | b33Var2.h(z3) | b33Var2.f(jC) | b33Var2.i(z83Var3);
            zq5 zq5Var3 = zq5Var;
            boolean zG2 = zI3 | ((i3 & 896) == 256) | b33Var2.g(zq5Var3) | b33Var2.i(umVar7) | b33Var2.i(umVar6);
            Object objP9 = b33Var2.P();
            if (zG2 || objP9 == obj) {
                umVar2 = umVar5;
                umVar3 = umVar6;
                objP9 = new ct5(im1Var3, umVar7, z3, z83Var3, umVar2, jC, lx8Var, zq5Var3, zq5Var2, umVar3);
                b33Var2.k0(objP9);
            } else {
                umVar2 = umVar5;
                umVar3 = umVar6;
            }
            st3.c(xt8.b(mp2Var, dj9.a, (PointerInputEventHandler) objP9), null, rw.Y(-1551102496, new ps5(r02Var, umVar7, list2, z3, umVar2, umVar3, fk7VarB2, k76Var, zt5Var, lx8Var, zq5Var2, arrayList4, z, b89Var), b33Var2), b33Var2, 3072, 6);
            b33Var = b33Var2;
            b33Var.q(true);
            ll5Var2 = il5Var;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q11((Object) zt5Var, z, (Object) lx8Var, (Object) ll5Var2, i, (byte) 7);
        }
    }

    public static final float b(um umVar, int i) {
        return v62.A(1.0f - Math.abs(((Number) umVar.e()).floatValue() - i), 0.0f, 1.0f);
    }

    public static final void c(final zt5 zt5Var, final boolean z, pj8 pj8Var, final boolean z2, final f13 f13Var, final lx8 lx8Var, ll5 ll5Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        ll5 ll5Var2;
        Object dt5Var;
        im1 im1Var;
        x43 x43Var;
        float f;
        um umVar;
        k76 k76Var;
        um umVar2;
        Object obj;
        um umVar3;
        zq5 zq5Var;
        um umVar4;
        final um umVar5;
        pj8 pj8Var2;
        um umVar6;
        f80 f80Var;
        ra1 ra1Var;
        b86 b86Var = zt5Var.c;
        pj8Var.getClass();
        f13Var.getClass();
        lx8Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(102267920);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var2.g(zt5Var) : b33Var2.i(zt5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.g(pj8Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var2.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var2.i(f13Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var2.g(lx8Var) ? 131072 : 65536;
        }
        int i3 = i2 | 1572864;
        if (b33Var2.S(i3 & 1, (599187 & i3) != 599186)) {
            k76 k76Var2 = (k76) b33Var2.k(i89.a);
            x43 x43Var2 = ((ez4) b33Var2.k(i89.c)).c;
            f80 f80Var2 = (f80) b33Var2.k(w43.a);
            float f2 = z ? 60.0f : 72.0f;
            final float f3 = z ? 24.0f : 26.0f;
            Object objP = b33Var2.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = mj7.s0(b33Var2);
                b33Var2.k0(objP);
            }
            im1 im1Var2 = (im1) objP;
            final z83 z83Var = (z83) b33Var2.k(jg1.m);
            boolean z3 = b33Var2.k(jg1.o) == y64.Y;
            xz6 xz6Var = jg1.v;
            final long jC = ((cu9) b33Var2.k(xz6Var)).c();
            final float fG = ((cu9) b33Var2.k(xz6Var)).g();
            CopyOnWriteArraySet copyOnWriteArraySet = zt5.h;
            int i4 = i3 & 14;
            final zq5 zq5VarT = n62.T(zt5Var, b33Var2);
            Object objP2 = b33Var2.P();
            if (objP2 == obj2) {
                objP2 = rr5.a(b86Var.h());
                b33Var2.k0(objP2);
            }
            um umVar7 = (um) objP2;
            Object objP3 = b33Var2.P();
            if (objP3 == obj2) {
                objP3 = rr5.a(0.0f);
                b33Var2.k0(objP3);
            }
            um umVar8 = (um) objP3;
            Object objP4 = b33Var2.P();
            if (objP4 == obj2) {
                objP4 = rr5.a(1.0f);
                b33Var2.k0(objP4);
            }
            um umVar9 = (um) objP4;
            Object objP5 = b33Var2.P();
            if (objP5 == obj2) {
                objP5 = rr5.a(1.0f);
                b33Var2.k0(objP5);
            }
            um umVar10 = (um) objP5;
            Object objP6 = b33Var2.P();
            if (objP6 == obj2) {
                objP6 = rr5.a(0.0f);
                b33Var2.k0(objP6);
            }
            um umVar11 = (um) objP6;
            Object objP7 = b33Var2.P();
            if (objP7 == obj2) {
                objP7 = rr5.a(0.0f);
                b33Var2.k0(objP7);
            }
            final um umVar12 = (um) objP7;
            Object objP8 = b33Var2.P();
            if (objP8 == obj2) {
                objP8 = wl1.i(0.0f, b33Var2);
            }
            final a86 a86Var = (a86) objP8;
            Object objP9 = b33Var2.P();
            if (objP9 == obj2) {
                objP9 = n62.N(Boolean.FALSE);
                b33Var2.k0(objP9);
            }
            zq5 zq5Var2 = (zq5) objP9;
            Object objP10 = b33Var2.P();
            if (objP10 == obj2) {
                objP10 = n62.N(null);
                b33Var2.k0(objP10);
            }
            final zq5 zq5Var3 = (zq5) objP10;
            Object objP11 = b33Var2.P();
            if (objP11 == obj2) {
                objP11 = n62.N(null);
                b33Var2.k0(objP11);
            }
            final zq5 zq5Var4 = (zq5) objP11;
            Integer numValueOf = Integer.valueOf(b86Var.h());
            boolean zI = (i4 == 4 || ((i3 & 8) != 0 && b33Var2.i(zt5Var))) | b33Var2.i(umVar7) | b33Var2.i(im1Var2) | b33Var2.i(umVar8) | b33Var2.i(umVar9) | b33Var2.i(umVar10) | b33Var2.i(umVar11);
            Object objP12 = b33Var2.P();
            if (zI || objP12 == obj2) {
                im1Var = im1Var2;
                x43Var = x43Var2;
                f = f2;
                umVar = umVar10;
                k76Var = k76Var2;
                umVar2 = umVar9;
                obj = obj2;
                umVar3 = umVar7;
                zq5Var = zq5Var2;
                umVar4 = umVar11;
                dt5Var = new dt5(zt5Var, umVar3, zq5Var, zq5Var3, zq5Var4, im1Var, umVar8, umVar2, umVar, umVar4, null);
                umVar5 = umVar8;
                b33Var2.k0(dt5Var);
            } else {
                umVar5 = umVar8;
                dt5Var = objP12;
                x43Var = x43Var2;
                f = f2;
                im1Var = im1Var2;
                umVar = umVar10;
                k76Var = k76Var2;
                umVar2 = umVar9;
                obj = obj2;
                umVar3 = umVar7;
                zq5Var = zq5Var2;
                umVar4 = umVar11;
            }
            mj7.W(b33Var2, (v13) dt5Var, numValueOf);
            final q64 q64VarJ0 = k75.j0(null, b33Var2, 3);
            boolean z4 = f80Var2 != null && (x43Var == x43.X || x43Var == x43.Y);
            Object objP13 = b33Var2.P();
            if (objP13 == obj) {
                objP13 = o98.b(new ra4(umVar5, zq5Var, (byte) 22));
                b33Var2.k0(objP13);
            }
            pj8 pj8Var3 = (pj8) objP13;
            int i5 = i3 & 896;
            boolean z5 = i5 == 256;
            Object objP14 = b33Var2.P();
            if (z5 || objP14 == obj) {
                pj8Var2 = pj8Var;
                umVar6 = umVar3;
                objP14 = o98.b(new hq(pj8Var2, (byte) 3));
                b33Var2.k0(objP14);
            } else {
                pj8Var2 = pj8Var;
                umVar6 = umVar3;
            }
            final pj8 pj8Var4 = (pj8) objP14;
            boolean z6 = i5 == 256;
            Object objP15 = b33Var2.P();
            if (z6 || objP15 == obj) {
                objP15 = o98.b(new hq(pj8Var2, (byte) 4));
                b33Var2.k0(objP15);
            }
            final pj8 pj8Var5 = (pj8) objP15;
            boolean z7 = z4 && ((Boolean) pj8Var3.getValue()).booleanValue();
            if (z4) {
                b33Var2.b0(-504639967);
                f80Var2.getClass();
                q64VarJ0.getClass();
                f80Var = f80Var2;
                boolean zG = b33Var2.g(f80Var) | b33Var2.g(q64VarJ0);
                Object objP16 = b33Var2.P();
                if (zG || objP16 == obj) {
                    objP16 = new ra1(f80Var, q64VarJ0);
                    b33Var2.k0(objP16);
                }
                ra1Var = (ra1) objP16;
                b33Var2.q(false);
            } else {
                f80Var = f80Var2;
                b33Var2.b0(1536083373);
                b33Var2.q(false);
                ra1Var = null;
            }
            final k76 k76Var3 = k76Var;
            final long jH = w43.h(m43.X, k76Var3.n, x43Var);
            il5 il5Var = il5.b;
            ll5 ll5VarH = l68.h(rr5.j0(l68.f(il5Var, 1.0f), 22.0f, 6.0f, 22.0f, 0.0f, 8), f);
            final um umVar13 = umVar4;
            final x43 x43Var3 = x43Var;
            final boolean z8 = z7;
            final um umVar14 = umVar;
            final um umVar15 = umVar2;
            final im1 im1Var3 = im1Var;
            final f80 f80Var3 = f80Var;
            final boolean z9 = z3;
            final pj8 pj8Var6 = pj8Var2;
            final ra1 ra1Var2 = ra1Var;
            final float f4 = f;
            final zq5 zq5Var5 = zq5Var;
            final um umVar16 = umVar6;
            x13 x13Var = new x13() { // from class: os5
                @Override // defpackage.x13
                public final Object d(Object obj3, Object obj4, Object obj5) {
                    float f5;
                    float f6;
                    nb0 nb0Var;
                    float f7;
                    float f8;
                    um umVar17;
                    boolean z10;
                    um umVar18;
                    pj8 pj8Var7;
                    k76 k76Var4;
                    boolean z11;
                    il5 il5Var2;
                    boolean z12;
                    List list;
                    nb0 nb0Var2;
                    ne1 ne1Var;
                    boolean z13;
                    float f9;
                    um umVar19;
                    boolean z14;
                    zq5 zq5Var6;
                    il5 il5Var3;
                    float f10;
                    im1 im1Var4;
                    a86 a86Var2;
                    float f11;
                    um umVar20;
                    um umVar21;
                    zq5 zq5Var7;
                    lx8 lx8Var2;
                    float f12;
                    final zq5 zq5Var8;
                    um umVar22;
                    boolean z15;
                    float f13;
                    boolean z16;
                    x43 x43Var4;
                    um umVar23;
                    k76 k76Var5;
                    um umVar24;
                    ll5 ll5Var3;
                    f80 f80Var4;
                    List list2;
                    final int i6;
                    um umVar25;
                    um umVar26;
                    um umVar27;
                    zq5 zq5Var9;
                    um umVar28;
                    zq5 zq5Var10;
                    zq5 zq5Var11;
                    ll5 ll5Var4;
                    um umVar29;
                    os5 os5Var = this;
                    ne1 ne1Var2 = t.M0;
                    ne1 ne1Var3 = t.P0;
                    ne1 ne1Var4 = t.N0;
                    ne1 ne1Var5 = t.O0;
                    b86 b86Var2 = zt5Var.c;
                    qe0 qe0Var = (qe0) obj3;
                    lf1 lf1Var2 = (lf1) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    nb0 nb0Var3 = t.m0;
                    List list3 = ot5.a;
                    nb0 nb0Var4 = t.n0;
                    mb0 mb0Var = t.s0;
                    us usVar = rw.c;
                    qe0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((b33) lf1Var2).g(qe0Var) ? 4 : 2;
                    }
                    boolean z17 = true;
                    b33 b33Var3 = (b33) lf1Var2;
                    if (b33Var3.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                        r02 r02Var = (r02) b33Var3.k(jg1.i);
                        float fH = qi1.h(qe0Var.b);
                        if (fH < 1.0f) {
                            fH = 1.0f;
                        }
                        float f14 = f4;
                        float fD0 = r02Var.D0(f14);
                        final float fD02 = r02Var.D0(4.0f);
                        nb0 nb0Var5 = nb0Var3;
                        List list4 = list3;
                        final float fC = wl1.C(2.0f, fD02, fH, 4.0f);
                        float f15 = (0.875f * f14) + 0.0f;
                        float fD03 = r02Var.D0(f15);
                        final boolean z18 = z9;
                        boolean zH = b33Var3.h(z18) | b33Var3.d(fH) | b33Var3.d(fD02) | b33Var3.d(fC);
                        final float f16 = fH;
                        final um umVar30 = umVar16;
                        boolean zI2 = zH | b33Var3.i(umVar30);
                        Object objP17 = b33Var3.P();
                        zh0 zh0Var = kf1.a;
                        if (zI2 || objP17 == zh0Var) {
                            f5 = fD03;
                            f6 = f15;
                            nb0Var = nb0Var4;
                            objP17 = new f13() { // from class: ss5
                                @Override // defpackage.f13
                                public final Object a() {
                                    float fFloatValue = ((Number) umVar30.e()).floatValue();
                                    float f17 = f16;
                                    float f18 = fD02;
                                    float f19 = fC;
                                    return Float.valueOf((f19 / 2.0f) + ot5.e(f17, f18, f19, fFloatValue, z18));
                                }
                            };
                            f7 = fC;
                            f8 = f16;
                            umVar17 = umVar30;
                            z10 = z18;
                            b33Var3.k0(objP17);
                        } else {
                            f5 = fD03;
                            f6 = f15;
                            f7 = fC;
                            nb0Var = nb0Var4;
                            f8 = f16;
                            umVar17 = umVar30;
                            z10 = z18;
                        }
                        f13 f13Var2 = (f13) objP17;
                        boolean zD = b33Var3.d(f8);
                        Object objP18 = b33Var3.P();
                        um umVar31 = umVar5;
                        if (zD || objP18 == zh0Var) {
                            objP18 = new ex4(f8, umVar31);
                            b33Var3.k0(objP18);
                        }
                        h13 h13Var = (h13) objP18;
                        mp2 mp2Var = l68.c;
                        pj8 pj8Var8 = pj8Var6;
                        boolean zG2 = b33Var3.g(pj8Var8);
                        Object objP19 = b33Var3.P();
                        if (zG2 || objP19 == zh0Var) {
                            umVar18 = umVar17;
                            objP19 = new lq(pj8Var8, (byte) 15);
                            b33Var3.k0(objP19);
                        } else {
                            umVar18 = umVar17;
                        }
                        ll5 ll5VarC = yd5.C(mp2Var, (h13) objP19);
                        nb0 nb0Var6 = t.j0;
                        float f17 = f7;
                        b85 b85VarC = de0.c(nb0Var6, false);
                        int iHashCode = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM = b33Var3.m();
                        ll5 ll5VarB = bi1.B(b33Var3, ll5VarC);
                        ff1.l.getClass();
                        b33Var3.e0();
                        boolean z19 = b33Var3.T;
                        do3 do3Var = p74.W0;
                        if (z19) {
                            b33Var3.l(do3Var);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var5, b85VarC);
                        nl8.B(b33Var3, ne1Var4, sb6VarM);
                        fo0.t(iHashCode, b33Var3, ne1Var3, b33Var3);
                        nl8.B(b33Var3, ne1Var2, ll5VarB);
                        boolean zBooleanValue = ((Boolean) pj8Var4.getValue()).booleanValue();
                        m43 m43Var = m43.X;
                        il5 il5Var4 = il5.b;
                        boolean z20 = z2;
                        k76 k76Var6 = k76Var3;
                        pe0 pe0Var = pe0.a;
                        if (zBooleanValue) {
                            k76 k76Var7 = k76Var6;
                            b33Var3.b0(-1010374225);
                            boolean zG3 = b33Var3.g(pj8Var8) | b33Var3.h(z10) | b33Var3.d(fD0) | b33Var3.d(f8);
                            um umVar32 = umVar12;
                            boolean zI3 = zG3 | b33Var3.i(umVar32);
                            Object objP20 = b33Var3.P();
                            if (zI3 || objP20 == zh0Var) {
                                objP20 = new vs5(pj8Var8, z10, fD0, f8, umVar32, (byte) 0);
                                pj8Var7 = pj8Var8;
                                f9 = fD0;
                                umVar19 = umVar32;
                                b33Var3.k0(objP20);
                            } else {
                                f9 = fD0;
                                pj8Var7 = pj8Var8;
                                umVar19 = umVar32;
                            }
                            pe0 pe0Var2 = pe0Var;
                            ll5 ll5VarC2 = yd5.C(mp2Var, (h13) objP20);
                            Boolean boolValueOf = Boolean.valueOf(z20);
                            float f18 = f8;
                            boolean zH2 = b33Var3.h(z20) | b33Var3.h(z10) | b33Var3.d(f8) | b33Var3.d(fD02) | b33Var3.d(f17);
                            um umVar33 = umVar18;
                            boolean zI4 = zH2 | b33Var3.i(umVar33);
                            im1 im1Var5 = im1Var3;
                            boolean zI5 = zI4 | b33Var3.i(im1Var5) | b33Var3.i(umVar31);
                            um umVar34 = umVar15;
                            boolean zI6 = zI5 | b33Var3.i(umVar34);
                            um umVar35 = umVar34;
                            um umVar36 = umVar14;
                            boolean zI7 = zI6 | b33Var3.i(umVar36);
                            um umVar37 = umVar36;
                            um umVar38 = umVar13;
                            boolean zI8 = zI7 | b33Var3.i(umVar38);
                            zq5 zq5Var12 = zq5VarT;
                            boolean zG4 = zI8 | b33Var3.g(zq5Var12);
                            boolean z21 = z10;
                            long j = jC;
                            boolean zF = zG4 | b33Var3.f(j);
                            z83 z83Var2 = z83Var;
                            boolean zI9 = zF | b33Var3.i(z83Var2);
                            lx8 lx8Var3 = lx8Var;
                            boolean zG5 = zI9 | b33Var3.g(lx8Var3);
                            float f19 = fG;
                            boolean zD2 = zG5 | b33Var3.d(f19) | b33Var3.i(umVar19);
                            Object objP21 = b33Var3.P();
                            a86 a86Var3 = a86Var;
                            zq5 zq5Var13 = zq5Var4;
                            zq5 zq5Var14 = zq5Var5;
                            zq5 zq5Var15 = zq5Var3;
                            if (zD2 || objP21 == zh0Var) {
                                ht5 ht5Var = new ht5(z20, umVar33, f17, im1Var5, f19, z21, a86Var3, f18, fD02, zq5Var13, zq5Var14, umVar31, umVar35, umVar37, umVar38, zq5Var12, j, z83Var2, lx8Var3, umVar19, zq5Var15);
                                z14 = z21;
                                zq5Var6 = zq5Var15;
                                il5Var3 = il5Var4;
                                objP21 = ht5Var;
                                z12 = z20;
                                f10 = f17;
                                im1Var4 = im1Var5;
                                a86Var2 = a86Var3;
                                f11 = f18;
                                umVar20 = umVar31;
                                umVar21 = umVar38;
                                zq5Var7 = zq5Var12;
                                lx8Var2 = lx8Var3;
                                f12 = fD02;
                                zq5Var8 = zq5Var14;
                                umVar22 = umVar33;
                                b33Var3.k0(objP21);
                            } else {
                                il5Var3 = il5Var4;
                                z12 = z20;
                                f10 = f17;
                                f11 = f18;
                                im1Var4 = im1Var5;
                                z14 = z21;
                                a86Var2 = a86Var3;
                                umVar20 = umVar31;
                                zq5Var7 = zq5Var12;
                                zq5Var6 = zq5Var15;
                                zq5Var8 = zq5Var14;
                                umVar21 = umVar38;
                                lx8Var2 = lx8Var3;
                                f12 = fD02;
                                umVar22 = umVar33;
                            }
                            ll5 ll5VarB2 = xt8.b(ll5VarC2, boolValueOf, (PointerInputEventHandler) objP21);
                            um umVar39 = umVar20;
                            b85 b85VarC2 = de0.c(nb0Var6, false);
                            zq5 zq5Var16 = zq5Var7;
                            int iHashCode2 = Long.hashCode(b33Var3.U);
                            sb6 sb6VarM2 = b33Var3.m();
                            ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarB2);
                            b33Var3.e0();
                            im1 im1Var6 = im1Var4;
                            if (b33Var3.T) {
                                b33Var3.l(do3Var);
                            } else {
                                b33Var3.n0();
                            }
                            nl8.B(b33Var3, ne1Var5, b85VarC2);
                            nl8.B(b33Var3, ne1Var4, sb6VarM2);
                            fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
                            nl8.B(b33Var3, ne1Var2, ll5VarB3);
                            rb2 rb2Var = w43.a;
                            fk7 fk7Var = sy.a;
                            ll5 ll5VarC3 = w43.c(mp2Var, fk7Var, m43Var, h13Var, b33Var3, 390, 60);
                            b85 b85VarC3 = de0.c(nb0Var6, false);
                            int iHashCode3 = Long.hashCode(b33Var3.U);
                            sb6 sb6VarM3 = b33Var3.m();
                            ll5 ll5VarB4 = bi1.B(b33Var3, ll5VarC3);
                            b33Var3.e0();
                            if (b33Var3.T) {
                                b33Var3.l(do3Var);
                            } else {
                                b33Var3.n0();
                            }
                            nl8.B(b33Var3, ne1Var5, b85VarC3);
                            nl8.B(b33Var3, ne1Var4, sb6VarM3);
                            fo0.t(iHashCode3, b33Var3, ne1Var3, b33Var3);
                            nl8.B(b33Var3, ne1Var2, ll5VarB4);
                            ll5 ll5VarB5 = rr5.B(mp2Var, fk7Var);
                            boolean zI10 = b33Var3.i(umVar21) | b33Var3.g(f13Var2) | b33Var3.d(f9);
                            Object objP22 = b33Var3.P();
                            if (zI10 || objP22 == zh0Var) {
                                objP22 = new mh((Object) umVar21, (Object) f13Var2, f9, (byte) 2);
                                b33Var3.k0(objP22);
                            }
                            de0.a(y06.K(ll5VarB5, (h13) objP22), b33Var3, 0);
                            ll5 ll5VarF0 = rr5.f0(mp2Var, 4.0f);
                            el7 el7VarA = cl7.a(usVar, mb0Var, b33Var3, 0);
                            int iHashCode4 = Long.hashCode(b33Var3.U);
                            sb6 sb6VarM4 = b33Var3.m();
                            ll5 ll5VarB6 = bi1.B(b33Var3, ll5VarF0);
                            b33Var3.e0();
                            if (b33Var3.T) {
                                b33Var3.l(do3Var);
                            } else {
                                b33Var3.n0();
                            }
                            nl8.B(b33Var3, ne1Var5, el7VarA);
                            nl8.B(b33Var3, ne1Var4, sb6VarM4);
                            fo0.t(iHashCode4, b33Var3, ne1Var3, b33Var3);
                            nl8.B(b33Var3, ne1Var2, ll5VarB6);
                            b33Var3.b0(1470142342);
                            int i7 = 0;
                            os5Var = this;
                            while (true) {
                                z15 = z;
                                f13 = f3;
                                if (i7 >= 4) {
                                    break;
                                }
                                boolean z22 = b86Var2.h() == i7 ? z17 : false;
                                ll5 ll5VarC4 = l68.c(new e84(1.0f, z17), 1.0f);
                                boolean z23 = !z12;
                                final zq5 zq5Var17 = zq5Var16;
                                final im1 im1Var7 = im1Var6;
                                boolean zG6 = b33Var3.g(zq5Var17) | b33Var3.i(im1Var7) | b33Var3.i(umVar39) | b33Var3.i(umVar35) | b33Var3.i(umVar37) | b33Var3.i(umVar21);
                                final um umVar40 = umVar22;
                                boolean zI11 = zG6 | b33Var3.i(umVar40) | b33Var3.e(i7);
                                Object objP23 = b33Var3.P();
                                if (zI11 || objP23 == zh0Var) {
                                    final um umVar41 = umVar21;
                                    i6 = i7;
                                    final zq5 zq5Var18 = zq5Var13;
                                    final um umVar42 = umVar37;
                                    final zq5 zq5Var19 = zq5Var6;
                                    final um umVar43 = umVar39;
                                    final um umVar44 = umVar35;
                                    objP23 = new f13() { // from class: ws5
                                        @Override // defpackage.f13
                                        public final Object a() {
                                            zq5 zq5Var20 = zq5Var17;
                                            int iH = ((zt5) zq5Var20.getValue()).c.h();
                                            int i8 = i6;
                                            if (i8 == iH) {
                                                ((zt5) zq5Var20.getValue()).e(i8);
                                            } else {
                                                zq5 zq5Var21 = zq5Var18;
                                                t14 t14Var = (t14) zq5Var21.getValue();
                                                if (t14Var != null) {
                                                    t14Var.j(null);
                                                }
                                                im1 im1Var8 = im1Var7;
                                                zq5Var21.setValue(rr5.Y(im1Var8, null, null, new nt5(i8, im1Var8, umVar43, umVar44, umVar42, umVar41, zq5Var20, zq5Var19, umVar40, zq5Var8, null), 3));
                                            }
                                            return dj9.a;
                                        }
                                    };
                                    umVar25 = umVar43;
                                    umVar26 = umVar42;
                                    umVar27 = umVar41;
                                    zq5Var9 = zq5Var19;
                                    umVar28 = umVar40;
                                    im1Var6 = im1Var7;
                                    zq5Var10 = zq5Var17;
                                    zq5Var11 = zq5Var18;
                                    ll5Var4 = ll5VarC4;
                                    umVar29 = umVar44;
                                    b33Var3.k0(objP23);
                                } else {
                                    ll5Var4 = ll5VarC4;
                                    i6 = i7;
                                    im1Var6 = im1Var7;
                                    umVar25 = umVar39;
                                    zq5Var11 = zq5Var13;
                                    umVar29 = umVar35;
                                    umVar26 = umVar37;
                                    zq5Var10 = zq5Var17;
                                    zq5Var9 = zq5Var6;
                                    umVar27 = umVar21;
                                    umVar28 = umVar40;
                                }
                                int i8 = i6;
                                ot5.j(i8, z22, z15, f13, ll5Var4, z23, (f13) objP23, lx8Var2, b33Var3, 0);
                                umVar39 = umVar25;
                                zq5Var16 = zq5Var10;
                                zq5Var13 = zq5Var11;
                                zq5Var6 = zq5Var9;
                                umVar37 = umVar26;
                                z17 = true;
                                i7 = i8 + 1;
                                umVar22 = umVar28;
                                umVar35 = umVar29;
                                umVar21 = umVar27;
                            }
                            um umVar45 = umVar21;
                            um umVar46 = umVar39;
                            final um umVar47 = umVar22;
                            um umVar48 = umVar35;
                            um umVar49 = umVar37;
                            boolean z24 = z17;
                            u06.w(b33Var3, false, z24, z24);
                            boolean z25 = z8;
                            x43 x43Var5 = x43Var3;
                            if (z25) {
                                z16 = z25;
                                b33Var3.b0(-1249252712);
                                il5 il5Var5 = il5Var3;
                                float f20 = f13;
                                nb0 nb0Var7 = nb0Var;
                                il5 il5Var6 = il5Var5;
                                ll5 ll5VarA = pe0Var2.a(l68.h(l68.f(il5Var5, 1.0f), f6), nb0Var7);
                                nb0Var2 = nb0Var7;
                                Object objP24 = b33Var3.P();
                                if (objP24 == zh0Var) {
                                    pe0Var2 = pe0Var2;
                                    objP24 = new lj5((byte) 13);
                                    b33Var3.k0(objP24);
                                } else {
                                    pe0Var2 = pe0Var2;
                                }
                                ll5 ll5VarG = yd5.G(yd5.C(ll5VarA, (h13) objP24), q64VarJ0);
                                f80 f80Var5 = f80Var3;
                                f80Var5.getClass();
                                Object objP25 = b33Var3.P();
                                if (objP25 == zh0Var) {
                                    ll5Var3 = ll5VarG;
                                    objP25 = new bv4((byte) 27);
                                    b33Var3.k0(objP25);
                                } else {
                                    ll5Var3 = ll5VarG;
                                }
                                f13 f13Var3 = (f13) objP25;
                                boolean zI12 = b33Var3.i(umVar46) | b33Var3.e(x43Var5.ordinal());
                                Object objP26 = b33Var3.P();
                                if (zI12 || objP26 == zh0Var) {
                                    f80Var4 = f80Var5;
                                    objP26 = new ac4(umVar46, x43Var5, (byte) 18);
                                    b33Var3.k0(objP26);
                                } else {
                                    f80Var4 = f80Var5;
                                }
                                h13 h13Var2 = (h13) objP26;
                                boolean zI13 = b33Var3.i(umVar46);
                                Object objP27 = b33Var3.P();
                                if (zI13 || objP27 == zh0Var) {
                                    objP27 = new l60(umVar46, (byte) 7);
                                    b33Var3.k0(objP27);
                                }
                                f13 f13Var4 = (f13) objP27;
                                x43Var4 = x43Var5;
                                umVar23 = umVar46;
                                long j2 = jH;
                                boolean zF2 = b33Var3.f(j2) | b33Var3.i(umVar45) | b33Var3.g(f13Var2) | b33Var3.d(f9);
                                Object objP28 = b33Var3.P();
                                if (zF2 || objP28 == zh0Var) {
                                    objP28 = new i60(j2, umVar45, f13Var2, f9);
                                    b33Var3.k0(objP28);
                                }
                                ll5 ll5VarH0 = rr5.h0(yd5.v(ll5Var3, f80Var4, f13Var3, h13Var2, f13Var4, null, null, null, (h13) objP28, 3040), 4.0f, 0.0f, 2);
                                el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var3, 0);
                                int iHashCode5 = Long.hashCode(b33Var3.U);
                                sb6 sb6VarM5 = b33Var3.m();
                                ll5 ll5VarB7 = bi1.B(b33Var3, ll5VarH0);
                                ff1.l.getClass();
                                b33Var3.e0();
                                if (b33Var3.T) {
                                    b33Var3.l(do3Var);
                                } else {
                                    b33Var3.n0();
                                }
                                nl8.B(b33Var3, ne1Var5, el7VarA2);
                                nl8.B(b33Var3, ne1Var4, sb6VarM5);
                                fo0.t(iHashCode5, b33Var3, ne1Var3, b33Var3);
                                ne1Var = ne1Var2;
                                nl8.B(b33Var3, ne1Var, ll5VarB7);
                                b33Var3.b0(1960041685);
                                int i9 = 0;
                                while (i9 < 4) {
                                    ll5 ll5VarC5 = l68.c(new e84(1.0f, true), 1.0f);
                                    boolean zI14 = b33Var3.i(umVar23);
                                    Object objP29 = b33Var3.P();
                                    if (zI14 || objP29 == zh0Var) {
                                        objP29 = new cc1(umVar23, (byte) 10);
                                        b33Var3.k0(objP29);
                                    }
                                    ll5 ll5VarC6 = yd5.C(ll5VarC5, (h13) objP29);
                                    ka1 ka1VarA = ia1.a(rw.g, t.w0, b33Var3, 54);
                                    int iHashCode6 = Long.hashCode(b33Var3.U);
                                    sb6 sb6VarM6 = b33Var3.m();
                                    ll5 ll5VarB8 = bi1.B(b33Var3, ll5VarC6);
                                    ff1.l.getClass();
                                    b33Var3.e0();
                                    if (b33Var3.T) {
                                        b33Var3.l(do3Var);
                                    } else {
                                        b33Var3.n0();
                                    }
                                    nl8.B(b33Var3, ne1Var5, ka1VarA);
                                    nl8.B(b33Var3, ne1Var4, sb6VarM6);
                                    fo0.t(iHashCode6, b33Var3, ne1Var3, b33Var3);
                                    nl8.B(b33Var3, ne1Var, ll5VarB8);
                                    k76 k76Var8 = k76Var7;
                                    il5 il5Var7 = il5Var6;
                                    float f21 = f20;
                                    fi3.a(ot5.l(i9, b86Var2.h() == i9), null, l68.m(il5Var7, f21), k76Var8.e, b33Var3, 48, 0);
                                    if (z15) {
                                        f20 = f21;
                                        list2 = list4;
                                        b33Var3.b0(-1548355106);
                                        b33Var3.q(false);
                                    } else {
                                        fo0.C(2.0f, -1548582863, b33Var3, b33Var3, il5Var7);
                                        list2 = list4;
                                        f20 = f21;
                                        z69.b(un9.i(((Number) list2.get(i9)).intValue(), b33Var3), null, k76Var8.e, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var3.k(i89.b)).f, b33Var3, 0, 24576, 114682);
                                        b33Var3.q(false);
                                    }
                                    b33Var3.q(true);
                                    i9++;
                                    k76Var7 = k76Var8;
                                    list4 = list2;
                                    il5Var6 = il5Var7;
                                }
                                list = list4;
                                il5Var2 = il5Var6;
                                k76Var5 = k76Var7;
                                u06.w(b33Var3, false, true, false);
                            } else {
                                ne1Var = ne1Var2;
                                z16 = z25;
                                x43Var4 = x43Var5;
                                umVar23 = umVar46;
                                list = list4;
                                nb0Var2 = nb0Var;
                                k76Var5 = k76Var7;
                                il5Var2 = il5Var3;
                                b33Var3.b0(-1246641675);
                                b33Var3.q(false);
                            }
                            pe0Var = pe0Var2;
                            ll5 ll5VarA2 = pe0Var.a(il5Var2, nb0Var5);
                            final float f22 = f10;
                            nb0Var5 = nb0Var5;
                            final float f23 = f5;
                            boolean zD3 = b33Var3.d(f22) | b33Var3.d(f23);
                            k76Var4 = k76Var5;
                            Object objP30 = b33Var3.P();
                            if (zD3 || objP30 == zh0Var) {
                                objP30 = new x13() { // from class: ts5
                                    @Override // defpackage.x13
                                    public final Object d(Object obj6, Object obj7, Object obj8) {
                                        e85 e85Var = (e85) obj6;
                                        x75 x75Var = (x75) obj7;
                                        e85Var.getClass();
                                        x75Var.getClass();
                                        int iM0 = k75.m0(f22);
                                        if (iM0 < 1) {
                                            iM0 = 1;
                                        }
                                        int iM02 = k75.m0(f23);
                                        if (iM02 < 1) {
                                            iM02 = 1;
                                        }
                                        if (!((iM02 >= 0) & (iM0 >= 0))) {
                                            iq3.a("width and height must be >= 0");
                                        }
                                        return e85Var.c0(iM0, iM02, he2.X, new z0(x75Var.S(ri1.h(iM0, iM0, iM02, iM02)), (byte) 17));
                                    }
                                };
                                b33Var3.k0(objP30);
                            }
                            ll5 ll5VarO = y76.O(ll5VarA2, (x13) objP30);
                            final boolean z26 = z14;
                            boolean zH3 = b33Var3.h(z26);
                            final float f24 = f11;
                            boolean zD4 = zH3 | b33Var3.d(f24);
                            final float f25 = f12;
                            boolean zD5 = zD4 | b33Var3.d(f25) | b33Var3.d(f22) | b33Var3.i(umVar47);
                            Object objP31 = b33Var3.P();
                            if (zD5 || objP31 == zh0Var) {
                                objP31 = new h13() { // from class: us5
                                    @Override // defpackage.h13
                                    public final Object b(Object obj6) {
                                        z63 z63Var = (z63) obj6;
                                        z63Var.getClass();
                                        z63Var.s(ot5.e(f24, f25, f22, ((Number) umVar47.e()).floatValue(), z26));
                                        return dj9.a;
                                    }
                                };
                                umVar24 = umVar47;
                                z11 = z26;
                                b33Var3.k0(objP31);
                            } else {
                                umVar24 = umVar47;
                                z11 = z26;
                            }
                            ll5 ll5VarC7 = yd5.C(ll5VarO, (h13) objP31);
                            boolean zI15 = b33Var3.i(umVar24) | b33Var3.i(umVar48) | b33Var3.i(umVar49);
                            Object objP32 = b33Var3.P();
                            if (zI15 || objP32 == zh0Var) {
                                objP32 = new kb((Object) umVar24, (Object) a86Var2, (Object) umVar48, (Object) umVar49, (byte) 23);
                                b33Var3.k0(objP32);
                            }
                            h13 h13Var3 = (h13) objP32;
                            boolean zI16 = b33Var3.i(umVar23);
                            Object objP33 = b33Var3.P();
                            if (zI16 || objP33 == zh0Var) {
                                objP33 = new l60(umVar23, (byte) 6);
                                b33Var3.k0(objP33);
                            }
                            ot5.h(z16, x43Var4, ra1Var2, ll5VarC7, h13Var3, (f13) objP33, b33Var3, 0);
                            b33Var3.q(true);
                            b33Var3.q(false);
                        } else {
                            pj8Var7 = pj8Var8;
                            k76Var4 = k76Var6;
                            z11 = z10;
                            il5Var2 = il5Var4;
                            z12 = z20;
                            list = list4;
                            nb0Var2 = nb0Var;
                            ne1Var = ne1Var2;
                            b33Var3.b0(-999635050);
                            b33Var3.q(false);
                        }
                        if (((Boolean) pj8Var5.getValue()).booleanValue()) {
                            b33Var3.b0(-999526178);
                            Object objP34 = b33Var3.P();
                            if (objP34 == zh0Var) {
                                objP34 = fo0.h(b33Var3);
                            }
                            aq5 aq5Var = (aq5) objP34;
                            vm vmVarB = wm.b(((Boolean) w22.o(aq5Var, b33Var3, 6).getValue()).booleanValue() ? 0.94f : 1.0f, rw.f0(0.6f, 900.0f, null, 4), "pill", b33Var3, 3120, 20);
                            ll5 ll5VarA3 = pe0Var.a(l68.m(il5Var2, f14), z11 ? t.o0 : nb0Var5);
                            pj8 pj8Var9 = pj8Var7;
                            boolean zG7 = b33Var3.g(pj8Var9) | b33Var3.g(vmVarB);
                            Object objP35 = b33Var3.P();
                            if (zG7 || objP35 == zh0Var) {
                                objP35 = new bp1(pj8Var9, vmVarB, (byte) 2);
                                b33Var3.k0(objP35);
                            }
                            ll5 ll5VarC8 = yd5.C(ll5VarA3, (h13) objP35);
                            rb2 rb2Var2 = w43.a;
                            fk7 fk7Var2 = sy.a;
                            ll5 ll5VarA0 = eh9.a0(rr5.B(w43.c(ll5VarC8, fk7Var2, m43Var, null, b33Var3, 384, 124), fk7Var2), aq5Var, null, z12, null, null, null, f13Var, 504);
                            b85 b85VarC4 = de0.c(nb0Var2, false);
                            int iHashCode7 = Long.hashCode(b33Var3.U);
                            sb6 sb6VarM7 = b33Var3.m();
                            ll5 ll5VarB9 = bi1.B(b33Var3, ll5VarA0);
                            ff1.l.getClass();
                            b33Var3.e0();
                            if (b33Var3.T) {
                                b33Var3.l(do3Var);
                            } else {
                                b33Var3.n0();
                            }
                            nl8.B(b33Var3, ne1Var5, b85VarC4);
                            nl8.B(b33Var3, ne1Var4, sb6VarM7);
                            fo0.t(iHashCode7, b33Var3, ne1Var3, b33Var3);
                            nl8.B(b33Var3, ne1Var, ll5VarB9);
                            fi3.a(ot5.l(b86Var2.h(), true), un9.i(((Number) list.get(b86Var2.h())).intValue(), b33Var3), l68.m(il5Var2, 26.0f), k76Var4.e, b33Var3, 384, 0);
                            z13 = true;
                            b33Var3.q(true);
                            b33Var3.q(false);
                        } else {
                            z13 = true;
                            b33Var3.b0(-998273034);
                            b33Var3.q(false);
                        }
                        b33Var3.q(z13);
                    } else {
                        b33Var3.V();
                    }
                    return dj9.a;
                }
            };
            b33Var = b33Var2;
            st3.c(ll5VarH, null, rw.Y(1922210534, x13Var, b33Var), b33Var, 3072, 6);
            ll5Var2 = il5Var;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zz2(zt5Var, z, pj8Var, z2, f13Var, lx8Var, ll5Var2, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(zq5 zq5Var, um umVar, zq5 zq5Var2, im1 im1Var, um umVar2, um umVar3, um umVar4, um umVar5, int i, fk1 fk1Var) {
        it5 it5Var;
        zq5 zq5Var3;
        im1 im1Var2;
        um umVar6;
        um umVar7;
        um umVar8;
        um umVar9;
        Object obj;
        vc7 vc7Var;
        kt5 kt5Var;
        um umVar10;
        um umVar11;
        zq5 zq5Var4;
        int i2;
        Integer num;
        zq5 zq5Var5 = zq5Var;
        int i3 = i;
        if (fk1Var instanceof it5) {
            it5Var = (it5) fk1Var;
            int i4 = it5Var.r0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                it5Var.r0 = i4 - Integer.MIN_VALUE;
            } else {
                it5Var = new it5(fk1Var);
            }
        }
        it5 it5Var2 = it5Var;
        Object objU = it5Var2.q0;
        int i5 = it5Var2.r0;
        if (i5 == 0) {
            x32.R(objU);
            zq5Var5.setValue(new Integer(i3));
            long jNanoTime = System.nanoTime();
            vc7 vc7Var2 = new vc7();
            try {
                zq5Var3 = zq5Var2;
                im1Var2 = im1Var;
                umVar6 = umVar2;
                umVar7 = umVar3;
                umVar8 = umVar4;
                umVar9 = umVar5;
                try {
                    kt5Var = new kt5(umVar, i3, vc7Var2, jNanoTime, zq5Var3, im1Var2, umVar6, umVar7, umVar8, umVar9, null);
                    try {
                        it5Var2.h0 = zq5Var5;
                        zq5Var3 = zq5Var2;
                    } catch (Throwable th) {
                        th = th;
                        zq5Var3 = zq5Var2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                zq5Var3 = zq5Var2;
                im1Var2 = im1Var;
                umVar6 = umVar2;
                umVar7 = umVar3;
                umVar8 = umVar4;
                umVar9 = umVar5;
                obj = null;
            }
            try {
                it5Var2.i0 = zq5Var3;
                im1Var2 = im1Var;
                try {
                    it5Var2.j0 = im1Var2;
                    umVar6 = umVar2;
                    try {
                        it5Var2.k0 = umVar6;
                        umVar7 = umVar3;
                        try {
                            it5Var2.l0 = umVar7;
                            umVar8 = umVar4;
                        } catch (Throwable th4) {
                            th = th4;
                            umVar8 = umVar4;
                            umVar9 = umVar5;
                            obj = null;
                            vc7Var = vc7Var2;
                            if (!vc7Var.X && !f(zq5Var3)) {
                                g(im1Var2, umVar6, umVar7, umVar8, umVar9, false, false);
                            }
                            num = (Integer) zq5Var5.getValue();
                            if (num != null && num.intValue() == i3) {
                                zq5Var5.setValue(obj);
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        umVar7 = umVar3;
                        umVar8 = umVar4;
                        umVar9 = umVar5;
                        obj = null;
                        vc7Var = vc7Var2;
                        if (!vc7Var.X) {
                        }
                        num = (Integer) zq5Var5.getValue();
                        if (num != null) {
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    umVar6 = umVar2;
                    umVar7 = umVar3;
                    umVar8 = umVar4;
                    umVar9 = umVar5;
                    obj = null;
                    vc7Var = vc7Var2;
                    if (!vc7Var.X) {
                    }
                    num = (Integer) zq5Var5.getValue();
                    if (num != null) {
                    }
                    throw th;
                }
                try {
                    it5Var2.m0 = umVar8;
                    umVar9 = umVar5;
                    it5Var2.n0 = umVar9;
                    it5Var2.o0 = vc7Var2;
                    it5Var2.p0 = i3;
                    it5Var2.r0 = 1;
                    objU = k02.u(it5Var2, kt5Var);
                    jm1 jm1Var = jm1.X;
                    if (objU == jm1Var) {
                        return jm1Var;
                    }
                    vc7Var = vc7Var2;
                    umVar10 = umVar7;
                    umVar11 = umVar8;
                    zq5Var4 = zq5Var5;
                    i2 = i3;
                } catch (Throwable th7) {
                    th = th7;
                    umVar9 = umVar5;
                    obj = null;
                    vc7Var = vc7Var2;
                    if (!vc7Var.X) {
                    }
                    num = (Integer) zq5Var5.getValue();
                    if (num != null) {
                    }
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
                im1Var2 = im1Var;
                umVar6 = umVar2;
                umVar7 = umVar3;
                umVar8 = umVar4;
                umVar9 = umVar5;
                obj = null;
                vc7Var = vc7Var2;
                if (!vc7Var.X) {
                }
                num = (Integer) zq5Var5.getValue();
                if (num != null) {
                }
                throw th;
            }
        } else {
            if (i5 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = it5Var2.p0;
            vc7Var = it5Var2.o0;
            um umVar12 = it5Var2.n0;
            umVar11 = it5Var2.m0;
            umVar10 = it5Var2.l0;
            um umVar13 = it5Var2.k0;
            im1Var2 = it5Var2.j0;
            zq5 zq5Var6 = it5Var2.i0;
            zq5Var4 = it5Var2.h0;
            try {
                x32.R(objU);
                umVar6 = umVar13;
                zq5Var3 = zq5Var6;
                umVar9 = umVar12;
            } catch (Throwable th9) {
                th = th9;
                umVar6 = umVar13;
                zq5Var3 = zq5Var6;
                umVar9 = umVar12;
                obj = null;
                umVar8 = umVar11;
                i3 = i2;
                zq5Var5 = zq5Var4;
                umVar7 = umVar10;
                if (!vc7Var.X) {
                }
                num = (Integer) zq5Var5.getValue();
                if (num != null) {
                }
                throw th;
            }
        }
        try {
            if (!vc7Var.X && !f(zq5Var3)) {
                g(im1Var2, umVar6, umVar10, umVar11, umVar9, false, false);
            }
            Integer num2 = (Integer) zq5Var4.getValue();
            if (num2 != null && num2.intValue() == i2) {
                zq5Var4.setValue(null);
            }
            return dj9.a;
        } catch (Throwable th10) {
            th = th10;
            obj = null;
            i3 = i2;
            umVar8 = umVar11;
            zq5Var5 = zq5Var4;
            umVar7 = umVar10;
            if (!vc7Var.X) {
                g(im1Var2, umVar6, umVar7, umVar8, umVar9, false, false);
            }
            num = (Integer) zq5Var5.getValue();
            if (num != null) {
                zq5Var5.setValue(obj);
            }
            throw th;
        }
    }

    public static final float e(float f, float f2, float f3, float f4, boolean z) {
        return z ? (f - f2) - ((f4 + 1.0f) * f3) : (f4 * f3) + f2;
    }

    public static final boolean f(zq5 zq5Var) {
        return ((Boolean) zq5Var.getValue()).booleanValue();
    }

    public static final void g(im1 im1Var, um umVar, um umVar2, um umVar3, um umVar4, boolean z, boolean z2) {
        ek1 ek1Var = null;
        rr5.Y(im1Var, null, null, new ir((byte) 2, umVar, ek1Var, z), 3);
        rr5.Y(im1Var, null, null, new ir((byte) 3, umVar2, ek1Var, z), 3);
        rr5.Y(im1Var, null, null, new ir((byte) 4, umVar3, ek1Var, z), 3);
        if (z2 || !z) {
            rr5.Y(im1Var, null, null, new mt5(umVar4, z, z2, ek1Var, (byte) 0), 3);
        }
    }

    public static final void h(boolean z, x43 x43Var, f80 f80Var, ll5 ll5Var, h13 h13Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-122113392);
        int i2 = i | (b33Var.h(z) ? 4 : 2) | (b33Var.e(x43Var.ordinal()) ? 32 : 16) | (b33Var.g(f80Var) ? 256 : 128) | (b33Var.g(ll5Var) ? 2048 : 1024) | (b33Var.i(h13Var) ? 16384 : 8192) | (b33Var.i(f13Var) ? 131072 : 65536);
        if (b33Var.S(i2 & 1, (74899 & i2) != 74898)) {
            boolean z2 = ((k76) b33Var.k(i89.a)).n;
            long jC = p81.c(z2 ? -4294967296L : -72057594037927936L, 0.1f);
            zh0 zh0Var = kf1.a;
            if (!z || f80Var == null) {
                b33Var.b0(-41174716);
                ll5 ll5VarC = yd5.C(ll5Var, h13Var);
                int i3 = i2 & 458752;
                boolean z3 = i3 == 131072;
                Object objP = b33Var.P();
                if (z3 || objP == zh0Var) {
                    objP = new m60(f13Var, (byte) 13);
                    b33Var.k0(objP);
                }
                ll5 ll5VarC2 = yd5.C(ll5VarC, (h13) objP);
                rb2 rb2Var = w43.a;
                ll5 ll5VarB = rr5.B(ll5VarC2, sy.a);
                boolean zF = (i3 == 131072) | b33Var.f(jC) | b33Var.h(z2);
                Object objP2 = b33Var.P();
                if (zF || objP2 == zh0Var) {
                    objP2 = new al(f13Var, jC, z2);
                    b33Var.k0(objP2);
                }
                de0.a(y06.K(ll5VarB, (h13) objP2), b33Var, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(-42319670);
                Object objP3 = b33Var.P();
                if (objP3 == zh0Var) {
                    objP3 = new bv4((byte) 28);
                    b33Var.k0(objP3);
                }
                f13 f13Var2 = (f13) objP3;
                int i4 = i2 & 458752;
                boolean z4 = (i4 == 131072) | ((i2 & 112) == 32);
                Object objP4 = b33Var.P();
                if (z4 || objP4 == zh0Var) {
                    objP4 = new ac4(f13Var, x43Var, (byte) 19);
                    b33Var.k0(objP4);
                }
                h13 h13Var2 = (h13) objP4;
                boolean z5 = i4 == 131072;
                Object objP5 = b33Var.P();
                if (z5 || objP5 == zh0Var) {
                    objP5 = new u50(f13Var, (byte) 13);
                    b33Var.k0(objP5);
                }
                f13 f13Var3 = (f13) objP5;
                boolean z6 = i4 == 131072;
                Object objP6 = b33Var.P();
                if (z6 || objP6 == zh0Var) {
                    objP6 = new u50(f13Var, (byte) 14);
                    b33Var.k0(objP6);
                }
                f13 f13Var4 = (f13) objP6;
                boolean z7 = i4 == 131072;
                Object objP7 = b33Var.P();
                if (z7 || objP7 == zh0Var) {
                    objP7 = new u50(f13Var, (byte) 12);
                    b33Var.k0(objP7);
                }
                f13 f13Var5 = (f13) objP7;
                boolean zF2 = (i4 == 131072) | b33Var.f(jC);
                Object objP8 = b33Var.P();
                if (zF2 || objP8 == zh0Var) {
                    objP8 = new u43(f13Var, jC, (byte) 2);
                    b33Var.k0(objP8);
                }
                de0.a(yd5.v(ll5Var, f80Var, f13Var2, h13Var2, f13Var3, f13Var4, f13Var5, h13Var, (h13) objP8, 2944), b33Var, 0);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rb(z, x43Var, f80Var, ll5Var, h13Var, f13Var, i);
        }
    }

    public static final void i(zt5 zt5Var, lx8 lx8Var, ll5 ll5Var, float f, h13 h13Var, lf1 lf1Var, int i) {
        ll5 ll5Var2;
        boolean z;
        ne1 ne1Var;
        ne1 ne1Var2;
        ll5 ll5VarB;
        f13 f13Var;
        boolean z2;
        ne1 ne1Var3 = t.M0;
        ne1 ne1Var4 = t.P0;
        ne1 ne1Var5 = t.N0;
        ne1 ne1Var6 = t.O0;
        bf3 bf3Var = oz.z;
        lx8Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1432747679);
        int i2 = i | (b33Var.g(zt5Var) ? 4 : 2) | (b33Var.g(lx8Var) ? 32 : 16) | 384 | (b33Var.d(f) ? 2048 : 1024) | (b33Var.i(h13Var) ? 16384 : 8192);
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            z83 z83Var = (z83) b33Var.k(jg1.m);
            il5 il5Var = il5.b;
            ll5 ll5VarC = l68.c(il5Var, 1.0f);
            boolean z3 = k76Var.o;
            long j = k76Var.e;
            ll5 ll5VarC2 = bi1.h(ll5VarC, z3 ? -72057594037927936L : k76Var.a, bf3Var).c(h13Var != null ? y06.K(il5Var, h13Var) : il5Var);
            z83 z83Var2 = z83Var;
            ll5 ll5VarO = bi1.O(l68.o(rr5.j0(ll5VarC2, f, 0.0f, 0.0f, 0.0f, 14), b), bi1.m);
            WeakHashMap weakHashMap = f0a.v;
            ll5 ll5VarR0 = sg0.r0(ll5VarO, new si4(lp8.c(b33Var).e, 32));
            ka1 ka1VarA = ia1.a(new ys(12.0f, false, new qi0((byte) 7)), t.w0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarR0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z4 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z4) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var6, ka1VarA);
            nl8.B(b33Var, ne1Var5, sb6VarM);
            nl8.B(b33Var, ne1Var4, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, ne1Var3, ll5VarB2);
            b33Var.b0(-1398437217);
            int i3 = 0;
            int i4 = 4;
            while (i3 < i4) {
                boolean z5 = zt5Var.c.h() == i3;
                long jC = z5 ? j : p81.c(j, 0.62f);
                Object objP = b33Var.P();
                zh0 zh0Var = kf1.a;
                if (objP == zh0Var) {
                    z = z5;
                    objP = new lj5((byte) 10);
                    b33Var.k0(objP);
                } else {
                    z = z5;
                }
                ll5 ll5VarB3 = nw7.b(il5Var, false, (h13) objP);
                ne1 ne1Var7 = ne1Var3;
                if (i3 == 0) {
                    ne1Var = ne1Var4;
                    ne1Var2 = ne1Var5;
                    ll5VarB = xt8.b(il5Var, dj9.a, new zh(lx8Var.b, (byte) 2));
                } else {
                    ne1Var = ne1Var4;
                    ne1Var2 = ne1Var5;
                    ll5VarB = il5Var;
                }
                ll5 ll5VarN = l68.n(ll5VarB3.c(ll5VarB), 56.0f, 32.0f);
                rb2 rb2Var = w43.a;
                ll5 ll5VarH = bi1.h(rr5.B(ll5VarN, sy.a), z ? p81.c(j, 0.1f) : 0L, bf3Var);
                if (i3 == 1) {
                    b33Var.b0(-401236864);
                    boolean zI = b33Var.i(z83Var2) | ((i2 & 112) == 32);
                    Object objP2 = b33Var.P();
                    if (zI || objP2 == zh0Var) {
                        z2 = false;
                        objP2 = new ns5(z83Var2, lx8Var, (byte) 0);
                        b33Var.k0(objP2);
                    } else {
                        z2 = false;
                    }
                    f13Var = (f13) objP2;
                    b33Var.q(z2);
                } else {
                    b33Var.b0(-401065466);
                    b33Var.q(false);
                    f13Var = null;
                }
                boolean zE = ((i2 & 14) == 4) | b33Var.e(i3);
                Object objP3 = b33Var.P();
                if (zE || objP3 == zh0Var) {
                    objP3 = new t62((Object) zt5Var, i3, (byte) 2);
                    b33Var.k0(objP3);
                }
                ll5 ll5VarB0 = eh9.b0(ll5VarH, f13Var, (f13) objP3);
                b85 b85VarC = de0.c(t.n0, false);
                int i5 = i3;
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, ll5VarB0);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var6, b85VarC);
                ne1 ne1Var8 = ne1Var2;
                nl8.B(b33Var, ne1Var8, sb6VarM2);
                ne1 ne1Var9 = ne1Var;
                nl8.B(b33Var, ne1Var9, Integer.valueOf(iHashCode2));
                nl8.y(b33Var);
                nl8.B(b33Var, ne1Var7, ll5VarB4);
                fi3.a(l(i5, z), un9.i(((Number) a.get(i5)).intValue(), b33Var), l68.m(il5Var, 24.0f), jC, b33Var, 384, 0);
                b33Var.q(true);
                z83Var2 = z83Var2;
                ne1Var3 = ne1Var7;
                il5Var = il5Var;
                i4 = 4;
                do3Var = do3Var;
                ne1Var5 = ne1Var8;
                ne1Var4 = ne1Var9;
                i3 = i5 + 1;
                j = j;
            }
            b33Var.q(false);
            b33Var.q(true);
            ll5Var2 = il5Var;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q35(zt5Var, lx8Var, ll5Var2, f, h13Var, i, (byte) 1);
        }
    }

    public static final void j(final int i, final boolean z, final boolean z2, final float f, final ll5 ll5Var, final boolean z3, final f13 f13Var, final lx8 lx8Var, lf1 lf1Var, final int i2) {
        b33 b33Var;
        z83 z83Var;
        long jC;
        boolean z4;
        f13 f13Var2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1370298589);
        int i3 = i2 | (b33Var2.e(i) ? 4 : 2) | (b33Var2.h(z) ? 32 : 16) | (b33Var2.h(z2) ? 256 : 128) | (b33Var2.d(f) ? 2048 : 1024) | (b33Var2.g(ll5Var) ? 16384 : 8192) | (b33Var2.h(z3) ? 131072 : 65536) | (b33Var2.i(f13Var) ? 1048576 : 524288) | (b33Var2.g(lx8Var) ? 8388608 : 4194304);
        if (b33Var2.S(i3 & 1, (4793491 & i3) != 4793490)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            z83 z83Var2 = (z83) b33Var2.k(jg1.m);
            if (z) {
                z83Var = z83Var2;
                jC = k76Var.e;
            } else {
                z83Var = z83Var2;
                jC = p81.c(k76Var.e, 0.62f);
            }
            long j = jC;
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new lj5((byte) 12);
                b33Var2.k0(objP);
            }
            ll5 ll5VarB = nw7.b(ll5Var, false, (h13) objP);
            il5 il5Var = il5.b;
            ll5 ll5VarC = ll5VarB.c((i == 0 && z3) ? xt8.b(il5Var, dj9.a, new zh(lx8Var.b, (byte) 2)) : il5Var);
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP2;
            if (i == 1) {
                b33Var2.b0(-1098051694);
                z83 z83Var3 = z83Var;
                boolean zI = ((i3 & 29360128) == 8388608) | b33Var2.i(z83Var3);
                Object objP3 = b33Var2.P();
                if (zI || objP3 == zh0Var) {
                    objP3 = new ns5(z83Var3, lx8Var, (byte) 1);
                    b33Var2.k0(objP3);
                }
                f13Var2 = (f13) objP3;
                z4 = false;
                b33Var2.q(false);
            } else {
                z4 = false;
                b33Var2.b0(-1097903360);
                b33Var2.q(false);
                f13Var2 = null;
            }
            boolean z5 = z4;
            ll5 ll5VarA0 = eh9.a0(ll5VarC, aq5Var, null, z3, null, null, f13Var2, f13Var, 440);
            ka1 ka1VarA = ia1.a(rw.g, t.w0, b33Var2, 54);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarA0);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, ka1VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB2);
            hl3 hl3VarL = l(i, z);
            List list = a;
            String strI = un9.i(((Number) list.get(i)).intValue(), b33Var2);
            ll5 ll5VarM = l68.m(il5Var, f);
            b33Var = b33Var2;
            fi3.a(hl3VarL, strI, ll5VarM, j, b33Var, 0, 0);
            if (z2) {
                b33Var.b0(-1300404421);
                b33Var.q(z5);
            } else {
                fo0.C(2.0f, -1300553376, b33Var, b33Var, il5Var);
                z69.b(un9.i(((Number) list.get(i)).intValue(), b33Var), null, j, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).f, b33Var, 0, 24576, 114682);
                b33Var = b33Var;
                b33Var.q(z5);
            }
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(i, z, z2, f, ll5Var, z3, f13Var, lx8Var, i2) { // from class: xs5
                public final /* synthetic */ int X;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ float h0;
                public final /* synthetic */ ll5 i0;
                public final /* synthetic */ boolean j0;
                public final /* synthetic */ f13 k0;
                public final /* synthetic */ lx8 l0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    ot5.j(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void k(n92 n92Var, float f, float f2, float f3) {
        if (f <= 0.001f) {
            return;
        }
        n92.I0(n92Var, p81.c(-4294967296L, 0.08f * f), 0L, 0L, 0.0f, null, 12, 62);
        float f4 = 0.15f * f;
        g76[] g76VarArr = {new g76(Float.valueOf(0.0f), new p81(p81.c(-4294967296L, f4))), new g76(Float.valueOf(0.5f), new p81(p81.c(-4294967296L, f4))), new g76(Float.valueOf(1.0f), new p81(0L))};
        float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)) / 2.0f;
        n92.T0(n92Var, n69.z(g76VarArr, (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), 1.5f * f3), 0L, 0L, 0.0f, null, 12, 62);
    }

    public static final hl3 l(int i, boolean z) {
        Object tg7Var;
        String strZ;
        e86 e86Var = di3.a;
        gi3 gi3VarB = di3.b();
        String strJ = u06.j(i, z ? 1 : 0, "tab", ":");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) q65.h0(gi3VarB, di3.b);
        hl3 hl3Var = (hl3) concurrentHashMap.get(strJ);
        if (hl3Var != null) {
            return hl3Var;
        }
        try {
            int iOrdinal = gi3VarB.ordinal();
            if (iOrdinal == 0) {
                if (i != 0) {
                    if (i == 1) {
                        strZ = n62.z("search");
                        strZ.getClass();
                    } else if (i != 2) {
                        strZ = n62.z("user");
                        strZ.getClass();
                    } else {
                        strZ = "24,24,0;S1.75,rr|M16 6l4 14;S1.75,rr|M12 6v14;S1.75,rr|M8 8v12;S1.75,rr|M4 4v16";
                    }
                } else if (z) {
                    strZ = "24,24,0;B1.75,rr|M3 10a2 2 0 0 1 .709-1.528l7-6a2 2 0 0 1 2.582 0l7 6A2 2 0 0 1 21 10v9a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z";
                } else {
                    strZ = n62.z("home");
                    strZ.getClass();
                }
                tg7Var = di3.c(strJ, strZ, null, false);
            } else if (iOrdinal == 1) {
                tg7Var = di3.c(strJ, i != 0 ? i != 1 ? i != 2 ? "24,24,0;F0,rr|M12 1.1a4.7 4.7 0 1 0 0 9.4a4.7 4.7 0 1 0 0-9.4Z;F0,rr|M3.5 20.3C3.5 15.6 7.3 12.0 12 12.0S20.5 15.6 20.5 20.3C20.5 21.5 16.8 22.5 12 22.5S3.5 21.5 3.5 20.3Z" : z ? "24,24,0;F0,rr|M2.94 20.82A3.6 2.7 -25 1 0 9.46 17.78A3.6 2.7 -25 1 0 2.94 20.82Z;F0,rr|M13.54 18.12A3.6 2.7 -25 1 0 20.06 15.08A3.6 2.7 -25 1 0 13.54 18.12Z;S1.6,rr|M8.85 18.6V5.6;S1.6,rr|M19.55 15.9V2.3;F0,rr|M8.05 5.0L18.95 1.65a1.05 1.05 0 0 1 1.4 1.0V7.2L8.05 9.6Z" : "24,24,0;S1.4,rr|M3.62 20.63A2.9 2.0 -25 1 0 8.88 18.17A2.9 2.0 -25 1 0 3.62 20.63Z;S1.4,rr|M14.22 17.93A2.9 2.0 -25 1 0 19.48 15.47A2.9 2.0 -25 1 0 14.22 17.93Z;S1.4,rr|M8.85 18.6V5.1L19.5 1.95V15.9;S1.4,rr|M8.85 8.4L19.5 5.25" : "24,24,0;S1.6,rr|M10.35 3.4a6.75 6.75 0 1 0 0 13.5a6.75 6.75 0 1 0 0-13.5Z;S2.2,rr|M15.1 14.9L19.9 19.9" : z ? "24,24,0;S1.6,rr|M2.7 12.9L12 3.7L21.3 12.9;F0,rr|M12 6.0L20.25 14.25V20.4a1.6 1.6 0 0 1-1.6 1.6H14.3V17.6a1.2 1.2 0 0 0-1.2-1.2h-2.2a1.2 1.2 0 0 0-1.2 1.2V22H5.35a1.6 1.6 0 0 1-1.6-1.6V14.25Z" : "24,24,0;S1.45,rr|M2.7 12.6L12 3.3L21.3 12.6;S1.45,rr|M4.45 10.9V19.4a1.6 1.6 0 0 0 1.6 1.6H17.95a1.6 1.6 0 0 0 1.6-1.6V10.9;S1.45,rr|M9.65 21V16.5a1.3 1.3 0 0 1 1.3-1.3h2.1a1.3 1.3 0 0 1 1.3 1.3V21", null, true);
            } else {
                if (iOrdinal != 2) {
                    throw new id1();
                }
                if (i != 0) {
                    if (i == 1) {
                        sw8 sw8Var = rg0.a;
                        tg7Var = (hl3) rg0.e.getValue();
                    } else if (i != 2) {
                        tg7Var = w02.a0();
                    } else if (z) {
                        tg7Var = (hl3) rg0.d.getValue();
                    } else {
                        sw8 sw8Var2 = rg0.a;
                        tg7Var = (hl3) rg0.c.getValue();
                    }
                } else if (z) {
                    tg7Var = (hl3) rg0.b.getValue();
                } else {
                    sw8 sw8Var3 = rg0.a;
                    tg7Var = (hl3) rg0.a.getValue();
                }
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        hl3 hl3Var2 = (hl3) (tg7Var instanceof tg7 ? null : tg7Var);
        if (hl3Var2 == null) {
            hl3Var2 = tq1.t;
        }
        concurrentHashMap.put(strJ, hl3Var2);
        return hl3Var2;
    }
}
