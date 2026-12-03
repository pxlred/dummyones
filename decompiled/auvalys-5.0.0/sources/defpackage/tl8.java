package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tl8 extends vt8 implements v13 {
    public am8 i0;
    public byte j0;
    public final /* synthetic */ x13 k0;
    public final /* synthetic */ am8 l0;
    public final /* synthetic */ zq5 m0;
    public final /* synthetic */ Context n0;
    public final /* synthetic */ zq5 o0;
    public final /* synthetic */ b86 p0;
    public final /* synthetic */ zq5 q0;
    public final /* synthetic */ zq5 r0;
    public final /* synthetic */ zq5 s0;
    public final /* synthetic */ a86 t0;
    public final /* synthetic */ a86 u0;
    public final /* synthetic */ zq5 v0;
    public final /* synthetic */ im1 w0;
    public final /* synthetic */ zq5 x0;
    public final /* synthetic */ zq5 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl8(x13 x13Var, am8 am8Var, zq5 zq5Var, Context context, zq5 zq5Var2, b86 b86Var, zq5 zq5Var3, zq5 zq5Var4, zq5 zq5Var5, a86 a86Var, a86 a86Var2, zq5 zq5Var6, im1 im1Var, zq5 zq5Var7, zq5 zq5Var8, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = x13Var;
        this.l0 = am8Var;
        this.m0 = zq5Var;
        this.n0 = context;
        this.o0 = zq5Var2;
        this.p0 = b86Var;
        this.q0 = zq5Var3;
        this.r0 = zq5Var4;
        this.s0 = zq5Var5;
        this.t0 = a86Var;
        this.u0 = a86Var2;
        this.v0 = zq5Var6;
        this.w0 = im1Var;
        this.x0 = zq5Var7;
        this.y0 = zq5Var8;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((tl8) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new tl8(this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c1, code lost:
    
        if (r2 == r9) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objX0;
        am8 am8Var;
        Object objX02;
        Bitmap bitmap;
        Object objX03;
        byte b = this.j0;
        x13 x13Var = this.k0;
        byte b2 = 2;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.m0;
        byte b3 = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            x32.R(obj);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            sl8 sl8Var = new sl8(this.l0, ek1Var, b3);
            this.j0 = (byte) 1;
            objX0 = rr5.x0(mw1Var, sl8Var, this);
            if (objX0 != jm1Var) {
            }
            return jm1Var;
        }
        if (b == 1) {
            x32.R(obj);
            objX0 = obj;
        } else {
            if (b != 2) {
                if (b != 3) {
                    if (b == 4) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                am8Var = this.i0;
                x32.R(obj);
                objX03 = obj;
                this.o0.setValue((i1a) objX03);
                b86 b86Var = this.p0;
                b86Var.i(b86Var.h() + 1);
                if (am8Var.f && !new File(am8Var.b, "current.mask").isFile()) {
                    this.i0 = null;
                    this.j0 = (byte) 4;
                    if (yd5.m(this.q0, this.o0, this.r0, this.n0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.p0, this.y0, this.m0, null, true, this) == jm1Var) {
                        return jm1Var;
                    }
                }
                return dj9Var;
            }
            am8Var = this.i0;
            x32.R(obj);
            objX02 = obj;
            bitmap = (Bitmap) objX02;
            if (bitmap != null) {
                yd5.n(R.string.poster_msg_sticker_unreadable, this.n0);
                x13Var.d(null, Boolean.FALSE, ((am8) zq5Var.getValue()).a());
                return dj9Var;
            }
            px1 px1Var2 = w32.a;
            nj8 nj8Var = new nj8(bitmap, am8Var, ek1Var, b2);
            this.i0 = am8Var;
            this.j0 = (byte) 3;
            objX03 = rr5.x0(px1Var2, nj8Var, this);
        }
        am8Var = (am8) objX0;
        if (am8Var.c.isEmpty() && !new File(am8Var.b, "current.png").isFile()) {
            x13Var.d(null, Boolean.FALSE, ((am8) zq5Var.getValue()).a());
            return dj9Var;
        }
        zq5Var.setValue(am8Var);
        px1 px1Var3 = w32.a;
        mw1 mw1Var2 = mw1.Z;
        sl8 sl8Var2 = new sl8(am8Var, ek1Var, (byte) 0);
        this.i0 = am8Var;
        this.j0 = (byte) 2;
        objX02 = rr5.x0(mw1Var2, sl8Var2, this);
        if (objX02 != jm1Var) {
            bitmap = (Bitmap) objX02;
            if (bitmap != null) {
            }
        }
        return jm1Var;
    }
}
