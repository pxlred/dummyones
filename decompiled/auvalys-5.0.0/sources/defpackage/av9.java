package defpackage;

import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class av9 implements kv9 {
    public final us8 a;
    public final cd7 b;
    public boolean c;

    public av9(Surface surface, int i, int i2, us8 us8Var) {
        us8 ts8Var = Build.VERSION.SDK_INT >= 29 ? new ts8(us8Var, i, i2, u06.k(hashCode(), "ViewfinderExternalSurfaceHolder-")) : s57.L0;
        this.a = ts8Var;
        Surface surfaceF = ts8Var.f();
        surfaceF = surfaceF == null ? surface : surfaceF;
        cd7 cd7Var = new cd7(new zu7((Object) this, (Object) surfaceF, (Object) surface, (byte) 18));
        this.b = cd7Var;
        cd7Var.b(surfaceF);
    }

    @Override // defpackage.kv9
    public final cd7 c() {
        return this.b;
    }
}
