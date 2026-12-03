package defpackage;

import android.media.MediaCodecInfo;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sv1 implements vv1, bl4, pf5, ui1 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sv1(Object obj, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = i;
    }

    @Override // defpackage.ui1
    public void accept(Object obj) {
        ((jj6) obj).j0((ty) this.Z, this.Y);
    }

    @Override // defpackage.bl4
    public void b(Object obj) {
        ((lh6) obj).H(((ag6) this.Z).a, this.Y ? 1 : 0);
    }

    @Override // defpackage.vv1
    public int e(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.Z;
        gt gtVar = se2.a;
        MediaCodecInfo.EncoderCapabilities encoderCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getEncoderCapabilities();
        encoderCapabilities.getClass();
        return encoderCapabilities.isBitrateModeSupported(this.Y ? 1 : 0) ? 0 : Integer.MAX_VALUE;
    }

    @Override // defpackage.pf5
    public Object i(tc5 tc5Var, md5 md5Var, int i) {
        byte b = this.X;
        boolean z = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 2:
                return tc5Var.w(md5Var, fm3.n((fc5) obj), z ? -1 : tc5Var.t.m0(), z ? -9223372036854775807L : tc5Var.t.K0());
            default:
                return tc5Var.w(md5Var, (List) obj, z ? -1 : tc5Var.t.m0(), z ? -9223372036854775807L : tc5Var.t.K0());
        }
    }

    public /* synthetic */ sv1(Object obj, boolean z, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = z;
    }
}
