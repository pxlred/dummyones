package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iu3 extends i05 {
    public final be6 d;

    public iu3(be6 be6Var) {
        super(be6Var.b, be6Var.c, (byte) 0);
        this.d = be6Var;
    }

    @Override // defpackage.i05
    public final byte[] c() {
        byte[] bArrC = this.d.c();
        int i = this.b * this.c;
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) (255 - (bArrC[i2] & 255));
        }
        return bArr;
    }

    @Override // defpackage.i05
    public final byte[] d(int i, byte[] bArr) {
        byte[] bArrD = this.d.d(i, bArr);
        for (int i2 = 0; i2 < this.b; i2++) {
            bArrD[i2] = (byte) (255 - (bArrD[i2] & 255));
        }
        return bArrD;
    }
}
