package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class r75 {
    public static final byte[] a;

    static {
        byte[] bArr = new byte[256];
        for (int i = 0; i < 256; i++) {
            float fA = v62.A(((i / 255.0f) - 0.16f) / 0.74f, 0.0f, 1.0f);
            bArr[i] = (byte) k75.m0((3.0f - (fA * 2.0f)) * fA * fA * 255.0f);
        }
        a = bArr;
    }

    public static void a(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if (i3 <= 0) {
            return;
        }
        c(i, i2, i3, iArr, iArr2);
        b(i, i2, i3, iArr2, iArr);
    }

    public static void b(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        int i4 = (i3 * 2) + 1;
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = -i3;
            int i7 = 0;
            if (i6 <= i3) {
                while (true) {
                    i7 += iArr[(v62.B(i6, 0, i2 - 1) * i) + i5];
                    if (i6 == i3) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            for (int i8 = 0; i8 < i2; i8++) {
                iArr2[(i8 * i) + i5] = ((i4 / 2) + i7) / i4;
                i7 += iArr[(Math.min(i2 - 1, (i8 + i3) + 1) * i) + i5] - iArr[(Math.max(0, i8 - i3) * i) + i5];
            }
        }
    }

    public static void c(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        int i4 = (i3 * 2) + 1;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i5 * i;
            int i7 = -i3;
            int i8 = 0;
            if (i7 <= i3) {
                while (true) {
                    i8 += iArr[v62.B(i7, 0, i - 1) + i6];
                    if (i7 == i3) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            for (int i9 = 0; i9 < i; i9++) {
                iArr2[i6 + i9] = ((i4 / 2) + i8) / i4;
                i8 += iArr[Math.min(i - 1, (i9 + i3) + 1) + i6] - iArr[Math.max(0, i9 - i3) + i6];
            }
        }
    }

    public static void d(byte[] bArr, byte[] bArr2, float f, byte[] bArr3) {
        int iM0 = k75.m0(v62.A(f, 0.0f, 1.0f) * 256.0f);
        int length = bArr3.length;
        for (int i = 0; i < length; i++) {
            int i2 = bArr[i] & 255;
            bArr3[i] = (byte) (i2 + (((((bArr2[i] & 255) - i2) * iM0) + 128) >> 8));
        }
    }
}
