package defpackage;

import android.content.BroadcastReceiver;
import com.auvalys.music.feature.widget.WidgetControlReceiver;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class yn9 implements Runnable {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ p1 Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;

    public /* synthetic */ yn9(fa5 fa5Var, vc7 vc7Var, WidgetControlReceiver widgetControlReceiver, BroadcastReceiver.PendingResult pendingResult) {
        this.Y = fa5Var;
        this.Z = vc7Var;
        this.h0 = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.X) {
            case 0:
                lz7 lz7Var = (lz7) this.Y;
                vp2 vp2Var = (vp2) this.Z;
                uy7 uy7Var = (uy7) this.h0;
                try {
                    if (!(lz7Var.X instanceof d1)) {
                        vp2Var.run();
                        lz7Var.k(uy7Var);
                        break;
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    lz7Var.l(th);
                    return;
                }
            default:
                fa5 fa5Var = (fa5) this.Y;
                vc7 vc7Var = (vc7) this.Z;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.h0;
                int i = WidgetControlReceiver.a;
                if (!fa5Var.isDone()) {
                    fa5Var.cancel(true);
                }
                WidgetControlReceiver.a(vc7Var, pendingResult);
                break;
        }
    }

    public /* synthetic */ yn9(lz7 lz7Var, vp2 vp2Var, uy7 uy7Var) {
        this.Y = lz7Var;
        this.Z = vp2Var;
        this.h0 = uy7Var;
    }
}
