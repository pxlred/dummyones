package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fg1 implements zf1 {
    public byte A0;
    public final ag1 X;
    public final pi9 Y;
    public final AtomicReference Z = new AtomicReference(null);
    public final Object h0 = new Object();
    public final wq5 i0;
    public final o78 j0;
    public final tq5 k0;
    public final uq5 l0;
    public final uq5 m0;
    public final tq5 n0;
    public final ov0 o0;
    public final ov0 p0;
    public final tq5 q0;
    public tq5 r0;
    public boolean s0;
    public t38 t0;
    public t96 u0;
    public fg1 v0;
    public int w0;
    public final n85 x0;
    public final fe7 y0;
    public final b33 z0;

    public fg1(ag1 ag1Var, pi9 pi9Var) {
        this.X = ag1Var;
        this.Y = pi9Var;
        wq5 wq5Var = new wq5(new uq5());
        this.i0 = wq5Var;
        o78 o78Var = new o78();
        if (ag1Var.d()) {
            o78Var.o0 = new yp5();
        }
        if (ag1Var.f()) {
            o78Var.b();
        }
        this.j0 = o78Var;
        this.k0 = q42.q();
        this.l0 = new uq5();
        this.m0 = new uq5();
        this.n0 = q42.q();
        ov0 ov0Var = new ov0();
        this.o0 = ov0Var;
        ov0 ov0Var2 = new ov0();
        this.p0 = ov0Var2;
        this.q0 = q42.q();
        this.r0 = q42.q();
        n85 n85Var = new n85(ag1Var, (byte) 26);
        this.x0 = n85Var;
        this.y0 = new fe7();
        b33 b33Var = new b33(pi9Var, ag1Var, q78.a(o78Var), wq5Var, ov0Var, ov0Var2, n85Var, this);
        ag1Var.p(b33Var);
        this.z0 = b33Var;
    }

    public final void A(v13 v13Var) {
        boolean zI = i();
        q();
        ag1 ag1Var = this.X;
        if (!zI) {
            ag1Var.a(this, v13Var);
            return;
        }
        b33 b33Var = this.z0;
        b33Var.z = 0;
        b33Var.y = true;
        ag1Var.a(this, v13Var);
        if (b33Var.G || b33Var.z != 0) {
            qt6.a("Cannot disable reuse from root if it was caused by other groups");
        }
        b33Var.z = -1;
        b33Var.y = false;
    }

    public final void a() {
        this.Z.set(null);
        this.o0.r0();
        this.p0.r0();
        wq5 wq5Var = this.i0;
        if (wq5Var.X.g()) {
            return;
        }
        fe7 fe7Var = this.y0;
        try {
            fe7Var.g(wq5Var, this.z0.C());
            fe7Var.b();
        } finally {
            fe7Var.a();
        }
    }

    public final void b(Object obj, boolean z) {
        Object objG = this.k0.g(obj);
        if (objG == null) {
            return;
        }
        boolean z2 = objG instanceof uq5;
        fu3 fu3Var = fu3.X;
        uq5 uq5Var = this.l0;
        uq5 uq5Var2 = this.m0;
        tq5 tq5Var = this.q0;
        if (!z2) {
            zb7 zb7Var = (zb7) objG;
            if (q42.T(tq5Var, obj, zb7Var) || zb7Var.c(obj) == fu3Var) {
                return;
            }
            if (zb7Var.g == null || z) {
                uq5Var.a(zb7Var);
                return;
            } else {
                uq5Var2.a(zb7Var);
                return;
            }
        }
        uq5 uq5Var3 = (uq5) objG;
        Object[] objArr = uq5Var3.b;
        long[] jArr = uq5Var3.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        zb7 zb7Var2 = (zb7) objArr[(i << 3) + i3];
                        if (!q42.T(tq5Var, obj, zb7Var2) && zb7Var2.c(obj) != fu3Var) {
                            if (zb7Var2.g == null || z) {
                                uq5Var.a(zb7Var2);
                            } else {
                                uq5Var2.a(zb7Var2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0183 A[EDGE_INSN: B:73:0x0183->B:220:0x0122 BREAK  A[LOOP:13: B:63:0x0151->B:74:0x0185]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        int i;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean zC;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean zG;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c2;
        long j8;
        int i2;
        int i3;
        long[] jArr9;
        boolean z2 = set instanceof mp7;
        tq5 tq5Var = this.n0;
        Object obj = null;
        int i4 = 8;
        if (z2) {
            uq5 uq5Var = ((mp7) set).X;
            Object[] objArr = uq5Var.b;
            long[] jArr10 = uq5Var.a;
            int length = jArr10.length - 2;
            if (length >= 0) {
                int i5 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr10[i5];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i5 << 3) + i7];
                                c2 = c3;
                                if (obj2 instanceof zb7) {
                                    ((zb7) obj2).c(obj);
                                } else {
                                    b(obj2, z);
                                    Object objG = tq5Var.g(obj2);
                                    if (objG != null) {
                                        if (objG instanceof uq5) {
                                            uq5 uq5Var2 = (uq5) objG;
                                            Object[] objArr2 = uq5Var2.b;
                                            long[] jArr11 = uq5Var2.a;
                                            int length2 = jArr11.length - 2;
                                            if (length2 >= 0) {
                                                int i8 = i4;
                                                i2 = length;
                                                int i9 = 0;
                                                while (true) {
                                                    long j10 = jArr11[i9];
                                                    j8 = j9;
                                                    long[] jArr12 = jArr11;
                                                    if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                                        int i11 = 0;
                                                        while (i11 < i10) {
                                                            if ((j10 & 255) < 128) {
                                                                jArr9 = jArr10;
                                                                b((j12) objArr2[(i9 << 3) + i11], z);
                                                            } else {
                                                                jArr9 = jArr10;
                                                            }
                                                            j10 >>= i8;
                                                            i11++;
                                                            jArr10 = jArr9;
                                                        }
                                                        jArr8 = jArr10;
                                                        if (i10 != i8) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr8 = jArr10;
                                                    }
                                                    if (i9 == length2) {
                                                        break;
                                                    }
                                                    i9++;
                                                    jArr11 = jArr12;
                                                    j9 = j8;
                                                    jArr10 = jArr8;
                                                    i8 = 8;
                                                }
                                            }
                                        } else {
                                            jArr8 = jArr10;
                                            j8 = j9;
                                            i2 = length;
                                            b((j12) objG, z);
                                        }
                                        i3 = 8;
                                    }
                                }
                                jArr8 = jArr10;
                                j8 = j9;
                                i2 = length;
                                i3 = 8;
                            } else {
                                jArr8 = jArr10;
                                c2 = c3;
                                j8 = j9;
                                i2 = length;
                                i3 = i4;
                            }
                            j9 = j8 >> i3;
                            i7++;
                            length = i2;
                            i4 = i3;
                            c3 = c2;
                            jArr10 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr10;
                        c = c3;
                        int i12 = length;
                        if (i6 != i4) {
                            break;
                        } else {
                            length = i12;
                        }
                    } else {
                        jArr7 = jArr10;
                        c = 7;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    jArr10 = jArr7;
                    obj = null;
                    i4 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof zb7) {
                    ((zb7) obj3).c(null);
                } else {
                    b(obj3, z);
                    Object objG2 = tq5Var.g(obj3);
                    if (objG2 != null) {
                        if (objG2 instanceof uq5) {
                            uq5 uq5Var3 = (uq5) objG2;
                            Object[] objArr3 = uq5Var3.b;
                            long[] jArr13 = uq5Var3.a;
                            int length3 = jArr13.length - 2;
                            if (length3 >= 0) {
                                while (true) {
                                    long j11 = jArr13[i];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i13 = 8 - ((~(i - length3)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j11 & 255) < 128) {
                                                b((j12) objArr3[(i << 3) + i14], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i13 == 8) {
                                            i = i != length3 ? i + 1 : 0;
                                        }
                                    }
                                }
                            }
                        } else {
                            b((j12) objG2, z);
                        }
                    }
                }
            }
        }
        tq5 tq5Var2 = this.k0;
        uq5 uq5Var4 = this.l0;
        if (z) {
            uq5 uq5Var5 = this.m0;
            if (uq5Var5.h()) {
                long[] jArr14 = tq5Var2.a;
                int length4 = jArr14.length - 2;
                if (length4 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr14[i15];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i16 = 8 - ((~(i15 - length4)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & j2) < j) {
                                    int i18 = (i15 << 3) + i17;
                                    Object obj4 = tq5Var2.b[i18];
                                    Object obj5 = tq5Var2.c[i18];
                                    if (obj5 instanceof uq5) {
                                        uq5 uq5Var6 = (uq5) obj5;
                                        Object[] objArr4 = uq5Var6.b;
                                        long[] jArr15 = uq5Var6.a;
                                        int length5 = jArr15.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i19 = 0;
                                            while (true) {
                                                long j13 = jArr15[i19];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr16 = jArr15;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                    int i21 = 0;
                                                    while (i21 < i20) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr14;
                                                            int i22 = (i19 << 3) + i21;
                                                            j7 = j13;
                                                            zb7 zb7Var = (zb7) objArr5[i22];
                                                            if (uq5Var5.c(zb7Var) || uq5Var4.c(zb7Var)) {
                                                                uq5Var6.m(i22);
                                                            }
                                                        } else {
                                                            jArr6 = jArr14;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        i21++;
                                                        jArr14 = jArr6;
                                                    }
                                                    jArr5 = jArr14;
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr14;
                                                }
                                                if (i19 == length5) {
                                                    break;
                                                }
                                                i19++;
                                                objArr4 = objArr5;
                                                jArr15 = jArr16;
                                                jArr14 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr14;
                                            j6 = j12;
                                        }
                                        zG = uq5Var6.g();
                                    } else {
                                        jArr5 = jArr14;
                                        j6 = j12;
                                        obj5.getClass();
                                        zb7 zb7Var2 = (zb7) obj5;
                                        zG = uq5Var5.c(zb7Var2) || uq5Var4.c(zb7Var2);
                                    }
                                    if (zG) {
                                        tq5Var2.l(i18);
                                    }
                                } else {
                                    jArr5 = jArr14;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i17++;
                                jArr14 = jArr5;
                            }
                            jArr4 = jArr14;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr14;
                        }
                        if (i15 == length4) {
                            break;
                        }
                        i15++;
                        jArr14 = jArr4;
                    }
                }
                uq5Var5.b();
                h();
                return;
            }
        }
        if (uq5Var4.h()) {
            long[] jArr17 = tq5Var2.a;
            int length6 = jArr17.length - 2;
            if (length6 >= 0) {
                int i23 = 0;
                while (true) {
                    long j14 = jArr17[i23];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i24 = 8 - ((~(i23 - length6)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & j2) < j) {
                                int i26 = (i23 << 3) + i25;
                                Object obj6 = tq5Var2.b[i26];
                                Object obj7 = tq5Var2.c[i26];
                                if (obj7 instanceof uq5) {
                                    uq5 uq5Var7 = (uq5) obj7;
                                    Object[] objArr6 = uq5Var7.b;
                                    long[] jArr18 = uq5Var7.a;
                                    int length7 = jArr18.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i27 = 0;
                                        while (true) {
                                            long j15 = jArr18[i27];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr19 = jArr18;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i28 = 8 - ((~(i27 - length7)) >>> 31);
                                                int i29 = 0;
                                                while (i29 < i28) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr17;
                                                        int i30 = (i27 << 3) + i29;
                                                        j5 = j15;
                                                        if (uq5Var4.c((zb7) objArr7[i30])) {
                                                            uq5Var7.m(i30);
                                                        }
                                                    } else {
                                                        jArr3 = jArr17;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i29++;
                                                    jArr17 = jArr3;
                                                }
                                                jArr2 = jArr17;
                                                if (i28 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr17;
                                            }
                                            if (i27 == length7) {
                                                break;
                                            }
                                            i27++;
                                            objArr6 = objArr7;
                                            jArr18 = jArr19;
                                            jArr17 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr17;
                                        j4 = j14;
                                    }
                                    zC = uq5Var7.g();
                                } else {
                                    jArr2 = jArr17;
                                    j4 = j14;
                                    obj7.getClass();
                                    zC = uq5Var4.c((zb7) obj7);
                                }
                                if (zC) {
                                    tq5Var2.l(i26);
                                }
                            } else {
                                jArr2 = jArr17;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i25++;
                            jArr17 = jArr2;
                        }
                        jArr = jArr17;
                        if (i24 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr17;
                    }
                    if (i23 == length6) {
                        break;
                    }
                    i23++;
                    jArr17 = jArr;
                }
            }
            h();
            uq5Var4.b();
        }
    }

    public final void d() {
        synchronized (this.h0) {
            try {
                e(this.o0);
                o();
            } catch (Throwable th) {
                try {
                    if (!this.i0.X.g()) {
                        fe7 fe7Var = this.y0;
                        try {
                            fe7Var.g(this.i0, this.z0.C());
                            fe7Var.b();
                            fe7Var.a();
                        } catch (Throwable th2) {
                            fe7Var.a();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    a();
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(ov0 ov0Var) throws Throwable {
        fe7 fe7Var;
        long[] jArr;
        int i;
        long[] jArr2;
        fe7 fe7Var2;
        long j;
        char c;
        long j2;
        int i2;
        boolean zG;
        long j3;
        ov0 ov0Var2 = this.p0;
        b33 b33Var = this.z0;
        dg1 dg1VarC = b33Var.C();
        fe7 fe7Var3 = this.y0;
        fe7Var3.g(this.i0, dg1VarC);
        try {
            if (ov0Var.w.X()) {
                try {
                    if (ov0Var2.w.X() && this.u0 == null) {
                        fe7Var3.b();
                    }
                    return;
                } finally {
                }
            }
            t96 t96Var = this.u0;
            ps psVar = t96Var != null ? t96Var.l : this.Y;
            try {
                Trace.beginSection(psVar.equals(t96Var != null ? t96Var.l : null) ? "Compose:recordChanges" : "Compose:applyChanges");
                try {
                    t96 t96Var2 = this.u0;
                    fe7 fe7Var4 = t96Var2 != null ? t96Var2.k : fe7Var3;
                    o78 o78Var = this.j0;
                    dg1 dg1VarC2 = b33Var.C();
                    r78 r78VarF = q78.a(o78Var).f();
                    int i3 = 0;
                    try {
                        ov0Var.s0(psVar, r78VarF, fe7Var4, dg1VarC2);
                        r78VarF.e(true);
                        psVar.l();
                        Trace.endSection();
                        fe7Var3.c();
                        fe7Var3.d();
                        if (this.s0) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.s0 = false;
                                tq5 tq5Var = this.k0;
                                long[] jArr3 = tq5Var.a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j4 = jArr3[i4];
                                        char c2 = 7;
                                        long j5 = -9187201950435737472L;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i5 = 8;
                                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                                            int i7 = i3;
                                            while (i7 < i6) {
                                                if ((j4 & 255) < 128) {
                                                    c = c2;
                                                    int i8 = (i4 << 3) + i7;
                                                    j2 = j5;
                                                    Object obj = tq5Var.b[i8];
                                                    Object obj2 = tq5Var.c[i8];
                                                    if (obj2 instanceof uq5) {
                                                        uq5 uq5Var = (uq5) obj2;
                                                        Object[] objArr = uq5Var.b;
                                                        long[] jArr4 = uq5Var.a;
                                                        int i9 = i5;
                                                        int length2 = jArr4.length - 2;
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        fe7Var2 = fe7Var3;
                                                        if (length2 >= 0) {
                                                            int i10 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j6 = jArr4[i10];
                                                                    j = j4;
                                                                    long[] jArr5 = jArr4;
                                                                    if ((((~j6) << c) & j6 & j2) != j2) {
                                                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                                        for (int i12 = 0; i12 < i11; i12++) {
                                                                            if ((j6 & 255) < 128) {
                                                                                j3 = j6;
                                                                                int i13 = (i10 << 3) + i12;
                                                                                if (!((zb7) objArr[i13]).a()) {
                                                                                    uq5Var.m(i13);
                                                                                }
                                                                            } else {
                                                                                j3 = j6;
                                                                            }
                                                                            j6 = j3 >> i9;
                                                                        }
                                                                        if (i11 != i9) {
                                                                            break;
                                                                        }
                                                                        if (i10 == length2) {
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                        jArr4 = jArr5;
                                                                        j4 = j;
                                                                        i9 = 8;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j = j4;
                                                        }
                                                        zG = uq5Var.g();
                                                    } else {
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        fe7Var2 = fe7Var3;
                                                        j = j4;
                                                        obj2.getClass();
                                                        zG = !((zb7) obj2).a();
                                                    }
                                                    if (zG) {
                                                        tq5Var.l(i8);
                                                    }
                                                    i2 = 8;
                                                } else {
                                                    i = i7;
                                                    jArr2 = jArr3;
                                                    fe7Var2 = fe7Var3;
                                                    j = j4;
                                                    c = c2;
                                                    j2 = j5;
                                                    i2 = i5;
                                                }
                                                j4 = j >> i2;
                                                i7 = i + 1;
                                                i5 = i2;
                                                c2 = c;
                                                j5 = j2;
                                                fe7Var3 = fe7Var2;
                                                jArr3 = jArr2;
                                            }
                                            jArr = jArr3;
                                            fe7Var = fe7Var3;
                                            if (i6 != i5) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr3;
                                            fe7Var = fe7Var3;
                                        }
                                        if (i4 == length) {
                                            break;
                                        }
                                        i4++;
                                        fe7Var3 = fe7Var;
                                        jArr3 = jArr;
                                        i3 = 0;
                                    }
                                } else {
                                    fe7Var = fe7Var3;
                                }
                                h();
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            fe7Var = fe7Var3;
                        }
                        try {
                            if (ov0Var2.w.X() && this.u0 == null) {
                                fe7Var.b();
                            }
                        } finally {
                            fe7Var.a();
                        }
                    } catch (Throwable th3) {
                        try {
                            r78VarF.e(false);
                            throw th3;
                        } catch (Throwable th4) {
                            th = th4;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                try {
                    if (ov0Var2.w.X() && this.u0 == null) {
                        fe7Var3.b();
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public final void f() {
        synchronized (this.h0) {
            try {
                ov0 ov0Var = this.p0;
                ov0Var.getClass();
                if (!ov0Var.w.X()) {
                    e(this.p0);
                }
            } catch (Throwable th) {
                try {
                    if (!this.i0.X.g()) {
                        fe7 fe7Var = this.y0;
                        try {
                            fe7Var.g(this.i0, this.z0.C());
                            fe7Var.b();
                            fe7Var.a();
                        } catch (Throwable th2) {
                            fe7Var.a();
                            throw th2;
                        }
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    public final void g() {
        fe7 fe7Var;
        synchronized (this.h0) {
            try {
                this.z0.v = null;
                if (!this.i0.X.g()) {
                    fe7Var = this.y0;
                    try {
                        fe7Var.g(this.i0, this.z0.C());
                        fe7Var.b();
                        fe7Var.a();
                    } finally {
                    }
                }
            } catch (Throwable th) {
                try {
                    if (!this.i0.X.g()) {
                        fe7Var = this.y0;
                        try {
                            fe7Var.g(this.i0, this.z0.C());
                            fe7Var.b();
                            fe7Var.a();
                        } finally {
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    a();
                    throw th2;
                }
            }
        }
    }

    public final void h() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        long j4;
        char c2;
        long j5;
        long j6;
        int i3;
        boolean zG;
        int i4;
        int i5;
        tq5 tq5Var = this.n0;
        long[] jArr3 = tq5Var.a;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j9 = jArr3[i7];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i10 = (i7 << 3) + i9;
                            Object obj = tq5Var.b[i10];
                            Object obj2 = tq5Var.c[i10];
                            c2 = c3;
                            boolean z = obj2 instanceof uq5;
                            j5 = j8;
                            tq5 tq5Var2 = this.k0;
                            if (z) {
                                uq5 uq5Var = (uq5) obj2;
                                Object[] objArr = uq5Var.b;
                                long[] jArr4 = uq5Var.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i11 = i6;
                                    j6 = j9;
                                    int i12 = 0;
                                    while (true) {
                                        long j10 = jArr4[i12];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j10 & j4) < 128) {
                                                    i4 = i14;
                                                    int i15 = (i12 << 3) + i4;
                                                    i5 = i9;
                                                    if (!tq5Var2.c((j12) objArr[i15])) {
                                                        uq5Var.m(i15);
                                                    }
                                                } else {
                                                    i4 = i14;
                                                    i5 = i9;
                                                }
                                                j10 >>= i11;
                                                i14 = i4 + 1;
                                                i9 = i5;
                                            }
                                            i2 = i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = i9;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        jArr3 = jArr2;
                                        length = i;
                                        i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    i2 = i9;
                                    j6 = j9;
                                }
                                zG = uq5Var.g();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j6 = j9;
                                obj2.getClass();
                                zG = !tq5Var2.c((j12) obj2);
                            }
                            if (zG) {
                                tq5Var.l(i10);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            i2 = i9;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i3 = i6;
                        }
                        j9 = j6 >> i3;
                        i9 = i2 + 1;
                        i6 = i3;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i16 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i6 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        uq5 uq5Var2 = this.m0;
        if (!uq5Var2.h()) {
            return;
        }
        Object[] objArr2 = uq5Var2.b;
        long[] jArr5 = uq5Var2.a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j11 = jArr5[i17];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j11 & j) < j3) {
                        int i20 = (i17 << 3) + i19;
                        if (((zb7) objArr2[i20]).g == null) {
                            uq5Var2.m(i20);
                        }
                    }
                    j11 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final boolean i() {
        boolean z;
        synchronized (this.h0) {
            z = true;
            if (this.A0 != 1) {
                z = false;
            }
            if (z) {
                this.A0 = (byte) 0;
            }
        }
        return z;
    }

    public final void j(v13 v13Var) {
        try {
            synchronized (this.h0) {
                n();
                tq5 tq5Var = this.r0;
                this.r0 = q42.q();
                try {
                    b33 b33Var = this.z0;
                    t38 t38Var = this.t0;
                    if (!b33Var.e.w.X()) {
                        pf1.a("Expected applyChanges() to have been called");
                    }
                    b33Var.Q = t38Var;
                    try {
                        b33Var.o(tq5Var, v13Var);
                    } finally {
                        b33Var.Q = null;
                    }
                } catch (Throwable th) {
                    this.r0 = tq5Var;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.i0.X.g()) {
                    fe7 fe7Var = this.y0;
                    try {
                        fe7Var.g(this.i0, this.z0.C());
                        fe7Var.b();
                        fe7Var.a();
                    } catch (Throwable th3) {
                        fe7Var.a();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                a();
                throw th4;
            }
        }
    }

    public final t96 k(boolean z, v13 v13Var) {
        if (this.u0 != null) {
            qt6.b("A pausable composition is in progress");
        }
        t96 t96Var = new t96(this, this.X, this.z0, this.i0, v13Var, z, this.Y, this.h0);
        this.u0 = t96Var;
        return t96Var;
    }

    public final void l() {
        synchronized (this.h0) {
            try {
                if (this.u0 != null) {
                    qt6.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z = this.j0.Y == 0;
                if (!z || !this.i0.X.g()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        fe7 fe7Var = this.y0;
                        try {
                            fe7Var.g(this.i0, this.z0.C());
                            if (!z) {
                                o78 o78Var = this.j0;
                                fe7 fe7Var2 = this.y0;
                                r78 r78VarF = o78Var.f();
                                try {
                                    r78VarF.m(r78VarF.t, new cy1(fe7Var2, r78VarF, (byte) 11));
                                    r78VarF.e(true);
                                    this.Y.l();
                                    fe7Var.c();
                                } catch (Throwable th) {
                                    r78VarF.e(false);
                                    throw th;
                                }
                            }
                            fe7Var.b();
                            fe7Var.a();
                        } catch (Throwable th2) {
                            fe7Var.a();
                            throw th2;
                        }
                    } finally {
                        Trace.endSection();
                    }
                }
                this.k0.a();
                this.n0.a();
                this.r0.a();
                this.o0.r0();
                this.p0.r0();
                b33 b33Var = this.z0;
                b33Var.F.clear();
                b33Var.s.clear();
                b33Var.e.r0();
                b33Var.v = null;
                this.A0 = (byte) 1;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void m() {
        synchronized (this.h0) {
            try {
                if (this.z0.G) {
                    qt6.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.A0 != 3) {
                    this.A0 = (byte) 3;
                    ov0 ov0Var = this.z0.M;
                    if (ov0Var != null) {
                        e(ov0Var);
                    }
                    boolean z = this.j0.Y == 0;
                    if (!z || !this.i0.X.g()) {
                        fe7 fe7Var = this.y0;
                        try {
                            fe7Var.g(this.i0, this.z0.C());
                            if (!z) {
                                o78 o78Var = this.j0;
                                fe7 fe7Var2 = this.y0;
                                r78 r78VarF = o78Var.f();
                                try {
                                    r78VarF.m(r78VarF.t, new w0(fe7Var2, (byte) 8));
                                    r78VarF.G();
                                    r78VarF.e(true);
                                    this.Y.b();
                                    this.Y.l();
                                    fe7Var.c();
                                } catch (Throwable th) {
                                    r78VarF.e(false);
                                    throw th;
                                }
                            }
                            fe7Var.b();
                            fe7Var.a();
                        } catch (Throwable th2) {
                            fe7Var.a();
                            throw th2;
                        }
                    }
                    this.q0.a();
                    b33 b33Var = this.z0;
                    b33Var.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        b33Var.b.u(b33Var);
                        b33Var.F.clear();
                        b33Var.s.clear();
                        b33Var.e.r0();
                        b33Var.v = null;
                        b33Var.a.b();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.X.v(this);
    }

    public final void n() {
        Object obj = rw.v;
        AtomicReference atomicReference = this.Z;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                pf1.b("pending composition has not been applied");
                ju1.j();
                return;
            }
            if (andSet instanceof Set) {
                c((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                pf1.b("corrupt pendingModifications drain: " + atomicReference);
                ju1.j();
                return;
            }
            for (Set set : (Set[]) andSet) {
                c(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.Z;
        Object andSet = atomicReference.getAndSet(null);
        if (tt3.o0(andSet, rw.v)) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                c(set, false);
            }
            return;
        }
        if (andSet == null) {
            if (this.u0 == null) {
                pf1.a("calling recordModificationsOf and applyChanges concurrently is not supported");
            }
        } else {
            pf1.b("corrupt pendingModifications drain: " + atomicReference);
            ju1.j();
        }
    }

    public final void p() {
        le2 le2Var = le2.X;
        AtomicReference atomicReference = this.Z;
        Object andSet = atomicReference.getAndSet(le2Var);
        if (tt3.o0(andSet, rw.v) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            c((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            pf1.b("corrupt pendingModifications drain: " + atomicReference);
            ju1.j();
            return;
        }
        for (Set set : (Set[]) andSet) {
            c(set, false);
        }
    }

    public final void q() {
        byte b = this.A0;
        if (b != 0) {
            qt6.b(b != 1 ? b != 2 ? b != 3 ? "" : "The composition is disposed" : "A previous pausable composition for this composition was cancelled. This composition must be disposed." : "The composition should be activated before setting content.");
        }
        if (this.u0 == null) {
            return;
        }
        qt6.b("A pausable composition is in progress");
    }

    public final void r(ArrayList arrayList) {
        wq5 wq5Var = this.i0;
        b33 b33Var = this.z0;
        if (arrayList.size() > 0) {
            ((pn5) ((g76) arrayList.get(0)).X).getClass();
            pf1.a("Check failed");
        }
        try {
            b33Var.getClass();
            Trace.beginSection("Compose:insertMovableContent");
            try {
                try {
                    b33Var.F(arrayList);
                    b33Var.j();
                } catch (Throwable th) {
                    b33Var.a();
                    throw th;
                }
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th2) {
            try {
                if (!wq5Var.X.g()) {
                    fe7 fe7Var = this.y0;
                    try {
                        fe7Var.g(wq5Var, b33Var.C());
                        fe7Var.b();
                        fe7Var.a();
                    } catch (Throwable th3) {
                        fe7Var.a();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                a();
                throw th4;
            }
        }
    }

    public final fu3 s(zb7 zb7Var, Object obj) {
        fg1 fg1Var;
        int i = zb7Var.b;
        if ((i & 2) != 0) {
            zb7Var.b = i | 4;
        }
        w23 w23Var = zb7Var.c;
        if (w23Var == null || !w23Var.a()) {
            return fu3.X;
        }
        o78 o78Var = this.j0;
        o78Var.getClass();
        w23 w23Var2 = zb7Var.c;
        if (w23Var2 != null && o78Var.g(o32.p(w23Var2))) {
            if (zb7Var.d == null) {
                return fu3.X;
            }
            fu3 fu3VarT = t(zb7Var, w23Var, obj);
            if (fu3VarT != fu3.X) {
                this.x0.A();
            }
            return fu3VarT;
        }
        synchronized (this.h0) {
            fg1Var = this.v0;
        }
        if (fg1Var != null) {
            b33 b33Var = fg1Var.z0;
            if (b33Var.G && b33Var.g0(zb7Var, obj)) {
                return fu3.h0;
            }
        }
        return fu3.X;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c9 A[Catch: all -> 0x0044, EDGE_INSN: B:79:0x00c9->B:64:0x00c9 BREAK  A[LOOP:0: B:48:0x008a->B:60:0x00c1], EDGE_INSN: B:80:0x00c9->B:64:0x00c9 BREAK  A[LOOP:0: B:48:0x008a->B:60:0x00c1], TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fu3 t(zb7 zb7Var, w23 w23Var, Object obj) {
        synchronized (this.h0) {
            try {
                fg1 fg1Var = this.v0;
                fg1 fg1Var2 = null;
                if (fg1Var != null) {
                    o78 o78Var = this.j0;
                    int i = this.w0;
                    if (o78Var.k0) {
                        pf1.a("Writer is active");
                    }
                    if (i < 0 || i >= o78Var.Y) {
                        pf1.a("Invalid group index");
                    }
                    w23 w23VarP = o32.p(w23Var);
                    if (o78Var.g(w23VarP)) {
                        int i2 = o78Var.X[(i * 5) + 3] + i;
                        int i3 = w23VarP.a;
                        if (i > i3 || i3 >= i2) {
                            fg1Var = null;
                        }
                        fg1Var2 = fg1Var;
                    }
                }
                if (fg1Var2 == null) {
                    b33 b33Var = this.z0;
                    if (b33Var.G && b33Var.g0(zb7Var, obj)) {
                        return fu3.h0;
                    }
                    if (obj == null) {
                        this.r0.m(zb7Var, s57.r0);
                    } else {
                        boolean z = obj instanceof j12;
                        tq5 tq5Var = this.r0;
                        if (z) {
                            Object objG = tq5Var.g(zb7Var);
                            if (objG == null) {
                                q42.j(this.r0, zb7Var, obj);
                            } else if (objG instanceof uq5) {
                                uq5 uq5Var = (uq5) objG;
                                Object[] objArr = uq5Var.b;
                                long[] jArr = uq5Var.a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    loop0: while (true) {
                                        long j = jArr[i4];
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                                            for (int i6 = 0; i6 < i5; i6++) {
                                                if ((255 & j) < 128 && objArr[(i4 << 3) + i6] == s57.r0) {
                                                    break loop0;
                                                }
                                                j >>= 8;
                                            }
                                            if (i5 != 8) {
                                                break;
                                            }
                                            if (i4 == length) {
                                                break;
                                            }
                                            i4++;
                                        }
                                    }
                                    q42.j(this.r0, zb7Var, obj);
                                }
                            } else if (objG == s57.r0) {
                            }
                        } else {
                            tq5Var.m(zb7Var, s57.r0);
                        }
                    }
                }
                if (fg1Var2 != null) {
                    return fg1Var2.t(zb7Var, w23Var, obj);
                }
                this.X.l(this);
                return this.z0.G ? fu3.Z : fu3.Y;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u(Object obj) {
        Object objG = this.k0.g(obj);
        if (objG == null) {
            return;
        }
        boolean z = objG instanceof uq5;
        fu3 fu3Var = fu3.h0;
        tq5 tq5Var = this.q0;
        if (!z) {
            zb7 zb7Var = (zb7) objG;
            if (zb7Var.c(obj) != fu3Var || (obj instanceof j12)) {
                return;
            }
            q42.j(tq5Var, obj, zb7Var);
            return;
        }
        uq5 uq5Var = (uq5) objG;
        Object[] objArr = uq5Var.b;
        long[] jArr = uq5Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        zb7 zb7Var2 = (zb7) objArr[(i << 3) + i3];
                        if (zb7Var2.c(obj) == fu3Var && !(obj instanceof j12)) {
                            q42.j(tq5Var, obj, zb7Var2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v(Set set) {
        boolean z = set instanceof mp7;
        tq5 tq5Var = this.n0;
        tq5 tq5Var2 = this.k0;
        if (z) {
            uq5 uq5Var = ((mp7) set).X;
            Object[] objArr = uq5Var.b;
            long[] jArr = uq5Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (tq5Var2.c(obj) || tq5Var.c(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                        if (i == length) {
                            break;
                        }
                        i++;
                    }
                }
            }
        } else {
            for (Object obj2 : set) {
                if (tq5Var2.c(obj2) || tq5Var.c(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean w() {
        synchronized (this.h0) {
            t96 t96Var = this.u0;
            boolean z = false;
            if (t96Var != null && (t96Var.h.get() != v96.i0 || t96Var.i != jl8.d())) {
                AtomicReference atomicReference = t96Var.h;
                v96 v96Var = v96.j0;
                v96 v96Var2 = v96.h0;
                while (!atomicReference.compareAndSet(v96Var, v96Var2) && atomicReference.get() == v96Var) {
                }
                t96Var.l.X.a(9);
                return false;
            }
            n();
            try {
                tq5 tq5Var = this.r0;
                this.r0 = q42.q();
                try {
                    b33 b33Var = this.z0;
                    t38 t38Var = this.t0;
                    h26 h26Var = b33Var.e.w;
                    if (!h26Var.X()) {
                        pf1.a("Expected applyChanges() to have been called");
                    }
                    if (tq5Var.e > 0 || !b33Var.s.isEmpty()) {
                        b33Var.Q = t38Var;
                        try {
                            b33Var.o(tq5Var, null);
                            b33Var.Q = null;
                            z = !h26Var.X();
                        } catch (Throwable th) {
                            b33Var.Q = null;
                            throw th;
                        }
                    }
                    if (!z) {
                        o();
                    }
                    return z;
                } catch (Throwable th2) {
                    this.r0 = tq5Var;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.i0.X.g()) {
                        fe7 fe7Var = this.y0;
                        try {
                            fe7Var.g(this.i0, this.z0.C());
                            fe7Var.b();
                            fe7Var.a();
                        } catch (Throwable th4) {
                            fe7Var.a();
                            throw th4;
                        }
                    }
                    throw th3;
                } catch (Throwable th5) {
                    a();
                    throw th5;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.Set[]] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object[]] */
    public final void x(mp7 mp7Var) {
        mp7 mp7Var2;
        while (true) {
            Object obj = this.Z.get();
            if (obj == null || obj.equals(rw.v)) {
                mp7Var2 = mp7Var;
            } else if (obj instanceof Set) {
                mp7Var2 = new Set[]{obj, mp7Var};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.Z).toString());
                }
                Set[] setArr = (Set[]) obj;
                int length = setArr.length;
                ?? CopyOf = Arrays.copyOf(setArr, length + 1);
                CopyOf[length] = mp7Var;
                mp7Var2 = CopyOf;
            }
            AtomicReference atomicReference = this.Z;
            while (!atomicReference.compareAndSet(obj, mp7Var2)) {
                if (atomicReference.get() != obj) {
                    break;
                }
            }
            if (obj == null) {
                synchronized (this.h0) {
                    o();
                }
                return;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(Object obj) {
        zb7 zb7VarA;
        int i;
        boolean z;
        int i2;
        b33 b33Var = this.z0;
        if (b33Var.A <= 0 && (zb7VarA = b33Var.A()) != null) {
            zb7VarA.f();
            if ((zb7VarA.b & 32) == 0) {
                hq5 hq5Var = zb7VarA.f;
                if (hq5Var == null) {
                    hq5Var = new hq5();
                    zb7VarA.f = hq5Var;
                }
                int i3 = zb7VarA.e;
                int iC = hq5Var.c(obj);
                if (iC < 0) {
                    iC = ~iC;
                    i = -1;
                } else {
                    i = hq5Var.c[iC];
                }
                hq5Var.b[iC] = obj;
                hq5Var.c[iC] = i3;
                z = i == zb7VarA.e;
            }
            this.x0.A();
            if (z) {
                return;
            }
            if (obj instanceof zj8) {
                ((zj8) obj).g(1);
            }
            q42.j(this.k0, obj, zb7VarA);
            if (obj instanceof j12) {
                j12 j12Var = (j12) obj;
                i12 i12VarI = j12Var.i();
                tq5 tq5Var = this.n0;
                q42.U(tq5Var, obj);
                hq5 hq5Var2 = i12VarI.e;
                Object[] objArr = hq5Var2.b;
                long[] jArr = hq5Var2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    yj8 yj8Var = (yj8) objArr[(i4 << 3) + i7];
                                    i2 = i5;
                                    if (yj8Var instanceof zj8) {
                                        ((zj8) yj8Var).g(1);
                                    }
                                    q42.j(tq5Var, yj8Var, obj);
                                } else {
                                    i2 = i5;
                                }
                                j >>= i2;
                                i7++;
                                i5 = i2;
                            }
                            if (i6 != i5) {
                                break;
                            } else if (i4 == length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                Object obj2 = i12VarI.f;
                tq5 tq5Var2 = zb7VarA.g;
                if (tq5Var2 == null) {
                    tq5Var2 = new tq5();
                    zb7VarA.g = tq5Var2;
                }
                tq5Var2.m(j12Var, obj2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(Object obj) {
        synchronized (this.h0) {
            try {
                u(obj);
                Object objG = this.n0.g(obj);
                if (objG != null) {
                    if (objG instanceof uq5) {
                        uq5 uq5Var = (uq5) objG;
                        Object[] objArr = uq5Var.b;
                        long[] jArr = uq5Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            u((j12) objArr[(i << 3) + i3]);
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
                    } else {
                        u((j12) objG);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
