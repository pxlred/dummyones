package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.media3.session.MediaSessionService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class xe5 implements r13 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xe5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.r13
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                MediaSessionService mediaSessionService = (MediaSessionService) obj2;
                RuntimeException runtimeException = (RuntimeException) obj;
                int i = MediaSessionService.n0;
                if (Build.VERSION.SDK_INT < 31 || !yc5.t(runtimeException)) {
                    r55.N("MSessionService", "Calling updateNotification() failed with a runtime exception", runtimeException);
                    return null;
                }
                r55.N("MSessionService", "Failed to start service into the foreground", runtimeException);
                mediaSessionService.Z.post(new zm2((Object) mediaSessionService, (byte) 7));
                return null;
            case 1:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                bm3 bm3Var = (bm3) ((ka4) obj2).Z;
                if (!bm3Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (bm3Var.a(height)) {
                    height--;
                }
                if (bm3Var.a(width)) {
                    width--;
                }
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
                return Build.VERSION.SDK_INT >= 31 ? bitmapCreateScaledBitmap.asShared() : bitmapCreateScaledBitmap;
            default:
                Bitmap bitmapCreateScaledBitmap2 = (Bitmap) obj;
                int width2 = bitmapCreateScaledBitmap2.getWidth();
                int i2 = ((jd1) obj2).Y;
                if (width2 > i2 || bitmapCreateScaledBitmap2.getHeight() > i2) {
                    float f = i2;
                    float width3 = bitmapCreateScaledBitmap2.getWidth();
                    float height2 = bitmapCreateScaledBitmap2.getHeight();
                    float fMin = Math.min(f / width3, f / height2);
                    bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap2, (int) (width3 * fMin), (int) (height2 * fMin), true);
                }
                return Build.VERSION.SDK_INT >= 31 ? bitmapCreateScaledBitmap2.asShared() : bitmapCreateScaledBitmap2;
        }
    }
}
