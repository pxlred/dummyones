package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dr4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wb4 Y;
    public final /* synthetic */ r98 Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    public dr4(v13 v13Var, wb4 wb4Var, rk4 rk4Var, zq5 zq5Var, zq5 zq5Var2, a86 a86Var, r98 r98Var) {
        this.X = (byte) 2;
        this.k0 = rk4Var;
        this.Y = wb4Var;
        this.h0 = v13Var;
        this.Z = r98Var;
        this.i0 = zq5Var;
        this.j0 = zq5Var2;
        this.l0 = a86Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [ek1, lm1, zl1] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [ek1, lm1, zl1] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        Object next;
        Object next2;
        ?? r3;
        Iterator it;
        Object next3;
        Object next4;
        ?? r32;
        byte b;
        int i;
        byte b2 = this.X;
        r98 r98Var = this.Z;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.l0;
        Object obj4 = this.j0;
        Object obj5 = this.i0;
        wb4 wb4Var = this.Y;
        Object obj6 = this.k0;
        Object obj7 = this.h0;
        switch (b2) {
            case 0:
                im1 im1Var = (im1) obj4;
                rn6 rn6Var = (rn6) obj;
                long j = ((dy5) obj2).a;
                rn6Var.getClass();
                rn6Var.a();
                m27 m27Var = (m27) obj6;
                a86 a86Var = m27Var.f;
                a86 a86Var2 = m27Var.f;
                a86 a86Var3 = m27Var.e;
                a86Var.i(Float.intBitsToFloat((int) (j & 4294967295L)) + a86Var.h());
                List list = wb4Var.j().l;
                String str = ((o27) obj3).a;
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((rb4) next).l.equals(str)) {
                        }
                    } else {
                        next = null;
                    }
                }
                rb4 rb4Var = (rb4) next;
                if (rb4Var != null) {
                    float f = rb4Var.q;
                    float fH = (f / 2.0f) + a86Var2.h() + a86Var3.h();
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            rb4 rb4Var2 = (rb4) next2;
                            if (rb4Var2.l.equals(str)) {
                                it = it3;
                            } else {
                                it = it3;
                                if (fH <= rb4Var2.p || fH >= r7 + rb4Var2.q) {
                                }
                            }
                            it3 = it;
                        } else {
                            next2 = null;
                        }
                    }
                    rb4 rb4Var3 = (rb4) next2;
                    if (rb4Var3 != null) {
                        ListIterator listIterator = r98Var.listIterator();
                        int i2 = 0;
                        while (true) {
                            uj8 uj8Var = (uj8) listIterator;
                            if (!uj8Var.hasNext()) {
                                i2 = -1;
                            } else if (!((o27) uj8Var.next()).a.equals(rb4Var3.l)) {
                                i2++;
                            }
                        }
                        int i3 = m27Var.c;
                        if (i2 >= 0 && i3 >= 0 && i3 < r98Var.size() && i2 != i3) {
                            r98Var.add(i2, r98Var.remove(i3));
                            m27Var.c = i2;
                            ((de6) ((z83) obj7)).a(26);
                        }
                    }
                    float fA = ((cu8) ((vn6) obj5)).a() * 48.0f;
                    float fH2 = a86Var2.h() + a86Var3.h();
                    if (fH2 < wb4Var.j().m + fA) {
                        r3 = 0;
                        rr5.Y(im1Var, null, null, new cr4(wb4Var, 0 == true ? 1 : 0, (byte) 0), 3);
                    } else {
                        r3 = 0;
                    }
                    if (fH2 + f > wb4Var.j().n - fA) {
                        rr5.Y(im1Var, r3, r3, new cr4(wb4Var, r3, (byte) 1), 3);
                        break;
                    }
                }
                break;
            case 1:
                im1 im1Var2 = (im1) obj4;
                rn6 rn6Var2 = (rn6) obj;
                long j2 = ((dy5) obj2).a;
                rn6Var2.getClass();
                rn6Var2.a();
                q27 q27Var = (q27) obj6;
                a86 a86Var4 = q27Var.d;
                a86 a86Var5 = q27Var.e;
                a86Var5.i(Float.intBitsToFloat((int) (j2 & 4294967295L)) + a86Var5.h());
                List list2 = wb4Var.j().l;
                String str2 = (String) obj3;
                Iterator it4 = list2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next3 = it4.next();
                        if (((rb4) next3).l.equals(str2)) {
                        }
                    } else {
                        next3 = null;
                    }
                }
                rb4 rb4Var4 = (rb4) next3;
                if (rb4Var4 != null) {
                    float f2 = rb4Var4.q;
                    float fH3 = (f2 / 2.0f) + a86Var5.h() + a86Var4.h();
                    Iterator it5 = list2.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next4 = it5.next();
                            rb4 rb4Var5 = (rb4) next4;
                            if (!rb4Var5.l.equals(str2) && tt3.o0(rb4Var5.m, "row")) {
                                if (fH3 <= rb4Var5.p || fH3 >= r3 + rb4Var5.q) {
                                }
                            }
                        } else {
                            next4 = null;
                        }
                    }
                    rb4 rb4Var6 = (rb4) next4;
                    if (rb4Var6 != null) {
                        ListIterator listIterator2 = r98Var.listIterator();
                        int i4 = 0;
                        while (true) {
                            uj8 uj8Var2 = (uj8) listIterator2;
                            if (!uj8Var2.hasNext()) {
                                i = -1;
                            } else if (((s27) uj8Var2.next()).a().equals(rb4Var6.l)) {
                                i = i4;
                            } else {
                                i4++;
                            }
                        }
                        int i5 = q27Var.c;
                        if (i >= 0 && i5 >= 0 && i5 < r98Var.size() && i != i5) {
                            r98Var.add(i, r98Var.remove(i5));
                            q27Var.c = i;
                            ((de6) ((z83) obj7)).a(26);
                        }
                    }
                    float fA2 = ((cu8) ((vn6) obj5)).a() * 48.0f;
                    float fH4 = a86Var5.h() + a86Var4.h();
                    if (fH4 < wb4Var.j().m + fA2) {
                        r32 = 0;
                        b = 3;
                        rr5.Y(im1Var2, null, null, new cr4(wb4Var, 0 == true ? 1 : 0, (byte) 2), 3);
                    } else {
                        r32 = 0;
                        b = 3;
                    }
                    if (fH4 + f2 > wb4Var.j().n - fA2) {
                        rr5.Y(im1Var2, r32, r32, new cr4(wb4Var, r32, b), b);
                        break;
                    }
                }
                break;
            default:
                rk4 rk4Var = (rk4) obj6;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Number) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b33Var.V();
                    break;
                } else {
                    String str3 = rk4Var.a;
                    boolean zI = b33Var.i(rk4Var) | b33Var.g((v13) obj7) | b33Var.g(wb4Var);
                    zq5 zq5Var = (zq5) obj5;
                    zq5 zq5Var2 = (zq5) obj4;
                    a86 a86Var6 = (a86) obj3;
                    v13 v13Var = (v13) obj7;
                    Object objP = b33Var.P();
                    if (zI || objP == kf1.a) {
                        objP = new y37(v13Var, this.Y, rk4Var, zq5Var, zq5Var2, a86Var6, this.Z);
                        b33Var.k0(objP);
                    }
                    gf8.d(xt8.b(il5.b, str3, (PointerInputEventHandler) objP), b33Var, 0);
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ dr4(Object obj, wb4 wb4Var, r98 r98Var, z83 z83Var, vn6 vn6Var, im1 im1Var, Object obj2, byte b) {
        this.X = b;
        this.k0 = obj;
        this.Y = wb4Var;
        this.Z = r98Var;
        this.h0 = z83Var;
        this.i0 = vn6Var;
        this.j0 = im1Var;
        this.l0 = obj2;
    }
}
