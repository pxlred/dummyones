package defpackage;

import android.media.MediaCodec;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class e95 extends st1 {
    public final int X;

    public e95(IllegalStateException illegalStateException, f95 f95Var) {
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(f95Var == null ? null : f95Var.a);
        super(sb.toString(), illegalStateException);
        boolean z = illegalStateException instanceof MediaCodec.CodecException;
        if (z) {
            ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        this.X = z ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0;
    }
}
