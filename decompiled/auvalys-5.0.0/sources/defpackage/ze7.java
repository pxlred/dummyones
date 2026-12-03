package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import defpackage.bf7;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ze7 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, nh4 nh4Var) {
        nh4Var.getClass();
        if (activity instanceof bi4) {
            ei4 ei4VarG = ((bi4) activity).g();
            if (ei4VarG instanceof ei4) {
                ei4VarG.d(nh4Var);
            }
        }
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            bf7.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new bf7.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new bf7(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
