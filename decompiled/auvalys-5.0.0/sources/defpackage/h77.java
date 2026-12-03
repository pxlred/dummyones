package defpackage;

import java.io.Closeable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h77 implements Closeable {
    public final lg0 X;
    public final kg0 Y;
    public final /* synthetic */ fl Z;

    public h77(lg0 lg0Var, kg0 kg0Var, fl flVar) {
        this.Z = flVar;
        this.X = lg0Var;
        this.Y = kg0Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.Z.a(true, true, null);
    }
}
