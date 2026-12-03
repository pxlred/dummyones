package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rz extends Exception {
    public final int X;
    public final boolean Y;

    public rz(int i, boolean z) {
        super(u06.k(i, "AudioOutput write failed: "));
        this.Y = z;
        this.X = i;
    }
}
