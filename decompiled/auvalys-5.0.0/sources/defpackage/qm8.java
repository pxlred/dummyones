package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qm8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ sm8 j0;
    public final /* synthetic */ om8 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qm8(sm8 sm8Var, om8 om8Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = sm8Var;
        this.k0 = om8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((qm8) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new qm8(this.j0, this.k0, ek1Var, (byte) 0);
            default:
                return new qm8(this.j0, this.k0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        Object tg7Var2;
        pp2 pp2Var;
        byte b = this.i0;
        om8 om8Var = this.k0;
        sm8 sm8Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                File file = (File) sm8Var.c.a();
                if (file == null) {
                    return null;
                }
                File file2 = new File(file, "enhance-hd.txt");
                File file3 = new File(file, "enhance-hd.jpg");
                if (!file2.isFile() || !file3.isFile()) {
                    return null;
                }
                try {
                    tg7Var = kp2.A0(file2, cx0.a);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                String str = (String) tg7Var;
                if (str == null) {
                    return null;
                }
                String strT0 = rp8.t0('|', str, str);
                String strA = sm8.a(om8Var);
                if (!strT0.equals(rp8.t0('|', strA, strA))) {
                    return null;
                }
                try {
                    String absolutePath = file3.getAbsolutePath();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    tg7Var2 = BitmapFactory.decodeFile(absolutePath, options);
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (tg7Var2 instanceof tg7) {
                    tg7Var2 = null;
                }
                Bitmap bitmap = (Bitmap) tg7Var2;
                if (bitmap != null && bitmap.getWidth() == om8Var.c && bitmap.getHeight() == om8Var.d) {
                    return bitmap;
                }
                return null;
            default:
                x32.R(obj);
                sm8Var.getClass();
                hf2 hf2Var = om8Var.b;
                hf2Var.getClass();
                int iOrdinal = hf2Var.ordinal();
                if (iOrdinal == 0) {
                    pp2Var = null;
                } else if (iOrdinal == 1) {
                    pp2Var = new pp2(3.5f, 1.0f, 0.12f, 0.15f);
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        return null;
                    }
                    pp2Var = new pp2(5.0f, 1.6f, 0.06f, 0.25f);
                }
                if (pp2Var == null) {
                    return null;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(om8Var.c, om8Var.d, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                new af2(pp2Var).b(new mc0(om8Var.a), new mc0(bitmapCreateBitmap), null);
                return bitmapCreateBitmap;
        }
    }
}
