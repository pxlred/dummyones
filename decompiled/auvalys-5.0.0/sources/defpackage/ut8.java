package defpackage;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ut8 {
    public static final long a(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final void b(jp9 jp9Var, rn6 rn6Var, long j) {
        yp ypVar = jp9Var.a;
        ip9 ip9Var = (ip9) ypVar.Z;
        ip9 ip9Var2 = (ip9) ypVar.Y;
        boolean zQ = s22.q(rn6Var);
        long j2 = rn6Var.b;
        if (zQ) {
            vr1[] vr1VarArr = ip9Var2.d;
            rt.F0(0, vr1VarArr.length, null, vr1VarArr);
            ip9Var2.e = 0;
            vr1[] vr1VarArr2 = ip9Var.d;
            rt.F0(0, vr1VarArr2.length, null, vr1VarArr2);
            ip9Var.e = 0;
            ypVar.X = 0L;
        }
        if (!s22.s(rn6Var)) {
            List listB = rn6Var.b();
            int i = 0;
            for (int size = listB.size(); i < size; size = size) {
                ta3 ta3Var = (ta3) listB.get(i);
                ypVar.a(ta3Var.a, dy5.f(ta3Var.e, j));
                i++;
            }
            ypVar.a(j2, dy5.f(rn6Var.n, j));
        }
        if (s22.s(rn6Var) && j2 - ypVar.X > 40) {
            vr1[] vr1VarArr3 = ip9Var2.d;
            rt.F0(0, vr1VarArr3.length, null, vr1VarArr3);
            ip9Var2.e = 0;
            vr1[] vr1VarArr4 = ip9Var.d;
            rt.F0(0, vr1VarArr4.length, null, vr1VarArr4);
            ip9Var.e = 0;
            ypVar.X = 0L;
        }
        ypVar.X = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(ro roVar, lo loVar, long j, h13 h13Var, fk1 fk1Var) {
        tt8 tt8Var;
        ad7 ad7Var;
        ro roVar2;
        ro roVar3;
        ad7 ad7Var2;
        Object objO0;
        h13 h13Var2;
        po poVar;
        po poVar2;
        Object objO02;
        lo loVar2 = loVar;
        u02 u02Var = u02.r0;
        if (fk1Var instanceof tt8) {
            tt8Var = (tt8) fk1Var;
            int i = tt8Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                tt8Var.m0 = i - Integer.MIN_VALUE;
            } else {
                tt8Var = new tt8(fk1Var);
            }
        }
        tt8 tt8Var2 = tt8Var;
        zl1 zl1Var = tt8Var2.Y;
        Object obj = tt8Var2.l0;
        int i2 = tt8Var2.m0;
        byte b = 17;
        byte b2 = 0;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            Object objG = loVar2.g(0L);
            wo woVarE = loVar2.e(0L);
            ad7Var = new ad7();
            if (j == Long.MIN_VALUE) {
                try {
                    zl1Var.getClass();
                    roVar2 = roVar;
                } catch (CancellationException e) {
                    e = e;
                    roVar2 = roVar;
                }
                try {
                    wx0 wx0Var = new wx0(ad7Var, objG, loVar2, woVarE, roVar2, l(zl1Var), h13Var);
                    ad7Var2 = ad7Var;
                    try {
                        tt8Var2.h0 = roVar2;
                        tt8Var2.i0 = loVar2;
                        tt8Var2.j0 = h13Var;
                        tt8Var2.k0 = ad7Var2;
                        tt8Var2.m0 = 1;
                        if (!loVar2.b()) {
                            mi0 mi0Var = new mi0(wx0Var, b);
                            zl1Var.getClass();
                            objO0 = a52.H(zl1Var).o0(tt8Var2, mi0Var);
                        } else {
                            if (tt8Var2.z().k0(u02Var) != null) {
                                throw new ClassCastException();
                            }
                            objO0 = a52.H(tt8Var2.z()).o0(tt8Var2, wx0Var);
                        }
                        if (objO0 != jm1Var) {
                            roVar3 = roVar2;
                            h13Var2 = h13Var;
                            ad7Var = ad7Var2;
                        }
                        return jm1Var;
                    } catch (CancellationException e2) {
                        e = e2;
                        roVar3 = roVar2;
                        ad7Var = ad7Var2;
                        poVar = (po) ad7Var.X;
                        if (poVar != null) {
                        }
                        poVar2 = (po) ad7Var.X;
                        if (poVar2 != null) {
                            roVar3.j0 = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e3) {
                    e = e3;
                    roVar3 = roVar2;
                    poVar = (po) ad7Var.X;
                    if (poVar != null) {
                    }
                    poVar2 = (po) ad7Var.X;
                    if (poVar2 != null) {
                    }
                    throw e;
                }
            }
            ad7Var2 = ad7Var;
            try {
                po poVar3 = new po(objG, loVar2.d(), woVarE, j, loVar2.h(), j, new st8(roVar, b2));
                zl1Var.getClass();
                j(poVar3, j, l(zl1Var), loVar2, roVar, h13Var);
                ad7Var2.X = poVar3;
                roVar3 = roVar;
                loVar2 = loVar;
                h13Var2 = h13Var;
                ad7Var = ad7Var2;
            } catch (CancellationException e4) {
                e = e4;
                roVar3 = roVar;
                ad7Var = ad7Var2;
                poVar = (po) ad7Var.X;
                if (poVar != null) {
                }
                poVar2 = (po) ad7Var.X;
                if (poVar2 != null) {
                }
                throw e;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7Var = tt8Var2.k0;
            h13Var2 = tt8Var2.j0;
            loVar2 = tt8Var2.i0;
            roVar3 = tt8Var2.h0;
            try {
                x32.R(obj);
            } catch (CancellationException e5) {
                e = e5;
                poVar = (po) ad7Var.X;
                if (poVar != null) {
                    poVar.i.setValue(Boolean.FALSE);
                }
                poVar2 = (po) ad7Var.X;
                if (poVar2 != null && poVar2.g == roVar3.h0) {
                    roVar3.j0 = false;
                }
                throw e;
            }
        }
        do {
            zl1 zl1Var2 = tt8Var2.Y;
            Object obj2 = ad7Var.X;
            obj2.getClass();
            if (!((Boolean) ((po) obj2).i.getValue()).booleanValue()) {
                return dj9.a;
            }
            zl1Var2.getClass();
            ad7 ad7Var3 = ad7Var;
            h13 h13Var3 = h13Var2;
            lo loVar3 = loVar2;
            ro roVar4 = roVar3;
            try {
                xb3 xb3Var = new xb3(ad7Var3, l(zl1Var2), loVar3, roVar4, h13Var3);
                ad7Var = ad7Var3;
                loVar2 = loVar3;
                roVar3 = roVar4;
                h13Var2 = h13Var3;
                tt8Var2.h0 = roVar3;
                tt8Var2.i0 = loVar2;
                tt8Var2.j0 = h13Var2;
                tt8Var2.k0 = ad7Var;
                tt8Var2.m0 = 2;
                if (!loVar2.b()) {
                    mi0 mi0Var2 = new mi0(xb3Var, b);
                    zl1Var2.getClass();
                    objO02 = a52.H(zl1Var2).o0(tt8Var2, mi0Var2);
                } else {
                    if (tt8Var2.z().k0(u02Var) != null) {
                        throw new ClassCastException();
                    }
                    objO02 = a52.H(tt8Var2.z()).o0(tt8Var2, xb3Var);
                }
            } catch (CancellationException e6) {
                e = e6;
                ad7Var = ad7Var3;
                roVar3 = roVar4;
                poVar = (po) ad7Var.X;
                if (poVar != null) {
                }
                poVar2 = (po) ad7Var.X;
                if (poVar2 != null) {
                }
                throw e;
            }
        } while (objO02 != jm1Var);
        return jm1Var;
    }

    public static Object d(float f, float f2, qo qoVar, v13 v13Var, vt8 vt8Var, int i) {
        if ((i & 8) != 0) {
            qoVar = rw.f0(0.0f, 0.0f, null, 7);
        }
        qo qoVar2 = qoVar;
        bh9 bh9Var = mj7.n;
        Float f3 = new Float(f);
        Float f4 = new Float(f2);
        Float f5 = new Float(0.0f);
        h13 h13Var = bh9Var.a;
        wo woVarC = (wo) h13Var.b(f5);
        if (woVarC == null) {
            woVarC = ((wo) h13Var.b(f3)).c();
        }
        wo woVar = woVarC;
        Object objC = c(new ro(bh9Var, f3, woVar, 56), new sy8(qoVar2, bh9Var, f3, f4, woVar), Long.MIN_VALUE, new i82(v13Var, (byte) 2), vt8Var);
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (objC != jm1Var) {
            objC = dj9Var;
        }
        return objC == jm1Var ? objC : dj9Var;
    }

    public static final Object e(ro roVar, jt1 jt1Var, boolean z, h13 h13Var, fk1 fk1Var) {
        Object objC = c(roVar, new it1(jt1Var, roVar.X, roVar.Y.getValue(), roVar.Z), z ? roVar.h0 : Long.MIN_VALUE, h13Var, fk1Var);
        return objC == jm1.X ? objC : dj9.a;
    }

    public static final Object f(ro roVar, Object obj, qo qoVar, boolean z, h13 h13Var, fk1 fk1Var) {
        Object objC = c(roVar, new sy8(qoVar, roVar.X, roVar.Y.getValue(), obj, roVar.Z), z ? roVar.h0 : Long.MIN_VALUE, h13Var, fk1Var);
        return objC == jm1.X ? objC : dj9.a;
    }

    public static /* synthetic */ Object g(ro roVar, Float f, li8 li8Var, boolean z, h13 h13Var, fk1 fk1Var, int i) {
        if ((i & 2) != 0) {
            li8Var = rw.f0(0.0f, 0.0f, null, 7);
        }
        li8 li8Var2 = li8Var;
        if ((i & 8) != 0) {
            h13Var = new hg8((byte) 23);
        }
        return f(roVar, f, li8Var2, z, h13Var, fk1Var);
    }

    public static byte h(long j) {
        w02.B((j >> 8) == 0, "out of range: %s", j);
        return (byte) j;
    }

    public static final v39 i(b02 b02Var) {
        g49 g49Var;
        t39 t39Var = new t39();
        zl8.h(b02Var, x39.a, new gs7(new gs7((Object) t39Var, (byte) 18), new w14(1, t39Var, t39.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0, (byte) 7)));
        lq5 lq5Var = new lq5();
        lq5 lq5Var2 = t39Var.a;
        Object[] objArr = lq5Var2.a;
        int i = lq5Var2.b;
        byte b = 0;
        int i2 = 0;
        boolean z = true;
        u39 u39Var = null;
        while (true) {
            g49Var = g49.b;
            if (i2 >= i) {
                break;
            }
            u39 u39Var2 = (u39) objArr[i2];
            if (!z || u39Var2 != g49Var) {
                if (u39Var2 == g49Var && u39Var == g49Var) {
                    z = false;
                    break;
                    break;
                }
                if (u39Var2 != g49Var) {
                    lq5 lq5Var3 = t39Var.b;
                    Object[] objArr2 = lq5Var3.a;
                    int i3 = lq5Var3.b;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (!((Boolean) ((h13) objArr2[i4]).b(u39Var2)).booleanValue()) {
                            z = false;
                            break;
                        }
                    }
                }
                lq5Var.a(u39Var2);
                z = false;
                u39Var = u39Var2;
            }
            i2++;
        }
        if (((u39) (lq5Var.i() ? null : lq5Var.a[lq5Var.b - 1])) == g49Var) {
            lq5Var.l(lq5Var.b - 1);
        }
        jq5 jq5Var = lq5Var.c;
        if (jq5Var == null) {
            jq5Var = new jq5(lq5Var, b);
            lq5Var.c = jq5Var;
        }
        return new v39(jq5Var);
    }

    public static final void j(po poVar, long j, float f, lo loVar, ro roVar, h13 h13Var) {
        long jC = f == 0.0f ? loVar.c() : (long) ((j - poVar.c) / f);
        poVar.g = j;
        poVar.e.setValue(loVar.g(jC));
        poVar.f = loVar.e(jC);
        if (loVar.f(jC)) {
            poVar.h = poVar.g;
            poVar.i.setValue(Boolean.FALSE);
        }
        q(poVar, roVar);
        h13Var.b(poVar);
    }

    public static final float k(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    public static final float l(zl1 zl1Var) {
        mm5 mm5Var = (mm5) zl1Var.k0(u02.K0);
        float fN = mm5Var != null ? mm5Var.N() : 1.0f;
        if (fN >= 0.0f) {
            return fN;
        }
        st6.b("negative scale factor");
        return fN;
    }

    public static li5 m(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = ao9.a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                r55.p0("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(jd6.d(new i86(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e) {
                    r55.q0("VorbisUtil", "Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new gw9(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new li5(arrayList);
    }

    public static final void n(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            gq3.a("At least one point must be provided");
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            float[] fArr8 = fArr4[i9];
            fArr8.getClass();
            fArr7.getClass();
            System.arraycopy(fArr8, 0, fArr7, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr9 = fArr5[i10];
                float fK = k(fArr7, fArr9);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr9[i11] * fK);
                }
            }
            float fSqrt = (float) Math.sqrt(k(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f = 1.0f / fSqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f;
            }
            float[] fArr10 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr10[i13] = i13 < i9 ? 0.0f : k(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float fK2 = k(fArr5[i14], fArr2);
            float[] fArr11 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    fK2 -= fArr11[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = fK2 / fArr11[i14];
        }
    }

    public static ru9 o(i86 i86Var, boolean z, boolean z2) throws m86 {
        if (z) {
            r(3, i86Var, false);
        }
        i86Var.y((int) i86Var.r(), StandardCharsets.UTF_8);
        long jR = i86Var.r();
        String[] strArr = new String[(int) jR];
        for (int i = 0; i < jR; i++) {
            strArr[i] = i86Var.y((int) i86Var.r(), StandardCharsets.UTF_8);
        }
        if (z2 && (i86Var.A() & 1) == 0) {
            throw m86.a(null, "framing bit expected to be set");
        }
        return new ru9(strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final b89 p(b89 b89Var, y64 y64Var) {
        long j;
        o69 o69Var;
        int i;
        int i2;
        n79 n79Var;
        ke8 ke8Var = b89Var.a;
        l69 l69Var = le8.c;
        l69 l69Var2 = ke8Var.a;
        if (l69Var2.equals(k69.a)) {
            l69Var2 = le8.c;
        }
        l69 l69Var3 = l69Var2;
        long j2 = ke8Var.b;
        if ((j2 & 1095216660480L) == 0) {
            j2 = le8.a;
        }
        long j3 = j2;
        ax2 ax2Var = ke8Var.c;
        if (ax2Var == null) {
            ax2Var = ax2.i0;
        }
        ax2 ax2Var2 = ax2Var;
        ww2 ww2Var = ke8Var.d;
        ww2 ww2Var2 = new ww2(ww2Var != null ? ww2Var.a : 0);
        xw2 xw2Var = ke8Var.e;
        xw2 xw2Var2 = new xw2(xw2Var != null ? xw2Var.a : 65535);
        aw2 aw2Var = ke8Var.f;
        if (aw2Var == null) {
            aw2Var = aw2.X;
        }
        aw2 aw2Var2 = aw2Var;
        String str = ke8Var.g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j4 = ke8Var.h;
        if ((j4 & 1095216660480L) == 0) {
            j4 = le8.b;
        }
        long j5 = j4;
        la0 la0Var = ke8Var.i;
        float f = la0Var != null ? la0Var.a : 0.0f;
        la0 la0Var2 = new la0(Float.isNaN(f) ? 0.0f : f);
        m69 m69Var = ke8Var.j;
        if (m69Var == null) {
            m69Var = m69.c;
        }
        m69 m69Var2 = m69Var;
        vw4 vw4VarA = ke8Var.k;
        if (vw4VarA == null) {
            vw4 vw4Var = vw4.Z;
            vw4VarA = fe6.a.A();
        }
        vw4 vw4Var2 = vw4VarA;
        long j6 = ke8Var.l;
        long j7 = j6 != 16 ? j6 : 0L;
        l49 l49Var = ke8Var.m;
        if (l49Var == null) {
            l49Var = l49.b;
        }
        l49 l49Var2 = l49Var;
        g08 g08Var = ke8Var.n;
        if (g08Var == null) {
            g08Var = g08.d;
        }
        g08 g08Var2 = g08Var;
        we6 we6Var = ke8Var.o;
        o92 o92Var = ke8Var.p;
        if (o92Var == null) {
            o92Var = lp2.a;
        }
        ke8 ke8Var2 = new ke8(l69Var3, j3, ax2Var2, ww2Var2, xw2Var2, aw2Var2, str2, j5, la0Var2, m69Var2, vw4Var2, j7, l49Var2, g08Var2, we6Var, o92Var);
        s76 s76Var = b89Var.b;
        int i3 = t76.b;
        int i4 = s76Var.a;
        int i5 = 5;
        if (i4 == 0) {
            i4 = 5;
        }
        int i6 = s76Var.b;
        if (i6 != 3) {
            if (i6 == 0) {
                int iOrdinal = y64Var.ordinal();
                if (iOrdinal == 0) {
                    i6 = 1;
                } else {
                    if (iOrdinal != 1) {
                        k91.d();
                        return null;
                    }
                    i5 = 2;
                }
            }
            j = s76Var.c;
            if ((j & 1095216660480L) == 0) {
                j = t76.a;
            }
            o69Var = s76Var.d;
            if (o69Var == null) {
                o69Var = o69.c;
            }
            ne6 ne6Var = s76Var.e;
            aj4 aj4Var = s76Var.f;
            i = s76Var.g;
            if (i == 0) {
                i = vi4.b;
            }
            i2 = s76Var.h;
            if (i2 == 0) {
                i2 = 1;
            }
            n79Var = s76Var.i;
            if (n79Var == null) {
                n79Var = n79.c;
            }
            return new b89(ke8Var2, new s76(i4, i6, j, o69Var, ne6Var, aj4Var, i, i2, n79Var), b89Var.c);
        }
        int iOrdinal2 = y64Var.ordinal();
        if (iOrdinal2 == 0) {
            i5 = 4;
        } else if (iOrdinal2 != 1) {
            k91.d();
            return null;
        }
        i6 = i5;
        j = s76Var.c;
        if ((j & 1095216660480L) == 0) {
        }
        o69Var = s76Var.d;
        if (o69Var == null) {
        }
        ne6 ne6Var2 = s76Var.e;
        aj4 aj4Var2 = s76Var.f;
        i = s76Var.g;
        if (i == 0) {
        }
        i2 = s76Var.h;
        if (i2 == 0) {
        }
        n79Var = s76Var.i;
        if (n79Var == null) {
        }
        return new b89(ke8Var2, new s76(i4, i6, j, o69Var, ne6Var2, aj4Var2, i, i2, n79Var), b89Var.c);
    }

    public static final void q(po poVar, ro roVar) {
        roVar.Y.setValue(poVar.e.getValue());
        wo woVar = roVar.Z;
        wo woVar2 = poVar.f;
        int iB = woVar.b();
        for (int i = 0; i < iB; i++) {
            woVar.e(woVar2.a(i), i);
        }
        roVar.i0 = poVar.h;
        roVar.h0 = poVar.g;
        roVar.j0 = ((Boolean) poVar.i.getValue()).booleanValue();
    }

    public static boolean r(int i, i86 i86Var, boolean z) throws m86 {
        if (i86Var.a() < 7) {
            if (z) {
                return false;
            }
            throw m86.a(null, "too short header: " + i86Var.a());
        }
        if (i86Var.A() != i) {
            if (z) {
                return false;
            }
            throw m86.a(null, "expected header type " + Integer.toHexString(i));
        }
        if (i86Var.A() == 118 && i86Var.A() == 111 && i86Var.A() == 114 && i86Var.A() == 98 && i86Var.A() == 105 && i86Var.A() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw m86.a(null, "expected characters 'vorbis'");
    }

    public static final de8 s(Exception exc) {
        int i;
        if ((exc instanceof v4a) && (i = ((v4a) exc).X) != 0 && i != 429 && i < 500) {
            return be8.a;
        }
        String message = exc.getMessage();
        if (message == null) {
            message = exc.getClass().getSimpleName();
        }
        return new ce8(message);
    }
}
