package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class es6 extends vt8 implements v13 {
    public final /* synthetic */ fs6 i0;
    public final /* synthetic */ Uri j0;
    public final /* synthetic */ long k0;
    public final /* synthetic */ int l0;
    public final /* synthetic */ int m0;
    public final /* synthetic */ lt9 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es6(fs6 fs6Var, Uri uri, long j, int i, int i2, lt9 lt9Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = fs6Var;
        this.j0 = uri;
        this.k0 = j;
        this.l0 = i;
        this.m0 = i2;
        this.n0 = lt9Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((es6) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new es6(this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, ek1Var);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        x32.R(obj);
        fs6 fs6Var = this.i0;
        Context context = fs6Var.a;
        Uri uri = this.j0;
        uri.getClass();
        final long j = fs6Var.n;
        final int iMax = Math.max(2, this.l0 / 2);
        final int iMax2 = Math.max(2, this.m0 / 2);
        if (j > 0) {
            int i = (int) ((30 * j) / 1000);
            final int i2 = i < 1 ? 1 : i;
            final long j2 = this.k0;
            final lt9 lt9Var = this.n0;
            List list = (List) nl8.L(context, uri, new h13() { // from class: jt9
                @Override // defpackage.h13
                public final Object b(Object obj2) {
                    MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) obj2;
                    mediaMetadataRetriever.getClass();
                    int i3 = i2;
                    ArrayList arrayList = new ArrayList(i3);
                    int i4 = 0;
                    for (int i5 = 0; i5 < i3; i5++) {
                        long j3 = ((i5 * 1000) / 30) + (j2 - j);
                        if (j3 < 0) {
                            j3 = 0;
                        }
                        int i6 = iMax;
                        int i7 = iMax2;
                        Bitmap bitmapQ = nl8.q(mediaMetadataRetriever, j3, Math.max(i6, i7), lt9Var);
                        if (bitmapQ == null) {
                            break;
                        }
                        if (bitmapQ.getWidth() != i6 || bitmapQ.getHeight() != i7) {
                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapQ, i6, i7, true);
                            if (bitmapCreateScaledBitmap != bitmapQ) {
                                bitmapQ.recycle();
                            }
                            bitmapCreateScaledBitmap.getClass();
                            bitmapQ = bitmapCreateScaledBitmap;
                        }
                        arrayList.add(bitmapQ);
                    }
                    if (arrayList.size() >= i3) {
                        return arrayList;
                    }
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj3 = arrayList.get(i4);
                        i4++;
                        ((Bitmap) obj3).recycle();
                    }
                    return ge2.X;
                }
            });
            if (list != null) {
                return list;
            }
        }
        return ge2.X;
    }
}
