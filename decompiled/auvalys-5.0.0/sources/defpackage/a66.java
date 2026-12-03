package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class a66 {
    public static final gd7 a;

    static {
        Pattern.compile("https?://[^\\s]+").getClass();
        a = new gd7("\\p{Mn}+");
    }

    public static final void a(hl3 hl3Var, String str, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        hl3Var.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1792539819);
        int i2 = (b33Var.g(hl3Var) ? 4 : 2) | i | (b33Var.g(str) ? 32 : 16);
        if ((i & 3072) == 0) {
            i2 |= b33Var.i(f13Var2) ? 2048 : 1024;
        }
        if (b33Var.S(i2 & 1, (i2 & 1043) != 1042)) {
            gf8.c((i2 & 126) | ((i2 << 3) & 57344), 12, 0L, b33Var, f13Var2, hl3Var, str, false);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ri2((byte) 4, i, hl3Var, str, f13Var, f13Var2);
        }
    }

    public static final void b(m38 m38Var, ny3 ny3Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        zh0 zh0Var;
        b33 b33Var2;
        List list;
        ny3Var.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-149286770);
        int i2 = i | (b33Var3.i(m38Var) ? 4 : 2) | (b33Var3.g(ny3Var) ? 32 : 16) | (b33Var3.i(f13Var) ? 256 : 128);
        if (b33Var3.S(i2 & 1, (i2 & 147) != 146)) {
            boolean zG = b33Var3.g(m38Var);
            Object objP = b33Var3.P();
            zh0 zh0Var2 = kf1.a;
            Object obj = objP;
            if (zG || objP == zh0Var2) {
                List list2 = m38Var.b;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (obj2 instanceof oc9) {
                        arrayList.add(obj2);
                    }
                }
                b33Var3.k0(arrayList);
                obj = arrayList;
            }
            List list3 = (List) obj;
            String str = m38Var.a;
            if (str == null) {
                b33Var3.b0(-2110840822);
                b33Var3.q(false);
                zh0Var = zh0Var2;
                b33Var2 = b33Var3;
                list = list3;
            } else {
                b33Var3.b0(-2110840821);
                zh0Var = zh0Var2;
                b33Var2 = b33Var3;
                list = list3;
                gf8.w(str, null, null, null, f13Var, b33Var2, (i2 << 9) & 458752, 30);
                b33Var2.q(false);
            }
            z46 z46VarI = rr5.i(8.0f, 2);
            boolean zI = b33Var2.i(m38Var) | ((i2 & 112) == 32) | b33Var2.i(list);
            Object objP2 = b33Var2.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new ox3((Object) m38Var, (Object) ny3Var, (Object) list, (byte) 15);
                b33Var2.k0(objP2);
            }
            b33 b33Var4 = b33Var2;
            e32.c(null, null, z46VarI, null, null, null, false, null, (h13) objP2, b33Var4, 384, 507);
            b33Var = b33Var4;
        } else {
            b33Var3.V();
            b33Var = b33Var3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((Object) m38Var, (Object) ny3Var, f13Var, i, (byte) 3);
        }
    }

    public static final void c(String str, ll5 ll5Var, int i, lf1 lf1Var, final int i2, final int i3) {
        String str2;
        final int i4;
        final ll5 ll5Var2;
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1451101676);
        int i5 = (b33Var.g(str) ? 4 : 2) | i2;
        int i6 = i3 & 2;
        if (i6 != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        int i7 = i5 | 384;
        if (b33Var.S(i7 & 1, (i7 & 147) != 146)) {
            if (i6 != 0) {
                ll5Var = il5.b;
            }
            ll5 ll5Var3 = ll5Var;
            str2 = str;
            gf8.f(str2, ll5Var3, 3, b33Var, i7 & 1022, 0);
            ll5Var2 = ll5Var3;
            i4 = 3;
        } else {
            str2 = str;
            b33Var.V();
            i4 = i;
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final String str3 = str2;
            zb7VarU.d = new v13() { // from class: t56
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a66.c(str3, ll5Var2, i4, (lf1) obj, o42.t0(i2 | 1), i3);
                    return dj9.a;
                }
            };
        }
    }

    public static final void d(hl3 hl3Var, String str, long j, f13 f13Var, lf1 lf1Var, int i) {
        long j2;
        int i2;
        hl3Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1190408279);
        int i3 = i | (b33Var.g(hl3Var) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1043) != 1042)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                i2 = i3 & (-897);
                j2 = ((k76) b33Var.k(i89.a)).e;
            } else {
                b33Var.V();
                i2 = i3 & (-897);
                j2 = j;
            }
            b33Var.r();
            gf8.j(hl3Var, str, null, 0.0f, 0.0f, false, f13Var, b33Var, (i2 & 126) | ((i2 << 12) & 29360128), 124);
        } else {
            b33Var.V();
            j2 = j;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new m01(hl3Var, str, j2, f13Var, i, (byte) 2);
        }
    }

    public static final void e(sp5 sp5Var, f13 f13Var, f13 f13Var2, boolean z, f13 f13Var3, lf1 lf1Var, int i, int i2) {
        boolean z2;
        int i3;
        f13 f13Var4;
        int i4;
        boolean z3;
        f13 f13Var5;
        sp5Var.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-489822977);
        byte b = 16;
        int i5 = i | (b33Var.g(sp5Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.i(f13Var2) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 = i5 | 3072;
            z2 = z;
        } else {
            z2 = z;
            i3 = i5 | (b33Var.h(z2) ? 2048 : 1024);
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i4 = i3 | 24576;
            f13Var4 = f13Var3;
        } else {
            f13Var4 = f13Var3;
            i4 = i3 | (b33Var.i(f13Var4) ? 16384 : 8192);
        }
        if (b33Var.S(i4 & 1, (i4 & 9363) != 9362)) {
            boolean z4 = i6 != 0 ? false : z2;
            f13 f13Var6 = i7 != 0 ? null : f13Var4;
            boolean z5 = (i4 & 14) == 4;
            Object objP = b33Var.P();
            if (z5 || objP == kf1.a) {
                e99 e99VarJ0 = o42.j0(200, sp5Var.a());
                String strQ0 = e99VarJ0 != null ? o42.q0(e99VarJ0, 480) : null;
                b33Var.k0(strQ0);
                objP = strQ0;
            }
            gf8.F(sp5Var.getTitle(), nc1.n(sp5Var), null, null, (z4 && (sp5Var instanceof oc9)) ? 1.7777778f : 1.0f, 0.0f, rw.Y(1844966800, new yf0(sp5Var, b), b33Var), rw.Y(1974863328, new z6(objP, (Object) sp5Var, f13Var6, (byte) 21), b33Var), f13Var2, f13Var, b33Var, ((i4 << 18) & 234881024) | 14155776 | ((i4 << 24) & 1879048192), 44);
            f13Var5 = f13Var6;
            z3 = z4;
        } else {
            b33Var.V();
            z3 = z2;
            f13Var5 = f13Var4;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s56(sp5Var, f13Var, f13Var2, z3, f13Var5, i, i2);
        }
    }

    public static final void f(ce1 ce1Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1165872580);
        if (b33Var.S(i & 1, (i & 3) != 2)) {
            y76.f(0.0f, ce1Var, b33Var, 48);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xh2(ce1Var, i, (byte) 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(String str, f13 f13Var, f13 f13Var2, x13 x13Var, lf1 lf1Var, int i, int i2) {
        int i3;
        x13 x13Var2;
        int i4;
        x13 x13Var3;
        zb7 zb7VarU;
        x13 x13Var4;
        Object alVar;
        rb2 rb2Var;
        int i5;
        zh0 zh0Var;
        f13 f13Var3;
        boolean z;
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1672505455);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.i(f13Var2) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                x13Var2 = x13Var;
                i3 |= b33Var.i(x13Var2) ? 2048 : 1024;
            }
            i4 = i3;
            if (b33Var.S(i4 & 1, (i4 & 1171) == 1170)) {
                b33Var.V();
                x13Var3 = x13Var2;
            } else {
                x13 x13Var5 = i6 != 0 ? sg0.i : x13Var2;
                rb2 rb2Var2 = i89.a;
                long j = ((k76) b33Var.k(rb2Var2)).a;
                boolean z2 = ((ez4) b33Var.k(i89.c)).a;
                zt5 zt5Var = (zt5) b33Var.k(cu5.a);
                z83 z83Var = (z83) b33Var.k(jg1.m);
                il5 il5Var = il5.b;
                ll5 ll5VarF = l68.f(il5Var, 1.0f);
                int i7 = i4 & 112;
                boolean zH = (i7 == 32) | b33Var.h(z2) | b33Var.f(j);
                Object objP = b33Var.P();
                zh0 zh0Var2 = kf1.a;
                if (zH || objP == zh0Var2) {
                    x13Var4 = x13Var5;
                    rb2Var = rb2Var2;
                    i5 = i7;
                    zh0Var = zh0Var2;
                    alVar = new al(f13Var, z2, j, (byte) 4);
                    b33Var.k0(alVar);
                } else {
                    x13Var4 = x13Var5;
                    alVar = objP;
                    rb2Var = rb2Var2;
                    i5 = i7;
                    zh0Var = zh0Var2;
                }
                ll5 ll5VarH0 = rr5.h0(l68.h(bi1.O(y06.K(ll5VarF, (h13) alVar), bi1.m), 64.0f), 4.0f, 0.0f, 2);
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
                ff1.l.getClass();
                b33Var.e0();
                boolean z3 = b33Var.T;
                do3 do3Var = p74.W0;
                if (z3) {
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
                Object objP2 = b33Var.P();
                if (objP2 == zh0Var) {
                    objP2 = fo0.h(b33Var);
                }
                aq5 aq5Var = (aq5) objP2;
                x13 x13Var6 = x13Var4;
                ll5 ll5VarB2 = rr5.B(t32.B(l68.m(il5Var, 48.0f), aq5Var, b33Var, 54, 2), hk7.a);
                xi7 xi7VarA = li7.a(false, 24.0f, ((k76) b33Var.k(rb2Var)).e, null, 248);
                if (zt5Var == null) {
                    b33Var.b0(767696374);
                    b33Var.q(false);
                    f13Var3 = null;
                    z = false;
                } else {
                    b33Var.b0(767696375);
                    boolean zI = b33Var.i(z83Var) | b33Var.i(zt5Var);
                    Object objP3 = b33Var.P();
                    if (zI || objP3 == zh0Var) {
                        objP3 = new ra4(z83Var, zt5Var, (byte) 27);
                        b33Var.k0(objP3);
                    }
                    f13Var3 = (f13) objP3;
                    z = false;
                    b33Var.q(false);
                }
                ll5 ll5VarA0 = eh9.a0(ll5VarB2, aq5Var, xi7VarA, false, null, null, f13Var3, f13Var2, 444);
                b85 b85VarC = de0.c(t.n0, z);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarA0);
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
                hl3 hl3Var = tq1.c;
                e86 e86Var = di3.a;
                fi3.a(wl1.f(hl3Var, "back"), un9.i(R.string.pages_back, b33Var), l68.m(il5Var, 24.0f), ((k76) b33Var.k(rb2Var)).e, b33Var, 384, 0);
                b33Var.q(true);
                b89 b89Var = ((dh9) b33Var.k(i89.b)).b;
                long j2 = ((k76) b33Var.k(rb2Var)).e;
                gl7 gl7Var = gl7.a;
                ll5 ll5VarJ0 = rr5.j0(gl7Var.a(il5Var, 1.0f, true), 4.0f, 0.0f, 0.0f, 0.0f, 14);
                boolean z4 = i5 == 32;
                Object objP4 = b33Var.P();
                if (z4 || objP4 == zh0Var) {
                    objP4 = new m60(f13Var, (byte) 16);
                    b33Var.k0(objP4);
                }
                z69.b(str, yd5.C(ll5VarJ0, (h13) objP4), j2, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var, i4 & 14, 24960, 110584);
                b33Var = b33Var;
                x13Var6.d(gl7Var, b33Var, Integer.valueOf(6 | ((i4 >> 6) & 112)));
                b33Var.q(true);
                x13Var3 = x13Var6;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new fk((Object) str, (Object) f13Var, (Object) f13Var2, (Object) x13Var3, i, i2, (byte) 3);
                return;
            }
            return;
        }
        i3 |= 3072;
        x13Var2 = x13Var;
        i4 = i3;
        if (b33Var.S(i4 & 1, (i4 & 1171) == 1170)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final List list, final String str, int i, final ce1 ce1Var, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        final int i5;
        zb7 zb7VarU;
        list.getClass();
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-74205638);
        int i6 = (b33Var.g(list) ? 4 : 2) | i2 | (b33Var.g(str) ? 32 : 16);
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                i4 = i;
                i6 |= b33Var.e(i4) ? 256 : 128;
            }
            if (b33Var.S(i6 & 1, (i6 & 1171) == 1170)) {
                b33Var.V();
                i5 = i4;
            } else {
                i5 = i7 != 0 ? 960 : i4;
                boolean z = ((i6 & 14) == 4) | ((i6 & 896) == 256);
                Object objP = b33Var.P();
                if (z || objP == kf1.a) {
                    e99 e99VarJ0 = o42.j0(i5 / 2, list);
                    objP = e99VarJ0 != null ? o42.q0(e99VarJ0, i5) : null;
                    b33Var.k0(objP);
                }
                y76.n(str, (String) objP, null, null, null, ce1Var, b33Var, ((i6 >> 3) & 14) | 196608, 28);
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: r56
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        a66.h(list, str, i5, ce1Var, (lf1) obj, o42.t0(i2 | 1), i3);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i6 |= 384;
        i4 = i;
        if (b33Var.S(i6 & 1, (i6 & 1171) == 1170)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(fl7 fl7Var, String str, hl3 hl3Var, boolean z, f13 f13Var, lf1 lf1Var, int i, int i2) {
        int i3;
        String str2;
        boolean z2;
        zb7 zb7VarU;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(783627685);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(fl7Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i3 |= b33Var.g(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.g(hl3Var) ? 256 : 128;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= b33Var.h(z2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= b33Var.i(f13Var) ? 16384 : 8192;
            }
            if (b33Var.S(i3 & 1, (i3 & 9363) == 9362)) {
                b33Var.V();
            } else {
                if (i4 != 0) {
                    z2 = true;
                }
                gf8.l(str2, fl7Var.a(il5.b, 1.0f, true), hl3Var, !z2, false, 0.0f, 0.0f, f13Var, b33Var, ((i3 >> 3) & 14) | (i3 & 896) | ((i3 << 9) & 29360128), 112);
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new td4(fl7Var, str, hl3Var, z2, f13Var, i, i2);
                return;
            }
            return;
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 24576) == 0) {
        }
        if (b33Var.S(i3 & 1, (i3 & 9363) == 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [boolean, byte, int] */
    public static final void j(String str, h13 h13Var, String str2, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        ?? r10;
        rb2 rb2Var;
        xu2 xu2Var;
        zh0 zh0Var;
        kv2 kv2Var;
        int i2;
        b33 b33Var2;
        str.getClass();
        h13Var.getClass();
        str2.getClass();
        f13Var.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-1891748819);
        byte b = 4;
        int i3 = i | (b33Var3.g(str) ? 4 : 2);
        byte b2 = 0;
        if (b33Var3.S(i3 & 1, (i3 & 1043) != 1042)) {
            Object objP = b33Var3.P();
            zh0 zh0Var2 = kf1.a;
            if (objP == zh0Var2) {
                objP = new kv2();
                b33Var3.k0(objP);
            }
            kv2 kv2Var2 = (kv2) objP;
            xu2 xu2Var2 = (xu2) b33Var3.k(jg1.j);
            Object objP2 = b33Var3.P();
            ek1 ek1Var = null;
            if (objP2 == zh0Var2) {
                objP2 = new mb3(kv2Var2, ek1Var, b);
                b33Var3.k0(objP2);
            }
            mj7.W(b33Var3, (v13) objP2, dj9.a);
            rb2 rb2Var2 = i89.a;
            long j = ((k76) b33Var3.k(rb2Var2)).a;
            boolean z = ((ez4) b33Var3.k(i89.c)).a;
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            boolean zH = b33Var3.h(z) | b33Var3.f(j);
            Object objP3 = b33Var3.P();
            if (zH || objP3 == zh0Var2) {
                objP3 = new v56(z, j, b2);
                b33Var3.k0(objP3);
            }
            ll5 ll5VarJ0 = rr5.j0(l68.h(bi1.O(y06.K(ll5VarF, (h13) objP3), bi1.m), 64.0f), 4.0f, 0.0f, 16.0f, 0.0f, 10);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var3, 48);
            int iHashCode = Long.hashCode(b33Var3.U);
            sb6 sb6VarM = b33Var3.m();
            ll5 ll5VarB = bi1.B(b33Var3, ll5VarJ0);
            ff1.l.getClass();
            b33Var3.e0();
            boolean z2 = b33Var3.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var3, ne1Var, el7VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var3, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var3, ne1Var3, numValueOf);
            nl8.y(b33Var3);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var3, ne1Var4, ll5VarB);
            ll5 ll5VarZ = eh9.Z(rr5.B(l68.m(il5Var, 48.0f), hk7.a), false, null, null, f13Var, 15);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM2 = b33Var3.m();
            ll5 ll5VarB2 = bi1.B(b33Var3, ll5VarZ);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var, b85VarC);
            nl8.B(b33Var3, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var3, ne1Var3, b33Var3);
            nl8.B(b33Var3, ne1Var4, ll5VarB2);
            hl3 hl3Var = tq1.c;
            e86 e86Var = di3.a;
            fi3.a(wl1.f(hl3Var, "back"), un9.i(R.string.pages_back, b33Var3), l68.m(il5Var, 24.0f), ((k76) b33Var3.k(rb2Var2)).e, b33Var3, 384, 0);
            b33Var3.q(true);
            ll5 ll5VarJ02 = rr5.j0(new e84(1.0f, true), 4.0f, 0.0f, 0.0f, 0.0f, 14);
            b85 b85VarC2 = de0.c(t.j0, false);
            int iHashCode3 = Long.hashCode(b33Var3.U);
            sb6 sb6VarM3 = b33Var3.m();
            ll5 ll5VarB3 = bi1.B(b33Var3, ll5VarJ02);
            b33Var3.e0();
            if (b33Var3.T) {
                b33Var3.l(do3Var);
            } else {
                b33Var3.n0();
            }
            nl8.B(b33Var3, ne1Var, b85VarC2);
            nl8.B(b33Var3, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var3, ne1Var3, b33Var3);
            nl8.B(b33Var3, ne1Var4, ll5VarB3);
            if (str.length() == 0) {
                b33Var3.b0(-1946802673);
                kv2Var = kv2Var2;
                rb2Var = rb2Var2;
                xu2Var = xu2Var2;
                zh0Var = zh0Var2;
                i2 = i3;
                z69.b(un9.i(R.string.spec_search, b33Var3), null, ((k76) b33Var3.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var3.k(i89.b)).b, b33Var3, 0, 24576, 114682);
                b33Var2 = b33Var3;
                r10 = 0;
            } else {
                r10 = 0;
                rb2Var = rb2Var2;
                xu2Var = xu2Var2;
                zh0Var = zh0Var2;
                kv2Var = kv2Var2;
                i2 = i3;
                b33Var3.b0(-1946705612);
                b33Var2 = b33Var3;
            }
            b33Var2.q(r10);
            rb2 rb2Var3 = rb2Var;
            b89 b89VarA = b89.a(((dh9) b33Var2.k(i89.b)).b, ((k76) b33Var2.k(rb2Var3)).e, 0L, null, null, null, null, 0L, null, 0, 0L, null, 0, 16777214);
            nb8 nb8Var = new nb8(((k76) b33Var2.k(rb2Var3)).e);
            k54 k54Var = new k54(r10, r10, 3, 119);
            xu2 xu2Var3 = xu2Var;
            boolean zI = b33Var2.i(xu2Var3);
            Object objP4 = b33Var2.P();
            if (zI || objP4 == zh0Var) {
                objP4 = new w56(xu2Var3, r10);
                b33Var2.k0(objP4);
            }
            b33 b33Var4 = b33Var2;
            s55.c(str, h13Var, bi1.o(l68.f(il5Var, 1.0f), kv2Var), false, false, b89VarA, k54Var, new i54(null, (h13) objP4, 47), true, 0, 0, null, null, null, nb8Var, null, b33Var4, (i2 & 14) | 102236208, 0, 48664);
            b33 b33Var5 = b33Var4;
            b33Var5.q(true);
            b33Var5.q(true);
            b33Var = b33Var5;
        } else {
            b33Var3.V();
            b33Var = b33Var3;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ri2((byte) 5, i, str, h13Var, str2, f13Var);
        }
    }

    public static final void k(String str, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(49511677);
        int i2 = (b33Var.g(str) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            y76.g(str, b33Var, i2 & 14);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 18, i, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0279  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(final oc9 oc9Var, final ny3 ny3Var, final f13 f13Var, final f13 f13Var2, Integer num, final boolean z, boolean z2, boolean z3, boolean z4, Boolean bool, boolean z5, String str, boolean z6, boolean z7, h13 h13Var, lf1 lf1Var, final int i, final int i2, final int i3) {
        int i4;
        final boolean z8;
        int i5;
        boolean z9;
        boolean z10;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        b33 b33Var;
        final Integer num2;
        final Boolean bool2;
        final String str2;
        final boolean z11;
        final h13 h13Var2;
        final boolean z12;
        final boolean z13;
        final boolean z14;
        final boolean z15;
        Integer num3;
        String strV;
        int i14;
        boolean z16;
        final boolean z17;
        final boolean z18;
        boolean z19;
        boolean z20;
        Boolean bool3;
        final boolean z21;
        h13 h13Var3;
        Object objP;
        zh0 zh0Var;
        boolean zG;
        Object objP2;
        ny3Var.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1542018563);
        int i15 = i | (b33Var2.i(oc9Var) ? 4 : 2) | (b33Var2.g(ny3Var) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128) | (b33Var2.i(f13Var2) ? 2048 : 1024);
        int i16 = i3 & 16;
        if (i16 != 0) {
            i4 = i15 | 24576;
        } else {
            i4 = i15 | (b33Var2.g(num) ? 16384 : 8192);
        }
        int i17 = i4 | (b33Var2.h(z) ? 131072 : 65536);
        int i18 = i3 & 64;
        if (i18 != 0) {
            i5 = i17 | 1572864;
            z8 = z2;
        } else {
            z8 = z2;
            i5 = i17 | (b33Var2.h(z8) ? 1048576 : 524288);
        }
        int i19 = i3 & 128;
        if (i19 != 0) {
            i5 |= 12582912;
            z9 = z3;
        } else {
            z9 = z3;
            if ((i & 12582912) == 0) {
                i5 |= b33Var2.h(z9) ? 8388608 : 4194304;
            }
        }
        int i20 = i3 & 256;
        if (i20 != 0) {
            i6 = i5 | 100663296;
            z10 = z4;
        } else {
            z10 = z4;
            i6 = i5 | (b33Var2.h(z10) ? 67108864 : 33554432);
        }
        int i21 = i6;
        int i22 = i3 & 512;
        if (i22 != 0) {
            i8 = i21 | 805306368;
            i7 = i22;
        } else {
            i7 = i22;
            i8 = i21 | (b33Var2.g(bool) ? 536870912 : 268435456);
        }
        int i23 = i8;
        int i24 = i3 & 1024;
        if (i24 != 0) {
            i10 = i2 | 6;
            i9 = i24;
        } else {
            i9 = i24;
            i10 = i2 | (b33Var2.h(z5) ? 4 : 2);
        }
        int i25 = i10 | (((i3 & 2048) == 0 && b33Var2.g(str)) ? 32 : 16);
        int i26 = i3 & 4096;
        if (i26 != 0) {
            i11 = i25 | 384;
        } else {
            i11 = i25 | (b33Var2.h(z6) ? 256 : 128);
        }
        int i27 = i3 & 8192;
        if (i27 != 0) {
            i12 = i11 | 3072;
        } else {
            int i28 = i11;
            if ((i2 & 3072) == 0) {
                i12 = i28 | (b33Var2.h(z7) ? 2048 : 1024);
            } else {
                i12 = i28;
            }
        }
        int i29 = i12 | 24576;
        int i30 = i3 & 32768;
        if (i30 != 0) {
            i13 = i12 | 221184;
        } else {
            i13 = i29 | (b33Var2.i(h13Var) ? 131072 : 65536);
        }
        int i31 = i13;
        if (b33Var2.S(i23 & 1, ((i23 & 306783379) == 306783378 && (i31 & 74899) == 74898) ? false : true)) {
            b33Var2.X();
            if ((i & 1) == 0 || b33Var2.B()) {
                num3 = i16 != 0 ? null : num;
                if (i18 != 0) {
                    z8 = false;
                }
                if (i19 != 0) {
                    z9 = false;
                }
                if (i20 != 0) {
                    z10 = false;
                }
                Boolean bool4 = i7 != 0 ? null : bool;
                boolean z22 = i9 != 0 ? true : z5;
                if ((i3 & 2048) != 0) {
                    strV = v(oc9Var);
                    i14 = i31 & (-113);
                } else {
                    strV = str;
                    i14 = i31;
                }
                z16 = i26 != 0 ? true : z6;
                boolean z23 = i27 == 0 ? z7 : true;
                z17 = z8;
                z18 = z9;
                z19 = z23;
                z20 = z22;
                bool3 = bool4;
                z21 = z10;
                if (i30 != 0) {
                    h13Var3 = null;
                }
                b33Var2.r();
                objP = b33Var2.P();
                final Integer num4 = num3;
                zh0Var = kf1.a;
                if (objP == zh0Var) {
                    objP = n62.N(Boolean.FALSE);
                    b33Var2.k0(objP);
                }
                zq5 zq5Var = (zq5) objP;
                zG = b33Var2.g(oc9Var);
                objP2 = b33Var2.P();
                if (!zG || objP2 == zh0Var) {
                    e99 e99VarJ0 = o42.j0(96, oc9Var.f);
                    String strQ0 = e99VarJ0 == null ? o42.q0(e99VarJ0, 144) : null;
                    b33Var2.k0(strQ0);
                    objP2 = strQ0;
                }
                final String str3 = (String) objP2;
                final Boolean bool5 = bool3;
                final boolean z24 = z16;
                h13 h13Var4 = h13Var3;
                int i32 = ((i23 >> 6) & 112) | 6 | (i23 & 896);
                b33Var = b33Var2;
                boolean z25 = z18;
                boolean z26 = z20;
                String str4 = strV;
                gf8.H(oc9Var.b, str4, null, (tt3.o0(bool3, Boolean.TRUE) || !z19) ? !z ? ll7.Y : ll7.X : ll7.Z, z26, null, null, null, rw.Y(1338634041, new x13() { // from class: x56
                    @Override // defpackage.x13
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        lf1 lf1Var2 = (lf1) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((fl7) obj).getClass();
                        b33 b33Var3 = (b33) lf1Var2;
                        if (b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                            gf8.z(z17, oc9Var.g, z18, false, z21, b33Var3, 0, 32);
                        } else {
                            b33Var3.V();
                        }
                        return dj9.a;
                    }
                }, b33Var2), rw.Y(-1713436439, new x13() { // from class: y56
                    @Override // defpackage.x13
                    public final Object d(Object obj, Object obj2, Object obj3) {
                        oe0 oe0Var = (oe0) obj;
                        lf1 lf1Var2 = (lf1) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        oe0Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((b33) lf1Var2).g(oe0Var) ? 4 : 2;
                        }
                        b33 b33Var3 = (b33) lf1Var2;
                        if (b33Var3.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                            Integer num5 = num4;
                            boolean z27 = z;
                            boolean z28 = z24;
                            if (num5 != null) {
                                b33Var3.b0(701395169);
                                gf8.t(oe0Var, num5.intValue(), z27, z28, b33Var3, iIntValue & 14);
                                b33Var3.q(false);
                            } else {
                                b33Var3.b0(701489192);
                                gf8.r(oe0Var, str3, z27, z28, tt3.o0(bool5, Boolean.TRUE), 0.0f, b33Var3, iIntValue & 14, 48);
                                b33Var3.q(false);
                            }
                        } else {
                            b33Var3.V();
                        }
                        return dj9.a;
                    }
                }, b33Var2), rw.Y(1741303200, new kx3((Object) bool5, (Object) h13Var4, (Object) f13Var, (Object) oc9Var, (Object) ny3Var, zq5Var, (byte) 6), b33Var2), f13Var2, f13Var, b33Var, (i14 & 112) | 905969664 | ((i14 << 12) & 57344), i32, 228);
                bool2 = bool5;
                num2 = num4;
                str2 = str4;
                z14 = z26;
                z11 = z19;
                z15 = z24;
                h13Var2 = h13Var4;
                z12 = z25;
                z13 = z21;
                z8 = z17;
            } else {
                b33Var2.V();
                if ((i3 & 2048) != 0) {
                    bool3 = bool;
                    strV = str;
                    z16 = z6;
                    z19 = z7;
                    i14 = i31 & (-113);
                    z17 = z8;
                    z18 = z9;
                    z21 = z10;
                    num3 = num;
                } else {
                    num3 = num;
                    bool3 = bool;
                    strV = str;
                    z16 = z6;
                    z19 = z7;
                    i14 = i31;
                    z17 = z8;
                    z18 = z9;
                    z21 = z10;
                }
                z20 = z5;
            }
            h13Var3 = h13Var;
            b33Var2.r();
            objP = b33Var2.P();
            final Integer num42 = num3;
            zh0Var = kf1.a;
            if (objP == zh0Var) {
            }
            zq5 zq5Var2 = (zq5) objP;
            zG = b33Var2.g(oc9Var);
            objP2 = b33Var2.P();
            if (!zG) {
                e99 e99VarJ02 = o42.j0(96, oc9Var.f);
                if (e99VarJ02 == null) {
                }
                b33Var2.k0(strQ0);
                objP2 = strQ0;
                final String str32 = (String) objP2;
                if (tt3.o0(bool3, Boolean.TRUE)) {
                    final Boolean bool52 = bool3;
                    final boolean z242 = z16;
                    h13 h13Var42 = h13Var3;
                    int i322 = ((i23 >> 6) & 112) | 6 | (i23 & 896);
                    b33Var = b33Var2;
                    boolean z252 = z18;
                    boolean z262 = z20;
                    String str42 = strV;
                    gf8.H(oc9Var.b, str42, null, (tt3.o0(bool3, Boolean.TRUE) || !z19) ? !z ? ll7.Y : ll7.X : ll7.Z, z262, null, null, null, rw.Y(1338634041, new x13() { // from class: x56
                        @Override // defpackage.x13
                        public final Object d(Object obj, Object obj2, Object obj3) {
                            lf1 lf1Var2 = (lf1) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((fl7) obj).getClass();
                            b33 b33Var3 = (b33) lf1Var2;
                            if (b33Var3.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                                gf8.z(z17, oc9Var.g, z18, false, z21, b33Var3, 0, 32);
                            } else {
                                b33Var3.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var2), rw.Y(-1713436439, new x13() { // from class: y56
                        @Override // defpackage.x13
                        public final Object d(Object obj, Object obj2, Object obj3) {
                            oe0 oe0Var = (oe0) obj;
                            lf1 lf1Var2 = (lf1) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            oe0Var.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((b33) lf1Var2).g(oe0Var) ? 4 : 2;
                            }
                            b33 b33Var3 = (b33) lf1Var2;
                            if (b33Var3.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                                Integer num5 = num42;
                                boolean z27 = z;
                                boolean z28 = z242;
                                if (num5 != null) {
                                    b33Var3.b0(701395169);
                                    gf8.t(oe0Var, num5.intValue(), z27, z28, b33Var3, iIntValue & 14);
                                    b33Var3.q(false);
                                } else {
                                    b33Var3.b0(701489192);
                                    gf8.r(oe0Var, str32, z27, z28, tt3.o0(bool52, Boolean.TRUE), 0.0f, b33Var3, iIntValue & 14, 48);
                                    b33Var3.q(false);
                                }
                            } else {
                                b33Var3.V();
                            }
                            return dj9.a;
                        }
                    }, b33Var2), rw.Y(1741303200, new kx3((Object) bool52, (Object) h13Var42, (Object) f13Var, (Object) oc9Var, (Object) ny3Var, zq5Var2, (byte) 6), b33Var2), f13Var2, f13Var, b33Var, (i14 & 112) | 905969664 | ((i14 << 12) & 57344), i322, 228);
                    bool2 = bool52;
                    num2 = num42;
                    str2 = str42;
                    z14 = z262;
                    z11 = z19;
                    z15 = z242;
                    h13Var2 = h13Var42;
                    z12 = z252;
                    z13 = z21;
                    z8 = z17;
                }
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
            num2 = num;
            bool2 = bool;
            str2 = str;
            z11 = z7;
            h13Var2 = h13Var;
            z12 = z9;
            z13 = z10;
            z14 = z5;
            z15 = z6;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: n56
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    int iT02 = o42.t0(i2);
                    a66.l(oc9Var, ny3Var, f13Var, f13Var2, num2, z, z8, z12, z13, bool2, z14, str2, z15, z11, h13Var2, (lf1) obj, iT0, iT02, i3);
                    return dj9.a;
                }
            };
        }
    }

    public static final void m(boolean z, h13 h13Var, lf1 lf1Var, int i) {
        int i2;
        boolean z2;
        h13 h13Var2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(973486095);
        if ((i & 6) == 0) {
            i2 = (b33Var2.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.i(h13Var) ? 32 : 16;
        }
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            rb2 rb2Var = i89.a;
            z2 = z;
            h13Var2 = h13Var;
            rw.e(z2, h13Var2, null, false, ah.w(((k76) b33Var2.k(rb2Var)).e, ((k76) b33Var2.k(rb2Var)).f, ((k76) b33Var2.k(rb2Var)).a, b33Var2, 56), b33Var2, i2 & 126);
            b33Var = b33Var2;
        } else {
            z2 = z;
            h13Var2 = h13Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new p56(z2, h13Var2, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x032f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(int i, boolean z, f13 f13Var, h13 h13Var, b66 b66Var, f13 f13Var2, f13 f13Var3, f13 f13Var4, lf1 lf1Var, int i2, int i3) {
        f13 f13Var5;
        int i4;
        f13 f13Var6;
        f13 f13Var7;
        f13 f13Var8;
        do3 do3Var;
        Object obj;
        f13 f13Var9;
        zq5 zq5Var;
        Object objP;
        f13Var.getClass();
        h13Var.getClass();
        b66Var.getClass();
        f13Var4.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1468586263);
        int i5 = i2 | (b33Var.e(i) ? 4 : 2) | (b33Var.h(z) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128) | (b33Var.i(h13Var) ? 2048 : 1024) | (b33Var.i(b66Var) ? 16384 : 8192);
        int i6 = 1769472 | i5;
        int i7 = i3 & 128;
        if (i7 != 0) {
            i4 = i5 | 14352384;
            f13Var5 = f13Var3;
        } else {
            f13Var5 = f13Var3;
            i4 = i6 | (b33Var.i(f13Var5) ? 8388608 : 4194304);
        }
        int i8 = i4 | (b33Var.i(f13Var4) ? 67108864 : 33554432);
        if (b33Var.S(i8 & 1, (i8 & 38347923) != 38347922)) {
            Object objP2 = b33Var.P();
            Object obj2 = kf1.a;
            if (objP2 == obj2) {
                objP2 = new ou5((byte) 8);
                b33Var.k0(objP2);
            }
            f13 f13Var10 = (f13) objP2;
            if (i7 != 0) {
                f13Var5 = null;
            }
            Object objP3 = b33Var.P();
            if (objP3 == obj2) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var.k0(objP3);
            }
            zq5 zq5Var2 = (zq5) objP3;
            rb2 rb2Var = i89.a;
            long j = ((k76) b33Var.k(rb2Var)).a;
            boolean z2 = ((ez4) b33Var.k(i89.c)).a;
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            boolean zH = b33Var.h(z2) | b33Var.f(j);
            Object objP4 = b33Var.P();
            if (zH || objP4 == obj2) {
                objP4 = new al(f13Var10, z2, j, (byte) 3);
                f13Var8 = f13Var10;
                b33Var.k0(objP4);
            } else {
                f13Var8 = f13Var10;
            }
            ll5 ll5VarH0 = rr5.h0(l68.h(bi1.O(y06.K(ll5VarF, (h13) objP4), bi1.m), 64.0f), 4.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var2 = p74.W0;
            if (z3) {
                b33Var.l(do3Var2);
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
            f13 f13Var11 = f13Var5;
            ll5 ll5VarZ = eh9.Z(rr5.B(l68.m(il5Var, 48.0f), hk7.a), false, null, null, f13Var, 15);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarZ);
            b33Var.e0();
            if (b33Var.T) {
                do3Var = do3Var2;
                b33Var.l(do3Var);
            } else {
                do3Var = do3Var2;
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            hl3 hl3Var = tq1.e;
            e86 e86Var = di3.a;
            do3 do3Var3 = do3Var;
            fi3.a(wl1.f(hl3Var, "close"), un9.i(R.string.pages_close, b33Var), l68.m(il5Var, 24.0f), ((k76) b33Var.k(rb2Var)).e, b33Var, 384, 0);
            b33Var.q(true);
            b33Var.b0(-976270372);
            String strJ = un9.j(R.string.spec_n_selected, new Object[]{Integer.valueOf(i)}, b33Var);
            b33Var.q(false);
            z69.b(strJ, rr5.j0(new e84(1.0f, true), 4.0f, 0.0f, 0.0f, 0.0f, 14), ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).b, b33Var, 0, 24576, 114680);
            b33Var = b33Var;
            m(z, h13Var, b33Var, ((i8 >> 3) & 14) | ((i8 >> 6) & 112));
            b85 b85VarC2 = de0.c(t.j0, false);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, il5Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var3);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            hl3 hl3VarF = wl1.f(tq1.f, "more");
            String strI = un9.i(R.string.pages_more, b33Var);
            boolean z4 = i > 0;
            long j2 = ((k76) b33Var.k(rb2Var)).e;
            boolean z5 = (i8 & 29360128) == 8388608;
            Object objP5 = b33Var.P();
            if (z5) {
                obj = obj2;
            } else {
                obj = obj2;
                if (objP5 != obj) {
                    f13Var9 = f13Var11;
                    zq5Var = zq5Var2;
                }
                gf8.c(0, 0, j2, b33Var, (f13) objP5, hl3VarF, strI, z4);
                boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                objP = b33Var.P();
                if (objP == obj) {
                    objP = new o56(zq5Var, (byte) 0);
                    b33Var.k0(objP);
                }
                gf8.E(zBooleanValue, (f13) objP, null, rw.Y(-349955690, new la4((Object) b66Var, (Object) f13Var4, (Object) f13Var, (Object) zq5Var, (byte) 21), b33Var), b33Var, 3120);
                b33Var.q(true);
                b33Var.q(true);
                f13Var7 = f13Var9;
                f13Var6 = f13Var8;
            }
            f13Var9 = f13Var11;
            zq5Var = zq5Var2;
            objP5 = new w40(f13Var9, zq5Var, (byte) 7);
            b33Var.k0(objP5);
            gf8.c(0, 0, j2, b33Var, (f13) objP5, hl3VarF, strI, z4);
            boolean zBooleanValue2 = ((Boolean) zq5Var.getValue()).booleanValue();
            objP = b33Var.P();
            if (objP == obj) {
            }
            gf8.E(zBooleanValue2, (f13) objP, null, rw.Y(-349955690, new la4((Object) b66Var, (Object) f13Var4, (Object) f13Var, (Object) zq5Var, (byte) 21), b33Var), b33Var, 3120);
            b33Var.q(true);
            b33Var.q(true);
            f13Var7 = f13Var9;
            f13Var6 = f13Var8;
        } else {
            b33Var.V();
            f13Var6 = f13Var2;
            f13Var7 = f13Var5;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new eh0(i, z, f13Var, h13Var, b66Var, f13Var6, f13Var7, f13Var4, i2, i3);
        }
    }

    public static final void o(zq5 zq5Var, boolean z) {
        zq5Var.setValue(Boolean.valueOf(z));
    }

    public static final void p(List list, Object obj, boolean z, h13 h13Var, f13 f13Var, lf1 lf1Var, int i) {
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1851140434);
        int i2 = i | (b33Var.g(list) ? 4 : 2) | (b33Var.g(obj) ? 32 : 16) | (b33Var.h(z) ? 256 : 128) | (b33Var.i(h13Var) ? 2048 : 1024) | (b33Var.i(f13Var) ? 16384 : 8192);
        byte b = 0;
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            b33Var.b0(-829491525);
            ArrayList arrayList = new ArrayList(j81.r0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                g76 g76Var = (g76) it.next();
                arrayList.add(new g76(g76Var.X, un9.i(((Number) g76Var.Y).intValue(), b33Var)));
            }
            b33Var.q(false);
            Map mapM0 = q65.m0(arrayList);
            ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((g76) it2.next()).X);
            }
            gf8.A(obj, arrayList2, new u56(mapM0, b), h13Var, null, z, false, false, false, f13Var, b33Var, ((i2 >> 3) & 14) | (i2 & 7168) | ((i2 << 9) & 458752) | ((i2 << 15) & 1879048192), 464);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new b60((Object) list, obj, z, (Object) h13Var, f13Var, i, (byte) 6);
        }
    }

    public static final String q(String str) {
        str.getClass();
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        strNormalize.getClass();
        String lowerCase = a.f(strNormalize, "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public static final f13 r(final wb4 wb4Var, final boolean z, lf1 lf1Var, int i) {
        wb4Var.getClass();
        b33 b33Var = (b33) lf1Var;
        r02 r02Var = (r02) b33Var.k(jg1.i);
        final float fD0 = r02Var.D0(180.0f);
        final float fD02 = r02Var.D0(110.0f);
        boolean zG = ((((i & 112) ^ 48) > 32 && b33Var.h(z)) || (i & 48) == 32) | b33Var.g(wb4Var) | b33Var.d(fD0) | b33Var.d(fD02);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = new f13() { // from class: m56
                @Override // defpackage.f13
                public final Object a() {
                    float fA = 1.0f;
                    if (!z) {
                        if (wb4Var.h() <= 0) {
                            fA = um2.a(r0.i(), fD0, fD02, 0.0f, 1.0f);
                        }
                    }
                    return Float.valueOf(fA);
                }
            };
            b33Var.k0(objP);
        }
        return (f13) objP;
    }

    public static final String s(sp5 sp5Var) {
        sp5Var.getClass();
        if (sp5Var instanceof oc9) {
            return ((oc9) sp5Var).a;
        }
        if (sp5Var instanceof bc) {
            return ((bc) sp5Var).a;
        }
        if (sp5Var instanceof yt) {
            return ((yt) sp5Var).a;
        }
        if (sp5Var instanceof nj6) {
            return ((nj6) sp5Var).a;
        }
        k91.d();
        return null;
    }

    public static final ss2 t(bq bqVar) {
        a76 a76VarE = bqVar.a().E();
        byte b = 8;
        lt2 lt2VarR = t32.r(a76VarE.a, new String[]{"song"}, new r46(b));
        lj7 lj7Var = a76VarE.a;
        ek1 ek1Var = null;
        return new ss2(w02.U(w22.p(lt2VarR, t32.r(lj7Var, new String[]{"song"}, new r46((byte) 9)), t32.r(lj7Var, new String[]{"download"}, new r46((byte) 7)), new vd3(4, ek1Var, (byte) 1)), w32.a), new dd(3, ek1Var, b), (byte) 1);
    }

    public static final b66 u(wp7 wp7Var, ny3 ny3Var, h13 h13Var, lf1 lf1Var, int i, int i2) {
        ny3Var.getClass();
        h13 h13Var2 = (i2 & 4) != 0 ? null : h13Var;
        b33 b33Var = (b33) lf1Var;
        Context context = (Context) b33Var.k(ch.b);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = mj7.s0(b33Var);
            b33Var.k0(objP);
        }
        im1 im1Var = (im1) objP;
        boolean zG = ((((i & 112) ^ 48) > 32 && b33Var.g(ny3Var)) || (i & 48) == 32) | b33Var.g(wp7Var != null ? wp7Var.b : null);
        Object objP2 = b33Var.P();
        if (zG || objP2 == zh0Var) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            b66 b66Var = new b66(applicationContext, im1Var, wp7Var != null ? wp7Var.b : null, ny3Var, h13Var2);
            b33Var.k0(b66Var);
            objP2 = b66Var;
        }
        return (b66) objP2;
    }

    public static final String v(oc9 oc9Var) {
        List list = oc9Var.c;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((fv) it.next()).a);
        }
        String strN = y76.N(arrayList);
        if (strN.length() <= 0) {
            strN = null;
        }
        String strL = nc1.l(oc9Var.e);
        return i81.Q0(rt.J0(new String[]{strN, strL.length() > 0 ? strL : null}), " • ", null, null, null, 62);
    }

    public static final long w(List list) {
        list.getClass();
        Iterator it = list.iterator();
        long jIntValue = 0;
        while (it.hasNext()) {
            jIntValue += ((oc9) it.next()).e != null ? r2.intValue() : 0;
        }
        return jIntValue;
    }
}
