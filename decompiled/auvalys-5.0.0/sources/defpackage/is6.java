package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class is6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Bitmap j0;
    public final /* synthetic */ it6 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is6(it6 it6Var, Bitmap bitmap, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.k0 = it6Var;
        this.j0 = bitmap;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((is6) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((is6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        it6 it6Var = this.k0;
        Bitmap bitmap = this.j0;
        switch (b) {
            case 0:
                return new is6(it6Var, bitmap, ek1Var);
            case 1:
                return new is6(bitmap, it6Var, ek1Var, (byte) 1);
            default:
                return new is6(bitmap, it6Var, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        it6 it6Var = this.k0;
        Bitmap bitmap = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                it6Var.j.setValue(new ti(bitmap));
                return dj9.a;
            case 1:
                x32.R(obj);
                x33 x33Var = x33.a;
                Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                bitmapCopy.getClass();
                return x33.g(it6Var.x() ? 900 : 1200, bitmapCopy);
            default:
                x32.R(obj);
                x33 x33Var2 = x33.a;
                Bitmap bitmapCopy2 = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                bitmapCopy2.getClass();
                return x33.g(it6Var.x() ? 900 : 1200, bitmapCopy2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ is6(Bitmap bitmap, it6 it6Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = bitmap;
        this.k0 = it6Var;
    }
}
