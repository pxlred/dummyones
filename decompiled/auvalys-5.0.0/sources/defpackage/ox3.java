package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ox3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ ox3(Object obj, Object obj2, h13 h13Var, byte b) {
        this.X = b;
        this.Y = obj;
        this.h0 = obj2;
        this.Z = h13Var;
    }

    private final Object e(Object obj) {
        Object obj2;
        hh7 hh7Var = (hh7) this.Z;
        tr7 tr7Var = (tr7) this.Y;
        ny3 ny3Var = (ny3) this.h0;
        lb4 lb4Var = (lb4) obj;
        lb4Var.getClass();
        byte b = 2;
        if (tt3.o0(hh7Var, gh7.a)) {
            lb4.b0(lb4Var, "loading", s38.j, 2);
        } else {
            byte b2 = 1;
            if (hh7Var instanceof eh7) {
                Exception exc = ((eh7) hh7Var).a;
                if (((exc instanceof v4a) && ((v4a) exc).X == 0) || (exc instanceof IOException)) {
                    lb4.b0(lb4Var, "loading", s38.k, 2);
                } else {
                    lb4.b0(lb4Var, "failed", new ce1(781633088, true, new ds7(hh7Var, tr7Var, b2)), 2);
                }
            } else {
                byte b3 = 0;
                if (hh7Var instanceof dh7) {
                    yd ydVar = ((dh7) hh7Var).a;
                    sp5 sp5Var = ydVar.a;
                    ArrayList arrayList = ydVar.c;
                    if (sp5Var == null && arrayList.isEmpty()) {
                        lb4.b0(lb4Var, "empty", s38.l, 2);
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            obj2 = null;
                            break;
                        }
                        obj2 = arrayList.get(i);
                        i++;
                        if (((g76) obj2).X == yg7.X) {
                            break;
                        }
                    }
                    g76 g76Var = (g76) obj2;
                    List list = g76Var != null ? (List) g76Var.Y : null;
                    if (list == null) {
                        list = ge2.X;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list) {
                        if (obj3 instanceof oc9) {
                            arrayList2.add(obj3);
                        }
                    }
                    sp5 sp5Var2 = ydVar.a;
                    if (sp5Var2 != null) {
                        lb4.b0(lb4Var, "top-h", s38.m, 2);
                        lb4.b0(lb4Var, "top", new ce1(-903691269, true, new z6((Object) sp5Var2, (Object) ny3Var, (Object) arrayList2, (byte) 27)), 2);
                    }
                    int size2 = arrayList.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj4 = arrayList.get(i2);
                        i2++;
                        g76 g76Var2 = (g76) obj4;
                        yg7 yg7Var = (yg7) g76Var2.X;
                        List listB1 = (List) g76Var2.Y;
                        lb4Var.a0(u06.m("h:", yg7Var.name()), "title", new ce1(1121617291, true, new yf0((Object) yg7Var, (byte) 19)));
                        if (yg7Var == yg7.h0) {
                            listB1 = i81.b1(r55.a0(ydVar.b), listB1);
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj5 : listB1) {
                            if (obj5 instanceof oc9) {
                                arrayList3.add(obj5);
                            }
                        }
                        lb4Var.c0(listB1.size(), new ls7(new gs7(yg7Var, b3), listB1, (byte) 8), new ls7(new fs7((byte) 4), listB1, (byte) 9), new ce1(802480018, true, new jc1(listB1, ny3Var, arrayList3, b2)));
                    }
                } else {
                    if (!(hh7Var instanceof fh7)) {
                        k91.d();
                        return null;
                    }
                    fh7 fh7Var = (fh7) hh7Var;
                    List list2 = fh7Var.a;
                    if (list2.isEmpty()) {
                        lb4.b0(lb4Var, "empty", s38.n, 2);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj6 : list2) {
                        if (obj6 instanceof oc9) {
                            arrayList4.add(obj6);
                        }
                    }
                    lb4Var.c0(list2.size(), new ls7(new hs7(b3), list2, (byte) 10), new vv4(list2, (byte) 18), new ce1(2039820996, true, new jc1(list2, ny3Var, arrayList4, b)));
                    if (fh7Var.b != null) {
                        lb4.b0(lb4Var, "more", s38.o, 2);
                    }
                }
            }
        }
        return dj9.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x05f9  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        m92 m92Var;
        Bitmap bitmap;
        qc7 qc7Var;
        Object tg7Var;
        Object objG;
        Enum r15;
        Activity activity;
        byte b = this.X;
        byte b2 = 11;
        byte b3 = 6;
        byte b4 = 0;
        z = false;
        boolean z = false;
        byte b5 = 1;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.h0;
        Object obj3 = this.Y;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                float fFloatValue = f.floatValue();
                ((zq5) obj3).setValue(Boolean.TRUE);
                ((a86) obj2).i(fFloatValue);
                ((h13) obj4).b(f);
                return dj9Var;
            case 1:
                Integer num = (Integer) obj;
                num.getClass();
                ((aj0) obj4).c1((du6) obj2, num);
                ((zq5) obj3).setValue(null);
                return dj9Var;
            case 2:
                r74 r74Var = (r74) obj3;
                lt0 lt0Var = r74Var.X;
                h13 h13Var = (h13) obj4;
                n92 n92Var = (n92) obj;
                m92 m92Var2 = r74Var.Y;
                r74Var.Y = (m92) obj2;
                try {
                    r02 r02VarC = n92Var.H0().C();
                    y64 y64VarE = n92Var.H0().E();
                    it0 it0VarZ = n92Var.H0().z();
                    long jF = n92Var.H0().F();
                    v63 v63Var = (v63) n92Var.H0().Z;
                    r02 r02VarC2 = lt0Var.Y.C();
                    y64 y64VarE2 = lt0Var.Y.E();
                    it0 it0VarZ2 = lt0Var.Y.z();
                    long jF2 = lt0Var.Y.F();
                    eq eqVar = lt0Var.Y;
                    try {
                        v63 v63Var2 = (v63) eqVar.Z;
                        eqVar.P(r02VarC);
                        eqVar.Q(y64VarE);
                        eqVar.O(it0VarZ);
                        eqVar.R(jF);
                        eqVar.Z = v63Var;
                        it0VarZ.i();
                        try {
                            h13Var.b(r74Var);
                            it0VarZ.q();
                            eq eqVar2 = lt0Var.Y;
                            eqVar2.P(r02VarC2);
                            eqVar2.Q(y64VarE2);
                            eqVar2.O(it0VarZ2);
                            eqVar2.R(jF2);
                            eqVar2.Z = v63Var2;
                            r74Var.Y = m92Var2;
                            return dj9Var;
                        } catch (Throwable th) {
                            m92Var = m92Var2;
                            try {
                                it0VarZ.q();
                                eq eqVar3 = lt0Var.Y;
                                eqVar3.P(r02VarC2);
                                eqVar3.Q(y64VarE2);
                                eqVar3.O(it0VarZ2);
                                eqVar3.R(jF2);
                                eqVar3.Z = v63Var2;
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                                r74Var.Y = m92Var;
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        m92Var = m92Var2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    m92Var = m92Var2;
                }
            case 3:
                List list = (List) obj4;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                lb4Var.c0(list.size(), null, new b9(list, (byte) 21), new ce1(802480018, true, new lr6(list, (k76) obj3, (b89) obj2, (byte) 3)));
                return dj9Var;
            case 4:
                Void r0 = (Void) obj;
                ((lu1) obj4).k((cs0) obj3, dk1.a((Context) obj2));
                return r0;
            case 5:
                bi4 bi4Var = (bi4) obj4;
                xm xmVar = new xm((nh4) obj2, (zq5) obj3, (byte) 3);
                bi4Var.g().a(xmVar);
                return new e0(bi4Var, xmVar, b2);
            case 6:
                bi4 bi4Var2 = (bi4) obj3;
                ad7 ad7Var = new ad7();
                n43 n43Var = new n43((gi4) obj2, ad7Var, (h13) obj4, (byte) 2);
                bi4Var2.g().a(n43Var);
                return new d0((Object) bi4Var2, (Object) n43Var, (Object) ad7Var, (byte) 3);
            case 7:
                bi4 bi4Var3 = (bi4) obj3;
                ad7 ad7Var2 = new ad7();
                n43 n43Var2 = new n43((ki4) obj2, ad7Var2, (h13) obj4, b5);
                bi4Var3.g().a(n43Var2);
                return new d0((Object) bi4Var3, (Object) n43Var2, (Object) ad7Var2, (byte) 4);
            case 8:
                p84 p84Var = (p84) obj;
                p84Var.getClass();
                List list2 = p64.a;
                p84Var.b0(list2.size(), new yf4(new wr4((byte) 27), list2, (byte) 14), null, new vv4(list2, b5), new ce1(-1117249557, true, new bz4(list2, obj3, obj4, obj2, (byte) 0)));
                return dj9Var;
            case 9:
                v05 v05Var = (v05) obj3;
                m05 m05Var = (m05) obj2;
                int i = ((wk7) obj4).c;
                List listI = v05Var.i();
                e86 e86Var = v05Var.K;
                if (listI.isEmpty()) {
                    long j = ((k05) v05Var.g.get(i)).b;
                    if (v05Var.h && j >= 0 && !m05Var.b(j) && v05Var.b.e) {
                        v05Var.k(false);
                        m05Var.a(j);
                    }
                } else {
                    List listI2 = v05Var.i();
                    if (listI2.contains(Integer.valueOf(i))) {
                        e86Var.setValue(i81.Z0(listI2, Integer.valueOf(i)));
                    } else if (listI2.size() >= 5) {
                        m05Var.d();
                    } else {
                        e86Var.setValue(i81.j1(i81.a1(Integer.valueOf(i), listI2)));
                    }
                    if (!tt3.o0(v05Var.i(), listI2)) {
                        m05Var.c(v05Var.i());
                    }
                }
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                u15 u15Var = (u15) obj4;
                ej6 ej6Var = (ej6) obj3;
                sr2 sr2Var = (sr2) obj2;
                n92 n92Var2 = (n92) obj;
                n92Var2.getClass();
                float fFloatValue2 = ((Number) u15Var.b.e()).floatValue();
                if (fFloatValue2 > 0.0f && fFloatValue2 < 1.0f && u15Var.k && (bitmap = ej6Var.q) != null && (qc7Var = u15Var.h) != null) {
                    if (u15Var.m || u15Var.g == null) {
                        x64 x64Var = ej6Var.k;
                        x64 x64Var2 = u15Var.d;
                        x64 x64Var3 = u15Var.e;
                        x64 x64Var4 = u15Var.f;
                        if (x64Var != null && x64Var2 != null && x64Var3 != null && x64Var4 != null && x64Var.N() && x64Var2.N() && x64Var3.N() && x64Var4.N()) {
                            long jG0 = x64Var.g0(x64Var2, 0L);
                            try {
                                tg7Var = x64Var3.k0(x64Var4, false);
                            } catch (Throwable th5) {
                                tg7Var = new tg7(th5);
                            }
                            if (tg7Var instanceof tg7) {
                                tg7Var = null;
                            }
                            qc7 qc7Var2 = (qc7) tg7Var;
                            if (qc7Var2 != null && qc7Var2.c - qc7Var2.a > 1.0f && qc7Var2.d - qc7Var2.b > 1.0f) {
                                u15Var.g = qc7Var2.j(jG0);
                                u15Var.m = false;
                            }
                        }
                    }
                    qc7 qc7Var3 = u15Var.g;
                    if (qc7Var3 != null) {
                        float f2 = qc7Var3.d;
                        float f3 = qc7Var3.b;
                        float fB = wl1.b(fFloatValue2, 1.0f, u15Var.c, f3);
                        float f4 = 1.0f - fFloatValue2;
                        float f5 = 1.0f - (f4 * f4);
                        float fC = zi6.c(qc7Var.c - qc7Var.a, qc7Var3.c - qc7Var3.a, f5);
                        if (fC < 1.0f) {
                            fC = 1.0f;
                        }
                        float f6 = f2 - f3;
                        float fC2 = zi6.c(qc7Var.d - qc7Var.b, f6, f5);
                        if (fC2 < 1.0f) {
                            fC2 = 1.0f;
                        }
                        float fC3 = zi6.c(Float.intBitsToFloat((int) (qc7Var.c() >> 32)), Float.intBitsToFloat((int) (qc7Var3.c() >> 32)), fFloatValue2);
                        float fC4 = zi6.c(Float.intBitsToFloat((int) (qc7Var.c() & 4294967295L)), (f6 / 2.0f) + fB, fFloatValue2);
                        float fA = v62.A(zi6.c(u15Var.i, n92Var2.D0(12.0f), f5), 0.0f, Math.min(fC, fC2) / 2.0f);
                        float fS = 1.0f - k02.S((fFloatValue2 - 0.96f) / 0.04f);
                        if (fS > 0.0f) {
                            sr2Var.b(xf.b(n92Var2.H0().z()), bitmap, fC3, fC4, fC, fC2, fA, 0.0f, fS, 0.0f, u15Var.j ? 1.0f - k02.S(fFloatValue2 / 0.5f) : 0.0f, 0.0f);
                        }
                    }
                }
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                aj0 aj0Var = (aj0) obj4;
                String str = ((fe8) obj3).X;
                pj8 pj8Var = (pj8) obj2;
                aj0Var.c1(p25.b, ((Boolean) obj).booleanValue() ? kz7.n0((Set) pj8Var.getValue(), str) : kz7.t0((Set) pj8Var.getValue(), str));
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                rr5.Y((im1) obj4, null, null, new s6(obj3, obj2, ((Boolean) obj).booleanValue(), (ek1) null, (byte) 9), 3);
                return dj9Var;
            case 13:
                um umVar = (um) obj3;
                yj5 yj5Var = (yj5) obj2;
                x64 x64Var5 = (x64) obj;
                x64Var5.getClass();
                if (Math.abs(((Number) ((um) obj4).e()).floatValue() - 1.0f) < 0.001f && ((Number) umVar.e()).floatValue() == 0.0f) {
                    yj5Var.e.b(w02.T(x64Var5).k0(x64Var5, true));
                }
                return dj9Var;
            case 14:
                xo5 xo5Var = (xo5) obj3;
                ad7 ad7Var3 = (ad7) obj2;
                if (((Set) obj4).contains(obj) && (objG = xo5Var.b.g(obj)) != null) {
                    if (objG instanceof uq5) {
                        uq5 uq5Var = (uq5) objG;
                        Object[] objArr = uq5Var.b;
                        long[] jArr = uq5Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j2 = jArr[i2];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                                    for (int i4 = 0; i4 < i3; i4++) {
                                        if ((255 & j2) < 128) {
                                            ex7 ex7Var = (ex7) objArr[(i2 << 3) + i4];
                                            Object obj5 = ad7Var3.X;
                                            Object obj6 = obj5;
                                            if (obj5 == null) {
                                                ArrayList arrayList = new ArrayList();
                                                ad7Var3.X = arrayList;
                                                obj6 = arrayList;
                                            }
                                            ((List) obj6).add(ex7Var);
                                        }
                                        j2 >>= 8;
                                    }
                                    if (i3 == 8) {
                                        if (i2 != length) {
                                            i2++;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        ex7 ex7Var2 = (ex7) objG;
                        Object obj7 = ad7Var3.X;
                        Object obj8 = obj7;
                        if (obj7 == null) {
                            ArrayList arrayList2 = new ArrayList();
                            ad7Var3.X = arrayList2;
                            obj8 = arrayList2;
                        }
                        ((List) obj8).add(ex7Var2);
                    }
                }
                return dj9Var;
            case 15:
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                List list3 = ((m38) obj4).b;
                lb4Var2.c0(list3.size(), new yf4(new o84((byte) 23), list3, (byte) 20), new vv4(list3, b3), new ce1(2039820996, true, new z56(list3, (ny3) obj3, (List) obj2, b4)));
                return dj9Var;
            case 16:
                pj8 pj8Var2 = (pj8) obj2;
                n92 n92Var3 = (n92) obj;
                Float fValueOf = Float.valueOf(1.0f);
                n92Var3.getClass();
                Float fValueOf2 = Float.valueOf(0.0f);
                long j3 = ((p81) ((pj8) obj3).getValue()).a;
                boolean z2 = ((k76) obj4).n;
                n92.T0(n92Var3, n69.z(new g76[]{new g76(fValueOf2, new p81(p81.c(j3, z2 ? 0.26f : 0.18f))), new g76(fValueOf, new p81(0L))}, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var3.b() >> 32)) * 0.92f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), Float.intBitsToFloat((int) (n92Var3.b() >> 32)) * 0.9f), 0L, 0L, 0.0f, null, 0, 126);
                n92.T0(n92Var3, n69.z(new g76[]{new g76(fValueOf2, new p81(p81.c(((p81) pj8Var2.getValue()).a, z2 ? 0.16f : 0.12f))), new g76(fValueOf, new p81(0L))}, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var3.b() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (n92Var3.b() >> 32)) * 0.05f) << 32), Float.intBitsToFloat((int) (n92Var3.b() >> 32)) * 0.7f), 0L, 0L, 0.0f, null, 0, 126);
                return dj9Var;
            case 17:
                h13 h13Var2 = (h13) obj4;
                Context context = (Context) obj2;
                List list4 = (List) obj;
                list4.getClass();
                mr6 mr6Var = ((it6) obj3).c;
                if (mr6Var != null && !list4.isEmpty()) {
                    context.getClass();
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    File file = new File(mr6Var.a, "sticker");
                    file.mkdirs();
                    h13Var2.b(new am8(applicationContext, file, i81.m1(list4, 10), ge2.X, null, true));
                }
                return dj9Var;
            case 18:
                it6 it6Var = (it6) obj4;
                zq5 zq5Var = (zq5) obj2;
                String str2 = (String) obj;
                str2.getClass();
                String str3 = (String) ((zq5) obj3).getValue();
                it6Var.getClass();
                if (str3 == null) {
                    String strJ = it6.j(str2);
                    if (strJ != null) {
                        if (it6Var.s().k.size() >= 6) {
                            it6Var.E.i(Integer.valueOf(R.string.poster_msg_text_limit));
                        } else {
                            String string = UUID.randomUUID().toString();
                            string.getClass();
                            String strA0 = rp8.A0(10, string);
                            w69 w69Var = new w69(strA0, strJ, a89.Y, -1, it6Var.s().a.X / 2.0f, it6Var.s().a.Y * 0.42f, 1.0f, 0.0f);
                            sw8 sw8Var = au1.a;
                            float f7 = au1.b(w69Var, it6Var.K.a).f;
                            if (f7 > it6Var.s().a.X * 0.84f) {
                                w69Var = w69.a(w69Var, null, null, null, 0, 0.0f, 0.0f, v62.A((it6Var.s().a.X * 0.84f) / f7, 0.3f, 1.0f), 0.0f, 191);
                            }
                            fp6 fp6VarS = it6Var.s();
                            fp6VarS.getClass();
                            fp6 fp6VarA = fp6.a(fp6VarS, null, null, null, null, null, null, 0.0f, null, null, null, i81.a1(w69Var, fp6VarS.k), null, 0, null, null, 31743);
                            if (!tt3.o0(fp6VarA, fp6VarS)) {
                                fp6 fp6Var = it6Var.I;
                                if (fp6Var != null) {
                                    fp6VarS = fp6Var;
                                }
                                it6Var.M(fp6VarS);
                                it6Var.I = null;
                                it6Var.c0(fp6VarA);
                                it6Var.f();
                            }
                            it6Var.i0(new ju7(strA0));
                        }
                    }
                } else {
                    String strJ2 = it6.j(str2);
                    if (strJ2 != null) {
                        it6Var.p0(str3, false, new sj6(strJ2, (byte) 13));
                    }
                }
                zq5Var.setValue(null);
                return dj9Var;
            case 19:
                lb4 lb4Var3 = (lb4) obj;
                lb4Var3.getClass();
                List list5 = (List) ((it6) obj3).e.getValue();
                lb4Var3.c0(list5.size(), new yf4(new vq6(b2), list5, (byte) 24), new vv4(list5, (byte) 9), new ce1(802480018, true, new lr6(list5, (Set) obj2, (h13) obj4, b4)));
                return dj9Var;
            case 20:
                fm8 fm8Var = (fm8) obj3;
                d2a d2aVar = (d2a) obj2;
                fp6 fp6Var2 = (fp6) obj;
                fp6Var2.getClass();
                List list6 = fp6Var2.j;
                or6 or6Var = fp6Var2.a;
                float fC5 = ((d2aVar.c() - 0.5f) * 240.0f) + (or6Var.X / 2.0f);
                float f8 = or6Var.Y;
                return fp6.a(fp6Var2, null, null, null, null, null, null, 0.0f, null, null, i81.a1(new dm8((String) obj4, fm8Var, null, fC5, (0.3f * f8) + (d2aVar.c() * f8 * 0.25f), 1.0f, 0.0f, false), list6), null, null, 0, null, null, 32255);
            case 21:
                Enum r11 = (Enum) obj3;
                Enum[] enumArr = (Enum[]) obj2;
                qq5 qq5Var = (qq5) obj;
                qq5Var.getClass();
                String str4 = (String) qq5Var.c((gu6) obj4);
                if (str4 == null) {
                    return r11;
                }
                int length2 = enumArr.length;
                while (true) {
                    if (b4 < length2) {
                        Enum r2 = enumArr[b4];
                        if (tt3.o0(r2.name(), str4)) {
                            r15 = r2;
                        } else {
                            b4++;
                        }
                    } else {
                        r15 = null;
                    }
                }
                return r15 == null ? r11 : r15;
            case 22:
                tk7 tk7Var = (tk7) obj;
                tk7Var.getClass();
                ((ej6) obj3).p = false;
                ((f13) obj2).a();
                ((h13) obj4).b(tk7Var);
                return dj9Var;
            case 23:
                um umVar2 = (um) obj3;
                long j4 = ((ai6) obj2).a;
                n92 n92Var4 = (n92) obj;
                n92Var4.getClass();
                float fFloatValue3 = ((Number) ((um) obj4).e()).floatValue();
                if (fFloatValue3 > 0.001f) {
                    float fFloatValue4 = ((Number) umVar2.e()).floatValue();
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var4.b() >> 32)) * fFloatValue4;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n92Var4.b() & 4294967295L)) * fFloatValue4;
                    float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (n92Var4.b() >> 32)) - fIntBitsToFloat) / 2.0f;
                    float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (n92Var4.b() & 4294967295L)) - fIntBitsToFloat2) / 2.0f;
                    float fD0 = n92Var4.D0(14.0f);
                    long jFloatToRawIntBits = (Float.floatToRawIntBits(fD0) << 32) | (Float.floatToRawIntBits(fD0) & 4294967295L);
                    n92.b0(n92Var4, n69.F(r55.Z(new p81(p81.c(j4, 0.2f)), new p81(p81.c(j4, 0.09f))), fIntBitsToFloat4, fIntBitsToFloat4 + fIntBitsToFloat2, 8), (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), jFloatToRawIntBits, fFloatValue3, null, 224);
                    n92.M(n92Var4, p81.c(j4, 0.14f), (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), jFloatToRawIntBits, new bq8(n92Var4.D0(0.5f), 0.0f, 0, 0, null, 30), fFloatValue3, 192);
                }
                return dj9Var;
            case 24:
                ud6 ud6Var = (ud6) obj4;
                ud6 ud6Var2 = (ud6) obj3;
                td6 td6Var = (td6) obj;
                td6Var.getClass();
                td6.C(td6Var, ud6Var, 0, 0);
                td6.C(td6Var, ud6Var2, ud6Var.X, 0);
                td6.C(td6Var, (ud6) obj2, ud6Var.X + ud6Var2.X, 0);
                return dj9Var;
            case 25:
                xa7 xa7Var = (xa7) obj4;
                Context baseContext = (Context) obj2;
                zq5 zq5Var2 = (zq5) obj3;
                if (((Boolean) obj).booleanValue()) {
                    zq5Var2.setValue(Boolean.FALSE);
                    xa7Var.c();
                } else {
                    baseContext.getClass();
                    while (true) {
                        if (baseContext instanceof Activity) {
                            activity = (Activity) baseContext;
                        } else if (baseContext instanceof ContextWrapper) {
                            baseContext = ((ContextWrapper) baseContext).getBaseContext();
                            baseContext.getClass();
                        } else {
                            activity = null;
                        }
                    }
                    if (activity != null && !st3.J(activity, "android.permission.RECORD_AUDIO")) {
                        z = true;
                    }
                    zq5Var2.setValue(Boolean.valueOf(z));
                    xa7Var.a();
                    xa7Var.b(new kb7(db7.X));
                }
                return dj9Var;
            case 26:
                on7 on7Var = (on7) obj4;
                tn7 tn7Var = (tn7) obj2;
                tq5 tq5Var = on7Var.Y;
                if (tq5Var.b(obj3)) {
                    ju1.o("Key ", obj3, " was used multiple times ");
                    return null;
                }
                on7Var.X.remove(obj3);
                tq5Var.m(obj3, tn7Var);
                return new d0(on7Var, obj3, tn7Var, b3);
            case 27:
                List list7 = (List) obj4;
                lb4 lb4Var4 = (lb4) obj;
                lb4Var4.getClass();
                lb4Var4.c0(list7.size(), new ls7(new uo7((byte) 26), list7, b3), new vv4(list7, (byte) 16), new ce1(2039820996, true, new bz4(list7, obj3, (Object) list7, obj2, (byte) 2)));
                return dj9Var;
            case 28:
                return e(obj);
            default:
                kv2 kv2Var = (kv2) obj2;
                String str5 = (String) obj;
                str5.getClass();
                ((zq5) obj3).setValue(str5);
                ((tr7) obj4).l(str5);
                try {
                    kv2.a(kv2Var);
                } catch (Throwable unused) {
                }
                return dj9Var;
        }
    }

    public /* synthetic */ ox3(Object obj, Object obj2, zq5 zq5Var, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.Y = zq5Var;
    }

    public /* synthetic */ ox3(Object obj, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = obj2;
        this.h0 = obj3;
    }

    public /* synthetic */ ox3(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
    }
}
