package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wu9 implements kv9 {
    public final SurfaceTexture a;
    public final cd7 b;
    public boolean c;
    public final LinkedHashMap d;

    public wu9(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
        cd7 cd7Var = new cd7(new mq9(this, (byte) 1));
        this.b = cd7Var;
        this.d = new LinkedHashMap();
        cd7Var.b(new Surface(surfaceTexture));
    }

    @Override // defpackage.kv9
    public final void a(ws0 ws0Var) {
        a32 a32Var = a32.h0;
        synchronized (this.d) {
            this.d.put(ws0Var, a32Var);
        }
    }

    @Override // defpackage.kv9
    public final void b(ws0 ws0Var) {
        synchronized (this.d) {
        }
    }

    @Override // defpackage.kv9
    public final cd7 c() {
        return this.b;
    }
}
