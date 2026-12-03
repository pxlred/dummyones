package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ao5 implements tr5 {
    public static final jd7 k0;
    public static final jd7 l0;
    public final so2 X;
    public final aj0 Y;
    public final do5 Z;
    public final ArrayList h0;
    public final ArrayList i0;
    public int j0;

    static {
        xt2 xt2Var = fm3.Y;
        Object[] objArr = {"video/av01", "video/3gpp", "video/avc", "video/hevc", "video/mp4v-es", "video/x-vnd.on2.vp9", "video/apv", "video/dolby-vision"};
        m52.l(8, objArr);
        k0 = fm3.i(8, objArr);
        l0 = fm3.r("audio/mp4a-latm", "audio/3gpp", "audio/amr-wb", "audio/opus", "audio/vorbis", "audio/raw");
    }

    public ao5(so2 so2Var) {
        this.X = so2Var;
        aj0 aj0Var = new aj0((byte) 10);
        this.Y = aj0Var;
        this.Z = new do5(so2Var, aj0Var);
        this.h0 = new ArrayList();
        this.i0 = new ArrayList();
    }

    @Override // defpackage.tr5
    public final void G(ji5 ji5Var) {
        w02.z("Unsupported metadata", o32.Q(ji5Var));
        this.Y.R(ji5Var);
    }

    @Override // defpackage.tr5
    public final void R(int i, ByteBuffer byteBuffer, vf0 vf0Var) {
        ArrayList arrayList = this.h0;
        w02.z("Track id is invalid", i < arrayList.size());
        byteBuffer.getClass();
        int i2 = vf0Var.b;
        w02.A(byteBuffer.remaining() == i2);
        nc9 nc9Var = (nc9) arrayList.get(i);
        try {
            if (this.i0.contains(nc9Var)) {
                throw null;
            }
            this.Z.h(nc9Var, byteBuffer, vf0Var);
        } catch (IOException e) {
            throw new ur5("Failed to write sample for presentationTimeUs=" + vf0Var.a + ", size=" + i2, e);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ur5 ur5Var;
        try {
            byte[] bArr = new byte[8];
            int i = 7;
            while (true) {
                if (i < 0) {
                    break;
                }
                bArr[i] = 0;
                i--;
            }
            w02.A(bArr.length == 8);
            this.Z.b();
            ur5Var = null;
        } catch (IOException e) {
            ur5Var = new ur5("Failed to finish writing data", e);
        }
        try {
            this.X.close();
        } catch (IOException e2) {
            if (ur5Var == null) {
                ur5Var = new ur5("Failed to close output stream", e2);
            } else {
                r55.N("Mp4Muxer", "Failed to close output stream", e2);
            }
        }
        if (ur5Var != null) {
            throw ur5Var;
        }
    }

    @Override // defpackage.tr5
    public final int r0(jx2 jx2Var) {
        int i = this.j0;
        this.j0 = i + 1;
        nc9 nc9Var = new nc9(i, jx2Var);
        ArrayList arrayList = this.Z.c;
        arrayList.add(nc9Var);
        Collections.sort(arrayList, new tg((byte) 26));
        this.h0.add(nc9Var);
        return i;
    }
}
