package defpackage;

import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ue implements dn2 {
    public static final int[] q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] r = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] s;
    public static final byte[] t;
    public final g32 b;
    public boolean c;
    public long d;
    public int e;
    public int f;
    public int h;
    public long i;
    public fn2 j;
    public vc9 k;
    public vc9 l;
    public ht7 m;
    public boolean n;
    public long o;
    public boolean p;
    public final byte[] a = new byte[1];
    public int g = -1;

    static {
        String str = ao9.a;
        Charset charset = StandardCharsets.UTF_8;
        s = "#!AMR\n".getBytes(charset);
        t = "#!AMR-WB\n".getBytes(charset);
    }

    public ue() {
        g32 g32Var = new g32();
        this.b = g32Var;
        this.l = g32Var;
    }

    @Override // defpackage.dn2
    public final boolean b(en2 en2Var) {
        return h(en2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00e8 A[PHI: r4
      0x00e8: PHI (r4v1 en2) = (r4v0 en2), (r4v6 en2) binds: [B:52:0x00e6, B:55:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    @Override // defpackage.dn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(en2 en2Var, nk nkVar) throws m86 {
        en2 en2Var2;
        int iC;
        this.k.getClass();
        String str = ao9.a;
        if (en2Var.getPosition() == 0 && !h(en2Var)) {
            throw m86.a(null, "Could not find AMR header.");
        }
        if (!this.p) {
            this.p = true;
            boolean z = this.c;
            String str2 = z ? "audio/amr-wb" : "audio/amr";
            String str3 = z ? "audio/amr-wb" : "audio/3gpp";
            int i = z ? 16000 : 8000;
            int i2 = z ? r[8] : q[7];
            vc9 vc9Var = this.k;
            ix2 ix2Var = new ix2();
            ix2Var.m = tj5.k(str2);
            ix2Var.n = tj5.k(str3);
            ix2Var.o = i2;
            ix2Var.F = 1;
            ix2Var.G = i;
            fo0.v(ix2Var, vc9Var);
        }
        int i3 = 0;
        if (this.f == 0) {
            try {
                int iG = g(en2Var);
                this.e = iG;
                this.f = iG;
                int i4 = this.g;
                if (i4 == -1) {
                    en2Var.getPosition();
                    iG = this.e;
                    this.g = iG;
                    i4 = iG;
                }
                if (i4 == iG) {
                    this.h++;
                }
                ht7 ht7Var = this.m;
                if (ht7Var instanceof uo3) {
                    uo3 uo3Var = (uo3) ht7Var;
                    long j = this.i + this.d + 20000;
                    long position = en2Var.getPosition() + this.e;
                    sx4 sx4Var = uo3Var.b;
                    int i5 = sx4Var.b;
                    if (i5 == 0 || j - sx4Var.d(i5 - 1) >= 100000) {
                        sx4 sx4Var2 = uo3Var.a;
                        sx4 sx4Var3 = uo3Var.b;
                        if (sx4Var3.b == 0 && j > 0) {
                            sx4Var2.a(0L);
                            sx4Var3.a(0L);
                        }
                        sx4Var2.a(position);
                        sx4Var3.a(j);
                    }
                    if (this.n && Math.abs(this.o - j) < 20000) {
                        this.n = false;
                        this.l = this.k;
                    }
                }
                en2Var2 = en2Var;
                iC = this.l.c(en2Var2, this.f, true);
            } catch (EOFException unused) {
                en2Var2 = en2Var;
            }
            if (iC != -1) {
                i3 = -1;
            } else {
                int i6 = this.f - iC;
                this.f = i6;
                if (i6 <= 0) {
                    this.l.a(this.d + this.i, 1, this.e, 0, null);
                    this.d += 20000;
                }
            }
        } else {
            en2Var2 = en2Var;
            iC = this.l.c(en2Var2, this.f, true);
            if (iC != -1) {
            }
        }
        en2Var2.f();
        if (this.m == null) {
            h70 h70Var = new h70(-9223372036854775807L);
            this.m = h70Var;
            this.j.H(h70Var);
        }
        if (i3 == -1) {
            ht7 ht7Var2 = this.m;
            if (ht7Var2 instanceof uo3) {
                long j2 = this.i + this.d;
                ((uo3) ht7Var2).c = j2;
                this.j.H(ht7Var2);
                this.k.d(j2);
            }
        }
        return i3;
    }

    @Override // defpackage.dn2
    public final void d(long j, long j2) {
        this.d = 0L;
        this.e = 0;
        this.f = 0;
        this.o = j2;
        ht7 ht7Var = this.m;
        if (!(ht7Var instanceof uo3)) {
            if (j == 0 || !(ht7Var instanceof li1)) {
                this.i = 0L;
                return;
            } else {
                this.i = (Math.max(0L, j - ((li1) ht7Var).b) * 8000000) / r7.e;
                return;
            }
        }
        uo3 uo3Var = (uo3) ht7Var;
        sx4 sx4Var = uo3Var.b;
        long jD = sx4Var.b == 0 ? -9223372036854775807L : sx4Var.d(ao9.b(uo3Var.a, j));
        this.i = jD;
        if (Math.abs(this.o - jD) < 20000) {
            return;
        }
        this.n = true;
        this.l = this.b;
    }

    @Override // defpackage.dn2
    public final void f(fn2 fn2Var) {
        this.j = fn2Var;
        vc9 vc9VarE = fn2Var.E(0, 1);
        this.k = vc9VarE;
        this.l = vc9VarE;
        fn2Var.r();
    }

    public final int g(en2 en2Var) throws m86 {
        boolean z;
        en2Var.v();
        byte[] bArr = this.a;
        en2Var.z(bArr, 0, 1);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw m86.a(null, "Invalid padding bits for frame header " + ((int) b));
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (((z = this.c) && (i < 10 || i > 13)) || (!z && (i < 12 || i > 14)))) {
            return z ? r[i] : q[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw m86.a(null, sb.toString());
    }

    public final boolean h(en2 en2Var) {
        en2Var.v();
        byte[] bArr = s;
        byte[] bArr2 = new byte[bArr.length];
        en2Var.z(bArr2, 0, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.c = false;
            en2Var.w(bArr.length);
            return true;
        }
        en2Var.v();
        byte[] bArr3 = t;
        byte[] bArr4 = new byte[bArr3.length];
        en2Var.z(bArr4, 0, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.c = true;
        en2Var.w(bArr3.length);
        return true;
    }

    @Override // defpackage.dn2
    public final void a() {
    }
}
