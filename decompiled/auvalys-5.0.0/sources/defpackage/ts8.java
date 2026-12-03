package defpackage;

import android.view.Surface;
import android.view.SurfaceControl;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ts8 implements us8 {
    public final SurfaceControl X;

    public ts8(us8 us8Var, int i, int i2, String str) {
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName(str).setBufferSize(i, i2).setParent(((ts8) us8Var).X).build();
        surfaceControlBuild.getClass();
        this.X = surfaceControlBuild;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        try {
            transaction.setVisibility(surfaceControlBuild, true).apply();
            transaction.close();
        } finally {
        }
    }

    @Override // defpackage.us8
    public final void a() {
        this.X.release();
    }

    @Override // defpackage.us8
    public final void b() throws IOException {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        try {
            transaction.reparent(this.X, null).apply();
            transaction.close();
        } finally {
        }
    }

    @Override // defpackage.us8
    public final Surface f() {
        return new Surface(this.X);
    }

    @Override // defpackage.us8
    public final boolean g(us8 us8Var) {
        if (!this.X.isValid()) {
            return false;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        try {
            transaction.reparent(this.X, ((ts8) us8Var).X).apply();
            transaction.close();
            return true;
        } finally {
        }
    }

    public ts8(SurfaceControl surfaceControl) {
        this.X = surfaceControl;
    }
}
