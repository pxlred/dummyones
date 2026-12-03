package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zv6 extends be2 {
    final /* synthetic */ aw6 this$0;

    /* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
    public static final class a extends be2 {
        final /* synthetic */ aw6 this$0;

        public a(aw6 aw6Var) {
            this.this$0 = aw6Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            aw6 aw6Var = this.this$0;
            int i = aw6Var.X + 1;
            aw6Var.X = i;
            if (i == 1 && aw6Var.h0) {
                aw6Var.j0.d(nh4.ON_START);
                aw6Var.h0 = false;
            }
        }
    }

    public zv6(aw6 aw6Var) {
        this.this$0 = aw6Var;
    }

    @Override // defpackage.be2, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = bf7.Y;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            fragmentFindFragmentByTag.getClass();
            ((bf7) fragmentFindFragmentByTag).X = this.this$0.l0;
        }
    }

    @Override // defpackage.be2, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        aw6 aw6Var = this.this$0;
        int i = aw6Var.Y - 1;
        aw6Var.Y = i;
        if (i == 0) {
            Handler handler = aw6Var.i0;
            handler.getClass();
            handler.postDelayed(aw6Var.k0, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        fq.n(activity, new a(this.this$0));
    }

    @Override // defpackage.be2, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        aw6 aw6Var = this.this$0;
        int i = aw6Var.X - 1;
        aw6Var.X = i;
        if (i == 0 && aw6Var.Z) {
            aw6Var.j0.d(nh4.ON_STOP);
            aw6Var.h0 = true;
        }
    }
}
