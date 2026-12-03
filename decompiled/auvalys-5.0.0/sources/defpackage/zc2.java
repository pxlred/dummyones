package defpackage;

import android.media.metrics.EditingSession;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zc2 implements AutoCloseable {
    public EditingSession X;
    public boolean Y;

    @Override // java.lang.AutoCloseable
    public final void close() {
        EditingSession editingSession = this.X;
        if (editingSession != null) {
            editingSession.close();
            this.X = null;
        }
    }
}
