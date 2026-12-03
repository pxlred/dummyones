package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dk2 extends ck2 {
    public final eq I0;
    public final int J0;
    public final ArrayList K0;
    public final long L0;
    public final LogSessionId M0;
    public int N0;
    public long O0;

    public dk2(eq eqVar, int i, uy0 uy0Var, zw zwVar, LogSessionId logSessionId, int i2) {
        super(2, uy0Var, zwVar);
        this.I0 = eqVar;
        this.J0 = i;
        this.M0 = logSessionId;
        this.K0 = new ArrayList();
        this.N0 = -1;
        this.O0 = -9223372036854775807L;
        this.L0 = i2 != -2147483647 ? 1000000 / i2 : -9223372036854775807L;
    }

    @Override // defpackage.ck2
    public final boolean H() {
        if (this.y0.c()) {
            this.x0.e();
            this.z0 = true;
            return false;
        }
        MediaCodec.BufferInfo bufferInfoH = this.y0.h();
        if (bufferInfoH != null) {
            long j = bufferInfoH.presentationTimeUs;
            long j2 = j - this.w0;
            if (j2 >= 0) {
                ArrayList arrayList = this.K0;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (((Long) arrayList.get(i)).longValue() == j) {
                        arrayList.remove(i);
                    }
                }
                long j3 = this.O0;
                long j4 = this.L0;
                if (j4 != -9223372036854775807L && j3 != -9223372036854775807L && j2 < j3) {
                    this.y0.k();
                    return true;
                }
                if (this.x0.c() != this.N0 && this.x0.g(j2)) {
                    this.y0.f(j2);
                    if (j4 != -9223372036854775807L) {
                        long j5 = this.O0;
                        this.O0 = j5 == -9223372036854775807L ? j2 + j4 : j5 + j4;
                    }
                    return true;
                }
            }
            this.y0.k();
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
    
        if (android.os.Build.MODEL.startsWith("SM-F936") != false) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0164  */
    @Override // defpackage.ck2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(jx2 jx2Var) throws gm2 {
        boolean z;
        String str;
        this.x0.getClass();
        boolean z2 = v81.h(jx2Var.E) && this.J0 == 1;
        Surface inputSurface = this.x0.getInputSurface();
        inputSurface.getClass();
        LogSessionId logSessionId = this.M0;
        eq eqVar = this.I0;
        ii iiVar = (ii) eqVar.Y;
        if (v81.h(jx2Var.E)) {
            if (z2) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 31) {
                    v81 v81Var = jx2Var.E;
                    v81Var.getClass();
                    int i2 = v81Var.c;
                    if (!Build.MANUFACTURER.equals("Google") || !Build.ID.startsWith("TP1A")) {
                        if (i2 == 7) {
                            String str2 = Build.MODEL;
                            if (!str2.startsWith("SM-F936") && !str2.startsWith("SM-F916") && !str2.startsWith("SM-F721") && !str2.equals("SM-X900")) {
                                if (i < 34) {
                                    if (i2 == 6) {
                                    }
                                }
                            }
                        }
                    }
                }
                throw ii.f(jx2Var, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw ii.f(jx2Var, "Decoding HDR is not supported on this device.");
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && jx2Var.v >= 7680 && jx2Var.w >= 4320 && (str = jx2Var.o) != null && str.equals("video/hevc")) {
            String str3 = Build.MODEL;
            if (str3.equals("SM-F711U1") || str3.equals("SM-F926U1")) {
                throw ii.f(jx2Var, "Decoding 8k is not supported on this device.");
            }
        }
        if (i3 < 30 && Build.DEVICE.equals("joyeuse")) {
            ix2 ix2VarA = jx2Var.a();
            ix2VarA.y = -1.0f;
            jx2Var = new jx2(ix2VarA);
        }
        MediaFormat mediaFormatA = f72.A(jx2Var);
        Context context = iiVar.X;
        if (i3 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            mediaFormatA.setInteger("allow-frame-drop", 0);
        }
        if (i3 >= 31 && z2) {
            mediaFormatA.setInteger("color-transfer-request", 3);
        }
        Pair pairB = a71.b(jx2Var);
        if (pairB != null) {
            f72.N(mediaFormatA, "profile", ((Integer) pairB.first).intValue());
            f72.N(mediaFormatA, "level", ((Integer) pairB.second).intValue());
        }
        if (i3 >= 35) {
            mediaFormatA.setInteger("importance", Math.max(0, 2000));
        }
        if (jx2Var.v * jx2Var.w >= 2073600) {
            String str4 = Build.MODEL;
            z = s38.C0(str4, "vivo 1906") || s38.C0(str4, "redmi 7a") || s38.C0(str4, "redmi 8");
        }
        yu1 yu1VarE = iiVar.e(mediaFormatA, jx2Var, inputSurface, z, logSessionId);
        eqVar.h0 = yu1VarE.getName();
        this.y0 = yu1VarE;
        this.N0 = yu1VarE.j0;
    }

    @Override // defpackage.ck2
    public final void J(ut1 ut1Var) {
        long j = ut1Var.k0;
        if (j < this.p0) {
            this.K0.add(Long.valueOf(j));
        }
    }

    @Override // defpackage.ck2
    public final jx2 L(jx2 jx2Var) {
        if (this.J0 != 3 || !v81.h(jx2Var.E)) {
            return jx2Var;
        }
        ix2 ix2VarA = jx2Var.a();
        ix2VarA.D = v81.h;
        return new jx2(ix2VarA);
    }

    @Override // defpackage.ck2
    public final jx2 M(jx2 jx2Var) {
        v81 v81Var = jx2Var.E;
        if (v81Var == null || !v81Var.f()) {
            v81Var = v81.h;
        }
        if (this.J0 == 1 && v81.h(v81Var)) {
            v81Var = v81.h;
        }
        ix2 ix2VarA = jx2Var.a();
        ix2VarA.D = v81Var;
        return new jx2(ix2VarA);
    }

    @Override // defpackage.ck2
    public final boolean P(ut1 ut1Var) {
        if (!ut1Var.c(4)) {
            ut1Var.i0.getClass();
            if (this.y0 == null) {
                ut1Var.k0 -= this.w0;
            }
        }
        return false;
    }

    @Override // defpackage.ha0
    public final long g(long j, long j2) {
        if (this.l0 == 1) {
            return 1000000L;
        }
        int i = this.N0;
        if (i == -1) {
            return 10000L;
        }
        return i * 2000;
    }

    @Override // defpackage.ha0
    public final String i() {
        return "ExoAssetLoaderVideoRenderer";
    }

    @Override // defpackage.ck2
    public final void K(jx2 jx2Var) {
    }
}
