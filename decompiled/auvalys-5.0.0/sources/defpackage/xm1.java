package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xm1 extends vt8 implements v13 {
    public final /* synthetic */ Bitmap i0;
    public final /* synthetic */ float j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm1(Bitmap bitmap, float f, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = bitmap;
        this.j0 = f;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((xm1) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new xm1(this.i0, this.j0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        float f;
        float f2;
        x32.R(obj);
        Bitmap bitmap = this.i0;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        float f3 = this.j0;
        if (f3 <= 0.0f) {
            return null;
        }
        float f4 = width;
        float f5 = height;
        if (f4 / f5 > f3) {
            f2 = f3 * f5;
            f = f5;
        } else {
            f = f4 / f3;
            f2 = f4;
        }
        int i = (int) ((f4 - f2) / 2.0f);
        int i2 = 0;
        if (i < 0) {
            i = 0;
        }
        int i3 = (int) ((f5 - f) / 2.0f);
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = (int) (i + f2);
        if (i4 <= width) {
            width = i4;
        }
        int iB = v62.B((int) ((f * 0.15f) + i3), i3 + 1, height);
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
        double d = 0.0d;
        while (i3 < iB) {
            for (int i5 = i; i5 < width; i5++) {
                int pixel = bitmapCopy.getPixel(i5, i3);
                d += ((((pixel & 255) * 0.114d) + ((((pixel >> 8) & 255) * 0.587d) + (((pixel >> 16) & 255) * 0.299d))) / 255.0d) * ((pixel >>> 24) / 255.0d);
                i2++;
            }
            i3++;
        }
        if (i2 == 0) {
            return null;
        }
        return new Float((float) (d / i2));
    }
}
