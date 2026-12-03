package defpackage;

import ai.onnxruntime.R;
import android.graphics.Matrix;
import android.view.View;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class hx4 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ hx4(bq bqVar, th6 th6Var, ce1 ce1Var, int i) {
        this.X = (byte) 19;
        this.Z = bqVar;
        this.Y = th6Var;
        this.h0 = ce1Var;
    }

    private final Object e(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        o32.l((th6) this.Y, (rc8) this.h0, (f13) this.Z, (lf1) obj, o42.t0(73));
        return dj9.a;
    }

    private final Object g(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        t32.g((i88) this.Y, (ll5) this.Z, (x13) this.h0, (lf1) obj, o42.t0(7));
        return dj9.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v21 */
    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        zq5 zq5Var;
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        ?? r8;
        hl3 hl3Var;
        String str;
        int i4;
        byte b = this.X;
        float f = 0.0f;
        do3 do3Var = p74.W0;
        il5 il5Var = il5.b;
        f13 f13Var = null;
        boolean z3 = false;
        Object obj3 = kf1.a;
        final byte b2 = 1;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                tt3.B((th6) obj6, (f13) obj5, (f13) obj4, (lf1) obj, o42.t0(9));
                return dj9Var;
            case 1:
                zq5 zq5Var2 = (zq5) obj6;
                rc8 rc8Var = (rc8) obj5;
                zq5 zq5Var3 = (zq5) obj4;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    el7 el7VarA = cl7.a(new ys(8.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
                    int iHashCode = Long.hashCode(b33Var.U);
                    sb6 sb6VarM = b33Var.m();
                    ll5 ll5VarB = bi1.B(b33Var, il5Var);
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, el7VarA);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    boolean zG = b33Var.g(zq5Var2);
                    Object objP = b33Var.P();
                    if (zG || objP == obj3) {
                        objP = new yv4(zq5Var2, (byte) 16);
                        b33Var.k0(objP);
                    }
                    eh9.l((f13) objP, null, false, null, null, null, null, s38.e, b33Var, 805306368, 510);
                    boolean zI = b33Var.i(rc8Var) | b33Var.g(zq5Var2);
                    Object objP2 = b33Var.P();
                    if (zI || objP2 == obj3) {
                        zq5Var = zq5Var2;
                        Object wz3Var = new wz3(rc8Var, zq5Var, false, zq5Var3, (byte) 20);
                        b33Var.k0(wz3Var);
                        objP2 = wz3Var;
                    } else {
                        zq5Var = zq5Var2;
                    }
                    eh9.l((f13) objP2, null, !((List) zq5Var.getValue()).isEmpty(), null, null, null, null, s38.f, b33Var, 805306368, 506);
                    b33Var.q(true);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 2:
                ((Integer) obj2).getClass();
                y12.w((fc5) obj6, (rc8) obj4, (f13) obj5, (lf1) obj, o42.t0(449));
                return dj9Var;
            case 3:
                ((Integer) obj2).getClass();
                a66.b((m38) obj6, (ny3) obj4, (f13) obj5, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 4:
                ((Integer) obj2).getClass();
                f72.r((hl3) obj6, (String) obj4, (f13) obj5, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 5:
                ((Integer) obj2).getClass();
                n72.b((bb6) obj6, (bb6) obj5, (h13) obj4, (lf1) obj, o42.t0(385));
                return dj9Var;
            case 6:
                String str2 = (String) obj6;
                Float f2 = (Float) obj5;
                List list = (List) obj4;
                lf1 lf1Var2 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var2 = (b33) lf1Var2;
                if (b33Var2.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB2 = bi1.B(b33Var2, il5Var);
                    ff1.l.getClass();
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(do3Var);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, t.O0, ka1VarA);
                    nl8.B(b33Var2, t.N0, sb6VarM2);
                    nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode2));
                    nl8.y(b33Var2);
                    nl8.B(b33Var2, t.M0, ll5VarB2);
                    if (str2 != null) {
                        b33Var2.b0(1169606677);
                        z69.b(str2, null, ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((dh9) b33Var2.k(i89.b)).d, b33Var2, 0, 24960, 110586);
                        z = false;
                    } else {
                        z = false;
                        b33Var2.b0(1169709504);
                    }
                    b33Var2.q(z);
                    d6.j(b33Var2, l68.h(il5Var, 14.0f));
                    if (f2 != null) {
                        b33Var2.b0(1169798164);
                        rb2 rb2Var = i89.a;
                        long j = ((k76) b33Var2.k(rb2Var)).h;
                        long j2 = ((k76) b33Var2.k(rb2Var)).c;
                        ll5 ll5VarF = l68.f(il5Var, 1.0f);
                        boolean zG2 = b33Var2.g(f2);
                        Object objP3 = b33Var2.P();
                        if (zG2 || objP3 == obj3) {
                            objP3 = new wm3(f2, (byte) 1);
                            b33Var2.k0(objP3);
                        }
                        xw9.a((f13) objP3, ll5VarF, j, j2, null, null, 0.0f, 0.0f, null, 0.0f, 0.0f, b33Var2, 48);
                        d6.j(b33Var2, l68.h(il5Var, 8.0f));
                        z69.b(fo0.o((int) (v62.A(f2.floatValue(), 0.0f, 1.0f) * 100.0f), " %"), null, ((k76) b33Var2.k(rb2Var)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var2, 0, 0, 131066);
                        b33Var2.q(false);
                    } else {
                        b33Var2.b0(1170175651);
                        rb2 rb2Var2 = i89.a;
                        xw9.b(l68.f(il5Var, 1.0f), ((k76) b33Var2.k(rb2Var2)).h, ((k76) b33Var2.k(rb2Var2)).c, null, null, 0.0f, 0.0f, 0.0f, 0.0f, b33Var2, 6);
                        b33Var2.q(false);
                    }
                    b33Var2.b0(1561773302);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        z69.b((String) it.next(), null, ((k76) b33Var2.k(i89.a)).g, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var2, 0, 24960, 110586);
                    }
                    b33Var2.q(false);
                    b33Var2.q(true);
                } else {
                    b33Var2.V();
                }
                return dj9Var;
            case 7:
                fk6 fk6Var = (fk6) obj6;
                dm6 dm6Var = (dm6) obj5;
                pj8 pj8Var = (pj8) obj4;
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                byte b3 = 1;
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ce1 ce1VarY = rw.Y(-2048658595, new xj6(fk6Var, pj8Var, b3), b33Var3);
                    String str3 = fk6Var.b;
                    if (dm6Var != null) {
                        i = 2110788836;
                        i2 = R.string.share_pl_sharing;
                        z2 = false;
                    } else {
                        z2 = false;
                        i = 2110790343;
                        i2 = R.string.share_pl_menu_title;
                    }
                    kz7.n(ce1VarY, str3, um2.h(b33Var3, i, i2, b33Var3, z2), 0.0f, null, b33Var3, 6, 24);
                } else {
                    b33Var3.V();
                }
                return dj9Var;
            case 8:
                ((Integer) obj2).getClass();
                yq6.r((String) obj6, (h13) obj4, (f13) obj5, (lf1) obj, o42.t0(385));
                return dj9Var;
            case 9:
                ArrayList arrayList = (ArrayList) obj6;
                w69 w69Var = (w69) obj5;
                it6 it6Var = (it6) obj4;
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj7 = arrayList.get(i5);
                        i5++;
                        g76 g76Var = (g76) obj7;
                        int iIntValue5 = ((Number) g76Var.X).intValue();
                        long j3 = ((p81) g76Var.Y).a;
                        boolean z4 = w69Var.d == iIntValue5;
                        boolean zI2 = b33Var4.i(it6Var) | b33Var4.i(w69Var) | b33Var4.e(iIntValue5);
                        Object objP4 = b33Var4.P();
                        if (zI2 || objP4 == obj3) {
                            objP4 = new nc((Object) it6Var, (Object) w69Var, iIntValue5, (byte) 4);
                            b33Var4.k0(objP4);
                        }
                        f72.j(j3, z4, (f13) objP4, b33Var4, 0);
                    }
                } else {
                    b33Var4.V();
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                float[] fArr = (float[]) obj6;
                bc0 bc0Var = (bc0) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                fArr[0] = fFloatValue;
                fArr[1] = fFloatValue2;
                ((Matrix) obj5).mapPoints(fArr);
                int i6 = (int) fArr[0];
                int i7 = (int) fArr[1];
                if (i6 >= 0 && i6 < (i3 = bc0Var.b) && i7 >= 0 && i7 < bc0Var.c) {
                    f = (bc0Var.a[(i7 * i3) + i6] & 255) / 255.0f;
                }
                return Float.valueOf(f);
            case DictionaryEntry.READING /* 11 */:
                ((Integer) obj2).getClass();
                tt3.r((it6) obj6, (f13) obj5, (h13) obj4, (lf1) obj, o42.t0(393));
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ly6 ly6Var = (ly6) obj6;
                gy6 gy6Var = (gy6) obj5;
                NumberFormat numberFormat = (NumberFormat) obj4;
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    if (ly6Var.a != my6.Z) {
                        b33Var5.b0(-959274399);
                        r8 = 0;
                        q42.i(gy6Var, numberFormat, b33Var5, 0);
                    } else {
                        r8 = 0;
                        b33Var5.b0(327284886);
                    }
                    b33Var5.q(r8);
                    Iterator it2 = ly6Var.b.iterator();
                    while (it2.hasNext()) {
                        k07.c(gy6Var, (ky6) it2.next(), numberFormat, b33Var5, r8);
                    }
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            case 13:
                k76 k76Var = (k76) obj6;
                hl3 hl3Var2 = (hl3) obj5;
                String str4 = (String) obj4;
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var6;
                if (b33Var6.S(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    ll5 ll5VarF2 = l68.f(il5Var, 1.0f);
                    Object objP5 = b33Var6.P();
                    if (objP5 == obj3) {
                        objP5 = new vq6((byte) 27);
                        b33Var6.k0(objP5);
                    }
                    ll5 ll5VarG0 = rr5.g0(l68.j(nw7.b(ll5VarF2, true, (h13) objP5), 56.0f, 0.0f, 2), 16.0f, 14.0f);
                    el7 el7VarA2 = cl7.a(rw.g, t.t0, b33Var6, 54);
                    int iHashCode3 = Long.hashCode(b33Var6.U);
                    sb6 sb6VarM3 = b33Var6.m();
                    ll5 ll5VarB3 = bi1.B(b33Var6, ll5VarG0);
                    ff1.l.getClass();
                    b33Var6.e0();
                    if (b33Var6.T) {
                        b33Var6.l(do3Var);
                    } else {
                        b33Var6.n0();
                    }
                    nl8.B(b33Var6, t.O0, el7VarA2);
                    nl8.B(b33Var6, t.N0, sb6VarM3);
                    nl8.B(b33Var6, t.P0, Integer.valueOf(iHashCode3));
                    nl8.y(b33Var6);
                    nl8.B(b33Var6, t.M0, ll5VarB3);
                    fi3.a(hl3Var2, null, l68.m(il5Var, 18.0f), k76Var.g, b33Var6, 432, 0);
                    d6.j(b33Var6, l68.o(il5Var, 8.0f));
                    z69.b(str4, new e84(1.0f, false), k76Var.f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, b89.a(b89.a(((dh9) b33Var6.k(i89.b)).d, 0L, hk8.h(17), null, null, null, null, hk8.g(-0.2d), null, 0, hk8.h(22), null, 0, 16646013), 0L, hk8.h(15), null, null, null, null, 0L, null, 0, hk8.h(20), null, 0, 16646141), b33Var6, 0, 0, 130040);
                    b33Var6.q(true);
                } else {
                    b33Var6.V();
                }
                return dj9Var;
            case 14:
                ((Integer) obj2).getClass();
                k07.c((gy6) obj6, (ky6) obj5, (NumberFormat) obj4, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 15:
                ((Integer) obj2).getClass();
                rr5.l((h13) obj6, (f13) obj5, (ll5) obj4, (lf1) obj, o42.t0(385));
                return dj9Var;
            case 16:
                fc5 fc5Var = (fc5) obj6;
                k76 k76Var2 = (k76) obj5;
                bq bqVar = (bq) obj4;
                lf1 lf1Var7 = (lf1) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                b33 b33Var7 = (b33) lf1Var7;
                if (b33Var7.S(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    boolean z5 = b33Var7.k(qv3.a) == ph5.Y;
                    ll5 ll5VarI0 = rr5.i0(l68.f(il5Var, 1.0f), 12.0f, 8.0f, 4.0f, 8.0f);
                    el7 el7VarA3 = cl7.a(rw.c, t.t0, b33Var7, 48);
                    int iHashCode4 = Long.hashCode(b33Var7.U);
                    sb6 sb6VarM4 = b33Var7.m();
                    ll5 ll5VarB4 = bi1.B(b33Var7, ll5VarI0);
                    ff1.l.getClass();
                    b33Var7.e0();
                    if (b33Var7.T) {
                        b33Var7.l(do3Var);
                    } else {
                        b33Var7.n0();
                    }
                    ne1 ne1Var = t.O0;
                    nl8.B(b33Var7, ne1Var, el7VarA3);
                    ne1 ne1Var2 = t.N0;
                    nl8.B(b33Var7, ne1Var2, sb6VarM4);
                    Integer numValueOf = Integer.valueOf(iHashCode4);
                    ne1 ne1Var3 = t.P0;
                    nl8.B(b33Var7, ne1Var3, numValueOf);
                    nl8.y(b33Var7);
                    ne1 ne1Var4 = t.M0;
                    nl8.B(b33Var7, ne1Var4, ll5VarB4);
                    k02.a(fc5Var.d.n, bi1.h(rr5.B(l68.m(il5Var, z5 ? 56.0f : 40.0f), hk7.b(z5 ? 8.0f : 6.0f)), k76Var2.c, oz.z), kj1.a, b33Var7, 1572912);
                    d6.j(b33Var7, l68.o(il5Var, 10.0f));
                    e84 e84Var = new e84(1.0f, true);
                    ka1 ka1VarA2 = ia1.a(rw.e, t.v0, b33Var7, 0);
                    int iHashCode5 = Long.hashCode(b33Var7.U);
                    sb6 sb6VarM5 = b33Var7.m();
                    ll5 ll5VarB5 = bi1.B(b33Var7, e84Var);
                    b33Var7.e0();
                    if (b33Var7.T) {
                        b33Var7.l(do3Var);
                    } else {
                        b33Var7.n0();
                    }
                    nl8.B(b33Var7, ne1Var, ka1VarA2);
                    nl8.B(b33Var7, ne1Var2, sb6VarM5);
                    fo0.t(iHashCode5, b33Var7, ne1Var3, b33Var7);
                    nl8.B(b33Var7, ne1Var4, ll5VarB5);
                    String strC = m52.C(fc5Var);
                    rb2 rb2Var3 = i89.b;
                    z69.b(strC, null, k76Var2.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var7.k(rb2Var3)).c, 0L, z5 ? hk8.h(17) : hk8.h(15), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213), b33Var7, 0, 24960, 110586);
                    z69.b(m52.r(fc5Var), null, k76Var2.f, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89.a(((dh9) b33Var7.k(rb2Var3)).d, 0L, hk8.h(13), null, null, null, null, hk8.h(0), null, 0, hk8.h(17), null, 0, 16646013), b33Var7, 0, 24960, 110586);
                    b33Var7.q(true);
                    boolean zM = m52.M(bqVar, fc5Var, b33Var7);
                    if (zM) {
                        e86 e86Var = di3.a;
                        str = "heart_filled";
                        hl3Var = null;
                    } else {
                        hl3Var = null;
                        e86 e86Var2 = di3.a;
                        str = "heart";
                    }
                    hl3 hl3VarF = wl1.f(hl3Var, str);
                    String strI = un9.i(R.string.look_like, b33Var7);
                    long j4 = zM ? k76Var2.n ? -205359566290944L : -216397632241664L : k76Var2.e;
                    boolean zI3 = b33Var7.i(bqVar) | b33Var7.i(fc5Var) | b33Var7.h(zM);
                    Object objP6 = b33Var7.P();
                    if (zI3 || objP6 == obj3) {
                        objP6 = new m03(bqVar, fc5Var, zM, (byte) 4);
                        b33Var7.k0(objP6);
                    }
                    tt3.O(hl3VarF, strI, j4, 44.0f, (f13) objP6, b33Var7, 27648);
                    b33Var7.q(true);
                } else {
                    b33Var7.V();
                }
                return dj9Var;
            case 17:
                ta7 ta7Var = (ta7) obj6;
                String str5 = (String) obj4;
                f13 f13Var2 = (f13) obj5;
                lf1 lf1Var8 = (lf1) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                b33 b33Var8 = (b33) lf1Var8;
                if (b33Var8.S(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    View view = (View) b33Var8.k(ch.f);
                    boolean zI4 = b33Var8.i(view);
                    Object objP7 = b33Var8.P();
                    Object obj8 = objP7;
                    if (zI4 || objP7 == obj3) {
                        Object r60Var = new r60(view, z3 ? 1 : 0, b2);
                        b33Var8.k0(r60Var);
                        obj8 = r60Var;
                    }
                    mj7.W(b33Var8, (v13) obj8, view);
                    l6a.k(ta7Var, str5, f13Var2, b33Var8, ta7.h);
                } else {
                    b33Var8.V();
                }
                return dj9Var;
            case 18:
                pj8 pj8Var2 = (pj8) obj6;
                aj0 aj0Var = (aj0) obj5;
                ux0 ux0Var = (ux0) obj4;
                lf1 lf1Var9 = (lf1) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                b33 b33Var9 = (b33) lf1Var9;
                if (b33Var9.S(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    dg2 dg2Var = aj7.s0;
                    ArrayList arrayList2 = new ArrayList(j81.r0(dg2Var, 10));
                    Iterator it3 = dg2Var.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(((aj7) it3.next()).X);
                    }
                    Set setX1 = i81.x1(arrayList2);
                    tb9 tb9Var = ((Set) pj8Var2.getValue()).containsAll(setX1) ? tb9.X : ((Set) pj8Var2.getValue()).isEmpty() ? tb9.Y : tb9.Z;
                    String strI2 = un9.i(R.string.lyrics_roman_all, b33Var9);
                    e86 e86Var3 = di3.a;
                    am7.i(strI2, null, wl1.f(null, "info"), false, null, null, rw.Y(-1182206250, new kq6((Object) tb9Var, (Object) aj0Var, (Object) setX1, (Object) ux0Var, (byte) 13), b33Var9), null, 0, 0, 0L, false, null, b33Var9, 12582912, 0, 65402);
                    for (aj7 aj7Var : bj7.a) {
                        boolean zContains = ((Set) pj8Var2.getValue()).contains(aj7Var.X);
                        switch (aj7Var.ordinal()) {
                            case 0:
                                i4 = R.string.lyrics_roman_ja;
                                break;
                            case 1:
                                i4 = R.string.lyrics_roman_ko;
                                break;
                            case 2:
                                i4 = R.string.lyrics_roman_zh;
                                break;
                            case 3:
                                i4 = R.string.lyrics_roman_hi;
                                break;
                            case 4:
                                i4 = R.string.lyrics_roman_pa;
                                break;
                            case 5:
                                i4 = R.string.lyrics_roman_uk;
                                break;
                            case 6:
                                i4 = R.string.lyrics_roman_ru;
                                break;
                            case 7:
                                i4 = R.string.lyrics_roman_sr;
                                break;
                            case 8:
                                i4 = R.string.lyrics_roman_bg;
                                break;
                            case 9:
                                i4 = R.string.lyrics_roman_be;
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                i4 = R.string.lyrics_roman_ky;
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                i4 = R.string.lyrics_roman_mk;
                                break;
                            default:
                                k91.d();
                                return null;
                        }
                        String strI3 = un9.i(i4, b33Var9);
                        e86 e86Var4 = di3.a;
                        am7.i(strI3, null, wl1.f(null, "globe"), false, null, null, rw.Y(980866552, new b60(zContains, aj0Var, pj8Var2, aj7Var, ux0Var), b33Var9), null, 0, 0, 0L, false, null, b33Var9, 12582912, 0, 65402);
                    }
                } else {
                    b33Var9.V();
                }
                return dj9Var;
            case 19:
                ((Integer) obj2).getClass();
                bl7.a((bq) obj5, (th6) obj6, (ce1) obj4, (lf1) obj, o42.t0(457));
                return dj9Var;
            case 20:
                xc7 xc7Var = (xc7) obj6;
                er7 er7Var = (er7) obj5;
                float fFloatValue3 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                long jI = er7Var.i(er7Var.e(fFloatValue3 - xc7Var.X));
                er7 er7Var2 = ((cr7) obj4).a;
                xc7Var.X += er7Var.e(er7Var.h(er7Var2.d(er7Var2.k, jI, 1)));
                return dj9Var;
            case 21:
                ((Integer) obj2).getClass();
                ps7.i((oc9) obj6, (f13) obj5, (f13) obj4, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 22:
                ((Integer) obj2).getClass();
                ps7.j((sp5) obj6, (ny3) obj5, (List) obj4, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 23:
                ArrayList arrayList3 = (ArrayList) obj6;
                List<xz7> list2 = (List) obj5;
                wp7 wp7Var = (wp7) obj4;
                lf1 lf1Var10 = (lf1) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                b33 b33Var10 = (b33) lf1Var10;
                if (b33Var10.S(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    int size2 = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj9 = arrayList3.get(i8);
                        i8++;
                        String str6 = (String) obj9;
                        for (xz7 xz7Var : list2) {
                            if (xz7Var.a.equals(str6)) {
                                Integer num = (Integer) bh3.b.get(xz7Var.a);
                                int iIntValue12 = num != null ? num.intValue() : xz7Var.c;
                                boolean zI5 = b33Var10.i(wp7Var) | b33Var10.g(str6);
                                Object objP8 = b33Var10.P();
                                if (zI5 || objP8 == obj3) {
                                    objP8 = new bw4(wp7Var, str6, (byte) 2);
                                    b33Var10.k0(objP8);
                                }
                                mj7.V(str6, iIntValue12, (f13) objP8, b33Var10, 0);
                            }
                        }
                        w57.n("Collection contains no element matching the predicate.");
                        return null;
                    }
                }
                b33Var10.V();
                return dj9Var;
            case 24:
                r28 r28Var = (r28) obj6;
                Boolean bool = (Boolean) obj5;
                zq5 zq5Var4 = (zq5) obj4;
                lf1 lf1Var11 = (lf1) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                b33 b33Var11 = (b33) lf1Var11;
                if (b33Var11.S(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    if (!tt3.o0(bool, Boolean.TRUE) || r28Var.a.length() <= 0) {
                        b33Var11.b0(-2017230319);
                    } else {
                        b33Var11.b0(-2017254684);
                        boolean zI6 = b33Var11.i(r28Var);
                        Object objP9 = b33Var11.P();
                        Object obj10 = objP9;
                        if (zI6 || objP9 == obj3) {
                            Object sf6Var = new sf6(r28Var, zq5Var4, (byte) 29);
                            b33Var11.k0(sf6Var);
                            obj10 = sf6Var;
                        }
                        f13Var = (f13) obj10;
                    }
                    b33Var11.q(false);
                    l6a.g(r28Var, f13Var, b33Var11, 0);
                } else {
                    b33Var11.V();
                }
                return dj9Var;
            case 25:
                ((Integer) obj2).getClass();
                oz.h((List) obj6, (f13) obj5, (h13) obj4, (lf1) obj, o42.t0(49));
                return dj9Var;
            case 26:
                final v0a v0aVar = (v0a) obj6;
                zq5 zq5Var5 = (zq5) obj5;
                final zq5 zq5Var6 = (zq5) obj4;
                lf1 lf1Var12 = (lf1) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                b33 b33Var12 = (b33) lf1Var12;
                if (b33Var12.S(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    h78 h78VarV = y12.v(zq5Var5, v0aVar);
                    boolean zG3 = b33Var12.g(v0aVar);
                    Object objP10 = b33Var12.P();
                    if (zG3 || objP10 == obj3) {
                        final byte b4 = z ? (byte) 1 : (byte) 0;
                        objP10 = new f13() { // from class: v68
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b5 = b4;
                                dj9 dj9Var2 = dj9.a;
                                zq5 zq5Var7 = zq5Var6;
                                v0a v0aVar2 = v0aVar;
                                switch (b5) {
                                    case 0:
                                        zq5Var7.setValue(new g76(v0aVar2, Boolean.TRUE));
                                        break;
                                    default:
                                        zq5Var7.setValue(new g76(v0aVar2, Boolean.FALSE));
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var12.k0(objP10);
                    }
                    f13 f13Var3 = (f13) objP10;
                    boolean zG4 = b33Var12.g(v0aVar);
                    Object objP11 = b33Var12.P();
                    if (zG4 || objP11 == obj3) {
                        objP11 = new f13() { // from class: v68
                            @Override // defpackage.f13
                            public final Object a() {
                                byte b5 = b2;
                                dj9 dj9Var2 = dj9.a;
                                zq5 zq5Var7 = zq5Var6;
                                v0a v0aVar2 = v0aVar;
                                switch (b5) {
                                    case 0:
                                        zq5Var7.setValue(new g76(v0aVar2, Boolean.TRUE));
                                        break;
                                    default:
                                        zq5Var7.setValue(new g76(v0aVar2, Boolean.FALSE));
                                        break;
                                }
                                return dj9Var2;
                            }
                        };
                        b33Var12.k0(objP11);
                    }
                    y12.z(h78VarV, f13Var3, (f13) objP11, b33Var12, 0);
                } else {
                    b33Var12.V();
                }
                return dj9Var;
            case 27:
                return e(obj, obj2);
            case 28:
                return g(obj, obj2);
            default:
                ((Integer) obj2).getClass();
                dt1.D((ll5) obj6, (f13) obj5, (ce1) obj4, (lf1) obj, o42.t0(385));
                return dj9Var;
        }
    }

    public /* synthetic */ hx4(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }

    public /* synthetic */ hx4(ta7 ta7Var, String str, f13 f13Var) {
        this.X = (byte) 17;
        this.Y = ta7Var;
        this.h0 = str;
        this.Z = f13Var;
    }

    public /* synthetic */ hx4(Object obj, Object obj2, f13 f13Var, int i, byte b) {
        this.X = b;
        this.Y = obj;
        this.h0 = obj2;
        this.Z = f13Var;
    }

    public /* synthetic */ hx4(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }
}
