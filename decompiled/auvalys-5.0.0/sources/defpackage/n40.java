package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.auvalys.music.MainActivity;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n40 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ bq c;

    public /* synthetic */ n40(bq bqVar, byte b) {
        this.a = b;
        this.c = bqVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        byte b = this.a;
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        byte b = this.a;
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        byte b = this.a;
        activity.getClass();
        switch (b) {
            case 0:
                if (activity instanceof MainActivity) {
                    p50 p50Var = p50.a;
                    p50.e();
                    break;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        byte b = this.a;
        activity.getClass();
        switch (b) {
            case 0:
                if (activity instanceof MainActivity) {
                    p50 p50Var = p50.a;
                    k50 k50Var = (k50) p50.c.getValue();
                    if (k50Var instanceof i50) {
                        i50 i50Var = (i50) k50Var;
                        if (i50Var.b) {
                            bq bqVar = this.c;
                            rr5.Y(bqVar.b, null, null, new k0(i50Var, bqVar, null, (byte) 15), 3);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        byte b = this.a;
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        byte b = this.a;
        activity.getClass();
        switch (b) {
            case 0:
                int i = this.b;
                this.b = i + 1;
                if (i == 0) {
                    q41 q41Var = q41.a;
                    bq bqVar = this.c;
                    q41.i = false;
                    q41Var.c(bqVar);
                    break;
                }
                break;
            default:
                int i2 = this.b;
                this.b = i2 + 1;
                if (i2 == 0) {
                    yi8 yi8Var = fb3.e;
                    if (yi8Var == null || !yi8Var.d()) {
                        bq bqVar2 = this.c;
                        fb3.e = rr5.Y(bqVar2.b, null, null, new n6(bqVar2, null, (byte) 2), 3);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        byte b = this.a;
        activity.getClass();
        switch (b) {
            case 0:
                int i = this.b - 1;
                int i2 = i >= 0 ? i : 0;
                this.b = i2;
                if (i2 == 0) {
                    p50 p50Var = p50.a;
                    p50.e();
                    q41 q41Var = q41.a;
                    bq bqVar = this.c;
                    q41.i = true;
                    q41Var.c(bqVar);
                    break;
                }
                break;
            default:
                int i3 = this.b - 1;
                this.b = i3 >= 0 ? i3 : 0;
                break;
        }
    }
}
