package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ta implements dn2 {
    public final i86 c;
    public final bv0 d;
    public fn2 e;
    public long f;
    public boolean h;
    public boolean i;
    public final ua a = new ua(0, null, "audio/mp4a-latm", true);
    public final i86 b = new i86(2048);
    public long g = -1;

    public ta() {
        i86 i86Var = new i86(10);
        this.c = i86Var;
        byte[] bArr = i86Var.a;
        this.d = new bv0(bArr.length, bArr);
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) throws EOFException, InterruptedIOException {
        i86 i86Var;
        int i = 0;
        while (true) {
            i86Var = this.c;
            en2Var.z(i86Var.a, 0, 10);
            i86Var.N(0);
            if (i86Var.D() != 4801587) {
                break;
            }
            i86Var.O(3);
            int iZ = i86Var.z();
            i += iZ + 10;
            en2Var.n(iZ);
        }
        en2Var.v();
        en2Var.n(i);
        if (this.g == -1) {
            this.g = i;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = i;
        do {
            aw1 aw1Var = (aw1) en2Var;
            aw1Var.l(i86Var.a, 0, 2, false);
            i86Var.N(0);
            if ((i86Var.H() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                aw1Var.l(i86Var.a, 0, 4, false);
                bv0 bv0Var = this.d;
                bv0Var.m(14);
                int iG = bv0Var.g(13);
                if (iG <= 6) {
                    i4++;
                    aw1Var.j0 = 0;
                    aw1Var.a(i4, false);
                } else {
                    aw1Var.a(iG - 6, false);
                    i3 += iG;
                }
            } else {
                i4++;
                aw1Var.j0 = 0;
                aw1Var.a(i4, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i4 - i < 8192);
        return false;
    }

    @Override // defpackage.dn2
    public final int c(en2 en2Var, nk nkVar) {
        this.e.getClass();
        en2Var.f();
        i86 i86Var = this.b;
        int i = en2Var.read(i86Var.a, 0, 2048);
        boolean z = i == -1;
        if (!this.i) {
            this.e.H(new h70(-9223372036854775807L));
            this.i = true;
        }
        if (z) {
            return -1;
        }
        i86Var.N(0);
        i86Var.M(i);
        boolean z2 = this.h;
        ua uaVar = this.a;
        if (!z2) {
            uaVar.u = this.f;
            this.h = true;
        }
        uaVar.b(i86Var);
        return 0;
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        this.h = false;
        this.a.d();
        this.f = j2;
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.e = fn2Var;
        this.a.g(fn2Var, new pg9(0, 1));
        fn2Var.r();
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
