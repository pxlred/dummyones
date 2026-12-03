package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Choreographer;
import java.util.Random;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class iw3 implements Choreographer.FrameCallback {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ Object Y;

    public /* synthetic */ iw3(f13 f13Var) {
        this.Y = f13Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                try {
                    ((f13) obj).a();
                    break;
                } catch (RuntimeException e) {
                    Log.w("AuvalysIsland", "island failed", e);
                    return;
                }
            default:
                (Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new yw6((Context) obj, (byte) 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
                break;
        }
    }
}
