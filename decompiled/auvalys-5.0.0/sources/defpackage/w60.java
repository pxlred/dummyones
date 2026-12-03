package defpackage;

import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w60 implements ImageDecoder$OnHeaderDecodedListener {
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        int[] iArr;
        imageDecoder.getClass();
        imageInfo.getClass();
        source.getClass();
        int width = imageInfo.getSize().getWidth();
        int height = imageInfo.getSize().getHeight();
        if (width * height > 200000000) {
            throw new b70();
        }
        if (width <= 0 || height <= 0) {
            iArr = new int[]{0, 0};
        } else {
            double dMin = Math.min(1.0d, Math.min(1024.0d / Math.min(width, height), 3072.0d / Math.max(width, height)));
            int iL0 = k75.l0(width * dMin);
            if (iL0 < 1) {
                iL0 = 1;
            }
            int iL02 = k75.l0(height * dMin);
            if (iL02 < 1) {
                iL02 = 1;
            }
            iArr = new int[]{iL0, iL02};
        }
        int i = iArr[0];
        int i2 = iArr[1];
        if (i > 0 && i2 > 0 && (i != width || i2 != height)) {
            imageDecoder.setTargetSize(i, i2);
        }
        imageDecoder.setAllocator(1);
    }
}
