package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class i05 {
    public final /* synthetic */ byte a;
    public final int b;
    public final int c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i05(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (byte) 1);
        this.a = (byte) 1;
    }

    public void a(h21 h21Var, ps psVar, r78 r78Var, fe7 fe7Var, g26 g26Var) {
        r78Var.a(h21Var.j(0));
    }

    public w23 b(h21 h21Var) {
        return null;
    }

    public abstract byte[] c();

    public abstract byte[] d(int i, byte[] bArr);

    public final String toString() {
        switch (this.a) {
            case 0:
                int i = this.b;
                byte[] bArrD = new byte[i];
                int i2 = this.c;
                StringBuilder sb = new StringBuilder((i + 1) * i2);
                for (int i3 = 0; i3 < i2; i3++) {
                    bArrD = d(i3, bArrD);
                    for (int i4 = 0; i4 < i; i4++) {
                        int i5 = bArrD[i4] & 255;
                        sb.append(i5 < 64 ? '#' : i5 < 128 ? '+' : i5 < 192 ? '.' : ' ');
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                String strC = dd7.a(getClass()).c();
                return strC == null ? "" : strC;
        }
    }

    public /* synthetic */ i05(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }
}
