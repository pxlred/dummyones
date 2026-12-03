package defpackage;

import android.util.Pair;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sw9 implements dn2 {
    public fn2 a;
    public vc9 b;
    public qw9 e;
    public int c = 0;
    public long d = -1;
    public int f = -1;
    public long g = -1;

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        return rw.B(en2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0211, code lost:
    
        if (r9 != 65534) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0238  */
    @Override // defpackage.dn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(en2 en2Var, nk nkVar) throws m86 {
        byte[] bArr;
        int i;
        this.b.getClass();
        String str = ao9.a;
        int i2 = this.c;
        int iX = 4;
        if (i2 == 0) {
            w02.L(en2Var.getPosition() == 0);
            int i3 = this.f;
            if (i3 != -1) {
                en2Var.w(i3);
                this.c = 4;
                return 0;
            }
            if (!rw.B(en2Var)) {
                throw m86.a(null, "Unsupported or unrecognized wav file type.");
            }
            en2Var.w((int) (en2Var.m() - en2Var.getPosition()));
            this.c = 1;
            return 0;
        }
        long jP = -1;
        if (i2 == 1) {
            i86 i86Var = new i86(8);
            as3 as3VarA = as3.a(en2Var, i86Var);
            if (as3VarA.X != 1685272116) {
                en2Var.v();
            } else {
                en2Var.n(8);
                i86Var.N(0);
                en2Var.z(i86Var.a, 0, 8);
                jP = i86Var.p();
                en2Var.w(((int) as3VarA.Y) + 8);
            }
            this.d = jP;
            this.c = 2;
            return 0;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    w57.m();
                    return 0;
                }
                w02.L(this.g != -1);
                long position = this.g - en2Var.getPosition();
                qw9 qw9Var = this.e;
                qw9Var.getClass();
                return qw9Var.b(en2Var, position) ? -1 : 0;
            }
            en2Var.v();
            as3 as3VarD0 = rw.d0(1684108385, en2Var, new i86(8));
            en2Var.w(8);
            Pair pairCreate = Pair.create(Long.valueOf(en2Var.getPosition()), Long.valueOf(as3VarD0.Y));
            this.f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j = this.d;
            if (j != -1 && jLongValue == 4294967295L) {
                jLongValue = j;
            }
            this.g = this.f + jLongValue;
            long jF = en2Var.f();
            if (jF != -1 && this.g > jF) {
                r55.p0("WavExtractor", "Data exceeds input length: " + this.g + ", " + jF);
                this.g = jF;
            }
            qw9 qw9Var2 = this.e;
            qw9Var2.getClass();
            qw9Var2.c(this.f, this.g);
            this.c = 4;
            return 0;
        }
        i86 i86Var2 = new i86(16);
        long j2 = rw.d0(1718449184, en2Var, i86Var2).Y;
        w02.L(j2 >= 16);
        en2Var.z(i86Var2.a, 0, 16);
        i86Var2.N(0);
        int iT = i86Var2.t();
        int iT2 = i86Var2.t();
        int iS = i86Var2.s();
        i86Var2.s();
        int iT3 = i86Var2.t();
        int iT4 = i86Var2.t();
        int i4 = ((int) j2) - 16;
        if (i4 > 0) {
            bArr = new byte[i4];
            en2Var.z(bArr, 0, i4);
            if (iT == 65534 && i4 == 24) {
                i86 i86Var3 = new i86(bArr);
                i86Var3.t();
                int iT5 = i86Var3.t();
                if (iT5 != 0 && iT5 != iT4) {
                    throw m86.b("validBits ( " + iT5 + ")  != bitsPerSample( " + iT4 + ") are not supported");
                }
                int iS2 = i86Var3.s();
                if ((iS2 >> 18) != 0) {
                    throw m86.b("invalid channel mask " + iS2);
                }
                if (iS2 != 0 && Integer.bitCount(iS2) != iT2) {
                    throw m86.b("invalid number of channels (" + Integer.bitCount(iS2) + ") in channel mask " + iS2);
                }
                iT = i86Var3.t();
                byte[] bArr2 = new byte[14];
                i86Var3.k(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, rw.H) && !Arrays.equals(bArr2, rw.I)) {
                    throw m86.b("invalid wav format extension guid");
                }
            }
        } else {
            bArr = ao9.b;
        }
        en2Var.w((int) (en2Var.m() - en2Var.getPosition()));
        j86 j86Var = new j86();
        j86Var.a = iT2;
        j86Var.b = iS;
        j86Var.c = iT3;
        j86Var.d = iT4;
        j86Var.e = bArr;
        if (iT == 17) {
            this.e = new pw9(this.a, this.b, j86Var);
        } else if (iT == 6) {
            this.e = new rw9(this.a, this.b, j86Var, "audio/g711-alaw", -1);
        } else if (iT == 7) {
            this.e = new rw9(this.a, this.b, j86Var, "audio/g711-mlaw", -1);
        } else if (iT == 1) {
            iX = ao9.x(iT4, ByteOrder.LITTLE_ENDIAN);
            i = iX;
            if (i == 0) {
                throw m86.b("Unsupported WAV format type: " + iT);
            }
            this.e = new rw9(this.a, this.b, j86Var, "audio/raw", i);
        } else {
            if (iT == 3) {
                if (iT4 == 32) {
                    i = iX;
                }
                if (i == 0) {
                }
            }
            i = 0;
            if (i == 0) {
            }
        }
        this.c = 3;
        return 0;
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        this.c = j == 0 ? 0 : 4;
        qw9 qw9Var = this.e;
        if (qw9Var != null) {
            qw9Var.a(j2);
        }
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.a = fn2Var;
        this.b = fn2Var.E(0, 1);
        fn2Var.r();
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
