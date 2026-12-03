package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k56 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Context l0;
    public final /* synthetic */ String m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k56(Context context, String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = context;
        this.m0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((k56) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        String str = this.m0;
        Context context = this.l0;
        switch (b) {
            case 0:
                k56 k56Var = new k56(context, str, ek1Var, (byte) 0);
                k56Var.k0 = obj;
                return k56Var;
            default:
                k56 k56Var2 = new k56(context, str, ek1Var, (byte) 1);
                k56Var2.k0 = obj;
                return k56Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        switch (this.i0) {
            case 0:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (!z) {
                    x32.R(obj);
                    v2a v2aVar = sd0.s;
                    if (v2aVar == null || !v2aVar.d()) {
                        v2aVar = null;
                    }
                    if (v2aVar == null) {
                        v2aVar = null;
                    }
                    if (v2aVar == null) {
                        Handler handler = io5.a;
                        io5.a(this.l0, R.string.menus_msg_not_available, new Object[0], false);
                        return dj9Var;
                    }
                    String str = "playlist:" + this.m0;
                    this.k0 = null;
                    this.j0 = true;
                    if (v2aVar.i(str, true, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                tg7Var = dj9Var;
                Context context = this.l0;
                if (!(tg7Var instanceof tg7)) {
                    Handler handler2 = io5.a;
                    io5.a(context, R.string.menus_msg_synced, new Object[0], false);
                }
                Context context2 = this.l0;
                if (ug7.a(tg7Var) != null) {
                    Handler handler3 = io5.a;
                    io5.a(context2, R.string.menus_msg_account_failed, new Object[0], false);
                }
                return dj9Var;
            default:
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                try {
                    if (!z2) {
                        x32.R(obj);
                        Context context3 = this.l0;
                        String str2 = this.m0;
                        js2 js2VarF = l80.F(new id(y76.D(context3).a().A().g(str2), (byte) 11));
                        dk0 dk0Var = new dk0(str2, context3, (byte) 18);
                        this.k0 = null;
                        this.j0 = true;
                        if (js2VarF.a(dk0Var, this) == jm1Var2) {
                            return jm1Var2;
                        }
                    } else {
                        if (!z2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (Throwable unused) {
                }
                return dj9.a;
        }
    }
}
