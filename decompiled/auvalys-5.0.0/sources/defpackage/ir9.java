package defpackage;

import android.hardware.display.DisplayManager;
import android.view.Choreographer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ir9 implements DisplayManager.DisplayListener {
    public final Choreographer X;
    public final DisplayManager Y;
    public volatile long Z = -9223372036854775807L;
    public volatile long h0 = -9223372036854775807L;

    public ir9(Choreographer choreographer, DisplayManager displayManager) {
        this.X = choreographer;
        this.Y = displayManager;
    }

    public abstract void a();

    public abstract void b();

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
