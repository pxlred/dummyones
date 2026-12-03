package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x90 extends y90 {
    /* JADX WARN: Illegal instructions before constructor call */
    public x90(String str, String str2) {
        char[] charArray = str2.toCharArray();
        super(new v90(str, charArray), (Character) '=');
        w02.A(charArray.length == 64);
    }

    @Override // defpackage.y90
    public final void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        w02.I(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16);
            i2 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            v90 v90Var = this.a;
            char[] cArr = v90Var.b;
            char[] cArr2 = v90Var.b;
            sb.append(cArr[i6 >>> 18]);
            sb.append(cArr2[(i6 >>> 12) & 63]);
            sb.append(cArr2[(i6 >>> 6) & 63]);
            sb.append(cArr2[i6 & 63]);
        }
        if (i2 < i) {
            a(sb, bArr, i2, i - i2);
        }
    }
}
