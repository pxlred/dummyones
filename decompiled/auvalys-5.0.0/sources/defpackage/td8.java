package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class td8 extends s90 {
    public final ih2 i;
    public final ha1 j;
    public final sz4 k;
    public float[] l;
    public boolean m;
    public int n;
    public volatile String o;
    public volatile boolean p;
    public String q;
    public double r;
    public am5 s;
    public String t;
    public int u;
    public boolean v;
    public boolean w;

    public td8() {
        ih2 ih2Var = new ih2();
        ih2Var.a = 48000.0d;
        ih2Var.b = 2;
        ih2Var.f = 1440;
        ih2Var.g = -1L;
        ih2Var.h = 1.0d;
        ih2Var.i = 1.0d;
        this.i = ih2Var;
        this.j = new ha1();
        sz4 sz4Var = new sz4();
        sz4Var.a = 48000.0d;
        sz4Var.b = 2;
        sz4Var.c = 240;
        sz4Var.d = new float[0];
        sz4Var.g = new long[0];
        sz4Var.h = new float[0];
        sz4Var.l = 1.0d;
        sz4Var.m = 1.0d;
        sz4Var.o = 1.0d;
        this.k = sz4Var;
        this.l = new float[0];
        this.n = 2;
    }

    @Override // defpackage.s90
    public final zz a(zz zzVar) {
        int i;
        int i2 = zzVar.c;
        if ((i2 == 2 || i2 == 4) && 1 <= (i = zzVar.b) && i < 3 && zzVar.a > 0) {
            return zzVar;
        }
        zz zzVar2 = zz.e;
        zzVar2.getClass();
        return zzVar2;
    }

    @Override // defpackage.s90
    public final void b() {
        zz zzVar = this.b;
        zzVar.getClass();
        int i = zzVar.b;
        int i2 = zzVar.a;
        boolean z = this.w;
        this.w = false;
        if (zzVar.equals(zz.e)) {
            this.v = false;
            return;
        }
        boolean z2 = zzVar.c == 4;
        boolean z3 = this.v && i == this.n && z2 == this.m && i2 == this.u;
        this.n = i;
        this.m = z2;
        sz4 sz4Var = this.k;
        ha1 ha1Var = this.j;
        ih2 ih2Var = this.i;
        if (z3) {
            if (z) {
                return;
            }
            hh2 hh2Var = ih2Var.c;
            if (hh2Var != null) {
                hh2Var.a();
            }
            ih2Var.d = null;
            ih2Var.e = 0;
            ih2Var.h = ih2Var.i;
            ha1Var.b();
            sz4Var.a();
            return;
        }
        this.u = i2;
        this.v = true;
        double d = i2;
        ih2Var.a = d;
        ih2Var.b = i;
        ih2Var.f = Math.max(64, (int) (0.03d * d));
        ih2Var.g = -1L;
        ih2Var.c = null;
        ih2Var.d = null;
        int i3 = this.n;
        ha1Var.a = d;
        ha1Var.b = i3;
        ha1Var.i = 1.0d / (0.05d * d);
        ha1Var.j = 1.0d - Math.exp((-26389.37829015426d) / d);
        double d2 = ha1Var.a;
        ha1Var.m = 6.283185307179586d / (8.0d * d2);
        ha1Var.p.b(d2);
        ha1Var.q.b(ha1Var.a);
        ha1Var.b();
        int i4 = this.n;
        sz4Var.a = d;
        sz4Var.b = i4;
        int iMax = Math.max(1, (int) (d * 0.005d));
        sz4Var.c = iMax;
        sz4Var.d = new float[sz4Var.b * iMax];
        int i5 = iMax + 2;
        sz4Var.g = new long[i5];
        sz4Var.h = new float[i5];
        sz4Var.p = 1.0d - Math.exp((-1.0d) / (sz4Var.a * 0.001d));
        sz4Var.q = 1.0d - Math.exp((-1.0d) / (sz4Var.a * 0.12d));
        sz4Var.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x060d A[PHI: r9
      0x060d: PHI (r9v39 double) = (r9v38 double), (r9v41 double) binds: [B:311:0x060b, B:308:0x0603] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0791 A[PHI: r2
      0x0791: PHI (r2v12 int) = (r2v10 int), (r2v11 int) binds: [B:387:0x078f, B:390:0x0795] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:428:0x05bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0115  */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v34, types: [ge2] */
    /* JADX WARN: Type inference failed for: r10v35, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v37 */
    @Override // defpackage.c00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(ByteBuffer byteBuffer) {
        int i;
        boolean z;
        float[] fArr;
        double d;
        double d2;
        int i2;
        double d3;
        double dMin;
        int i3;
        boolean z2;
        int i4;
        ga1 ga1Var;
        int i5;
        long j;
        int i6;
        int i7;
        double dTanh;
        double d4;
        int i8;
        am5 am5Var;
        boolean zContainsKey;
        ?? arrayList;
        double d5;
        hh2 hh2Var;
        List list;
        int i9 = this.m ? 4 : 2;
        int iRemaining = byteBuffer.remaining() / i9;
        if (iRemaining == 0) {
            return;
        }
        int i10 = iRemaining / this.n;
        float[] fArr2 = this.l;
        if (fArr2.length < iRemaining) {
            fArr2 = new float[iRemaining];
            this.l = fArr2;
        }
        byteBuffer.order(ByteOrder.nativeOrder());
        if (this.m) {
            for (int i11 = 0; i11 < iRemaining; i11++) {
                fArr2[i11] = byteBuffer.getFloat();
            }
        } else {
            for (int i12 = 0; i12 < iRemaining; i12++) {
                fArr2[i12] = byteBuffer.getShort() / 32768.0f;
            }
        }
        ih2 ih2Var = this.i;
        vg2 vg2Var = vd8.a;
        vg2 vg2Var2 = vd8.a;
        long j2 = vd8.b;
        double d6 = 1.0d;
        boolean z3 = true;
        if (j2 == ih2Var.g) {
            i = i9;
            z = true;
        } else {
            ih2Var.g = j2;
            ih2Var.i = vg2Var2 == null ? 1.0d : Math.pow(10.0d, v62.z(vg2Var2.a, -50.0d, 50.0d) / 20.0d);
            if (vg2Var2 == null || (list = vg2Var2.b) == null) {
                arrayList = 0;
            } else {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((rg2) obj).e) {
                        arrayList.add(obj);
                    }
                }
            }
            if (arrayList == 0) {
                arrayList = ge2.X;
            }
            hh2 hh2Var2 = ih2Var.c;
            if (hh2Var2 != null) {
                int i13 = hh2Var2.a;
                if (arrayList.isEmpty()) {
                    d5 = Double.MAX_VALUE;
                } else {
                    d5 = Double.MAX_VALUE;
                    if (arrayList.size() == i13) {
                        for (int i14 = 0; i14 < i13; i14++) {
                            rg2 rg2Var = (rg2) arrayList.get(i14);
                            if (rg2Var.a == hh2Var2.b[i14] && rg2Var.b == hh2Var2.c[i14] && rg2Var.d == hh2Var2.d[i14]) {
                            }
                        }
                        for (int i15 = 0; i15 < i13; i15++) {
                            double d7 = ((rg2) arrayList.get(i15)).c;
                            hh2Var2.f[i15] = Math.abs(d7) <= Double.MAX_VALUE ? v62.z(d7, -30.0d, 30.0d) : 0.0d;
                        }
                        hh2Var2.q = true;
                        i = i9;
                        z = true;
                    }
                }
                if (arrayList.isEmpty()) {
                    hh2Var = null;
                } else {
                    int size = arrayList.size();
                    hh2Var = new hh2(size, ih2Var.b);
                    double d8 = ih2Var.a;
                    double[] dArr = hh2Var.e;
                    int i16 = 0;
                    List list2 = arrayList;
                    while (i16 < size) {
                        boolean z4 = z3;
                        rg2 rg2Var2 = (rg2) list2.get(i16);
                        int i17 = i9;
                        hh2Var.b[i16] = rg2Var2.a;
                        List list3 = list2;
                        hh2Var.c[i16] = rg2Var2.b;
                        hh2Var.d[i16] = rg2Var2.d;
                        double dZ = Math.abs(rg2Var2.c) <= d5 ? v62.z(rg2Var2.c, -30.0d, 30.0d) : 0.0d;
                        dArr[i16] = dZ;
                        hh2Var.f[i16] = dZ;
                        hh2Var.b(d8, i16);
                        i16++;
                        z3 = z4;
                        i9 = i17;
                        list2 = list3;
                    }
                }
                i = i9;
                z = z3;
                if (hh2Var2 != null || hh2Var != null) {
                    ih2Var.d = hh2Var2;
                    ih2Var.e = 0;
                    ih2Var.c = hh2Var;
                    if (hh2Var2 == null) {
                        ih2Var.d = ih2.j;
                    }
                }
            }
        }
        vg2 vg2Var3 = vd8.a;
        yd8 yd8Var = vd8.c;
        ha1 ha1Var = this.j;
        float f = yd8Var.Y;
        boolean z5 = yd8Var.Z;
        boolean z6 = yd8Var.h0;
        ha1Var.e = v62.z(f, 0.0d, 1.5d);
        ha1Var.c = z5 ? 1.0d : 0.0d;
        ha1Var.g = (z6 && ha1Var.b == 2) ? 1.0d : 0.0d;
        this.k.r = (!vd8.d || (vd8.f && k75.z == vk7.X)) ? false : z;
        if (this.p) {
            this.p = false;
            String str = this.o;
            this.q = str;
            double dA = vd8.a(str);
            this.r = dA;
            sz4 sz4Var = this.k;
            double dPow = Math.pow(10.0d, dA / 20.0d);
            sz4Var.m = dPow;
            sz4Var.l = dPow;
            sz4Var.n = 0.0d;
            ScheduledExecutorService scheduledExecutorService = wl5.a;
            wl5.a(this.t, this.s);
            String str2 = this.q;
            this.t = str2;
            if (str2 == null || this.u <= 0) {
                am5Var = null;
                this.s = am5Var;
            } else {
                LinkedHashMap linkedHashMap = wl5.b;
                synchronized (linkedHashMap) {
                    zContainsKey = linkedHashMap.containsKey(str2);
                }
                if (!zContainsKey) {
                    am5Var = new am5(this.u);
                }
                this.s = am5Var;
            }
        } else {
            double dA2 = vd8.a(this.q);
            if (dA2 != this.r) {
                this.r = dA2;
                sz4 sz4Var2 = this.k;
                double dPow2 = Math.pow(10.0d, dA2 / 20.0d);
                if (dPow2 != sz4Var2.m) {
                    sz4Var2.m = dPow2;
                    sz4Var2.n = (dPow2 - sz4Var2.l) / (sz4Var2.a * 0.04d);
                }
            }
        }
        am5 am5Var2 = this.s;
        if (am5Var2 != null) {
            int i18 = this.n;
            int i19 = 6000;
            if (am5Var2.o >= 6000) {
                fArr = fArr2;
                i8 = i19;
                if (am5Var2.o >= i8) {
                    ScheduledExecutorService scheduledExecutorService2 = wl5.a;
                    wl5.a(this.t, am5Var2);
                    this.s = null;
                }
            } else {
                char c = 2;
                ?? r2 = i18;
                if (i18 < 2) {
                    r2 = z;
                }
                int i20 = 0;
                int i21 = 0;
                while (i20 < i10) {
                    float f2 = r2 >= c ? (fArr2[i21] + fArr2[i21 + 1]) * 0.5f : fArr2[i21];
                    i21 += r2;
                    float f3 = am5Var2.d;
                    float f4 = am5Var2.b;
                    float fB = wl1.b(f2, f3, f4, f3);
                    am5Var2.d = fB;
                    float f5 = am5Var2.e;
                    am5Var2.e = wl1.b(fB, f5, f4, f5);
                    float f6 = am5Var2.f;
                    float fB2 = wl1.b(f2, f6, am5Var2.c, f6);
                    am5Var2.f = fB2;
                    float f7 = f2 - fB2;
                    double d9 = am5Var2.g + (f2 * f2);
                    am5Var2.g = d9;
                    int i22 = i20;
                    double d10 = am5Var2.h + (r10 * r10);
                    am5Var2.h = d10;
                    double d11 = am5Var2.i + (f7 * f7);
                    am5Var2.i = d11;
                    int i23 = am5Var2.j + 1;
                    am5Var2.j = i23;
                    int i24 = am5Var2.a;
                    if (i23 == i24) {
                        int i25 = am5Var2.k;
                        if (i25 < 800) {
                            am5Var2.k = i25 + 1;
                            fArr = fArr2;
                        } else {
                            float[] fArr3 = am5Var2.l;
                            int i26 = am5Var2.o;
                            fArr = fArr2;
                            double d12 = i24;
                            fArr3[i26] = (float) (d9 / d12);
                            am5Var2.m[i26] = (float) (d10 / d12);
                            am5Var2.n[i26] = (float) (d11 / d12);
                            am5Var2.o = i26 + 1;
                        }
                        am5Var2.g = 0.0d;
                        am5Var2.h = 0.0d;
                        am5Var2.i = 0.0d;
                        am5Var2.j = 0;
                        i8 = 6000;
                        if (am5Var2.o >= 6000) {
                            break;
                        }
                    } else {
                        fArr = fArr2;
                        i8 = 6000;
                    }
                    i20 = i22 + 1;
                    i19 = i8;
                    fArr2 = fArr;
                    c = 2;
                }
                fArr = fArr2;
                i8 = i19;
                if (am5Var2.o >= i8) {
                }
            }
        } else {
            fArr = fArr2;
        }
        ih2 ih2Var2 = this.i;
        hh2 hh2Var3 = ih2.j;
        hh2 hh2Var4 = ih2Var2.c;
        if (hh2Var4 != null || ih2Var2.d != null || ih2Var2.h != 1.0d || ih2Var2.i != 1.0d) {
            int i27 = ih2Var2.b;
            hh2 hh2Var5 = ih2Var2.d;
            double d13 = ih2Var2.h;
            double d14 = ih2Var2.i;
            double d15 = i10 > 0 ? (d14 - d13) / i10 : 0.0d;
            int i28 = 0;
            int i29 = 0;
            while (i28 < i10) {
                if (hh2Var4 == null || (i28 & 31) != 0) {
                    d = d13;
                    d2 = d15;
                } else {
                    d = d13;
                    double d16 = ih2Var2.a;
                    d2 = d15;
                    double[] dArr2 = hh2Var4.e;
                    double[] dArr3 = hh2Var4.f;
                    if (hh2Var4.q) {
                        int i30 = hh2Var4.a;
                        i2 = i28;
                        boolean z7 = false;
                        for (int i31 = 0; i31 < i30; i31++) {
                            double d17 = dArr3[i31] - dArr2[i31];
                            if (d17 != 0.0d) {
                                dArr2[i31] = Math.abs(d17) <= 0.25d ? dArr3[i31] : (Math.signum(d17) * 0.25d) + dArr2[i31];
                                hh2Var4.b(d16, i31);
                                if (dArr2[i31] != dArr3[i31]) {
                                    z7 = z;
                                }
                            }
                        }
                        hh2Var4.q = z7;
                    }
                    double d18 = d + d2;
                    if (hh2Var5 == null) {
                        d3 = d18;
                        dMin = Math.min(d6, (ih2Var2.e + i2) / ih2Var2.f);
                    } else {
                        d3 = d18;
                        dMin = 1.0d;
                    }
                    i3 = 0;
                    while (i3 < i27) {
                        double d19 = dMin;
                        double d20 = fArr[i29];
                        double dC = hh2Var4 != null ? hh2Var4.c(d20, i3) : d20;
                        if (hh2Var5 != null && d19 < 1.0d) {
                            double dC2 = hh2Var5 == hh2Var3 ? d20 : hh2Var5.c(d20, i3);
                            dC = ((dC - dC2) * d19) + dC2;
                        }
                        hh2 hh2Var6 = hh2Var4;
                        int i32 = i27;
                        float f8 = (float) (dC * d3);
                        if (Float.isNaN(f8) || Float.isInfinite(f8)) {
                            if (hh2Var6 != null) {
                                hh2Var6.a();
                            }
                            if (hh2Var5 != null && hh2Var5 != hh2Var3) {
                                hh2Var5.a();
                            }
                            f8 = (float) d20;
                        }
                        fArr[i29] = f8;
                        i29++;
                        i3++;
                        hh2Var4 = hh2Var6;
                        i27 = i32;
                        dMin = d19;
                    }
                    d15 = d2;
                    d6 = 1.0d;
                    i28 = i2 + 1;
                    hh2Var4 = hh2Var4;
                    d13 = d3;
                }
                i2 = i28;
                double d182 = d + d2;
                if (hh2Var5 == null) {
                }
                i3 = 0;
                while (i3 < i27) {
                }
                d15 = d2;
                d6 = 1.0d;
                i28 = i2 + 1;
                hh2Var4 = hh2Var4;
                d13 = d3;
            }
            ih2Var2.h = d14;
            if (hh2Var5 != null) {
                int i33 = ih2Var2.e + i10;
                ih2Var2.e = i33;
                if (i33 >= ih2Var2.f) {
                    ih2Var2.d = null;
                    ih2Var2.e = 0;
                }
            }
        }
        ha1 ha1Var2 = this.j;
        ga1 ga1Var2 = ha1Var2.q;
        ga1 ga1Var3 = ha1Var2.p;
        if (ha1Var2.d != 0.0d || ha1Var2.c != 0.0d || ha1Var2.f != 0.0d || ha1Var2.e != 0.0d || ha1Var2.h != 0.0d || ha1Var2.g != 0.0d || ha1Var2.r) {
            boolean z8 = ha1Var2.b == 2 ? z : false;
            int i34 = 0;
            int i35 = 0;
            while (i34 < i10) {
                ha1Var2.d = ha1Var2.a(ha1Var2.d, ha1Var2.c);
                ha1Var2.f = ha1Var2.a(ha1Var2.f, ha1Var2.e);
                double dA3 = ha1Var2.a(ha1Var2.h, ha1Var2.g);
                ha1Var2.h = dA3;
                if ((i34 & 31) == 0) {
                    double d21 = (ha1Var2.m * 32.0d) + ha1Var2.l;
                    ha1Var2.l = d21;
                    if (d21 > 6.283185307179586d) {
                        d21 -= 6.283185307179586d;
                        ha1Var2.l = d21;
                    }
                    double dSin = (Math.sin(d21) * dA3 * 0.7853981633974483d) + 0.7853981633974483d;
                    double dCos = Math.cos(dSin);
                    double d22 = ha1.t;
                    ha1Var2.n = dCos * d22;
                    ha1Var2.o = Math.sin(dSin) * d22;
                }
                if (ha1Var2.f > 0.0d) {
                    ha1Var2.r = z;
                }
                double d23 = fArr[i35];
                double d24 = z8 ? fArr[i35 + 1] : d23;
                double d25 = ha1Var2.d;
                if (d25 > 0.0d) {
                    double[] dArr4 = ha1Var2.k;
                    double d26 = dArr4[0];
                    z2 = z8;
                    i4 = i34;
                    double d27 = ha1Var2.j;
                    double d28 = ((d23 - d26) * d27) + d26;
                    dArr4[0] = d28;
                    double d29 = dArr4[1];
                    double d30 = ((d24 - d29) * d27) + d29;
                    dArr4[1] = d30;
                    d23 = (((d28 * 1.1d) - d23) * d25) + d23;
                    d24 = (((d30 * 1.1d) - d24) * d25) + d24;
                } else {
                    z2 = z8;
                    i4 = i34;
                }
                if (ha1Var2.r) {
                    double d31 = (d23 + d24) * 0.5d * 0.015d;
                    double dC3 = ga1Var3.c(d31);
                    double dC4 = z2 ? ga1Var2.c(d31) : dC3;
                    ga1Var = ga1Var3;
                    double d32 = ha1Var2.f;
                    double d33 = 3.5d * d32;
                    double d34 = 1.0d - (0.12d * d32);
                    d23 = (dC3 * d33) + (d23 * d34);
                    d24 = (d33 * dC4) + (d24 * d34);
                    if (d32 == 0.0d) {
                        double dAbs = Math.abs(dC4) + Math.abs(dC3) + (ha1Var2.s * 0.999d);
                        ha1Var2.s = dAbs;
                        if (dAbs < 1.0E-7d) {
                            ha1Var2.r = false;
                            ga1Var.a();
                            ga1Var2.a();
                        }
                    } else {
                        ha1Var2.s = 1.0d;
                    }
                    if (z2 && ha1Var2.h > 0.0d) {
                        d23 *= ha1Var2.n;
                        d24 *= ha1Var2.o;
                    }
                    fArr[i35] = ha1.c(d23);
                    if (!z2) {
                        fArr[i35 + 1] = ha1.c(d24);
                    }
                    i35 += ha1Var2.b;
                    i34 = i4 + 1;
                    z8 = z2;
                    ga1Var3 = ga1Var;
                    z = true;
                } else {
                    ga1Var = ga1Var3;
                }
                if (z2) {
                    d23 *= ha1Var2.n;
                    d24 *= ha1Var2.o;
                }
                fArr[i35] = ha1.c(d23);
                if (!z2) {
                }
                i35 += ha1Var2.b;
                i34 = i4 + 1;
                z8 = z2;
                ga1Var3 = ga1Var;
                z = true;
            }
        }
        int i36 = 0;
        sz4 sz4Var3 = this.k;
        int i37 = sz4Var3.b;
        boolean z9 = sz4Var3.r || sz4Var3.l != 1.0d || sz4Var3.m != 1.0d || sz4Var3.o < 1.0d;
        int i38 = 0;
        int i39 = 0;
        while (i38 < i10) {
            double d35 = sz4Var3.n;
            if (d35 != 0.0d) {
                double d36 = sz4Var3.l + d35;
                sz4Var3.l = d36;
                if (d35 > 0.0d) {
                    double d37 = sz4Var3.m;
                    if (d36 < d37) {
                        if (d35 < 0.0d) {
                            d37 = sz4Var3.m;
                            if (d36 <= d37) {
                                sz4Var3.l = d37;
                                sz4Var3.n = 0.0d;
                            }
                        }
                    }
                }
            }
            double d38 = sz4Var3.l;
            int i40 = sz4Var3.e * i37;
            float f9 = 0.0f;
            for (int i41 = i36; i41 < i37; i41++) {
                int i42 = i39 + i41;
                float f10 = fArr[i42];
                float f11 = (Float.isNaN(f10) || Float.isInfinite(f10)) ? 0.0f : f10;
                if (d38 != 1.0d) {
                    f11 = (float) (f11 * d38);
                }
                float[] fArr4 = sz4Var3.d;
                int i43 = i40 + i41;
                float f12 = fArr4[i43];
                fArr4[i43] = f11;
                fArr[i42] = f12;
                float fAbs = Math.abs(f11);
                if (fAbs > f9) {
                    f9 = fAbs;
                }
            }
            if (z9) {
                int length = sz4Var3.g.length;
                while (true) {
                    i6 = sz4Var3.j;
                    if (i6 <= 0) {
                        break;
                    } else if (sz4Var3.h[((sz4Var3.i + i6) - 1) % length] > f9) {
                        break;
                    } else {
                        sz4Var3.j = i6 - 1;
                    }
                }
                int i44 = (sz4Var3.i + i6) % length;
                j = 1;
                sz4Var3.g[i44] = sz4Var3.k;
                sz4Var3.h[i44] = f9;
                sz4Var3.j = i6 + 1;
                while (true) {
                    i7 = sz4Var3.j;
                    if (i7 <= 0) {
                        i5 = i10;
                        break;
                    }
                    long[] jArr = sz4Var3.g;
                    int i45 = sz4Var3.i;
                    i5 = i10;
                    int i46 = length;
                    if (jArr[i45] > (sz4Var3.k - sz4Var3.c) - 1) {
                        break;
                    }
                    sz4Var3.i = (i45 + 1) % i46;
                    sz4Var3.j = i7 - 1;
                    i10 = i5;
                    length = i46;
                }
                float f13 = i7 == 0 ? 0.0f : sz4Var3.h[sz4Var3.i];
                if (f13 <= 0.89125f) {
                    dTanh = 1.0d;
                } else {
                    double d39 = f13;
                    dTanh = ((Math.tanh((d39 - 0.8912500143051147d) / 0.052809985694885264d) * 0.052809985694885264d) + 0.8912500143051147d) / d39;
                }
                double d40 = sz4Var3.o;
                double d41 = d40 + ((dTanh - d40) * (dTanh < d40 ? sz4Var3.p : sz4Var3.q));
                sz4Var3.o = d41;
                if (d41 > 0.99999d) {
                    d4 = 1.0d;
                    if (dTanh >= 1.0d) {
                        sz4Var3.o = 1.0d;
                        d41 = 1.0d;
                    }
                } else {
                    d4 = 1.0d;
                }
                if (d41 < d4) {
                    for (int i47 = 0; i47 < i37; i47++) {
                        fArr[i39 + i47] = (float) v62.z(fArr[r5] * sz4Var3.o, -0.94406d, 0.94406d);
                    }
                } else {
                    for (int i48 = 0; i48 < i37; i48++) {
                        int i49 = i39 + i48;
                        fArr[i49] = v62.A(fArr[i49], -0.94406f, 0.94406f);
                    }
                }
            } else {
                i5 = i10;
                j = 1;
            }
            int i50 = sz4Var3.e + 1;
            int i51 = sz4Var3.c;
            if (i50 == i51) {
                i50 = 0;
            }
            sz4Var3.e = i50;
            int i52 = sz4Var3.f;
            if (i52 < i51) {
                sz4Var3.f = i52 + 1;
            }
            sz4Var3.k += j;
            i39 += i37;
            i38++;
            i10 = i5;
            i36 = 0;
        }
        ByteBuffer byteBufferN = n(iRemaining * i);
        byteBufferN.getClass();
        if (this.m) {
            for (int i53 = 0; i53 < iRemaining; i53++) {
                byteBufferN.putFloat(fArr[i53]);
            }
        } else {
            for (int i54 = 0; i54 < iRemaining; i54++) {
                int iM0 = k75.m0(fArr[i54] * 32768.0f);
                int i55 = 32767;
                if (iM0 > 32767) {
                    iM0 = i55;
                } else {
                    i55 = -32768;
                    if (iM0 < -32768) {
                    }
                }
                byteBufferN.putShort((short) iM0);
            }
        }
        byteBufferN.flip();
    }

    @Override // defpackage.s90
    public final void l() {
        this.w = true;
    }

    @Override // defpackage.s90
    public final void m() {
        this.l = new float[0];
        this.u = 0;
        this.v = false;
        this.w = false;
        this.q = null;
        this.r = 0.0d;
        ScheduledExecutorService scheduledExecutorService = wl5.a;
        wl5.a(this.t, this.s);
        this.s = null;
        this.t = null;
    }
}
