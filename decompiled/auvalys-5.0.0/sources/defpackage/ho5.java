package defpackage;

import android.content.Context;
import android.widget.Toast;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ho5 implements Runnable {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ ho5(ar9 ar9Var, boolean z, zq9 zq9Var) {
        this.Z = ar9Var;
        this.Y = z;
        this.h0 = zq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zq9 zq9Var;
        switch (this.X) {
            case 0:
                Toast.makeText((Context) this.Z, (String) this.h0, this.Y ? 1 : 0).show();
                return;
            default:
                ar9 ar9Var = (ar9) this.Z;
                boolean z = this.Y;
                zq9 zq9Var2 = (zq9) this.h0;
                try {
                    synchronized (ar9Var.e) {
                        try {
                            if (!ar9Var.g || !z) {
                                while (true) {
                                    synchronized (ar9Var.e) {
                                        zq9Var = (zq9) ar9Var.f.poll();
                                    }
                                    if (zq9Var == null) {
                                        zq9Var2.run();
                                    } else {
                                        zq9Var.run();
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Exception e) {
                    ar9Var.b(e);
                    return;
                }
        }
    }

    public /* synthetic */ ho5(Context context, String str, boolean z) {
        this.Z = context;
        this.h0 = str;
        this.Y = z;
    }
}
