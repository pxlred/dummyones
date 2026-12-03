package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.Spatializer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x00 {
    public final Context a;
    public final t b;
    public final xd5 c;
    public final n85 d;
    public mu2 e;
    public zw8 f;
    public xy g;
    public ao h;
    public Looper i;
    public Context j;

    public x00(aj0 aj0Var) {
        Context context = (Context) aj0Var.X;
        this.a = context;
        xd5 xd5Var = (xd5) aj0Var.Y;
        xd5Var.getClass();
        this.c = xd5Var;
        this.b = (t) aj0Var.Z;
        this.g = (xy) aj0Var.h0;
        this.d = context == null ? null : new n85(this, (byte) 13);
        this.f = zw8.a;
    }

    public final w00 a(xz xzVar) throws UnsupportedOperationException, vz, IllegalArgumentException {
        Context context;
        Context context2;
        try {
            int i = xzVar.h;
            int i2 = xzVar.i;
            if (i2 == -1 || (context2 = this.a) == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context3 = this.j;
                if (context3 == null || context3.getDeviceId() != i2) {
                    this.j = context2.createDeviceContext(i2);
                }
                context = this.j;
                i = 0;
            }
            try {
                AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(xzVar.d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : xzVar.g.c()).setAudioFormat(new AudioFormat.Builder().setSampleRate(xzVar.b).setChannelMask(xzVar.c).setEncoding(xzVar.a).build()).setTransferMode(1).setBufferSizeInBytes(xzVar.f).setSessionId(i);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 29) {
                    sessionId.setOffloadedPlayback(xzVar.e);
                }
                if (i3 >= 34 && context != null) {
                    sessionId.setContext(context);
                }
                AudioTrack audioTrackBuild = sessionId.build();
                if (audioTrackBuild.getState() == 1) {
                    return new w00(audioTrackBuild, xzVar, this.d, this.f);
                }
                try {
                    audioTrackBuild.release();
                } catch (Exception unused) {
                }
                throw new vz();
            } catch (IllegalArgumentException e) {
                e = e;
                throw new vz(e);
            }
        } catch (IllegalArgumentException | UnsupportedOperationException e2) {
            e = e2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uz b(tz tzVar) {
        e(tzVar);
        jx2 jx2Var = tzVar.a;
        ty tyVar = tzVar.b;
        qz qzVarL = this.c.l(jx2Var, tyVar);
        uz uzVar = new uz();
        int i = 0;
        uzVar.d = 0;
        String str = jx2Var.o;
        int i2 = jx2Var.I;
        if (Objects.equals(str, "audio/raw")) {
            if (i2 != 2) {
                if (tzVar.d) {
                    if (!ao9.E(i2)) {
                        wl1.z("Invalid PCM encoding: ", i2, "ATAudioOutputProvider");
                    } else if (Build.VERSION.SDK_INT >= ao9.p(i2)) {
                        i = 2;
                    }
                }
            }
        } else if (this.g.c(jx2Var, tyVar) != null) {
        }
        uzVar.d = i;
        boolean z = qzVarL.a;
        uzVar.a = z;
        boolean z2 = qzVarL.b;
        uzVar.b = z2;
        boolean z3 = qzVarL.c;
        uzVar.c = z3;
        if (!z && (z2 || z3)) {
            qi0.p("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
            return null;
        }
        uz uzVar2 = new uz();
        uzVar2.a = uzVar.a;
        uzVar2.b = uzVar.b;
        uzVar2.c = uzVar.c;
        uzVar2.d = uzVar.d;
        return uzVar2;
    }

    public final xz c(tz tzVar) {
        int iIntValue;
        char c;
        int iR;
        boolean z;
        boolean z2;
        int iH;
        int iA;
        jx2 jx2Var = tzVar.a;
        boolean z3 = tzVar.f;
        boolean z4 = tzVar.e;
        ty tyVar = tzVar.b;
        e(tzVar);
        String str = jx2Var.o;
        int i = jx2Var.H;
        int iIntValue2 = jx2Var.I;
        int i2 = jx2Var.G;
        if (Objects.equals(str, "audio/raw")) {
            w02.A(ao9.E(iIntValue2));
            iIntValue = ao9.q(i2);
            iR = ao9.r(iIntValue2) * i2;
            z = false;
            c = 0;
        } else {
            qz qzVarL = z3 ? this.c.l(jx2Var, tyVar) : qz.d;
            if (z3 && qzVarL.a) {
                str.getClass();
                int iB = tj5.b(str, jx2Var.k);
                int iQ = ao9.q(i2);
                z = qzVarL.b;
                iR = -1;
                c = 1;
                iIntValue2 = iB;
                iIntValue = iQ;
                z4 = true;
            } else {
                Pair pairC = this.g.c(jx2Var, tyVar);
                if (pairC == null) {
                    throw new sz("Unable to configure passthrough for: " + jx2Var);
                }
                iIntValue2 = ((Integer) pairC.first).intValue();
                iIntValue = ((Integer) pairC.second).intValue();
                c = 2;
                iR = -1;
                z = false;
            }
        }
        int i3 = jx2Var.j;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i3 == -1) {
            i3 = 768000;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i, iIntValue, iIntValue2);
        w02.L(minBufferSize != -2);
        if (iR == -1) {
            iR = 1;
        }
        double d = z4 ? 8.0d : 1.0d;
        this.b.getClass();
        if (c == 0) {
            z2 = true;
            long j = i;
            long j2 = 250000 * j;
            long j3 = iR;
            iH = ao9.h(minBufferSize * 4, i52.n((j2 * j3) / 1000000), i52.n(((750000 * j) * j3) / 1000000));
        } else if (c == 1) {
            z2 = true;
            int iJ = d6.J(iIntValue2);
            w02.L(iJ != -2147483647);
            iH = i52.n((50000000 * iJ) / 1000000);
        } else {
            if (c != 2) {
                w57.a();
                return null;
            }
            int i4 = iIntValue2 == 5 ? 500000 : iIntValue2 == 8 ? 1000000 : 250000;
            if (i3 != -1) {
                RoundingMode roundingMode = RoundingMode.CEILING;
                iA = o32.A(i3, 8);
            } else {
                int iJ2 = d6.J(iIntValue2);
                w02.L(iJ2 != -2147483647);
                iA = iJ2;
            }
            z2 = true;
            iH = i52.n((i4 * iA) / 1000000);
        }
        int iMax = (((Math.max(minBufferSize, (int) (iH * d)) + iR) - 1) / iR) * iR;
        wz wzVar = new wz();
        ty tyVar2 = ty.i;
        wzVar.i = -1;
        wzVar.b = i;
        wzVar.c = iIntValue;
        wzVar.a = iIntValue2;
        wzVar.f = iMax;
        wzVar.h = tzVar.g;
        wzVar.g = tyVar;
        boolean z5 = z2;
        wzVar.e = c == z5 ? z5 : false;
        wzVar.d = tzVar.i;
        wzVar.j = z4;
        wzVar.k = z;
        wzVar.i = tzVar.h;
        return new xz(wzVar);
    }

    public final void d() {
        eq2 eq2Var;
        ne8 ne8Var;
        mu2 mu2Var = this.e;
        if (mu2Var != null) {
            mu2Var.e();
        }
        ao aoVar = this.h;
        if (aoVar != null) {
            Context context = (Context) aoVar.b;
            if (aoVar.a) {
                aoVar.i = null;
                oz.l0(context).unregisterAudioDeviceCallback((yy) aoVar.e);
                if (Build.VERSION.SDK_INT >= 32 && (eq2Var = (eq2) aoVar.h) != null) {
                    Handler handler = (Handler) eq2Var.Z;
                    Spatializer spatializer = (Spatializer) eq2Var.Y;
                    if (spatializer != null && (ne8Var = (ne8) eq2Var.h0) != null && handler != null) {
                        spatializer.removeOnSpatializerStateChangedListener(ne8Var);
                        handler.removeCallbacksAndMessages(null);
                    }
                    aoVar.h = null;
                }
                context.unregisterReceiver((jf) aoVar.f);
                zy zyVar = (zy) aoVar.g;
                if (zyVar != null) {
                    zyVar.a.unregisterContentObserver(zyVar);
                }
                aoVar.a = false;
            }
        }
    }

    public final void e(tz tzVar) {
        Context context;
        xy xyVarB;
        AudioDeviceInfo audioDeviceInfo = tzVar.c;
        ty tyVar = tzVar.b;
        f();
        ao aoVar = this.h;
        if (aoVar == null && (context = this.a) != null) {
            ao aoVar2 = new ao(context, new vl1((Object) this, (byte) 2), tyVar, audioDeviceInfo);
            this.h = aoVar2;
            Handler handler = (Handler) aoVar2.d;
            Context context2 = (Context) aoVar2.b;
            if (aoVar2.a) {
                xyVarB = (xy) aoVar2.i;
                xyVarB.getClass();
            } else {
                aoVar2.a = true;
                zy zyVar = (zy) aoVar2.g;
                if (zyVar != null) {
                    zyVar.a.registerContentObserver(zyVar.b, false, zyVar);
                }
                oz.l0(context2).registerAudioDeviceCallback((yy) aoVar2.e, handler);
                if (Build.VERSION.SDK_INT >= 32 && ((eq2) aoVar2.h) == null) {
                    aoVar2.h = new eq2(context2, new x0((Object) aoVar2, (byte) 6), Boolean.valueOf(ao9.H(context2)));
                }
                xyVarB = xy.b(context2, context2.registerReceiver((jf) aoVar2.f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (ty) aoVar2.k, (AudioDeviceInfo) aoVar2.j, aoVar2.d());
                aoVar2.i = xyVarB;
            }
            this.g = xyVarB;
        } else if (aoVar != null) {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) aoVar.j)) {
                aoVar.j = audioDeviceInfo;
                Context context3 = (Context) aoVar.b;
                ty tyVar2 = (ty) aoVar.k;
                List listD = aoVar.d();
                jd7 jd7Var = xy.e;
                aoVar.g(xy.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), tyVar2, audioDeviceInfo, listD));
            }
            ao aoVar3 = this.h;
            if (!Objects.equals(tyVar, (ty) aoVar3.k)) {
                aoVar3.k = tyVar;
                Context context4 = (Context) aoVar3.b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) aoVar3.j;
                List listD2 = aoVar3.d();
                jd7 jd7Var2 = xy.e;
                aoVar3.g(xy.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), tyVar, audioDeviceInfo2, listD2));
            }
        }
        this.g.getClass();
    }

    public final void f() {
        if (this.a == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.i;
        boolean z = looper == null || looper == looperMyLooper;
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null";
        if (z) {
            this.i = looperMyLooper;
        } else {
            qi0.p(qp8.g("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
    }
}
