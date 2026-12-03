package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ig9 {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(vc9 vc9Var, uc9 uc9Var) {
        if (this.c > 0) {
            vc9Var.a(this.d, this.e, this.f, this.g, uc9Var);
            this.c = 0;
        }
    }

    public final void b(vc9 vc9Var, long j, int i, int i2, int i3, uc9 uc9Var) {
        w02.K("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(vc9Var, uc9Var);
            }
        }
    }

    public final void c(en2 en2Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        en2Var.z(bArr, 0, 10);
        en2Var.v();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                i = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i == 0) {
            return;
        }
        this.b = true;
    }
}
