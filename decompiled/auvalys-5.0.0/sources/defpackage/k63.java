package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k63 extends p63 {
    public final int b;
    public final boolean c;

    public k63(int i, boolean z) {
        super("GRAPH_ERROR");
        this.b = i;
        this.c = z;
    }

    @Override // defpackage.p63
    public final String toString() {
        return this.a + "(cameraError=" + ao0.a(this.b) + ", willAttemptRetry=" + this.c + ")";
    }
}
