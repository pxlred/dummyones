package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.LoudnessCodecController;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class c95 extends i95 implements z85 {
    public final Context L1;
    public final yq3 M1;
    public final o00 N1;
    public final ka4 O1;
    public int P1;
    public boolean Q1;
    public jx2 R1;
    public jx2 S1;
    public long T1;
    public boolean U1;
    public boolean V1;
    public boolean W1;
    public boolean X1;
    public int Y1;
    public boolean Z1;
    public long a2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c95(Context context, a95 a95Var, j95 j95Var, boolean z, Handler handler, yk2 yk2Var, o00 o00Var) {
        super(context.getApplicationContext(), 1, a95Var, j95Var, z, 44100.0f);
        ka4 ka4Var = Build.VERSION.SDK_INT >= 35 ? new ka4((byte) 2) : null;
        this.L1 = context.getApplicationContext();
        this.N1 = o00Var;
        this.O1 = ka4Var;
        this.Y1 = -1000;
        this.M1 = new yq3(handler, yk2Var, (byte) 5);
        this.a2 = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b1  */
    @Override // defpackage.i95
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A0(j95 j95Var, jx2 jx2Var) {
        int iE0;
        jd7 jd7VarN;
        boolean z;
        boolean z2;
        int iC = ha0.c(1, 0, 0, 0);
        String str = jx2Var.o;
        String str2 = jx2Var.o;
        if (!tj5.g(str)) {
            return ha0.c(0, 0, 0, 0);
        }
        int i = jx2Var.P;
        boolean z3 = i != 0;
        boolean z4 = i == 0 || i == 2;
        int i2 = 8;
        o00 o00Var = this.N1;
        if (z4) {
            if (z3) {
                List listE = o95.e("audio/raw", false, false);
                if ((listE.isEmpty() ? null : (f95) listE.get(0)) != null) {
                }
            }
            iE0 = E0(jx2Var);
            if (o00Var.k(jx2Var)) {
                return ha0.c(4, 8, 32, iE0);
            }
        } else {
            iE0 = 0;
        }
        if (!"audio/raw".equals(str2) || o00Var.k(jx2Var)) {
            int i3 = jx2Var.G;
            int i4 = jx2Var.H;
            ix2 ix2Var = new ix2();
            ix2Var.n = tj5.k("audio/raw");
            ix2Var.F = i3;
            ix2Var.G = i4;
            ix2Var.H = 2;
            if (o00Var.k(new jx2(ix2Var))) {
                if (str2 == null) {
                    xt2 xt2Var = fm3.Y;
                    jd7VarN = jd7.i0;
                } else if (o00Var.k(jx2Var)) {
                    List listE2 = o95.e("audio/raw", false, false);
                    f95 f95Var = listE2.isEmpty() ? null : (f95) listE2.get(0);
                    jd7VarN = f95Var != null ? fm3.n(f95Var) : o95.g(j95Var, jx2Var, false, false);
                }
                if (!jd7VarN.isEmpty()) {
                    if (!z4) {
                        return ha0.c(2, 0, 0, 0);
                    }
                    f95 f95Var2 = (f95) jd7VarN.get(0);
                    Context context = this.L1;
                    boolean zE = f95Var2.e(context, jx2Var);
                    if (zE) {
                        z = zE;
                        z2 = true;
                    } else {
                        for (int i5 = 1; i5 < jd7VarN.h0; i5++) {
                            f95 f95Var3 = (f95) jd7VarN.get(i5);
                            if (f95Var3.e(context, jx2Var)) {
                                z2 = false;
                                f95Var2 = f95Var3;
                                z = true;
                                break;
                            }
                        }
                        z = zE;
                        z2 = true;
                    }
                    int i6 = z ? 4 : 3;
                    if (z && f95Var2.f(jx2Var)) {
                        i2 = 16;
                    }
                    return (f95Var2.g ? 64 : 0) | i6 | i2 | 32 | (z2 ? 128 : 0) | iE0;
                }
            }
        }
        return iC;
    }

    public final int E0(jx2 jx2Var) {
        qz qzVarS = this.N1.s(jx2Var);
        if (!qzVarS.a) {
            return 0;
        }
        int i = qzVarS.b ? 1536 : 512;
        return qzVarS.c ? i | 2048 : i;
    }

    public final void F0() {
        long jU = this.N1.u(k());
        if (jU != Long.MIN_VALUE) {
            if (!this.U1) {
                jU = Math.max(this.T1, jU);
            }
            this.T1 = jU;
            this.U1 = false;
        }
    }

    @Override // defpackage.i95
    public final xt1 I(f95 f95Var, jx2 jx2Var, jx2 jx2Var2, boolean z) {
        xt1 xt1VarB = f95Var.b(jx2Var, jx2Var2);
        int i = xt1VarB.e;
        if (this.M0 == null && z0(jx2Var2)) {
            i |= 32768;
        }
        "OMX.google.raw.decoder".equals(f95Var.a);
        if (jx2Var2.p > this.P1) {
            i |= 64;
        }
        int i2 = i;
        return new xt1(f95Var.a, jx2Var, jx2Var2, i2 != 0 ? 0 : xt1VarB.d, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // defpackage.i95
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList R(j95 j95Var, jx2 jx2Var, boolean z) {
        jd7 jd7VarN;
        byte b = 0;
        if (jx2Var.o == null) {
            xt2 xt2Var = fm3.Y;
            jd7VarN = jd7.i0;
        } else if (this.N1.k(jx2Var)) {
            List listE = o95.e("audio/raw", false, false);
            f95 f95Var = listE.isEmpty() ? null : (f95) listE.get(0);
            jd7VarN = f95Var != null ? fm3.n(f95Var) : o95.g(j95Var, jx2Var, z, false);
        }
        HashMap map = o95.a;
        ArrayList arrayList = new ArrayList(jd7VarN);
        Collections.sort(arrayList, new dd1(new k95(this.L1, jx2Var, b), (byte) 4));
        return arrayList;
    }

    @Override // defpackage.i95
    public final long S(long j, long j2, boolean z) {
        o00 o00Var = this.N1;
        boolean z2 = o00Var.m() && this.a2 != -9223372036854775807L;
        if (this.Z1) {
            long jP = o00Var.p();
            if (this.X1 && z2 && jP != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(jP, this.a2 - j) / (o00Var.d() != null ? o00Var.d().a : 1.0f)) / 2.0f));
            }
        } else if (z2 || this.w1) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // defpackage.i95
    public final w30 U(f95 f95Var, jx2 jx2Var, MediaCrypto mediaCrypto, float f) {
        int iIntValue;
        int i;
        jx2[] jx2VarArr = this.n0;
        jx2VarArr.getClass();
        String str = f95Var.a;
        "OMX.google.raw.decoder".equals(str);
        int iMax = jx2Var.p;
        String str2 = jx2Var.o;
        int i2 = jx2Var.G;
        int i3 = 0;
        if (jx2VarArr.length != 1) {
            for (jx2 jx2Var2 : jx2VarArr) {
                if (f95Var.b(jx2Var, jx2Var2).d != 0) {
                    "OMX.google.raw.decoder".equals(str);
                    iMax = Math.max(iMax, jx2Var2.p);
                }
            }
        }
        this.P1 = iMax;
        this.Q1 = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str3 = f95Var.c;
        int i4 = this.P1;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        mediaFormat.setInteger("channel-count", i2);
        int i5 = jx2Var.H;
        mediaFormat.setInteger("sample-rate", i5);
        f72.W(mediaFormat, jx2Var.r);
        f72.N(mediaFormat, "max-input-size", i4);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if ("audio/ac4".equals(str2)) {
            Pair pairB = a71.b(jx2Var);
            if (pairB != null) {
                f72.N(mediaFormat, "profile", ((Integer) pairB.first).intValue());
                f72.N(mediaFormat, "level", ((Integer) pairB.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        ix2 ix2Var = new ix2();
        ix2Var.n = tj5.k("audio/raw");
        ix2Var.F = i2;
        ix2Var.G = i5;
        ix2Var.H = 4;
        jx2 jx2Var3 = new jx2(ix2Var);
        o00 o00Var = this.N1;
        if (o00Var.r(jx2Var3) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i6 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.Y1));
        }
        if (Objects.equals(str2, "audio/iamf")) {
            xy xyVarD = o00Var.D();
            if (xyVarD == null) {
                r55.p0("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                mediaFormat.setInteger("channel-mask", 12);
                mediaFormat.setInteger("max-output-channel-count", 2);
            } else {
                qm3 qm3Var = ai3.a;
                fm3 fm3Var = xyVarD.d;
                int size = fm3Var.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size) {
                        iIntValue = 0;
                        break;
                    }
                    Object obj = fm3Var.get(i7);
                    i7++;
                    Integer num = (Integer) obj;
                    iIntValue = num.intValue();
                    if (ai3.a.contains(num)) {
                        break;
                    }
                }
                if (iIntValue != 0) {
                    i = iIntValue;
                } else {
                    fm3 fm3Var2 = xyVarD.c;
                    int size2 = fm3Var2.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size2) {
                            break;
                        }
                        Object obj2 = fm3Var2.get(i8);
                        i8++;
                        Integer num2 = (Integer) obj2;
                        int iIntValue2 = num2.intValue();
                        if (ai3.a.contains(num2)) {
                            i3 = iIntValue2;
                            break;
                        }
                    }
                    i = i3 != 0 ? i3 : 12;
                }
                int iBitCount = Integer.bitCount(i);
                mediaFormat.setInteger("channel-mask", i);
                mediaFormat.setInteger("max-output-channel-count", iBitCount);
            }
        }
        G(mediaFormat);
        this.S1 = (!"audio/raw".equals(f95Var.b) || "audio/raw".equals(str2)) ? null : jx2Var;
        return new w30(f95Var, mediaFormat, jx2Var, (Surface) null, mediaCrypto, this.O1);
    }

    @Override // defpackage.i95
    public final void V(ut1 ut1Var) {
        jx2 jx2Var;
        if (Build.VERSION.SDK_INT < 29 || (jx2Var = ut1Var.Z) == null || !Objects.equals(jx2Var.o, "audio/opus") || !this.k1) {
            return;
        }
        ByteBuffer byteBuffer = ut1Var.l0;
        byteBuffer.getClass();
        jx2 jx2Var2 = ut1Var.Z;
        jx2Var2.getClass();
        int i = jx2Var2.J;
        if (byteBuffer.remaining() == 8) {
            this.N1.q(i, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // defpackage.i95, defpackage.ha0, defpackage.mi6
    public final void a(int i, Object obj) {
        ka4 ka4Var;
        o00 o00Var = this.N1;
        if (i == 2) {
            obj.getClass();
            o00Var.f(((Float) obj).floatValue());
            return;
        }
        if (i == 3) {
            ty tyVar = (ty) obj;
            tyVar.getClass();
            o00Var.x(tyVar);
            return;
        }
        if (i == 6) {
            y50 y50Var = (y50) obj;
            y50Var.getClass();
            o00Var.E(y50Var);
            return;
        }
        if (i == 12) {
            o00Var.setPreferredDevice((AudioDeviceInfo) obj);
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.Y1 = ((Integer) obj).intValue();
            b95 b95Var = this.R0;
            if (b95Var != null && Build.VERSION.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.Y1));
                b95Var.f(bundle);
                return;
            }
            return;
        }
        if (i == 9) {
            obj.getClass();
            o00Var.G(((Boolean) obj).booleanValue());
            return;
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            o00Var.o(iIntValue);
            if (Build.VERSION.SDK_INT < 35 || (ka4Var = this.O1) == null) {
                return;
            }
            ka4Var.i0(iIntValue);
            return;
        }
        if (i == 19) {
            obj.getClass();
            o00Var.F(((Integer) obj).intValue());
        } else if (i != 20) {
            super.a(i, obj);
        } else {
            obj.getClass();
            o00Var.B((x00) obj);
        }
    }

    @Override // defpackage.z85
    public final void b(cg6 cg6Var) {
        this.N1.b(cg6Var);
    }

    @Override // defpackage.i95
    public final void b0(Exception exc) {
        r55.N("MediaCodecAudioRenderer", "Audio codec error", exc);
        yq3 yq3Var = this.M1;
        Handler handler = (Handler) yq3Var.Y;
        if (handler != null) {
            handler.post(new e00(yq3Var, (Object) exc, (byte) 0));
        }
    }

    @Override // defpackage.i95
    public final void c0(long j, long j2, String str) {
        yq3 yq3Var = this.M1;
        Handler handler = (Handler) yq3Var.Y;
        if (handler != null) {
            handler.post(new e00(yq3Var, str, j, j2));
        }
    }

    @Override // defpackage.z85
    public final cg6 d() {
        return this.N1.d();
    }

    @Override // defpackage.i95
    public final void d0(z61 z61Var) {
        yq3 yq3Var = this.M1;
        Handler handler = (Handler) yq3Var.Y;
        if (handler != null) {
            handler.post(new fb((Object) yq3Var, (Object) z61Var, (byte) 8));
        }
    }

    @Override // defpackage.i95
    public final void e0(String str) {
        yq3 yq3Var = this.M1;
        Handler handler = (Handler) yq3Var.Y;
        if (handler != null) {
            handler.post(new e00(yq3Var, (Object) str, (byte) 5));
        }
    }

    @Override // defpackage.i95
    public final xt1 f0(yq3 yq3Var) throws MediaCryptoException, hk2 {
        jx2 jx2Var = (jx2) yq3Var.Z;
        jx2Var.getClass();
        this.R1 = jx2Var;
        xt1 xt1VarF0 = super.f0(yq3Var);
        yq3 yq3Var2 = this.M1;
        Handler handler = (Handler) yq3Var2.Y;
        if (handler != null) {
            handler.post(new e00(yq3Var2, jx2Var, xt1VarF0));
        }
        return xt1VarF0;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1 A[Catch: k00 -> 0x00df, TryCatch #0 {k00 -> 0x00df, blocks: (B:36:0x00bf, B:39:0x00c7, B:41:0x00cb, B:43:0x00d4, B:46:0x00e1, B:47:0x00e4), top: B:51:0x00bf }] */
    @Override // defpackage.i95
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0(jx2 jx2Var, MediaFormat mediaFormat) throws hk2 {
        jx2 jx2Var2 = this.S1;
        int[] iArr = null;
        if (jx2Var2 != null) {
            jx2Var = jx2Var2;
        } else if (this.R0 != null) {
            mediaFormat.getClass();
            int integer = "audio/raw".equals(jx2Var.o) ? jx2Var.I : mediaFormat.containsKey("pcm-encoding") ? mediaFormat.getInteger("pcm-encoding") : mediaFormat.containsKey("v-bits-per-sample") ? ao9.x(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            ix2 ix2Var = new ix2();
            ix2Var.n = tj5.k("audio/raw");
            ix2Var.H = integer;
            ix2Var.I = jx2Var.J;
            ix2Var.J = jx2Var.K;
            ix2Var.k = jx2Var.l;
            ix2Var.a = jx2Var.a;
            ix2Var.b = jx2Var.b;
            ix2Var.c = fm3.k(jx2Var.c);
            ix2Var.d = jx2Var.d;
            ix2Var.e = jx2Var.e;
            ix2Var.f = jx2Var.f;
            ix2Var.F = mediaFormat.getInteger("channel-count");
            ix2Var.G = mediaFormat.getInteger("sample-rate");
            jx2Var = new jx2(ix2Var);
            if (this.Q1) {
                int i = jx2Var.G;
                if (i == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
        }
        try {
            int i2 = Build.VERSION.SDK_INT;
            o00 o00Var = this.N1;
            if (i2 >= 29) {
                if (this.k1) {
                    qe7 qe7Var = this.h0;
                    qe7Var.getClass();
                    if (qe7Var.a != 0) {
                        qe7 qe7Var2 = this.h0;
                        qe7Var2.getClass();
                        o00Var.t(qe7Var2.a);
                    } else {
                        o00Var.t(0);
                    }
                }
            }
            o00Var.w(jx2Var, iArr);
        } catch (k00 e) {
            throw e(e, e.X, false, 5001);
        }
    }

    @Override // defpackage.i95
    public final void h0(long j) {
        this.N1.y(j);
    }

    @Override // defpackage.ha0
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override // defpackage.i95
    public final void j0() {
        this.N1.z();
    }

    @Override // defpackage.ha0
    public final boolean k() {
        return this.w1 && this.N1.c();
    }

    @Override // defpackage.ha0
    public final boolean m() {
        return this.N1.m();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    @Override // defpackage.i95
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m0(long j, long j2, b95 b95Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, jx2 jx2Var) throws hk2 {
        int i4;
        int i5;
        byteBuffer.getClass();
        this.a2 = -9223372036854775807L;
        if (this.S1 != null && (i2 & 2) != 0) {
            b95Var.getClass();
            b95Var.j(i);
            return true;
        }
        o00 o00Var = this.N1;
        if (z) {
            if (b95Var != null) {
                b95Var.j(i);
            }
            this.A1.f += i3;
            o00Var.z();
            return true;
        }
        try {
            if (!o00Var.n(i3, j3, byteBuffer)) {
                this.a2 = j3;
                return false;
            }
            if (b95Var != null) {
                b95Var.j(i);
            }
            this.A1.e += i3;
            return true;
        } catch (l00 e) {
            jx2 jx2Var2 = this.R1;
            if (this.k1) {
                qe7 qe7Var = this.h0;
                qe7Var.getClass();
                i5 = qe7Var.a != 0 ? 5004 : 5001;
            }
            throw e(e, jx2Var2, e.X, i5);
        } catch (n00 e2) {
            if (this.k1) {
                qe7 qe7Var2 = this.h0;
                qe7Var2.getClass();
                i4 = qe7Var2.a != 0 ? 5003 : 5002;
            }
            throw e(e2, jx2Var, e2.Y, i4);
        }
    }

    @Override // defpackage.i95, defpackage.ha0
    public final void n() {
        yq3 yq3Var = this.M1;
        this.V1 = true;
        this.R1 = null;
        this.a2 = -9223372036854775807L;
        this.X1 = false;
        try {
            this.N1.flush();
            try {
                super.n();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.n();
                throw th;
            } finally {
            }
        }
    }

    @Override // defpackage.z85
    public final long o() {
        if (this.l0 == 2) {
            F0();
        }
        return this.T1;
    }

    @Override // defpackage.ha0
    public void p(boolean z, boolean z2) {
        rt1 rt1Var = new rt1();
        this.A1 = rt1Var;
        yq3 yq3Var = this.M1;
        Handler handler = (Handler) yq3Var.Y;
        if (handler != null) {
            handler.post(new e00(yq3Var, (Object) rt1Var, (byte) 6));
        }
        qe7 qe7Var = this.h0;
        qe7Var.getClass();
        boolean z3 = qe7Var.b;
        o00 o00Var = this.N1;
        if (z3) {
            o00Var.C();
        } else {
            o00Var.v();
        }
        wh6 wh6Var = this.j0;
        wh6Var.getClass();
        o00Var.A(wh6Var);
        zw8 zw8Var = this.k0;
        zw8Var.getClass();
        o00Var.H(zw8Var);
        o00Var.I(new cj4(this));
    }

    @Override // defpackage.i95
    public final void p0() throws hk2 {
        try {
            this.N1.l();
            long j = this.B1.f;
            if (j != -9223372036854775807L) {
                this.a2 = j;
            }
        } catch (n00 e) {
            throw e(e, e.Z, e.Y, this.k1 ? 5003 : 5002);
        }
    }

    @Override // defpackage.i95, defpackage.ha0
    public final void q(long j, boolean z, boolean z2) throws hk2 {
        super.q(j, z, z2);
        this.N1.flush();
        this.T1 = j;
        this.a2 = -9223372036854775807L;
        this.W1 = false;
        this.X1 = false;
        this.U1 = true;
    }

    @Override // defpackage.ha0
    public final void r() {
        ka4 ka4Var;
        this.N1.a();
        if (Build.VERSION.SDK_INT < 35 || (ka4Var = this.O1) == null) {
            return;
        }
        ((HashSet) ka4Var.Y).clear();
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) ka4Var.Z;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    @Override // defpackage.z85
    public final boolean s() {
        boolean z = this.W1;
        this.W1 = false;
        return z;
    }

    @Override // defpackage.ha0
    public final void t() {
        o00 o00Var = this.N1;
        this.W1 = false;
        this.X1 = false;
        this.a2 = -9223372036854775807L;
        try {
            try {
                this.k1 = false;
                q0();
                o0();
                ba2 ba2Var = this.M0;
                if (ba2Var != null) {
                    ba2Var.c(null);
                }
                this.M0 = null;
            } catch (Throwable th) {
                ba2 ba2Var2 = this.M0;
                if (ba2Var2 != null) {
                    ba2Var2.c(null);
                }
                this.M0 = null;
                throw th;
            }
        } finally {
            if (this.V1) {
                this.V1 = false;
                o00Var.reset();
            }
        }
    }

    @Override // defpackage.ha0
    public final void u() {
        this.N1.j();
        this.Z1 = true;
    }

    @Override // defpackage.ha0
    public final void v() {
        F0();
        this.Z1 = false;
        this.N1.e();
        this.X1 = false;
    }

    @Override // defpackage.i95
    public final boolean z0(jx2 jx2Var) {
        qe7 qe7Var = this.h0;
        qe7Var.getClass();
        if (qe7Var.a != 0) {
            int iE0 = E0(jx2Var);
            if ((iE0 & 512) != 0) {
                qe7 qe7Var2 = this.h0;
                qe7Var2.getClass();
                if (qe7Var2.a == 2 || (iE0 & 1024) != 0) {
                    return true;
                }
                if (jx2Var.J == 0 && jx2Var.K == 0) {
                    return true;
                }
            }
        }
        return this.N1.k(jx2Var);
    }

    @Override // defpackage.ha0
    public final z85 h() {
        return this;
    }
}
