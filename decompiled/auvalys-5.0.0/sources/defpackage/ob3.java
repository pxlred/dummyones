package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ob3 {
    public final x64 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final lq5 f = new lq5();
    public final dw5 g = new dw5();
    public final eq5 h = new eq5(10);

    public ob3(x64 x64Var) {
        this.a = x64Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, List list, boolean z) {
        eq5 eq5Var;
        long[] jArr;
        long[] jArr2;
        int i;
        tv5 tv5Var;
        tv5 tv5Var2;
        int size = list.size();
        dw5 dw5Var = this.g;
        dw5 dw5Var2 = dw5Var;
        boolean z2 = true;
        int i2 = 0;
        while (true) {
            eq5Var = this.h;
            if (i2 >= size) {
                break;
            }
            kl5 kl5Var = (kl5) list.get(i2);
            if (kl5Var.r0) {
                kl5Var.q0 = new by1(this, kl5Var, (byte) 14);
                if (z2) {
                    dr5 dr5Var = dw5Var2.a;
                    ?? r14 = dr5Var.X;
                    int i3 = dr5Var.Z;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= i3) {
                            tv5Var2 = 0;
                            break;
                        }
                        tv5Var2 = r14[i4];
                        if (((tv5) tv5Var2).c.equals(kl5Var)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    tv5Var = tv5Var2;
                    if (tv5Var != null) {
                        tv5Var.i = true;
                        tv5Var.d.a(j);
                        if (z) {
                            Object objE = eq5Var.e(j);
                            if (objE == null) {
                                objE = new lq5();
                                eq5Var.i(j, objE);
                            }
                            ((lq5) objE).a(tv5Var);
                        }
                        dw5Var2 = tv5Var;
                    } else {
                        z2 = false;
                        tv5Var = new tv5(kl5Var);
                        tv5Var.d.a(j);
                        if (z) {
                            Object objE2 = eq5Var.e(j);
                            if (objE2 == null) {
                                objE2 = new lq5();
                                eq5Var.i(j, objE2);
                            }
                            ((lq5) objE2).a(tv5Var);
                        }
                        dw5Var2.a.b(tv5Var);
                        dw5Var2 = tv5Var;
                    }
                } else {
                    tv5Var = new tv5(kl5Var);
                    tv5Var.d.a(j);
                    if (z) {
                    }
                    dw5Var2.a.b(tv5Var);
                    dw5Var2 = tv5Var;
                }
            }
            i2++;
        }
        if (z) {
            long[] jArr3 = eq5Var.b;
            Object[] objArr = eq5Var.c;
            long[] jArr4 = eq5Var.a;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j2 = jArr4[i5];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((255 & j2) < 128) {
                                int i9 = (i5 << 3) + i8;
                                long j3 = jArr3[i9];
                                lq5 lq5Var = (lq5) objArr[i9];
                                dr5 dr5Var2 = dw5Var.a;
                                i = i6;
                                Object[] objArr2 = dr5Var2.X;
                                int i10 = dr5Var2.Z;
                                jArr2 = jArr3;
                                for (int i11 = 0; i11 < i10; i11++) {
                                    ((tv5) objArr2[i11]).f(j3, lq5Var);
                                }
                            } else {
                                jArr2 = jArr3;
                                i = i6;
                            }
                            j2 >>= i;
                            i8++;
                            i6 = i;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        if (i7 != i6) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    jArr3 = jArr;
                }
            }
        }
        eq5Var.a();
    }

    public final boolean b(xi xiVar, boolean z) {
        dw5 dw5Var = this.g;
        dr5 dr5Var = dw5Var.a;
        if (!dw5Var.a((sy4) xiVar.Z, this.a, xiVar, z)) {
            return false;
        }
        boolean z2 = true;
        this.b = true;
        Object[] objArr = dr5Var.X;
        int i = dr5Var.Z;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((tv5) objArr[i2]).e(xiVar, z) || z3;
        }
        Object[] objArr2 = dr5Var.X;
        int i3 = dr5Var.Z;
        boolean z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            z4 = ((tv5) objArr2[i4]).d(xiVar) || z4;
        }
        dw5Var.b(xiVar);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.b = false;
        if (this.e) {
            this.e = false;
            lq5 lq5Var = this.f;
            int i5 = lq5Var.b;
            for (int i6 = 0; i6 < i5; i6++) {
                d((kl5) lq5Var.g(i6));
            }
            lq5Var.d();
        }
        if (this.c) {
            this.c = false;
            c();
        }
        if (this.d) {
            this.d = false;
            dw5Var.a.g();
        }
        return z2;
    }

    public final void c() {
        if (this.b) {
            this.c = true;
            return;
        }
        dw5 dw5Var = this.g;
        dr5 dr5Var = dw5Var.a;
        Object[] objArr = dr5Var.X;
        int i = dr5Var.Z;
        for (int i2 = 0; i2 < i; i2++) {
            ((tv5) objArr[i2]).c();
        }
        if (this.d) {
            this.d = true;
        } else {
            dw5Var.a.g();
        }
    }

    public final void d(kl5 kl5Var) {
        if (this.b) {
            this.e = true;
            this.f.a(kl5Var);
            return;
        }
        dw5 dw5Var = this.g;
        lq5 lq5Var = dw5Var.b;
        lq5Var.d();
        lq5Var.a(dw5Var);
        while (lq5Var.j()) {
            dw5 dw5Var2 = (dw5) lq5Var.l(lq5Var.b - 1);
            int i = 0;
            while (true) {
                dr5 dr5Var = dw5Var2.a;
                if (i < dr5Var.Z) {
                    tv5 tv5Var = (tv5) dr5Var.X[i];
                    if (tv5Var.c.equals(kl5Var)) {
                        dw5Var2.a.j(tv5Var);
                        tv5Var.c();
                    } else {
                        lq5Var.a(tv5Var);
                        i++;
                    }
                }
            }
        }
    }
}
