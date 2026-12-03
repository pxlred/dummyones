package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kt6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Context j0;
    public final /* synthetic */ Bitmap k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kt6(Context context, Bitmap bitmap, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = context;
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
        return ((kt6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Bitmap bitmap = this.k0;
        Context context = this.j0;
        switch (b) {
            case 0:
                return new kt6(context, bitmap, ek1Var, (byte) 0);
            case 1:
                return new kt6(context, bitmap, ek1Var, (byte) 1);
            default:
                return new kt6(context, bitmap, ek1Var, (byte) 2);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws IOException {
        FileOutputStream fileOutputStream;
        byte b = this.i0;
        Bitmap bitmap = this.k0;
        Context context = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                File file = new File(context.getCacheDir(), "shared");
                file.mkdirs();
                File file2 = new File(file, "auvalys-recap.png");
                fileOutputStream = new FileOutputStream(file2);
                try {
                    if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                        throw new IllegalStateException("png");
                    }
                    fileOutputStream.close();
                    bitmap.recycle();
                    return file2;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            case 1:
                x32.R(obj);
                File file3 = new File(context.getCacheDir(), "shared");
                file3.mkdirs();
                File file4 = new File(file3, "auvalys-streak.png");
                fileOutputStream = new FileOutputStream(file4);
                try {
                    if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                        throw new IllegalStateException("png");
                    }
                    fileOutputStream.close();
                    bitmap.recycle();
                    return file4;
                } finally {
                }
            default:
                x32.R(obj);
                return u02.w(context, bitmap, u02.z("Auvalys-TitikTemu"), dl3.PNG);
        }
    }
}
