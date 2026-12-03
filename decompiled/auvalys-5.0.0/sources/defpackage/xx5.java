package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xx5 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final boolean j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final int q;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public xx5(wx5 wx5Var) {
        int iG;
        int iG2;
        boolean zF;
        ?? r8;
        boolean zF2;
        boolean zF3;
        boolean zF4;
        boolean zF5;
        byte bG;
        byte bG2;
        byte bG3;
        boolean zF6;
        int i = wx5Var.a;
        ByteBuffer byteBuffer = wx5Var.b;
        boolean zF7 = true;
        w02.A(i == 1);
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        bv0 bv0Var = new bv0(iRemaining, bArr);
        this.g = bv0Var.g(3);
        bv0Var.n();
        boolean zF8 = bv0Var.f();
        this.a = zF8;
        if (zF8) {
            iG2 = bv0Var.g(5);
            this.b = false;
            this.j = false;
            r8 = 0;
            iG = 0;
        } else {
            if (bv0Var.f()) {
                bv0Var.o(64);
                if (bv0Var.f()) {
                    int i2 = 0;
                    while (!bv0Var.f()) {
                        i2++;
                    }
                    if (i2 < 32) {
                        bv0Var.o(i2);
                    }
                }
                boolean zF9 = bv0Var.f();
                this.b = zF9;
                if (zF9) {
                    bv0Var.o(47);
                }
            } else {
                this.b = false;
            }
            this.j = bv0Var.f();
            int iG3 = bv0Var.g(5);
            int iG4 = 0;
            int i3 = 0;
            boolean z = false;
            iG = 0;
            while (i3 <= iG3) {
                bv0Var.o(12);
                if (i3 == 0) {
                    iG4 = bv0Var.g(5);
                    zF = z;
                    if (iG4 > 7) {
                        zF = bv0Var.f();
                    }
                } else {
                    zF = z;
                    if (bv0Var.g(5) > 7) {
                        bv0Var.n();
                        zF = z;
                    }
                }
                if (this.b) {
                    bv0Var.n();
                }
                if (this.j && bv0Var.f()) {
                    if (i3 == 0) {
                        iG = bv0Var.g(4);
                    } else {
                        bv0Var.o(4);
                    }
                }
                i3++;
                z = zF;
            }
            iG2 = iG4;
            r8 = z;
        }
        int iG5 = bv0Var.g(4);
        int iG6 = bv0Var.g(4);
        bv0Var.o(iG5 + 1);
        bv0Var.o(iG6 + 1);
        if (this.a) {
            this.c = false;
            zF2 = false;
        } else {
            zF2 = bv0Var.f();
            this.c = zF2;
        }
        if (zF2) {
            bv0Var.o(4);
            bv0Var.o(3);
        }
        bv0Var.o(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            bv0Var.o(4);
            boolean zF10 = bv0Var.f();
            if (zF10) {
                bv0Var.o(2);
            }
            if (bv0Var.f()) {
                this.d = true;
                zF3 = true;
            } else {
                zF3 = bv0Var.f();
                this.d = zF3;
            }
            if (!zF3 || bv0Var.f()) {
                this.e = true;
            } else {
                this.e = bv0Var.f();
            }
            if (zF10) {
                this.f = bv0Var.g(3) + 1;
            } else {
                this.f = 0;
            }
        }
        this.h = iG2;
        this.i = r8;
        this.k = iG;
        bv0Var.o(3);
        boolean zF11 = bv0Var.f();
        this.l = zF11;
        if (this.g == 2 && zF11) {
            zF4 = bv0Var.f();
            this.m = zF4;
        } else {
            this.m = false;
            zF4 = false;
        }
        if (this.g != 1) {
            zF5 = bv0Var.f();
            this.n = zF5;
        } else {
            this.n = false;
            zF5 = false;
        }
        if (bv0Var.f()) {
            bG2 = (byte) bv0Var.g(8);
            bG3 = (byte) bv0Var.g(8);
            bG = (byte) bv0Var.g(8);
        } else {
            bG = 0;
            bG2 = 0;
            bG3 = 0;
        }
        if (zF5) {
            bv0Var.n();
            this.o = false;
            this.p = false;
            this.q = 0;
        } else if (bG2 == 1 && bG3 == 13 && bG == 0) {
            this.o = false;
            this.p = false;
            this.q = 0;
        } else {
            bv0Var.n();
            int i4 = this.g;
            if (i4 == 0) {
                this.o = true;
                this.p = true;
                zF6 = true;
            } else if (i4 == 1) {
                this.o = false;
                this.p = false;
                zF6 = false;
                zF7 = false;
            } else {
                if (zF4) {
                    zF7 = bv0Var.f();
                    this.o = zF7;
                    if (zF7) {
                        zF6 = bv0Var.f();
                        this.p = zF6;
                    } else {
                        this.p = false;
                    }
                } else {
                    this.o = true;
                    this.p = false;
                }
                zF6 = false;
            }
            if (zF7 && zF6) {
                this.q = bv0Var.g(2);
            } else {
                this.q = 0;
            }
        }
        bv0Var.n();
    }
}
