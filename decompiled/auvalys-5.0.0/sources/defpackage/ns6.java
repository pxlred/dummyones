package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ns6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ mr6 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ns6(mr6 mr6Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = mr6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((ns6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 1:
                ((ns6) o(ek1Var, im1Var)).q(dj9Var);
                break;
            case 2:
                ((ns6) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((ns6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new ns6(this.j0, ek1Var, (byte) 0);
            case 1:
                return new ns6(this.j0, ek1Var, (byte) 1);
            case 2:
                return new ns6(this.j0, ek1Var, (byte) 2);
            case 3:
                return new ns6(this.j0, ek1Var, (byte) 3);
            case 4:
                return new ns6(this.j0, ek1Var, (byte) 4);
            case 5:
                return new ns6(this.j0, ek1Var, (byte) 5);
            case 6:
                return new ns6(this.j0, ek1Var, (byte) 6);
            default:
                return new ns6(this.j0, ek1Var, (byte) 7);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        Object tg7Var2;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        ArrayList arrayList = null;
        mr6 mr6Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                mr6Var.a();
                return dj9Var;
            case 1:
                x32.R(obj);
                mr6Var.b().delete();
                return dj9Var;
            case 2:
                x32.R(obj);
                mr6Var.a();
                return dj9Var;
            case 3:
                x32.R(obj);
                mr6Var.getClass();
                File file = mr6Var.a;
                if (!new File(file, "photo.jpg").isFile()) {
                    return null;
                }
                try {
                    String absolutePath = new File(file, "photo.jpg").getAbsolutePath();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    options.inMutable = false;
                    tg7Var = BitmapFactory.decodeFile(absolutePath, options);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                return (Bitmap) (tg7Var instanceof tg7 ? null : tg7Var);
            case 4:
                x32.R(obj);
                return rr5.k0(mr6Var.b());
            case 5:
                x32.R(obj);
                return rr5.k0(mr6Var.b());
            case 6:
                x32.R(obj);
                String strC = mr6Var.c("doc.json");
                if (strC == null) {
                    return null;
                }
                try {
                    tg7Var2 = (fp6) mr6.b.b(fp6.Companion.serializer(), strC);
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                return (fp6) (tg7Var2 instanceof tg7 ? null : tg7Var2);
            default:
                x32.R(obj);
                String strC2 = mr6Var.c("sources.txt");
                if (strC2 != null) {
                    List listI0 = rp8.i0(strC2);
                    arrayList = new ArrayList();
                    for (Object obj2 : listI0) {
                        if (!rp8.e0((String) obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                }
                return arrayList == null ? ge2.X : arrayList;
        }
    }
}
