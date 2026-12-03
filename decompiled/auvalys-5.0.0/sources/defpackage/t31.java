package defpackage;

import android.util.CloseGuard;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t31 implements u31 {
    public final CloseGuard X = new CloseGuard();

    @Override // defpackage.u31
    public final void a() {
        this.X.warnIfOpen();
    }

    @Override // defpackage.u31
    public final void c() {
        this.X.open("close");
    }

    @Override // defpackage.u31
    public final void close() {
        this.X.close();
    }
}
