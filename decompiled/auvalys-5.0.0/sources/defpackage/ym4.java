package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ym4 {
    public static final fk7 a = hk7.b(9.0f);

    public static final void a(int i, lf1 lf1Var, f13 f13Var, hl3 hl3Var, String str, String str2) {
        String str3;
        ne1 ne1Var;
        k76 k76Var;
        do3 do3Var;
        boolean z;
        il5 il5Var;
        do3 do3Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-456281885);
        int i2 = (b33Var.g(str) ? 4 : 2) | i | (b33Var.g(str2) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= b33Var.g(hl3Var) ? 256 : 128;
        }
        int i3 = i2 | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            String strI = un9.i(R.string.look_cancel, b33Var);
            il5 il5Var2 = il5.b;
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var2, 1.0f), 16.0f, 6.0f, 6.0f, 0.0f, 8);
            mb0 mb0Var = t.t0;
            us usVar = rw.c;
            el7 el7VarA = cl7.a(usVar, mb0Var, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var3 = p74.W0;
            if (z2) {
                b33Var.l(do3Var3);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var2 = t.O0;
            nl8.B(b33Var, ne1Var2, el7VarA);
            ne1 ne1Var3 = t.N0;
            nl8.B(b33Var, ne1Var3, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var4 = t.P0;
            nl8.B(b33Var, ne1Var4, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var5 = t.M0;
            nl8.B(b33Var, ne1Var5, ll5VarB);
            ll5 ll5VarB2 = rr5.B(l68.h(l68.o(il5Var2, 3.0f), 32.0f), hk7.b(2.0f));
            long j = k76Var2.h;
            bf3 bf3Var = oz.z;
            de0.a(bi1.h(ll5VarB2, j, bf3Var), b33Var, 0);
            d6.j(b33Var, l68.o(il5Var2, 10.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, e84Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var3);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var2, ka1VarA);
            nl8.B(b33Var, ne1Var3, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var4, b33Var);
            nl8.B(b33Var, ne1Var5, ll5VarB3);
            el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var, 48);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB4 = bi1.B(b33Var, il5Var2);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var3);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var2, el7VarA2);
            nl8.B(b33Var, ne1Var3, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var4, b33Var);
            nl8.B(b33Var, ne1Var5, ll5VarB4);
            if (hl3Var != null) {
                b33Var.b0(-252523130);
                int i4 = ((i3 >> 6) & 14) | 432;
                k76Var = k76Var2;
                str3 = strI;
                do3Var = do3Var3;
                il5Var = il5Var2;
                ne1Var = ne1Var2;
                z = true;
                fi3.a(hl3Var, null, l68.m(il5Var2, 13.0f), k76Var2.h, b33Var, i4, 0);
                d6.j(b33Var, l68.o(il5Var, 4.0f));
                b33Var.q(false);
            } else {
                str3 = strI;
                ne1Var = ne1Var2;
                k76Var = k76Var2;
                do3Var = do3Var3;
                z = true;
                il5Var = il5Var2;
                b33Var.b0(-252374175);
                b33Var.q(false);
            }
            rb2 rb2Var = i89.b;
            il5 il5Var3 = il5Var;
            boolean z3 = z;
            do3 do3Var4 = do3Var;
            String str4 = str3;
            ne1 ne1Var6 = ne1Var;
            z69.b(str, null, k76Var.h, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var.k(rb2Var)).j, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, i3 & 14, 24960, 110586);
            b33Var.q(z3);
            z69.b(lx0.c(str2), null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(rb2Var)).j, b33Var, 0, 24960, 110586);
            b33Var = b33Var;
            b33Var.q(z3);
            ll5 ll5VarM = l68.m(il5Var3, 40.0f);
            fk7 fk7Var = hk7.a;
            ll5 ll5VarB5 = rr5.B(ll5VarM, fk7Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var);
            }
            ll5 ll5VarY = eh9.Y(ll5VarB5, (aq5) objP, null, false, null, new zi7(0), f13Var, 12);
            boolean zG = b33Var.g(str4);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new k52(str4, (byte) 18);
                b33Var.k0(objP2);
            }
            ll5 ll5VarB6 = nw7.b(ll5VarY, false, (h13) objP2);
            nb0 nb0Var = t.n0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode4 = Long.hashCode(b33Var.U);
            sb6 sb6VarM4 = b33Var.m();
            ll5 ll5VarB7 = bi1.B(b33Var, ll5VarB6);
            b33Var.e0();
            if (b33Var.T) {
                do3Var2 = do3Var4;
                b33Var.l(do3Var2);
            } else {
                do3Var2 = do3Var4;
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var6, b85VarC);
            nl8.B(b33Var, ne1Var3, sb6VarM4);
            fo0.t(iHashCode4, b33Var, ne1Var4, b33Var);
            nl8.B(b33Var, ne1Var5, ll5VarB7);
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var3, 20.0f), fk7Var), p81.c(k76Var.f, 0.6f), bf3Var);
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode5 = Long.hashCode(b33Var.U);
            sb6 sb6VarM5 = b33Var.m();
            ll5 ll5VarB8 = bi1.B(b33Var, ll5VarH);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var2);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var6, b85VarC2);
            nl8.B(b33Var, ne1Var3, sb6VarM5);
            fo0.t(iHashCode5, b33Var, ne1Var4, b33Var);
            nl8.B(b33Var, ne1Var5, ll5VarB8);
            hl3 hl3Var2 = tq1.e;
            e86 e86Var = di3.a;
            fi3.a(wl1.f(hl3Var2, "close"), null, l68.m(il5Var3, 12.0f), k76Var.n ? -72057594037927936L : -4294967296L, b33Var, 432, 0);
            u06.w(b33Var, z3, z3, z3);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ri2((byte) 1, i, str, str2, hl3Var, f13Var);
        }
    }

    public static final void b(ix0 ix0Var, fx0 fx0Var, mx0 mx0Var, xk7 xk7Var, f13 f13Var, ll5 ll5Var, lf1 lf1Var, int i) {
        fx0 fx0Var2 = fx0Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(512027062);
        int i2 = (b33Var.g(ix0Var) ? 4 : 2) | i | (b33Var.g(fx0Var2) ? 32 : 16);
        if ((i & 24576) == 0) {
            i2 |= b33Var.i(f13Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var.g(ll5Var) ? 131072 : 65536;
        }
        if (b33Var.S(i2 & 1, (74899 & i2) != 74898)) {
            yp4 yp4Var = ix0Var.a;
            boolean z = ix0Var.b;
            fk7 fk7VarA = qf0.a(ix0Var);
            dh9 dh9Var = (dh9) b33Var.k(i89.b);
            boolean zG = b33Var.g(dh9Var);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (zG || objP == obj) {
                objP = b89.a(dh9Var.d, 0L, hk8.h(16), ax2.i0, null, null, null, 0L, null, 0, hk8.h(21), null, 0, 16646137);
                b33Var.k0(objP);
            }
            b89 b89Var = (b89) objP;
            ll5 ll5VarG0 = rr5.g0(y06.L(ll5Var, new mm4(fk7VarA, fx0Var2.h, z ? fx0Var2.a : fx0Var2.d, z ? 0L : fx0Var2.g, mx0Var, yp4Var.a, fx0Var2.n)), 12.0f, 7.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            f13 f13Var2 = p74.W0;
            if (z2) {
                b33Var.l(f13Var2);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = th.j;
                b33Var.k0(objP2);
            }
            b85 b85Var = (b85) objP2;
            int i3 = i2;
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            il5 il5Var = il5.b;
            ll5 ll5VarB2 = bi1.B(b33Var, il5Var);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(f13Var2);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85Var);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            mr4 mr4Var = yp4Var.e;
            if (mr4Var == null) {
                b33Var.b0(-1997764326);
                b33Var.q(false);
                fx0Var2 = fx0Var;
            } else {
                b33Var.b0(-1997764325);
                int i4 = i3 << 3;
                int i5 = (i3 & 14) | 3072 | (i4 & 896) | 24576 | (i4 & 458752);
                fx0Var2 = fx0Var;
                p(ix0Var, mr4Var, fx0Var2, rr5.Z(il5Var, js5.K0), xk7Var, f13Var, b33Var, i5);
                b33Var.q(false);
            }
            z69.b(yp4Var.d, rr5.Z(il5Var, n69.h0), z ? fx0Var2.b : fx0Var2.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, 48, 0, 131064);
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new en(ix0Var, fx0Var2, mx0Var, xk7Var, f13Var, ll5Var, i);
        }
    }

    public static final void c(final String str, boolean z, lf1 lf1Var, final int i, final int i2) {
        final boolean z2;
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(945051574);
        int i4 = i | (b33Var.g(str) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            z2 = z;
        } else {
            z2 = z;
            i3 = i4 | (b33Var.h(z2) ? 32 : 16);
        }
        int i6 = i3;
        if (b33Var.S(i6 & 1, (i6 & 19) != 18)) {
            boolean z3 = i5 != 0 ? false : z2;
            ll5 ll5VarF0 = rr5.f0(l68.c, 32.0f);
            ka1 ka1VarA = ia1.a(rw.g, t.w0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            if (z3) {
                b33Var.b0(-776096551);
                r55.b(null, 36.0f, 0L, b33Var, 48, 5);
            } else {
                b33Var.b0(1710834722);
            }
            b33Var.q(false);
            if (str != null) {
                b33Var.b0(1710866497);
                if (z3) {
                    fo0.C(12.0f, -776094050, b33Var, b33Var, il5.b);
                } else {
                    b33Var.b0(1710917058);
                }
                b33Var.q(false);
                z69.b(str, null, ((k76) b33Var.k(i89.a)).f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, i6 & 14, 0, 130042);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                b33Var.b0(1711021218);
                b33Var.q(false);
            }
            b33Var.q(true);
            z2 = z3;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(i, i2, str, z2) { // from class: fm4
                public final /* synthetic */ String X;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ byte Z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.X = str;
                    this.Y = z2;
                    this.Z = i2;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    ym4.c(this.X, this.Y, (lf1) obj, iT0, this.Z);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x089d  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x09ac  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0a3f  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0ac8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0aca  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0afa  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0b26  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0b31  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0c38  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0c61  */
    /* JADX WARN: Type inference failed for: r18v5, types: [p08] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3, types: [v13] */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r35v25 */
    /* JADX WARN: Type inference failed for: r35v6 */
    /* JADX WARN: Type inference failed for: r35v7, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r35v9, types: [ek1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final bq bqVar, final boolean z, final List list, final kx0 kx0Var, final boolean z2, final long j, final boolean z3, String str, final String str2, final boolean z4, final Integer num, final f13 f13Var, final fw0 fw0Var, final h13 h13Var, final float f, final ll5 ll5Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        String str3;
        b33 b33Var;
        boolean z5;
        long jZ;
        String str4;
        Object c75Var;
        k76 k76Var;
        fx0 fx0Var;
        zh0 zh0Var;
        int i4;
        int i5;
        zq5 zq5Var;
        zt5 zt5Var;
        z83 z83Var;
        String str5;
        zq5 zq5Var2;
        byte b;
        b33 b33Var2;
        wb4 wb4Var;
        Integer num2;
        Object xk7Var;
        mx0 mx0Var;
        im1 im1Var;
        Context context;
        List list2;
        fx0 fx0Var2;
        mx0 mx0Var2;
        b33 b33Var3;
        b33 b33Var4;
        boolean z6;
        fw0 fw0Var2;
        Context context2;
        im1 im1Var2;
        String str6;
        ?? r21;
        int i6;
        int i7;
        boolean zI;
        Object objP;
        int i8;
        boolean z7;
        zh0 zh0Var2;
        int i9;
        qf1 qf1Var;
        ix0 ix0Var;
        Context context3;
        b33 b33Var5;
        im1 im1Var3;
        Number numberValueOf;
        boolean zG;
        long j2;
        ?? ValueOf;
        zq5 zq5Var3;
        Object obj;
        mx0 mx0Var3;
        zq5 zq5Var4;
        Context context4;
        im1 im1Var4;
        qf1 qf1Var2;
        zq5 zq5Var5;
        boolean z8;
        b33 b33Var6;
        yp4 yp4Var;
        qf1 qf1Var3;
        zq5 zq5Var6;
        byte b2;
        int i10;
        im1 im1Var5;
        Context context5;
        boolean z9;
        yp4 yp4Var2;
        qf1 qf1Var4;
        int i11;
        b33 b33Var7;
        gp4 gp4Var;
        bq bqVar2;
        boolean z10;
        boolean zI2;
        Object objP2;
        qf1 qf1Var5;
        byte b3;
        zq5 zq5Var7;
        zq5 zq5Var8;
        im1 im1Var6;
        Context context6;
        Object objP3;
        b33 b33Var8;
        String str7;
        byte b4;
        Object next;
        f13 f13Var2;
        boolean z11;
        f13 f13Var3;
        kb8 kb8Var;
        xu2 xu2Var;
        qf1 qf1Var6;
        boolean zG2;
        ek1 ek1Var;
        Object obj2;
        boolean zI3;
        Object objP4;
        bqVar.getClass();
        list.getClass();
        f13Var.getClass();
        fw0Var.getClass();
        h13Var.getClass();
        b33 b33Var9 = (b33) lf1Var;
        b33Var9.c0(1884316516);
        int i12 = (i & 6) == 0 ? i | ((i & 8) == 0 ? b33Var9.g(bqVar) : b33Var9.i(bqVar) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i12 |= b33Var9.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i12 |= (i & 512) == 0 ? b33Var9.g(list) : b33Var9.i(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i12 |= b33Var9.g(kx0Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i12 |= b33Var9.h(z2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 = 196608;
            i12 |= b33Var9.f(j) ? 131072 : 65536;
        } else {
            i3 = 196608;
        }
        if ((i & 1572864) == 0) {
            i12 |= b33Var9.h(z3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i12 |= b33Var9.g(str) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i12 |= b33Var9.g(str2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i12 |= b33Var9.h(z4) ? 536870912 : 268435456;
        }
        int i13 = i12;
        int i14 = (i2 & 6) == 0 ? i2 | (b33Var9.g(num) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i14 |= b33Var9.i(f13Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i14 |= (i2 & 512) == 0 ? b33Var9.g(fw0Var) : b33Var9.i(fw0Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i14 |= b33Var9.i(h13Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i14 |= b33Var9.d(f) ? 16384 : 8192;
        }
        if ((i2 & i3) == 0) {
            i14 |= b33Var9.g(ll5Var) ? 131072 : 65536;
        }
        int i15 = i14;
        if (b33Var9.S(i13 & 1, ((i13 & 306783379) == 306783378 && (i15 & 74899) == 74898) ? false : true)) {
            Context context7 = (Context) b33Var9.k(ch.b);
            k76 k76Var2 = (k76) b33Var9.k(i89.a);
            boolean z12 = ((ez4) b33Var9.k(i89.c)).a;
            Object objP5 = b33Var9.P();
            zh0 zh0Var3 = kf1.a;
            Object obj3 = objP5;
            if (objP5 == zh0Var3) {
                im1 im1VarS0 = mj7.s0(b33Var9);
                b33Var9.k0(im1VarS0);
                obj3 = im1VarS0;
            }
            im1 im1Var7 = (im1) obj3;
            z83 z83Var2 = (z83) b33Var9.k(jg1.m);
            zt5 zt5Var2 = (zt5) b33Var9.k(cu5.a);
            Locale locale = ((Configuration) b33Var9.k(ch.a)).getLocales().get(0);
            boolean zG3 = b33Var9.g(k76Var2) | b33Var9.h(z12);
            Object objP6 = b33Var9.P();
            if (zG3 || objP6 == zh0Var3) {
                k76Var2.getClass();
                long j3 = k76Var2.e;
                long j4 = k76Var2.j;
                boolean z13 = k76Var2.n;
                if (!z13) {
                    z5 = z13;
                    jZ = k76Var2.b;
                } else if (z12) {
                    z5 = z13;
                    jZ = k75.Z(k76Var2.a, -4294967296L, 0.085f);
                } else {
                    z5 = z13;
                    jZ = k76Var2.c;
                }
                long j5 = jZ;
                long j6 = k76Var2.h;
                long j7 = k76Var2.j;
                long jC = p81.c(j7, 0.74f);
                long j8 = k76Var2.e;
                long j9 = k76Var2.f;
                long jC2 = z5 ? 0L : p81.c(j8, 0.075f);
                boolean z14 = z12 && z5;
                long jC3 = p81.c(j4, z5 ? 0.1f : 0.14f);
                long jC4 = p81.c(j4, 0.72f);
                long jC5 = p81.c(j3, z5 ? 0.07f : 0.05f);
                long j10 = k76Var2.h;
                objP6 = new fx0(j6, j7, jC, j5, j8, j9, jC2, z14, jC3, jC4, jC5, j10, j10, p81.c(j3, z5 ? 0.22f : 0.14f));
                b33Var9.k0(objP6);
            }
            fx0 fx0Var3 = (fx0) objP6;
            int i16 = i13 & 896;
            int i17 = 29360128 & i13;
            boolean zG4 = (i16 == 256 || ((i13 & 512) != 0 && b33Var9.g(list))) | (i17 == 8388608) | ((234881024 & i13) == 67108864) | b33Var9.g(locale);
            Object objP7 = b33Var9.P();
            if (zG4 || objP7 == zh0Var3) {
                LocalDate localDateNow = LocalDate.now();
                localDateNow.getClass();
                locale.getClass();
                str4 = str;
                c75Var = new c75(t.s(list, str4, str2, localDateNow, locale));
                b33Var9.k0(c75Var);
            } else {
                c75Var = objP7;
                str4 = str;
            }
            List list3 = (List) c75Var;
            wb4 wb4VarA = yb4.a(0, 3, b33Var9);
            Object objP8 = b33Var9.P();
            Object obj4 = objP8;
            if (objP8 == zh0Var3) {
                mx0 mx0Var4 = new mx0();
                b33Var9.k0(mx0Var4);
                obj4 = mx0Var4;
            }
            mx0 mx0Var5 = (mx0) obj4;
            Object objP9 = b33Var9.P();
            Object obj5 = objP9;
            if (objP9 == zh0Var3) {
                qf1 qf1Var7 = new qf1();
                b33Var9.k0(qf1Var7);
                obj5 = qf1Var7;
            }
            qf1 qf1Var8 = (qf1) obj5;
            Object objP10 = b33Var9.P();
            ek1 ek1Var2 = null;
            Object obj6 = objP10;
            if (objP10 == zh0Var3) {
                e86 e86VarN = n62.N(null);
                b33Var9.k0(e86VarN);
                obj6 = e86VarN;
            }
            zq5 zq5Var9 = (zq5) obj6;
            Object objP11 = b33Var9.P();
            Object obj7 = objP11;
            if (objP11 == zh0Var3) {
                e86 e86VarN2 = n62.N(null);
                b33Var9.k0(e86VarN2);
                obj7 = e86VarN2;
            }
            zq5 zq5Var10 = (zq5) obj7;
            Object objP12 = b33Var9.P();
            Object obj8 = objP12;
            if (objP12 == zh0Var3) {
                e86 e86VarN3 = n62.N(null);
                b33Var9.k0(e86VarN3);
                obj8 = e86VarN3;
            }
            zq5 zq5Var11 = (zq5) obj8;
            Object objP13 = b33Var9.P();
            Object obj9 = objP13;
            if (objP13 == zh0Var3) {
                e86 e86VarN4 = n62.N(null);
                b33Var9.k0(e86VarN4);
                obj9 = e86VarN4;
            }
            zq5 zq5Var12 = (zq5) obj9;
            Object objP14 = b33Var9.P();
            Object obj10 = objP14;
            if (objP14 == zh0Var3) {
                e86 e86VarN5 = n62.N(null);
                b33Var9.k0(e86VarN5);
                obj10 = e86VarN5;
            }
            zq5 zq5Var13 = (zq5) obj10;
            yp4 yp4Var3 = (yp4) i81.S0(list);
            String str8 = yp4Var3 != null ? yp4Var3.a : null;
            boolean zG5 = (i16 == 256 || ((i13 & 512) != 0 && b33Var9.i(list))) | b33Var9.g(wb4VarA) | (i17 == 8388608);
            Object objP15 = b33Var9.P();
            if (zG5 || objP15 == zh0Var3) {
                k76Var = k76Var2;
                fx0Var = fx0Var3;
                zh0Var = zh0Var3;
                i4 = i13;
                String str9 = str4;
                i5 = i15;
                zq5Var = zq5Var12;
                zt5Var = zt5Var2;
                z83Var = z83Var2;
                str5 = str8;
                zq5Var2 = zq5Var13;
                b = 4;
                b33Var2 = b33Var9;
                i53 i53Var = new i53((Object) list, (Object) wb4VarA, (Object) str9, ek1Var2, (byte) 12);
                wb4Var = wb4VarA;
                num2 = null;
                b33Var2.k0(i53Var);
                objP15 = i53Var;
            } else {
                k76Var = k76Var2;
                fx0Var = fx0Var3;
                wb4Var = wb4VarA;
                b33Var2 = b33Var9;
                zh0Var = zh0Var3;
                i4 = i13;
                i5 = i15;
                zq5Var = zq5Var12;
                zt5Var = zt5Var2;
                z83Var = z83Var2;
                str5 = str8;
                zq5Var2 = zq5Var13;
                num2 = null;
                b = 4;
            }
            mj7.W(b33Var2, (v13) objP15, str5);
            Object objP16 = b33Var2.P();
            if (objP16 == zh0Var) {
                q8 q8Var = new q8(zq5Var, (byte) 28);
                ac4 ac4Var = new ac4(zt5Var, zq5Var2, b);
                xl4 xl4Var = new xl4(mx0Var5, (byte) 0);
                list2 = list3;
                aa aaVar = new aa(list2, context7, im1Var7, wb4Var, mx0Var5, (byte) 5);
                context = context7;
                im1Var = im1Var7;
                mx0Var = mx0Var5;
                xk7Var = new xk7(q8Var, ac4Var, xl4Var, aaVar, new yl4(qf1Var8, (byte) 0));
                b33Var2.k0(xk7Var);
            } else {
                xk7Var = objP16;
                mx0Var = mx0Var5;
                im1Var = im1Var7;
                context = context7;
                list2 = list3;
            }
            xk7 xk7Var2 = (xk7) xk7Var;
            Object objP17 = b33Var2.P();
            if (objP17 == zh0Var) {
                objP17 = new t4((Object) z83Var, (Object) mx0Var, (Object) zq5Var9, (byte) 25);
                b33Var2.k0(objP17);
            }
            v13 v13Var = (v13) objP17;
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5Var);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z15 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z15) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            zq5 zq5Var14 = zq5Var;
            mx0 mx0Var6 = mx0Var;
            ll5 ll5VarF = l68.f(new e84(1.0f, true), 1.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarF);
            b33Var2.e0();
            zq5 zq5Var15 = zq5Var2;
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, b85VarC);
            nl8.B(b33Var2, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB2);
            if (kx0Var != null) {
                b33Var2.b0(803329515);
                c(kx0Var.b, kx0Var.a, b33Var2, 0, 0);
                b33Var2.q(false);
            } else if (list2.isEmpty()) {
                b33Var2.b0(803332016);
                c(un9.i(R.string.live_chat_empty, b33Var2), false, b33Var2, 0, 2);
                b33Var2.q(false);
            } else {
                b33Var2.b0(-866409164);
                mp2 mp2Var = l68.c;
                z46 z46VarJ = rr5.j(0.0f, 8.0f, 0.0f, 10.0f, 5);
                List list4 = list2;
                fx0 fx0Var4 = fx0Var;
                boolean zI4 = b33Var2.i(list4) | b33Var2.g(fx0Var4);
                Object objP18 = b33Var2.P();
                if (zI4 || objP18 == zh0Var) {
                    objP18 = new aa(list4, fx0Var4, mx0Var6, xk7Var2, v13Var, (byte) 6);
                    fx0Var2 = fx0Var4;
                    mx0Var2 = mx0Var6;
                    b33Var2.k0(objP18);
                } else {
                    fx0Var2 = fx0Var4;
                    mx0Var2 = mx0Var6;
                }
                b33 b33Var10 = b33Var2;
                e32.b(mp2Var, wb4Var, z46VarJ, true, null, null, null, false, null, (h13) objP18, b33Var10, 3462, 496);
                b33Var3 = b33Var10;
                b33Var3.q(false);
                if (z2) {
                    b33Var4 = b33Var3;
                    z6 = false;
                    b33Var4.b0(-865628894);
                    b33Var4.q(false);
                } else {
                    b33Var3.b0(-865983937);
                    k76 k76Var3 = k76Var;
                    b33Var4 = b33Var3;
                    z69.b(un9.i(R.string.live_chat_connecting, b33Var3), rr5.g0(bi1.h(rr5.B(rr5.j0(pe0.a.a(il5.b, t.k0), 0.0f, 6.0f, 0.0f, 0.0f, 13), hk7.a(50)), k76Var3.c, oz.z), 12.0f, 4.0f), k76Var3.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var3.k(i89.b)).j, b33Var4, 0, 0, 131064);
                    z6 = false;
                    b33Var4.q(false);
                }
                b33Var4.q(true);
                if (z) {
                    fw0Var2 = fw0Var;
                    context2 = context;
                    im1Var2 = im1Var;
                    str6 = str;
                    b33Var4.b0(689685020);
                    b33Var4.q(z6);
                    r21 = num2;
                } else {
                    b33Var4.b0(689284655);
                    fw0Var2 = fw0Var;
                    boolean z16 = z6;
                    Context context8 = context;
                    im1Var2 = im1Var;
                    str6 = str;
                    context2 = context8;
                    ce1 ce1VarY = rw.Y(703212262, new zo1((Object) im1Var2, (Object) fw0Var2, z3, (Object) context8, (byte) 2), b33Var4);
                    b33Var4.q(z16);
                    r21 = ce1VarY;
                }
                i6 = i5;
                i7 = i6 & 14;
                zI = b33Var4.i(context2) | b33Var4.i(im1Var2) | ((i6 & 896) != 256 || ((i6 & 512) != 0 && b33Var4.i(fw0Var2))) | ((i4 & 112) != 32) | (i7 != 4);
                objP = b33Var4.P();
                if (!zI || objP == zh0Var) {
                    i8 = i6;
                    z7 = false;
                    zh0Var2 = zh0Var;
                    i9 = i7;
                    pu puVar = new pu(qf1Var8, context2, im1Var2, fw0Var2, z, num);
                    qf1Var = qf1Var8;
                    b33Var4.k0(puVar);
                    objP = puVar;
                } else {
                    i8 = i6;
                    qf1Var = qf1Var8;
                    z7 = false;
                    zh0Var2 = zh0Var;
                    i9 = i7;
                }
                int i18 = i4 >> 12;
                e(qf1Var, j, z3, f, r21, (f13) objP, b33Var4, (i18 & 896) | (i18 & 112) | 6 | ((i8 >> 3) & 7168));
                b33Var4.q(true);
                ix0Var = (ix0) zq5Var9.getValue();
                if (ix0Var != null) {
                    b33Var4.b0(457630171);
                    b33Var4.q(z7);
                    context4 = context2;
                    im1Var4 = im1Var2;
                    z8 = z7;
                    b33Var6 = b33Var4;
                    mx0Var3 = mx0Var2;
                    qf1Var2 = qf1Var;
                    zq5Var5 = zq5Var10;
                    zq5Var4 = zq5Var11;
                } else {
                    b33Var4.b0(457630172);
                    yp4 yp4Var4 = ix0Var.a;
                    String str10 = yp4Var4.a;
                    b33 b33Var11 = b33Var4;
                    long j11 = yp4Var4.b;
                    boolean z17 = ix0Var.b;
                    Object objP19 = b33Var11.P();
                    if (objP19 == zh0Var2) {
                        context3 = context2;
                        objP19 = new ra4(mx0Var2, zq5Var9, (byte) 8);
                        b33Var5 = b33Var11;
                        b33Var5.k0(objP19);
                    } else {
                        context3 = context2;
                        b33Var5 = b33Var11;
                    }
                    f13 f13Var4 = (f13) objP19;
                    if (num == null) {
                        im1Var3 = im1Var2;
                        numberValueOf = num2;
                        Object objValueOf = numberValueOf == null ? Long.valueOf(numberValueOf.longValue() + j11) : num2;
                        zG = b33Var5.g(str10) | (i9 != 4);
                        Object objP20 = b33Var5.P();
                        if (!zG || objP20 == zh0Var2) {
                            long jLongValue = ((Number) f13Var.a()).longValue();
                            if (num == null) {
                                j2 = jLongValue;
                                ValueOf = num2;
                                if (ValueOf == 0) {
                                    boolean z18 = str6 != null && !rp8.e0(str6) && tt3.o0(yp4Var4.c.a, str6) && yp4Var4.f == null && j2 - j11 < ValueOf.longValue();
                                    objP20 = n62.N(Boolean.valueOf(z18));
                                    b33Var5.k0(objP20);
                                }
                            } else {
                                if ((num.intValue() > 0 ? num : num2) != null) {
                                    j2 = jLongValue;
                                    ValueOf = Long.valueOf(r14.intValue() * 60000);
                                }
                                if (ValueOf == 0) {
                                }
                            }
                        }
                        zq5 zq5Var16 = (zq5) objP20;
                        Boolean bool = (Boolean) zq5Var16.getValue();
                        bool.getClass();
                        boolean zG6 = b33Var5.g(zq5Var16) | b33Var5.g(objValueOf) | ((i8 & 112) == 32);
                        Object objP21 = b33Var5.P();
                        if (zG6 || objP21 == zh0Var2) {
                            zq5Var3 = zq5Var16;
                            ?? r35 = num2;
                            objP21 = new i53(objValueOf, (Object) f13Var, (Object) zq5Var3, (ek1) r35, (byte) 13);
                            obj = r35;
                            b33Var5.k0(objP21);
                        } else {
                            zq5Var3 = zq5Var16;
                            obj = num2;
                        }
                        mj7.Y(str10, objValueOf, bool, (v13) objP21, b33Var5);
                        ce1 ce1VarY2 = rw.Y(-662486847, new zl4(ix0Var, fx0Var2), b33Var5);
                        Object objP22 = b33Var5.P();
                        if (objP22 == zh0Var2) {
                            objP22 = new xl4(mx0Var2, (byte) 1);
                            b33Var5.k0(objP22);
                        }
                        f13 f13Var5 = (f13) objP22;
                        Object objA = ix0Var.c == hx0.Y ? obj : qf0.a(ix0Var);
                        mx0Var3 = mx0Var2;
                        b33 b33Var12 = b33Var5;
                        qf1 qf1Var9 = qf1Var;
                        Context context9 = context3;
                        zq5Var4 = zq5Var11;
                        im1 im1Var8 = im1Var3;
                        context4 = context9;
                        im1Var4 = im1Var8;
                        qf1Var2 = qf1Var9;
                        zq5Var5 = zq5Var10;
                        qv3.d(f13Var4, null, 0.0f, false, ce1VarY2, f13Var5, objA, rw.Y(481756430, new dp1(yp4Var4, context9, z17, z4, im1Var8, h13Var, f13Var4, qf1Var9, zq5Var3, zq5Var10, zq5Var4), b33Var12), b33Var12, 12804102, 14);
                        z8 = false;
                        b33Var12.q(false);
                        b33Var6 = b33Var12;
                    } else {
                        if ((num.intValue() > 0 ? num : num2) != null) {
                            im1Var3 = im1Var2;
                            numberValueOf = Long.valueOf(r2.intValue() * 60000);
                        }
                        if (numberValueOf == null) {
                        }
                        zG = b33Var5.g(str10) | (i9 != 4);
                        Object objP202 = b33Var5.P();
                        if (!zG) {
                            long jLongValue2 = ((Number) f13Var.a()).longValue();
                            if (num == null) {
                            }
                        }
                    }
                }
                yp4Var = (yp4) zq5Var5.getValue();
                if (yp4Var != null) {
                    b33Var6.b0(460661041);
                    b33Var6.q(z8);
                    str3 = str;
                    z9 = z8;
                    context5 = context4;
                    im1Var5 = im1Var4;
                    qf1Var3 = qf1Var2;
                    zq5Var6 = zq5Var4;
                    b2 = 6;
                    i10 = 8;
                } else {
                    b33Var6.b0(460661042);
                    List<g76> listZ = r55.Z(new g76("spam", Integer.valueOf(R.string.live_report_spam)), new g76("kasar", Integer.valueOf(R.string.live_report_kasar)), new g76("judi", Integer.valueOf(R.string.live_report_judi)), new g76("sara", Integer.valueOf(R.string.live_report_sara)), new g76("pornografi", Integer.valueOf(R.string.live_report_porn)), new g76("lainnya", Integer.valueOf(R.string.live_report_other)));
                    String strI = un9.i(R.string.live_report_title, b33Var6);
                    b33Var6.b0(-1647691585);
                    ArrayList arrayList = new ArrayList(j81.r0(listZ, 10));
                    for (g76 g76Var : listZ) {
                        String str11 = (String) g76Var.X;
                        String strI2 = un9.i(((Number) g76Var.Y).intValue(), b33Var6);
                        boolean zI5 = b33Var6.i(im1Var4) | b33Var6.i(yp4Var) | b33Var6.g(str11) | b33Var6.i(context4);
                        Object objP23 = b33Var6.P();
                        if (zI5 || objP23 == zh0Var2) {
                            objP23 = new om4(im1Var4, yp4Var, str11, context4);
                            b33Var6.k0(objP23);
                        }
                        arrayList.add(new h38(strI2, null, false, null, (f13) objP23, 62));
                    }
                    b33Var6.q(false);
                    Object objP24 = b33Var6.P();
                    Object obj11 = objP24;
                    if (objP24 == zh0Var2) {
                        ay3 ay3Var = new ay3(zq5Var5, (byte) 24);
                        b33Var6.k0(ay3Var);
                        obj11 = ay3Var;
                    }
                    f13 f13Var6 = (f13) obj11;
                    qf1Var3 = qf1Var2;
                    str3 = str;
                    zq5Var6 = zq5Var4;
                    b2 = 6;
                    i10 = 8;
                    im1Var5 = im1Var4;
                    context5 = context4;
                    n62.c(strI, arrayList, f13Var6, null, b33Var6, 3072, 18);
                    z9 = false;
                    b33Var6.q(false);
                }
                yp4Var2 = (yp4) zq5Var6.getValue();
                if (yp4Var2 != null) {
                    b33Var6.b0(461628303);
                    b33Var6.q(z9);
                    b33Var7 = b33Var6;
                    qf1Var4 = qf1Var3;
                    i11 = i10;
                } else {
                    b33Var6.b0(461628304);
                    vl4 vl4Var = yp4Var2.c;
                    String str12 = vl4Var.b;
                    if (str12 == null) {
                        str12 = vl4Var.c;
                    }
                    String strJ = un9.j(R.string.live_block_question, new Object[]{str12}, b33Var6);
                    String strI3 = un9.i(R.string.live_block_message, b33Var6);
                    String strI4 = un9.i(R.string.live_block, b33Var6);
                    boolean zI6 = b33Var6.i(im1Var5) | b33Var6.i(context5) | b33Var6.i(yp4Var2) | b33Var6.g(str12);
                    Object objP25 = b33Var6.P();
                    Object obj12 = objP25;
                    if (zI6 || objP25 == zh0Var2) {
                        om4 om4Var = new om4(im1Var5, context5, yp4Var2, str12);
                        b33Var6.k0(om4Var);
                        obj12 = om4Var;
                    }
                    f13 f13Var7 = (f13) obj12;
                    Object objP26 = b33Var6.P();
                    Object obj13 = objP26;
                    if (objP26 == zh0Var2) {
                        ay3 ay3Var2 = new ay3(zq5Var6, (byte) 19);
                        b33Var6.k0(ay3Var2);
                        obj13 = ay3Var2;
                    }
                    b33 b33Var13 = b33Var6;
                    qf1Var4 = qf1Var3;
                    i11 = i10;
                    s22.d(strJ, strI3, f13Var7, (f13) obj13, strI4, null, true, b33Var13, 1575936, 160);
                    b33Var7 = b33Var13;
                    z9 = false;
                    b33Var7.q(false);
                }
                gp4Var = (gp4) zq5Var15.getValue();
                if (gp4Var != null) {
                    b33Var7.b0(462220713);
                    b33Var7.q(z9);
                    context6 = context5;
                    qf1Var5 = qf1Var4;
                    im1Var6 = im1Var5;
                    b33Var8 = b33Var7;
                    b3 = b2;
                    zq5Var7 = zq5Var14;
                } else {
                    b33Var7.b0(462220714);
                    String strN = gp4Var.b;
                    if (rp8.e0(strN)) {
                        strN = gp4Var.a;
                        strN.getClass();
                        if (strN.length() == i11) {
                            strN = u06.n(strN.substring(z9 ? 1 : 0, 4), " ", strN.substring(4));
                        }
                    }
                    String strJ2 = un9.j(R.string.live_join_question, new Object[]{strN}, b33Var7);
                    String strI5 = un9.i(R.string.live_join_message, b33Var7);
                    String strI6 = un9.i(R.string.live_join, b33Var7);
                    boolean zI7 = b33Var7.i(im1Var5);
                    if ((i4 & 14) != 4) {
                        if ((i4 & 8) != 0) {
                            bqVar2 = bqVar;
                            if (b33Var7.i(bqVar2)) {
                            }
                            zI2 = zI7 | z10 | b33Var7.i(zt5Var) | b33Var7.i(context5) | b33Var7.i(gp4Var);
                            objP2 = b33Var7.P();
                            if (zI2 || objP2 == zh0Var2) {
                                Context context10 = context5;
                                mx0 mx0Var7 = mx0Var3;
                                qf1Var5 = qf1Var4;
                                zt5 zt5Var3 = zt5Var;
                                im1 im1Var9 = im1Var5;
                                b3 = b2;
                                zq5Var7 = zq5Var14;
                                zq5Var8 = zq5Var15;
                                dk dkVar = new dk((Object) gp4Var, (Object) mx0Var7, (Object) im1Var9, (Object) bqVar2, (Object) context10, (Object) zt5Var3, (byte) 9);
                                im1Var6 = im1Var9;
                                context6 = context10;
                                b33Var7.k0(dkVar);
                                objP2 = dkVar;
                            } else {
                                context6 = context5;
                                qf1Var5 = qf1Var4;
                                im1Var6 = im1Var5;
                                b3 = b2;
                                zq5Var7 = zq5Var14;
                                zq5Var8 = zq5Var15;
                            }
                            f13 f13Var8 = (f13) objP2;
                            objP3 = b33Var7.P();
                            if (objP3 == zh0Var2) {
                                objP3 = new ay3(zq5Var8, (byte) 20);
                                b33Var7.k0(objP3);
                            }
                            b33 b33Var14 = b33Var7;
                            s22.d(strJ2, strI5, f13Var8, (f13) objP3, strI6, null, false, b33Var14, 3072, 224);
                            b33 b33Var15 = b33Var14;
                            z9 = false;
                            b33Var15.q(false);
                            b33Var8 = b33Var15;
                        } else {
                            bqVar2 = bqVar;
                        }
                        z10 = false;
                        zI2 = zI7 | z10 | b33Var7.i(zt5Var) | b33Var7.i(context5) | b33Var7.i(gp4Var);
                        objP2 = b33Var7.P();
                        if (zI2) {
                            Context context102 = context5;
                            mx0 mx0Var72 = mx0Var3;
                            qf1Var5 = qf1Var4;
                            zt5 zt5Var32 = zt5Var;
                            im1 im1Var92 = im1Var5;
                            b3 = b2;
                            zq5Var7 = zq5Var14;
                            zq5Var8 = zq5Var15;
                            dk dkVar2 = new dk((Object) gp4Var, (Object) mx0Var72, (Object) im1Var92, (Object) bqVar2, (Object) context102, (Object) zt5Var32, (byte) 9);
                            im1Var6 = im1Var92;
                            context6 = context102;
                            b33Var7.k0(dkVar2);
                            objP2 = dkVar2;
                            f13 f13Var82 = (f13) objP2;
                            objP3 = b33Var7.P();
                            if (objP3 == zh0Var2) {
                            }
                            b33 b33Var142 = b33Var7;
                            s22.d(strJ2, strI5, f13Var82, (f13) objP3, strI6, null, false, b33Var142, 3072, 224);
                            b33 b33Var152 = b33Var142;
                            z9 = false;
                            b33Var152.q(false);
                            b33Var8 = b33Var152;
                        }
                    } else {
                        bqVar2 = bqVar;
                    }
                    z10 = true;
                    zI2 = zI7 | z10 | b33Var7.i(zt5Var) | b33Var7.i(context5) | b33Var7.i(gp4Var);
                    objP2 = b33Var7.P();
                    if (zI2) {
                    }
                }
                str7 = (String) zq5Var7.getValue();
                b4 = 14;
                if (str7 != null) {
                    b33Var8.b0(462621326);
                    b33Var8.q(z9);
                } else {
                    b33Var8.b0(462621327);
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (tt3.o0(((yp4) next).c.a, str7)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    yp4 yp4Var5 = (yp4) next;
                    vl4 vl4Var2 = yp4Var5 != null ? yp4Var5.c : null;
                    boolean zEquals = str7.equals(str3);
                    Object objP27 = b33Var8.P();
                    Object obj14 = objP27;
                    if (objP27 == zh0Var2) {
                        ay3 ay3Var3 = new ay3(zq5Var7, (byte) 21);
                        b33Var8.k0(ay3Var3);
                        obj14 = ay3Var3;
                    }
                    f13 f13Var9 = (f13) obj14;
                    if (vl4Var2 == null || zEquals) {
                        b33Var8.b0(1202484662);
                        b33Var8.q(false);
                        f13Var2 = null;
                    } else {
                        b33Var8.b0(1202195773);
                        boolean zI8 = b33Var8.i(im1Var6) | b33Var8.i(context6) | b33Var8.i(vl4Var2);
                        Object objP28 = b33Var8.P();
                        Object obj15 = objP28;
                        if (zI8 || objP28 == zh0Var2) {
                            wz3 wz3Var = new wz3(im1Var6, context6, vl4Var2, b3);
                            b33Var8.k0(wz3Var);
                            obj15 = wz3Var;
                        }
                        f13Var2 = (f13) obj15;
                        b33Var8.q(false);
                    }
                    if (!z4 || zEquals) {
                        z11 = false;
                        b33Var8.b0(1202642141);
                        b33Var8.q(false);
                        f13Var3 = null;
                    } else {
                        b33Var8.b0(1202579336);
                        boolean zI9 = b33Var8.i(im1Var6) | b33Var8.i(context6) | b33Var8.g(str7);
                        Object objP29 = b33Var8.P();
                        Object obj16 = objP29;
                        if (zI9 || objP29 == zh0Var2) {
                            wz3 wz3Var2 = new wz3(im1Var6, context6, false, str7, (byte) 7);
                            b33Var8.k0(wz3Var2);
                            obj16 = wz3Var2;
                        }
                        z11 = false;
                        b33Var8.q(false);
                        f13Var3 = (f13) obj16;
                    }
                    k07.h(bqVar, str7, f13Var9, f13Var2, f13Var3, b33Var8, 392 | (i4 & 14), 0);
                    b33Var8.q(z11);
                }
                kb8Var = (kb8) b33Var8.k(jg1.s);
                xu2Var = (xu2) b33Var8.k(jg1.j);
                qf1Var6 = qf1Var5;
                Integer numValueOf2 = Integer.valueOf(qf1Var6.e.h());
                zG2 = b33Var8.g(kb8Var);
                Object objP30 = b33Var8.P();
                if (!zG2 || objP30 == zh0Var2) {
                    ek1Var = null;
                    i53 i53Var2 = new i53(qf1Var6, kb8Var, ek1Var, b4);
                    b33Var8.k0(i53Var2);
                    obj2 = i53Var2;
                } else {
                    ek1Var = null;
                    obj2 = objP30;
                }
                mj7.W(b33Var8, (v13) obj2, numValueOf2);
                Integer numValueOf3 = Integer.valueOf(qf1Var6.f.h());
                zI3 = b33Var8.i(xu2Var) | b33Var8.g(kb8Var);
                objP4 = b33Var8.P();
                if (!zI3 || objP4 == zh0Var2) {
                    objP4 = new as(qf1Var6, xu2Var, kb8Var, ek1Var, (byte) 15);
                    b33Var8.k0(objP4);
                }
                mj7.W(b33Var8, (v13) objP4, numValueOf3);
                b33Var = b33Var8;
            }
            b33Var3 = b33Var2;
            mx0Var2 = mx0Var6;
            fx0Var2 = fx0Var;
            if (z2) {
            }
            b33Var4.q(true);
            if (z) {
            }
            i6 = i5;
            if ((i6 & 896) != 256) {
                i7 = i6 & 14;
                zI = b33Var4.i(context2) | b33Var4.i(im1Var2) | ((i6 & 896) != 256 || ((i6 & 512) != 0 && b33Var4.i(fw0Var2))) | ((i4 & 112) != 32) | (i7 != 4);
                objP = b33Var4.P();
                if (zI) {
                    i8 = i6;
                    z7 = false;
                    zh0Var2 = zh0Var;
                    i9 = i7;
                    pu puVar2 = new pu(qf1Var8, context2, im1Var2, fw0Var2, z, num);
                    qf1Var = qf1Var8;
                    b33Var4.k0(puVar2);
                    objP = puVar2;
                    int i182 = i4 >> 12;
                    e(qf1Var, j, z3, f, r21, (f13) objP, b33Var4, (i182 & 896) | (i182 & 112) | 6 | ((i8 >> 3) & 7168));
                    b33Var4.q(true);
                    ix0Var = (ix0) zq5Var9.getValue();
                    if (ix0Var != null) {
                    }
                    yp4Var = (yp4) zq5Var5.getValue();
                    if (yp4Var != null) {
                    }
                    yp4Var2 = (yp4) zq5Var6.getValue();
                    if (yp4Var2 != null) {
                    }
                    gp4Var = (gp4) zq5Var15.getValue();
                    if (gp4Var != null) {
                    }
                    str7 = (String) zq5Var7.getValue();
                    b4 = 14;
                    if (str7 != null) {
                    }
                    kb8Var = (kb8) b33Var8.k(jg1.s);
                    xu2Var = (xu2) b33Var8.k(jg1.j);
                    qf1Var6 = qf1Var5;
                    Integer numValueOf22 = Integer.valueOf(qf1Var6.e.h());
                    zG2 = b33Var8.g(kb8Var);
                    Object objP302 = b33Var8.P();
                    if (zG2) {
                        ek1Var = null;
                        i53 i53Var22 = new i53(qf1Var6, kb8Var, ek1Var, b4);
                        b33Var8.k0(i53Var22);
                        obj2 = i53Var22;
                        mj7.W(b33Var8, (v13) obj2, numValueOf22);
                        Integer numValueOf32 = Integer.valueOf(qf1Var6.f.h());
                        zI3 = b33Var8.i(xu2Var) | b33Var8.g(kb8Var);
                        objP4 = b33Var8.P();
                        if (!zI3) {
                            objP4 = new as(qf1Var6, xu2Var, kb8Var, ek1Var, (byte) 15);
                            b33Var8.k0(objP4);
                            mj7.W(b33Var8, (v13) objP4, numValueOf32);
                            b33Var = b33Var8;
                        }
                    }
                }
            }
        } else {
            str3 = str;
            b33Var9.V();
            b33Var = b33Var9;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final String str13 = str3;
            zb7VarU.d = new v13() { // from class: wl4
                @Override // defpackage.v13
                public final Object l(Object obj17, Object obj18) {
                    ((Integer) obj18).getClass();
                    int iT0 = o42.t0(i | 1);
                    int iT02 = o42.t0(i2);
                    ym4.d(bqVar, z, list, kx0Var, z2, j, z3, str13, str2, z4, num, f13Var, fw0Var, h13Var, f, ll5Var, (lf1) obj17, iT0, iT02);
                    return dj9.a;
                }
            };
        }
    }

    public static final void e(qf1 qf1Var, final long j, final boolean z, final float f, final v13 v13Var, final f13 f13Var, lf1 lf1Var, final int i) {
        int i2;
        yp4 yp4Var;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        final qf1 qf1Var2 = qf1Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1305253390);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(qf1Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.d(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var.i(v13Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= b33Var.i(f13Var) ? 131072 : 65536;
        }
        if (b33Var.S(i2 & 1, (74899 & i2) != 74898)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            long jT = t(b33Var);
            long jS = s(b33Var);
            fk7 fk7VarB = hk7.b(20.0f);
            b89 b89VarA = b89.a(((dh9) b33Var.k(i89.b)).d, k76Var.e, hk8.h(16), ax2.i0, null, null, null, 0L, null, 0, hk8.h(21), null, 0, 16646136);
            yp4 yp4Var2 = (yp4) qf1Var2.b.getValue();
            yp4 yp4Var3 = (yp4) qf1Var2.c.getValue();
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new g76[1];
                b33Var.k0(objP);
            }
            g76[] g76VarArr = (g76[]) objP;
            if (yp4Var3 != null) {
                g76VarArr[0] = new g76(Boolean.TRUE, yp4Var3);
            } else if (yp4Var2 != null) {
                g76VarArr[0] = new g76(Boolean.FALSE, yp4Var2);
            }
            il5 il5Var = il5.b;
            int i3 = i2;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            long j2 = k76Var.a;
            bf3 bf3Var = oz.z;
            ll5 ll5VarH = bi1.h(ll5VarF, j2, bf3Var);
            WeakHashMap weakHashMap = f0a.v;
            ll5 ll5VarR0 = sg0.r0(ll5VarH, new bj9(lp8.c(b33Var).c, new kq2(f)));
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarR0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z4 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z4) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            de0.a(bi1.h(l68.h(l68.f(il5Var, 1.0f), 0.7f), k76Var.d, bf3Var), b33Var, 0);
            if (yp4Var2 == null && yp4Var3 == null) {
                yp4Var = yp4Var3;
                z2 = false;
            } else {
                yp4Var = yp4Var3;
                z2 = true;
            }
            yp4 yp4Var4 = yp4Var;
            mj7.I(z2, null, qf2.b(rw.h0(200, 0, null, 6), 14).a(qf2.c(rw.h0(160, 0, null, 6), 0.0f, 2)), qf2.g(rw.h0(180, 0, null, 6), 14).a(qf2.d(rw.h0(120, 0, null, 6), 0.0f, 2)), null, rw.Y(259643200, new w(g76VarArr, qf1Var2, (byte) 15), b33Var), b33Var, 1600518);
            ll5 ll5VarI0 = rr5.i0(l68.f(il5Var, 1.0f), 12.0f, 8.0f, 8.0f, 8.0f);
            mb0 mb0Var = t.u0;
            us usVar = rw.c;
            el7 el7VarA = cl7.a(usVar, mb0Var, b33Var, 48);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarI0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            if (yp4Var4 == null) {
                b33Var.b0(-750127884);
                if (v13Var == null) {
                    b33Var.b0(-1779127923);
                    z3 = false;
                } else {
                    z3 = false;
                    b33Var.b0(-750127884);
                    v13Var.l(b33Var, Integer.valueOf((i3 >> 12) & 14));
                }
                b33Var.q(z3);
            } else {
                z3 = false;
                b33Var.b0(-1779120234);
            }
            b33Var.q(z3);
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f2 = Float.MAX_VALUE;
                f3 = Float.MAX_VALUE;
            } else {
                f2 = 1.0f;
                f3 = Float.MAX_VALUE;
            }
            ll5 ll5VarJ = bi1.j(bi1.h(rr5.B(l68.j(new e84(f2, true), 40.0f, 0.0f, 2), fk7VarB), jT, bf3Var), 1.0f, jS, fk7VarB);
            el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var, 48);
            int iHashCode3 = Long.hashCode(b33Var.U);
            sb6 sb6VarM3 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarJ);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, el7VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            String strI = un9.i(R.string.live_chat_hint, b33Var);
            qf1Var2 = qf1Var;
            h69 h69Var = (h69) qf1Var2.a.getValue();
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            ll5 ll5VarI02 = rr5.i0(bi1.o(new e84(1.0f > f3 ? f3 : 1.0f, true), qf1Var2.g), 14.0f, 9.5f, 6.0f, 9.5f);
            boolean z5 = !z;
            nb8 nb8Var = new nb8(k76Var.h);
            k54 k54Var = new k54(3, 0, 0, 126);
            boolean z6 = (i3 & 14) == 4;
            Object objP2 = b33Var.P();
            if (z6 || objP2 == zh0Var) {
                objP2 = new yl4(qf1Var2, (byte) 1);
                b33Var.k0(objP2);
            }
            s55.b(h69Var, (h13) objP2, ll5VarI02, false, z5, b89VarA, k54Var, null, 4, null, null, nb8Var, rw.Y(-1055835091, new la4((Object) h69Var, (Object) b89VarA, (Object) k76Var, (Object) strI, (byte) 16), b33Var), b33Var, 806879232);
            b33Var = b33Var;
            q(yp4Var4 != null ? 0L : j, (!z || rp8.e0(h69Var.a.Y) || ((Boolean) qf1Var2.d.getValue()).booleanValue()) ? false : true, yp4Var4 != null, f13Var, rr5.j0(il5Var, 0.0f, 0.0f, 4.0f, 4.0f, 3), b33Var, ((i3 >> 6) & 7168) | 24576);
            u06.w(b33Var, true, true, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: em4
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ym4.e(qf1Var2, j, z, f, v13Var, f13Var, (lf1) obj, o42.t0(i | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void f(int i, lf1 lf1Var, boolean z) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-730013091);
        int i2 = (b33Var2.h(z) ? 4 : 2) | i;
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            String strI = un9.i(R.string.live_chat_edited, b33Var2);
            b89 b89VarA = b89.a(((dh9) b33Var2.k(i89.b)).j, 0L, hk8.h(11), ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209);
            b33Var = b33Var2;
            z69.b(strI, rr5.j0(l68.f(il5.b, 1.0f), 60.0f, 2.0f, z ? 24.0f : 60.0f, 0.0f, 8), ((k76) b33Var2.k(i89.a)).g, 0L, null, 0L, new k39(z ? 6 : 5), 0L, 0, false, 1, 0, b89VarA, b33Var, 0, 24576, 113656);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ap1(z, i, (byte) 4);
        }
    }

    public static final void g(String str, boolean z, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1892720);
        if ((i & 6) == 0) {
            i2 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(f13Var) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP2;
            String strI = un9.i(R.string.live_invite, b33Var);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            il5 il5Var = il5.b;
            ll5 ll5VarB = bi1.B(b33Var, il5Var);
            ff1.l.getClass();
            b33Var.e0();
            boolean z2 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarN = k02.N(l68.m(il5Var, 36.0f), aq5Var, 0.0f, 0.0f, b33Var, 54, 6);
            fk7 fk7Var = hk7.a;
            ll5 ll5VarJ = bi1.j(bi1.h(rr5.B(ll5VarN, fk7Var), t(b33Var), oz.z), 1.0f, s(b33Var), fk7Var);
            zi7 zi7Var = new zi7(0);
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = new ay3(zq5Var, (byte) 22);
                b33Var.k0(objP3);
            }
            ll5 ll5VarY = eh9.Y(ll5VarJ, aq5Var, null, z, null, zi7Var, (f13) objP3, 8);
            boolean zG = b33Var.g(strI);
            Object objP4 = b33Var.P();
            if (zG || objP4 == obj) {
                objP4 = new k52(strI, (byte) 17);
                b33Var.k0(objP4);
            }
            ll5 ll5VarB2 = nw7.b(ll5VarY, false, (h13) objP4);
            b85 b85VarC2 = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarB2);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC2);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            e86 e86Var = di3.a;
            fi3.a(wl1.f(null, "add"), null, l68.m(il5Var, 20.0f), k76Var.e, b33Var, 432, 0);
            b33Var = b33Var;
            b33Var.q(true);
            boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
            Object objP5 = b33Var.P();
            if (objP5 == obj) {
                objP5 = new ay3(zq5Var, (byte) 23);
                b33Var.k0(objP5);
            }
            qv3.e(zBooleanValue, (f13) objP5, 0.0f, rw.Y(-1325714929, new z6(f13Var, (Object) str, (Object) zq5Var, (byte) 15), b33Var), b33Var, 3120);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new km4(str, z, f13Var, i, (byte) 0);
        }
    }

    public static final void h(gp4 gp4Var, fx0 fx0Var, xk7 xk7Var, ll5 ll5Var, lf1 lf1Var, int i) {
        gp4 gp4Var2;
        ne1 ne1Var;
        k76 k76Var;
        ne1 ne1Var2;
        ne1 ne1Var3;
        mt4 mt4Var;
        us usVar;
        int i2;
        int i3;
        do3 do3Var;
        boolean z;
        xk7 xk7Var2 = xk7Var;
        bf3 bf3Var = oz.z;
        String str = gp4Var.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-327713764);
        int i4 = (i & 6) == 0 ? ((i & 8) == 0 ? b33Var.g(gp4Var) : b33Var.i(gp4Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= b33Var.g(fx0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= b33Var.g(xk7Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= b33Var.g(ll5Var) ? 2048 : 1024;
        }
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            Set set = (Set) m52.n(sl4.f, b33Var).getValue();
            mt4 mt4Var2 = gp4Var.e;
            boolean zContains = set.contains(str);
            boolean zO0 = tt3.o0(xk7Var2 != null ? (String) xk7Var2.c.a() : null, str);
            fk7 fk7Var = qf0.b;
            ll5 ll5VarB = rr5.B(y06.L(ll5Var, new mm4(fk7Var, fx0Var.h, fx0Var.d, fx0Var.g, null, "", fx0Var.n)), fk7Var);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            b33 b33Var2 = b33Var;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var2, 0);
            int i5 = i4;
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarB);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var2 = p74.W0;
            if (z2) {
                b33Var2.l(do3Var2);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var4 = t.O0;
            nl8.B(b33Var2, ne1Var4, ka1VarA);
            ne1 ne1Var5 = t.N0;
            nl8.B(b33Var2, ne1Var5, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var6 = t.P0;
            nl8.B(b33Var2, ne1Var6, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var7 = t.M0;
            nl8.B(b33Var2, ne1Var7, ll5VarB2);
            il5 il5Var = il5.b;
            ll5 ll5VarI0 = rr5.i0(il5Var, 10.0f, 10.0f, 12.0f, 10.0f);
            mb0 mb0Var = t.t0;
            us usVar2 = rw.c;
            el7 el7VarA = cl7.a(usVar2, mb0Var, b33Var2, 48);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarI0);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var2);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, el7VarA);
            nl8.B(b33Var2, ne1Var5, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var6, b33Var2);
            nl8.B(b33Var2, ne1Var7, ll5VarB3);
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var, 56.0f), hk7.b(10.0f)), k76Var2.k, bf3Var);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarH);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var2);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, b85VarC);
            nl8.B(b33Var2, ne1Var5, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var6, b33Var2);
            nl8.B(b33Var2, ne1Var7, ll5VarB4);
            String str2 = mt4Var2 != null ? mt4Var2.d : null;
            if (str2 != null) {
                b33Var2.b0(-1981390828);
                mt4Var = mt4Var2;
                ne1Var3 = ne1Var4;
                ne1Var = ne1Var6;
                ne1Var2 = ne1Var5;
                usVar = usVar2;
                String str3 = str2;
                k76Var = k76Var2;
                i2 = 0;
                gf8.D(str3, l68.c, 10.0f, null, b33Var2, 432, 8);
                b33Var2.q(false);
                i3 = i5;
                do3Var = do3Var2;
            } else {
                ne1Var = ne1Var6;
                k76Var = k76Var2;
                ne1Var2 = ne1Var5;
                ne1Var3 = ne1Var4;
                mt4Var = mt4Var2;
                usVar = usVar2;
                i2 = 0;
                b33Var2.b0(-1293511367);
                sw8 sw8Var = dp4.a;
                i3 = i5;
                do3Var = do3Var2;
                fi3.a(dp4.a(), null, l68.m(il5Var, 26.0f), k76Var.f, b33Var2, 432, 0);
                b33Var2 = b33Var2;
                b33Var2.q(false);
            }
            b33Var2.q(true);
            d6.j(b33Var2, l68.o(il5Var, 12.0f));
            e84 e84Var = new e84(1.0f, true);
            ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var2, i2);
            int iHashCode4 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM4 = b33Var2.m();
            ll5 ll5VarB5 = bi1.B(b33Var2, e84Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var8 = ne1Var3;
            nl8.B(b33Var2, ne1Var8, ka1VarA2);
            ne1 ne1Var9 = ne1Var2;
            nl8.B(b33Var2, ne1Var9, sb6VarM4);
            ne1 ne1Var10 = ne1Var;
            fo0.t(iHashCode4, b33Var2, ne1Var10, b33Var2);
            nl8.B(b33Var2, ne1Var7, ll5VarB5);
            el7 el7VarA2 = cl7.a(usVar, mb0Var, b33Var2, 48);
            int iHashCode5 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM5 = b33Var2.m();
            ll5 ll5VarB6 = bi1.B(b33Var2, il5Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var8, el7VarA2);
            nl8.B(b33Var2, ne1Var9, sb6VarM5);
            fo0.t(iHashCode5, b33Var2, ne1Var10, b33Var2);
            nl8.B(b33Var2, ne1Var7, ll5VarB6);
            sw8 sw8Var2 = dp4.a;
            b33 b33Var3 = b33Var2;
            fi3.a(dp4.a(), null, l68.m(il5Var, 12.0f), k76Var.h, b33Var3, 432, 0);
            String strN = fo0.n(4.0f, R.string.live_title, b33Var3, b33Var3, il5Var);
            rb2 rb2Var = i89.b;
            z69.b(strN, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89.a(((dh9) b33Var3.k(rb2Var)).j, 0L, hk8.g(11.5d), ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var3, 0, 24576, 114682);
            wl1.v(b33Var3, true, il5Var, 1.0f, b33Var3);
            b33Var3.b0(-1523622853);
            String strI = gp4Var.b;
            if (rp8.e0(strI)) {
                strI = un9.i(R.string.live_title, b33Var3);
            }
            b33Var3.q(false);
            gp4Var2 = gp4Var;
            z69.b(strI, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var3.k(rb2Var)).i, 0L, hk8.h(15), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213), b33Var3, 0, 24960, 110586);
            b33 b33Var4 = b33Var3;
            if (mt4Var == null) {
                b33Var4.b0(12527641);
                b33Var4.q(false);
            } else {
                b33Var4.b0(12527642);
                List listZ = r55.Z(mt4Var.b, i81.Q0(mt4Var.c, ", ", null, null, null, 62));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listZ) {
                    if (!rp8.e0((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                String strQ0 = i81.Q0(arrayList, " · ", null, null, null, 62);
                if (rp8.e0(strQ0)) {
                    z = false;
                    b33Var4.b0(1803305288);
                } else {
                    b33Var4.b0(1803159216);
                    z69.b(strQ0, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var4.k(i89.b)).j, 0L, hk8.g(12.5d), ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var4, 0, 24960, 110586);
                    b33Var4 = b33Var4;
                    z = false;
                }
                b33Var4.q(z);
                b33Var4.q(z);
            }
            cp4 cp4Var = gp4Var2.c;
            String str4 = cp4Var.a;
            String strConcat = str4 != null ? "@".concat(str4) : cp4Var.b;
            if (rp8.e0(strConcat)) {
                strConcat = null;
            }
            int i6 = gp4Var2.d;
            b33 b33Var5 = b33Var4;
            z69.b(i81.Q0(rt.J0(new String[]{strConcat, un9.h(R.plurals.live_chat_invite_listening, i6, new Object[]{Integer.valueOf(i6)}, b33Var4)}), " · ", null, null, null, 62), null, k76Var.g, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var4.k(i89.b)).j, 0L, hk8.h(12), ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var5, 0, 24960, 110586);
            b33Var = b33Var5;
            b33Var.q(true);
            b33Var.q(true);
            boolean z3 = false;
            de0.a(bi1.h(l68.h(l68.f(il5Var, 1.0f), 0.7f), k76Var.d, bf3Var), b33Var, 0);
            boolean z4 = xk7Var != null;
            int i7 = i3;
            boolean z5 = (i7 & 896) == 256;
            if ((i7 & 14) == 4 || ((i7 & 8) != 0 && b33Var.i(gp4Var2))) {
                z3 = true;
            }
            boolean z6 = z5 | z3;
            Object objP = b33Var.P();
            if (z6 || objP == kf1.a) {
                xk7Var2 = xk7Var;
                objP = new ra4(xk7Var2, gp4Var2, (byte) 9);
                b33Var.k0(objP);
            } else {
                xk7Var2 = xk7Var;
            }
            j(zContains, zO0, z4, (f13) objP, b33Var, 0);
            b33Var.q(true);
        } else {
            gp4Var2 = gp4Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ae1((byte) 6, i, gp4Var2, fx0Var, xk7Var2, ll5Var);
        }
    }

    public static final void i(int i, lf1 lf1Var, f13 f13Var, boolean z) {
        zb7 zb7VarU;
        jm4 jm4Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2047179545);
        int i2 = (b33Var.h(z) ? 4 : 2) | i | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            js4 js4Var = (js4) m52.n(gs4.c, b33Var).getValue();
            if (js4Var == null) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    jm4Var = new jm4(z, f13Var, i, (byte) 0);
                    zb7VarU.d = jm4Var;
                }
                return;
            }
            il5 il5Var = il5.b;
            ll5 ll5VarJ0 = rr5.j0(il5Var, 0.0f, 0.0f, 0.0f, 2.0f, 7);
            b85 b85VarC = de0.c(t.j0, false);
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
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            g(js4Var.c, z, f13Var, b33Var, (i2 << 3) & 1008);
            fo0.w(b33Var, true, il5Var, 8.0f, b33Var);
        } else {
            b33Var.V();
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            jm4Var = new jm4(z, f13Var, i, (byte) 1);
            zb7VarU.d = jm4Var;
        }
    }

    public static final void j(final boolean z, final boolean z2, final boolean z3, final f13 f13Var, lf1 lf1Var, final int i) {
        boolean z4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1930474678);
        int i2 = i | (b33Var.h(z) ? 4 : 2) | (b33Var.h(z2) ? 32 : 16) | (b33Var.h(z3) ? 256 : 128) | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            ll5 ll5VarY = il5.b;
            ll5 ll5VarH = l68.h(l68.f(ll5VarY, 1.0f), 44.0f);
            if (z3 && !z) {
                ll5VarY = eh9.Y(ll5VarY, aq5Var, null, !z2, null, new zi7(0), f13Var, 8);
            }
            float f = 1.0f;
            ll5 ll5VarN = k02.N(ll5VarH.c(ll5VarY), aq5Var, 0.0f, 0.0f, b33Var, 48, 6);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarN);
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
            if (z) {
                b33Var.b0(1405376231);
                String strI = un9.i(R.string.live_chat_invite_ended, b33Var);
                b89 b89VarA = b89.a(((dh9) b33Var.k(i89.b)).j, 0L, hk8.h(13), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213);
                long j = k76Var.g;
                z4 = true;
                z69.b(strI, null, j, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89VarA, b33Var, 0, 24576, 114682);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                b33Var.b0(1405532905);
                String strI2 = un9.i(R.string.live_join, b33Var);
                b89 b89VarA2 = b89.a(((dh9) b33Var.k(i89.b)).k, 0L, hk8.h(15), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213);
                long j2 = k76Var.h;
                if (z2) {
                    f = 0.45f;
                }
                z4 = true;
                z69.b(strI2, null, p81.c(j2, f), 0L, null, 0L, null, 0L, 0, false, 1, 0, b89VarA2, b33Var, 0, 24576, 114682);
                b33Var = b33Var;
                b33Var.q(false);
            }
            b33Var.q(z4);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(z, z2, z3, f13Var, i) { // from class: lm4
                public final /* synthetic */ boolean X;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ f13 h0;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    ym4.j(this.X, this.Y, this.Z, this.h0, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void k(ix0 ix0Var, ll5 ll5Var, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1814568136);
        int i2 = (b33Var2.g(ix0Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= b33Var2.g(ll5Var) ? 32 : 16;
        }
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            int i3 = ix0Var.i;
            long jH = i3 != 1 ? i3 != 2 ? hk8.h(34) : hk8.h(40) : hk8.h(46);
            String string = rp8.D0(ix0Var.a.d).toString();
            hk8.c(jH);
            b33Var = b33Var2;
            z69.b(string, rr5.h0(ll5Var, 2.0f, 0.0f, 2), ((k76) b33Var2.k(i89.a)).e, jH, null, 0L, null, hk8.m(1095216660480L & jH, e89.c(jH) * 1.18f), 0, false, 0, 0, null, b33Var, 0, 0, 260072);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gm4(ix0Var, ll5Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0339 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(final bq bqVar, final String str, final float f, final ll5 ll5Var, lf1 lf1Var, final int i) {
        b33 b33Var;
        int i2;
        zq5 zq5Var;
        boolean z;
        kx0 kx0Var;
        boolean z2;
        Object objP;
        zq5 zq5Var2;
        boolean z3;
        hb8 hb8Var;
        String str2;
        Object objP2;
        boolean z4;
        Object objP3;
        bqVar.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1490979554);
        byte b = 2;
        int i3 = i | (b33Var2.i(bqVar) ? 4 : 2);
        if ((i & 48) == 0) {
            i3 |= b33Var2.g(str) ? 32 : 16;
        }
        int i4 = i3 | (b33Var2.d(f) ? 256 : 128) | (b33Var2.g(ll5Var) ? 2048 : 1024);
        if (b33Var2.S(i4 & 1, (i4 & 1171) != 1170)) {
            Context context = (Context) b33Var2.k(ch.b);
            int i5 = i4 & 14;
            int i6 = i4 & 112;
            boolean z5 = (i5 == 4 || b33Var2.i(bqVar)) | (i6 == 32);
            Object objP4 = b33Var2.P();
            Object obj = kf1.a;
            if (z5 || objP4 == obj) {
                objP4 = new hc(bqVar, str, b);
                b33Var2.k0(objP4);
            }
            mj7.R(str, (h13) objP4, b33Var2);
            boolean zI = b33Var2.i(context);
            Object objP5 = b33Var2.P();
            ek1 ek1Var = null;
            if (zI || objP5 == obj) {
                objP5 = new nb(context, ek1Var, b);
                b33Var2.k0(objP5);
            }
            mj7.W(b33Var2, (v13) objP5, dj9.a);
            sl4 sl4Var = sl4.a;
            qj8 qj8VarJ = sl4.j(str);
            zq5 zq5VarM = m52.m(qj8VarJ, qj8VarJ.getValue(), b33Var2, 0, 0);
            zq5 zq5VarN = m52.n(xt4.e, b33Var2);
            zq5 zq5VarN2 = m52.n(ln4.d, b33Var2);
            zq5 zq5VarN3 = m52.n(ln4.f, b33Var2);
            zq5 zq5VarN4 = m52.n(ln4.k, b33Var2);
            zq5 zq5VarN5 = m52.n(fb8.d, b33Var2);
            boolean zG = b33Var2.g((List) zq5VarN.getValue());
            Object objP6 = b33Var2.P();
            if (zG || objP6 == obj) {
                List list = (List) zq5VarN.getValue();
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    hashSet.add(((pt4) it.next()).a);
                }
                b33Var2.k0(hashSet);
                objP6 = hashSet;
            }
            HashSet hashSet2 = (HashSet) objP6;
            boolean zG2 = b33Var2.g(((ll4) zq5VarM.getValue()).a) | b33Var2.g(hashSet2);
            Object objP7 = b33Var2.P();
            if (zG2 || objP7 == obj) {
                List list2 = ((ll4) zq5VarM.getValue()).a;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    int i7 = i4;
                    zq5 zq5Var3 = zq5VarM;
                    if (!hashSet2.contains(((yp4) obj2).c.a)) {
                        arrayList.add(obj2);
                    }
                    i4 = i7;
                    zq5VarM = zq5Var3;
                }
                i2 = i4;
                zq5Var = zq5VarM;
                HashSet hashSet3 = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    int i9 = size;
                    Object obj3 = arrayList.get(i8);
                    int i10 = i8 + 1;
                    if (hashSet3.add(((yp4) obj3).a)) {
                        arrayList2.add(obj3);
                    }
                    size = i9;
                    i8 = i10;
                }
                b33Var2.k0(arrayList2);
                objP7 = arrayList2;
            } else {
                i2 = i4;
                zq5Var = zq5VarM;
            }
            List list3 = (List) objP7;
            if (((fn4) zq5VarN3.getValue()) == fn4.Y) {
                b33Var2.b0(1687756921);
                z = false;
                kx0Var = new kx0(un9.i(R.string.live_err_banned, b33Var2), false);
                b33Var2.q(false);
            } else {
                z = false;
                if (((fn4) zq5VarN3.getValue()) == fn4.Z) {
                    b33Var2.b0(1687760603);
                    kx0Var = new kx0(un9.i(R.string.live_err_replaced, b33Var2), false);
                    b33Var2.q(false);
                } else if (((fn4) zq5VarN3.getValue()) == fn4.h0) {
                    b33Var2.b0(1687764481);
                    kx0Var = new kx0(un9.i(R.string.social_err_need_account, b33Var2), false);
                    b33Var2.q(false);
                } else if (((fn4) zq5VarN3.getValue()) == fn4.i0) {
                    b33Var2.b0(1687768532);
                    kx0Var = new kx0(un9.i(R.string.seal_short, b33Var2), false);
                    b33Var2.q(false);
                } else if (((ll4) zq5Var.getValue()).b || ((en4) zq5VarN2.getValue()) == en4.Z) {
                    z = false;
                    if (((ll4) zq5Var.getValue()).b) {
                        b33Var2.b0(781475295);
                        b33Var2.q(false);
                        kx0Var = null;
                    } else {
                        b33Var2.b0(1687775508);
                        b33Var2.q(false);
                        kx0Var = new kx0((String) null, true);
                    }
                    z2 = i6 != 32 ? true : z;
                    objP = b33Var2.P();
                    if (!z2 || objP == obj) {
                        objP = new fw0(str);
                        b33Var2.k0(objP);
                    }
                    fw0 fw0Var = (fw0) objP;
                    boolean zEquals = str.equals("global");
                    boolean z6 = ((en4) zq5VarN2.getValue()) != en4.h0 && ((ll4) zq5Var.getValue()).b;
                    long j = ((ll4) zq5Var.getValue()).d;
                    if (((fn4) zq5VarN3.getValue()) != null) {
                        zq5Var2 = zq5VarN4;
                        z3 = true;
                    } else {
                        zq5Var2 = zq5VarN4;
                        z3 = false;
                    }
                    hb8 hb8Var2 = (hb8) zq5VarN5.getValue();
                    String str3 = hb8Var2 == null ? hb8Var2.a : null;
                    kx0 kx0Var2 = kx0Var;
                    hb8 hb8Var3 = (hb8) zq5VarN5.getValue();
                    String str4 = hb8Var3 == null ? hb8Var3.e : null;
                    hb8Var = (hb8) zq5VarN5.getValue();
                    if (hb8Var == null) {
                        str2 = str4;
                        boolean z7 = hb8Var.a();
                        Integer num = (Integer) zq5Var2.getValue();
                        ln4 ln4Var = ln4.a;
                        objP2 = b33Var2.P();
                        if (objP2 == obj) {
                            objP2 = new de(0, ln4Var, ln4.class, "serverNow", "serverNow()J", 0, (byte) 12);
                            b33Var2.k0(objP2);
                        }
                        f13 f13Var = (f13) ((h23) objP2);
                        z4 = i6 == 32;
                        objP3 = b33Var2.P();
                        if (z4 || objP3 == obj) {
                            objP3 = new k52(str, (byte) 15);
                            b33Var2.k0(objP3);
                        }
                        b33Var = b33Var2;
                        d(bqVar, zEquals, list3, kx0Var2, z6, j, z3, str3, str2, z7, num, f13Var, fw0Var, (h13) objP3, f, ll5Var, b33Var, 8 | i5, (i2 << 6) & 516096);
                    } else {
                        str2 = str4;
                    }
                    Integer num2 = (Integer) zq5Var2.getValue();
                    ln4 ln4Var2 = ln4.a;
                    objP2 = b33Var2.P();
                    if (objP2 == obj) {
                    }
                    f13 f13Var2 = (f13) ((h23) objP2);
                    if (i6 == 32) {
                    }
                    objP3 = b33Var2.P();
                    if (z4) {
                        objP3 = new k52(str, (byte) 15);
                        b33Var2.k0(objP3);
                        b33Var = b33Var2;
                        d(bqVar, zEquals, list3, kx0Var2, z6, j, z3, str3, str2, z7, num2, f13Var2, fw0Var, (h13) objP3, f, ll5Var, b33Var, 8 | i5, (i2 << 6) & 516096);
                    }
                } else {
                    b33Var2.b0(1687772573);
                    kx0Var = new kx0(un9.i(R.string.live_chat_connecting, b33Var2), true);
                    z = false;
                    b33Var2.q(false);
                }
            }
            if (i6 != 32) {
            }
            objP = b33Var2.P();
            if (!z2) {
                objP = new fw0(str);
                b33Var2.k0(objP);
                fw0 fw0Var2 = (fw0) objP;
                boolean zEquals2 = str.equals("global");
                if (((en4) zq5VarN2.getValue()) != en4.h0) {
                    boolean z62 = ((en4) zq5VarN2.getValue()) != en4.h0 && ((ll4) zq5Var.getValue()).b;
                    long j2 = ((ll4) zq5Var.getValue()).d;
                    if (((fn4) zq5VarN3.getValue()) != null) {
                    }
                    hb8 hb8Var22 = (hb8) zq5VarN5.getValue();
                    if (hb8Var22 == null) {
                    }
                    kx0 kx0Var22 = kx0Var;
                    hb8 hb8Var32 = (hb8) zq5VarN5.getValue();
                    if (hb8Var32 == null) {
                    }
                    hb8Var = (hb8) zq5VarN5.getValue();
                    if (hb8Var == null) {
                    }
                    Integer num22 = (Integer) zq5Var2.getValue();
                    ln4 ln4Var22 = ln4.a;
                    objP2 = b33Var2.P();
                    if (objP2 == obj) {
                    }
                    f13 f13Var22 = (f13) ((h23) objP2);
                    if (i6 == 32) {
                    }
                    objP3 = b33Var2.P();
                    if (z4) {
                    }
                }
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: bm4
                @Override // defpackage.v13
                public final Object l(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    ym4.l(bqVar, str, f, ll5Var, (lf1) obj4, o42.t0(i | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void m(ix0 ix0Var, fx0 fx0Var, lf1 lf1Var, int i) {
        b33 b33Var;
        fx0 fx0Var2 = fx0Var;
        yp4 yp4Var = ix0Var.a;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1614303386);
        int i2 = (b33Var2.g(ix0Var) ? 4 : 2) | i | (b33Var2.g(fx0Var2) ? 32 : 16);
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            Object objK = b33Var2.k(qv3.a);
            ph5 ph5Var = ph5.Y;
            il5 il5Var = il5.b;
            if (objK == ph5Var) {
                b33Var2.b0(963486023);
                int iOrdinal = ix0Var.c.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        b33Var2.b0(862368736);
                        k(ix0Var, rr5.f0(il5Var, 8.0f), b33Var2, (i2 & 14) | 48);
                        b33Var2.q(false);
                    } else {
                        if (iOrdinal != 2) {
                            throw yf9.c(b33Var2, 862364187, false);
                        }
                        b33Var2.b0(963728846);
                        gp4 gp4VarP0 = s38.P0(yp4Var);
                        if (gp4VarP0 == null) {
                            b33Var2.b0(963728845);
                        } else {
                            b33Var2.b0(963728846);
                            h(gp4VarP0, fx0Var, null, l68.f(il5Var, 1.0f), b33Var2, gp4.f | 3456 | (i2 & 112));
                        }
                        b33Var2.q(false);
                        b33Var2.q(false);
                    }
                    fx0Var2 = fx0Var;
                } else {
                    b33Var2.b0(862365653);
                    fx0Var2 = fx0Var;
                    b(ix0Var, fx0Var2, null, null, null, l68.f(il5Var, 1.0f), b33Var2, (i2 & 14) | 224640 | (i2 & 112));
                    b33Var2 = b33Var2;
                    b33Var2.q(false);
                }
                b33Var2.q(false);
                b33Var = b33Var2;
            } else {
                b33Var2.b0(963819459);
                k76 k76Var = (k76) b33Var2.k(i89.a);
                ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 16.0f, 10.0f);
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
                int iHashCode = Long.hashCode(b33Var2.U);
                sb6 sb6VarM = b33Var2.m();
                ll5 ll5VarB = bi1.B(b33Var2, ll5VarG0);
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
                nl8.B(b33Var2, t.M0, ll5VarB);
                vl4 vl4Var = yp4Var.c;
                vl4Var.getClass();
                String str = vl4Var.c;
                if (rp8.e0(str) && (str = vl4Var.b) == null) {
                    str = "";
                }
                z69.b(str, null, k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var2.k(i89.b)).c, 0L, hk8.h(13), null, null, null, null, hk8.h(0), null, 0, hk8.h(18), null, 0, 16646013), b33Var2, 0, 24960, 110586);
                String str2 = yp4Var.d;
                gp4 gp4VarP02 = s38.P0(yp4Var);
                ps3 ps3Var = lx0.a;
                if (gp4VarP02 != null && rp8.e0(str2)) {
                    str2 = gp4VarP02.b;
                }
                z69.b(lx0.c(str2), null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 3, 0, y32.O(b33Var2), b33Var2, 0, 24960, 110586);
                b33Var = b33Var2;
                b33Var.q(true);
                b33Var.q(false);
            }
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zl4(ix0Var, fx0Var2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final void n(ix0 ix0Var, fx0 fx0Var, mx0 mx0Var, xk7 xk7Var, v13 v13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        int i2;
        r02 r02Var;
        Object je4Var;
        yp4 yp4Var;
        float f;
        ne1 ne1Var;
        boolean z;
        eu8 eu8Var;
        float f2;
        float f3;
        il5 il5Var;
        Object obj;
        f13 f13Var;
        boolean z2;
        int i3;
        byte b;
        ix0 ix0Var2;
        b33 b33Var2;
        ?? r8;
        boolean z3;
        b33 b33Var3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        b33 b33Var4;
        String string;
        b33 b33Var5 = (b33) lf1Var;
        b33Var5.c0(-1525050290);
        int i4 = i | (b33Var5.g(ix0Var) ? 4 : 2) | (b33Var5.g(fx0Var) ? 32 : 16);
        if (b33Var5.S(i4 & 1, (i4 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var5.k(i89.a);
            yp4 yp4Var2 = ix0Var.a;
            boolean z8 = ix0Var.d;
            jx0 jx0Var = ix0Var.h;
            hx0 hx0Var = ix0Var.c;
            boolean z9 = ix0Var.b;
            r02 r02Var2 = (r02) b33Var5.k(jg1.i);
            float fM0 = hx0Var == hx0.Y ? r02Var2.M0(8.0f) : 0.0f;
            Object objP = b33Var5.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = new float[4];
                b33Var5.k0(objP);
            }
            Object obj3 = (float[]) objP;
            int i5 = i4 & 14;
            boolean zI = (i5 == 4) | b33Var5.i(obj3);
            Object objP2 = b33Var5.P();
            byte b2 = 10;
            if (zI || objP2 == obj2) {
                i2 = i5;
                objP2 = new wz3(v13Var, ix0Var, obj3, b2);
                b33Var5.k0(objP2);
            } else {
                i2 = i5;
            }
            f13 f13Var2 = (f13) objP2;
            boolean zI2 = b33Var5.i(obj3) | b33Var5.d(fM0) | b33Var5.i(yp4Var2);
            Object objP3 = b33Var5.P();
            if (zI2 || objP3 == obj2) {
                r02Var = r02Var2;
                je4Var = new je4(obj3, fM0, (Object) mx0Var, (Object) yp4Var2, (byte) 1);
                yp4Var = yp4Var2;
                b33Var5.k0(je4Var);
            } else {
                je4Var = objP3;
                r02Var = r02Var2;
                yp4Var = yp4Var2;
            }
            il5 il5Var2 = il5.b;
            ll5 ll5VarF0 = dt1.f0(il5Var2, (h13) je4Var);
            Object objP4 = b33Var5.P();
            if (objP4 == obj2) {
                objP4 = new eu8();
                b33Var5.k0(objP4);
            }
            eu8 eu8Var2 = (eu8) objP4;
            z83 z83Var = (z83) b33Var5.k(jg1.m);
            boolean zI3 = b33Var5.i(yp4Var);
            Object objP5 = b33Var5.P();
            if (zI3 || objP5 == obj2) {
                objP5 = new ra4(xk7Var, yp4Var, (byte) 10);
                b33Var5.k0(objP5);
            }
            zq5 zq5VarT = n62.T((f13) objP5, b33Var5);
            float fD0 = r02Var.D0(84.0f);
            float fD02 = r02Var.D0(52.0f);
            long j = k76Var.e;
            if (jx0Var != null) {
                f = 0.0f;
            } else {
                f = z8 ? 10.0f : 2.0f;
            }
            ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var2, 1.0f), 0.0f, f, 0.0f, 0.0f, 13);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var5, 0);
            int iHashCode = Long.hashCode(b33Var5.U);
            sb6 sb6VarM = b33Var5.m();
            ll5 ll5VarB = bi1.B(b33Var5, ll5VarJ0);
            ff1.l.getClass();
            b33Var5.e0();
            boolean z10 = b33Var5.T;
            f13 f13Var3 = p74.W0;
            if (z10) {
                b33Var5.l(f13Var3);
            } else {
                b33Var5.n0();
            }
            ne1 ne1Var2 = t.O0;
            nl8.B(b33Var5, ne1Var2, ka1VarA);
            ne1 ne1Var3 = t.N0;
            nl8.B(b33Var5, ne1Var3, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var4 = t.P0;
            nl8.B(b33Var5, ne1Var4, numValueOf);
            nl8.y(b33Var5);
            ne1 ne1Var5 = t.M0;
            nl8.B(b33Var5, ne1Var5, ll5VarB);
            if (jx0Var == null) {
                b33Var5.b0(-279714008);
                z = false;
                b33Var5.q(false);
                ne1Var = ne1Var5;
            } else {
                ne1Var = ne1Var5;
                z = false;
                b33Var5.b0(-279714007);
                r(jx0Var, b33Var5, 0);
                b33Var5.q(false);
            }
            if (z9 || !z8) {
                b33Var5.b0(-279619426);
            } else {
                b33Var5.b0(1653546981);
                o(yp4Var.c, xk7Var, f13Var2, b33Var5, 48);
            }
            b33Var5.q(z);
            ll5 ll5VarF = l68.f(il5Var2, 1.0f);
            boolean zG = b33Var5.g(zq5VarT) | b33Var5.d(fD0) | b33Var5.d(fD02) | b33Var5.i(z83Var);
            Object objP6 = b33Var5.P();
            if (zG || objP6 == obj2) {
                objP6 = new xm4(eu8Var2, zq5VarT, fD0, fD02, z83Var);
                eu8Var = eu8Var2;
                f2 = fD02;
                b33Var5.k0(objP6);
            } else {
                f2 = fD02;
                eu8Var = eu8Var2;
            }
            ll5 ll5VarB2 = xt8.b(ll5VarF, dj9.a, (PointerInputEventHandler) objP6);
            boolean zD = b33Var5.d(f2) | b33Var5.f(j);
            Object objP7 = b33Var5.P();
            if (zD || objP7 == obj2) {
                objP7 = new q93(eu8Var, f2, j);
                b33Var5.k0(objP7);
            }
            ll5 ll5VarK = y06.K(ll5VarB2, (h13) objP7);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var5.U);
            sb6 sb6VarM2 = b33Var5.m();
            ll5 ll5VarB3 = bi1.B(b33Var5, ll5VarK);
            b33Var5.e0();
            if (b33Var5.T) {
                b33Var5.l(f13Var3);
            } else {
                b33Var5.n0();
            }
            nl8.B(b33Var5, ne1Var2, b85VarC);
            nl8.B(b33Var5, ne1Var3, sb6VarM2);
            fo0.t(iHashCode2, b33Var5, ne1Var4, b33Var5);
            ne1 ne1Var6 = ne1Var;
            nl8.B(b33Var5, ne1Var6, ll5VarB3);
            ll5 ll5VarF2 = l68.f(il5Var2, 1.0f);
            Object objP8 = b33Var5.P();
            if (objP8 == obj2) {
                objP8 = new g94(eu8Var, (byte) 12);
                b33Var5.k0(objP8);
            }
            ll5 ll5VarJ02 = rr5.j0(sg0.a0(ll5VarF2, (h13) objP8), z9 ? 60.0f : 12.0f, 0.0f, z9 ? 12.0f : 60.0f, 0.0f, 10);
            el7 el7VarA = cl7.a(z9 ? rw.d : rw.c, t.u0, b33Var5, 48);
            int iHashCode3 = Long.hashCode(b33Var5.U);
            sb6 sb6VarM3 = b33Var5.m();
            ll5 ll5VarB4 = bi1.B(b33Var5, ll5VarJ02);
            b33Var5.e0();
            if (b33Var5.T) {
                b33Var5.l(f13Var3);
            } else {
                b33Var5.n0();
            }
            nl8.B(b33Var5, ne1Var2, el7VarA);
            nl8.B(b33Var5, ne1Var3, sb6VarM3);
            fo0.t(iHashCode3, b33Var5, ne1Var4, b33Var5);
            nl8.B(b33Var5, ne1Var6, ll5VarB4);
            if (z9) {
                f3 = 0.0f;
                il5Var = il5Var2;
                obj = obj2;
                f13Var = f13Var2;
                z2 = z9;
                i3 = i2;
                b = 12;
                ix0Var2 = ix0Var;
                b33Var5.b0(-1598450156);
                b33Var5.q(false);
                b33Var2 = b33Var5;
            } else {
                b33Var5.b0(-1598848971);
                ll5 ll5VarM = l68.m(il5Var2, 28.0f);
                b85 b85VarC2 = de0.c(nb0Var, false);
                obj = obj2;
                int iHashCode4 = Long.hashCode(b33Var5.U);
                sb6 sb6VarM4 = b33Var5.m();
                ll5 ll5VarB5 = bi1.B(b33Var5, ll5VarM);
                b33Var5.e0();
                if (b33Var5.T) {
                    b33Var5.l(f13Var3);
                } else {
                    b33Var5.n0();
                }
                nl8.B(b33Var5, ne1Var2, b85VarC2);
                nl8.B(b33Var5, ne1Var3, sb6VarM4);
                fo0.t(iHashCode4, b33Var5, ne1Var4, b33Var5);
                nl8.B(b33Var5, ne1Var6, ll5VarB5);
                ix0Var2 = ix0Var;
                if (ix0Var2.e) {
                    b33Var5.b0(-239978160);
                    ll5 ll5VarB6 = rr5.B(il5Var2, hk7.a);
                    vl4 vl4Var = yp4Var.c;
                    b = 12;
                    ll5 ll5VarV = v(ll5VarB6, vl4Var, xk7Var, f13Var2, b33Var5, 384);
                    f13Var = f13Var2;
                    b85 b85VarC3 = de0.c(nb0Var, false);
                    int iHashCode5 = Long.hashCode(b33Var5.U);
                    sb6 sb6VarM5 = b33Var5.m();
                    ll5 ll5VarB7 = bi1.B(b33Var5, ll5VarV);
                    b33Var5.e0();
                    if (b33Var5.T) {
                        b33Var5.l(f13Var3);
                    } else {
                        b33Var5.n0();
                    }
                    nl8.B(b33Var5, ne1Var2, b85VarC3);
                    nl8.B(b33Var5, ne1Var3, sb6VarM5);
                    fo0.t(iHashCode5, b33Var5, ne1Var4, b33Var5);
                    nl8.B(b33Var5, ne1Var6, ll5VarB7);
                    vl4Var.getClass();
                    String str = vl4Var.c;
                    if (rp8.e0(str) && (str = vl4Var.b) == null) {
                        str = "";
                    }
                    String str2 = str;
                    String str3 = vl4Var.e;
                    String str4 = null;
                    if (str3 != null && (string = rp8.D0(str3).toString()) != null && zp8.N(string, "https://", false) && string.length() <= 500) {
                        str4 = string;
                    }
                    z2 = z9;
                    il5Var = il5Var2;
                    f3 = 0.0f;
                    i3 = i2;
                    vm9.a(str2, str4, 28.0f, null, vl4Var.a, null, b33Var5, 384, 40);
                    b33 b33Var6 = b33Var5;
                    z6 = true;
                    b33Var6.q(true);
                    z7 = false;
                    b33Var6.q(false);
                    b33Var4 = b33Var6;
                } else {
                    f13Var = f13Var2;
                    il5Var = il5Var2;
                    z2 = z9;
                    i3 = i2;
                    z6 = true;
                    z7 = false;
                    f3 = 0.0f;
                    b = 12;
                    b33Var5.b0(-239760013);
                    b33Var5.q(false);
                    b33Var4 = b33Var5;
                }
                fo0.w(b33Var4, z6, il5Var, 8.0f, b33Var4);
                b33Var4.q(z7);
                b33Var2 = b33Var4;
            }
            Object objP9 = b33Var2.P();
            Object obj4 = obj;
            if (objP9 == obj4) {
                objP9 = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP9;
            Object objP10 = b33Var2.P();
            if (objP10 == obj4) {
                objP10 = new bd4(b);
                b33Var2.k0(objP10);
            }
            ll5 ll5VarA0 = eh9.a0(il5Var, aq5Var, null, false, null, null, f13Var, (f13) objP10, 444);
            f13 f13Var4 = f13Var;
            int iOrdinal = hx0Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    z4 = false;
                    b33Var2.b0(-1852661094);
                    k(ix0Var2, ll5VarF0.c(ll5VarA0), b33Var2, i3);
                    b33Var2.q(false);
                } else {
                    if (iOrdinal != 2) {
                        throw yf9.c(b33Var2, -1852667329, false);
                    }
                    b33Var2.b0(-1597808270);
                    gp4 gp4VarP0 = s38.P0(yp4Var);
                    if (gp4VarP0 == null) {
                        b33Var2.b0(-1597808271);
                        b33Var2.q(false);
                        z5 = false;
                    } else {
                        b33Var2.b0(-1597808270);
                        h(gp4VarP0, fx0Var, xk7Var, l68.q(il5Var, f3, 272.0f, 1).c(ll5VarF0).c(ll5VarA0), b33Var2, gp4.f | (i4 & 112) | 384);
                        z5 = false;
                        b33Var2.q(false);
                    }
                    b33Var2.q(z5);
                    z4 = z5;
                }
                z3 = true;
                b33Var3 = b33Var2;
                r8 = z4;
            } else {
                r8 = 0;
                b33Var2.b0(-1852665679);
                z3 = true;
                b33 b33Var7 = b33Var2;
                b(ix0Var2, fx0Var, mx0Var, xk7Var, f13Var4, l68.q(il5Var, f3, 520.0f, 1).c(ll5VarF0).c(ll5VarA0), b33Var7, i4 & 8190);
                b33 b33Var8 = b33Var7;
                b33Var8.q(false);
                b33Var3 = b33Var8;
            }
            b33Var3.q(z3);
            b33Var3.q(z3);
            if (yp4Var.g != null) {
                b33Var3.b0(1653696824);
                f(r8, b33Var3, z2);
            } else {
                b33Var3.b0(-274986786);
            }
            b33Var3.q(r8);
            b33Var3.q(true);
            b33Var = b33Var3;
        } else {
            b33Var5.V();
            b33Var = b33Var5;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nq(ix0Var, fx0Var, mx0Var, xk7Var, v13Var, i, (byte) 6);
        }
    }

    public static final void o(vl4 vl4Var, xk7 xk7Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        xk7 xk7Var2;
        f13 f13Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-164954697);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(vl4Var) : b33Var.i(vl4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            xk7Var2 = xk7Var;
            i2 |= b33Var.g(xk7Var2) ? 32 : 16;
        } else {
            xk7Var2 = xk7Var;
        }
        if ((i & 384) == 0) {
            f13Var2 = f13Var;
            i2 |= b33Var.i(f13Var2) ? 256 : 128;
        } else {
            f13Var2 = f13Var;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            il5 il5Var = il5.b;
            int i3 = i2 << 3;
            ll5 ll5VarV = v(rr5.j0(il5Var, 60.0f, 0.0f, 60.0f, 3.0f, 2), vl4Var, xk7Var2, f13Var2, b33Var, (i3 & 112) | 6 | (i3 & 896) | (i3 & 7168));
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarV);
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
            vl4Var.getClass();
            String str = vl4Var.c;
            if (rp8.e0(str) && (str = vl4Var.b) == null) {
                str = "";
            }
            z69.b(str, new e84(1.0f, false), k76Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).j, 0L, hk8.g(12.5d), ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, 0, 24960, 110584);
            b33Var = b33Var;
            if (tt3.o0(vl4Var.d, "admin")) {
                fo0.s(3.0f, 199684537, b33Var, b33Var, il5Var);
                e86 e86Var = di3.a;
                fi3.a(wl1.f(null, "security"), un9.i(R.string.live_admin, b33Var), l68.m(il5Var, 12.0f), k76Var.h, b33Var, 384, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(199851751);
                b33Var.q(false);
            }
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) vl4Var, (Object) xk7Var, f13Var, i, (byte) 15);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public static final void p(ix0 ix0Var, mr4 mr4Var, fx0 fx0Var, ll5 ll5Var, xk7 xk7Var, f13 f13Var, lf1 lf1Var, int i) {
        f13 f13Var2;
        String strH;
        boolean z;
        ?? r1;
        Object obj;
        long j;
        long j2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(670488028);
        int i2 = (b33Var.g(ix0Var) ? 4 : 2) | i | (b33Var.g(mr4Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= b33Var.g(fx0Var) ? 256 : 128;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var.g(xk7Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            f13Var2 = f13Var;
            i2 |= b33Var.i(f13Var2) ? 131072 : 65536;
        } else {
            f13Var2 = f13Var;
        }
        if (b33Var.S(i2 & 1, (74899 & i2) != 74898)) {
            boolean z2 = ix0Var.b;
            long j3 = z2 ? fx0Var.i : fx0Var.k;
            long j4 = z2 ? fx0Var.j : fx0Var.l;
            if (ix0Var.k) {
                strH = um2.h(b33Var, 93909762, R.string.live_chat_you, b33Var, false);
            } else {
                b33Var.b0(93911589);
                b33Var.q(false);
                strH = ix0Var.j;
                if (strH == null) {
                    strH = "";
                }
            }
            String str = strH;
            ll5 ll5VarA0 = il5.b;
            Object obj2 = kf1.a;
            if (xk7Var == null || rp8.e0(mr4Var.a)) {
                z = z2;
                r1 = 0;
                obj = obj2;
                j = j3;
                j2 = j4;
                b33Var.b0(-1383440474);
                b33Var.q(false);
            } else {
                b33Var.b0(-1383629047);
                Object objP = b33Var.P();
                if (objP == obj2) {
                    objP = fo0.h(b33Var);
                }
                aq5 aq5Var = (aq5) objP;
                boolean z3 = ((i2 & 112) == 32) | ((i2 & 57344) == 16384);
                Object objP2 = b33Var.P();
                if (z3 || objP2 == obj2) {
                    objP2 = new ra4(xk7Var, mr4Var, (byte) 12);
                    b33Var.k0(objP2);
                }
                f13 f13Var3 = (f13) objP2;
                j = j3;
                f13 f13Var4 = f13Var2;
                obj = obj2;
                r1 = 0;
                z = z2;
                j2 = j4;
                ll5VarA0 = eh9.a0(ll5VarA0, aq5Var, null, false, null, null, f13Var4, f13Var3, 444);
                b33Var.q(false);
            }
            ll5 ll5VarC = rr5.B(ll5Var, a).c(ll5VarA0);
            boolean zF = b33Var.f(j) | b33Var.f(j2);
            Object objP3 = b33Var.P();
            if (zF || objP3 == obj) {
                objP3 = new x5((byte) 3, j, j2);
                b33Var.k0(objP3);
            }
            ll5 ll5VarI0 = rr5.i0(y06.K(ll5VarC, (h13) objP3), 10.0f, 5.0f, 10.0f, 6.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, r1);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarI0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            if (rp8.e0(str)) {
                b33Var.b0(-1585620996);
                b33Var.q(r1);
            } else {
                b33Var.b0(-1585815428);
                z69.b(str, null, z ? fx0Var.b : fx0Var.m, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).j, 0L, hk8.g(12.5d), ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, 0, 24960, 110586);
                b33Var.q(r1);
            }
            ps3 ps3Var = lx0.a;
            z69.b(lx0.c(mr4Var.c), null, z ? fx0Var.c : fx0Var.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).j, 0L, hk8.g(13.5d), ax2.i0, null, null, null, 0L, null, 0, hk8.h(18), null, 0, 16646137), b33Var, 0, 24960, 110586);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new en(ix0Var, mr4Var, fx0Var, ll5Var, xk7Var, f13Var, i);
        }
    }

    public static final void q(final long j, final boolean z, final boolean z2, final f13 f13Var, final ll5 ll5Var, lf1 lf1Var, final int i) {
        int i2;
        Object seVar;
        zh0 zh0Var;
        c86 c86Var;
        long jC;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1577369861);
        if ((i & 6) == 0) {
            i2 = (b33Var.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= b33Var.i(f13Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= b33Var.g(ll5Var) ? 16384 : 8192;
        }
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            zh0 zh0Var2 = kf1.a;
            if (objP == zh0Var2) {
                objP = new c86(System.currentTimeMillis());
                b33Var.k0(objP);
            }
            c86 c86Var2 = (c86) objP;
            Long lValueOf = Long.valueOf(j);
            boolean z3 = (i2 & 14) == 4;
            Object objP2 = b33Var.P();
            ek1 ek1Var = null;
            if (z3 || objP2 == zh0Var2) {
                zh0Var = zh0Var2;
                c86Var = c86Var2;
                seVar = new se(j, (Object) c86Var, ek1Var, (byte) 3);
                b33Var.k0(seVar);
            } else {
                seVar = objP2;
                c86Var = c86Var2;
                zh0Var = zh0Var2;
            }
            mj7.W(b33Var, (v13) seVar, lValueOf);
            long jH = c86Var.h();
            int i3 = j <= jH ? 0 : (int) (((j - jH) + 999) / 1000);
            boolean z4 = z && i3 == 0;
            if (z4) {
                jC = k76Var.h;
            } else {
                jC = p81.c(k76Var.e, k76Var.n ? 0.14f : 0.1f);
            }
            zh0 zh0Var3 = zh0Var;
            vm vmVarA = w58.a(jC, rw.h0(160, 0, null, 6), "liveChatSend", b33Var, 432, 8);
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var3) {
                objP3 = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP3;
            String strI = un9.i(z2 ? R.string.live_chat_save_edit : R.string.live_chat_send, b33Var);
            ll5 ll5VarB = rr5.B(k02.N(l68.m(ll5Var, 32.0f), aq5Var, 0.0f, 0.0f, b33Var, 48, 6), hk7.a);
            boolean zG = b33Var.g(vmVarA);
            Object objP4 = b33Var.P();
            if (zG || objP4 == zh0Var3) {
                objP4 = new lq(vmVarA, (byte) 10);
                b33Var.k0(objP4);
            }
            ll5 ll5VarY = eh9.Y(y06.K(ll5VarB, (h13) objP4), aq5Var, null, z4, null, new zi7(0), f13Var, 8);
            boolean zG2 = b33Var.g(strI);
            Object objP5 = b33Var.P();
            if (zG2 || objP5 == zh0Var3) {
                objP5 = new k52(strI, (byte) 16);
                b33Var.k0(objP5);
            }
            ll5 ll5VarB2 = nw7.b(ll5VarY, false, (h13) objP5);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarB2);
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
            nl8.B(b33Var, t.M0, ll5VarB3);
            if (i3 > 0) {
                b33Var.b0(-780850026);
                z69.b(String.valueOf(i3), null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(i89.b)).j, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 0, 131066);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                b33Var.b0(-780722926);
                fi3.a(z2 ? (hl3) ex0.b.getValue() : (hl3) ex0.a.getValue(), null, l68.m(il5.b, 18.0f), z4 ? k76Var.j : k76Var.g, b33Var, 432, 0);
                b33Var = b33Var;
                b33Var.q(false);
            }
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: im4
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ym4.q(j, z, z2, f13Var, ll5Var, (lf1) obj, o42.t0(i | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final void r(jx0 jx0Var, lf1 lf1Var, int i) {
        b33 b33Var;
        String strH;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-725302108);
        int i2 = (b33Var2.g(jx0Var) ? 4 : 2) | i;
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            gx0 gx0Var = jx0Var.a;
            String str = jx0Var.c;
            int iOrdinal = gx0Var.ordinal();
            if (iOrdinal == 0) {
                strH = um2.h(b33Var2, -1230619572, R.string.live_chat_today, b33Var2, false);
            } else if (iOrdinal != 1) {
                b33Var2.b0(-1230614872);
                b33Var2.q(false);
                strH = jx0Var.b;
            } else {
                strH = um2.h(b33Var2, -1230616976, R.string.live_chat_yesterday, b33Var2, false);
            }
            boolean zG = b33Var2.g(strH) | b33Var2.g(str);
            Object objP = b33Var2.P();
            if (zG || objP == kf1.a) {
                ap apVar = new ap();
                int iG = apVar.g(new ke8(0L, 0L, ax2.k0, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, (l49) null, (g08) null, 65531));
                try {
                    apVar.c(strH);
                    apVar.e(iG);
                    apVar.X.append(' ');
                    apVar.c(str);
                    objP = apVar.h();
                    b33Var2.k0(objP);
                } catch (Throwable th) {
                    apVar.e(iG);
                    throw th;
                }
            }
            b33Var = b33Var2;
            z69.c((cp) objP, rr5.j0(l68.f(il5.b, 1.0f), 0.0f, 18.0f, 0.0f, 8.0f, 5), k76Var.g, 0L, 0L, new k39(3), 0L, 0, false, 1, 0, null, null, b89.a(((dh9) b33Var2.k(i89.b)).j, 0L, hk8.g(11.5d), ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, 48, 24576, 244728);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w0(jx0Var, i, (byte) 23);
        }
    }

    public static final long s(lf1 lf1Var) {
        rb2 rb2Var = i89.a;
        b33 b33Var = (b33) lf1Var;
        return p81.c(((k76) b33Var.k(rb2Var)).e, ((k76) b33Var.k(rb2Var)).n ? 0.16f : 0.2f);
    }

    public static final long t(lf1 lf1Var) {
        long j;
        float f;
        if (((k76) ((b33) lf1Var).k(i89.a)).n) {
            j = -4294967296L;
            f = 0.07f;
        } else {
            j = -72057594037927936L;
            f = 0.04f;
        }
        return p81.c(j, f);
    }

    public static final void u(Context context, im1 im1Var, h13 h13Var) {
        rr5.Y(im1Var, null, null, new kh1(h13Var, context, null, (byte) 27), 3);
    }

    public static final ll5 v(ll5 ll5Var, vl4 vl4Var, xk7 xk7Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(-346112812);
        if (xk7Var == null || rp8.e0(vl4Var.a)) {
            b33Var.q(false);
            return ll5Var;
        }
        String strI = un9.i(R.string.live_chat_open_profile, b33Var);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = fo0.h(b33Var);
        }
        aq5 aq5Var = (aq5) objP;
        zi7 zi7Var = new zi7(0);
        boolean z = true;
        boolean z2 = (((i & 896) ^ 384) > 256 && b33Var.g(xk7Var)) || (i & 384) == 256;
        if ((((i & 112) ^ 48) <= 32 || !b33Var.i(vl4Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objP2 = b33Var.P();
        if (z3 || objP2 == zh0Var) {
            objP2 = new ra4(xk7Var, vl4Var, (byte) 11);
            b33Var.k0(objP2);
        }
        ll5 ll5VarA0 = eh9.a0(ll5Var, aq5Var, null, false, strI, zi7Var, f13Var, (f13) objP2, 420);
        b33Var.q(false);
        return ll5VarA0;
    }
}
