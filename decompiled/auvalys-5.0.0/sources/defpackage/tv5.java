package defpackage;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tv5 extends dw5 {
    public final kl5 c;
    public final sx4 d;
    public final sy4 e;
    public yv5 f;
    public jn6 g;
    public boolean h;
    public boolean i;
    public boolean j;

    public tv5(kl5 kl5Var) {
        this.c = kl5Var;
        sx4 sx4Var = new sx4();
        sx4Var.c = new long[2];
        this.d = sx4Var;
        this.e = new sy4(2);
        this.i = true;
        this.j = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0336  */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [kl5] */
    /* JADX WARN: Type inference failed for: r5v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [kl5] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [dr5] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [dr5] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    @Override // defpackage.dw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(sy4 sy4Var, x64 x64Var, xi xiVar, boolean z) {
        sx4 sx4Var;
        sy4 sy4Var2;
        Object obj;
        boolean z2;
        boolean z3;
        jn6 jn6Var;
        int i;
        boolean z4;
        int i2;
        boolean z5;
        int i3;
        int i4;
        rn6 rn6Var;
        x64 x64Var2 = x64Var;
        boolean zA = super.a(sy4Var, x64Var, xiVar, z);
        c02 c02VarT0 = this.c;
        boolean z6 = true;
        if (c02VarT0.r0) {
            ?? dr5Var = 0;
            while (c02VarT0 != 0) {
                if (c02VarT0 instanceof un6) {
                    this.f = eh9.x0((un6) c02VarT0, 16);
                } else if ((c02VarT0.Z & 16) != 0 && (c02VarT0 instanceof c02)) {
                    kl5 kl5Var = c02VarT0.t0;
                    int i5 = 0;
                    c02VarT0 = c02VarT0;
                    dr5Var = dr5Var;
                    while (kl5Var != null) {
                        if ((kl5Var.Z & 16) != 0) {
                            i5++;
                            dr5Var = dr5Var;
                            if (i5 == 1) {
                                c02VarT0 = kl5Var;
                            } else {
                                if (dr5Var == 0) {
                                    dr5Var = new dr5(new kl5[16]);
                                }
                                if (c02VarT0 != 0) {
                                    dr5Var.b(c02VarT0);
                                    c02VarT0 = 0;
                                }
                                dr5Var.b(kl5Var);
                            }
                        }
                        kl5Var = kl5Var.j0;
                        c02VarT0 = c02VarT0;
                        dr5Var = dr5Var;
                    }
                    if (i5 == 1) {
                    }
                }
                c02VarT0 = eh9.t0(dr5Var);
            }
            if (this.f != null) {
                int iE = sy4Var.e();
                int i6 = 0;
                while (true) {
                    sx4Var = this.d;
                    sy4Var2 = this.e;
                    if (i6 >= iE) {
                        break;
                    }
                    long jB = sy4Var.b(i6);
                    rn6 rn6Var2 = (rn6) sy4Var.f(i6);
                    if (sx4Var.c(jB)) {
                        boolean z7 = z6;
                        long j = rn6Var2.g;
                        long j2 = rn6Var2.c;
                        if ((((j & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z5 = z7;
                            z4 = zA;
                            ArrayList arrayList = new ArrayList(rn6Var2.b().size());
                            List listB = rn6Var2.b();
                            i2 = iE;
                            int size = listB.size();
                            i3 = i6;
                            int i7 = 0;
                            while (i7 < size) {
                                List list = listB;
                                ta3 ta3Var = (ta3) listB.get(i7);
                                sy4 sy4Var3 = sy4Var2;
                                long j3 = jB;
                                long j4 = ta3Var.b;
                                if ((((j4 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    rn6Var = rn6Var2;
                                    long j5 = ta3Var.a;
                                    i4 = size;
                                    yv5 yv5Var = this.f;
                                    yv5Var.getClass();
                                    arrayList.add(new ta3(j5, yv5Var.i0(x64Var2, j4), ta3Var.c, ta3Var.d, ta3Var.e));
                                } else {
                                    i4 = size;
                                    rn6Var = rn6Var2;
                                }
                                i7++;
                                size = i4;
                                listB = list;
                                sy4Var2 = sy4Var3;
                                jB = j3;
                                rn6Var2 = rn6Var;
                            }
                            sy4 sy4Var4 = sy4Var2;
                            long j6 = jB;
                            yv5 yv5Var2 = this.f;
                            yv5Var2.getClass();
                            long jI0 = yv5Var2.i0(x64Var2, j);
                            yv5 yv5Var3 = this.f;
                            yv5Var3.getClass();
                            rn6 rn6Var3 = new rn6(rn6Var2.a, rn6Var2.b, yv5Var3.i0(x64Var2, j2), rn6Var2.d, rn6Var2.e, rn6Var2.f, jI0, rn6Var2.h, rn6Var2.i, arrayList, rn6Var2.j, rn6Var2.k, rn6Var2.l, rn6Var2.n);
                            rn6 rn6Var4 = rn6Var2.q;
                            if (rn6Var4 == null) {
                                rn6Var4 = rn6Var2;
                            }
                            rn6Var3.q = rn6Var4;
                            rn6 rn6Var5 = rn6Var2.q;
                            if (rn6Var5 != null) {
                                rn6Var2 = rn6Var5;
                            }
                            rn6Var3.q = rn6Var2;
                            sy4Var4.c(j6, rn6Var3);
                        } else {
                            z4 = zA;
                            i2 = iE;
                            i3 = i6;
                            z5 = z7;
                        }
                    } else {
                        z4 = zA;
                        i2 = iE;
                        z5 = z6;
                        i3 = i6;
                    }
                    i6 = i3 + 1;
                    x64Var2 = x64Var;
                    z6 = z5;
                    iE = i2;
                    zA = z4;
                }
                boolean z8 = zA;
                boolean z9 = z6;
                if (sy4Var2.e() == 0) {
                    sx4Var.b = 0;
                    this.a.g();
                    return z9;
                }
                int i8 = sx4Var.b;
                while (true) {
                    i8--;
                    if (-1 >= i8) {
                        break;
                    }
                    long j7 = sx4Var.c[i8];
                    if (sy4Var.X) {
                        int i9 = sy4Var.h0;
                        long[] jArr = sy4Var.Y;
                        Object[] objArr = sy4Var.Z;
                        int i10 = 0;
                        for (int i11 = 0; i11 < i9; i11++) {
                            Object obj2 = objArr[i11];
                            if (obj2 != s55.m) {
                                if (i11 != i10) {
                                    jArr[i10] = jArr[i11];
                                    objArr[i10] = obj2;
                                    objArr[i11] = null;
                                }
                                i10++;
                            }
                        }
                        sy4Var.X = false;
                        sy4Var.h0 = i10;
                    }
                    if (l80.y(sy4Var.Y, sy4Var.h0, j7) < 0 && i8 < (i = sx4Var.b)) {
                        int i12 = i - 1;
                        int i13 = i8;
                        while (i13 < i12) {
                            long[] jArr2 = sx4Var.c;
                            int i14 = i13 + 1;
                            jArr2[i13] = jArr2[i14];
                            i13 = i14;
                        }
                        sx4Var.b--;
                    }
                }
                ArrayList arrayList2 = new ArrayList(sy4Var2.e());
                int iE2 = sy4Var2.e();
                for (int i15 = 0; i15 < iE2; i15++) {
                    arrayList2.add(sy4Var2.f(i15));
                }
                jn6 jn6Var2 = new jn6(arrayList2, xiVar);
                int size2 = arrayList2.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i16);
                    if (xiVar.h(((rn6) obj).a)) {
                        break;
                    }
                    i16++;
                }
                rn6 rn6Var6 = (rn6) obj;
                if (rn6Var6 != null) {
                    boolean z10 = rn6Var6.d;
                    if (z) {
                        z2 = false;
                        if (!this.i && (z10 || rn6Var6.h || xiVar.n() == in6.i0)) {
                            yv5 yv5Var4 = this.f;
                            yv5Var4.getClass();
                            long j8 = yv5Var4.Z;
                            long j9 = rn6Var6.c;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L));
                            this.i = !((fIntBitsToFloat > ((float) ((int) (j8 >> 32))) ? z9 : false) | (fIntBitsToFloat < 0.0f ? z9 : false) | (fIntBitsToFloat2 < 0.0f ? z9 : false) | (fIntBitsToFloat2 > ((float) ((int) (j8 & 4294967295L))) ? z9 : false));
                        }
                    } else {
                        z2 = false;
                        this.i = false;
                    }
                    int i17 = jn6Var2.f;
                    boolean z11 = (i17 == 10 || i17 == 11 || i17 == 12) ? z9 : z2;
                    boolean z12 = this.i;
                    boolean z13 = this.h;
                    if (z12 != z13 && (i17 == 3 || i17 == 4 || i17 == 5 || z11)) {
                        jn6Var2.f = z12 ? 4 : 5;
                    } else if (i17 == 4 && z13 && !this.j) {
                        jn6Var2.f = 3;
                    } else if (i17 == 5 && z12 && z10) {
                        jn6Var2.f = 3;
                    }
                } else {
                    z2 = false;
                }
                if (z8 || jn6Var2.f != 3 || (jn6Var = this.g) == null) {
                    z3 = z9;
                    break;
                }
                ?? r1 = jn6Var.a;
                int size3 = r1.size();
                ?? r4 = jn6Var2.a;
                if (size3 == r4.size()) {
                    int size4 = r4.size();
                    for (?? r5 = z2; r5 < size4; r5++) {
                        if (!dy5.c(((rn6) r1.get(r5)).c, ((rn6) r4.get(r5)).c)) {
                            z3 = z9;
                            break;
                        }
                    }
                    z3 = z2;
                }
                this.g = jn6Var2;
                return z3;
            }
        }
        return true;
    }

    @Override // defpackage.dw5
    public final void b(xi xiVar) {
        MotionEvent motionEvent;
        super.b(xiVar);
        jn6 jn6Var = this.g;
        if (jn6Var == null) {
            return;
        }
        this.h = this.i;
        List list = jn6Var.a;
        int size = list.size();
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= size) {
                break;
            }
            rn6 rn6Var = (rn6) list.get(i);
            boolean z2 = rn6Var.d;
            long j = rn6Var.a;
            boolean z3 = ((z2 || xiVar.h(j)) && (z2 || this.i)) ? false : true;
            boolean z4 = xiVar.n() == in6.i0;
            in6 in6VarN = xiVar.n();
            in6 in6Var = in6.X;
            if (in6VarN == in6Var || ((motionEvent = (MotionEvent) ((z44) xiVar.h0).Z) != null && xiVar.n() != in6Var && motionEvent.getActionMasked() == 1)) {
                z = false;
            }
            if (z3 && (z4 || !z)) {
                this.d.e(j);
            }
            i++;
        }
        this.i = false;
        this.j = jn6Var.f == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [dr5] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [dr5] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [kl5] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [kl5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void c() {
        dr5 dr5Var = this.a;
        Object[] objArr = dr5Var.X;
        int i = dr5Var.Z;
        for (int i2 = 0; i2 < i; i2++) {
            ((tv5) objArr[i2]).c();
        }
        c02 c02VarT0 = this.c;
        ?? dr5Var2 = 0;
        while (c02VarT0 != 0) {
            if (c02VarT0 instanceof un6) {
                ((un6) c02VarT0).Z();
            } else if ((c02VarT0.Z & 16) != 0 && (c02VarT0 instanceof c02)) {
                kl5 kl5Var = c02VarT0.t0;
                int i3 = 0;
                dr5Var2 = dr5Var2;
                c02VarT0 = c02VarT0;
                while (kl5Var != null) {
                    if ((kl5Var.Z & 16) != 0) {
                        i3++;
                        dr5Var2 = dr5Var2;
                        if (i3 == 1) {
                            c02VarT0 = kl5Var;
                        } else {
                            if (dr5Var2 == 0) {
                                dr5Var2 = new dr5(new kl5[16]);
                            }
                            if (c02VarT0 != 0) {
                                dr5Var2.b(c02VarT0);
                                c02VarT0 = 0;
                            }
                            dr5Var2.b(kl5Var);
                        }
                    }
                    kl5Var = kl5Var.j0;
                    dr5Var2 = dr5Var2;
                    c02VarT0 = c02VarT0;
                }
                if (i3 == 1) {
                }
            }
            c02VarT0 = eh9.t0(dr5Var2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [kl5] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(xi xiVar) {
        boolean z;
        p74 p74Var;
        sy4 sy4Var = this.e;
        if (sy4Var.e() == 0) {
            z = false;
        } else {
            kl5 kl5Var = this.c;
            if (kl5Var.r0) {
                yv5 yv5Var = kl5Var.l0;
                if ((yv5Var == null || (p74Var = yv5Var.y0) == null) ? false : p74Var.I()) {
                    jn6 jn6Var = this.g;
                    jn6Var.getClass();
                    yv5 yv5Var2 = this.f;
                    yv5Var2.getClass();
                    long j = yv5Var2.Z;
                    c02 c02VarT0 = kl5Var;
                    ?? dr5Var = 0;
                    while (true) {
                        z = true;
                        if (c02VarT0 == 0) {
                            break;
                        }
                        if (c02VarT0 instanceof un6) {
                            ((un6) c02VarT0).P(jn6Var, kn6.Z, j);
                        } else if ((c02VarT0.Z & 16) != 0 && (c02VarT0 instanceof c02)) {
                            kl5 kl5Var2 = c02VarT0.t0;
                            int i = 0;
                            c02VarT0 = c02VarT0;
                            dr5Var = dr5Var;
                            while (kl5Var2 != null) {
                                if ((kl5Var2.Z & 16) != 0) {
                                    i++;
                                    dr5Var = dr5Var;
                                    if (i == 1) {
                                        c02VarT0 = kl5Var2;
                                    } else {
                                        if (dr5Var == 0) {
                                            dr5Var = new dr5(new kl5[16]);
                                        }
                                        if (c02VarT0 != 0) {
                                            dr5Var.b(c02VarT0);
                                            c02VarT0 = 0;
                                        }
                                        dr5Var.b(kl5Var2);
                                    }
                                }
                                kl5Var2 = kl5Var2.j0;
                                c02VarT0 = c02VarT0;
                                dr5Var = dr5Var;
                            }
                            if (i == 1) {
                            }
                        }
                        c02VarT0 = eh9.t0(dr5Var);
                    }
                    if (kl5Var.r0) {
                        dr5 dr5Var2 = this.a;
                        Object[] objArr = dr5Var2.X;
                        int i2 = dr5Var2.Z;
                        for (int i3 = 0; i3 < i2; i3++) {
                            ((tv5) objArr[i3]).d(xiVar);
                        }
                    }
                }
            }
        }
        b(xiVar);
        int i4 = sy4Var.h0;
        Object[] objArr2 = sy4Var.Z;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr2[i5] = null;
        }
        sy4Var.h0 = 0;
        sy4Var.X = false;
        this.f = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [kl5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [kl5] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [kl5] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [dr5] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [dr5] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r6v10, types: [kl5] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [dr5] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [dr5] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean e(xi xiVar, boolean z) {
        p74 p74Var;
        if (this.e.e() == 0) {
            return false;
        }
        c02 c02VarT0 = this.c;
        if (c02VarT0.r0) {
            yv5 yv5Var = c02VarT0.l0;
            if ((yv5Var == null || (p74Var = yv5Var.y0) == null) ? false : p74Var.I()) {
                jn6 jn6Var = this.g;
                jn6Var.getClass();
                yv5 yv5Var2 = this.f;
                yv5Var2.getClass();
                long j = yv5Var2.Z;
                c02 c02VarT02 = c02VarT0;
                ?? dr5Var = 0;
                while (c02VarT02 != 0) {
                    if (c02VarT02 instanceof un6) {
                        ((un6) c02VarT02).P(jn6Var, kn6.X, j);
                    } else if ((c02VarT02.Z & 16) != 0 && (c02VarT02 instanceof c02)) {
                        kl5 kl5Var = c02VarT02.t0;
                        int i = 0;
                        c02VarT02 = c02VarT02;
                        dr5Var = dr5Var;
                        while (kl5Var != null) {
                            if ((kl5Var.Z & 16) != 0) {
                                i++;
                                dr5Var = dr5Var;
                                if (i == 1) {
                                    c02VarT02 = kl5Var;
                                } else {
                                    if (dr5Var == 0) {
                                        dr5Var = new dr5(new kl5[16]);
                                    }
                                    if (c02VarT02 != 0) {
                                        dr5Var.b(c02VarT02);
                                        c02VarT02 = 0;
                                    }
                                    dr5Var.b(kl5Var);
                                }
                            }
                            kl5Var = kl5Var.j0;
                            c02VarT02 = c02VarT02;
                            dr5Var = dr5Var;
                        }
                        if (i == 1) {
                        }
                    }
                    c02VarT02 = eh9.t0(dr5Var);
                }
                if (c02VarT0.r0) {
                    dr5 dr5Var2 = this.a;
                    Object[] objArr = dr5Var2.X;
                    int i2 = dr5Var2.Z;
                    for (int i3 = 0; i3 < i2; i3++) {
                        tv5 tv5Var = (tv5) objArr[i3];
                        this.f.getClass();
                        tv5Var.e(xiVar, z);
                    }
                }
                if (c02VarT0.r0) {
                    ?? dr5Var3 = 0;
                    while (c02VarT0 != 0) {
                        if (c02VarT0 instanceof un6) {
                            ((un6) c02VarT0).P(jn6Var, kn6.Y, j);
                        } else if ((c02VarT0.Z & 16) != 0 && (c02VarT0 instanceof c02)) {
                            kl5 kl5Var2 = c02VarT0.t0;
                            int i4 = 0;
                            c02VarT0 = c02VarT0;
                            dr5Var3 = dr5Var3;
                            while (kl5Var2 != null) {
                                if ((kl5Var2.Z & 16) != 0) {
                                    i4++;
                                    dr5Var3 = dr5Var3;
                                    if (i4 == 1) {
                                        c02VarT0 = kl5Var2;
                                    } else {
                                        if (dr5Var3 == 0) {
                                            dr5Var3 = new dr5(new kl5[16]);
                                        }
                                        if (c02VarT0 != 0) {
                                            dr5Var3.b(c02VarT0);
                                            c02VarT0 = 0;
                                        }
                                        dr5Var3.b(kl5Var2);
                                    }
                                }
                                kl5Var2 = kl5Var2.j0;
                                c02VarT0 = c02VarT0;
                                dr5Var3 = dr5Var3;
                            }
                            if (i4 == 1) {
                            }
                        }
                        c02VarT0 = eh9.t0(dr5Var3);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(long j, lq5 lq5Var) {
        sx4 sx4Var = this.d;
        if (sx4Var.c(j) && !lq5Var.e(this)) {
            sx4Var.e(j);
            this.e.d(j);
        }
        dr5 dr5Var = this.a;
        Object[] objArr = dr5Var.X;
        int i = dr5Var.Z;
        for (int i2 = 0; i2 < i; i2++) {
            ((tv5) objArr[i2]).f(j, lq5Var);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.c + ", children=" + this.a + ", pointerIds=" + this.d + ")";
    }
}
