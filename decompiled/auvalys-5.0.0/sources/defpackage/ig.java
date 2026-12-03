package defpackage;

import android.os.Trace;
import android.view.MotionEvent;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ig implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ rg Y;

    public /* synthetic */ ig(rg rgVar, byte b) {
        this.X = b;
        this.Y = rgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        rg rgVar = this.Y;
        switch (b) {
            case 0:
                et etVar = rgVar.p0;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!etVar.isEmpty()) {
                    try {
                        ((f13) etVar.removeLast()).a();
                    } finally {
                        Trace.endSection();
                    }
                }
                return;
            case 1:
                rgVar.C1 = false;
                MotionEvent motionEvent = rgVar.s1;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    rgVar.G(motionEvent);
                    return;
                } else {
                    qi0.p("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
            case 2:
                rg.i(rgVar.getRoot());
                return;
            default:
                rg.i(rgVar.getRoot());
                return;
        }
    }
}
