package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cs1 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds1 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cs1(ds1 ds1Var, Object obj, byte b) {
        this.a = b;
        this.b = ds1Var;
        this.c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        byte b = this.a;
        Object obj = this.c;
        ds1 ds1Var = this.b;
        switch (b) {
            case 0:
                byte[] bArr = (byte[]) obj;
                boolean z = ds1Var.i0;
                Bitmap bitmapT = l6a.t(bArr, bArr.length, ds1Var.Z, ds1Var.h0);
                return (!z || Build.VERSION.SDK_INT < 31) ? bitmapT : bitmapT.asShared();
            default:
                Uri uri = (Uri) obj;
                as1 as1VarA = ds1Var.Y.a();
                BitmapFactory.Options options = ds1Var.Z;
                int i = ds1Var.h0;
                boolean z2 = ds1Var.i0;
                try {
                    hs1 hs1Var = new hs1(uri, 0L, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 0);
                    cv1 cv1Var = (cv1) as1VarA;
                    cv1Var.j(hs1Var);
                    byte[] bArrCopyOf = new byte[1024];
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 != -1) {
                        if (i3 == bArrCopyOf.length) {
                            bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                        }
                        i2 = cv1Var.read(bArrCopyOf, i3, bArrCopyOf.length - i3);
                        if (i2 != -1) {
                            i3 += i2;
                        }
                    }
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i3);
                    Bitmap bitmapT2 = l6a.t(bArrCopyOf2, bArrCopyOf2.length, options, i);
                    if (z2 && Build.VERSION.SDK_INT >= 31) {
                        bitmapT2 = bitmapT2.asShared();
                    }
                    cv1Var.close();
                    return bitmapT2;
                } catch (Throwable th) {
                    ((cv1) as1VarA).close();
                    throw th;
                }
        }
    }
}
