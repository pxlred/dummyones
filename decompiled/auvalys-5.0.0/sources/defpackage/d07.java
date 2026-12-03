package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d07 {
    public final /* synthetic */ byte a;
    public final ta9 b;
    public final i86 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public d07(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ta9(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new i86();
                break;
            default:
                this.b = new ta9(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new i86();
                break;
        }
    }

    public static int b(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static long c(i86 i86Var) {
        int i = i86Var.b;
        if (i86Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        i86Var.k(bArr, 0, 9);
        i86Var.N(i);
        byte b = bArr[0];
        if ((b & 196) != 68) {
            return -9223372036854775807L;
        }
        byte b2 = bArr[2];
        if ((b2 & 4) != 4) {
            return -9223372036854775807L;
        }
        byte b3 = bArr[4];
        if ((b3 & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return -9223372036854775807L;
        }
        long j = b;
        long j2 = b2;
        return ((j2 & 3) << 13) | ((bArr[1] & 255) << 20) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | (((j2 & 248) >> 3) << 15) | ((bArr[3] & 255) << 5) | ((b3 & 248) >> 3);
    }

    public final void a(en2 en2Var) {
        byte b = this.a;
        i86 i86Var = this.c;
        switch (b) {
            case 0:
                byte[] bArr = ao9.b;
                i86Var.L(bArr.length, bArr);
                this.d = true;
                en2Var.v();
                break;
            default:
                byte[] bArr2 = ao9.b;
                i86Var.L(bArr2.length, bArr2);
                this.d = true;
                en2Var.v();
                break;
        }
    }
}
