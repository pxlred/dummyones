package defpackage;

import ai.onnxruntime.R;
import android.graphics.Bitmap;
import android.net.Uri;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ms6 extends vt8 implements v13 {
    public int i0;
    public wc6 j0;
    public byte k0;
    public final /* synthetic */ it6 l0;
    public final /* synthetic */ Uri m0;
    public final /* synthetic */ mr6 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms6(it6 it6Var, Uri uri, mr6 mr6Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = it6Var;
        this.m0 = uri;
        this.n0 = mr6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ms6) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new ms6(this.l0, this.m0, this.n0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
    
        if (r6.h0(r13, false, r12) != r7) goto L29;
     */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        int i;
        ad6 ad6Var;
        byte b = this.k0;
        it6 it6Var = this.l0;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            it6Var.Z(true);
            int i2 = it6Var.x() ? 1600 : 2048;
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            sd3 sd3Var = new sd3(it6Var, this.m0, i2, (ek1) null);
            this.i0 = i2;
            this.k0 = (byte) 1;
            Object objX0 = rr5.x0(mw1Var, sd3Var, this);
            if (objX0 != jm1Var) {
                i = i2;
                obj = objX0;
            }
            return jm1Var;
        }
        if (b == 1) {
            i = this.i0;
            x32.R(obj);
        } else {
            if (b != 2) {
                if (b != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                it6Var.v.setValue(Boolean.FALSE);
                it6Var.i(new vq6((byte) 16));
                it6Var.V();
                return dj9.a;
            }
            i = this.i0;
            ad6Var = this.j0;
            x32.R(obj);
            Bitmap bitmap = ((wc6) ad6Var).a;
            this.j0 = null;
            this.i0 = i;
            this.k0 = (byte) 3;
        }
        ad6 ad6Var2 = (ad6) obj;
        it6Var.Z(false);
        f28 f28Var = it6Var.E;
        if (!(ad6Var2 instanceof wc6)) {
            if (tt3.o0(ad6Var2, xc6.a)) {
                f28Var.i(new Integer(R.string.poster_msg_out_of_memory));
            } else if (tt3.o0(ad6Var2, yc6.a)) {
                f28Var.i(new Integer(R.string.poster_msg_photo_too_large));
            } else {
                if (!tt3.o0(ad6Var2, zc6.a)) {
                    k91.d();
                    return null;
                }
                f28Var.i(new Integer(R.string.poster_msg_photo_unreadable));
            }
            return dj9.a;
        }
        it6Var.h();
        it6Var.m();
        px1 px1Var2 = w32.a;
        mw1 mw1Var2 = mw1.Z;
        wc6 wc6Var = (wc6) ad6Var2;
        qd6 qd6Var = new qd6(this.n0, wc6Var, null, (byte) 2);
        this.j0 = wc6Var;
        this.i0 = i;
        this.k0 = (byte) 2;
        if (rr5.x0(mw1Var2, qd6Var, this) != jm1Var) {
            ad6Var = ad6Var2;
            Bitmap bitmap2 = ((wc6) ad6Var).a;
            this.j0 = null;
            this.i0 = i;
            this.k0 = (byte) 3;
        }
        return jm1Var;
    }
}
