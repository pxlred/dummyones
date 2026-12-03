package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oe5 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public VolumeProvider e;
    public final /* synthetic */ Handler f;
    public final /* synthetic */ jj6 g;

    public oe5(int i, int i2, int i3, String str, Handler handler, jj6 jj6Var) {
        this.f = handler;
        this.g = jj6Var;
        this.a = i;
        this.b = i2;
        this.d = i3;
        this.c = str;
    }

    public final VolumeProvider a() {
        oe5 oe5Var;
        if (this.e != null) {
            oe5Var = this;
        } else if (Build.VERSION.SDK_INT >= 30) {
            oe5Var = this;
            oe5Var.e = new bw9(oe5Var, this.a, this.b, this.d, this.c);
        } else {
            oe5Var = this;
            oe5Var.e = new cw9(oe5Var, oe5Var.a, oe5Var.b, oe5Var.d);
        }
        return oe5Var.e;
    }
}
