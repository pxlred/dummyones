package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class yn8 {
    public vc9 b;
    public fn2 c;
    public py5 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final ny5 a = new ny5((byte) 0);
    public ya4 j = new ya4();

    public void a(long j) {
        this.g = j;
    }

    public long b(i86 i86Var) {
        byte[] bArr = i86Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            i86Var.O(4);
            i86Var.I();
        }
        int iR = i52.R(i, i86Var);
        i86Var.N(0);
        return iR;
    }

    public abstract boolean c(i86 i86Var, long j, ya4 ya4Var);

    public void d(boolean z) {
        if (z) {
            this.j = new ya4();
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}
