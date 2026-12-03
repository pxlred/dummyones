package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import defpackage.hj3;
import defpackage.ik3;
import defpackage.jk3;
import defpackage.lk3;
import defpackage.nk3;
import defpackage.o32;
import defpackage.rk3;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ImageProcessingUtil {
    public static int a;

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static void a(nk3 nk3Var) {
        if (!e(nk3Var)) {
            o32.D("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return;
        }
        int iB = nk3Var.b();
        int iA = nk3Var.a();
        List listW0 = nk3Var.w0();
        int iL = ((ik3) listW0.get(0)).l();
        int iL2 = ((ik3) listW0.get(1)).l();
        int iL3 = ((ik3) listW0.get(2)).l();
        int iB0 = ((ik3) listW0.get(0)).b0();
        int iB02 = ((ik3) listW0.get(1)).b0();
        ByteBuffer byteBufferC = ((ik3) listW0.get(0)).c();
        Objects.requireNonNull(byteBufferC);
        ByteBuffer byteBufferC2 = ((ik3) listW0.get(1)).c();
        Objects.requireNonNull(byteBufferC2);
        ByteBuffer byteBufferC3 = ((ik3) listW0.get(2)).c();
        Objects.requireNonNull(byteBufferC3);
        if (nativeShiftPixel(byteBufferC, iL, byteBufferC2, iL2, byteBufferC3, iL3, iB0, iB02, iB, iA, iB0, iB02, iB02) != 0) {
            o32.D("ImageProcessingUtil", "One pixel shift for YUV failure");
        }
    }

    public static hj3 b(nk3 nk3Var, rk3 rk3Var, ByteBuffer byteBuffer, int i, boolean z) {
        if (!e(nk3Var)) {
            o32.D("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!d(i)) {
            o32.D("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        Surface surface = rk3Var.getSurface();
        int iB = nk3Var.b();
        int iA = nk3Var.a();
        int iL = nk3Var.k()[0].l();
        int iL2 = nk3Var.k()[1].l();
        int iL3 = nk3Var.k()[2].l();
        int iB0 = nk3Var.k()[0].b0();
        int iB02 = nk3Var.k()[1].b0();
        if (nativeConvertAndroid420ToABGR(nk3Var.k()[0].c(), iL, nk3Var.k()[1].c(), iL2, nk3Var.k()[2].c(), iL3, iB0, iB02, surface, byteBuffer, iB, iA, z ? iB0 : 0, z ? iB02 : 0, z ? iB02 : 0, i) != 0) {
            o32.D("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            o32.z("ImageProcessingUtil", "Image processing performance profiling, duration: [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "], image count: " + a);
            a = a + 1;
        }
        nk3 nk3VarC = rk3Var.c();
        if (nk3VarC == null) {
            o32.D("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        hj3 hj3Var = new hj3(nk3VarC);
        hj3Var.d(new jk3(nk3VarC, nk3Var, (byte) 0));
        return hj3Var;
    }

    public static void c(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean d(int i) {
        return i == 0 || i == 90 || i == 180 || i == 270;
    }

    public static boolean e(nk3 nk3Var) {
        return nk3Var.getFormat() == 35 && nk3Var.k().length == 3;
    }

    public static hj3 f(nk3 nk3Var, rk3 rk3Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        hj3 hj3Var;
        if (!e(nk3Var)) {
            o32.D("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!d(i)) {
            o32.D("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i == 0) {
            return null;
        }
        int iB = nk3Var.b();
        int iA = nk3Var.a();
        List listW0 = nk3Var.w0();
        int iL = ((ik3) listW0.get(0)).l();
        int iL2 = ((ik3) listW0.get(1)).l();
        int iL3 = ((ik3) listW0.get(2)).l();
        int iB0 = ((ik3) listW0.get(1)).b0();
        Image imageDequeueInputImage = imageWriter.dequeueInputImage();
        if (imageDequeueInputImage == null) {
            hj3Var = null;
        } else {
            ByteBuffer byteBufferC = ((ik3) listW0.get(0)).c();
            Objects.requireNonNull(byteBufferC);
            ByteBuffer byteBufferC2 = ((ik3) listW0.get(1)).c();
            Objects.requireNonNull(byteBufferC2);
            ByteBuffer byteBufferC3 = ((ik3) listW0.get(2)).c();
            Objects.requireNonNull(byteBufferC3);
            hj3Var = null;
            if (nativeRotateYUV(byteBufferC, iL, byteBufferC2, iL2, byteBufferC3, iL3, iB0, imageDequeueInputImage.getPlanes()[0].getBuffer(), imageDequeueInputImage.getPlanes()[0].getRowStride(), imageDequeueInputImage.getPlanes()[0].getPixelStride(), imageDequeueInputImage.getPlanes()[1].getBuffer(), imageDequeueInputImage.getPlanes()[1].getRowStride(), imageDequeueInputImage.getPlanes()[1].getPixelStride(), imageDequeueInputImage.getPlanes()[2].getBuffer(), imageDequeueInputImage.getPlanes()[2].getRowStride(), imageDequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, iB, iA, i) == 0) {
                imageWriter.queueInputImage(imageDequeueInputImage);
                nk3 nk3VarC = rk3Var.c();
                if (nk3VarC == null) {
                    o32.D("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
                    return null;
                }
                hj3 hj3Var2 = new hj3(nk3VarC);
                hj3Var2.d(new jk3(nk3VarC, nk3Var, (byte) 1));
                return hj3Var2;
            }
        }
        o32.D("ImageProcessingUtil", "rotate YUV failure");
        return hj3Var;
    }

    public static hj3 g(nk3 nk3Var, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, ByteBuffer byteBuffer5, int i) {
        if (!e(nk3Var)) {
            o32.D("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!d(i)) {
            o32.D("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i == 0) {
            List listW0 = nk3Var.w0();
            if (listW0.size() == 3 && ((ik3) listW0.get(1)).b0() == 2) {
                ByteBuffer byteBufferC = ((ik3) listW0.get(2)).c();
                Objects.requireNonNull(byteBufferC);
                ByteBuffer byteBufferC2 = ((ik3) listW0.get(1)).c();
                Objects.requireNonNull(byteBufferC2);
                if (nativeGetYUVImageVUOff(byteBufferC, byteBufferC2) == -1) {
                    return null;
                }
            }
        }
        int i2 = i % 180;
        int iB = i2 == 0 ? nk3Var.b() : nk3Var.a();
        int iA = i2 == 0 ? nk3Var.a() : nk3Var.b();
        ByteBuffer byteBufferNativeNewDirectByteBuffer = nativeNewDirectByteBuffer(byteBuffer5, 1, byteBuffer5.limit() - 1);
        if (nativeRotateYUV(nk3Var.k()[0].c(), nk3Var.k()[0].l(), nk3Var.k()[1].c(), nk3Var.k()[1].l(), nk3Var.k()[2].c(), nk3Var.k()[2].l(), nk3Var.k()[2].b0(), byteBuffer4, iB, 1, byteBufferNativeNewDirectByteBuffer, iB, 2, byteBuffer5, iB, 2, byteBuffer, byteBuffer2, byteBuffer3, nk3Var.b(), nk3Var.a(), i) == 0) {
            return new hj3(new lk3(nk3Var, byteBuffer4, byteBufferNativeNewDirectByteBuffer, byteBuffer5, iB, iA));
        }
        o32.D("ImageProcessingUtil", "rotate YUV failure");
        return null;
    }

    public static void h(byte[] bArr, Surface surface) {
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            o32.D("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        }
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Surface surface, ByteBuffer byteBuffer4, int i6, int i7, int i8, int i9, int i10, int i11);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, boolean z);

    public static native int nativeGetYUVImageVUOff(ByteBuffer byteBuffer, ByteBuffer byteBuffer2);

    public static native ByteBuffer nativeNewDirectByteBuffer(ByteBuffer byteBuffer, int i, int i2);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, ByteBuffer byteBuffer4, int i5, int i6, ByteBuffer byteBuffer5, int i7, int i8, ByteBuffer byteBuffer6, int i9, int i10, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i11, int i12, int i13);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
