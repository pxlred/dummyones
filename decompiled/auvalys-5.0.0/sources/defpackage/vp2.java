package defpackage;

import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.media.session.MediaController;
import android.os.Handler;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.view.Surface;
import androidx.media3.session.MediaSessionService;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.playback.PlaybackService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class vp2 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ vp2(tc5 tc5Var, md5 md5Var, Runnable runnable) {
        this.X = (byte) 20;
        this.Y = tc5Var;
        this.Z = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() throws p32 {
        uy7 uy7Var;
        switch (this.X) {
            case 0:
                ((xp2) this.Y).j.a(vq9.a(-9223372036854775807L, (InterruptedException) this.Z));
                return;
            case 1:
                ((xp2) this.Y).j.a(vq9.a(-9223372036854775807L, (k43) this.Z));
                return;
            case 2:
                ((xp2) this.Y).j.a((vq9) this.Z);
                return;
            case 3:
                xp2 xp2Var = (xp2) this.Y;
                d68 d68Var = (d68) this.Z;
                xp2Var.j.c(d68Var.a, d68Var.b);
                return;
            case 4:
                ((dt0) this.Y).E((q83) this.Z);
                return;
            case 5:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.Y;
                ed1 ed1Var = (ed1) this.Z;
                if (atomicBoolean.get()) {
                    ed1Var.X(x93.a);
                    return;
                }
                return;
            case 6:
                r77 r77Var = (r77) this.Y;
                r77 r77Var2 = (r77) this.Z;
                r77Var.i();
                if (r77Var2 != null) {
                    r77Var2.i();
                    return;
                }
                return;
            case 7:
                ((my3) this.Y).postOnAnimation(new hw3((by1) this.Z, (byte) 2));
                return;
            case 8:
                ag7 ag7Var = (ag7) this.Y;
                qc4 qc4Var = (qc4) this.Z;
                HashSet hashSet = new HashSet();
                if (ag7Var != null) {
                    hashSet.addAll(ag7Var.b);
                }
                qc4Var.h.getClass();
                return;
            case 9:
                i95 i95Var = (i95) this.Y;
                i95Var.I0.set(i95Var.y((yq3) this.Z, i95Var.C0, 0));
                return;
            case DictionaryEntry.BASE_FORM /* 10 */:
                jb5 jb5Var = (jb5) this.Y;
                ka4 ka4Var = new ka4(jb5Var.a, (wd5) this.Z);
                jb5Var.i = ka4Var;
                ib5 ib5Var = jb5Var.e;
                Handler handler = jb5Var.b.e;
                if (!((Set) ka4Var.Z).add(ib5Var)) {
                    r55.p0("MediaControllerCompat", "the callback has already been registered");
                    return;
                }
                if (handler == null) {
                    handler = new Handler();
                }
                ib5Var.d(handler);
                ca5 ca5Var = (ca5) ka4Var.Y;
                MediaController mediaController = ca5Var.a;
                aa5 aa5Var = ib5Var.a;
                aa5Var.getClass();
                mediaController.registerCallback(aa5Var, handler);
                synchronized (ca5Var.b) {
                    oh3 oh3VarA = ca5Var.e.a();
                    if (oh3VarA != null) {
                        z95 z95Var = new z95(ib5Var);
                        ca5Var.d.put(ib5Var, z95Var);
                        ib5Var.c = z95Var;
                        try {
                            oh3VarA.j0(z95Var);
                            ib5Var.c(13, null);
                        } catch (RemoteException | SecurityException e) {
                            r55.N("MediaControllerCompat", "Dead object in registerCallback.", e);
                        }
                    } else {
                        ib5Var.c = null;
                        ca5Var.c.add(ib5Var);
                    }
                }
                return;
            case DictionaryEntry.READING /* 11 */:
                db5 db5Var = (db5) this.Y;
                lb5 lb5Var = (lb5) this.Z;
                if (db5Var.p) {
                    return;
                }
                lb5Var.c(db5Var);
                return;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                tl3 tl3Var = (tl3) this.Y;
                p85 p85Var = (p85) this.Z;
                try {
                    uy7 uy7Var2 = (uy7) tl3Var.X;
                    w02.F("SessionResult must not be null", uy7Var2);
                    p85Var.f(uy7Var2.b);
                    return;
                } catch (InterruptedException | CancellationException | ExecutionException e2) {
                    r55.q0("MLSLegacyStub", "Custom action failed", e2);
                    p85Var.e();
                    return;
                }
            case 13:
                lz7 lz7Var = (lz7) this.Y;
                ArrayList arrayList = (ArrayList) this.Z;
                if (lz7Var.X instanceof d1) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) != null) {
                            ((tk4) arrayList.get(i)).cancel(false);
                        }
                    }
                    return;
                }
                return;
            case 14:
                ((zc5) this.Y).d.reportTrackChangeEvent((TrackChangeEvent) this.Z);
                return;
            case 15:
                ((zc5) this.Y).d.reportNetworkEvent((NetworkEvent) this.Z);
                return;
            case 16:
                ((zc5) this.Y).d.reportPlaybackErrorEvent((PlaybackErrorEvent) this.Z);
                return;
            case 17:
                ((zc5) this.Y).d.reportPlaybackMetrics((PlaybackMetrics) this.Z);
                return;
            case 18:
                ((zc5) this.Y).d.reportPlaybackStateEvent((PlaybackStateEvent) this.Z);
                return;
            case 19:
                ((tc5) this.Y).E(null, (jj6) this.Z);
                return;
            case 20:
                tc5 tc5Var = (tc5) this.Y;
                Runnable runnable = (Runnable) this.Z;
                tc5Var.getClass();
                runnable.run();
                return;
            case 21:
                ((qj0) this.Z).a(Boolean.valueOf(((tc5) this.Y).t()));
                return;
            case 22:
                tl3 tl3Var2 = (tl3) this.Y;
                ResultReceiver resultReceiver = (ResultReceiver) this.Z;
                try {
                    uy7Var = (uy7) tl3Var2.X;
                    w02.F("SessionResult must not be null", uy7Var);
                } catch (InterruptedException e3) {
                    e = e3;
                    r55.q0("MediaSessionLegacyStub", "Custom command failed", e);
                    uy7Var = new uy7(-1);
                } catch (CancellationException e4) {
                    r55.q0("MediaSessionLegacyStub", "Custom command cancelled", e4);
                    uy7Var = new uy7(1);
                } catch (ExecutionException e5) {
                    e = e5;
                    r55.q0("MediaSessionLegacyStub", "Custom command failed", e);
                    uy7Var = new uy7(-1);
                }
                resultReceiver.send(uy7Var.a, uy7Var.b);
                return;
            case 23:
                tc5 tc5Var2 = (tc5) this.Y;
                Intent intent = (Intent) this.Z;
                int i2 = MediaSessionService.n0;
                md5 md5VarE = tc5Var2.e();
                if (md5VarE == null) {
                    md5VarE = MediaSessionService.c(intent);
                }
                if (tc5Var2.s(md5VarE, intent)) {
                    return;
                }
                r55.J("MSessionService", "Ignored unrecognized media button intent.");
                return;
            case 24:
                PlaybackService playbackService = (PlaybackService) this.Y;
                yw1 yw1Var = (yw1) this.Z;
                int i3 = MediaSessionService.n0;
                playbackService.d(yw1Var).m0 = yw1Var;
                return;
            case 25:
                rf5 rf5Var = (rf5) this.Y;
                jh3 jh3Var = (jh3) this.Z;
                aj0 aj0Var = rf5Var.h;
                md5 md5VarV0 = aj0Var.v0(jh3Var.asBinder());
                if (md5VarV0 != null) {
                    aj0Var.k1(md5VarV0);
                    return;
                }
                return;
            case 26:
                ((rf5) this.Y).h.s0((md5) this.Z);
                return;
            case 27:
                ((ui1) this.Y).accept((zf5) this.Z);
                return;
            case 28:
                ((qk3) this.Z).g((ni5) this.Y);
                return;
            default:
                Surface surface = (Surface) this.Y;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.Z;
                surface.release();
                surfaceTexture.release();
                return;
        }
    }

    public /* synthetic */ vp2(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }
}
