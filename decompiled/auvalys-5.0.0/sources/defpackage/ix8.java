package defpackage;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ix8 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ix8(Object obj, Handler handler, byte b) {
        super(handler);
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        switch (this.a) {
            case 0:
                jx8 jx8Var = (jx8) this.b;
                int iA = jx8Var.a();
                if (iA != jx8Var.i) {
                    jx8Var.i = iA;
                    jx8Var.d.b(iA == 0 ? 0.0f : 1.0f);
                    jx8Var.b(iA / jx8Var.g, iA == 0);
                }
                if (((Boolean) jx8Var.b.T0(dg6.C)).booleanValue()) {
                    nh6 nh6Var = (nh6) jx8Var.c.a();
                    if (iA != 0 || !nh6Var.h0()) {
                        if (iA > 0 && jx8Var.j) {
                            jx8Var.j = false;
                            nh6Var.V(true);
                            break;
                        }
                    } else {
                        jx8Var.j = true;
                        nh6Var.V(false);
                        break;
                    }
                }
                break;
            default:
                super.onChange(z);
                break;
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        switch (this.a) {
            case 1:
                ((hg0) this.b).b(dj9.a);
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }
}
