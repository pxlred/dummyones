package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c70 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Context j0;
    public final /* synthetic */ Uri k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c70(Context context, Uri uri, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = context;
        this.k0 = uri;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((c70) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Uri uri = this.k0;
        Context context = this.j0;
        switch (b) {
            case 0:
                return new c70(context, uri, ek1Var, (byte) 0);
            case 1:
                return new c70(context, uri, ek1Var, (byte) 1);
            case 2:
                return new c70(context, uri, ek1Var, (byte) 2);
            case 3:
                return new c70(context, uri, ek1Var, (byte) 3);
            case 4:
                return new c70(context, uri, ek1Var, (byte) 4);
            default:
                return new c70(context, uri, ek1Var, (byte) 5);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws IOException {
        InputStream inputStreamOpenInputStream;
        Object tg7Var;
        BitmapFactory.Options options;
        byte b = this.i0;
        long j = 0;
        int i = 1;
        Uri uri = this.k0;
        Context context = this.j0;
        switch (b) {
            case 0:
                Object obj2 = y60.a;
                Object obj3 = z60.a;
                x32.R(obj);
                try {
                    Bitmap bitmapY = ah.y(context, uri);
                    return bitmapY != null ? new x60(bitmapY) : obj3;
                } catch (b70 unused) {
                    return obj2;
                } catch (OutOfMemoryError unused2) {
                    System.gc();
                    return obj2;
                } catch (Throwable th) {
                    if (th instanceof CancellationException) {
                        throw th;
                    }
                    Log.w("AuvalysProfile", "photo cannot be read: ".concat(th.getClass().getSimpleName()));
                    obj2 = obj3;
                    return obj2;
                }
            case 1:
                x32.R(obj);
                Uri uri2 = this.k0;
                String lastPathSegment = uri2.getLastPathSegment();
                if (lastPathSegment == null) {
                    lastPathSegment = "audio";
                }
                try {
                    Cursor cursorQuery = context.getContentResolver().query(uri2, new String[]{"_display_name", "_size"}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(0);
                                if (string != null) {
                                    lastPathSegment = string;
                                }
                                if (!cursorQuery.isNull(1)) {
                                    j = cursorQuery.getLong(1);
                                }
                            }
                            cursorQuery.close();
                        } finally {
                        }
                    }
                } catch (Throwable unused3) {
                }
                return new g76(lastPathSegment, Long.valueOf(j));
            case 2:
                x32.R(obj);
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[65536];
                        while (true) {
                            int i2 = inputStreamOpenInputStream.read(bArr);
                            if (i2 >= 0) {
                                j += i2;
                                if (j > 8388608) {
                                    throw new IOException("file too large");
                                }
                                byteArrayOutputStream.write(bArr, 0, i2);
                            } else {
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                byteArray.getClass();
                                str = new String(byteArray, cx0.a);
                                inputStreamOpenInputStream.close();
                            }
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } else {
                    w57.q("cannot open ", uri);
                }
                return str;
            case 3:
                x32.R(obj);
                try {
                    options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                            inputStreamOpenInputStream.close();
                        } finally {
                        }
                    }
                } catch (Throwable th2) {
                    tg7Var = new tg7(th2);
                }
                while (true) {
                    if (options.outWidth / i <= 2048 && options.outHeight / i <= 2048) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inSampleSize = i;
                        inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream != null) {
                            try {
                                tg7Var = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options2);
                                inputStreamOpenInputStream.close();
                            } finally {
                            }
                        } else {
                            tg7Var = null;
                        }
                        return (Bitmap) (tg7Var instanceof tg7 ? null : tg7Var);
                    }
                    i *= 2;
                }
                break;
            case 4:
                x32.R(obj);
                return Boolean.valueOf(u02.m(context, uri, context.getString(R.string.share_sheet_title)));
            default:
                x32.R(obj);
                return Boolean.valueOf(u02.m(context, uri, context.getString(R.string.share_sheet_title)));
        }
    }
}
