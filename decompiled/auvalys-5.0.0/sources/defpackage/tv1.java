package defpackage;

import android.media.MediaCodecInfo;
import android.util.Size;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tv1 implements vv1, ab5 {
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ tv1(int i, int i2, Object obj) {
        this.Z = obj;
        this.X = i;
        this.Y = i2;
    }

    @Override // defpackage.ab5
    public void d(ph3 ph3Var, int i) {
        ph3Var.Q(((cb5) this.Z).a.c, i, this.X, this.Y);
    }

    @Override // defpackage.vv1
    public int e(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.Z;
        int i = this.X;
        int i2 = this.Y;
        Size sizeG = se2.g(mediaCodecInfo, str, i, i2);
        if (sizeG == null) {
            return Integer.MAX_VALUE;
        }
        return Math.abs((i * i2) - (sizeG.getHeight() * sizeG.getWidth()));
    }
}
