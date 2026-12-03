package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g95 extends Exception {
    public final String X;
    public final boolean Y;
    public final f95 Z;
    public final String h0;

    public g95(jx2 jx2Var, m95 m95Var, boolean z, int i) {
        this("Decoder init failed: [" + i + "], " + jx2Var, m95Var, jx2Var.o, z, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i));
    }

    public g95(String str, Throwable th, String str2, boolean z, f95 f95Var, String str3) {
        super(str, th);
        this.X = str2;
        this.Y = z;
        this.Z = f95Var;
        this.h0 = str3;
    }
}
