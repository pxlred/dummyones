package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.auvalys.music.feature.about.CrashActivity;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nn1 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ nn1(boolean z, File file, File file2, tc tcVar) {
        this.X = (byte) 0;
        this.Y = z;
        this.Z = file;
        this.h0 = file2;
        this.i0 = tcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        switch (this.X) {
            case 0:
                mp1 mp1Var = mp1.h0;
                boolean z = this.Y;
                File file = (File) this.Z;
                File file2 = (File) this.h0;
                tc tcVar = (tc) this.i0;
                int i2 = CrashActivity.A0;
                if (z) {
                    try {
                        try {
                            file.getClass();
                            mj7.V0(file, mo1.Y);
                        } catch (Throwable unused) {
                            e86 e86Var = np1.a;
                            np1.a.setValue(mp1Var);
                        }
                    } catch (Throwable th) {
                        e86 e86Var2 = np1.a;
                        np1.b = false;
                        throw th;
                    }
                }
                e86 e86Var3 = np1.a;
                int iOrdinal = y76.T(file2, System.currentTimeMillis(), tcVar).ordinal();
                np1.a.setValue(iOrdinal != 0 ? iOrdinal != 3 ? mp1Var : mp1.X : mp1.Z);
                np1.b = false;
                return;
            case 1:
                Context context = (Context) this.Z;
                boolean z2 = this.Y;
                el2 el2Var = (el2) this.h0;
                wh6 wh6Var = (wh6) this.i0;
                MediaMetricsManager mediaMetricsManagerF = yc5.f(context.getSystemService("media_metrics"));
                zc5 zc5Var = mediaMetricsManagerF == null ? null : new zc5(context, mediaMetricsManagerF.createPlaybackSession());
                if (zc5Var == null) {
                    r55.p0("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z2) {
                    ku1 ku1Var = el2Var.s;
                    ku1Var.getClass();
                    ku1Var.j0.a(zc5Var);
                }
                LogSessionId sessionId = zc5Var.d.getSessionId();
                synchronized (wh6Var) {
                    cj4 cj4Var = wh6Var.b;
                    cj4Var.getClass();
                    LogSessionId logSessionId = (LogSessionId) cj4Var.X;
                    LogSessionId unused2 = LogSessionId.LOG_SESSION_ID_NONE;
                    w02.L(logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE));
                    cj4Var.X = sessionId;
                }
                return;
            default:
                tc5 tc5Var = (tc5) this.Z;
                boolean z3 = this.Y;
                md5 md5Var = (md5) this.h0;
                Runnable runnable = (Runnable) this.i0;
                rf5 rf5Var = tc5Var.g;
                if (z3) {
                    ey7 ey7Var = new ey7("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY);
                    try {
                        ar5 ar5VarY0 = rf5Var.h.y0(md5Var);
                        if (ar5VarY0 != null) {
                            i = ar5VarY0.c(tc5.J).l0;
                        } else if (tc5Var.h(md5Var)) {
                            w22.E(new uy7(0));
                        } else {
                            w22.E(new uy7(-100));
                        }
                        ld5 ld5Var = md5Var.d;
                        if (ld5Var != null) {
                            ld5Var.a(i, ey7Var);
                        }
                    } catch (DeadObjectException unused3) {
                        rf5Var.h.k1(md5Var);
                        w22.E(new uy7(-100));
                    } catch (RemoteException e) {
                        r55.q0("MediaSessionImpl", "Exception in " + md5Var, e);
                        w22.E(new uy7(-1));
                    }
                }
                runnable.run();
                rf5Var.h.s0(md5Var);
                return;
        }
    }

    public /* synthetic */ nn1(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = z;
        this.h0 = obj2;
        this.i0 = obj3;
    }
}
