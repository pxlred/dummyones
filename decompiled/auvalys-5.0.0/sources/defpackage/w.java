package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.widget.RemoteViews;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ w(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object A(Object obj, Object obj2, Object obj3) {
        v66 v66Var = (v66) this.Y;
        y64 y64Var = (y64) this.Z;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        float fFloatValue3 = ((Float) obj3).floatValue();
        boolean z = x32.z(v66Var, fFloatValue);
        if (v66Var.m().e != q26.X && y64Var != y64.X) {
            z = !z;
        }
        int i = v66Var.m().b;
        float fM = i == 0 ? 0.0f : x32.m(v66Var) / i;
        float f = fM - ((int) fM);
        char c = Math.abs(fFloatValue) >= v66Var.n.D0(400.0f) ? fFloatValue > 0.0f ? (char) 1 : (char) 2 : (char) 0;
        if (c == 0) {
            if (Math.abs(f) <= 0.5f) {
                float fAbs = Math.abs(fM);
                r02 r02Var = v66Var.n;
                j3 j3Var = w66.a;
                if (fAbs < Math.abs(Math.min(r02Var.D0(56.0f), v66Var.o() / 2.0f) / v66Var.o()) ? Math.abs(fFloatValue2) >= Math.abs(fFloatValue3) : !z) {
                }
            } else if (z) {
                fFloatValue2 = fFloatValue3;
            }
        } else if (c != 1) {
            if (c != 2) {
                fFloatValue2 = 0.0f;
            }
        }
        return Float.valueOf(fFloatValue2);
    }

    private final Object B(Object obj, Object obj2, Object obj3) {
        a86 a86Var = (a86) this.Y;
        b86 b86Var = (b86) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            String strJ = um2.j(un9.i(R.string.playback_tempo, b33Var), "  ", String.format(Locale.ROOT, "%.2fx", Arrays.copyOf(new Object[]{Float.valueOf(a86Var.h())}, 1)));
            rb2 rb2Var = i89.b;
            b89 b89Var = ((dh9) b33Var.k(rb2Var)).c;
            rb2 rb2Var2 = i89.a;
            z69.b(strJ, null, ((k76) b33Var.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, 0, 0, 131066);
            float fH = a86Var.h();
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new m22(a86Var, (byte) 9);
                b33Var.k0(objP);
            }
            rw.b(fH, (h13) objP, null, new x31(0.25f, 2.0f), 34, false, null, 0L, 0L, 0L, b33Var, 24624, 4068);
            d6.j(b33Var, l68.h(il5.b, 8.0f));
            z69.b(um2.j(un9.i(R.string.playback_pitch, b33Var), "  ", un9.j(R.string.playback_semitones, new Object[]{b86Var.h() > 0 ? u06.k(b86Var.h(), "+") : String.valueOf(b86Var.h())}, b33Var)), null, ((k76) b33Var.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).c, b33Var, 0, 0, 131066);
            float fH2 = b86Var.h();
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new yn1(b86Var, (byte) 5);
                b33Var.k0(objP2);
            }
            rw.b(fH2, (h13) objP2, null, new x31(-12.0f, 12.0f), 23, false, null, 0L, 0L, 0L, b33Var, 24624, 4068);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object C(Object obj, Object obj2, Object obj3) {
        th6 th6Var = (th6) this.Y;
        pj8 pj8Var = (pj8) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            il5 il5Var = il5.b;
            de0.a(bi1.h(l68.h(l68.f(il5Var, 1.0f), n62.I(b33Var)), ((k76) b33Var.k(i89.a)).n ? -9199635401877225472L : 5565389497983565824L, oz.z), b33Var, 0);
            qv3.h(d6.Z(il5Var), rw.Y(582681031, new bo4(th6Var, pj8Var, (byte) 21), b33Var), b33Var, 54, 0);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object D(Object obj, Object obj2, Object obj3) {
        zq5 zq5Var = (zq5) this.Y;
        it6 it6Var = (it6) this.Z;
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        zq5Var.setValue((am8) obj3);
        if (str != null) {
            it6Var.getClass();
            it6Var.S.remove(str);
            it6Var.T.remove(str);
            it6Var.s.remove(str);
            it6Var.N();
            if (zBooleanValue) {
                it6Var.J(str);
            } else {
                it6Var.E(it6Var.s());
                it6Var.R();
            }
        }
        return dj9.a;
    }

    private final Object E(Object obj, Object obj2, Object obj3) {
        Float f = (Float) this.Y;
        String str = (String) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((la1) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            a52.k(f, b33Var, 0);
            if (str != null) {
                b33Var.b0(2069916182);
                il5 il5Var = il5.b;
                d6.j(b33Var, l68.h(il5Var, 8.0f));
                z69.b(str, l68.f(il5Var, 1.0f), ((k76) b33Var.k(i89.a)).f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(i89.b)).e, 0L, 0L, null, null, null, "tnum", 0L, null, 0, 0L, null, 0, 16777151), b33Var, 48, 0, 130040);
                b33Var.q(false);
            } else {
                b33Var.b0(2070225624);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object F(Object obj, Object obj2, Object obj3) {
        b86 b86Var = (b86) this.Y;
        int[] iArr = (int[]) this.Z;
        e85 e85Var = (e85) obj;
        x75 x75Var = (x75) obj2;
        qi1 qi1Var = (qi1) obj3;
        e85Var.getClass();
        x75Var.getClass();
        int iH = b86Var.h();
        iArr[0] = qi1.g(qi1Var.a);
        long j = qi1Var.a;
        int iG = qi1.g(j);
        long j2 = qi1Var.a;
        he2 he2Var = he2.X;
        if (iH < iG) {
            return e85Var.c0(qi1.h(j), qi1.g(j), he2Var, new z0(x75Var.S(qi1.a(0, 0, 0, iH < 0 ? 0 : iH, 3, j2)), (byte) 20));
        }
        ud6 ud6VarS = x75Var.S(j2);
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2Var, new z0(ud6VarS, (byte) 19));
    }

    private final Object G(Object obj, Object obj2, Object obj3) {
        ta7 ta7Var = (ta7) this.Y;
        f13 f13Var = (f13) this.Z;
        o94 o94Var = (o94) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        o94Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(o94Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            eh9.A(ta7Var, eh9.P(60, 48, b33Var, o94.a(o94Var, il5.b)), f13Var, b33Var, ta7.h);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        long j;
        h13 h13Var = (h13) this.Y;
        oe9 oe9Var = (oe9) this.Z;
        e85 e85Var = (e85) obj;
        ud6 ud6VarS = ((x75) obj2).S(((qi1) obj3).a);
        if (!e85Var.y0() || ((Boolean) h13Var.b(oe9Var.d.getValue())).booleanValue()) {
            j = (ud6VarS.X << 32) | (ud6VarS.Y & 4294967295L);
        } else {
            j = 0;
        }
        return e85Var.c0((int) (j >> 32), (int) (j & 4294967295L), he2.X, new z0(ud6VarS, (byte) 2));
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        Throwable th = (Throwable) this.Y;
        uv uvVar = (uv) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        byte b = 1;
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean zI = b33Var.i(uvVar);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new qu(uvVar, b);
                b33Var.k0(objP);
            }
            r55.p(th, (f13) objP, null, b33Var, 0);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        m38 m38Var = (m38) this.Y;
        f13 f13Var = (f13) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            String str = m38Var.a;
            if (str == null) {
                b33Var.b0(2013985877);
            } else {
                b33Var.b0(2013985878);
                gf8.w(str, null, null, null, f13Var, b33Var, 0, 30);
            }
            b33Var.q(false);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object i(Object obj, Object obj2, Object obj3) {
        h13 h13Var = (h13) this.Y;
        uj1 uj1Var = (uj1) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new wj1();
                b33Var.k0(objP);
            }
            wj1 wj1Var = (wj1) objP;
            wj1Var.a.clear();
            h13Var.b(wj1Var);
            wj1Var.a(uj1Var, b33Var, 0);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object o(Object obj, Object obj2, Object obj3) {
        lo1 lo1Var = (lo1) this.Y;
        String str = (String) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((jo) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            il5 il5Var = il5.b;
            ll5 ll5VarB = bi1.B(b33Var, il5Var);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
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
            de0.a(bi1.h(l68.h(l68.f(rr5.h0(il5Var, 16.0f, 0.0f, 2), 1.0f), 1.0f), lo1Var.g, oz.z), b33Var, 0);
            ll5 ll5VarG0 = rr5.g0(st3.N(l68.j(l68.f(il5Var, 1.0f), 0.0f, 280.0f, 1), st3.E(b33Var), false, 14), 16.0f, 12.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarG0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            s22.e(null, rw.Y(-2021414732, new i(lo1Var, str, (byte) 28), b33Var), b33Var, 48);
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object p(Object obj, Object obj2, Object obj3) {
        zq5 zq5Var = (zq5) this.Y;
        String str = (String) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        byte b = 0;
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            fk7 fk7VarB = hk7.b(24.0f);
            il5 il5Var = il5.b;
            ll5 ll5VarB = rr5.B(t32.o(l68.h(l68.f(rr5.h0(il5Var, 16.0f, 0.0f, 2), 1.0f), 66.5f), fk7VarB, b33Var, 2), fk7VarB);
            boolean zG = b33Var.g(zq5Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                objP = new yh2(zq5Var, b);
                b33Var.k0(objP);
            }
            ll5 ll5VarH0 = rr5.h0(eh9.Z(ll5VarB, false, null, null, (f13) objP, 15), 20.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z = b33Var.T;
            do3 do3Var = p74.W0;
            if (z) {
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
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            ll5 ll5VarC0 = sg0.c0(new e84(1.0f, true), 0.0f, 1.0f, 1);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarC0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, ka1VarA);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB3);
            String strI = un9.i(R.string.sound_eq_use, b33Var);
            b89 b89VarQ = am7.q(b33Var);
            rb2 rb2Var = i89.a;
            z69.b(strI, null, ((k76) b33Var.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89VarQ, b33Var, 0, 0, 131066);
            z69.b(str, sg0.c0(il5Var, 0.0f, -2.2f, 1), ((k76) b33Var.k(rb2Var)).f, 0L, null, 0L, null, 0L, 2, false, 1, 0, am7.p(b33Var), b33Var, 0, 24960, 110584);
            b33Var.q(true);
            boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new ah2((byte) 8);
                b33Var.k0(objP2);
            }
            rw.c(zBooleanValue, (h13) objP2, false, null, b33Var, 48, 12);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object q(Object obj, Object obj2, Object obj3) {
        Object obj4 = (ny0) this.Y;
        Object obj5 = (bq) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            ll5 ll5VarH0 = rr5.h0(st3.G(l68.f(il5.b, 1.0f), st3.E(b33Var), true, false), 20.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.t0, b33Var, 54);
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
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            b33Var.b0(-781767881);
            for (ny0 ny0Var : (List) be3.e.getValue()) {
                String str = ny0Var.a;
                boolean zEquals = ny0Var.equals(obj4);
                boolean zI = b33Var.i(obj5) | b33Var.i(ny0Var) | b33Var.i(obj4);
                Object objP = b33Var.P();
                if (zI || objP == kf1.a) {
                    objP = new eb(obj5, (Object) ny0Var, obj4, (byte) 24);
                    b33Var.k0(objP);
                }
                gf8.B(str, zEquals, null, (f13) objP, b33Var, 0);
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object r(Object obj, Object obj2, Object obj3) {
        xb8 xb8Var = (xb8) this.Y;
        String str = (String) this.Z;
        ll5 ll5Var = (ll5) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ll5Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(ll5Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            o42.g(xb8Var.h, ll5Var, hk7.b(10.0f), str, false, b33Var, (iIntValue << 3) & 112, 16);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        ce1 ce1Var = (ce1) this.Y;
        x13 x13Var = (x13) this.Z;
        oe0 oe0Var = (oe0) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        oe0Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(oe0Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            ce1Var.d(oe0Var.b(), b33Var, 0);
            x13Var.d(oe0Var, b33Var, Integer.valueOf(iIntValue & 14));
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        g76[] g76VarArr = (g76[]) this.Y;
        final qf1 qf1Var = (qf1) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((jo) obj).getClass();
        final byte b = 1;
        final byte b2 = 0;
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            g76 g76Var = g76VarArr[0];
            if (g76Var == null) {
                b33Var.b0(-205491230);
                b33Var.q(false);
            } else {
                b33Var.b0(-205491229);
                boolean zBooleanValue = ((Boolean) g76Var.X).booleanValue();
                yp4 yp4Var = (yp4) g76Var.Y;
                zh0 zh0Var = kf1.a;
                if (zBooleanValue) {
                    b33Var.b0(-1704069329);
                    String strI = un9.i(R.string.live_chat_editing, b33Var);
                    String str = yp4Var.d;
                    e86 e86Var = di3.a;
                    hl3 hl3VarF = wl1.f(null, "edit");
                    boolean zG = b33Var.g(qf1Var);
                    Object objP = b33Var.P();
                    if (zG || objP == zh0Var) {
                        objP = new f13() { // from class: hm4
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b3 = b2;
                                dj9 dj9Var = dj9.a;
                                qf1 qf1Var2 = qf1Var;
                                switch (b3) {
                                    case 0:
                                        qf1Var2.a(true);
                                        break;
                                    default:
                                        qf1Var2.b.setValue(null);
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        b33Var.k0(objP);
                    }
                    ym4.a(0, b33Var, (f13) objP, hl3VarF, strI, str);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-1703927039);
                    vl4 vl4Var = yp4Var.c;
                    String str2 = vl4Var.b;
                    if (str2 == null) {
                        str2 = vl4Var.c;
                    }
                    String strJ = un9.j(R.string.live_chat_reply_to, new Object[]{str2}, b33Var);
                    String str3 = yp4Var.d;
                    gp4 gp4VarP0 = s38.P0(yp4Var);
                    ps3 ps3Var = lx0.a;
                    if (gp4VarP0 != null && rp8.e0(str3)) {
                        str3 = gp4VarP0.b;
                    }
                    String strC = lx0.c(str3);
                    boolean zG2 = b33Var.g(qf1Var);
                    Object objP2 = b33Var.P();
                    if (zG2 || objP2 == zh0Var) {
                        objP2 = new f13() { // from class: hm4
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b3 = b;
                                dj9 dj9Var = dj9.a;
                                qf1 qf1Var2 = qf1Var;
                                switch (b3) {
                                    case 0:
                                        qf1Var2.a(true);
                                        break;
                                    default:
                                        qf1Var2.b.setValue(null);
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        b33Var.k0(objP2);
                    }
                    ym4.a(384, b33Var, (f13) objP2, null, strJ, strC);
                    b33Var.q(false);
                }
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        b17 b17Var = (b17) this.Y;
        zq5 zq5Var = (zq5) this.Z;
        oe0 oe0Var = (oe0) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        oe0Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(oe0Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            s07.a.a(b17Var, ((Boolean) zq5Var.getValue()).booleanValue(), oe0Var.a(il5.b, t.k0), 0L, 0L, 0.0f, b33Var, 1572864);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        fk6 fk6Var = (fk6) this.Y;
        String str = (String) this.Z;
        ll5 ll5Var = (ll5) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ll5Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(ll5Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            o42.g(fk6Var.d, ll5Var, hk7.b(0.0f), str, false, b33Var, (iIntValue << 3) & 112, 16);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        String str = (String) this.Y;
        pj8 pj8Var = (pj8) this.Z;
        ll5 ll5Var = (ll5) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ll5Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(ll5Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            o42.g((String) ((List) pj8Var.getValue()).get(0), ll5Var, hk7.b(0.0f), str, false, b33Var, (iIntValue << 3) & 112, 16);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object x(Object obj, Object obj2, Object obj3) {
        g80 g80Var = (g80) this.Y;
        h80 h80Var = (h80) this.Z;
        qe0 qe0Var = (qe0) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        qe0Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(qe0Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            l6a.e(g80Var != null ? g80Var.a : null, null, rw.h0(900, 0, null, 6), "cover", rw.Y(-2019446183, new re3(((float) Math.sqrt((qe0Var.c() * qe0Var.c()) + (qe0Var.d() * qe0Var.d()))) + 0.0f, h80Var), b33Var), b33Var, 28032, 2);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object y(Object obj, Object obj2, Object obj3) {
        oh5 oh5Var = (oh5) this.Y;
        ce1 ce1Var = (ce1) this.Z;
        la1 la1Var = (la1) obj;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        la1Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((b33) lf1Var).g(la1Var) ? 4 : 2;
        }
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 19) != 18)) {
            st3.d(qv3.b.a(oh5Var), rw.Y(619653916, new bo4(ce1Var, la1Var, (byte) 16), b33Var), b33Var, 56);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    private final Object z(Object obj, Object obj2, Object obj3) {
        String strJ;
        List list = (List) this.Y;
        pj8 pj8Var = (pj8) this.Z;
        lf1 lf1Var = (lf1) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((o94) obj).getClass();
        b33 b33Var = (b33) lf1Var;
        if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(l68.f(il5Var, 1.0f), 20.0f, 8.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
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
            String strH = un9.h(R.plurals.library_n_songs, list.size(), new Object[]{Integer.valueOf(list.size())}, b33Var);
            rb2 rb2Var = i89.b;
            b89 b89Var = ((dh9) b33Var.k(rb2Var)).b;
            rb2 rb2Var2 = i89.a;
            z69.b(strH, null, ((k76) b33Var.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, 0, 0, 131066);
            ip7 ip7Var = (ip7) pj8Var.getValue();
            ip7Var.getClass();
            if (ip7Var.equals(gp7.a)) {
                b33Var.b0(30523936);
                b33Var.q(false);
                strJ = null;
            } else if (ip7Var instanceof hp7) {
                b33Var.b0(2079195889);
                strJ = un9.j(R.string.local_scanning, new Object[]{Integer.valueOf(((hp7) ip7Var).a)}, b33Var);
                b33Var.q(false);
            } else if (ip7Var.equals(fp7.a)) {
                strJ = um2.h(b33Var, 2079198471, R.string.local_scan_failed, b33Var, false);
            } else {
                if (!(ip7Var instanceof ep7)) {
                    throw yf9.c(b33Var, 2079193617, false);
                }
                b33Var.b0(2079200803);
                ep7 ep7Var = (ep7) ip7Var;
                strJ = un9.j(R.string.local_scan_result, new Object[]{Integer.valueOf(ep7Var.a), Integer.valueOf(ep7Var.b)}, b33Var);
                b33Var.q(false);
            }
            if (strJ == null) {
                b33Var.b0(-534629666);
            } else {
                b33Var.b0(-534629665);
                String str = strJ;
                z69.b(str, rr5.j0(il5Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), ((k76) b33Var.k(rb2Var2)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).e, b33Var, 48, 0, 131064);
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        return dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:263:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0902  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x091a  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0a24  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0a4b  */
    @Override // defpackage.x13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Object obj, Object obj2, Object obj3) {
        do3 do3Var;
        float f;
        e86 e86Var;
        float f2;
        it6 it6Var;
        boolean z;
        ym5 ym5Var;
        float f3;
        lj3 lj3Var;
        boolean z2;
        float f4;
        boolean zI;
        Object objP;
        hl3 hl3Var;
        String str;
        a28 a28Var;
        boolean z3;
        byte b;
        int i;
        byte b2 = this.X;
        byte b3 = 3;
        do3 do3Var2 = p74.W0;
        il5 il5Var = il5.b;
        zh0 zh0Var = kf1.a;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        byte b4 = 0;
        switch (b2) {
            case 0:
                k76 k76Var = (k76) obj5;
                Context context = (Context) obj4;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ll5 ll5VarF = l68.f(il5Var, 1.0f);
                    ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var, 48);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var2);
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
                    ll5 ll5VarB2 = rr5.B(oz.X(l68.f(il5Var, 0.86f), 1.0f, false), hk7.b(24.0f));
                    bf3 bf3Var = oz.z;
                    ll5 ll5VarF0 = rr5.f0(bi1.h(ll5VarB2, -4294967296L, bf3Var), 12.0f);
                    b85 b85VarC = de0.c(t.j0, false);
                    int iHashCode2 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM2 = b33Var.m();
                    ll5 ll5VarB3 = bi1.B(b33Var, ll5VarF0);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var2);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, b85VarC);
                    nl8.B(b33Var, ne1Var2, sb6VarM2);
                    fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB3);
                    o32.c(o42.i0(R.drawable.qris, b33Var), un9.i(R.string.look_qris, b33Var), l68.c, null, null, 0.0f, b33Var, 392, 120);
                    wl1.v(b33Var, true, il5Var, 10.0f, b33Var);
                    String strI = un9.i(R.string.look_merchant, b33Var);
                    rb2 rb2Var = i89.b;
                    z69.b(strI, null, k76Var.f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).j, b33Var, 0, 0, 131066);
                    z69.b("DAPSTORE", null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(rb2Var)).b, 0L, hk8.h(20), ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var, 6, 0, 131066);
                    String strK = wl1.k(6.0f, R.string.look_qris_hint, b33Var, b33Var, il5Var);
                    b89 b89Var = ((dh9) b33Var.k(rb2Var)).e;
                    ax2 ax2Var = ax2.i0;
                    z69.b(strK, null, k76Var.f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, b89.a(b89Var, 0L, 0L, ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 0, 130042);
                    ll5 ll5VarH = wl1.h(il5Var, 14.0f, b33Var, il5Var, 1.0f);
                    el7 el7VarA = cl7.a(new ys(10.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
                    int iHashCode3 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM3 = b33Var.m();
                    ll5 ll5VarB4 = bi1.B(b33Var, ll5VarH);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var2);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, el7VarA);
                    nl8.B(b33Var, ne1Var2, sb6VarM3);
                    fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB4);
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    ll5 ll5VarJ = bi1.j(rr5.B(l68.h(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 46.0f), hk7.a(50)), 1.0f, k76Var.g, hk7.a(50));
                    boolean zI2 = b33Var.i(context);
                    Object objP2 = b33Var.P();
                    if (zI2 || objP2 == zh0Var) {
                        objP2 = new l(context, (byte) 3);
                        b33Var.k0(objP2);
                    }
                    ll5 ll5VarZ = eh9.Z(ll5VarJ, false, null, null, (f13) objP2, 15);
                    nb0 nb0Var = t.n0;
                    b85 b85VarC2 = de0.c(nb0Var, false);
                    int iHashCode4 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM4 = b33Var.m();
                    ll5 ll5VarB5 = bi1.B(b33Var, ll5VarZ);
                    b33Var.e0();
                    if (b33Var.T) {
                        do3Var = do3Var2;
                        b33Var.l(do3Var);
                    } else {
                        do3Var = do3Var2;
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, b85VarC2);
                    nl8.B(b33Var, ne1Var2, sb6VarM4);
                    fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB5);
                    z69.b(un9.i(R.string.look_save_qris, b33Var), null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).k, b33Var, 0, 0, 131066);
                    b33Var.q(true);
                    if (1.0f <= 0.0d) {
                        eq3.a("invalid weight; must be greater than zero");
                    }
                    ll5 ll5VarH2 = bi1.h(rr5.B(l68.h(new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 46.0f), hk7.a(50)), k76Var.h, bf3Var);
                    boolean zI3 = b33Var.i(context);
                    Object objP3 = b33Var.P();
                    if (zI3 || objP3 == zh0Var) {
                        objP3 = new l(context, (byte) 2);
                        b33Var.k0(objP3);
                    }
                    ll5 ll5VarZ2 = eh9.Z(ll5VarH2, false, null, null, (f13) objP3, 15);
                    b85 b85VarC3 = de0.c(nb0Var, false);
                    int iHashCode5 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM5 = b33Var.m();
                    ll5 ll5VarB6 = bi1.B(b33Var, ll5VarZ2);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, b85VarC3);
                    nl8.B(b33Var, ne1Var2, sb6VarM5);
                    fo0.t(iHashCode5, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB6);
                    z69.b(un9.i(R.string.look_share, b33Var), null, k76Var.j, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(rb2Var)).k, b33Var, 0, 0, 131066);
                    b33Var.q(true);
                    b33Var.q(true);
                    d6.j(b33Var, l68.h(il5Var, 12.0f));
                    z69.b(un9.i(R.string.look_support_note, b33Var), null, k76Var.g, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, b89.a(((dh9) b33Var.k(rb2Var)).j, 0L, 0L, ax2Var, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 0, 130042);
                    b33Var.q(true);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                fp6 fp6Var = (fp6) obj5;
                it6 it6Var2 = (it6) obj4;
                qe0 qe0Var = (qe0) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                qe0Var.getClass();
                long j = qe0Var.b;
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(qe0Var) ? (byte) 4 : (byte) 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    float fH = qi1.h(j);
                    float fG = qi1.g(j);
                    or6 or6Var = fp6Var.a;
                    short s = or6Var.X;
                    short s2 = or6Var.X;
                    short s3 = or6Var.Y;
                    float fMin = Math.min(fH / s, fG / s3);
                    float f5 = s2 * fMin;
                    float f6 = s3 * fMin;
                    float f7 = (fH - f5) / 2.0f;
                    float f8 = (fG - f6) / 2.0f;
                    float fG2 = ((cu9) b33Var2.k(jg1.v)).g();
                    r02 r02Var = (r02) b33Var2.k(jg1.i);
                    mp2 mp2Var = l68.c;
                    Object[] objArr = {Integer.valueOf(s2), Integer.valueOf(s3), Float.valueOf(fMin)};
                    boolean zI4 = b33Var2.i(it6Var2) | b33Var2.d(f7) | b33Var2.d(fMin) | b33Var2.d(f8) | b33Var2.d(fG2);
                    Object objP4 = b33Var2.P();
                    if (zI4 || objP4 == zh0Var) {
                        objP4 = new kr6(it6Var2, fG2, f7, fMin, f8);
                        f = fMin;
                        b33Var2.k0(objP4);
                    } else {
                        f = fMin;
                    }
                    jn6 jn6Var = xt8.a;
                    ll5 ll5VarC = mp2Var.c(new wt8(null, null, objArr, (PointerInputEventHandler) objP4, 3));
                    b85 b85VarC4 = de0.c(t.j0, false);
                    int iHashCode6 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM6 = b33Var2.m();
                    ll5 ll5VarB7 = bi1.B(b33Var2, ll5VarC);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var2);
                    } else {
                        b33Var2.n0();
                    }
                    ne1 ne1Var5 = t.O0;
                    nl8.B(b33Var2, ne1Var5, b85VarC4);
                    ne1 ne1Var6 = t.N0;
                    nl8.B(b33Var2, ne1Var6, sb6VarM6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode6);
                    ne1 ne1Var7 = t.P0;
                    nl8.B(b33Var2, ne1Var7, numValueOf2);
                    nl8.y(b33Var2);
                    ne1 ne1Var8 = t.M0;
                    nl8.B(b33Var2, ne1Var8, ll5VarB7);
                    ll5 ll5VarB8 = rr5.B(l68.n(sg0.b0(il5Var, r02Var.n0(f7), r02Var.n0(f8)), r02Var.n0(f5), r02Var.n0(f6)), hk7.b(10.0f));
                    e86 e86Var2 = it6Var2.w;
                    e86 e86Var3 = it6Var2.x;
                    ym5 ym5Var2 = (ym5) e86Var2.getValue();
                    cs6 cs6Var = fp6Var.n;
                    if (ym5Var2 == null || !ym5Var2.d || cs6Var == null) {
                        e86Var = e86Var3;
                        f2 = f5;
                        it6Var = it6Var2;
                        z = false;
                        ym5Var = ym5Var2;
                    } else if (fp6Var.f == j80.Y) {
                        b33Var2.b0(102363976);
                        n72.d(it6Var2, cs6Var, ym5Var2, f, ll5VarB8, b33Var2, 520);
                        e86Var = e86Var3;
                        f2 = f5;
                        it6Var = it6Var2;
                        ym5Var = ym5Var2;
                        b33Var2.q(false);
                        f3 = f;
                        lj3Var = ym5Var == null ? ym5Var.a : (lj3) it6Var.j.getValue();
                        if (lj3Var == null) {
                            b33Var2.b0(102522169);
                            o32.d(lj3Var, ll5VarB8, kj1.e, b33Var2, 24624, 232);
                            z2 = false;
                        } else {
                            z2 = false;
                            b33Var2.b0(102613464);
                        }
                        b33Var2.q(z2);
                        e86 e86Var4 = hb6.a;
                        if (hb6.a().e || fp6Var.c.isEmpty()) {
                            b33Var2.b0(103319768);
                            b33Var2.q(false);
                        } else {
                            b33Var2.b0(102743168);
                            ll5 ll5VarH3 = bi1.h(rr5.B(l68.m(sg0.b0(il5Var, (r02Var.n0(f7 + f2) - 44.0f) + 0.0f, r02Var.n0(f8) + 8.0f + 0.0f), 36.0f), hk7.a(50)), 7349874591868649472L, oz.z);
                            boolean zI5 = b33Var2.i(it6Var);
                            Object objP5 = b33Var2.P();
                            if (zI5 || objP5 == zh0Var) {
                                objP5 = new ir6(0, it6Var, it6.class, "toggleMotion", "toggleMotion()V", 0, (byte) 1);
                                b33Var2.k0(objP5);
                            }
                            ll5 ll5VarZ3 = eh9.Z(ll5VarH3, false, null, null, (f13) ((h23) objP5), 15);
                            b85 b85VarC5 = de0.c(t.n0, false);
                            int iHashCode7 = Long.hashCode(b33Var2.U);
                            sb6 sb6VarM7 = b33Var2.m();
                            ll5 ll5VarB9 = bi1.B(b33Var2, ll5VarZ3);
                            b33Var2.e0();
                            if (b33Var2.T) {
                                b33Var2.l(do3Var2);
                            } else {
                                b33Var2.n0();
                            }
                            nl8.B(b33Var2, ne1Var5, b85VarC5);
                            nl8.B(b33Var2, ne1Var6, sb6VarM7);
                            fo0.t(iHashCode7, b33Var2, ne1Var7, b33Var2);
                            nl8.B(b33Var2, ne1Var8, ll5VarB9);
                            if (((Boolean) e86Var.getValue()).booleanValue()) {
                                hl3Var = tq1.g;
                                e86 e86Var5 = di3.a;
                                str = "play";
                            } else {
                                hl3Var = tq1.h;
                                e86 e86Var6 = di3.a;
                                str = "pause";
                            }
                            fi3.a(wl1.f(hl3Var, str), un9.i(((Boolean) e86Var.getValue()).booleanValue() ? R.string.poster_motion_play : R.string.poster_motion_pause, b33Var2), l68.m(il5Var, 18.0f), -4294967296L, b33Var2, 3456, 0);
                            b33Var2.q(true);
                            b33Var2.q(false);
                        }
                        f4 = f3;
                        zI = b33Var2.i(it6Var) | b33Var2.d(f7) | b33Var2.d(f4) | b33Var2.d(f8);
                        objP = b33Var2.P();
                        if (!zI || objP == zh0Var) {
                            objP = new xi6(it6Var, f7, f4, f8);
                            b33Var2.k0(objP);
                        }
                        l80.a(mp2Var, (h13) objP, b33Var2, 6);
                        b33Var2.q(true);
                    } else {
                        e86Var = e86Var3;
                        f2 = f5;
                        it6Var = it6Var2;
                        ym5Var = ym5Var2;
                        z = false;
                    }
                    f3 = f;
                    b33Var2.b0(102440856);
                    b33Var2.q(z);
                    lj3Var = ym5Var == null ? ym5Var.a : (lj3) it6Var.j.getValue();
                    if (lj3Var == null) {
                    }
                    b33Var2.q(z2);
                    e86 e86Var42 = hb6.a;
                    if (hb6.a().e) {
                        b33Var2.b0(103319768);
                        b33Var2.q(false);
                        f4 = f3;
                        zI = b33Var2.i(it6Var) | b33Var2.d(f7) | b33Var2.d(f4) | b33Var2.d(f8);
                        objP = b33Var2.P();
                        if (!zI) {
                            objP = new xi6(it6Var, f7, f4, f8);
                            b33Var2.k0(objP);
                            l80.a(mp2Var, (h13) objP, b33Var2, 6);
                            b33Var2.q(true);
                        }
                    }
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 2:
                a28 a28Var2 = (a28) obj5;
                f13 f13Var = (f13) obj4;
                qe0 qe0Var2 = (qe0) obj;
                lf1 lf1Var3 = (lf1) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                us usVar = rw.c;
                qe0Var2.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((b33) lf1Var3).g(qe0Var2) ? (byte) 4 : (byte) 2;
                }
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    float fC = (qe0Var2.c() * 0.44f) + 0.0f;
                    mp2 mp2Var2 = l68.c;
                    vs vsVar = rw.e;
                    lb0 lb0Var = t.v0;
                    ka1 ka1VarA2 = ia1.a(vsVar, lb0Var, b33Var3, 0);
                    int iHashCode8 = Long.hashCode(b33Var3.U);
                    sb6 sb6VarM8 = b33Var3.m();
                    ll5 ll5VarB10 = bi1.B(b33Var3, mp2Var2);
                    ff1.l.getClass();
                    b33Var3.e0();
                    if (b33Var3.T) {
                        b33Var3.l(do3Var2);
                    } else {
                        b33Var3.n0();
                    }
                    ne1 ne1Var9 = t.O0;
                    nl8.B(b33Var3, ne1Var9, ka1VarA2);
                    ne1 ne1Var10 = t.N0;
                    nl8.B(b33Var3, ne1Var10, sb6VarM8);
                    Integer numValueOf3 = Integer.valueOf(iHashCode8);
                    ne1 ne1Var11 = t.P0;
                    nl8.B(b33Var3, ne1Var11, numValueOf3);
                    nl8.y(b33Var3);
                    ne1 ne1Var12 = t.M0;
                    nl8.B(b33Var3, ne1Var12, ll5VarB10);
                    st3.c(l68.f(new e84(1.0f, true), 1.0f), t.n0, rw.Y(-1013329442, new yf0((Object) a28Var2, (byte) 23), b33Var3), b33Var3, 3120, 4);
                    int iOrdinal = ((iq8) a28Var2.s.getValue()).ordinal();
                    if (iOrdinal == 0) {
                        b33Var3.b0(212239175);
                        if (a28Var2.f()) {
                            b33Var3.b0(-2071363523);
                            s38.j(a28Var2, fC, b33Var3, 0);
                        } else {
                            b33Var3.b0(212260410);
                        }
                        b33Var3.q(false);
                        ll5 ll5VarJ0 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13);
                        el7 el7VarA2 = cl7.a(usVar, t.t0, b33Var3, 48);
                        int iHashCode9 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM9 = b33Var3.m();
                        ll5 ll5VarB11 = bi1.B(b33Var3, ll5VarJ0);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(do3Var2);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var9, el7VarA2);
                        nl8.B(b33Var3, ne1Var10, sb6VarM9);
                        fo0.t(iHashCode9, b33Var3, ne1Var11, b33Var3);
                        nl8.B(b33Var3, ne1Var12, ll5VarB11);
                        eh9.K(f13Var, null, false, null, null, null, eh9.g, b33Var3, 805306368, 510);
                        d6.j(b33Var3, new e84(1.0f, true));
                        boolean zF = a28Var2.f();
                        boolean zI6 = b33Var3.i(a28Var2);
                        Object objP6 = b33Var3.P();
                        if (zI6 || objP6 == zh0Var) {
                            objP6 = new ir6(0, a28Var2, a28.class, "exportStill", "exportStill()V", 0, (byte) 9);
                            a28Var = a28Var2;
                            b33Var3.k0(objP6);
                        } else {
                            a28Var = a28Var2;
                        }
                        ah.f((f13) ((h23) objP6), null, zF, null, null, null, eh9.h, b33Var3, 1572864, 58);
                        boolean zF2 = a28Var.f();
                        boolean zI7 = b33Var3.i(a28Var);
                        Object objP7 = b33Var3.P();
                        if (zI7 || objP7 == zh0Var) {
                            objP7 = new ir6(0, a28Var, a28.class, "togglePreview", "togglePreview()V", 0, (byte) 10);
                            b33Var3.k0(objP7);
                        }
                        ah.f((f13) ((h23) objP7), null, zF2, null, null, null, rw.Y(1447512441, new x18(a28Var, (byte) 0), b33Var3), b33Var3, 1572864, 58);
                        String strN = fo0.n(6.0f, R.string.lyrics_video_make, b33Var3, b33Var3, il5Var);
                        boolean zF3 = a28Var.f();
                        boolean zI8 = b33Var3.i(a28Var);
                        Object objP8 = b33Var3.P();
                        if (zI8 || objP8 == zh0Var) {
                            ir6 ir6Var = new ir6(0, a28Var, a28.class, "export", "export()V", 0, (byte) 11);
                            b33Var3.k0(ir6Var);
                            objP8 = ir6Var;
                        }
                        d6.k(strN, zF3, (f13) ((h23) objP8), b33Var3, 0);
                        z3 = true;
                        b33Var3.q(true);
                        b33Var3.q(false);
                    } else if (iOrdinal == 1) {
                        b33Var3.b0(213429296);
                        ll5 ll5VarJ02 = rr5.j0(l68.f(il5Var, 1.0f), 0.0f, 16.0f, 0.0f, 0.0f, 13);
                        ka1 ka1VarA3 = ia1.a(vsVar, lb0Var, b33Var3, 0);
                        int iHashCode10 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM10 = b33Var3.m();
                        ll5 ll5VarB12 = bi1.B(b33Var3, ll5VarJ02);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(do3Var2);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var9, ka1VarA3);
                        nl8.B(b33Var3, ne1Var10, sb6VarM10);
                        fo0.t(iHashCode10, b33Var3, ne1Var11, b33Var3);
                        nl8.B(b33Var3, ne1Var12, ll5VarB12);
                        String strJ = un9.j(R.string.lyrics_video_progress, new Object[]{Integer.valueOf((int) (a28Var2.t.h() * 100.0f))}, b33Var3);
                        b89 b89Var2 = ((dh9) b33Var3.k(i89.b)).c;
                        rb2 rb2Var2 = i89.a;
                        z69.b(strJ, null, ((k76) b33Var3.k(rb2Var2)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var2, b33Var3, 0, 0, 131066);
                        boolean zI9 = b33Var3.i(a28Var2);
                        Object objP9 = b33Var3.P();
                        if (zI9 || objP9 == zh0Var) {
                            b = 1;
                            objP9 = new v18(a28Var2, b);
                            b33Var3.k0(objP9);
                        } else {
                            b = 1;
                        }
                        dz6.c((f13) objP9, rr5.h0(l68.f(il5Var, 1.0f), 0.0f, 10.0f, b), ((k76) b33Var3.k(rb2Var2)).h, ((k76) b33Var3.k(rb2Var2)).c, 0, 0.0f, null, b33Var3, 48, 112);
                        ll5 ll5VarF2 = l68.f(il5Var, 1.0f);
                        el7 el7VarA3 = cl7.a(usVar, t.s0, b33Var3, 0);
                        int iHashCode11 = Long.hashCode(b33Var3.U);
                        sb6 sb6VarM11 = b33Var3.m();
                        ll5 ll5VarB13 = bi1.B(b33Var3, ll5VarF2);
                        b33Var3.e0();
                        if (b33Var3.T) {
                            b33Var3.l(do3Var2);
                        } else {
                            b33Var3.n0();
                        }
                        nl8.B(b33Var3, ne1Var9, el7VarA3);
                        nl8.B(b33Var3, ne1Var10, sb6VarM11);
                        fo0.t(iHashCode11, b33Var3, ne1Var11, b33Var3);
                        nl8.B(b33Var3, ne1Var12, ll5VarB13);
                        d6.j(b33Var3, new e84(1.0f, true));
                        boolean zI10 = b33Var3.i(a28Var2);
                        Object objP10 = b33Var3.P();
                        if (zI10 || objP10 == zh0Var) {
                            ir6 ir6Var2 = new ir6(0, a28Var2, a28.class, "cancelExport", "cancelExport()V", 0, (byte) 12);
                            b33Var3.k0(ir6Var2);
                            objP10 = ir6Var2;
                        }
                        eh9.K((f13) ((h23) objP10), null, false, null, null, null, eh9.i, b33Var3, 805306368, 510);
                        z3 = true;
                        u06.w(b33Var3, true, true, false);
                    } else {
                        if (iOrdinal != 2) {
                            throw yf9.c(b33Var3, -2071364372, false);
                        }
                        b33Var3.b0(-2071300836);
                        s38.g0(a28Var2, f13Var, b33Var3, 0);
                        b33Var3.q(false);
                        z3 = true;
                    }
                    b33Var3.q(z3);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            case 3:
                g76 g76Var = (g76) obj5;
                zq5 zq5Var = (zq5) obj4;
                qe0 qe0Var3 = (qe0) obj;
                lf1 lf1Var4 = (lf1) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                qe0Var3.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ((b33) lf1Var4).g(qe0Var3) ? 4 : 2;
                }
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    float fFloatValue = ((Number) g76Var.X).floatValue();
                    float fFloatValue2 = ((Number) g76Var.Y).floatValue();
                    float fD = qe0Var3.d() / fFloatValue;
                    float f9 = fD <= 1.0f ? fD : 1.0f;
                    if (f9 < 0.2f) {
                        f9 = 0.2f;
                    }
                    ll5 ll5VarN = l68.n(il5Var, (fFloatValue * f9) + 0.0f, (fFloatValue2 * f9) + 0.0f);
                    b85 b85VarC6 = de0.c(t.n0, false);
                    int iHashCode12 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM12 = b33Var4.m();
                    ll5 ll5VarB14 = bi1.B(b33Var4, ll5VarN);
                    ff1.l.getClass();
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var2);
                    } else {
                        b33Var4.n0();
                    }
                    ne1 ne1Var13 = t.O0;
                    nl8.B(b33Var4, ne1Var13, b85VarC6);
                    ne1 ne1Var14 = t.N0;
                    nl8.B(b33Var4, ne1Var14, sb6VarM12);
                    Integer numValueOf4 = Integer.valueOf(iHashCode12);
                    ne1 ne1Var15 = t.P0;
                    nl8.B(b33Var4, ne1Var15, numValueOf4);
                    nl8.y(b33Var4);
                    ne1 ne1Var16 = t.M0;
                    nl8.B(b33Var4, ne1Var16, ll5VarB14);
                    float f10 = fFloatValue + 0.0f;
                    float f11 = fFloatValue2 + 0.0f;
                    k68 k68Var = new k68(f10, f11, f10, f11, false);
                    boolean zD = b33Var4.d(f9);
                    Object objP11 = b33Var4.P();
                    if (zD || objP11 == zh0Var) {
                        objP11 = new mq6(f9, (byte) 11);
                        b33Var4.k0(objP11);
                    }
                    ll5 ll5VarC2 = yd5.C(k68Var, (h13) objP11);
                    b85 b85VarC7 = de0.c(t.j0, false);
                    int iHashCode13 = Long.hashCode(b33Var4.U);
                    sb6 sb6VarM13 = b33Var4.m();
                    ll5 ll5VarB15 = bi1.B(b33Var4, ll5VarC2);
                    b33Var4.e0();
                    if (b33Var4.T) {
                        b33Var4.l(do3Var2);
                    } else {
                        b33Var4.n0();
                    }
                    nl8.B(b33Var4, ne1Var13, b85VarC7);
                    nl8.B(b33Var4, ne1Var14, sb6VarM13);
                    fo0.t(iHashCode13, b33Var4, ne1Var15, b33Var4);
                    nl8.B(b33Var4, ne1Var16, ll5VarB15);
                    RemoteViews remoteViews = (RemoteViews) zq5Var.getValue();
                    if (remoteViews != null) {
                        b33Var4.b0(-972594126);
                        mp2 mp2Var3 = l68.c;
                        Object objP12 = b33Var4.P();
                        if (objP12 == zh0Var) {
                            objP12 = new xu9(b);
                            b33Var4.k0(objP12);
                        }
                        h13 h13Var = (h13) objP12;
                        boolean zI11 = b33Var4.i(remoteViews);
                        Object objP13 = b33Var4.P();
                        if (zI11 || objP13 == zh0Var) {
                            objP13 = new mq9(remoteViews, (byte) 3);
                            b33Var4.k0(objP13);
                        }
                        yd5.a(h13Var, mp2Var3, (h13) objP13, b33Var4, 54, 0);
                        b33Var4.q(false);
                    } else {
                        b33Var4.b0(-972168806);
                        b33Var4.q(false);
                    }
                    mp2 mp2Var4 = l68.c;
                    Object objP14 = b33Var4.P();
                    if (objP14 == zh0Var) {
                        objP14 = fo0.h(b33Var4);
                    }
                    aq5 aq5Var = (aq5) objP14;
                    Object objP15 = b33Var4.P();
                    if (objP15 == zh0Var) {
                        objP15 = new rx9(b3);
                        b33Var4.k0(objP15);
                    }
                    de0.a(eh9.Y(mp2Var4, aq5Var, null, false, null, null, (f13) objP15, 28), b33Var4, 0);
                    b33Var4.q(true);
                    b33Var4.q(true);
                } else {
                    b33Var4.V();
                }
                return dj9Var;
            case 4:
                List list = (List) obj5;
                ny3 ny3Var = (ny3) obj4;
                lf1 lf1Var5 = (lf1) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((o94) obj).getClass();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    ka1 ka1VarA4 = ia1.a(rw.e, t.v0, b33Var5, 0);
                    int iHashCode14 = Long.hashCode(b33Var5.U);
                    sb6 sb6VarM14 = b33Var5.m();
                    ll5 ll5VarB16 = bi1.B(b33Var5, il5Var);
                    ff1.l.getClass();
                    b33Var5.e0();
                    if (b33Var5.T) {
                        b33Var5.l(do3Var2);
                    } else {
                        b33Var5.n0();
                    }
                    nl8.B(b33Var5, t.O0, ka1VarA4);
                    nl8.B(b33Var5, t.N0, sb6VarM14);
                    nl8.B(b33Var5, t.P0, Integer.valueOf(iHashCode14));
                    nl8.y(b33Var5);
                    nl8.B(b33Var5, t.M0, ll5VarB16);
                    gf8.w(un9.i(R.string.pages_other_versions, b33Var5), null, null, null, null, b33Var5, 0, 62);
                    z46 z46VarI = rr5.i(8.0f, 2);
                    boolean zI12 = b33Var5.i(list) | b33Var5.i(ny3Var);
                    Object objP16 = b33Var5.P();
                    if (zI12 || objP16 == zh0Var) {
                        objP16 = new pc(list, ny3Var, b4);
                        b33Var5.k0(objP16);
                    }
                    e32.c(null, null, z46VarI, null, null, null, false, null, (h13) objP16, b33Var5, 384, 507);
                    b33Var5.q(true);
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            case 5:
                return e(obj, obj2, obj3);
            case 6:
                return g(obj, obj2, obj3);
            case 7:
                return h(obj, obj2, obj3);
            case 8:
                s22.n((h13) obj5, obj4, (zl1) obj3);
                return dj9Var;
            case 9:
                return i(obj, obj2, obj3);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return o(obj, obj2, obj3);
            case DictionaryEntry.READING /* 11 */:
                return p(obj, obj2, obj3);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                return q(obj, obj2, obj3);
            case 13:
                return r(obj, obj2, obj3);
            case 14:
                return s(obj, obj2, obj3);
            case 15:
                return t(obj, obj2, obj3);
            case 16:
                return u(obj, obj2, obj3);
            case 17:
                return v(obj, obj2, obj3);
            case 18:
                return w(obj, obj2, obj3);
            case 19:
                return x(obj, obj2, obj3);
            case 20:
                return y(obj, obj2, obj3);
            case 21:
                return z(obj, obj2, obj3);
            case 22:
                return A(obj, obj2, obj3);
            case 23:
                return B(obj, obj2, obj3);
            case 24:
                return C(obj, obj2, obj3);
            case 25:
                return D(obj, obj2, obj3);
            case 26:
                return E(obj, obj2, obj3);
            case 27:
                return F(obj, obj2, obj3);
            case 28:
                return G(obj, obj2, obj3);
            default:
                List<xg7> list2 = (List) obj5;
                tr7 tr7Var = (tr7) obj4;
                lf1 lf1Var6 = (lf1) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((fl7) obj).getClass();
                b33 b33Var6 = (b33) lf1Var6;
                if (!b33Var6.S(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    b33Var6.V();
                    return dj9Var;
                }
                for (xg7 xg7Var : list2) {
                    switch (xg7Var.ordinal()) {
                        case 0:
                            i = R.string.search_chip_all;
                            break;
                        case 1:
                            i = R.string.search_chip_songs;
                            break;
                        case 2:
                            i = R.string.search_chip_videos;
                            break;
                        case 3:
                            i = R.string.search_chip_albums;
                            break;
                        case 4:
                            i = R.string.search_chip_artists;
                            break;
                        case 5:
                            i = R.string.search_chip_community;
                            break;
                        case 6:
                            i = R.string.search_chip_featured;
                            break;
                        case 7:
                            i = R.string.search_chip_podcasts;
                            break;
                        case 8:
                            i = R.string.search_chip_episodes;
                            break;
                        case 9:
                            i = R.string.search_chip_profiles;
                            break;
                        default:
                            k91.d();
                            return null;
                    }
                    String strI2 = un9.i(i, b33Var6);
                    boolean z4 = xg7Var == tr7Var.c();
                    boolean zI13 = b33Var6.i(tr7Var) | b33Var6.e(xg7Var.ordinal());
                    Object objP17 = b33Var6.P();
                    if (zI13 || objP17 == zh0Var) {
                        objP17 = new sf6(tr7Var, xg7Var, (byte) 24);
                        b33Var6.k0(objP17);
                    }
                    gf8.B(strI2, z4, null, (f13) objP17, b33Var6, 0);
                }
                return dj9Var;
        }
    }
}
