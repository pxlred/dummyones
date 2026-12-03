package defpackage;

import java.util.ArrayList;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pv7 implements ge7 {
    public final g84 A0;
    public boolean B0;
    public final hw7 X;
    public z83 i0;
    public h13 j0;
    public final j12 n0;
    public dy5 o0;
    public x64 p0;
    public kv7 v0;
    public boolean w0;
    public im1 x0;
    public qe6 y0;
    public final eq5 z0;
    public final e86 Y = n62.N(null);
    public final e86 Z = n62.N(Boolean.TRUE);
    public h13 h0 = new uu7(this, 8);
    public final ka4 k0 = new ka4((byte) 23);
    public final kv2 l0 = new kv2();
    public final e86 m0 = n62.N(Boolean.FALSE);
    public final e86 q0 = new e86(dj9.a, js5.Z);
    public final e86 r0 = n62.N(null);
    public final e86 s0 = n62.N(null);
    public final e86 t0 = n62.N(null);
    public final e86 u0 = n62.N(null);

    public pv7(hw7 hw7Var) {
        this.X = hw7Var;
        byte b = 3;
        this.n0 = o98.b(new ru7(this, b));
        eq5 eq5Var = xx4.a;
        this.z0 = new eq5();
        this.A0 = q42.I(fc4.Y, new ru7(this, (byte) 4));
        hw7Var.e = new uu7(this, (byte) 1);
        hw7Var.f = new qj((Object) this, (byte) 7);
        hw7Var.g = new nv7(this);
        hw7Var.h = new ru7(this, (byte) 5);
        hw7Var.i = new uu7(this, (byte) 2);
        hw7Var.j = new uu7(this, b);
    }

    public final long a(x64 x64Var, long j) {
        x64 x64Var2 = this.p0;
        if (x64Var2 == null || !x64Var2.N()) {
            return 9205357640488583168L;
        }
        return m().g0(x64Var, j);
    }

    @Override // defpackage.ge7
    public final void b() {
        q();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        cp cpVarH;
        h13 h13Var;
        int iNextIndex;
        if (h() != null) {
            hw7 hw7Var = this.X;
            if (hw7Var.a().e == 0) {
                cpVarH = null;
            } else {
                ap apVar = new ap();
                ArrayList arrayListE = hw7Var.e(m());
                ListIterator listIterator = arrayListE.listIterator(arrayListE.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    }
                    nu7 nu7Var = (nu7) hw7Var.a().e(((zo5) listIterator.previous()).a);
                    if (nu7Var != null && nu7Var.a.b != nu7Var.b.b) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                if (iNextIndex != -1) {
                    int size = arrayListE.size();
                    int i = 0;
                    while (i < size) {
                        zo5 zo5Var = (zo5) arrayListE.get(i);
                        nu7 nu7Var2 = (nu7) hw7Var.a().e(zo5Var.a);
                        if (nu7Var2 != null) {
                            cp cpVarE = zo5Var.e();
                            long jA = or8.a(nu7Var2.a.b, nu7Var2.b.b);
                            boolean z = i >= iNextIndex;
                            apVar.b(cpVarE, q79.f(jA), q79.e(jA));
                            if (!z) {
                                apVar.X.append('\n');
                            }
                        }
                        i++;
                    }
                }
                cpVarH = apVar.h();
            }
        }
        if (cpVarH != null) {
            cp cpVar = cpVarH.Y.length() > 0 ? cpVarH : null;
            if (cpVar == null || (h13Var = this.j0) == null) {
                return;
            }
            h13Var.b(cpVar);
        }
    }

    public final zo5 d(fu7 fu7Var) {
        return (zo5) this.X.c.e(fu7Var.c);
    }

    public final g76 e() {
        int iNextIndex;
        int iF;
        int length;
        if (h() == null) {
            return null;
        }
        hw7 hw7Var = this.X;
        if (hw7Var.b.isEmpty()) {
            return null;
        }
        ap apVar = new ap();
        ArrayList arrayListE = hw7Var.e(m());
        ListIterator listIterator = arrayListE.listIterator(arrayListE.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            nu7 nu7Var = (nu7) hw7Var.a().e(((zo5) listIterator.previous()).a);
            if (nu7Var != null && nu7Var.a.b != nu7Var.b.b) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex != -1) {
            int size = arrayListE.size();
            iF = -1;
            length = -1;
            int i = 0;
            while (i < size) {
                zo5 zo5Var = (zo5) arrayListE.get(i);
                nu7 nu7Var2 = (nu7) hw7Var.a().e(zo5Var.a);
                if (nu7Var2 != null) {
                    cp cpVarE = zo5Var.e();
                    long jA = or8.a(nu7Var2.a.b, nu7Var2.b.b);
                    boolean z = i >= iNextIndex;
                    if (iF == -1) {
                        iF = q79.f(jA);
                        apVar.b(cpVarE, 0, q79.f(jA));
                    }
                    apVar.b(cpVarE, q79.f(jA), q79.e(jA));
                    StringBuilder sb = apVar.X;
                    if (z) {
                        length = sb.length();
                        apVar.b(cpVarE, q79.e(jA), cpVarE.Y.length());
                    } else {
                        sb.append('\n');
                    }
                }
                i++;
            }
        } else {
            iF = -1;
            length = -1;
        }
        cp cpVarH = apVar.h();
        if (iF == -1 || length == -1) {
            return null;
        }
        return new g76(cpVarH, new q79(or8.a(iF, length)));
    }

    @Override // defpackage.ge7
    public final void f() {
        q();
    }

    public final m83 g() {
        return (m83) this.t0.getValue();
    }

    public final nu7 h() {
        return (nu7) this.Y.getValue();
    }

    public final boolean j() {
        return ((Boolean) this.Z.getValue()).booleanValue();
    }

    public final boolean k() {
        nu7 nu7VarH = h();
        if (nu7VarH != null) {
            fu7 fu7Var = nu7VarH.b;
            fu7 fu7Var2 = nu7VarH.a;
            if (!tt3.o0(fu7Var2, fu7Var)) {
                if (fu7Var2.c == fu7Var.c) {
                    return true;
                }
                x64 x64VarM = m();
                hw7 hw7Var = this.X;
                ArrayList arrayListE = hw7Var.e(x64VarM);
                int size = arrayListE.size();
                for (int i = 0; i < size; i++) {
                    nu7 nu7Var = (nu7) hw7Var.a().e(((zo5) arrayListE.get(i)).a);
                    if (nu7Var != null && nu7Var.a.b != nu7Var.b.b) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void l() {
        z83 z83Var;
        eq5 eq5Var = xx4.a;
        eq5Var.getClass();
        this.X.k.setValue(eq5Var);
        p(false);
        this.v0 = null;
        if (h() != null) {
            this.h0.b(null);
            if (!j() || (z83Var = this.i0) == null) {
                return;
            }
            ((de6) z83Var).a(9);
        }
    }

    public final x64 m() {
        x64 x64Var = this.p0;
        if (x64Var == null) {
            throw um2.c("null coordinates");
        }
        if (!x64Var.N()) {
            jq3.a("unattached coordinates");
        }
        return x64Var;
    }

    public final void n(boolean z) {
        e86 e86Var = this.Z;
        if (((Boolean) e86Var.getValue()).booleanValue() != z) {
            e86Var.setValue(Boolean.valueOf(z));
            t();
        }
    }

    public final void o(nu7 nu7Var) {
        long j;
        char c;
        long j2;
        long j3;
        zo5 zo5Var;
        ta4 ta4Var;
        long j4;
        char c2;
        long j5;
        e86 e86Var = this.Y;
        if (tt3.o0(e86Var.getValue(), nu7Var)) {
            return;
        }
        e86Var.setValue(nu7Var);
        if (nu7Var != null) {
            r();
        }
        eq5 eq5Var = this.z0;
        long[] jArr = eq5Var.a;
        int length = jArr.length - 2;
        long j6 = 255;
        char c3 = 7;
        hw7 hw7Var = this.X;
        long j7 = -9187201950435737472L;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j8 = jArr[i];
                j3 = 128;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    int i3 = 0;
                    while (i3 < i2) {
                        if ((j8 & j6) < 128) {
                            j4 = j6;
                            int i4 = (i << 3) + i3;
                            c2 = c3;
                            j5 = j7;
                            long j9 = eq5Var.b[i4];
                            ta4 ta4Var2 = (ta4) eq5Var.c[i4];
                            boolean zB = hw7Var.a().b(j9);
                            if (!zB) {
                                ta4Var2.b();
                            }
                            if (!zB) {
                                eq5Var.h(i4);
                            }
                        } else {
                            j4 = j6;
                            c2 = c3;
                            j5 = j7;
                        }
                        j8 >>= 8;
                        i3++;
                        c3 = c2;
                        j6 = j4;
                        j7 = j5;
                    }
                    j = j6;
                    c = c3;
                    j2 = j7;
                    if (i2 != 8) {
                        break;
                    }
                } else {
                    j = j6;
                    c = c3;
                    j2 = j7;
                }
                if (i == length) {
                    break;
                }
                i++;
                c3 = c;
                j6 = j;
                j7 = j2;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        eq5 eq5VarA = hw7Var.a();
        long[] jArr2 = eq5VarA.b;
        Object[] objArr = eq5VarA.c;
        long[] jArr3 = eq5VarA.a;
        int length2 = jArr3.length - 2;
        if (length2 < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j10 = jArr3[i5];
            if ((((~j10) << c) & j10 & j2) != j2) {
                int i6 = 8 - ((~(i5 - length2)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((j10 & j) < j3) {
                        int i8 = (i5 << 3) + i7;
                        long j11 = jArr2[i8];
                        nu7 nu7Var2 = (nu7) objArr[i8];
                        if (nu7Var2.a.b != nu7Var2.b.b && (zo5Var = (zo5) hw7Var.c.e(j11)) != null && (ta4Var = (ta4) zo5Var.d.a()) != null && !eq5Var.b(j11)) {
                            ta4Var.a();
                            eq5Var.i(j11, ta4Var);
                        }
                    }
                    j10 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length2) {
                return;
            } else {
                i5++;
            }
        }
    }

    public final void p(boolean z) {
        this.B0 = z;
        t();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        eq5 eq5Var = this.z0;
        Object[] objArr = eq5Var.c;
        long[] jArr = eq5Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            ((ta4) objArr[(i << 3) + i3]).b();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        eq5Var.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r() {
        long j;
        dy5 dy5Var;
        fu7 fu7Var;
        fu7 fu7Var2;
        nu7 nu7VarH = h();
        x64 x64Var = this.p0;
        dy5 dy5Var2 = null;
        zo5 zo5VarD = (nu7VarH == null || (fu7Var2 = nu7VarH.a) == null) ? null : d(fu7Var2);
        zo5 zo5VarD2 = (nu7VarH == null || (fu7Var = nu7VarH.b) == null) ? null : d(fu7Var);
        x64 x64VarC = zo5VarD != null ? zo5VarD.c() : null;
        x64 x64VarC2 = zo5VarD2 != null ? zo5VarD2.c() : null;
        e86 e86Var = this.s0;
        e86 e86Var2 = this.r0;
        if (nu7VarH == null || x64Var == null || !x64Var.N() || (x64VarC == null && x64VarC2 == null)) {
            e86Var2.setValue(null);
            e86Var.setValue(null);
            return;
        }
        qc7 qc7VarR = yd5.R(x64Var);
        if (x64VarC != null) {
            j = 9205357640488583168L;
            long jA = zo5VarD.a(nu7VarH, true);
            if ((jA & 9223372034707292159L) != 9205357640488583168L) {
                long jG0 = x64Var.g0(x64VarC, jA);
                dy5Var = new dy5(jG0);
                if (g() != m83.Y && !yd5.s(qc7VarR, jG0)) {
                }
            }
            e86Var2.setValue(dy5Var);
            if (x64VarC2 != null) {
                long jA2 = zo5VarD2.a(nu7VarH, false);
                if ((jA2 & 9223372034707292159L) != j) {
                    long jG02 = x64Var.g0(x64VarC2, jA2);
                    dy5 dy5Var3 = new dy5(jG02);
                    if (g() == m83.Z || yd5.s(qc7VarR, jG02)) {
                        dy5Var2 = dy5Var3;
                    }
                }
            }
            e86Var.setValue(dy5Var2);
        }
        j = 9205357640488583168L;
        dy5Var = null;
        e86Var2.setValue(dy5Var);
        if (x64VarC2 != null) {
        }
        e86Var.setValue(dy5Var2);
    }

    public final boolean s(long j, long j2, boolean z, ou7 ou7Var) {
        cq5 cq5Var;
        ArrayList arrayList;
        kv7 kv7Var;
        hw7 hw7Var;
        x64 x64VarC;
        bf0 bf0Var;
        dy5 dy5Var;
        kv7 u58Var;
        c79 c79Var;
        int i;
        int i2;
        int i3;
        e86 e86Var;
        ArrayList arrayList2;
        int i4;
        float f;
        c32 c32Var;
        long j3;
        c32 c32VarF;
        c32 c32Var2;
        c32 c32Var3;
        lv7 lv7Var;
        hw7 hw7Var2;
        ArrayList arrayList3;
        c32 c32Var4;
        c32 c32Var5;
        e86 e86Var2;
        c32 c32Var6;
        c32 c32Var7;
        int i5;
        int i6;
        fu7 fu7Var;
        fu7 fu7Var2;
        c32 c32VarY;
        this.t0.setValue(z ? m83.Y : m83.Z);
        dy5 dy5Var2 = new dy5(j);
        e86 e86Var3 = this.u0;
        e86Var3.setValue(dy5Var2);
        x64 x64VarM = m();
        hw7 hw7Var3 = this.X;
        ArrayList arrayListE = hw7Var3.e(x64VarM);
        int i7 = vx4.a;
        cq5 cq5Var2 = new cq5(6);
        int size = arrayListE.size();
        for (int i8 = 0; i8 < size; i8++) {
            cq5Var2.e(i8, ((zo5) arrayListE.get(i8)).a);
        }
        long j4 = j2 & 9223372034707292159L;
        int i9 = 1;
        lv7 lv7Var2 = new lv7(j, j2, x64VarM, z, j4 == 9205357640488583168L ? null : h(), j4 == 9205357640488583168L ? null : this.v0, new iu(cq5Var2, (byte) 17), !j());
        int size2 = arrayListE.size();
        int i10 = 0;
        while (true) {
            cq5Var = lv7Var2.i;
            arrayList = lv7Var2.j;
            if (i10 >= size2) {
                break;
            }
            zo5 zo5Var = (zo5) arrayListE.get(i10);
            x64 x64VarC2 = zo5Var.c();
            if (x64VarC2 == null || (c79Var = (c79) zo5Var.c.a()) == null) {
                hw7Var2 = hw7Var3;
                i2 = size2;
                i3 = i10;
                e86Var2 = e86Var3;
                arrayList2 = arrayListE;
                i = i9;
                lv7Var = lv7Var2;
            } else {
                i = i9;
                long jG0 = lv7Var2.c.g0(x64VarC2, 0L);
                long jE = dy5.e(lv7Var2.a, jG0);
                kv7 kv7Var2 = lv7Var2.f;
                i2 = size2;
                i3 = i10;
                zt7 zt7VarD = kv7Var2 != null ? kv7Var2.d(zo5Var.a) : null;
                boolean z2 = lv7Var2.d;
                if (zt7VarD != null) {
                    i4 = z2 ? zt7VarD.c : zt7VarD.d;
                    e86Var = e86Var3;
                    arrayList2 = arrayListE;
                } else {
                    e86Var = e86Var3;
                    arrayList2 = arrayListE;
                    i4 = -1;
                }
                long j5 = lv7Var2.b;
                long jE2 = (j5 & 9223372034707292159L) == 9205357640488583168L ? 9205357640488583168L : dy5.e(j5, jG0);
                long j6 = zo5Var.a;
                long j7 = c79Var.c;
                float f2 = (int) (j7 >> 32);
                float f3 = (int) (j7 & 4294967295L);
                int i11 = (int) (jE >> 32);
                float fIntBitsToFloat = Float.intBitsToFloat(i11);
                c32 c32Var8 = c32.Z;
                c32 c32Var9 = c32.X;
                c32 c32Var10 = c32.Y;
                if (fIntBitsToFloat < 0.0f) {
                    f = f3;
                    c32Var = c32Var9;
                } else if (Float.intBitsToFloat(i11) > f2) {
                    f = f3;
                    c32Var = c32Var8;
                } else {
                    f = f3;
                    c32Var = c32Var10;
                }
                int i12 = (int) (jE & 4294967295L);
                if (Float.intBitsToFloat(i12) < 0.0f) {
                    c32Var8 = c32Var9;
                } else if (Float.intBitsToFloat(i12) <= f) {
                    c32Var8 = c32Var10;
                }
                nu7 nu7Var = lv7Var2.e;
                if (z2) {
                    lv7 lv7Var3 = lv7Var2;
                    j3 = j6;
                    c32VarF = e32.f(c32Var, c32Var8, lv7Var3, j3, nu7Var != null ? nu7Var.b : null);
                    c32Var5 = c32VarF;
                    c32Var2 = c32Var;
                    c32Var3 = c32Var8;
                    lv7Var = lv7Var3;
                    hw7Var2 = hw7Var3;
                    c32Var4 = c32Var5;
                    arrayList3 = arrayList;
                    e86Var2 = e86Var;
                    c32Var7 = c32Var2;
                    c32Var6 = c32Var3;
                } else {
                    lv7 lv7Var4 = lv7Var2;
                    j3 = j6;
                    c32VarF = e32.f(c32Var, c32Var8, lv7Var4, j3, nu7Var != null ? nu7Var.a : null);
                    c32Var2 = c32Var;
                    c32Var3 = c32Var8;
                    lv7Var = lv7Var4;
                    hw7Var2 = hw7Var3;
                    arrayList3 = arrayList;
                    c32Var4 = c32Var2;
                    c32Var5 = c32Var3;
                    e86Var2 = e86Var;
                    c32Var6 = c32VarF;
                    c32Var7 = c32Var6;
                }
                if (lv7Var.h || (c32VarY = o32.Y(c32Var2, c32Var3)) == c32Var10 || c32VarY != c32VarF) {
                    int length = c79Var.a.a.Y.length();
                    iu iuVar = lv7Var.g;
                    if (z2) {
                        int iT = e32.t(jE, c79Var);
                        if (nu7Var == null || (fu7Var2 = nu7Var.b) == null) {
                            length = iT;
                        } else {
                            int iCompare = iuVar.compare(Long.valueOf(fu7Var2.c), Long.valueOf(j3));
                            if (iCompare < 0) {
                                length = 0;
                            } else if (iCompare <= 0) {
                                length = fu7Var2.b;
                            }
                        }
                        i6 = length;
                        i5 = iT;
                    } else {
                        int iT2 = e32.t(jE, c79Var);
                        if (nu7Var == null || (fu7Var = nu7Var.a) == null) {
                            length = iT2;
                        } else {
                            int iCompare2 = iuVar.compare(Long.valueOf(fu7Var.c), Long.valueOf(j3));
                            if (iCompare2 < 0) {
                                length = 0;
                            } else if (iCompare2 <= 0) {
                                length = fu7Var.b;
                            }
                        }
                        i5 = length;
                        i6 = iT2;
                    }
                    int iT3 = i4 != -1 ? i4 : (jE2 & 9223372034707292159L) == 9205357640488583168L ? -1 : e32.t(jE2, c79Var);
                    int i13 = lv7Var.m + 2;
                    lv7Var.m = i13;
                    long j8 = j3;
                    zt7 zt7Var = new zt7(j8, i13, i5, i6, iT3, c79Var);
                    lv7Var.k = lv7Var.a(lv7Var.k, c32Var7, c32Var6);
                    lv7Var.l = lv7Var.a(lv7Var.l, c32Var4, c32Var5);
                    cq5Var.e(arrayList3.size(), j8);
                    arrayList3.add(zt7Var);
                }
            }
            i10 = i3 + 1;
            lv7Var2 = lv7Var;
            e86Var3 = e86Var2;
            hw7Var3 = hw7Var2;
            i9 = i;
            size2 = i2;
            arrayListE = arrayList2;
        }
        hw7 hw7Var4 = hw7Var3;
        lv7 lv7Var5 = lv7Var2;
        e86 e86Var4 = e86Var3;
        int i14 = i9;
        int i15 = lv7Var5.m + 1;
        int size3 = arrayList.size();
        if (size3 != 0) {
            if (size3 != i14) {
                int i16 = lv7Var5.k;
                int i17 = i16 == -1 ? i15 : i16;
                int i18 = lv7Var5.l;
                u58Var = new to5(cq5Var, arrayList, i17, i18 == -1 ? i15 : i18, lv7Var5.d, lv7Var5.e);
            } else {
                zt7 zt7Var2 = (zt7) i81.i1(arrayList);
                int i19 = lv7Var5.k;
                int i20 = i19 == -1 ? i15 : i19;
                int i21 = lv7Var5.l;
                u58Var = new u58(lv7Var5.d, i20, i21 == -1 ? i15 : i21, lv7Var5.e, zt7Var2);
            }
            kv7Var = u58Var;
        } else {
            kv7Var = null;
        }
        if (kv7Var == null) {
            return false;
        }
        boolean zM = kv7Var.m(this.v0);
        if (zM) {
            nu7 nu7VarA = ou7Var.a(kv7Var);
            if (tt3.o0(nu7VarA, h())) {
                hw7Var = hw7Var4;
            } else {
                if (j()) {
                    hw7Var = hw7Var4;
                    ArrayList arrayList4 = hw7Var.b;
                    int size4 = arrayList4.size();
                    int i22 = 0;
                    while (true) {
                        if (i22 >= size4) {
                            break;
                        }
                        if (((zo5) arrayList4.get(i22)).e().Y.length() > 0) {
                            z83 z83Var = this.i0;
                            if (z83Var != null) {
                                ((de6) z83Var).a(9);
                            }
                        } else {
                            i22++;
                        }
                    }
                } else {
                    hw7Var = hw7Var4;
                }
                hw7Var.k.setValue(kv7Var.n(nu7VarA));
                this.h0.b(nu7VarA);
                this.w0 = false;
            }
            this.v0 = kv7Var;
        } else {
            hw7Var = hw7Var4;
        }
        kv7 kv7Var3 = this.v0;
        if (kv7Var3 != null) {
            zt7 zt7VarB = kv7Var3.b();
            zo5 zo5Var2 = (zo5) hw7Var.c.e(zt7VarB.a);
            if (zo5Var2 != null && (x64VarC = zo5Var2.c()) != null && (bf0Var = zo5Var2.e) != null && (dy5Var = (dy5) e86Var4.getValue()) != null) {
                long jG02 = x64VarC.g0(m(), dy5Var.a);
                ad7 ad7Var = new ad7();
                ad7Var.X = n62.k(jG02, 0L);
                if (j()) {
                    qc7 qc7VarC = zt7VarB.f.c(kv7Var3.a() ? zt7VarB.c : zt7VarB.d);
                    qc7 qc7Var = (qc7) ad7Var.X;
                    ad7Var.X = new qc7(Math.min(qc7Var.a, qc7VarC.a), Math.min(qc7Var.b, qc7VarC.b), Math.max(qc7Var.c, qc7VarC.c), Math.max(qc7Var.d, qc7VarC.d));
                }
                qc7 qc7Var2 = (qc7) ad7Var.X;
                long jFloatToRawIntBits = (Float.floatToRawIntBits(v62.A(Float.intBitsToFloat((int) (jG02 & 4294967295L)), 0.0f, (int) (x64VarC.D() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(v62.A(Float.intBitsToFloat((int) (jG02 >> 32)), 0.0f, (int) (x64VarC.D() >> 32))) << 32);
                int i23 = (int) (jFloatToRawIntBits >> 32);
                int i24 = (int) (jFloatToRawIntBits & 4294967295L);
                ad7Var.X = new qc7(Math.min(qc7Var2.a, Float.intBitsToFloat(i23)), Math.min(qc7Var2.b, Float.intBitsToFloat(i24)), Math.max(qc7Var2.c, Float.intBitsToFloat(i23)), Math.max(qc7Var2.d, Float.intBitsToFloat(i24)));
                im1 im1Var = this.x0;
                if (im1Var != null) {
                    rr5.Y(im1Var, null, lm1.h0, new ub7((Object) bf0Var, (Object) ad7Var, (ek1) null, (byte) 8), 1);
                }
            }
        }
        return zM;
    }

    public final void t() {
        yi8 yi8Var;
        if (((Boolean) this.m0.getValue()).booleanValue()) {
            boolean z = this.B0;
            ka4 ka4Var = this.k0;
            if (z && j()) {
                if (((qc7) this.n0.getValue()) == null) {
                    return;
                }
                ka4Var.j0();
            } else {
                k49 k49Var = (k49) ka4Var.Y;
                if (k49Var == null || (yi8Var = k49Var.y0) == null) {
                    return;
                }
                yi8Var.j(null);
                k49Var.y0 = null;
            }
        }
    }

    @Override // defpackage.ge7
    public final void i() {
    }
}
