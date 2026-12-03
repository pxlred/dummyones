package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xs6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ it6 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xs6(it6 it6Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = it6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((xs6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        it6 it6Var = this.j0;
        switch (b) {
            case 0:
                return new xs6(it6Var, ek1Var, (byte) 0);
            default:
                return new xs6(it6Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        y01 y01Var;
        byte b = this.i0;
        it6 it6Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                return rr5.b0(it6Var.b);
            default:
                x32.R(obj);
                br6 br6Var = new br6();
                try {
                    try {
                        Bitmap bitmap3 = it6Var.L;
                        Bitmap bitmap4 = it6Var.N;
                        if (bitmap3 != null) {
                            Bitmap bitmapC = it6Var.e0.c(bitmap3);
                            if (bitmapC == null) {
                                bitmapC = bitmap3;
                            }
                            bitmap = bitmapC;
                        } else {
                            bitmap = null;
                        }
                        Bitmap bitmapG = (bitmap == null || bitmap4 == null) ? null : jc6.g(bitmap, bitmap4);
                        if (bitmap3 != null) {
                            bitmap.getClass();
                            y01 y01Var2 = new y01(bitmap, bitmap3.getWidth(), bitmap3.getHeight(), bitmapG, bitmap4);
                            bitmap2 = bitmapG;
                            y01Var = y01Var2;
                        } else {
                            bitmap2 = bitmapG;
                            y01Var = null;
                        }
                        Bitmap bitmapM = br6Var.m(it6Var.s(), new ne7(it6Var.J, it6Var.K, y01Var, it6Var.Q, new HashMap(it6Var.S), new HashMap(it6Var.T), (qu0) it6Var.U.getValue(), it6Var.R, false), 1.0f, true, false);
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        br6Var.b();
                        return bitmapM;
                    } catch (Throwable th) {
                        br6Var.b();
                        throw th;
                    }
                } catch (OutOfMemoryError unused) {
                    System.gc();
                    br6Var.b();
                    return null;
                } catch (Throwable th2) {
                    Log.w("AuvalysPoster", "export failed", th2);
                    br6Var.b();
                    return null;
                }
        }
    }
}
