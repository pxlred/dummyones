package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p3 implements dn2 {
    public final q3 a = new q3("audio/ac3");
    public final i86 b = new i86(2786);
    public boolean c;

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) throws EOFException, InterruptedIOException {
        aw1 aw1Var;
        int iQ;
        i86 i86Var = new i86(10);
        int i = 0;
        while (true) {
            aw1Var = (aw1) en2Var;
            aw1Var.l(i86Var.a, 0, 10, false);
            i86Var.N(0);
            if (i86Var.D() != 4801587) {
                break;
            }
            i86Var.O(3);
            int iZ = i86Var.z();
            i += iZ + 10;
            aw1Var.a(iZ, false);
        }
        aw1Var.j0 = 0;
        aw1Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            aw1Var.l(i86Var.a, 0, 6, false);
            i86Var.N(0);
            if (i86Var.H() != 2935) {
                aw1Var.j0 = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                aw1Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = i86Var.a;
                if (bArr.length < 6) {
                    iQ = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iQ = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b = bArr[4];
                    iQ = sg0.Q((b & 192) >> 6, b & 63);
                }
                if (iQ == -1) {
                    break;
                }
                aw1Var.a(iQ - 6, false);
            }
        }
        return false;
    }

    @Override // defpackage.dn2
    public final int c(en2 en2Var, nk nkVar) {
        i86 i86Var = this.b;
        int i = en2Var.read(i86Var.a, 0, 2786);
        if (i == -1) {
            return -1;
        }
        i86Var.N(0);
        i86Var.M(i);
        boolean z = this.c;
        q3 q3Var = this.a;
        if (!z) {
            q3Var.o = 0L;
            this.c = true;
        }
        q3Var.b(i86Var);
        return 0;
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.a.g(fn2Var, new pg9(0, 1));
        fn2Var.r();
        fn2Var.H(new h70(-9223372036854775807L));
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
