package defpackage;

import android.graphics.Bitmap;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i1a {
    public final int a;
    public final int b;
    public final int[] c;
    public final int[] d;
    public byte[] e;
    public final byte[] f;
    public final boolean g;
    public final Bitmap h;
    public final ti i;
    public final et j;
    public final et k;
    public final int l;

    public i1a(int i, int i2, int[] iArr) {
        this.a = i;
        this.b = i2;
        this.c = iArr;
        this.d = Arrays.copyOf(iArr, iArr.length);
        int i3 = i * i2;
        byte[] bArr = new byte[i3];
        boolean z = false;
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[i4] = (byte) (this.c[i4] >>> 24);
        }
        this.e = bArr;
        int i5 = this.a * this.b;
        byte[] bArr2 = new byte[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            bArr2[i6] = (byte) (this.c[i6] >>> 24);
        }
        this.f = bArr2;
        int i7 = 0;
        while (true) {
            if (i7 >= i5) {
                break;
            }
            if ((bArr2[i7] & 255) < 250) {
                z = true;
                break;
            }
            i7++;
        }
        this.g = z;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.a, this.b, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        this.h = bitmapCreateBitmap;
        this.i = new ti(bitmapCreateBitmap);
        this.j = new et();
        this.k = new et();
        this.l = Math.max(4, Math.min(60, 16777216 / Math.max(1, this.a * this.b)));
    }

    public final void a(byte[] bArr) {
        bArr.getClass();
        et etVar = this.j;
        etVar.addLast(bArr);
        while (etVar.Z > this.l) {
            etVar.removeFirst();
        }
        this.k.clear();
    }

    public final void b(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int iB = v62.B(i, 0, i5);
        int i6 = this.b;
        int iB2 = v62.B(i2, 0, i6);
        int iB3 = v62.B(i3, 0, i5);
        int iB4 = v62.B(i4, 0, i6);
        if (iB3 <= iB || iB4 <= iB2) {
            return;
        }
        int i7 = iB3 - iB;
        int[] iArr = new int[i7];
        for (int i8 = iB2; i8 < iB4; i8++) {
            for (int i9 = iB; i9 < iB3; i9++) {
                int i10 = (i8 * i5) + i9;
                int iMax = this.e[i10] & 255;
                if (z) {
                    iMax = Math.max(iMax, (int) ((this.f[i10] & 255) * 0.25f));
                }
                iArr[i9 - iB] = (this.d[i10] & 16777215) | (iMax << 24);
            }
            this.h.setPixels(iArr, 0, i7, iB, i8, i7, 1);
        }
    }
}
