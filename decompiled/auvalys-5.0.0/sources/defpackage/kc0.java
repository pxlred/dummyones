package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface kc0 {
    default tk4 A(wc5 wc5Var) {
        byte[] bArr = wc5Var.k;
        if (bArr != null) {
            return H(bArr);
        }
        Uri uri = wc5Var.n;
        if (uri != null) {
            return v(uri);
        }
        return null;
    }

    tk4 H(byte[] bArr);

    tk4 v(Uri uri);

    boolean z(String str);
}
