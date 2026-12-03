package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mc0 implements kc0 {
    public final Bitmap X;

    public mc0() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(9, 16, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(-16777216);
        this.X = bitmapCreateBitmap;
    }

    @Override // defpackage.kc0
    public tk4 H(byte[] bArr) {
        bArr.getClass();
        return new tl3(this.X);
    }

    @Override // defpackage.kc0
    public tk4 v(Uri uri) {
        uri.getClass();
        return new tl3(this.X);
    }

    @Override // defpackage.kc0
    public boolean z(String str) {
        return tj5.h(str);
    }

    public mc0(Bitmap bitmap) {
        bitmap.getClass();
        this.X = bitmap;
    }
}
