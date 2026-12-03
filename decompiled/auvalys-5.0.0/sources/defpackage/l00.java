package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l00 extends Exception {
    public final boolean X;

    /* JADX WARN: Illegal instructions before constructor call */
    public l00(int i, int i2, int i3, int i4, jx2 jx2Var, boolean z, vz vzVar) {
        StringBuilder sbU = u06.u("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        u06.v(i3, i4, ", ", ") ", sbU);
        sbU.append(jx2Var);
        sbU.append(z ? " (recoverable)" : "");
        super(sbU.toString(), vzVar);
        this.X = z;
    }
}
