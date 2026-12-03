package defpackage;

import android.graphics.Bitmap;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cn1 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Bitmap k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cn1(Bitmap bitmap, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = bitmap;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((cn1) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Bitmap bitmap = this.k0;
        switch (b) {
            case 0:
                cn1 cn1Var = new cn1(bitmap, ek1Var, (byte) 0);
                cn1Var.j0 = obj;
                return cn1Var;
            case 1:
                cn1 cn1Var2 = new cn1(bitmap, ek1Var, (byte) 1);
                cn1Var2.j0 = obj;
                return cn1Var2;
            case 2:
                cn1 cn1Var3 = new cn1(bitmap, ek1Var, (byte) 2);
                cn1Var3.j0 = obj;
                return cn1Var3;
            default:
                cn1 cn1Var4 = new cn1(bitmap, ek1Var, (byte) 3);
                cn1Var4.j0 = obj;
                return cn1Var4;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        Object tg7Var2;
        Object tg7Var3;
        Object tg7Var4;
        byte b = this.i0;
        Bitmap bitmap = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                try {
                    fn1 fn1Var = fn1.a;
                    Integer num = (Integer) i81.L0(a52.Z(fn1.d(bitmap, null), 1, -14013910, true));
                    tg7Var = new Integer(num != null ? num.intValue() : -14013910);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                return tg7Var instanceof tg7 ? new Integer(-14013910) : tg7Var;
            case 1:
                x32.R(obj);
                try {
                    fn1 fn1Var2 = fn1.a;
                    Integer num2 = (Integer) i81.L0(a52.Z(fn1.d(bitmap, new Integer(8)), 1, 12648430, true));
                    int iIntValue = num2 != null ? num2.intValue() : 12648430;
                    if (iIntValue == 12648430) {
                        iIntValue = 1;
                    }
                    tg7Var2 = new Integer(iIntValue);
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                return tg7Var2 instanceof tg7 ? new Integer(1) : tg7Var2;
            case 2:
                x32.R(obj);
                try {
                    tg7Var3 = s55.G(bitmap);
                } catch (Throwable th3) {
                    tg7Var3 = new tg7(th3);
                }
                if (tg7Var3 instanceof tg7) {
                    return null;
                }
                return tg7Var3;
            default:
                x32.R(obj);
                try {
                    hn1 hn1VarG = s55.G(bitmap);
                    Integer num3 = hn1VarG.b;
                    int iO = n72.o(0.42f, num3 != null ? num3.intValue() : hn1VarG.a, -16777216);
                    int iO2 = n72.o(0.6f, hn1VarG.e, -16777216);
                    LinkedHashMap linkedHashMap = hk4.a;
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 96, 96, true);
                    bitmapCreateScaledBitmap.getClass();
                    int[] iArr = new int[9216];
                    bitmapCreateScaledBitmap.getPixels(iArr, 0, 96, 0, 0, 96, 96);
                    if (bitmapCreateScaledBitmap != bitmap) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                    int[] iArr2 = new int[9216];
                    for (int i = 0; i < 3; i++) {
                        hk4.a(96, 96, 7, iArr, iArr2);
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, 96, 96, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    tg7Var4 = new g80(new ti(bitmapCreateBitmap), iO << 32, iO2 << 32);
                } catch (Throwable th4) {
                    tg7Var4 = new tg7(th4);
                }
                if (tg7Var4 instanceof tg7) {
                    return null;
                }
                return tg7Var4;
        }
    }
}
