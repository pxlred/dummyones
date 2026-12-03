package defpackage;

import ai.onnxruntime.R;
import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sm4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public boolean j0;
    public final /* synthetic */ Context k0;
    public final /* synthetic */ yp4 l0;
    public final /* synthetic */ String m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm4(yp4 yp4Var, String str, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = yp4Var;
        this.m0 = str;
        this.k0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((sm4) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        String str = this.m0;
        yp4 yp4Var = this.l0;
        Context context = this.k0;
        switch (b) {
            case 0:
                return new sm4(yp4Var, str, context, ek1Var);
            default:
                return new sm4(context, yp4Var, str, ek1Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        String str = this.m0;
        yp4 yp4Var = this.l0;
        jm1 jm1Var = jm1.X;
        Context context = this.k0;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    sl4 sl4Var = sl4.a;
                    String str2 = yp4Var.a;
                    this.j0 = true;
                    obj = sl4Var.a(new gd3(str2, str, b2), this);
                    if (obj == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                vr4 vr4Var = (vr4) obj;
                if (!(vr4Var instanceof tr4)) {
                    k02.H(context, vr4Var);
                    break;
                } else {
                    e86 e86Var = jb9.a;
                    wl1.x(context, R.string.live_reported, null);
                    break;
                }
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    sl4 sl4Var2 = sl4.a;
                    vl4 vl4Var = yp4Var.c;
                    this.j0 = true;
                    if (sl4Var2.b(context, vl4Var, this) == jm1Var) {
                        break;
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                e86 e86Var2 = jb9.a;
                String string = context.getString(R.string.live_blocked, str);
                string.getClass();
                jb9.b(string, null);
                break;
        }
        return dj9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm4(Context context, yp4 yp4Var, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = context;
        this.l0 = yp4Var;
        this.m0 = str;
    }
}
