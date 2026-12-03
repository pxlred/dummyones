package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o54 implements ua2 {
    public final n54 a;

    public o54(n54 n54Var) {
        this.a = n54Var;
    }

    @Override // defpackage.ua2, defpackage.qo
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ap9 a(bh9 bh9Var) {
        int[] iArr;
        Object[] objArr;
        int[] iArr2;
        Object[] objArr2;
        int i;
        n54 n54Var = this.a;
        yp5 yp5Var = n54Var.b;
        xp5 xp5Var = new xp5(yp5Var.e + 2);
        yp5 yp5Var2 = new yp5(yp5Var.e);
        int[] iArr3 = yp5Var.b;
        Object[] objArr3 = yp5Var.c;
        long[] jArr = yp5Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr3[i6];
                            m54 m54Var = (m54) objArr3[i6];
                            xp5Var.a(i7);
                            i = i3;
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            yp5Var2.i(i7, new zo9((wo) bh9Var.a.b(m54Var.a), m54Var.b));
                        } else {
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            i = i3;
                        }
                        j >>= i;
                        i5++;
                        i3 = i;
                        iArr3 = iArr2;
                        objArr3 = objArr2;
                    }
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    iArr = iArr3;
                    objArr = objArr3;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                iArr3 = iArr;
                objArr3 = objArr;
            }
        }
        if (!yp5Var.a(0)) {
            int i8 = xp5Var.b;
            if (i8 < 0) {
                ju1.m("Index must be between 0 and size");
                return null;
            }
            xp5Var.b(i8 + 1);
            int[] iArr4 = xp5Var.a;
            int i9 = xp5Var.b;
            if (i9 != 0) {
                rt.x0(1, 0, i9, iArr4, iArr4);
            }
            iArr4[0] = 0;
            xp5Var.b++;
        }
        if (!yp5Var.a(n54Var.a)) {
            xp5Var.a(n54Var.a);
        }
        int i10 = xp5Var.b;
        if (i10 != 0) {
            int[] iArr5 = xp5Var.a;
            iArr5.getClass();
            Arrays.sort(iArr5, 0, i10);
        }
        return new ap9(xp5Var, yp5Var2, n54Var.a, ec2.c);
    }
}
