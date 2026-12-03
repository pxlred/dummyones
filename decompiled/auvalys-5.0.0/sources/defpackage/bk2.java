package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import java.nio.ByteBuffer;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bk2 extends ck2 {
    public final eq I0;
    public final LogSessionId J0;
    public boolean K0;

    public bk2(eq eqVar, uy0 uy0Var, zw zwVar, LogSessionId logSessionId) {
        super(1, uy0Var, zwVar);
        this.I0 = eqVar;
        this.J0 = logSessionId;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    @Override // defpackage.ck2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H() {
        ut1 ut1VarA = this.x0.a();
        if (ut1VarA != null) {
            if (this.K0) {
                if (this.x0.f()) {
                    this.K0 = false;
                    return true;
                }
            } else {
                if (this.y0.c()) {
                    ByteBuffer byteBuffer = ut1VarA.i0;
                    byteBuffer.getClass();
                    byteBuffer.limit(0);
                    ut1VarA.a(4);
                    this.z0 = this.x0.f();
                    return false;
                }
                ByteBuffer byteBufferE = this.y0.e();
                if (byteBufferE != null) {
                    ut1VarA.g(byteBufferE.limit());
                    ut1VarA.i0.put(byteBufferE).flip();
                    MediaCodec.BufferInfo bufferInfoH = this.y0.h();
                    bufferInfoH.getClass();
                    ut1VarA.k0 = bufferInfoH.presentationTimeUs;
                    ut1VarA.Y = bufferInfoH.flags;
                    this.y0.k();
                    this.K0 = true;
                    if (this.x0.f()) {
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.ck2
    public final void I(jx2 jx2Var) throws gm2 {
        w02.A(!Q(jx2Var));
        LogSessionId logSessionId = this.J0;
        eq eqVar = this.I0;
        yu1 yu1VarE = ((ii) eqVar.Y).e(f72.A(jx2Var), jx2Var, null, false, logSessionId);
        eqVar.Z = yu1VarE.getName();
        this.y0 = yu1VarE;
    }

    @Override // defpackage.ck2
    public final boolean Q(jx2 jx2Var) {
        return Objects.equals(jx2Var.o, "audio/raw") && ao9.E(jx2Var.I);
    }

    @Override // defpackage.ha0
    public final String i() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
