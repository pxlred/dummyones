package defpackage;

import android.app.Application;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sd3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public final /* synthetic */ int j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd3(t77 t77Var, long j, OutputStream outputStream, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = t77Var;
        this.j0 = (int) j;
        this.l0 = outputStream;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws IOException {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                return ((sd3) o(ek1Var, im1Var)).q(dj9Var);
            case 1:
                ((sd3) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
            case 2:
                return ((sd3) o(ek1Var, im1Var)).q(dj9Var);
            default:
                ((sd3) o(ek1Var, im1Var)).q(dj9Var);
                return dj9Var;
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        int i = this.j0;
        switch (b) {
            case 0:
                sd3 sd3Var = new sd3((bq) obj2, i, ek1Var);
                sd3Var.k0 = obj;
                return sd3Var;
            case 1:
                return new sd3((v13) this.k0, i, (Integer) obj2, ek1Var);
            case 2:
                return new sd3((it6) this.k0, (Uri) obj2, i, ek1Var);
            default:
                return new sd3((t77) this.k0, i, (OutputStream) obj2, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws IOException {
        Object tg7Var;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = null;
        byte b2 = 0;
        int i = this.j0;
        Object obj3 = this.l0;
        switch (b) {
            case 0:
                im1 im1Var = (im1) this.k0;
                x32.R(obj);
                bq bqVar = (bq) obj3;
                bqVar.getClass();
                im1Var.getClass();
                r81 r81Var = new r81();
                r81Var.X = bqVar;
                r81Var.Y = im1Var;
                int i2 = cx7.a;
                r81Var.Z = new bx7(4);
                r81Var.h0 = new HashMap();
                r81Var.i0 = new HashMap();
                int i3 = this.j0;
                ek1 ek1Var = null;
                rr5.Y(im1Var, null, null, new qd3(b2, i3, ek1Var, bqVar), 3);
                rr5.Y(im1Var, null, null, new rd3(i3, bqVar, r81Var, ek1Var, (byte) 0), 3);
                rr5.Y(im1Var, null, null, new rd3(i3, bqVar, r81Var, ek1Var, (byte) 1), 3);
                return rr5.Y(im1Var, null, null, new rd3(i3, bqVar, r81Var, ek1Var, (byte) 2), 3);
            case 1:
                x32.R(obj);
                ((v13) this.k0).l(new Integer(i), (Integer) obj3);
                return dj9Var;
            case 2:
                x32.R(obj);
                Application application = ((it6) this.k0).b;
                Uri uri = (Uri) obj3;
                zc6 zc6Var = zc6.a;
                try {
                    ContentResolver contentResolver = application.getContentResolver();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        return zc6Var;
                    }
                    try {
                        BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                        inputStreamOpenInputStream.close();
                        int i4 = options.outWidth;
                        int i5 = options.outHeight;
                        if (i4 > 0 && i5 > 0) {
                            if (i4 * i5 > 400000000) {
                                return yc6.a;
                            }
                            int i6 = 1;
                            while (true) {
                                int i7 = i6 * 2;
                                if (Math.max(i4, i5) / i7 < i) {
                                    inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                                    if (inputStreamOpenInputStream == null) {
                                        return zc6Var;
                                    }
                                    try {
                                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                                        options2.inSampleSize = i6;
                                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options2);
                                        inputStreamOpenInputStream.close();
                                        if (bitmapDecodeStream == null) {
                                            return zc6Var;
                                        }
                                        try {
                                            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                                            if (inputStreamOpenInputStream != null) {
                                                try {
                                                    tg7Var = Integer.valueOf(new ExifInterface(inputStreamOpenInputStream).getAttributeInt("Orientation", 1));
                                                    inputStreamOpenInputStream.close();
                                                } finally {
                                                }
                                            } else {
                                                tg7Var = null;
                                            }
                                        } catch (Throwable th) {
                                            tg7Var = new tg7(th);
                                        }
                                        if (!(tg7Var instanceof tg7)) {
                                            obj2 = tg7Var;
                                        }
                                        Integer num = (Integer) obj2;
                                        int iIntValue = num != null ? num.intValue() : 1;
                                        Matrix matrix = new Matrix();
                                        switch (iIntValue) {
                                            case 2:
                                                matrix.postScale(-1.0f, 1.0f);
                                                break;
                                            case 3:
                                                matrix.postRotate(180.0f);
                                                break;
                                            case 4:
                                                matrix.postScale(1.0f, -1.0f);
                                                break;
                                            case 5:
                                                matrix.postRotate(90.0f);
                                                matrix.postScale(-1.0f, 1.0f);
                                                break;
                                            case 6:
                                                matrix.postRotate(90.0f);
                                                break;
                                            case 7:
                                                matrix.postRotate(270.0f);
                                                matrix.postScale(-1.0f, 1.0f);
                                                break;
                                            case 8:
                                                matrix.postRotate(270.0f);
                                                break;
                                        }
                                        float fMin = Math.min(1.0f, i / Math.max(bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight()));
                                        matrix.preScale(fMin, fMin);
                                        if (!matrix.isIdentity()) {
                                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, true);
                                            if (bitmapCreateBitmap != bitmapDecodeStream) {
                                                bitmapDecodeStream.recycle();
                                            }
                                            bitmapCreateBitmap.getClass();
                                            bitmapDecodeStream = bitmapCreateBitmap;
                                        }
                                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), Bitmap.Config.ARGB_8888);
                                        bitmapCreateBitmap2.getClass();
                                        Canvas canvas = new Canvas(bitmapCreateBitmap2);
                                        canvas.drawColor(-16777216);
                                        canvas.drawBitmap(bitmapDecodeStream, 0.0f, 0.0f, new Paint(2));
                                        if (bitmapDecodeStream != bitmapCreateBitmap2) {
                                            bitmapDecodeStream.recycle();
                                        }
                                        return new wc6(bitmapCreateBitmap2);
                                    } finally {
                                        try {
                                            throw th;
                                        } finally {
                                        }
                                    }
                                }
                                i6 = i7;
                            }
                        }
                        return zc6Var;
                    } finally {
                    }
                } catch (OutOfMemoryError unused) {
                    System.gc();
                    return xc6.a;
                } catch (Throwable th2) {
                    Log.w("AuvalysPoster", "photo cannot be read", th2);
                    return zc6Var;
                }
            default:
                x32.R(obj);
                InputStream inputStreamD = ((t77) this.k0).d();
                byte[] bArr = new byte[65536];
                long j = 0;
                while (true) {
                    int i8 = inputStreamD.read(bArr);
                    if (i8 < 0) {
                        return dj9Var;
                    }
                    j += i8;
                    if (j > i) {
                        throw new ug8("too large", null);
                    }
                    ((OutputStream) obj3).write(bArr, 0, i8);
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd3(v13 v13Var, int i, Integer num, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = v13Var;
        this.j0 = i;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd3(it6 it6Var, Uri uri, int i, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = it6Var;
        this.l0 = uri;
        this.j0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd3(bq bqVar, int i, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = bqVar;
        this.j0 = i;
    }
}
