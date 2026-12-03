package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zm3 extends vt8 implements x13 {
    public boolean i0;
    public /* synthetic */ uh8 j0;
    public /* synthetic */ v13 k0;
    public final /* synthetic */ Context l0;
    public final /* synthetic */ im1 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm3(Context context, im1 im1Var, ek1 ek1Var) {
        super(3, ek1Var);
        this.l0 = context;
        this.m0 = im1Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        zm3 zm3Var = new zm3(this.l0, this.m0, (ek1) obj3);
        zm3Var.j0 = (uh8) obj;
        zm3Var.k0 = (v13) obj2;
        return zm3Var.q(dj9.a);
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws Throwable {
        Activity activity;
        uh8 uh8Var = this.j0;
        v13 v13Var = this.k0;
        boolean z = this.i0;
        if (!z) {
            x32.R(obj);
            Context baseContext = this.l0;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (baseContext instanceof Activity) {
                    activity = (Activity) baseContext;
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            if (activity == null) {
                return null;
            }
            fy4 fy4Var = fy4.a;
            cy1 cy1Var = new cy1(this.m0, v13Var, (byte) 15);
            this.j0 = null;
            this.k0 = null;
            this.i0 = true;
            obj = fy4Var.b(activity, uh8Var, cy1Var, this);
            jm1 jm1Var = jm1.X;
            if (obj == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return (py4) obj;
    }
}
