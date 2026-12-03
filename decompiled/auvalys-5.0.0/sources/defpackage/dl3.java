package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public enum dl3 {
    PNG("image/png", "png", Bitmap.CompressFormat.PNG),
    JPEG("image/jpeg", "jpg", Bitmap.CompressFormat.JPEG);

    public final String X;
    public final String Y;
    public final Bitmap.CompressFormat Z;

    dl3(String str, String str2, Bitmap.CompressFormat compressFormat) {
        this.X = str;
        this.Y = str2;
        this.Z = compressFormat;
    }
}
