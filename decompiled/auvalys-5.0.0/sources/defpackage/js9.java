package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class js9 implements h13 {
    public final /* synthetic */ ls9 X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ ad7 Z;
    public final /* synthetic */ long h0;
    public final /* synthetic */ int i0;
    public final /* synthetic */ ad7 j0;
    public final /* synthetic */ Paint k0;
    public final /* synthetic */ ad7 l0;

    public /* synthetic */ js9(ls9 ls9Var, long j, ad7 ad7Var, long j2, int i, ad7 ad7Var2, Paint paint, ad7 ad7Var3) {
        this.X = ls9Var;
        this.Y = j;
        this.Z = ad7Var;
        this.h0 = j2;
        this.i0 = i;
        this.j0 = ad7Var2;
        this.k0 = paint;
        this.l0 = ad7Var3;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        long j;
        int i;
        ls9 ls9Var = this.X;
        long j2 = this.Y;
        ad7 ad7Var = this.Z;
        long j3 = this.h0;
        int i2 = this.i0;
        ad7 ad7Var2 = this.j0;
        Paint paint = this.k0;
        ad7 ad7Var3 = this.l0;
        double dDoubleValue = ((Double) obj).doubleValue();
        if (!ls9Var.j0) {
            double d = j2;
            float f = (float) (((dDoubleValue % d) + d) % d);
            try {
                int iD = ls9Var.h0.d((long) (1000.0f * f));
                Bitmap bitmapJ = iD >= 0 ? ls9.j(ls9Var, ad7Var3, iD, (Bitmap) ad7Var.X) : null;
                if (bitmapJ != null) {
                    ad7Var.X = bitmapJ;
                    bp6 bp6VarC = cp6.c(f, i2, j2, j3);
                    int iM0 = bp6VarC != null ? k75.m0(bp6VarC.a * 255.0f) : 0;
                    if (bp6VarC == null || iM0 <= 0) {
                        j = j2;
                        i = i2;
                    } else {
                        oy2 oy2Var = ls9Var.h0;
                        yp9 yp9Var = ls9Var.i0;
                        int i3 = bp6VarC.b;
                        long j4 = (-yp9Var.c) * 1000;
                        j = j2;
                        i = i2;
                        int iD2 = oy2Var.d(((i3 * 1000000) / 30) + j4);
                        Bitmap bitmapJ2 = iD2 >= 0 ? ls9.j(ls9Var, ad7Var3, iD2, (Bitmap) ad7Var2.X) : null;
                        if (bitmapJ2 != null) {
                            ad7Var2.X = bitmapJ2;
                            Canvas canvas = new Canvas(bitmapJ);
                            RectF rectF = new RectF(0.0f, 0.0f, bitmapJ.getWidth(), bitmapJ.getHeight());
                            paint.setAlpha(iM0);
                            try {
                                canvas.drawBitmap(bitmapJ2, (Rect) null, rectF, paint);
                            } catch (IOException unused) {
                                return null;
                            }
                        }
                    }
                    xp9 xp9Var = ls9Var.Y;
                    return new tq9(bitmapJ, xp9Var.k, xp9Var.l, ls9Var.d(f, i, j, j3));
                }
            } catch (IOException unused2) {
            }
        }
        return null;
    }
}
