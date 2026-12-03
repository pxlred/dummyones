package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kw2 implements pd2 {
    public final Context X;
    public final jw2 Y;
    public final Object Z = new Object();
    public Handler h0;
    public ThreadPoolExecutor i0;
    public ThreadPoolExecutor j0;
    public v62 k0;

    public kw2(Context context, jw2 jw2Var) {
        d6.v("Context cannot be null", context);
        this.X = context.getApplicationContext();
        this.Y = jw2Var;
    }

    @Override // defpackage.pd2
    public final void a(v62 v62Var) {
        synchronized (this.Z) {
            this.k0 = v62Var;
        }
        synchronized (this.Z) {
            try {
                if (this.k0 == null) {
                    return;
                }
                ThreadPoolExecutor threadPoolExecutor = this.i0;
                if (threadPoolExecutor == null) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new pg1("emojiCompat", (byte) 0));
                    threadPoolExecutor2.allowCoreThreadTimeOut(true);
                    this.j0 = threadPoolExecutor2;
                    this.i0 = threadPoolExecutor2;
                    threadPoolExecutor = threadPoolExecutor2;
                }
                threadPoolExecutor.execute(new zm2(this, (byte) 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.Z) {
            try {
                this.k0 = null;
                Handler handler = this.h0;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.h0 = null;
                ThreadPoolExecutor threadPoolExecutor = this.j0;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.i0 = null;
                this.j0 = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final cx2 c() {
        try {
            Context context = this.X;
            Object[] objArr = {this.Y};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            as0 as0VarA = iw2.a(context, Collections.unmodifiableList(arrayList));
            boolean z = as0VarA.X;
            if (z) {
                throw new RuntimeException(u06.l("fetchFonts failed (", z ? 1 : 0, ")"));
            }
            cx2[] cx2VarArr = (cx2[]) ((List) as0VarA.Y).get(0);
            if (cx2VarArr == null || cx2VarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return cx2VarArr[0];
        } catch (PackageManager.NameNotFoundException e) {
            df5.p("provider not found", e);
            return null;
        }
    }
}
