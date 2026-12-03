package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yy0 implements AutoCloseable {
    public final long X;
    public final y13 Y;
    public final f13 Z;

    public yy0(long j, y13 y13Var, f13 f13Var) {
        this.X = j;
        this.Y = y13Var;
        this.Z = f13Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.Z.a();
    }
}
