package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.media.session.MediaSession;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.session.MediaSessionService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ed5 implements Handler.Callback {
    public final MediaSessionService X;
    public final du1 Y;
    public final NotificationManager Z;
    public final Handler h0;
    public final fg i0;
    public final Intent j0;
    public final String k0;
    public final HashMap l0;
    public yw1 m0;
    public int n0;
    public cj4 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public final int s0;
    public final byte t0;

    public ed5(MediaSessionService mediaSessionService, yw1 yw1Var, du1 du1Var) {
        this.X = mediaSessionService;
        this.m0 = yw1Var;
        this.Y = du1Var;
        NotificationManager notificationManager = (NotificationManager) mediaSessionService.getSystemService("notification");
        notificationManager.getClass();
        this.Z = notificationManager;
        Looper mainLooper = Looper.getMainLooper();
        String str = ao9.a;
        this.h0 = new Handler(mainLooper, this);
        this.i0 = new fg(this, (byte) 2);
        Intent intent = new Intent(mediaSessionService, mediaSessionService.getClass());
        this.j0 = intent;
        String string = UUID.randomUUID().toString();
        this.k0 = string;
        intent.putExtra("androidx.media3.session.intent.uid", string);
        this.l0 = new HashMap();
        this.p0 = false;
        this.r0 = true;
        this.s0 = 600000;
        this.t0 = (byte) 3;
    }

    public final void a() {
        this.r0 = false;
        Handler handler = this.h0;
        if (handler.hasMessages(1)) {
            handler.removeMessages(1);
            MediaSessionService mediaSessionService = this.X;
            ArrayList arrayListE = mediaSessionService.e();
            for (int i = 0; i < arrayListE.size(); i++) {
                mediaSessionService.m((jc5) arrayListE.get(i), false);
            }
        }
    }

    public final y95 b(jc5 jc5Var) {
        cd5 cd5Var = (cd5) this.l0.get(jc5Var);
        if (cd5Var == null) {
            return null;
        }
        fa5 fa5Var = cd5Var.a;
        if (!fa5Var.isDone()) {
            return null;
        }
        try {
            return (y95) w22.u(fa5Var);
        } catch (ExecutionException e) {
            throw new IllegalStateException(e);
        }
    }

    public final boolean c(boolean z) {
        boolean z2;
        long j = this.s0;
        ArrayList arrayListE = this.X.e();
        for (int i = 0; i < arrayListE.size(); i++) {
            y95 y95VarB = b((jc5) arrayListE.get(i));
            if (y95VarB != null && ((y95VarB.s() || z) && (y95VarB.i() == 3 || y95VarB.i() == 2))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = this.r0 && j > 0;
        boolean z4 = this.q0;
        Handler handler = this.h0;
        if (z4 && !z2 && z3) {
            handler.sendEmptyMessageDelayed(1, j);
        } else if (z2) {
            handler.removeMessages(1);
        }
        this.q0 = z2;
        return z2 || handler.hasMessages(1);
    }

    public final boolean d(jc5 jc5Var) {
        y95 y95VarB = b(jc5Var);
        if (y95VarB != null && !y95VarB.v0().p()) {
            cd5 cd5Var = (cd5) this.l0.get(jc5Var);
            cd5Var.getClass();
            if (y95VarB.i() != 1) {
                cd5Var.b = false;
                cd5Var.c = true;
                return true;
            }
            byte b = this.t0;
            if (b == 1) {
                return !cd5Var.b;
            }
            if (b != 2) {
                if (b != 3) {
                    w57.m();
                    return false;
                }
                if (!cd5Var.b && cd5Var.c) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e(jc5 jc5Var, cj4 cj4Var, boolean z) {
        MediaSession.Token token = ((sd5) jc5Var.a.h.m.Y).c.Y;
        Notification notification = (Notification) cj4Var.X;
        notification.extras.putParcelable("android.mediaSession", token);
        this.o0 = cj4Var;
        MediaSessionService mediaSessionService = this.X;
        if (z) {
            mediaSessionService.startForegroundService(this.j0);
            ao9.U(mediaSessionService, 1001, notification);
            this.p0 = true;
        } else {
            this.Z.notify(1001, notification);
            String str = ao9.a;
            mediaSessionService.stopForeground(2);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        MediaSessionService mediaSessionService = this.X;
        ArrayList arrayListE = mediaSessionService.e();
        for (int i = 0; i < arrayListE.size(); i++) {
            mediaSessionService.m((jc5) arrayListE.get(i), false);
        }
        return true;
    }
}
