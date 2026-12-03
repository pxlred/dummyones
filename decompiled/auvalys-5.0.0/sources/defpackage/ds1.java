package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ds1 implements kc0 {
    public static final vr8 j0 = yr8.f(new bs1((byte) 0));
    public final dm5 X;
    public final bv1 Y;
    public final BitmapFactory.Options Z;
    public final int h0;
    public final boolean i0;

    public ds1(ev5 ev5Var) {
        this.Y = new bv1((Context) ev5Var.Z);
        dm5 dm5Var = (dm5) ev5Var.h0;
        if (dm5Var == null) {
            dm5Var = (dm5) j0.get();
            dm5Var.getClass();
        }
        this.X = dm5Var;
        this.Z = (BitmapFactory.Options) ev5Var.i0;
        this.h0 = ev5Var.X;
        this.i0 = ev5Var.Y;
    }

    @Override // defpackage.kc0
    public final tk4 H(byte[] bArr) {
        return this.X.d(new cs1(this, bArr, (byte) 0));
    }

    @Override // defpackage.kc0
    public final tk4 v(Uri uri) {
        return this.X.d(new cs1(this, uri, (byte) 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064 A[RETURN] */
    @Override // defpackage.kc0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean z(String str) {
        String str2 = ao9.a;
        switch (str) {
            case "image/avif":
                return Build.VERSION.SDK_INT >= 34;
        }
    }
}
