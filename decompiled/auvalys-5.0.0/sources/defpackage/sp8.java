package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.DashPathEffect;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class sp8 {
    public static hl3 a;

    public sp8() {
        new ConcurrentHashMap();
    }

    public static final void a(int i, lf1 lf1Var, f13 f13Var, ll5 ll5Var, String str) {
        ll5 ll5Var2;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1181320839);
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16) | 384;
        byte b = 0;
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            il5 il5Var = il5.b;
            ll5 ll5VarH0 = rr5.h0(l68.h(l68.f(il5Var, 1.0f), 56.0f), 20.0f, 0.0f, 2);
            b85 b85VarC = de0.c(t.m0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            b89 b89Var = ((dh9) b33Var.k(i89.b)).a;
            long j = ((k76) b33Var.k(i89.a)).e;
            boolean z = (i2 & 112) == 32;
            Object objP = b33Var.P();
            if (z || objP == kf1.a) {
                objP = new ec9(f13Var, b);
                b33Var.k0(objP);
            }
            z69.b(str, yd5.C(il5Var, (h13) objP), j, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var, i2 & 14, 24960, 110584);
            b33Var = b33Var;
            b33Var.q(true);
            ll5Var2 = il5Var;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new me3(str, f13Var, ll5Var2, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final String str, final long j, final float f, ll5 ll5Var, p81 p81Var, String str2, lf1 lf1Var, final int i, final int i2) {
        int i3;
        ll5 ll5Var2;
        int i4;
        p81 p81Var2;
        int i5;
        final String str3;
        final ll5 ll5Var3;
        final p81 p81Var3;
        zb7 zb7VarU;
        String upperCase;
        ll5 ll5Var4;
        boolean z;
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1254485924);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var.d(f) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else {
            if ((i & 3072) == 0) {
                ll5Var2 = ll5Var;
                i3 |= b33Var.g(ll5Var2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else {
                if ((i & 24576) == 0) {
                    p81Var2 = p81Var;
                    i3 |= b33Var.g(p81Var2) ? 16384 : 8192;
                }
                i5 = i2 & 32;
                if (i5 == 0) {
                    if ((196608 & i) == 0) {
                        i3 |= b33Var.g(str2) ? 131072 : 65536;
                    }
                    if (b33Var.S(i3 & 1, (74899 & i3) == 74898)) {
                        b33Var.V();
                        str3 = str2;
                        ll5Var3 = ll5Var2;
                        p81Var3 = p81Var2;
                    } else {
                        ll5 ll5VarF0 = il5.b;
                        if (i6 != 0) {
                            ll5Var2 = ll5VarF0;
                        }
                        p81 p81Var4 = i4 != 0 ? null : p81Var2;
                        String str4 = i5 == 0 ? str2 : null;
                        boolean z2 = (i3 & 458752) == 131072;
                        Object objP = b33Var.P();
                        zh0 zh0Var = kf1.a;
                        if (z2 || objP == zh0Var) {
                            objP = rw.C(str4);
                            b33Var.k0(objP);
                        }
                        String str5 = (String) objP;
                        int i7 = i3 & 14;
                        boolean z3 = i7 == 4;
                        Object objP2 = b33Var.P();
                        if (z3 || objP2 == zh0Var) {
                            String string = rp8.D0(str).toString();
                            int iCharCount = 0;
                            while (true) {
                                if (iCharCount >= string.length()) {
                                    upperCase = "?";
                                    break;
                                }
                                int iCodePointAt = string.codePointAt(iCharCount);
                                if (Character.isLetterOrDigit(iCodePointAt)) {
                                    char[] chars = Character.toChars(iCodePointAt);
                                    chars.getClass();
                                    String str6 = new String(chars);
                                    Locale locale = Locale.ROOT;
                                    locale.getClass();
                                    upperCase = str6.toUpperCase(locale);
                                    upperCase.getClass();
                                    break;
                                }
                                iCharCount += Character.charCount(iCodePointAt);
                            }
                            objP2 = upperCase;
                            b33Var.k0(objP2);
                        }
                        String str7 = (String) objP2;
                        float fW0 = ((r02) b33Var.k(jg1.i)).w0();
                        ll5 ll5VarM = l68.m(ll5Var2, f);
                        int i8 = i3;
                        String str8 = str4;
                        if (p81Var4 != null) {
                            ll5Var4 = ll5Var2;
                            ll5VarF0 = rr5.f0(bi1.h(ll5VarF0, p81Var4.a, hk7.a), 2.0f);
                        } else {
                            ll5Var4 = ll5Var2;
                        }
                        ll5 ll5VarH = bi1.h(rr5.B(ll5VarM.c(ll5VarF0), hk7.a), j, oz.z);
                        b85 b85VarC = de0.c(t.n0, false);
                        int iHashCode = Long.hashCode(b33Var.U);
                        sb6 sb6VarM = b33Var.m();
                        ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
                        ff1.l.getClass();
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(p74.W0);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, t.O0, b85VarC);
                        nl8.B(b33Var, t.N0, sb6VarM);
                        nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var);
                        nl8.B(b33Var, t.M0, ll5VarB);
                        if (str5 != null) {
                            b33Var.b0(2126052731);
                            z = true;
                            vm9.a(str, str5, (((f - (p81Var4 != null ? 4.0f : 0.0f)) + 0.0f) - ((((d72) v62.E(new d72((0.05f * f) + 0.0f), new d72(1.5f), new d72(3.5f))).X * 2.0f) + 0.0f)) + 0.0f, null, null, new p81(j), b33Var, ((i8 << 12) & 458752) | i7, 24);
                            b33Var.q(false);
                        } else {
                            z = true;
                            b33Var.b0(2126233058);
                            z69.b(str7, null, a19.c(j), 0L, null, 0L, null, 0L, 0, false, 1, 0, new b89(0L, hk8.m(4294967296L, (0.42f * f) / fW0), ax2.l0, null, 0L, null, 3, hk8.m(4294967296L, (0.5f * f) / fW0), null, 16613369), b33Var, 0, 24576, 114682);
                            b33Var = b33Var;
                            b33Var.q(false);
                        }
                        b33Var.q(z);
                        p81Var3 = p81Var4;
                        ll5Var3 = ll5Var4;
                        str3 = str8;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: b19
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                sp8.b(str, j, f, ll5Var3, p81Var3, str3, (lf1) obj, o42.t0(i | 1), i2);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i3 |= 196608;
                if (b33Var.S(i3 & 1, (74899 & i3) == 74898)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            p81Var2 = p81Var;
            i5 = i2 & 32;
            if (i5 == 0) {
            }
            if (b33Var.S(i3 & 1, (74899 & i3) == 74898)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        p81Var2 = p81Var;
        i5 = i2 & 32;
        if (i5 == 0) {
        }
        if (b33Var.S(i3 & 1, (74899 & i3) == 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void c(final ArrayList arrayList, final Map map, lf1 lf1Var, final int i) {
        zb7 zb7VarU;
        v13 v13Var;
        long j;
        map.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-808089688);
        int i2 = (b33Var.g(arrayList) ? 4 : 2) | i | (b33Var.g(map) ? 32 : 16);
        final byte b = 1;
        final byte b2 = 0;
        if (!b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            b33Var.V();
        } else {
            if (arrayList.isEmpty()) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    v13Var = new v13(arrayList, map, i, b2) { // from class: c19
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ ArrayList Y;
                        public final /* synthetic */ Map Z;

                        {
                            this.X = b2;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            byte b3 = this.X;
                            dj9 dj9Var = dj9.a;
                            Map map2 = this.Z;
                            ArrayList arrayList2 = this.Y;
                            lf1 lf1Var2 = (lf1) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    sp8.c(arrayList2, map2, lf1Var2, o42.t0(1));
                                    break;
                                default:
                                    sp8.c(arrayList2, map2, lf1Var2, o42.t0(1));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(il5Var, 0.0f, 0.0f, 6.0f, 0.0f, 11);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            b33Var.b0(1843208500);
            int i3 = 0;
            for (Object obj : i81.m1(arrayList, 6)) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    r55.l0();
                    throw null;
                }
                String str = (String) obj;
                ll5 ll5VarB2 = rr5.B(l68.m(rr5.j0(il5Var, i3 == 0 ? 0.0f : 3.0f, 0.0f, 0.0f, 0.0f, 14), 8.0f), hk7.a);
                p81 p81Var = (p81) map.get(str);
                if (p81Var == null) {
                    b33Var.b0(565714851);
                    j = ((k76) b33Var.k(i89.a)).g;
                    b33Var.q(false);
                } else {
                    b33Var.b0(565714107);
                    b33Var.q(false);
                    j = p81Var.a;
                }
                de0.a(bi1.h(ll5VarB2, j, oz.z), b33Var, 0);
                i3 = i4;
            }
            b33Var.q(false);
            b33Var.q(true);
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            v13Var = new v13(arrayList, map, i, b) { // from class: c19
                public final /* synthetic */ byte X;
                public final /* synthetic */ ArrayList Y;
                public final /* synthetic */ Map Z;

                {
                    this.X = b;
                }

                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj22) {
                    byte b3 = this.X;
                    dj9 dj9Var = dj9.a;
                    Map map2 = this.Z;
                    ArrayList arrayList2 = this.Y;
                    lf1 lf1Var2 = (lf1) obj2;
                    ((Integer) obj22).getClass();
                    switch (b3) {
                        case 0:
                            sp8.c(arrayList2, map2, lf1Var2, o42.t0(1));
                            break;
                        default:
                            sp8.c(arrayList2, map2, lf1Var2, o42.t0(1));
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static final void d(s09 s09Var, float f, lf1 lf1Var, int i) {
        float f2;
        boolean z;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(14884899);
        int i2 = i | (b33Var.i(s09Var) ? 4 : 2) | 48;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            List listA = s09Var.a();
            boolean z2 = (i2 & 14) == 4 || b33Var.g(s09Var);
            Object objP = b33Var.P();
            if (z2 || objP == kf1.a) {
                objP = a19.b(s09Var);
                b33Var.k0(objP);
            }
            Map map = (Map) objP;
            List listM1 = i81.m1(listA, 4);
            long j = ((k76) b33Var.k(i89.a)).b;
            int size = listM1.size() - 1;
            if (size < 0) {
                size = 0;
            }
            float f3 = (size * 21.08f) + 0.0f + 34.0f + 0.0f + (listA.size() > 4 ? 21.08f : 0.0f) + 0.0f;
            il5 il5Var = il5.b;
            ll5 ll5VarN = l68.n(il5Var, f3, 34.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarN);
            ff1.l.getClass();
            b33Var.e0();
            float f4 = 0.0f;
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, b85VarC);
            nl8.B(b33Var, ne1Var3, sb6VarM);
            fo0.t(iHashCode, b33Var, ne1Var2, b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB);
            b33Var.b0(542619336);
            int i3 = 0;
            for (Object obj : listM1) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    r55.l0();
                    throw null;
                }
                h19 h19Var = (h19) obj;
                String str = h19Var.b;
                p81 p81Var = (p81) map.get(h19Var.a);
                b(str, p81Var != null ? p81Var.a : a19.a(i3), 34.0f, sg0.c0(il5Var, (i3 * 21.08f) + f4, f4, 2), new p81(j), h19Var.e, b33Var, 384, 0);
                j = j;
                il5Var = il5Var;
                do3Var = do3Var;
                ne1Var = ne1Var;
                ne1Var2 = ne1Var2;
                ne1Var3 = ne1Var3;
                i3 = i4;
                map = map;
                f4 = 0.0f;
            }
            ne1 ne1Var5 = ne1Var;
            ne1 ne1Var6 = ne1Var2;
            ne1 ne1Var7 = ne1Var3;
            il5 il5Var2 = il5Var;
            do3 do3Var2 = do3Var;
            long j2 = j;
            b33Var.q(false);
            if (listA.size() > 4) {
                b33Var.b0(-358461570);
                ll5 ll5VarM = l68.m(sg0.c0(il5Var2, (21.08f * listM1.size()) + 0.0f, 0.0f, 2), 34.0f);
                fk7 fk7Var = hk7.a;
                ll5 ll5VarB2 = rr5.B(rr5.f0(bi1.h(ll5VarM, j2, fk7Var), 2.0f), fk7Var);
                rb2 rb2Var = i89.a;
                ll5 ll5VarH = bi1.h(ll5VarB2, ((k76) b33Var.k(rb2Var)).k, oz.z);
                b85 b85VarC2 = de0.c(t.n0, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarH);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var2);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, b85VarC2);
                nl8.B(b33Var, ne1Var7, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var6, b33Var);
                nl8.B(b33Var, ne1Var5, ll5VarB3);
                f2 = 34.0f;
                z69.b(u06.k(listA.size() - 4, "+"), null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).j, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 24576, 114682);
                b33Var = b33Var;
                z = true;
                b33Var.q(true);
                b33Var.q(false);
            } else {
                f2 = 34.0f;
                z = true;
                b33Var.b0(-358055067);
                b33Var.q(false);
            }
            b33Var.q(z);
        } else {
            b33Var.V();
            f2 = f;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xc0(s09Var, f2, i, (byte) 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(final String str, final f13 f13Var, final f13 f13Var2, ll5 ll5Var, f13 f13Var3, f13 f13Var4, boolean z, boolean z2, v13 v13Var, x13 x13Var, lf1 lf1Var, final int i, final int i2, final int i3) {
        int i4;
        f13 f13Var5;
        f13 f13Var6;
        int i5;
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        b33 b33Var;
        final ll5 ll5Var2;
        final v13 v13Var2;
        final x13 x13Var2;
        final f13 f13Var7;
        final f13 f13Var8;
        final boolean z4;
        final boolean z5;
        zb7 zb7VarU;
        f13 f13Var9;
        x13 x13Var3;
        v13 v13Var3;
        ll5 ll5Var3;
        boolean z6;
        int i10;
        boolean z7;
        boolean z8;
        hl3 hl3Var;
        String str2;
        f13 f13Var10;
        boolean z9;
        v13 v13Var4;
        gl7 gl7Var;
        f13 f13Var11;
        f13 f13Var12;
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-140800123);
        if ((i & 48) == 0) {
            i4 = (b33Var2.g(str) ? 32 : 16) | i;
        } else {
            i4 = i;
        }
        if ((i & 384) == 0) {
            i4 |= b33Var2.i(f13Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= b33Var2.i(f13Var2) ? 2048 : 1024;
        }
        int i11 = i4 | 24576;
        if ((196608 & i) == 0) {
            if ((i3 & 16) == 0) {
                f13Var5 = f13Var3;
                int i12 = b33Var2.i(f13Var5) ? 131072 : 65536;
                i11 |= i12;
            } else {
                f13Var5 = f13Var3;
            }
            i11 |= i12;
        } else {
            f13Var5 = f13Var3;
        }
        int i13 = i3 & 32;
        if (i13 != 0) {
            i5 = i11 | 1572864;
            f13Var6 = f13Var4;
        } else {
            f13Var6 = f13Var4;
            i5 = i11 | (b33Var2.i(f13Var6) ? 1048576 : 524288);
        }
        int i14 = i3 & 64;
        if (i14 != 0) {
            i5 |= 12582912;
        } else {
            if ((12582912 & i) == 0) {
                z3 = z;
                i5 |= b33Var2.h(z3) ? 8388608 : 4194304;
            }
            i6 = 100663296 | i5;
            i7 = i3 & 256;
            if (i7 != 0) {
                if ((805306368 & i) == 0) {
                    i6 |= b33Var2.i(v13Var) ? 536870912 : 268435456;
                }
                i8 = i3 & 512;
                if (i8 != 0) {
                    i9 = 6;
                } else if ((i2 & 6) == 0) {
                    i9 = i2 | (b33Var2.i(x13Var) ? 4 : 2);
                } else {
                    i9 = i2;
                }
                if (b33Var2.S(i6 & 1, ((i6 & 306783379) == 306783378 && (i9 & 3) == 2) ? false : true)) {
                    b33Var2.X();
                    int i15 = i & 1;
                    il5 il5Var = il5.b;
                    Object obj = kf1.a;
                    f13 f13Var13 = null;
                    if (i15 == 0 || b33Var2.B()) {
                        if ((i3 & 16) != 0) {
                            zt5 zt5Var = (zt5) b33Var2.k(cu5.a);
                            if (zt5Var == null) {
                                b33Var2.b0(1606769373);
                                b33Var2.q(false);
                                f13Var9 = null;
                            } else {
                                b33Var2.b0(1606769374);
                                boolean zI = b33Var2.i(zt5Var);
                                Object objP = b33Var2.P();
                                if (zI || objP == obj) {
                                    objP = new yq(zt5Var, (byte) 16);
                                    b33Var2.k0(objP);
                                }
                                f13Var9 = (f13) objP;
                                b33Var2.q(false);
                            }
                            i6 &= -458753;
                        } else {
                            f13Var9 = f13Var5;
                        }
                        if (i13 != 0) {
                            Object objP2 = b33Var2.P();
                            if (objP2 == obj) {
                                objP2 = new f79((byte) 8);
                                b33Var2.k0(objP2);
                            }
                            f13Var6 = (f13) objP2;
                        }
                        if (i14 != 0) {
                            z3 = false;
                        }
                        v13 v13Var5 = i7 != 0 ? null : v13Var;
                        if (i8 != 0) {
                            v13Var3 = v13Var5;
                            ll5Var3 = il5Var;
                            x13Var3 = mj7.g;
                        } else {
                            x13Var3 = x13Var;
                            v13Var3 = v13Var5;
                            ll5Var3 = il5Var;
                        }
                        z6 = z3;
                        i10 = i6;
                        z7 = true;
                    } else {
                        b33Var2.V();
                        if ((i3 & 16) != 0) {
                            i6 &= -458753;
                        }
                        ll5Var3 = ll5Var;
                        z7 = z2;
                        x13Var3 = x13Var;
                        f13Var9 = f13Var5;
                        z6 = z3;
                        i10 = i6;
                        v13Var3 = v13Var;
                    }
                    b33Var2.r();
                    k76 k76Var = (k76) b33Var2.k(i89.a);
                    final boolean z10 = ((ez4) b33Var2.k(i89.c)).a;
                    final boolean z11 = z7;
                    final long j = k76Var.a;
                    z83 z83Var = (z83) b33Var2.k(jg1.m);
                    nb0 nb0Var = t.j0;
                    v13 v13Var6 = v13Var3;
                    pe0 pe0Var = pe0.a;
                    x13 x13Var4 = x13Var3;
                    f13 f13Var14 = f13Var6;
                    ll5 ll5VarF = l68.f(pe0Var.a(ll5Var3, nb0Var), 1.0f);
                    ll5 ll5Var4 = ll5Var3;
                    boolean zH = b33Var2.h(z10) | ((i10 & 7168) == 2048) | b33Var2.f(j);
                    Object objP3 = b33Var2.P();
                    if (zH || objP3 == obj) {
                        objP3 = new h13() { // from class: fc9
                            @Override // defpackage.h13
                            public final Object b(Object obj2) {
                                n92 n92Var = (n92) obj2;
                                n92Var.getClass();
                                boolean z12 = z10;
                                float fFloatValue = (z12 || !z11) ? ((Number) f13Var2.a()).floatValue() : 1.0f;
                                dj9 dj9Var = dj9.a;
                                if (fFloatValue <= 0.0f) {
                                    return dj9Var;
                                }
                                long j2 = j;
                                if (z12) {
                                    n92.T0(n92Var, n69.G(new g76[]{new g76(Float.valueOf(0.0f), new p81(p81.c(j2, 0.86f * fFloatValue))), new g76(Float.valueOf(0.65f), new p81(p81.c(j2, fFloatValue * 0.58f))), new g76(Float.valueOf(1.0f), new p81(p81.c(j2, 0.0f)))}, 0.0f, 0.0f, 14), 0L, 0L, 0.0f, null, 0, 126);
                                    return dj9Var;
                                }
                                n92.I0(n92Var, p81.c(j2, fFloatValue), 0L, 0L, 0.0f, null, 0, 126);
                                return dj9Var;
                            }
                        };
                        z8 = z11;
                        b33Var2.k0(objP3);
                    } else {
                        z8 = z11;
                    }
                    ll5 ll5VarH = l68.h(bi1.O(y06.K(ll5VarF, (h13) objP3), bi1.m), 64.0f);
                    b85 b85VarC = de0.c(nb0Var, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    ll5 ll5VarB = bi1.B(b33Var2, ll5VarH);
                    ff1.l.getClass();
                    b33Var2.e0();
                    boolean z12 = b33Var2.T;
                    f13 f13Var15 = p74.W0;
                    if (z12) {
                        b33Var2.l(f13Var15);
                    } else {
                        b33Var2.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var2, ne1Var, b85VarC);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var2, ne1Var2, sb6VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var2, ne1Var3, numValueOf);
                    nl8.y(b33Var2);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var2, ne1Var4, ll5VarB);
                    ll5 ll5VarF2 = l68.f(il5Var, 1.0f);
                    nb0 nb0Var2 = t.n0;
                    int i16 = i10;
                    ll5 ll5VarH0 = rr5.h0(pe0Var.a(ll5VarF2, nb0Var2), 4.0f, 0.0f, 2);
                    el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH0);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(f13Var15);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var, el7VarA);
                    nl8.B(b33Var2, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var4, ll5VarB2);
                    Object objP4 = b33Var2.P();
                    if (objP4 == obj) {
                        objP4 = fo0.h(b33Var2);
                    }
                    aq5 aq5Var = (aq5) objP4;
                    ll5 ll5VarB3 = rr5.B(t32.B(l68.m(il5Var, 48.0f), aq5Var, b33Var2, 54, 2), hk7.a);
                    xi7 xi7VarA = li7.a(false, 24.0f, k76Var.e, null, 248);
                    if (f13Var9 == null) {
                        b33Var2.b0(1970474742);
                    } else {
                        b33Var2.b0(1970474743);
                        boolean zI2 = b33Var2.i(z83Var) | b33Var2.g(f13Var9);
                        Object objP5 = b33Var2.P();
                        if (zI2 || objP5 == obj) {
                            objP5 = new sc0(z83Var, f13Var9, (byte) 5);
                            b33Var2.k0(objP5);
                        }
                        f13Var13 = (f13) objP5;
                    }
                    b33Var2.q(false);
                    f13 f13Var16 = f13Var9;
                    ll5 ll5VarA0 = eh9.a0(ll5VarB3, aq5Var, xi7VarA, false, null, null, f13Var13, f13Var, 444);
                    b85 b85VarC2 = de0.c(nb0Var2, false);
                    int iHashCode3 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM3 = b33Var2.m();
                    ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarA0);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(f13Var15);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var, b85VarC2);
                    nl8.B(b33Var2, ne1Var2, sb6VarM3);
                    fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
                    nl8.B(b33Var2, ne1Var4, ll5VarB4);
                    if (z6) {
                        hl3Var = tq1.e;
                        e86 e86Var = di3.a;
                        str2 = "close";
                    } else {
                        hl3Var = tq1.c;
                        e86 e86Var2 = di3.a;
                        str2 = "back";
                    }
                    fi3.a(wl1.f(hl3Var, str2), un9.i(z6 ? R.string.spec_close : R.string.spec_back, b33Var2), l68.m(il5Var, 24.0f), k76Var.e, b33Var2, 384, 0);
                    b33Var = b33Var2;
                    fo0.w(b33Var, true, il5Var, 4.0f, b33Var);
                    gl7 gl7Var2 = gl7.a;
                    ll5 ll5VarA = gl7Var2.a(il5Var, 1.0f, true);
                    boolean z13 = (i16 & 3670016) == 1048576;
                    Object objP6 = b33Var.P();
                    if (z13 || objP6 == obj) {
                        f13Var10 = f13Var14;
                        z9 = true;
                        objP6 = new ec9(f13Var10, 1 == true ? 1 : 0);
                        b33Var.k0(objP6);
                    } else {
                        f13Var10 = f13Var14;
                        z9 = true;
                    }
                    ll5 ll5VarC = yd5.C(ll5VarA, (h13) objP6);
                    b85 b85VarC3 = de0.c(t.m0, false);
                    int iHashCode4 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM4 = b33Var.m();
                    ll5 ll5VarB5 = bi1.B(b33Var, ll5VarC);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(f13Var15);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, b85VarC3);
                    nl8.B(b33Var, ne1Var2, sb6VarM4);
                    fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB5);
                    if (v13Var6 != null) {
                        b33Var.b0(1933903374);
                        v13Var6.l(b33Var, Integer.valueOf((i16 >> 27) & 14));
                        b33Var.q(false);
                        v13Var4 = v13Var6;
                        gl7Var = gl7Var2;
                        f13Var11 = f13Var10;
                        f13Var12 = f13Var16;
                    } else {
                        if (str != null) {
                            b33Var.b0(1934004837);
                            f13Var12 = f13Var16;
                            v13Var4 = v13Var6;
                            gl7Var = gl7Var2;
                            f13Var11 = f13Var10;
                            z69.b(str, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).b, b33Var, (i16 >> 3) & 14, 24960, 110586);
                            b33Var = b33Var;
                            b33Var.q(false);
                        } else {
                            v13Var4 = v13Var6;
                            gl7Var = gl7Var2;
                            f13Var11 = f13Var10;
                            f13Var12 = f13Var16;
                            b33Var.b0(1934113988);
                            b33Var.q(false);
                        }
                        z9 = true;
                    }
                    b33Var.q(z9);
                    x13Var4.d(gl7Var, b33Var, Integer.valueOf(6 | ((i9 << 3) & 112)));
                    b33Var.q(z9);
                    b33Var.q(z9);
                    x13Var2 = x13Var4;
                    f13Var8 = f13Var11;
                    f13Var7 = f13Var12;
                    z4 = z6;
                    z5 = z8;
                    v13Var2 = v13Var4;
                    ll5Var2 = ll5Var4;
                } else {
                    b33Var = b33Var2;
                    b33Var.V();
                    ll5Var2 = ll5Var;
                    v13Var2 = v13Var;
                    x13Var2 = x13Var;
                    f13Var7 = f13Var5;
                    f13Var8 = f13Var6;
                    z4 = z3;
                    z5 = z2;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13() { // from class: gc9
                        @Override // defpackage.v13
                        public final Object l(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            int iT0 = o42.t0(i | 1);
                            int iT02 = o42.t0(i2);
                            sp8.e(str, f13Var, f13Var2, ll5Var2, f13Var7, f13Var8, z4, z5, v13Var2, x13Var2, (lf1) obj2, iT0, iT02, i3);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i6 = 905969664 | i5;
            i8 = i3 & 512;
            if (i8 != 0) {
            }
            if (b33Var2.S(i6 & 1, ((i6 & 306783379) == 306783378 && (i9 & 3) == 2) ? false : true)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        z3 = z;
        i6 = 100663296 | i5;
        i7 = i3 & 256;
        if (i7 != 0) {
        }
        i8 = i3 & 512;
        if (i8 != 0) {
        }
        if (b33Var2.S(i6 & 1, ((i6 & 306783379) == 306783378 && (i9 & 3) == 2) ? false : true)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    public static final void f(String str, f13 f13Var, f13 f13Var2, q64 q64Var, lf1 lf1Var, int i) {
        b33 b33Var;
        str.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1720800900);
        int i2 = i | (b33Var2.g(str) ? 32 : 16) | (b33Var2.i(f13Var) ? 256 : 128) | (b33Var2.i(f13Var2) ? 2048 : 1024) | (b33Var2.g(q64Var) ? 16384 : 8192);
        if (b33Var2.S(i2 & 1, (i2 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            r02 r02Var = (r02) b33Var2.k(jg1.i);
            boolean z = ((ez4) b33Var2.k(i89.c)).a;
            long j = k76Var.a;
            float fD0 = r02Var.D0(64.0f);
            nb0 nb0Var = t.j0;
            pe0 pe0Var = pe0.a;
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(pe0Var.a(il5Var, nb0Var), 1.0f);
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarF);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            if (z) {
                b33Var2.b0(-457760775);
                st3.d(w43.a.a(q64Var), rw.Y(552917251, new xc0(f13Var2, fD0), b33Var2), b33Var2, 48);
                b33Var2.q(false);
            } else {
                b33Var2.b0(-457434500);
                de0.a(bi1.h(pe0Var.b(), j, oz.z), b33Var2, 0);
                b33Var2.q(false);
            }
            ll5 ll5VarJ0 = rr5.j0(l68.h(bi1.O(l68.f(il5Var, 1.0f), bi1.m), 64.0f), 16.0f, 0.0f, 16.0f, 0.0f, 10);
            b85 b85VarC2 = de0.c(t.m0, false);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarJ0);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, b85VarC2);
            nl8.B(b33Var2, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB2);
            b89 b89Var = ((dh9) b33Var2.k(i89.b)).b;
            long j2 = k76Var.e;
            boolean z3 = (i2 & 896) == 256;
            Object objP = b33Var2.P();
            if (z3 || objP == kf1.a) {
                objP = new ec9(f13Var, (byte) 2);
                b33Var2.k0(objP);
            }
            z69.b(str, yd5.C(il5Var, (h13) objP), j2, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var2, (i2 >> 3) & 14, 24960, 110584);
            b33Var = b33Var2;
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq6((byte) 21, i, (Object) str, (Object) f13Var, (Object) f13Var2, (Object) q64Var);
        }
    }

    public static final void g(s09 s09Var, ll5 ll5Var, float f, lf1 lf1Var, int i) {
        float f2;
        s09Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(790191832);
        int i2 = (b33Var.i(s09Var) ? 4 : 2) | i | 384;
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            final List listA = s09Var.a();
            int i3 = i2 & 14;
            boolean z = i3 == 4 || b33Var.g(s09Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = a19.b(s09Var);
                b33Var.k0(objP);
            }
            Map map = (Map) objP;
            boolean z2 = i3 == 4 || b33Var.g(s09Var);
            Object objP2 = b33Var.P();
            Object obj = objP2;
            if (z2 || objP2 == zh0Var) {
                ArrayList arrayList = new ArrayList();
                int i4 = 0;
                for (Object obj2 : listA) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        r55.l0();
                        throw null;
                    }
                    String strC = rw.C(((h19) obj2).e);
                    g76 g76Var = strC != null ? new g76(Integer.valueOf(i4), strC) : null;
                    if (g76Var != null) {
                        arrayList.add(g76Var);
                    }
                    i4 = i5;
                }
                b33Var.k0(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            final l79 l79VarH = qp8.h(12, 6, 0, b33Var);
            final long j = k76Var.c;
            final long jC = p81.c(k76Var.e, 0.28f);
            final long j2 = k76Var.e;
            ll5 ll5VarH = bi1.h(rr5.B(ll5Var, hk7.b(24.0f)), j, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            pe0 pe0Var = pe0.a;
            ll5 ll5VarB2 = pe0Var.b();
            final Map map2 = map;
            boolean zI = b33Var.i(listA) | b33Var.f(jC) | b33Var.f(j) | b33Var.f(j2) | b33Var.i(map2) | b33Var.g(l79VarH);
            Object objP3 = b33Var.P();
            if (zI || objP3 == zh0Var) {
                h13 h13Var = new h13() { // from class: d19
                    @Override // defpackage.h13
                    public final Object b(Object obj3) {
                        List list2;
                        float f3;
                        long j3;
                        float f4;
                        int i6;
                        float f5;
                        char c;
                        int i7;
                        long j4;
                        String upperCase;
                        n92 n92Var = (n92) obj3;
                        n92Var.getClass();
                        float fB = f68.b(n92Var.b());
                        List list3 = listA;
                        int size = list3.size();
                        kn1 kn1VarJ = sp8.j(Float.intBitsToFloat((int) (n92Var.b() >> 32)), Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)), size);
                        long j5 = kn1VarJ.a;
                        float f6 = kn1VarJ.c;
                        float f7 = kn1VarJ.b;
                        List list4 = kn1VarJ.d;
                        float f8 = fB * 0.012f;
                        long j6 = jC;
                        if (size <= 1) {
                            f5 = fB;
                            f4 = f8;
                            long jFloatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j5 >> 32)) + f7) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j5 & 4294967295L))) & 4294967295L);
                            i7 = 0;
                            list2 = list4;
                            n92.b1(n92Var, j6, ((dy5) list4.get(0)).a, j5, f4, 1, null, 480);
                            float f9 = f4 * 2.5f;
                            i6 = 1;
                            c = ' ';
                            n92.b1(n92Var, j6, j5, jFloatToRawIntBits, f4, 1, new tj(new DashPathEffect(new float[]{f9, f9}, 0.0f)), 448);
                            j3 = j5;
                            n92.X0(n92Var, j6, f6, jFloatToRawIntBits, 0.0f, new bq8(f4, 0.0f, 0, 0, new tj(new DashPathEffect(new float[]{f9, f9}, 0.0f)), 14), 0, 104);
                            f3 = f6;
                        } else {
                            list2 = list4;
                            f3 = f6;
                            j3 = j5;
                            f4 = f8;
                            i6 = 1;
                            f5 = fB;
                            c = ' ';
                            i7 = 0;
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                long j7 = j3;
                                n92.b1(n92Var, j6, ((dy5) it.next()).a, j7, f4, 1, null, 480);
                                j3 = j7;
                            }
                        }
                        long j8 = j3;
                        long j9 = j;
                        n92.X0(n92Var, j9, f5 * 0.04f, j8, 0.0f, null, 0, 120);
                        long j10 = j9;
                        n92.X0(n92Var, j2, f5 * 0.028f, j8, 0.0f, null, 0, 120);
                        float f10 = f3 * 0.95f;
                        int i8 = i7;
                        for (Object obj4 : i81.m1(list3, Math.max(i6, size))) {
                            int i9 = i8 + 1;
                            if (i8 < 0) {
                                r55.l0();
                                throw null;
                            }
                            h19 h19Var = (h19) obj4;
                            List list5 = list2;
                            dy5 dy5Var = (dy5) i81.M0(i8, list5);
                            if (dy5Var != null) {
                                long j11 = dy5Var.a;
                                p81 p81Var = (p81) map2.get(h19Var.a);
                                long jA = p81Var != null ? p81Var.a : a19.a(i8);
                                list2 = list5;
                                long j12 = j10;
                                n92.X0(n92Var, j12, (f4 * 1.5f) + f3, j11, 0.0f, null, 0, 120);
                                j4 = j12;
                                n92.X0(n92Var, jA, f3, j11, 0.0f, null, 0, 120);
                                String str = h19Var.b;
                                str.getClass();
                                String string = rp8.D0(str).toString();
                                int iCharCount = i7;
                                while (true) {
                                    if (iCharCount >= string.length()) {
                                        upperCase = "?";
                                        break;
                                    }
                                    int iCodePointAt = string.codePointAt(iCharCount);
                                    if (Character.isLetterOrDigit(iCodePointAt)) {
                                        char[] chars = Character.toChars(iCodePointAt);
                                        chars.getClass();
                                        String str2 = new String(chars);
                                        Locale locale = Locale.ROOT;
                                        locale.getClass();
                                        upperCase = str2.toUpperCase(locale);
                                        upperCase.getClass();
                                        break;
                                    }
                                    iCharCount += Character.charCount(iCodePointAt);
                                }
                                c79 c79VarA = l79.a(l79VarH, upperCase, new b89(a19.c(jA), hk8.m(4294967296L, f10 / (n92Var.w0() * n92Var.a())), ax2.l0, null, 0L, null, 0, 0L, null, 16777208), 0L, 1020);
                                long j13 = c79VarA.c;
                                aq8.d(n92Var, c79VarA, 0L, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)) - (((int) (j13 & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 >> c)) - (((int) (j13 >> c)) / 2.0f)) << c), 250);
                            } else {
                                list2 = list5;
                                j4 = j10;
                            }
                            i8 = i9;
                            j10 = j4;
                        }
                        return dj9.a;
                    }
                };
                map2 = map2;
                b33Var.k0(h13Var);
                objP3 = h13Var;
            }
            l80.a(ll5VarB2, (h13) objP3, b33Var, 0);
            if (list.isEmpty()) {
                b33Var.b0(1240252388);
                b33Var.q(false);
            } else {
                b33Var.b0(1239770927);
                st3.c(pe0Var.b(), null, rw.Y(481619727, new z38((Object) listA, (Object) list, (Object) map2, (byte) 6), b33Var), b33Var, 3072, 6);
                b33Var.q(false);
            }
            b33Var.q(true);
            f2 = 24.0f;
        } else {
            b33Var.V();
            f2 = f;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cf2(s09Var, ll5Var, f2, i);
        }
    }

    public static void h(StringBuilder sb, Object obj, h13 h13Var) {
        if (h13Var != null) {
            sb.append((CharSequence) h13Var.b(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static final tx7 i(tx7 tx7Var, ww6 ww6Var) {
        tx7Var.getClass();
        ww6Var.getClass();
        if (!tt3.o0(tx7Var.e(), wx7.i)) {
            return tx7Var.h() ? i(tx7Var.j(0), ww6Var) : tx7Var;
        }
        y76.A(tx7Var);
        return tx7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.List] */
    public static final kn1 j(float f, float f2, int i) {
        ArrayList arrayListY;
        float fMin = Math.min(f, f2);
        char c = ' ';
        long j = 4294967295L;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f / 2.0f) << 32) | (Float.floatToRawIntBits(f2 / 2.0f) & 4294967295L);
        int i2 = 2;
        float f3 = (i <= 2 ? 0.16f : i <= 4 ? 0.135f : i <= 6 ? 0.115f : 0.095f) * fMin;
        float f4 = fMin * (i <= 2 ? 0.28f : 0.33f);
        if (i <= 1) {
            arrayListY = r55.Y(new dy5((Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) - f4) << 32)));
        } else {
            ArrayList arrayList = new ArrayList(i);
            int i3 = 0;
            while (i3 < i) {
                double d = i == i2 ? i3 * 3.141592653589793d : ((i3 * 6.283185307179586d) / i) - 1.5707963267948966d;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> c));
                char c2 = c;
                double d2 = f4;
                long j2 = j;
                arrayList.add(new dy5((Float.floatToRawIntBits(fIntBitsToFloat + ((float) (Math.cos(d) * d2))) << c2) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits & j2)) + ((float) (Math.sin(d) * d2))) & j2)));
                i3++;
                c = c2;
                j = j2;
                i2 = 2;
            }
            arrayListY = arrayList;
        }
        return new kn1(f4, f3, jFloatToRawIntBits, arrayListY);
    }

    public static final hl3 o() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.VisibilityOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 6.5f);
        w86VarD.e(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
        w86VarD.e(0.0f, 0.51f, -0.1f, 1.0f, -0.24f, 1.46f);
        w86VarD.i(3.06f, 3.06f);
        w86VarD.e(1.39f, -1.23f, 2.49f, -2.77f, 3.18f, -4.53f);
        w86VarD.d(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        w86VarD.e(-1.27f, 0.0f, -2.49f, 0.2f, -3.64f, 0.57f);
        w86VarD.i(2.17f, 2.17f);
        w86VarD.e(0.47f, -0.14f, 0.96f, -0.24f, 1.47f, -0.24f);
        w86VarD.c();
        w86VarD.j(2.71f, 3.16f);
        w86VarD.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarD.i(1.97f, 1.97f);
        w86VarD.d(3.06f, 7.83f, 1.77f, 9.53f, 1.0f, 11.5f);
        w86VarD.d(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        w86VarD.e(1.52f, 0.0f, 2.97f, -0.3f, 4.31f, -0.82f);
        w86VarD.i(2.72f, 2.72f);
        w86VarD.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarD.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86VarD.h(4.13f, 3.16f);
        w86VarD.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        w86VarD.c();
        w86VarD.j(12.0f, 16.5f);
        w86VarD.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        w86VarD.e(0.0f, -0.77f, 0.18f, -1.5f, 0.49f, -2.14f);
        w86VarD.i(1.57f, 1.57f);
        w86VarD.e(-0.03f, 0.18f, -0.06f, 0.37f, -0.06f, 0.57f);
        w86VarD.e(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        w86VarD.e(0.2f, 0.0f, 0.38f, -0.03f, 0.57f, -0.07f);
        w86VarD.h(14.14f, 16.0f);
        w86VarD.e(-0.65f, 0.32f, -1.37f, 0.5f, -2.14f, 0.5f);
        w86VarD.c();
        w86VarD.j(14.97f, 11.17f);
        w86VarD.e(-0.15f, -1.4f, -1.25f, -2.49f, -2.64f, -2.64f);
        w86VarD.i(2.64f, 2.64f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final int p(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final float q(float f, float f2) {
        return v62.A((f - (0.3f * f2)) / (f2 * 0.62f), 0.0f, 1.0f);
    }

    public static final z46 r(x46 x46Var, lf1 lf1Var, int i) {
        x46Var.getClass();
        return rr5.j(0.0f, y(lf1Var) + 0.0f + 0.0f, 0.0f, x46Var.a(), 5);
    }

    public static final float s(float f, float f2) {
        return v62.A((f - (8.0f * f2)) / (f2 * 44.0f), 0.0f, 1.0f);
    }

    public static final q64 t(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        x43 x43Var = ((ez4) b33Var.k(i89.c)).c;
        long j = ((k76) b33Var.k(i89.a)).a;
        boolean zF = b33Var.f(j);
        Object objP = b33Var.P();
        if (zF || objP == kf1.a) {
            objP = new y5(j, (byte) 23);
            b33Var.k0(objP);
        }
        q64 q64VarJ0 = k75.j0((h13) objP, b33Var, 1);
        if (x43Var == x43.X || x43Var == x43.Y) {
            return q64VarJ0;
        }
        return null;
    }

    public static float u(k94 k94Var) {
        k94Var.getClass();
        if (k94Var.g() > 0) {
            return 100000.0f;
        }
        return k94Var.h();
    }

    public static float v(wb4 wb4Var) {
        wb4Var.getClass();
        if (wb4Var.h() > 0) {
            return 100000.0f;
        }
        return wb4Var.i();
    }

    public static final v1a w(u24 u24Var, tx7 tx7Var) {
        tx7Var.getClass();
        v62 v62VarE = tx7Var.e();
        if (v62VarE instanceof bo6) {
            return v1a.j0;
        }
        if (tt3.o0(v62VarE, cq8.j)) {
            return v1a.h0;
        }
        if (!tt3.o0(v62VarE, cq8.k)) {
            return v1a.Z;
        }
        tx7 tx7VarI = i(tx7Var.j(0), u24Var.b);
        v62 v62VarE2 = tx7VarI.e();
        if ((v62VarE2 instanceof rv6) || tt3.o0(v62VarE2, xx7.i)) {
            return v1a.i0;
        }
        throw e32.a(tx7VarI);
    }

    public static String x(int i) {
        return i == 1 ? "Clip" : i == 2 ? "Ellipsis" : i == 5 ? "MiddleEllipsis" : i == 3 ? "Visible" : i == 4 ? "StartEllipsis" : "Invalid";
    }

    public static final float y(lf1 lf1Var) {
        WeakHashMap weakHashMap = f0a.v;
        return sd0.y(lp8.c(lf1Var).f, lf1Var).d() + 64.0f + 0.0f;
    }

    public abstract Typeface k(Context context, qw2 qw2Var, Resources resources);

    public abstract Typeface l(Context context, cx2[] cx2VarArr);

    public Typeface m(Context context, List list) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public abstract Typeface n(Context context, Resources resources, int i, String str);
}
