package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Size;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fk8 implements ImageDecoder$OnHeaderDecodedListener {
    public final /* synthetic */ fc0 a;
    public final /* synthetic */ vc7 b;

    public fk8(fc0 fc0Var, vc7 vc7Var) {
        this.a = fc0Var;
        this.b = vc7Var;
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [ck8] */
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        Size size = imageInfo.getSize();
        int width = size.getWidth();
        int height = size.getHeight();
        final fc0 fc0Var = this.a;
        j26 j26Var = fc0Var.b;
        e68 e68Var = j26Var.b;
        zo7 zo7Var = j26Var.c;
        o4 o4Var = al3.b;
        long jD = y06.D(width, height, e68Var, zo7Var, (e68) y12.X(j26Var, o4Var));
        int i = (int) (jD >> 32);
        int i2 = (int) (jD & 4294967295L);
        if (width > 0 && height > 0 && (width != i || height != i2)) {
            j26 j26Var2 = fc0Var.b;
            double dE = y06.E(width, height, i, i2, j26Var2.c, (e68) y12.X(j26Var2, o4Var));
            boolean z = dE < 1.0d;
            this.b.X = z;
            if (z || fc0Var.b.d == nt6.X) {
                imageDecoder.setTargetSize(k75.l0(width * dE), k75.l0(dE * height));
            }
        }
        imageDecoder.setOnPartialImageListener(new ImageDecoder.OnPartialImageListener() { // from class: ck8
            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return ((Boolean) y12.X(fc0Var.b, bl3.f)).booleanValue();
            }
        });
        j26 j26Var3 = fc0Var.b;
        imageDecoder.setAllocator(bl3.b(j26Var3) == Bitmap.Config.HARDWARE ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!((Boolean) y12.X(j26Var3, bl3.h)).booleanValue() ? 1 : 0);
        o4 o4Var2 = bl3.c;
        if (((ColorSpace) y12.X(j26Var3, o4Var2)) != null) {
            imageDecoder.setTargetColorSpace((ColorSpace) y12.X(j26Var3, o4Var2));
        }
        imageDecoder.setUnpremultipliedRequired(!((Boolean) y12.X(j26Var3, bl3.d)).booleanValue());
    }
}
