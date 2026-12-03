package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j12 extends zj8 implements pj8 {
    public final f13 Y;
    public final n98 Z;
    public i12 h0 = new i12(g98.h().g());

    public j12(f13 f13Var, n98 n98Var) {
        this.Y = f13Var;
        this.Z = n98Var;
    }

    @Override // defpackage.yj8
    public final bk8 a() {
        return this.h0;
    }

    @Override // defpackage.yj8
    public final void e(bk8 bk8Var) {
        this.h0 = (i12) bk8Var;
    }

    @Override // defpackage.pj8
    public final Object getValue() {
        h13 h13VarE = g98.h().e();
        if (h13VarE != null) {
            h13VarE.b(this);
        }
        z88 z88VarH = g98.h();
        return h((i12) g98.f(this.h0, z88VarH), z88VarH, true, this.Y).f;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i12 h(i12 i12Var, z88 z88Var, boolean z, f13 f13Var) {
        dr5 dr5VarA;
        i12 i12Var2;
        n98 n98Var;
        int i;
        if (i12Var.c(this, z88Var)) {
            if (z) {
                dr5VarA = o98.a();
                Object[] objArr = dr5VarA.X;
                int i2 = dr5VarA.Z;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((a33) objArr[i3]).b();
                }
                try {
                    hq5 hq5Var = i12Var.e;
                    z44 z44Var = o98.a;
                    rs3 rs3Var = (rs3) z44Var.s();
                    if (rs3Var == null) {
                        rs3Var = new rs3();
                        z44Var.N(rs3Var);
                    }
                    int i4 = rs3Var.a;
                    Object[] objArr2 = hq5Var.b;
                    int[] iArr = hq5Var.c;
                    long[] jArr = hq5Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        yj8 yj8Var = (yj8) objArr2[i9];
                                        i = i6;
                                        rs3Var.a = i4 + iArr[i9];
                                        h13 h13VarE = z88Var.e();
                                        if (h13VarE != null) {
                                            h13VarE.b(yj8Var);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                                if (i5 == length) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    rs3Var.a = i4;
                    Object[] objArr3 = dr5VarA.X;
                    int i10 = dr5VarA.Z;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((a33) objArr3[i11]).a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return i12Var;
        }
        hq5 hq5Var2 = new hq5();
        z44 z44Var2 = o98.a;
        rs3 rs3Var2 = (rs3) z44Var2.s();
        if (rs3Var2 == null) {
            rs3Var2 = new rs3();
            z44Var2.N(rs3Var2);
        }
        rs3 rs3Var3 = rs3Var2;
        int i12 = rs3Var3.a;
        dr5VarA = o98.a();
        Object[] objArr4 = dr5VarA.X;
        int i13 = dr5VarA.Z;
        for (int i14 = 0; i14 < i13; i14++) {
            ((a33) objArr4[i14]).b();
        }
        try {
            rs3Var3.a = i12 + 1;
            Object objN = ww6.n(new h12((byte) 0, i12, this, rs3Var3, hq5Var2), f13Var);
            rs3Var3.a = i12;
            Object[] objArr5 = dr5VarA.X;
            int i15 = dr5VarA.Z;
            for (int i16 = 0; i16 < i15; i16++) {
                ((a33) objArr5[i16]).a();
            }
            Object obj = g98.c;
            synchronized (obj) {
                try {
                    z88 z88VarH = g98.h();
                    Object obj2 = i12Var.f;
                    if (obj2 == i12.h || (n98Var = this.Z) == null || !n98Var.e(objN, obj2)) {
                        i12 i12Var3 = this.h0;
                        synchronized (obj) {
                            bk8 bk8VarK = g98.k(i12Var3, this);
                            bk8VarK.a(i12Var3);
                            bk8VarK.a = z88VarH.g();
                            i12Var2 = (i12) bk8VarK;
                            i12Var2.e = hq5Var2;
                            i12Var2.g = i12Var2.d(this, z88VarH);
                            i12Var2.f = objN;
                        }
                        return i12Var2;
                    }
                    i12Var.e = hq5Var2;
                    i12Var.g = i12Var.d(this, z88VarH);
                    i12Var2 = i12Var;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            rs3 rs3Var4 = (rs3) o98.a.s();
            if (rs3Var4 == null || rs3Var4.a != 0) {
                return i12Var2;
            }
            g98.h().m();
            synchronized (obj) {
                z88 z88VarH2 = g98.h();
                i12Var2.c = z88VarH2.g();
                i12Var2.d = z88VarH2.h();
                return i12Var2;
            }
        } finally {
            Object[] objArr6 = dr5VarA.X;
            int i17 = dr5VarA.Z;
            for (int i18 = 0; i18 < i17; i18++) {
                ((a33) objArr6[i18]).a();
            }
        }
    }

    public final i12 i() {
        z88 z88VarH = g98.h();
        return h((i12) g98.f(this.h0, z88VarH), z88VarH, false, this.Y);
    }

    public final String toString() {
        i12 i12Var = (i12) g98.g(this.h0, this);
        return "DerivedState(value=" + (i12Var.c(this, g98.h()) ? String.valueOf(i12Var.f) : "<Not calculated>") + ")@" + hashCode();
    }
}
