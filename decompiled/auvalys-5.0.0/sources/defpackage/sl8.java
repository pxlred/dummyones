package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sl8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ am8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sl8(am8 am8Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = am8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((sl8) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        am8 am8Var = this.j0;
        switch (b) {
            case 0:
                return new sl8(am8Var, ek1Var, (byte) 0);
            default:
                return new sl8(am8Var, ek1Var, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x011c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c6  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r10v6 */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        am8 am8Var;
        int i;
        Object tg7Var;
        Object tg7Var2;
        ContentResolver contentResolver;
        BitmapFactory.Options options;
        int i2;
        int i3;
        byte b = this.i0;
        am8 am8Var2 = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                return BitmapFactory.decodeFile(new File(am8Var2.b, "current.png").getAbsolutePath());
            default:
                x32.R(obj);
                Context context = am8Var2.a;
                File file = am8Var2.b;
                List list = am8Var2.c;
                if (list.isEmpty()) {
                    return am8Var2;
                }
                ArrayList arrayList = new ArrayList();
                int i4 = 0;
                for (Object obj2 : list) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        r55.l0();
                        throw null;
                    }
                    Uri uri = (Uri) obj2;
                    uri.getClass();
                    try {
                        contentResolver = context.getContentResolver();
                        options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                                inputStreamOpenInputStream.close();
                            } finally {
                                try {
                                    throw th;
                                    break;
                                } finally {
                                }
                            }
                        }
                        i2 = options.outWidth;
                    } catch (Throwable th) {
                        th = th;
                        i = i5;
                    }
                    if (i2 > 0) {
                        i = i5;
                        if (i2 * options.outHeight <= 400000000) {
                            int i6 = 1;
                            while (true) {
                                try {
                                    i3 = i6 * 2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    tg7Var2 = new tg7(th);
                                     = (Bitmap) (tg7Var2 instanceof tg7 ? null : tg7Var2);
                                    if ( == null) {
                                    }
                                    i4 = i;
                                }
                                if (Math.max(options.outWidth, options.outHeight) / i3 >= 1024) {
                                    i6 = i3;
                                } else {
                                    InputStream inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                                            options2.inSampleSize = i6;
                                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options2);
                                            inputStreamOpenInputStream2.close();
                                            if (bitmapDecodeStream != null) {
                                                x33 x33Var = x33.a;
                                                tg7Var2 = x33.g(1024, bitmapDecodeStream);
                                                 = (Bitmap) (tg7Var2 instanceof tg7 ? null : tg7Var2);
                                            }
                                        } finally {
                                            try {
                                                break;
                                            } finally {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        i = i5;
                    }
                    if ( == null) {
                        String str = "queue_" + System.currentTimeMillis() + "_" + i4 + ".png";
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(file, str));
                            try {
                                boolean zCompress = compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                fileOutputStream.close();
                                tg7Var = Boolean.valueOf(zCompress);
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                    break;
                                } catch (Throwable th4) {
                                    s38.w0(fileOutputStream, th3);
                                    throw th4;
                                    break;
                                }
                            }
                        } catch (Throwable th5) {
                            tg7Var = new tg7(th5);
                        }
                        if (!(tg7Var instanceof tg7)) {
                            arrayList.add(str);
                        }
                        recycle();
                    }
                    i4 = i;
                }
                ArrayList arrayListB1 = i81.b1(arrayList, am8Var2.d);
                boolean zIsEmpty = arrayListB1.isEmpty();
                ge2 ge2Var = ge2.X;
                if (zIsEmpty) {
                    am8Var = new am8(context, file, ge2Var, ge2Var, null, false);
                } else {
                    new File(file, (String) i81.J0(arrayListB1)).renameTo(new File(file, "current.png"));
                    new File(file, "current.mask").delete();
                    am8Var = new am8(context, file, ge2Var, i81.F0(arrayListB1, 1), null, true);
                    am8Var.b();
                }
                return am8Var;
        }
    }
}
