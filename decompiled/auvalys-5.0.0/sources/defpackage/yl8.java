package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yl8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ i1a j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yl8(i1a i1aVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = i1aVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((yl8) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        i1a i1aVar = this.j0;
        switch (b) {
            case 0:
                return new yl8(i1aVar, ek1Var, (byte) 0);
            default:
                return new yl8(i1aVar, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        i1a i1aVar = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                int[] iArr = i1aVar.c;
                int i = i1aVar.a;
                int i2 = i1aVar.b;
                int i3 = 0;
                for (int i4 : iArr) {
                    if ((i4 >>> 24) < 250) {
                        i3++;
                    }
                }
                int[] iArrG = nl8.g(i, i2, iArr);
                int i5 = 0;
                for (int i6 : iArrG) {
                    if ((i6 >>> 24) < 250) {
                        i5++;
                    }
                }
                if (i3 >= iArr.length * 0.005f || i5 >= iArrG.length * 0.05f) {
                    return ll8.X;
                }
                Integer num = (Integer) i81.L0(nl8.w(1, iArrG));
                ll8 ll8Var = ll8.Z;
                if (num == null) {
                    return ll8Var;
                }
                int iIntValue = num.intValue();
                int i7 = 0;
                for (int i8 : iArrG) {
                    if (nl8.k(i8, iIntValue) <= 30.0f) {
                        i7++;
                    }
                }
                return ((float) i7) >= ((float) iArrG.length) * 0.8f ? ll8.Y : ll8Var;
            default:
                x32.R(obj);
                int i9 = i1aVar.a;
                int i10 = i1aVar.b;
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i9, i10, config);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(-16777216);
                canvas.drawBitmap(Bitmap.createBitmap(i1aVar.c, i9, i10, config), 0.0f, 0.0f, new Paint());
                return bitmapCreateBitmap;
        }
    }
}
