package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.aw6;
import defpackage.bq3;
import defpackage.eq;
import defpackage.ge2;
import defpackage.nh4;
import defpackage.qi0;
import defpackage.wh4;
import defpackage.xh4;
import defpackage.zv6;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements bq3 {
    @Override // defpackage.bq3
    public final List a() {
        return ge2.X;
    }

    @Override // defpackage.bq3
    public final Object b(Context context) {
        context.getClass();
        eq eqVarD = eq.D(context);
        eqVarD.getClass();
        if (!((HashSet) eqVarD.Z).contains(ProcessLifecycleInitializer.class)) {
            qi0.p("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!xh4.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new wh4());
        }
        aw6 aw6Var = aw6.m0;
        aw6Var.getClass();
        aw6Var.i0 = new Handler();
        aw6Var.j0.d(nh4.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new zv6(aw6Var));
        return aw6Var;
    }
}
