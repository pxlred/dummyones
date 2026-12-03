package defpackage;

import ai.onnxruntime.R;
import android.graphics.RectF;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w0 implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ w0(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        boolean zH;
        long jC;
        String str;
        byte b = this.X;
        int i = R.string.library_no_results;
        il5 il5Var = il5.b;
        boolean z = false;
        z = false;
        z = false;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.Y;
        switch (b) {
            case 0:
                y0 y0Var = (y0) obj3;
                lf1 lf1Var = (lf1) obj;
                int iIntValue = ((Integer) obj2).intValue();
                b33 b33Var = (b33) lf1Var;
                if (b33Var.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                    y0Var.a(0, b33Var);
                } else {
                    b33Var.V();
                }
                return dj9Var;
            case 1:
                vq7 vq7Var = (vq7) obj3;
                rr5.Y(vq7Var.f1(), null, null, new g3(vq7Var, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), null, (byte) 0), 3);
                return Boolean.TRUE;
            case 2:
                qc7 qc7VarR = m52.R((RectF) obj);
                qc7 qc7VarR2 = m52.R((RectF) obj2);
                switch (((w57) obj3).X) {
                    case DictionaryEntry.READING /* 11 */:
                        zH = qc7VarR.h(qc7VarR2);
                        break;
                    default:
                        zH = qc7VarR2.a(qc7VarR.c());
                        break;
                }
                return Boolean.valueOf(zH);
            case 3:
                zj2 zj2Var = (zj2) obj3;
                kf2 kf2Var = (kf2) obj;
                kf2 kf2Var2 = (kf2) obj2;
                kf2 kf2Var3 = kf2.Z;
                if (kf2Var == kf2Var3 && kf2Var2 == kf2Var3 && !zj2Var.a.f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                Long l = (Long) obj2;
                if (iw7.a((hw7) obj3, l.longValue())) {
                    return l;
                }
                return null;
            case 5:
                q31 q31Var = (q31) obj3;
                rr5.Y(q31Var.f1(), null, null, new n31(q31Var, (dy5) obj2, null == true ? 1 : 0, false ? (byte) 1 : (byte) 0), 3);
                return dj9Var;
            case 6:
                ((Integer) obj2).getClass();
                ((gf1) obj3).a(o42.t0(1), (lf1) obj);
                return dj9Var;
            case 7:
                lf1 lf1Var2 = (lf1) obj3;
                ll5 ll5Var = (ll5) obj;
                ll5 ll5VarA = (jl5) obj2;
                if (ll5VarA instanceof jf1) {
                    x13 x13Var = ((jf1) ll5VarA).b;
                    eh9.U(3, x13Var);
                    ll5VarA = bi1.A(lf1Var2, (ll5) x13Var.d(il5Var, lf1Var2, 0));
                }
                return ll5Var.c(ll5VarA);
            case 8:
                fe7 fe7Var = (fe7) obj3;
                ((Integer) obj).getClass();
                if (obj2 instanceof se1) {
                    se1 se1Var = (se1) obj2;
                    uq5 uq5Var = (uq5) fe7Var.h;
                    if (uq5Var == null) {
                        uq5 uq5Var2 = lp7.a;
                        uq5Var = new uq5();
                        fe7Var.h = uq5Var;
                    }
                    uq5Var.k(se1Var);
                    ((dr5) fe7Var.e).b(se1Var);
                }
                if (obj2 instanceof he7) {
                    fe7Var.e((he7) obj2);
                }
                if (obj2 instanceof zb7) {
                    ((zb7) obj2).d();
                }
                return dj9Var;
            case 9:
                ((Integer) obj2).getClass();
                l80.u((b69) obj3, (lf1) obj, o42.t0(1));
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                ((Integer) obj2).getClass();
                b33 b33Var2 = (b33) ((lf1) obj);
                b33Var2.b0(666084174);
                String str2 = ((c49) obj3).b;
                b33Var2.q(false);
                return str2;
            case DictionaryEntry.READING /* 11 */:
                ((Integer) obj2).getClass();
                ((g22) obj3).a(o42.t0(1), (lf1) obj);
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                lf1 lf1Var3 = (lf1) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                b33 b33Var3 = (b33) lf1Var3;
                if (b33Var3.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    throw null;
                }
                b33Var3.V();
                return dj9Var;
            case 13:
                sp5 sp5Var = (sp5) obj3;
                lf1 lf1Var4 = (lf1) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                b33 b33Var4 = (b33) lf1Var4;
                if (b33Var4.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    e99 e99VarJ0 = o42.j0(96, sp5Var.a());
                    s38.C(e99VarJ0 != null ? o42.q0(e99VarJ0, 144) : null, sp5Var instanceof yt, b33Var4, 0);
                } else {
                    b33Var4.V();
                }
                return dj9Var;
            case 14:
                ((Integer) obj2).getClass();
                a52.e((ce3) obj3, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 15:
                ((Integer) obj2).getClass();
                a52.c((on3) obj3, (lf1) obj, o42.t0(9));
                return dj9Var;
            case 16:
                ((Integer) obj2).getClass();
                ((wp3) obj3).a(o42.t0(1), (lf1) obj);
                return dj9Var;
            case 17:
                ((Integer) obj2).getClass();
                ky3.k((ew3) obj3, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 18:
                um umVar = (um) obj3;
                lf1 lf1Var5 = (lf1) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                b33 b33Var5 = (b33) lf1Var5;
                if (b33Var5.S(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    hl3 hl3VarG = jl8.g();
                    e86 e86Var = di3.a;
                    hl3 hl3VarD = um2.d(hl3VarG, "sync");
                    if (((ez4) b33Var5.k(i89.c)).a) {
                        b33Var5.b0(571408780);
                        jC = p81.c(((k76) b33Var5.k(i89.a)).e, 0.92f);
                    } else {
                        b33Var5.b0(571409885);
                        jC = ((k76) b33Var5.k(i89.a)).e;
                    }
                    b33Var5.q(false);
                    long j = jC;
                    ll5 ll5VarM = l68.m(il5Var, 24.0f);
                    float fFloatValue = ((Number) umVar.e()).floatValue();
                    if (fFloatValue != 0.0f) {
                        ll5VarM = yd5.D(ll5VarM, 0.0f, 0.0f, 0.0f, 0.0f, fFloatValue, null, false, 1048319);
                    }
                    fi3.a(hl3VarD, null, ll5VarM, j, b33Var5, 48, 0);
                } else {
                    b33Var5.V();
                }
                return dj9Var;
            case 19:
                Boolean bool = (Boolean) obj3;
                lf1 lf1Var6 = (lf1) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                b33 b33Var6 = (b33) lf1Var6;
                if (b33Var6.S(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    if (bool.booleanValue()) {
                        e86 e86Var2 = di3.a;
                        str = "grid";
                    } else {
                        e86 e86Var3 = di3.a;
                        str = "list";
                    }
                    fi3.a(wl1.f(null, str), un9.i(bool.booleanValue() ? R.string.library_grid : R.string.library_list, b33Var6), l68.m(il5Var, 24.0f), ((k76) b33Var6.k(i89.a)).e, b33Var6, 384, 0);
                } else {
                    b33Var6.V();
                }
                return dj9Var;
            case 20:
                cg4 cg4Var = (cg4) obj3;
                lf1 lf1Var7 = (lf1) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                b33 b33Var7 = (b33) lf1Var7;
                if (b33Var7.S(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    if (cg4Var.b.length() <= 0) {
                        i = R.string.library_empty_albums;
                    }
                    o42.j(un9.i(i, b33Var7), null, b33Var7, 0);
                } else {
                    b33Var7.V();
                }
                return dj9Var;
            case 21:
                wm6 wm6Var = (wm6) obj3;
                lf1 lf1Var8 = (lf1) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                b33 b33Var8 = (b33) lf1Var8;
                if (b33Var8.S(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    kz7.n(rw.Y(114149578, new yf0((Object) wm6Var, (byte) 10), b33Var8), wm6Var.b, wm6Var.c, 0.0f, null, b33Var8, 6, 24);
                } else {
                    b33Var8.V();
                }
                return dj9Var;
            case 22:
                eg4 eg4Var = (eg4) obj3;
                lf1 lf1Var9 = (lf1) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                b33 b33Var9 = (b33) lf1Var9;
                if (b33Var9.S(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    if (eg4Var.b.length() <= 0) {
                        i = R.string.library_empty_artists;
                    }
                    o42.j(un9.i(i, b33Var9), null, b33Var9, 0);
                } else {
                    b33Var9.V();
                }
                return dj9Var;
            case 23:
                ((Integer) obj2).getClass();
                ym4.r((jx0) obj3, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 24:
                float fFloatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ((eu8) obj3).a.i(fFloatValue2);
                return dj9Var;
            case 25:
                a86 a86Var = (a86) obj3;
                rn6 rn6Var = (rn6) obj;
                float fFloatValue3 = ((Float) obj2).floatValue();
                rn6Var.getClass();
                rn6Var.a();
                a86Var.i(a86Var.h() + fFloatValue3);
                return dj9Var;
            case 26:
                fk6 fk6Var = (fk6) obj3;
                lf1 lf1Var10 = (lf1) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                b33 b33Var10 = (b33) lf1Var10;
                if (b33Var10.S(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    z69.b(un9.i(fk6Var.e != null ? R.string.playlists_cover_explain_linked : R.string.playlists_cover_explain, b33Var10), null, ((k76) b33Var10.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var10.k(i89.b)).d, b33Var10, 0, 0, 131066);
                } else {
                    b33Var10.V();
                }
                return dj9Var;
            case 27:
                ((Integer) obj2).getClass();
                tt3.z((fc5) obj3, (lf1) obj, o42.t0(1));
                return dj9Var;
            case 28:
                ((o49) obj3).e(((dy5) obj2).a);
                return dj9Var;
            default:
                ((Integer) obj2).getClass();
                rr5.e((q15) obj3, (lf1) obj, o42.t0(1));
                return dj9Var;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.X = b;
        this.Y = obj;
    }
}
