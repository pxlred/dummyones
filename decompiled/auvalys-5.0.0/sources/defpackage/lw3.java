package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lw3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Bitmap k0;
    public final /* synthetic */ uw3 l0;
    public final /* synthetic */ ew3 m0;
    public final /* synthetic */ boolean n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lw3(Bitmap bitmap, uw3 uw3Var, ew3 ew3Var, boolean z, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = bitmap;
        this.l0 = uw3Var;
        this.m0 = ew3Var;
        this.n0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((lw3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                lw3 lw3Var = new lw3(this.k0, this.l0, this.m0, this.n0, ek1Var, (byte) 0);
                lw3Var.j0 = obj;
                return lw3Var;
            default:
                lw3 lw3Var2 = new lw3(this.k0, this.l0, this.m0, this.n0, ek1Var, (byte) 1);
                lw3Var2.j0 = obj;
                return lw3Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        Object tg7Var2;
        byte b = this.i0;
        boolean z = this.n0;
        ew3 ew3Var = this.m0;
        uw3 uw3Var = this.l0;
        Bitmap bitmap = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                try {
                    tg7Var = hk4.c(bitmap, uw3Var, ew3Var, z);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    return null;
                }
                return tg7Var;
            default:
                x32.R(obj);
                try {
                    tg7Var2 = hk4.c(bitmap, uw3Var, ew3Var, z);
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (tg7Var2 instanceof tg7) {
                    return null;
                }
                return tg7Var2;
        }
    }
}
