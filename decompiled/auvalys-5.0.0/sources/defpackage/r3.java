package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r3 implements dn2 {
    public final q3 a = new q3((byte) 1, 0, null, "audio/ac4");
    public final i86 b = new i86(16384);
    public boolean c;

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) throws EOFException, InterruptedIOException {
        aw1 aw1Var;
        int i;
        i86 i86Var = new i86(10);
        int i2 = 0;
        while (true) {
            aw1Var = (aw1) en2Var;
            aw1Var.l(i86Var.a, 0, 10, false);
            i86Var.N(0);
            if (i86Var.D() != 4801587) {
                break;
            }
            i86Var.O(3);
            int iZ = i86Var.z();
            i2 += iZ + 10;
            aw1Var.a(iZ, false);
        }
        aw1Var.j0 = 0;
        aw1Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            aw1Var.l(i86Var.a, 0, 7, false);
            i86Var.N(0);
            int iH = i86Var.H();
            if (iH == 44096 || iH == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = i86Var.a;
                if (bArr.length < 7) {
                    i = -1;
                } else {
                    int i6 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i6 == 65535) {
                        i6 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i5 = 4;
                    }
                    if (iH == 44097) {
                        i5 += 2;
                    }
                    i = i6 + i5;
                }
                if (i == -1) {
                    break;
                }
                aw1Var.a(i - 7, false);
            } else {
                aw1Var.j0 = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                aw1Var.a(i4, false);
                i3 = 0;
            }
        }
        return false;
    }

    @Override // defpackage.dn2
    public final int c(en2 en2Var, nk nkVar) {
        i86 i86Var = this.b;
        int i = en2Var.read(i86Var.a, 0, 16384);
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
