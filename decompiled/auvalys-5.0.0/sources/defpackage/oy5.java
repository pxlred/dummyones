package defpackage;

import java.io.EOFException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oy5 {
    public short a;
    public long b;
    public short c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final i86 g = new i86(255);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int, short] */
    public final boolean a(en2 en2Var, boolean z) throws m86, EOFException {
        boolean zL;
        boolean zL2;
        this.a = (short) 0;
        this.b = 0L;
        this.c = (short) 0;
        this.d = 0;
        this.e = 0;
        i86 i86Var = this.g;
        i86Var.K(27);
        try {
            zL = en2Var.l(i86Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            zL = false;
        }
        if (zL && i86Var.C() == 1332176723) {
            if (i86Var.A() == 0) {
                this.a = i86Var.A();
                this.b = i86Var.p();
                i86Var.r();
                i86Var.r();
                i86Var.r();
                ?? A = i86Var.A();
                this.c = A;
                this.d = A + 27;
                i86Var.K(A);
                try {
                    zL2 = en2Var.l(i86Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    zL2 = false;
                }
                if (zL2) {
                    for (int i = 0; i < this.c; i++) {
                        int iA = i86Var.A();
                        this.f[i] = iA;
                        this.e += iA;
                    }
                    return true;
                }
            } else if (!z) {
                throw m86.b("unsupported bit stream revision");
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r10 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (r9.getPosition() >= r10) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r9.p(1) == (-1)) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(en2 en2Var, long j) {
        boolean zL;
        w02.A(en2Var.getPosition() == en2Var.m());
        i86 i86Var = this.g;
        i86Var.K(4);
        while (true) {
            if (j != -1 && en2Var.getPosition() + 4 >= j) {
                break;
            }
            try {
                zL = en2Var.l(i86Var.a, 0, 4, true);
            } catch (EOFException unused) {
                zL = false;
            }
            if (!zL) {
                break;
            }
            i86Var.N(0);
            if (i86Var.C() == 1332176723) {
                en2Var.v();
                return true;
            }
            en2Var.w(1);
        }
    }
}
