package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class el implements ComponentCallbacks2 {
    public final /* synthetic */ fl X;

    public el(fl flVar) {
        this.X = flVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        fl flVar = this.X;
        synchronized (flVar) {
            if (((p77) ((WeakReference) flVar.Y).get()) == null) {
                flVar.h();
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        s77 s77VarC;
        long jG;
        fl flVar = this.X;
        synchronized (flVar) {
            try {
                p77 p77Var = (p77) ((WeakReference) flVar.Y).get();
                if (p77Var != null) {
                    m77 m77Var = p77Var.a;
                    if (i >= 40) {
                        s77 s77VarC2 = p77Var.c();
                        if (s77VarC2 != null) {
                            s77VarC2.a();
                        }
                    } else if (i >= 20) {
                        ((dl) flVar.Z).a(m77Var.a);
                    } else if (i >= 10 && (s77VarC = p77Var.c()) != null) {
                        synchronized (s77VarC.c) {
                            jG = ((ie0) s77VarC.a.Z).g();
                        }
                        long j = jG / 2;
                        synchronized (s77VarC.c) {
                            ((ie0) s77VarC.a.Z).l(j);
                        }
                    }
                } else {
                    flVar.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
