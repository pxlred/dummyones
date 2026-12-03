package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rg5 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Context l0;
    public final /* synthetic */ wp7 m0;
    public final /* synthetic */ h13 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rg5(Context context, wp7 wp7Var, h13 h13Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = context;
        this.m0 = wp7Var;
        this.n0 = h13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((rg5) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                rg5 rg5Var = new rg5(this.l0, this.m0, this.n0, ek1Var, (byte) 0);
                rg5Var.k0 = obj;
                return rg5Var;
            default:
                rg5 rg5Var2 = new rg5(this.l0, this.m0, this.n0, ek1Var, (byte) 1);
                rg5Var2.k0 = obj;
                return rg5Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object tg7Var;
        Object objX0;
        Object tg7Var2;
        Object objX02;
        byte b = this.i0;
        wp7 wp7Var = this.m0;
        Object obj2 = ge2.X;
        h13 h13Var = this.n0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                boolean z = this.j0;
                ek1 ek1Var = null;
                try {
                    if (!z) {
                        x32.R(obj);
                        px1 px1Var = w32.a;
                        mw1 mw1Var = mw1.Z;
                        qg5 qg5Var = new qg5(h13Var, null, (byte) 0);
                        this.k0 = null;
                        this.j0 = true;
                        objX0 = rr5.x0(mw1Var, qg5Var, this);
                        if (objX0 == jm1Var) {
                            break;
                        }
                    } else if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                        objX0 = obj;
                    }
                    tg7Var = (List) objX0;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (ug7.a(tg7Var) == null) {
                    obj2 = tg7Var;
                }
                ge2 ge2Var = (List) obj2;
                boolean zIsEmpty = ge2Var.isEmpty();
                Context context = this.l0;
                if (zIsEmpty) {
                    Handler handler = io5.a;
                    io5.a(context, R.string.menus_msg_no_songs, new Object[0], false);
                } else {
                    ck1 ck1Var = qh5.a;
                    th6 th6Var = wp7Var.b;
                    context.getClass();
                    ck1Var.getClass();
                    th6Var.getClass();
                    if (!ge2Var.isEmpty()) {
                        rr5.Y(ck1Var, null, null, new oi6(th6Var, context, ge2Var, ek1Var, (byte) 0), 3);
                    }
                }
                break;
            default:
                boolean z2 = this.j0;
                ek1 ek1Var2 = null;
                try {
                    if (!z2) {
                        x32.R(obj);
                        px1 px1Var2 = w32.a;
                        mw1 mw1Var2 = mw1.Z;
                        qg5 qg5Var2 = new qg5(h13Var, null, (byte) 2);
                        this.k0 = null;
                        this.j0 = true;
                        objX02 = rr5.x0(mw1Var2, qg5Var2, this);
                        if (objX02 == jm1Var) {
                            break;
                        }
                    } else if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        break;
                    } else {
                        x32.R(obj);
                        objX02 = obj;
                    }
                    tg7Var2 = (List) objX02;
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (ug7.a(tg7Var2) == null) {
                    obj2 = tg7Var2;
                }
                ge2 ge2Var2 = (List) obj2;
                boolean zIsEmpty2 = ge2Var2.isEmpty();
                Context context2 = this.l0;
                if (zIsEmpty2) {
                    Handler handler2 = io5.a;
                    io5.a(context2, R.string.menus_msg_no_songs, new Object[0], false);
                } else {
                    ck1 ck1Var2 = qh5.a;
                    th6 th6Var2 = wp7Var.b;
                    context2.getClass();
                    ck1Var2.getClass();
                    th6Var2.getClass();
                    if (!ge2Var2.isEmpty()) {
                        rr5.Y(ck1Var2, null, null, new oi6(th6Var2, context2, ge2Var2, ek1Var2, (byte) 1), 3);
                    }
                }
                break;
        }
        return null;
    }
}
