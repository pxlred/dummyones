package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dl implements Application.ActivityLifecycleCallbacks {
    public final double a;
    public final /* synthetic */ fl b;

    public dl(fl flVar, p77 p77Var) {
        this.b = flVar;
        m77 m77Var = p77Var.a;
        o4 o4Var = ek3.a;
        Object obj = m77Var.b.n.a.get(ek3.d);
        this.a = ((Number) (obj == null ? Double.valueOf(1.0d) : obj)).doubleValue();
    }

    public final void a(Context context) {
        long j;
        double d = this.a;
        if (d == 1.0d) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
        fl flVar = this.b;
        p77 p77Var = (p77) ((WeakReference) flVar.Y).get();
        if (p77Var == null) {
            flVar.h();
            return;
        }
        s77 s77VarC = p77Var.c();
        if (s77VarC != null) {
            synchronized (s77VarC.c) {
                j = s77VarC.a.X;
            }
            s77VarC.b((long) (d * j));
        }
    }

    public final void b(Context context) {
        long j;
        if (this.a == 1.0d) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
        fl flVar = this.b;
        p77 p77Var = (p77) ((WeakReference) flVar.Y).get();
        if (p77Var == null) {
            flVar.h();
            return;
        }
        s77 s77VarC = p77Var.c();
        if (s77VarC != null) {
            synchronized (s77VarC.c) {
                j = s77VarC.a.X;
            }
            s77VarC.b(j);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
