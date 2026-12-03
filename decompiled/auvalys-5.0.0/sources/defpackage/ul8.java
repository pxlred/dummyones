package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ul8 extends sg7 implements v13 {
    public final /* synthetic */ im1 A0;
    public final /* synthetic */ zq5 B0;
    public final /* synthetic */ zq5 C0;
    public final /* synthetic */ zq5 D0;
    public final /* synthetic */ zq5 E0;
    public ad7 Z;
    public ad7 h0;
    public Map i0;
    public float j0;
    public float k0;
    public int l0;
    public int m0;
    public long n0;
    public byte o0;
    public /* synthetic */ Object p0;
    public final /* synthetic */ i1a q0;
    public final /* synthetic */ r02 r0;
    public final /* synthetic */ zq5 s0;
    public final /* synthetic */ zq5 t0;
    public final /* synthetic */ a86 u0;
    public final /* synthetic */ zq5 v0;
    public final /* synthetic */ a86 w0;
    public final /* synthetic */ zq5 x0;
    public final /* synthetic */ a86 y0;
    public final /* synthetic */ b86 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul8(i1a i1aVar, r02 r02Var, zq5 zq5Var, zq5 zq5Var2, a86 a86Var, zq5 zq5Var3, a86 a86Var2, zq5 zq5Var4, a86 a86Var3, b86 b86Var, im1 im1Var, zq5 zq5Var5, zq5 zq5Var6, zq5 zq5Var7, zq5 zq5Var8, ek1 ek1Var) {
        super(2, ek1Var);
        this.q0 = i1aVar;
        this.r0 = r02Var;
        this.s0 = zq5Var;
        this.t0 = zq5Var2;
        this.u0 = a86Var;
        this.v0 = zq5Var3;
        this.w0 = a86Var2;
        this.x0 = zq5Var4;
        this.y0 = a86Var3;
        this.z0 = b86Var;
        this.A0 = im1Var;
        this.B0 = zq5Var5;
        this.C0 = zq5Var6;
        this.D0 = zq5Var7;
        this.E0 = zq5Var8;
    }

    public static final void s(ad7 ad7Var, ad7 ad7Var2, float f, i1a i1aVar, a86 a86Var, zq5 zq5Var, long j) {
        byte[] bArr;
        boolean z;
        int i;
        byte[] bArr2;
        float f2;
        int i2;
        int i3 = i1aVar.a;
        byte[] bArr3 = (byte[]) ad7Var.X;
        if (bArr3 == null || (bArr = (byte[]) ad7Var2.X) == null) {
            return;
        }
        float f3 = 1.0f;
        float fH = (1.0f - a86Var.h()) * f;
        int i4 = (int) (j >> 32);
        int iMax = Math.max(0, (int) (Float.intBitsToFloat(i4) - f));
        boolean z2 = true;
        int iMin = Math.min(i3 - 1, ((int) (Float.intBitsToFloat(i4) + f)) + 1);
        int i5 = (int) (j & 4294967295L);
        int iMax2 = Math.max(0, (int) (Float.intBitsToFloat(i5) - f));
        int iMin2 = Math.min(i1aVar.b - 1, ((int) (Float.intBitsToFloat(i5) + f)) + 1);
        if (iMax2 <= iMin2) {
            int i6 = iMax2;
            while (true) {
                if (iMax <= iMin) {
                    f2 = f3;
                    int i7 = iMax;
                    while (true) {
                        z = z2;
                        i = iMax2;
                        i2 = i3;
                        bArr2 = bArr3;
                        float fHypot = (float) Math.hypot(i7 - Float.intBitsToFloat(i4), i6 - Float.intBitsToFloat(i5));
                        if (fHypot < f) {
                            int i8 = (i6 * i2) + i7;
                            int iM0 = k75.m0((fHypot <= fH ? f2 : (f - fHypot) / Math.max(0.5f, f - fH)) * 255.0f);
                            if (iM0 > (bArr[i8] & 255)) {
                                bArr[i8] = (byte) iM0;
                                int i9 = bArr2[i8] & 255;
                                i1aVar.e[i8] = (byte) (((cc9) zq5Var.getValue()) == cc9.Y ? k75.m0((f2 - (iM0 / 255.0f)) * i9) : k75.m0(((iM0 / 255.0f) * ((i1aVar.f[i8] & 255) - i9)) + i9));
                            }
                        }
                        if (i7 == iMin) {
                            break;
                        }
                        i7++;
                        z2 = z;
                        iMax2 = i;
                        i3 = i2;
                        bArr3 = bArr2;
                    }
                } else {
                    bArr2 = bArr3;
                    f2 = f3;
                    z = z2;
                    i = iMax2;
                    i2 = i3;
                }
                if (i6 == iMin2) {
                    break;
                }
                i6++;
                z2 = z;
                iMax2 = i;
                i3 = i2;
                bArr3 = bArr2;
                f3 = f2;
            }
        } else {
            z = true;
            i = iMax2;
        }
        i1aVar.b(((cc9) zq5Var.getValue()) == cc9.Z ? z : false, iMax, i, iMin + 1, iMin2 + 1);
    }

    public static final long t(float f, bu8 bu8Var, i1a i1aVar, a86 a86Var, zq5 zq5Var, long j) {
        float fH = a86Var.h() * f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (((dy5) zq5Var.getValue()).a >> 32)) + wl1.C(i1aVar.a, fH, (int) (bu8Var.i0.C0 >> 32), 2.0f);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (((dy5) zq5Var.getValue()).a & 4294967295L)) + wl1.C(i1aVar.b, fH, (int) (bu8Var.i0.C0 & 4294967295L), 2.0f);
        float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (j >> 32)) - fIntBitsToFloat) / fH;
        float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (j & 4294967295L)) - fIntBitsToFloat2) / fH;
        return (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L);
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ul8) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        ul8 ul8Var = new ul8(this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.D0, this.E0, ek1Var);
        ul8Var.p0 = obj;
        return ul8Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0079, code lost:
    
        if (r4 == r15) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0460  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x017f -> B:29:0x018d). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objB;
        a86 a86Var;
        zq5 zq5Var;
        Map mapSingletonMap;
        float f;
        ad7 ad7Var;
        long j;
        i1a i1aVar;
        ad7 ad7Var2;
        int i;
        b86 b86Var;
        b86 b86Var2;
        cc9 cc9Var;
        bu8 bu8Var;
        int i2;
        long j2;
        int i3;
        float f2;
        Object objD;
        LinkedHashMap linkedHashMap;
        ad7 ad7Var3;
        jm1 jm1Var;
        b86 b86Var3;
        a86 a86Var2;
        float f3;
        jn6 jn6Var;
        cc9 cc9Var2;
        i1a i1aVar2;
        ad7 ad7Var4;
        cc9 cc9Var3;
        Object obj2;
        i1a i1aVar3 = this.q0;
        int i4 = i1aVar3.b;
        int i5 = i1aVar3.a;
        bu8 bu8Var2 = (bu8) this.p0;
        byte b = this.o0;
        a86 a86Var3 = this.y0;
        cc9 cc9Var4 = cc9.X;
        a86 a86Var4 = this.u0;
        zq5 zq5Var2 = this.s0;
        zq5 zq5Var3 = this.x0;
        b86 b86Var4 = this.z0;
        jm1 jm1Var2 = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.p0 = bu8Var2;
            this.o0 = (byte) 1;
            objB = ly8.b(bu8Var2, this, 3);
        } else {
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                float f4 = this.k0;
                int i6 = this.m0;
                long j3 = this.n0;
                int i7 = this.l0;
                float f5 = this.j0;
                float f6 = f4;
                Map map = this.i0;
                ad7 ad7Var5 = this.h0;
                ad7 ad7Var6 = this.Z;
                x32.R(obj);
                int i8 = i6;
                int i9 = i7;
                a86Var = a86Var3;
                bu8Var = bu8Var2;
                i1aVar = i1aVar3;
                Map map2 = map;
                zq5Var = zq5Var2;
                cc9Var = cc9Var4;
                j2 = j3;
                ad7 ad7Var7 = ad7Var5;
                ad7 ad7Var8 = ad7Var6;
                b86Var2 = b86Var4;
                objD = obj;
                i = 1;
                jn6 jn6Var2 = (jn6) objD;
                List list = jn6Var2.a;
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jn6 jn6Var3 = jn6Var2;
                    Object next = it.next();
                    Iterator it2 = it;
                    if (((rn6) next).d) {
                        arrayList.add(next);
                    }
                    jn6Var2 = jn6Var3;
                    it = it2;
                }
                jn6 jn6Var4 = jn6Var2;
                if (arrayList.isEmpty()) {
                    b86 b86Var5 = b86Var2;
                    zq5Var3.setValue(null);
                    byte[] bArr = (byte[]) ad7Var8.X;
                    if (bArr != null && !Arrays.equals(bArr, i1aVar.e)) {
                        i1aVar.a(bArr);
                        yd5.l(this.A0, this.B0, this.z0, this.C0, this.D0, this.E0);
                    }
                    b86Var5.i(b86Var5.h() + 1);
                    return dj9.a;
                }
                int iG0 = r65.g0(j81.r0(arrayList, 10));
                if (iG0 < 16) {
                    iG0 = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iG0);
                int size = arrayList.size();
                bu8 bu8Var3 = bu8Var;
                int i10 = 0;
                while (i10 < size) {
                    int i11 = size;
                    rn6 rn6Var = (rn6) arrayList.get(i10);
                    linkedHashMap2.put(new qn6(rn6Var.a), new dy5(rn6Var.c));
                    arrayList = arrayList;
                    size = i11;
                    i10++;
                    f5 = f5;
                }
                ArrayList arrayList2 = arrayList;
                float f7 = f5;
                int size2 = arrayList2.size();
                zq5 zq5Var4 = this.v0;
                if (size2 < 2) {
                    linkedHashMap = linkedHashMap2;
                    i1a i1aVar4 = i1aVar;
                    ad7 ad7Var9 = ad7Var8;
                    ad7Var3 = ad7Var7;
                    cc9 cc9Var5 = cc9Var;
                    jm1Var = jm1Var2;
                    b86Var3 = b86Var2;
                    a86Var2 = a86Var4;
                    if (i8 == 0) {
                        long j4 = ((rn6) i81.J0(arrayList2)).c;
                        if (i9 == 0 || ad7Var9.X == null) {
                            ad7Var = ad7Var9;
                            a86 a86Var5 = a86Var;
                            float f8 = f6;
                            jn6Var = jn6Var4;
                            i1aVar = i1aVar4;
                            long j5 = j2;
                            cc9Var2 = cc9Var5;
                            if (((cc9) zq5Var.getValue()) == cc9Var2) {
                                a86Var = a86Var5;
                                dy5 dy5Var = (dy5) map2.get(new qn6(((rn6) i81.J0(arrayList2)).a));
                                if (dy5Var != null) {
                                    f3 = f8;
                                    zq5Var4.setValue(new dy5(dy5.f(((dy5) zq5Var4.getValue()).a, dy5.e(j4, dy5Var.a))));
                                } else {
                                    f3 = f8;
                                }
                            } else {
                                f3 = f8;
                                a86Var = a86Var5;
                            }
                            j2 = j5;
                            b86Var3.i(b86Var3.h() + 1);
                        } else {
                            jn6Var = jn6Var4;
                            i1a i1aVar5 = i1aVar4;
                            long jT = t(f7, bu8Var3, i1aVar5, this.u0, this.v0, j4);
                            float fMax = Math.max(0.5f, f6 / 4.0f);
                            float fD = dy5.d(dy5.e(jT, j2));
                            float f9 = fMax;
                            while (f9 <= fD) {
                                long jF = dy5.f(j2, dy5.g(dy5.e(jT, j2), f9 / fD));
                                long j6 = jT;
                                i1a i1aVar6 = i1aVar5;
                                a86 a86Var6 = a86Var;
                                float f10 = f6;
                                s(ad7Var9, ad7Var3, f10, i1aVar6, a86Var6, zq5Var, jF);
                                f9 += fMax;
                                j4 = j4;
                                j2 = j2;
                                f6 = f10;
                                i1aVar5 = i1aVar6;
                                a86Var = a86Var6;
                                jT = j6;
                            }
                            long j7 = j2;
                            ad7Var = ad7Var9;
                            long j8 = j4;
                            long j9 = jT;
                            i1aVar = i1aVar5;
                            a86 a86Var7 = a86Var;
                            float f11 = f6;
                            long j10 = j9;
                            if (fD < fMax) {
                                j10 = j7;
                            }
                            zq5Var3.setValue(new dy5(j8));
                            f3 = f11;
                            j2 = j10;
                            cc9Var2 = cc9Var5;
                            a86Var = a86Var7;
                            b86Var3.i(b86Var3.h() + 1);
                        }
                    } else {
                        ad7Var = ad7Var9;
                        f3 = f6;
                        jn6Var = jn6Var4;
                        i1aVar = i1aVar4;
                        cc9Var2 = cc9Var5;
                    }
                    i2 = i8;
                } else {
                    if (i8 == 0 && (obj2 = ad7Var8.X) != null) {
                        i1aVar.e = (byte[]) obj2;
                        i1aVar.b(((cc9) zq5Var.getValue()) == cc9.Z ? i : 0, 0, 0, i1aVar.a, i1aVar.b);
                        ad7Var8.X = null;
                        ad7Var7.X = null;
                        zq5Var3.setValue(null);
                    }
                    List listM1 = i81.m1(i81.N0(linkedHashMap2.keySet(), map2.keySet()), 2);
                    if (listM1.size() == 2) {
                        ad7Var4 = ad7Var8;
                        long j11 = ((dy5) q65.h0(listM1.get(0), map2)).a;
                        i1aVar2 = i1aVar;
                        long j12 = ((dy5) q65.h0(listM1.get(i), map2)).a;
                        long j13 = ((dy5) q65.h0(listM1.get(0), linkedHashMap2)).a;
                        long j14 = ((dy5) q65.h0(listM1.get(1), linkedHashMap2)).a;
                        ad7Var3 = ad7Var7;
                        float fD2 = dy5.d(dy5.e(j11, j12));
                        float fD3 = dy5.d(dy5.e(j13, j14));
                        linkedHashMap = linkedHashMap2;
                        if (fD2 > 1.0f) {
                            float fH = a86Var4.h() * fD3;
                            cc9Var3 = cc9Var;
                            float f12 = fH / fD2;
                            jm1Var = jm1Var2;
                            a86Var4.i(v62.A(f12, 1.0f, 10.0f));
                        } else {
                            cc9Var3 = cc9Var;
                            jm1Var = jm1Var2;
                        }
                        a86Var2 = a86Var4;
                        zq5Var4.setValue(new dy5(dy5.f(((dy5) zq5Var4.getValue()).a, dy5.e(dy5.b(dy5.f(j13, j14), 2.0f), dy5.b(dy5.f(j11, j12), 2.0f)))));
                    } else {
                        linkedHashMap = linkedHashMap2;
                        i1aVar2 = i1aVar;
                        ad7Var4 = ad7Var8;
                        ad7Var3 = ad7Var7;
                        cc9Var3 = cc9Var;
                        jm1Var = jm1Var2;
                        a86Var2 = a86Var4;
                    }
                    b86Var3 = b86Var2;
                    b86Var3.i(b86Var2.h() + 1);
                    ad7Var = ad7Var4;
                    f3 = f6;
                    jn6Var = jn6Var4;
                    i1aVar = i1aVar2;
                    cc9Var2 = cc9Var3;
                    i2 = 1;
                }
                Iterator it3 = jn6Var.a.iterator();
                while (it3.hasNext()) {
                    ((rn6) it3.next()).a();
                }
                cc9Var = cc9Var2;
                b86Var2 = b86Var3;
                f = f3;
                a86Var4 = a86Var2;
                i3 = i9;
                bu8Var = bu8Var3;
                f2 = f7;
                mapSingletonMap = linkedHashMap;
                ad7Var2 = ad7Var3;
                jm1Var2 = jm1Var;
                i = 1;
                this.p0 = bu8Var;
                this.Z = ad7Var;
                this.h0 = ad7Var2;
                this.i0 = mapSingletonMap;
                this.j0 = f2;
                this.l0 = i3;
                this.n0 = j2;
                this.m0 = i2;
                this.k0 = f;
                ad7 ad7Var10 = ad7Var;
                this.o0 = (byte) 2;
                objD = bu8Var.d(kn6.Y, this);
                if (objD != jm1Var2) {
                    Map map3 = mapSingletonMap;
                    ad7Var7 = ad7Var2;
                    map2 = map3;
                    f6 = f;
                    i9 = i3;
                    f5 = f2;
                    ad7Var8 = ad7Var10;
                    i8 = i2;
                    jn6 jn6Var22 = (jn6) objD;
                    List list2 = jn6Var22.a;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                    }
                    jn6 jn6Var42 = jn6Var22;
                    if (arrayList3.isEmpty()) {
                    }
                }
                return jm1Var2;
            }
            x32.R(obj);
            objB = obj;
        }
        rn6 rn6Var2 = (rn6) objB;
        long j15 = bu8Var2.i0.C0;
        float fMin = Math.min(((int) (j15 >> 32)) / i5, ((int) (j15 & 4294967295L)) / i4);
        int i12 = (((cc9) zq5Var2.getValue()) == cc9Var4 || ((Float) this.t0.getValue()) != null) ? 0 : 1;
        ad7 ad7Var11 = new ad7();
        ad7 ad7Var12 = new ad7();
        long j16 = rn6Var2.c;
        a86Var = a86Var3;
        zq5Var = zq5Var2;
        long jT2 = t(fMin, bu8Var2, i1aVar3, this.u0, this.v0, j16);
        mapSingletonMap = Collections.singletonMap(new qn6(rn6Var2.a), new dy5(j16));
        mapSingletonMap.getClass();
        float fD0 = this.r0.D0(((this.w0.h() * 64.0f) + 6.0f) + 0.0f) / (a86Var4.h() * fMin);
        if (i12 != 0) {
            byte[] bArr2 = i1aVar3.e;
            i = 1;
            ad7Var11.X = Arrays.copyOf(bArr2, bArr2.length);
            ad7Var12.X = new byte[i5 * i4];
            zq5Var3.setValue(new dy5(j16));
            f = fD0;
            ad7Var = ad7Var11;
            j = jT2;
            i1aVar = i1aVar3;
            ad7Var2 = ad7Var12;
            s(ad7Var, ad7Var2, f, i1aVar, a86Var, zq5Var, j);
            b86Var = b86Var4;
            b86Var.i(b86Var4.h() + 1);
        } else {
            f = fD0;
            ad7Var = ad7Var11;
            j = jT2;
            i1aVar = i1aVar3;
            ad7Var2 = ad7Var12;
            i = 1;
            b86Var = b86Var4;
        }
        b86Var2 = b86Var;
        cc9Var = cc9Var4;
        bu8Var = bu8Var2;
        i2 = 0;
        j2 = j;
        i3 = i12;
        f2 = fMin;
        this.p0 = bu8Var;
        this.Z = ad7Var;
        this.h0 = ad7Var2;
        this.i0 = mapSingletonMap;
        this.j0 = f2;
        this.l0 = i3;
        this.n0 = j2;
        this.m0 = i2;
        this.k0 = f;
        ad7 ad7Var102 = ad7Var;
        this.o0 = (byte) 2;
        objD = bu8Var.d(kn6.Y, this);
        if (objD != jm1Var2) {
        }
        return jm1Var2;
    }
}
