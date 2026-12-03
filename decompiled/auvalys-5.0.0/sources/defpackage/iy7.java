package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iy7 implements jy7 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final jy7 b;

    public iy7(jy7 jy7Var) {
        this.b = jy7Var;
    }

    @Override // defpackage.jy7
    public final void a(ly7 ly7Var) {
        if (this.a.get()) {
            return;
        }
        this.b.a(ly7Var);
    }

    public final void b() {
        this.a.set(true);
    }
}
