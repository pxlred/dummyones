package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.StaticLayout;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.lyrics.share.ShareVideoActivity;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class kb implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ kb(zq5 zq5Var, wp3 wp3Var, xc7 xc7Var, im1 im1Var) {
        this.X = (byte) 11;
        this.h0 = zq5Var;
        this.Y = wp3Var;
        this.i0 = xc7Var;
        this.Z = im1Var;
    }

    private final Object e(Object obj) {
        um umVar = (um) this.Y;
        a86 a86Var = (a86) this.Z;
        um umVar2 = (um) this.h0;
        um umVar3 = (um) this.i0;
        z63 z63Var = (z63) obj;
        z63Var.getClass();
        float fAbs = Math.abs(umVar.f() ? ((Number) umVar.a.b.b(umVar.d.Z)).floatValue() : a86Var.h()) / 3.0f;
        z63Var.q(((Number) umVar2.e()).floatValue() / (1.0f - v62.A(0.075f * fAbs, -0.2f, 0.2f)));
        z63Var.i((1.0f - v62.A(fAbs * 0.025f, -0.2f, 0.2f)) * ((Number) umVar3.e()).floatValue());
        return dj9.a;
    }

    private final Object g(Object obj) {
        xc7 xc7Var = (xc7) this.Y;
        vc7 vc7Var = (vc7) this.Z;
        jp9 jp9Var = (jp9) this.i0;
        zq5 zq5Var = (zq5) this.h0;
        xc7Var.X = 0.0f;
        rb2 rb2Var = o47.a;
        zq5Var.setValue(Boolean.FALSE);
        vc7Var.X = false;
        yp ypVar = jp9Var.a;
        ip9 ip9Var = (ip9) ypVar.Y;
        vr1[] vr1VarArr = ip9Var.d;
        rt.F0(0, vr1VarArr.length, null, vr1VarArr);
        ip9Var.e = 0;
        ip9 ip9Var2 = (ip9) ypVar.Z;
        vr1[] vr1VarArr2 = ip9Var2.d;
        rt.F0(0, vr1VarArr2.length, null, vr1VarArr2);
        ip9Var2.e = 0;
        ypVar.X = 0L;
        return dj9.a;
    }

    private final Object h(Object obj) throws Throwable {
        long j;
        um umVar = (um) this.Y;
        b86 b86Var = (b86) this.Z;
        b86 b86Var2 = (b86) this.i0;
        zq5 zq5Var = (zq5) this.h0;
        n92 n92Var = (n92) obj;
        n92Var.getClass();
        n92.I0(n92Var, b86Var.h() << 32, 0L, 0L, 0.0f, null, 0, 126);
        if (b86Var2.h() != b86Var.h()) {
            float fFloatValue = ((Number) umVar.e()).floatValue();
            if (fFloatValue < 1.0f) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (n92Var.b() >> 32)) * fFloatValue;
                float fIntBitsToFloat2 = ((Boolean) zq5Var.getValue()).booleanValue() ? Float.intBitsToFloat((int) (n92Var.b() >> 32)) - fIntBitsToFloat : 0.0f;
                float f = fIntBitsToFloat2 + fIntBitsToFloat;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (n92Var.b() & 4294967295L));
                eq eqVarH0 = n92Var.H0();
                long jF = eqVarH0.F();
                eqVarH0.z().i();
                try {
                    ((n85) eqVarH0.Y).x(fIntBitsToFloat2, 0.0f, f, fIntBitsToFloat3, 1);
                    j = jF;
                } catch (Throwable th) {
                    th = th;
                    j = jF;
                }
                try {
                    n92.I0(n92Var, b86Var2.h() << 32, 0L, 0L, 0.0f, null, 0, 126);
                    wl1.t(eqVarH0, j);
                } catch (Throwable th2) {
                    th = th2;
                    wl1.t(eqVarH0, j);
                    throw th;
                }
            } else {
                n92.I0(n92Var, b86Var2.h() << 32, 0L, 0L, 0.0f, null, 0, 126);
            }
        }
        return dj9.a;
    }

    private final Object i(Object obj) {
        qk7 qk7Var = (qk7) this.Y;
        List list = (List) this.Z;
        ny3 ny3Var = (ny3) this.h0;
        h13 h13Var = (h13) this.i0;
        lb4 lb4Var = (lb4) obj;
        lb4Var.getClass();
        String str = qk7Var.a;
        byte b = 7;
        if (str != null) {
            lb4.b0(lb4Var, null, new ce1(-1399358037, true, new gc1(str, b)), 3);
        }
        lb4Var.c0(list.size(), null, new vv4(list, (byte) 20), new ce1(802480018, true, new lr6(list, ny3Var, h13Var, b)));
        return dj9.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x034e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0336 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0358 A[PHI: r0
      0x0358: PHI (r0v139 int) = (r0v138 int), (r0v138 int), (r0v138 int), (r0v138 int), (r0v145 int) binds: [B:70:0x0285, B:71:0x0287, B:73:0x0291, B:75:0x02c1, B:354:0x0358] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0364  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Resources.NotFoundException {
        Object tg7Var;
        boolean zBooleanValue;
        pj8 pj8Var;
        boolean z;
        boolean z2;
        int i;
        float f;
        int i2;
        boolean z3;
        byte b = this.X;
        byte b2 = 12;
        byte b3 = 22;
        byte b4 = 7;
        byte b5 = 3;
        byte b6 = 2;
        Activity activity = null;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.i0;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        switch (b) {
            case 0:
                Context context = (Context) obj5;
                im1 im1Var = (im1) obj4;
                zq5 zq5Var = (zq5) obj3;
                zq5 zq5Var2 = (zq5) obj2;
                ((gi4) obj).getClass();
                boolean zH = t.h(context);
                if (zH && !((Boolean) zq5Var.getValue()).booleanValue()) {
                    px1 px1Var = w32.a;
                    rr5.Y(im1Var, mw1.Z, null, new v7(context, ek1Var, b5), 2);
                }
                zq5Var.setValue(Boolean.valueOf(zH));
                PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
                if (powerManager == null) {
                    zBooleanValue = true;
                } else {
                    try {
                        tg7Var = Boolean.valueOf(powerManager.isIgnoringBatteryOptimizations(context.getPackageName()));
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    Boolean bool = Boolean.TRUE;
                    boolean z4 = tg7Var instanceof tg7;
                    Object obj6 = tg7Var;
                    if (z4) {
                        obj6 = bool;
                    }
                    zBooleanValue = ((Boolean) obj6).booleanValue();
                }
                zq5Var2.setValue(Boolean.valueOf(zBooleanValue));
                return new pb();
            case 1:
                n92 n92Var = (n92) obj;
                n92Var.getClass();
                n92.I0(n92Var, ((p81) ((pj8) obj5).getValue()).a, 0L, 0L, 0.0f, null, 0, 126);
                float fH = (((a86) obj4).h() / 48.0f) * 2.0f * 3.1415927f;
                float fMax = Math.max(Float.intBitsToFloat((int) (n92Var.b() >> 32)), Float.intBitsToFloat((int) (n92Var.b() & 4294967295L))) * 0.75f;
                double d = fH;
                long jFloatToRawIntBits = (Float.floatToRawIntBits(yf9.a((float) Math.cos(d), 0.15f, 0.3f, Float.intBitsToFloat((int) (n92Var.b() >> 32)))) << 32) | (Float.floatToRawIntBits(yf9.a((float) Math.sin(fH * 1.0f), 0.12f, 0.3f, Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)))) & 4294967295L);
                long jFloatToRawIntBits2 = (Float.floatToRawIntBits(yf9.a((float) Math.sin(d), 0.15f, 0.7f, Float.intBitsToFloat((int) (n92Var.b() >> 32)))) << 32) | (Float.floatToRawIntBits(yf9.a((float) Math.cos(d), 0.1f, 0.72f, Float.intBitsToFloat((int) (n92Var.b() & 4294967295L)))) & 4294967295L);
                p81 p81Var = (p81) ((pj8) obj3).getValue();
                long j = p81Var.a;
                n92.R0(n92Var, n69.x(r55.Z(p81Var, new p81(0L)), jFloatToRawIntBits, fMax), fMax, jFloatToRawIntBits, 0.0f, 120);
                p81 p81Var2 = (p81) ((pj8) obj2).getValue();
                long j2 = p81Var2.a;
                n92.R0(n92Var, n69.x(r55.Z(p81Var2, new p81(0L)), jFloatToRawIntBits2, fMax), fMax, jFloatToRawIntBits2, 0.0f, 120);
                n92.I0(n92Var, p81.c(-72057594037927936L, 0.22f), 0L, 0L, 0.0f, null, 0, 126);
                return dj9Var;
            case 2:
                um umVar = (um) obj5;
                ro roVar = (ro) obj4;
                h13 h13Var = (h13) obj3;
                vc7 vc7Var = (vc7) obj2;
                po poVar = (po) obj;
                ro roVar2 = umVar.d;
                ut8.q(poVar, roVar2);
                e86 e86Var = poVar.e;
                Object objC = umVar.c(e86Var.getValue());
                if (!tt3.o0(objC, e86Var.getValue())) {
                    roVar2.Y.setValue(objC);
                    roVar.Y.setValue(objC);
                    if (h13Var != null) {
                        h13Var.b(umVar);
                    }
                    poVar.a();
                    vc7Var.X = true;
                } else if (h13Var != null) {
                    h13Var.b(umVar);
                }
                return dj9Var;
            case 3:
                List list = (List) obj5;
                lb4 lb4Var = (lb4) obj;
                lb4Var.getClass();
                lb4Var.c0(list.size(), new z8(new n((byte) 21), list, (byte) 8), new b9(list, (byte) 4), new ce1(2039820996, true, new pw(list, (wp7) obj3, (String) obj2, list, (byte) 0)));
                if (((Boolean) ((e14) obj4).h.getValue()).booleanValue()) {
                    lb4.b0(lb4Var, "more", r55.b, 2);
                }
                return dj9Var;
            case 4:
                List list2 = (List) obj4;
                p84 p84Var = (p84) obj;
                p84Var.getClass();
                p84Var.b0(list2.size(), new z8(new n(b3), list2, (byte) 9), null, new b9(list2, (byte) 5), new ce1(-1942245546, true, new lw(list2, (wp7) obj2, (Context) obj5, (byte) 1)));
                if (((Boolean) ((e14) obj3).h.getValue()).booleanValue()) {
                    p84.a0(p84Var, null, null, r55.c, 7);
                }
                return dj9Var;
            case 5:
                u45 u45Var = (u45) obj5;
                c21 c21Var = (c21) obj3;
                h13 h13Var2 = (h13) obj2;
                z01 z01Var = (z01) i81.M0(c21Var.a(((u45Var.a.h() - u45Var.e) - 1000) + ((long) ((Float.intBitsToFloat((int) (((dy5) obj).a >> 32)) / ((int) (((cu8) ((vn6) obj4)).C0 >> 32))) * 12000.0f))), c21Var.i);
                if (z01Var != null) {
                    ek1Var = z01Var.c != null ? z01Var : null;
                    if (ek1Var != null) {
                        h13Var2.b(ek1Var);
                    }
                }
                return dj9Var;
            case 6:
                HashMap map = (HashMap) obj5;
                yy2 yy2Var = (yy2) obj4;
                yc7 yc7Var = (yc7) obj3;
                yc7 yc7Var2 = (yc7) obj2;
                xb8 xb8Var = (xb8) obj;
                xb8Var.getClass();
                String str = xb8Var.a;
                if (!rp8.e0(str) && !map.containsKey(str)) {
                    int size = map.size();
                    map.put(str, Integer.valueOf(size));
                    yy2Var.x(new oc(size, xb8Var, b6), "song");
                    if (xb8Var.k != null) {
                        yc7Var.X++;
                    }
                    if (xb8Var.l != null) {
                        yc7Var2.X++;
                    }
                }
                return dj9Var;
            case 7:
                long[] jArr = (long[]) obj4;
                yc7 yc7Var3 = (yc7) obj3;
                yy2 yy2Var2 = (yy2) obj2;
                if6 if6Var = (if6) obj;
                if6Var.getClass();
                Integer num = (Integer) ((HashMap) obj5).get(if6Var.b);
                if (num != null) {
                    int iIntValue = num.intValue();
                    int i3 = yc7Var3.X;
                    int i4 = i3 * 3;
                    jArr[i4] = iIntValue;
                    jArr[i4 + 1] = if6Var.c;
                    jArr[i4 + 2] = if6Var.d;
                    int i5 = i3 + 1;
                    yc7Var3.X = i5;
                    if (i5 == 500 && i5 != 0) {
                        yy2Var2.x(new p70(jArr, yc7Var3, b2), "removed");
                        yc7Var3.X = 0;
                    }
                }
                return dj9Var;
            case 8:
                rc4 rc4Var = (rc4) obj5;
                q69 q69Var = (q69) obj4;
                h69 h69Var = (h69) obj3;
                ol3 ol3Var = (ol3) obj2;
                if (rc4Var.b()) {
                    xd5 xd5Var = rc4Var.d;
                    fl1 fl1Var = rc4Var.v;
                    fl1 fl1Var2 = rc4Var.w;
                    ad7 ad7Var = new ad7();
                    zu7 zu7Var = new zu7(xd5Var, fl1Var, ad7Var, b2);
                    af6 af6Var = q69Var.a;
                    af6Var.e(h69Var, ol3Var, zu7Var, fl1Var2);
                    t69 t69Var = new t69(q69Var, af6Var);
                    q69Var.b.set(t69Var);
                    ad7Var.X = t69Var;
                    rc4Var.e = t69Var;
                }
                return new ik((byte) 5);
            case 9:
                p28 p28Var = (p28) obj5;
                g84 g84Var = p28Var.w;
                g84 g84Var2 = p28Var.t;
                g84 g84Var3 = p28Var.s;
                pj8 pj8Var2 = (pj8) obj4;
                pj8 pj8Var3 = (pj8) obj3;
                pj8 pj8Var4 = (pj8) obj2;
                z63 z63Var = (z63) obj;
                float fFloatValue = pj8Var2 != null ? ((Number) pj8Var2.getValue()).floatValue() : 1.0f;
                lu1 lu1Var = p28Var.c;
                a86 a86Var = (a86) lu1Var.Y;
                a86 a86Var2 = (a86) lu1Var.h0;
                p28Var.j = fFloatValue;
                boolean z5 = p28Var.c() && lu1Var.l();
                hr5 hr5Var = hr5.h0;
                hr5 hr5Var2 = hr5.Z;
                if (z5 && p28Var.a() == hr5Var2 && ((um) g84Var3.getValue()).f()) {
                    fFloatValue = (a86Var.h() - p28Var.o) + ((Number) ((um) g84Var3.getValue()).e()).floatValue();
                } else if (z5 && (p28Var.a() == hr5Var2 || p28Var.a() == hr5Var)) {
                    fFloatValue = a86Var.h();
                }
                if (p28Var.c()) {
                    p28Var.f = fFloatValue;
                }
                z63Var.m(fFloatValue);
                float fFloatValue2 = pj8Var3 != null ? ((Number) pj8Var3.getValue()).floatValue() : 1.0f;
                p28Var.k = fFloatValue2;
                boolean z6 = p28Var.c() && lu1Var.m();
                if (z6 && p28Var.a() == hr5Var2 && ((um) g84Var2.getValue()).f()) {
                    fFloatValue2 = (a86Var2.h() - p28Var.p) + ((Number) ((um) g84Var2.getValue()).e()).floatValue();
                } else if (z6 && (p28Var.a() == hr5Var2 || p28Var.a() == hr5Var)) {
                    fFloatValue2 = a86Var2.h();
                }
                if (p28Var.c()) {
                    p28Var.g = fFloatValue2;
                    if (z6) {
                        a86Var2.h();
                    }
                    if (z6) {
                        jp9 jp9Var = p28Var.x;
                        if (jp9Var == null) {
                            jp9Var = new jp9();
                            p28Var.x = jp9Var;
                        }
                        pj8Var = pj8Var4;
                        jp9Var.a(ta2.d(fa9.a(p28Var.d)), (Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue2) << 32));
                    } else {
                        pj8Var = pj8Var4;
                    }
                }
                z63Var.q(fFloatValue2);
                z63Var.i(fFloatValue2);
                long jA = pj8Var != null ? ((qd9) pj8Var.getValue()).a : ut8.a(0.5f, 0.5f);
                p28Var.n = jA;
                boolean z7 = p28Var.c() && ((Boolean) ((e86) lu1Var.i0).getValue()).booleanValue();
                if (z7 && p28Var.a() == hr5Var2 && ((um) g84Var.getValue()).f()) {
                    jA = ((qd9) ((um) g84Var.getValue()).e()).a;
                } else if (z7 && (p28Var.a() == hr5Var2 || p28Var.a() == hr5Var)) {
                    jA = ((qd9) ((e86) lu1Var.j0).getValue()).a;
                }
                if (p28Var.c()) {
                    p28Var.h = jA;
                }
                z63Var.N0(jA);
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                List list3 = (List) obj5;
                String str2 = (String) obj4;
                cv2 cv2Var = (cv2) obj3;
                StaticLayout staticLayout = (StaticLayout) obj2;
                int iIntValue2 = ((Integer) obj).intValue();
                int iB = v62.B(((tt9) list3.get(iIntValue2)).b, 0, str2.length());
                while (iB > ((tt9) list3.get(iIntValue2)).a && y76.L(str2.charAt(iB - 1))) {
                    iB--;
                }
                return Float.valueOf(cv2Var.b(staticLayout, iB) + cv2Var.l);
            case DictionaryEntry.READING /* 11 */:
                wp3 wp3Var = (wp3) obj5;
                xc7 xc7Var = (xc7) obj2;
                im1 im1Var2 = (im1) obj4;
                long jLongValue = ((Long) obj).longValue();
                pj8 pj8Var5 = (pj8) ((zq5) obj3).getValue();
                long jLongValue2 = pj8Var5 != null ? ((Number) pj8Var5.getValue()).longValue() : jLongValue;
                long j3 = wp3Var.c;
                dr5 dr5Var = wp3Var.a;
                if (j3 == Long.MIN_VALUE || xc7Var.X != ut8.l(im1Var2.H())) {
                    wp3Var.c = jLongValue;
                    Object[] objArr = dr5Var.X;
                    int i6 = dr5Var.Z;
                    for (int i7 = 0; i7 < i6; i7++) {
                        ((up3) objArr[i7]).j0 = true;
                    }
                    xc7Var.X = ut8.l(im1Var2.H());
                }
                float f2 = xc7Var.X;
                if (f2 == 0.0f) {
                    Object[] objArr2 = dr5Var.X;
                    int i8 = dr5Var.Z;
                    for (int i9 = 0; i9 < i8; i9++) {
                        up3 up3Var = (up3) objArr2[i9];
                        up3Var.Z.setValue(up3Var.h0.c);
                        up3Var.j0 = true;
                    }
                } else {
                    long j4 = (long) ((jLongValue2 - wp3Var.c) / f2);
                    Object[] objArr3 = dr5Var.X;
                    int i10 = dr5Var.Z;
                    boolean z8 = true;
                    for (int i11 = 0; i11 < i10; i11++) {
                        up3 up3Var2 = (up3) objArr3[i11];
                        boolean zF = up3Var2.i0;
                        if (!zF) {
                            up3Var2.l0.b.setValue(Boolean.FALSE);
                            if (up3Var2.j0) {
                                up3Var2.j0 = false;
                                up3Var2.k0 = j4;
                            }
                            long j5 = j4 - up3Var2.k0;
                            up3Var2.Z.setValue(up3Var2.h0.g(j5));
                            zF = up3Var2.h0.f(j5);
                            up3Var2.i0 = zF;
                        }
                        if (!zF) {
                            z8 = false;
                        }
                    }
                    wp3Var.d.setValue(Boolean.valueOf(!z8));
                }
                return dj9Var;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                float[] fArr = (float[]) obj5;
                Color.colorToHSV(((Integer) obj).intValue(), fArr);
                ((a86) obj4).i(fArr[0]);
                ((a86) obj3).i(fArr[1]);
                ((a86) obj2).i(fArr[2]);
                return dj9Var;
            case 13:
                xa4 xa4Var = (xa4) obj5;
                xa4Var.c = new eq2((ia4) obj4, (uq8) obj3, (tu6) obj2);
                return new ca(xa4Var, (byte) 10);
            case 14:
                zq5 zq5Var3 = (zq5) obj3;
                Context context2 = (Context) obj5;
                lb4 lb4Var2 = (lb4) obj;
                lb4Var2.getClass();
                List list4 = (List) zq5Var3.getValue();
                list4.getClass();
                lb4Var2.c0(list4.size(), new yf4(new ff4((byte) 11), list4, b5), new b9(list4, (byte) 22), new ce1(802480018, true, new tb7(list4, (k76) obj2, (im1) obj4, context2, zq5Var3)));
                return dj9Var;
            case 15:
                f13 f13Var = (f13) obj5;
                h13 h13Var3 = (h13) obj4;
                zq5 zq5Var4 = (zq5) obj3;
                zq5 zq5Var5 = (zq5) obj2;
                String str3 = (String) obj;
                str3.getClass();
                m24 m24VarR = u02.r(str3);
                if (m24VarR != null) {
                    zq5Var4.setValue(Boolean.FALSE);
                    zq5Var5.setValue(m24VarR.a);
                    f13Var.a();
                    h13Var3.b(m24VarR);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 16:
                Context context3 = (Context) obj5;
                au4 au4Var = (au4) obj3;
                th6 th6Var = (th6) obj2;
                im1 im1Var3 = (im1) obj4;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i12 = ((kp4) ln4.m.getValue()).a;
                bq bqVar = lq4.a;
                Integer numD = lq4.d();
                if (numD != null && numD.intValue() == 0) {
                    e86 e86Var2 = jb9.a;
                    String quantityString = context3.getResources().getQuantityString(R.plurals.live_b57_queue_full, i12, Integer.valueOf(i12));
                    quantityString.getClass();
                    jb9.b(quantityString, null);
                } else {
                    mt4 mt4VarA = mt4.a(au4Var.b, null, au4Var.c, 31);
                    if (!lq4.a(r55.Y(mt4VarA), zBooleanValue2)) {
                        fc5 fc5VarC0 = i52.c0(mt4VarA);
                        if (zBooleanValue2) {
                            List listY = r55.Y(fc5VarC0);
                            th6Var.getClass();
                            if (!listY.isEmpty()) {
                                Bundle bundleT = th6.t(listY);
                                bundleT.putBoolean("next", true);
                                th6.r(th6Var, "auvalys.ENQUEUE", bundleT, null, 4);
                            }
                        } else {
                            th6Var.a(r55.Y(fc5VarC0));
                        }
                        lq4.s();
                    }
                    rr5.Y(im1Var3, null, null, new ss4(context3, au4Var, ek1Var, (byte) 0), 3);
                }
                return dj9Var;
            case 17:
                pb6 pb6Var = (pb6) obj3;
                f13 f13Var2 = (f13) obj2;
                Context baseContext = (Context) obj5;
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue3 = bool2.booleanValue();
                ((bq) obj4).e.c1(gw4.d, Boolean.TRUE);
                e86 e86Var3 = pb6Var.a;
                e86 e86Var4 = pb6Var.b;
                e86Var3.setValue(bool2);
                if (zBooleanValue3) {
                    e86Var4.setValue(Boolean.FALSE);
                    f13Var2.a();
                } else {
                    baseContext.getClass();
                    while (true) {
                        if (baseContext instanceof ContextWrapper) {
                            if (baseContext instanceof Activity) {
                                activity = (Activity) baseContext;
                            } else {
                                baseContext = ((ContextWrapper) baseContext).getBaseContext();
                            }
                        }
                    }
                    if (activity == null) {
                        z2 = false;
                        e86Var4.setValue(Boolean.valueOf(z2));
                    } else {
                        if (!st3.J(activity, Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE")) {
                            z2 = true;
                        }
                        e86Var4.setValue(Boolean.valueOf(z2));
                    }
                }
                return dj9Var;
            case 18:
                v05 v05Var = (v05) obj5;
                int i13 = ((wk7) obj3).c;
                m05 m05Var = (m05) obj2;
                dy5 dy5Var = (dy5) obj;
                f01 f01Var = (f01) v05Var.E.getValue();
                c79 c79Var = ((yk7) obj4).b;
                if (f01Var == null || c79Var == null || !v05Var.i().isEmpty()) {
                    int i14 = i13;
                    if (v05Var.i().isEmpty()) {
                        v05Var.K.setValue(r55.Y(Integer.valueOf(i14)));
                        m05Var.c(v05Var.i());
                    }
                } else {
                    long jFloatToRawIntBits3 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (dy5Var.a >> 32)) - v05Var.q) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (dy5Var.a & 4294967295L)) - r13.i) & 4294967295L);
                    float f3 = f01Var.m;
                    e01 e01VarD = f01Var.d(i13, c79Var);
                    if (e01VarD != null) {
                        float[] fArr2 = e01VarD.c;
                        float[] fArr3 = e01VarD.b;
                        List list5 = (List) f01Var.g.get(i13);
                        int size2 = list5.size();
                        int i15 = 0;
                        while (i15 < size2) {
                            c79 c79Var2 = e01VarD.d[i15];
                            int i16 = (int) (jFloatToRawIntBits3 >> 32);
                            if (Float.intBitsToFloat(i16) >= fArr3[i15] - f3) {
                                i = i13;
                                f = f3;
                                boolean z9 = Float.intBitsToFloat(i16) <= (fArr3[i15] + ((float) ((int) (c79Var2.c >> 32)))) + f;
                                i2 = (int) (jFloatToRawIntBits3 & 4294967295L);
                                if (Float.intBitsToFloat(i2) < fArr2[i15] - f) {
                                    z3 = z9;
                                    boolean z10 = Float.intBitsToFloat(i2) <= (fArr2[i15] + ((float) ((int) (c79Var2.c & 4294967295L)))) + f;
                                    if (z3 && z10) {
                                        f01Var.f.b(f01Var.b.i.get(((j05) list5.get(i15)).d));
                                    } else {
                                        i15++;
                                        i13 = i;
                                        f3 = f;
                                    }
                                } else {
                                    z3 = z9;
                                }
                                if (z3) {
                                }
                                i15++;
                                i13 = i;
                                f3 = f;
                            } else {
                                i = i13;
                                f = f3;
                            }
                            i2 = (int) (jFloatToRawIntBits3 & 4294967295L);
                            if (Float.intBitsToFloat(i2) < fArr2[i15] - f) {
                            }
                            if (z3) {
                            }
                            i15++;
                            i13 = i;
                            f3 = f;
                        }
                        int i142 = i13;
                        if (v05Var.i().isEmpty()) {
                        }
                    }
                }
                return dj9Var;
            case 19:
                Context context4 = (Context) obj5;
                fc5 fc5Var = (fc5) obj4;
                List<String> list6 = (List) obj2;
                zq5 zq5Var6 = (zq5) obj3;
                b18 b18Var = (b18) obj;
                b18Var.getClass();
                int iOrdinal = b18Var.ordinal();
                if (iOrdinal == 0) {
                    wc5 wc5Var = fc5Var.d;
                    String str4 = fc5Var.a;
                    wc5Var.getClass();
                    StringBuilder sb = new StringBuilder();
                    for (String str5 : list6) {
                        sb.append('\"');
                        sb.append(str5);
                        sb.append("\"\n");
                    }
                    sb.append('\n');
                    CharSequence charSequence = wc5Var.a;
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    sb.append(charSequence);
                    sb.append(" - ");
                    CharSequence charSequence2 = wc5Var.b;
                    sb.append(charSequence2 != null ? charSequence2 : "");
                    str4.getClass();
                    if (!zp8.N(str4, "local:", false)) {
                        sb.append("\nhttps://music.youtube.com/watch?v=");
                        sb.append(str4);
                    }
                    context4.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", sb.toString()), null).addFlags(268435456));
                } else if (iOrdinal == 1) {
                    zq5Var6.setValue(Boolean.TRUE);
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        return null;
                    }
                    try {
                        int i17 = ShareVideoActivity.A0;
                        context4.startActivity(a52.M(context4, fc5Var, list6, pt9.FOCUS));
                    } catch (RuntimeException unused) {
                    }
                }
                return dj9Var;
            case 20:
                Context context5 = (Context) obj5;
                rc8 rc8Var = (rc8) obj3;
                im1 im1Var4 = (im1) obj4;
                k35 k35Var = (k35) obj2;
                ek1 ek1Var = null;
                if (((Boolean) obj).booleanValue()) {
                    bq bqVarD = y76.D(context5);
                    e86 e86Var5 = jf9.a;
                    jf9.a(new if9(rc8Var.a, hf9.X, null));
                    rr5.Y(bqVarD.b, null, null, new i53((Object) bqVarD, (Object) rc8Var, (Object) context5, ek1Var, (byte) 26), 3);
                } else {
                    rr5.Y(im1Var4, null, null, new vs4(k35Var, rc8Var, ek1Var, b4), 3);
                    jf9.a(null);
                }
                return dj9Var;
            case 21:
                ln5 ln5Var = (ln5) obj5;
                zc7 zc7Var = (zc7) obj4;
                cr7 cr7Var = (cr7) obj3;
                kb kbVar = (kb) obj2;
                po poVar2 = (po) obj;
                long jD = ln5Var.f.d(poVar2.e.getValue());
                long j6 = zc7Var.X;
                vj1 vj1Var = ln5Var.f;
                long jF = vj1Var.f(jD, j6);
                if (!vj1Var.e(jF)) {
                    long jL = vj1Var.l(jF);
                    er7 er7Var = cr7Var.a;
                    if (vj1Var.e(vj1Var.f(jF, vj1Var.m(er7Var.d(er7Var.k, jL, 1))))) {
                        zc7Var.X = vj1Var.i(zc7Var.X, jF);
                        if (((Boolean) kbVar.b(new mq7(zc7Var.X))).booleanValue()) {
                            poVar2.a();
                        }
                    } else {
                        poVar2.a();
                    }
                } else if (((Boolean) kbVar.b(new mq7(zc7Var.X))).booleanValue()) {
                }
                return dj9Var;
            case 22:
                ln5 ln5Var2 = (ln5) obj5;
                ad7 ad7Var2 = (ad7) obj4;
                zc7 zc7Var2 = (zc7) obj3;
                vc7 vc7Var2 = (vc7) obj2;
                mq7 mq7Var = (mq7) obj;
                hg0 hg0Var = ln5Var2.i;
                vj1 vj1Var2 = ln5Var2.f;
                hn5 hn5VarI = ln5.I(hg0Var);
                if (hn5VarI != null) {
                    yq3 yq3Var = (yq3) ln5Var2.e;
                    long j7 = hn5VarI.b;
                    long j8 = hn5VarI.a;
                    ((ip9) yq3Var.Y).a(j7, Float.intBitsToFloat((int) (j8 >> 32)));
                    ((ip9) yq3Var.Z).a(j7, Float.intBitsToFloat((int) (j8 & 4294967295L)));
                    hn5 hn5VarA = ((hn5) ad7Var2.X).a(hn5VarI);
                    ad7Var2.X = hn5VarA;
                    zc7Var2.X = vj1Var2.m(hn5VarA.a);
                    vc7Var2.X = !vj1Var2.e(vj1Var2.f(r6, mq7Var.a));
                }
                return Boolean.valueOf(hn5VarI != null);
            case 23:
                return e(obj);
            case 24:
                h13 h13Var4 = (h13) obj3;
                th6 th6Var2 = (th6) obj2;
                y95 y95Var = (y95) obj;
                y95Var.getClass();
                tk4 tk4VarY0 = y95Var.Y0(new ey7((String) obj5, Bundle.EMPTY), (Bundle) obj4);
                tk4VarY0.getClass();
                if (h13Var4 != null) {
                    tk4VarY0.a(new vl5(th6Var2, tk4VarY0, h13Var4), st3.t(th6Var2.a));
                }
                return dj9Var;
            case 25:
                return g(obj);
            case 26:
                return h(obj);
            case 27:
                return i(obj);
            default:
                List list7 = (List) obj5;
                h13 h13Var5 = (h13) obj4;
                zq5 zq5Var7 = (zq5) obj3;
                pj8 pj8Var6 = (pj8) obj2;
                int iB2 = v62.B(k75.m0(((Float) obj).floatValue()), 0, r55.R(list7));
                if (iB2 != ((Number) zq5Var7.getValue()).intValue()) {
                    zq5Var7.setValue(Integer.valueOf(iB2));
                    if (((Number) list7.get(iB2)).intValue() != ((Number) pj8Var6.getValue()).intValue()) {
                        h13Var5.b(list7.get(iB2));
                    }
                }
                return dj9Var;
        }
    }

    public /* synthetic */ kb(zq5 zq5Var, k76 k76Var, im1 im1Var, Context context) {
        this.X = (byte) 14;
        this.h0 = zq5Var;
        this.i0 = k76Var;
        this.Z = im1Var;
        this.Y = context;
    }

    public /* synthetic */ kb(Context context, au4 au4Var, th6 th6Var, im1 im1Var) {
        this.X = (byte) 16;
        this.Y = context;
        this.h0 = au4Var;
        this.i0 = th6Var;
        this.Z = im1Var;
    }

    public /* synthetic */ kb(Context context, rc8 rc8Var, im1 im1Var, k35 k35Var) {
        this.X = (byte) 20;
        this.Y = context;
        this.h0 = rc8Var;
        this.Z = im1Var;
        this.i0 = k35Var;
    }

    public /* synthetic */ kb(Object obj, Object obj2, Object obj3, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.i0 = obj3;
        this.h0 = zq5Var;
    }

    public /* synthetic */ kb(Object obj, Object obj2, Object obj3, Context context, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
        this.i0 = obj3;
        this.Y = context;
    }

    public /* synthetic */ kb(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
    }
}
