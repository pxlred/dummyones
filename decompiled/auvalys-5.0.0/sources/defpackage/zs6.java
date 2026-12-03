package defpackage;

import android.app.Application;
import android.net.Uri;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zs6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ it6 j0;
    public final /* synthetic */ Uri k0;
    public final /* synthetic */ cs6 l0;
    public final /* synthetic */ lt9 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zs6(it6 it6Var, Uri uri, cs6 cs6Var, lt9 lt9Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = it6Var;
        this.k0 = uri;
        this.l0 = cs6Var;
        this.m0 = lt9Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((zs6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new zs6(this.j0, this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            default:
                return new zs6(this.j0, this.k0, this.l0, this.m0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        cs6 cs6Var = this.l0;
        it6 it6Var = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                Application application = it6Var.b;
                Uri uri = this.k0;
                uri.getClass();
                return nl8.l(application, uri, cs6Var.f, it6Var.x() ? 1600 : 2048, this.m0);
            default:
                x32.R(obj);
                Application application2 = it6Var.b;
                Uri uri2 = this.k0;
                uri2.getClass();
                return nl8.l(application2, uri2, cs6Var.f, it6Var.x() ? 1600 : 2048, this.m0);
        }
    }
}
