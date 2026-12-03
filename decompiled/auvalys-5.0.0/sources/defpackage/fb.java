package defpackage;

import ai.onnxruntime.R;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRouting;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.Size;
import android.view.Surface;
import android.widget.Toast;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.feature.playback.alarm.AlarmReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class fb implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ fb(f13 f13Var, BroadcastReceiver broadcastReceiver, BroadcastReceiver.PendingResult pendingResult) {
        this.X = (byte) 1;
        this.Y = f13Var;
        this.Z = pendingResult;
    }

    private final void a() {
        cs0 cs0Var = (cs0) this.Y;
        qj0 qj0Var = (qj0) this.Z;
        go0 go0Var = cs0Var.g;
        if (!((AtomicBoolean) go0Var.k).getAndSet(true)) {
            wn0 wn0Var = (wn0) go0Var.g;
            wn0Var.getClass();
            wn0Var.f = false;
            synchronized (wn0Var.b) {
                wn0Var.c = null;
                wn0Var.e = false;
                wn0Var.d.clear();
            }
            hb2 hb2Var = (hb2) go0Var.h;
            hb2Var.getClass();
            Log.i("PipePresenceSrc", "Stopping camera ID flow collection.");
            if (((AtomicBoolean) hb2Var.h).compareAndSet(true, false)) {
                yi8 yi8Var = (yi8) hb2Var.i;
                if (yi8Var != null) {
                    yi8Var.j(null);
                }
                hb2Var.i = null;
            }
            if (((sw8) go0Var.b).a()) {
                tp0 tp0Var = (tp0) ((sw8) go0Var.b).getValue();
                synchronized (tp0Var.c) {
                    if (tp0Var.d) {
                        throw new IllegalStateException("Check failed.");
                    }
                    ((yp0) tp0Var.a.e.get()).b();
                    tp0Var.d = true;
                }
            }
        }
        if (cs0Var.f != null) {
            Executor executor = cs0Var.d;
            if (executor instanceof eo0) {
                eo0 eo0Var = (eo0) executor;
                synchronized (eo0Var.X) {
                    try {
                        if (!eo0Var.Y.isShutdown()) {
                            eo0Var.Y.shutdown();
                        }
                    } finally {
                    }
                }
            }
            cs0Var.f.quit();
        }
        qj0Var.a(null);
    }

    private final void b() {
        oz1 oz1Var = (oz1) this.Y;
        String str = (String) this.Z;
        try {
            oz1Var.e.get();
            oz1Var.e(oz1.m.decrementAndGet(), oz1.l.get(), "Surface terminated");
        } catch (Exception e) {
            o32.D("DeferrableSurface", "Unexpected surface termination for " + oz1Var + "\nStack Trace:\n" + str);
            synchronized (oz1Var.a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", oz1Var, Boolean.valueOf(oz1Var.c), Integer.valueOf(oz1Var.b)), e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ao aoVar;
        long j;
        boolean z;
        int i;
        byte b = 10;
        byte b2 = 2;
        int iM0 = -1;
        byte b3 = 1;
        switch (this.X) {
            case 0:
                Context context = (Context) this.Y;
                qp5 qp5Var = (qp5) this.Z;
                int i2 = AlarmReceiver.a;
                try {
                    Toast.makeText(context, context.getString(R.string.playback_alarm_switched_off, String.format(Locale.ROOT, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(qp5Var.b), Integer.valueOf(qp5Var.c)}, 2))), 1).show();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                f13 f13Var = (f13) this.Y;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.Z;
                try {
                    try {
                        f13Var.a();
                    } finally {
                        try {
                            return;
                        } finally {
                            try {
                                pendingResult.finish();
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                    return;
                } catch (Throwable unused3) {
                    return;
                }
            case 2:
                eh.b((gh) this.Y, (LongSparseArray) this.Z);
                return;
            case 3:
                ((qk3) this.Z).g((xi) this.Y);
                return;
            case 4:
                ey eyVar = (ey) this.Y;
                vp2 vp2Var = (vp2) this.Z;
                ((d95) eyVar.i0).l();
                iy iyVar = (iy) eyVar.h0;
                synchronized (iyVar.a) {
                    iyVar.b();
                    vp2Var.run();
                }
                return;
            case 5:
                Context context2 = (Context) this.Y;
                ug1 ug1Var = (ug1) this.Z;
                oz.a = (AudioManager) context2.getSystemService("audio");
                ug1Var.e();
                return;
            case 6:
                yq3 yq3Var = (yq3) this.Y;
                synchronized (((rt1) this.Z)) {
                }
                yk2 yk2Var = (yk2) yq3Var.Z;
                String str = ao9.a;
                ku1 ku1Var = yk2Var.a.s;
                ku1Var.a0(ku1Var.W((tf5) ku1Var.h0.e), 1013, new gu1((byte) 14));
                return;
            case 7:
                yq3 yq3Var2 = (yq3) this.Y;
                j00 j00Var = (j00) this.Z;
                yk2 yk2Var2 = (yk2) yq3Var2.Z;
                String str2 = ao9.a;
                ku1 ku1Var2 = yk2Var2.a.s;
                ye yeVarZ = ku1Var2.Z();
                ku1Var2.a0(yeVarZ, 1031, new tc((Object) yeVarZ, (Object) j00Var, (byte) 6));
                return;
            case 8:
                yq3 yq3Var3 = (yq3) this.Y;
                z61 z61Var = (z61) this.Z;
                yk2 yk2Var3 = (yk2) yq3Var3.Z;
                String str3 = ao9.a;
                yk2Var3.a.F.y(z61Var);
                return;
            case 9:
                aj0 aj0Var = (aj0) this.Y;
                AudioDeviceInfo routedDevice = ((AudioRouting) this.Z).getRoutedDevice();
                if (routedDevice != null) {
                    ((Handler) aj0Var.Z).post(new fb(aj0Var, routedDevice, b));
                    return;
                }
                return;
            case DictionaryEntry.BASE_FORM /* 10 */:
                aj0 aj0Var2 = (aj0) this.Y;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.Z;
                if (((s00) aj0Var2.h0) == null || (aoVar = ((x00) ((n85) aj0Var2.Y).Y).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) aoVar.j)) {
                    return;
                }
                aoVar.j = audioDeviceInfo;
                Context context3 = (Context) aoVar.b;
                ty tyVar = (ty) aoVar.k;
                List listD = aoVar.d();
                jd7 jd7Var = xy.e;
                aoVar.g(xy.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), tyVar, audioDeviceInfo, listD));
                return;
            case DictionaryEntry.READING /* 11 */:
                o80 o80Var = (o80) this.Y;
                Object objApply = ((wk2) this.Z).apply(o80Var.f);
                o80Var.f = objApply;
                n80 n80Var = new n80(o80Var, objApply, b3);
                dx8 dx8Var = (dx8) o80Var.c;
                if (dx8Var.a.getLooper().getThread().isAlive()) {
                    dx8Var.f(n80Var);
                    return;
                }
                return;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                ((rr0) this.Y).a.onCaptureSequenceAborted((CameraCaptureSession) this.Z, -1);
                return;
            case 13:
                gq0 gq0Var = (gq0) this.Y;
                Set<xo0> set = (Set) this.Z;
                lu1 lu1Var = gq0Var.a;
                kl8.h();
                synchronized (lu1Var.Y) {
                    try {
                        for (xo0 xo0Var : set) {
                            Set setKeySet = ((HashMap) lu1Var.k0).keySet();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : setKeySet) {
                                if (((xo0) obj).a.equals(xo0Var.a)) {
                                    arrayList.add(obj);
                                }
                            }
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj2 = arrayList.get(i3);
                                i3++;
                                ((HashMap) lu1Var.k0).remove((xo0) obj2);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 14:
                mq0 mq0Var = (mq0) this.Y;
                ep0 ep0Var = (ep0) this.Z;
                synchronized (mq0Var.a) {
                    try {
                        mq0Var.c.remove(ep0Var);
                        if (mq0Var.c.isEmpty()) {
                            mq0Var.e.getClass();
                            mq0Var.e.a(null);
                            mq0Var.e = null;
                            mq0Var.d = null;
                        }
                    } finally {
                    }
                }
                return;
            case 15:
                ((h13) this.Y).b((us0) this.Z);
                return;
            case 16:
                ((vi1) this.Y).accept((e30) this.Z);
                return;
            case 17:
                a();
                return;
            case 18:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.Y;
                im1 im1Var = (im1) this.Z;
                atomicBoolean.set(true);
                r55.B(im1Var, null);
                return;
            case 19:
                td1 td1Var = (td1) this.Y;
                td1Var.X.a(new xm((sz5) this.Z, td1Var, b2));
                return;
            case 20:
                mv1 mv1Var = (mv1) this.Y;
                jx2 jx2Var = (jx2) this.Z;
                nv1 nv1Var = mv1Var.h0;
                if (nv1Var.p == 0 || mv1Var.Z) {
                    return;
                }
                Looper looper = nv1Var.t;
                looper.getClass();
                mv1Var.Y = nv1Var.b(looper, mv1Var.X, jx2Var, false);
                nv1Var.n.add(mv1Var);
                return;
            case 21:
                yx1 yx1Var = (yx1) this.Y;
                it8 it8Var = (it8) this.Z;
                Surface surfaceJ = it8Var.j(yx1Var.Z, new pr0(yx1Var, it8Var, b3));
                yx1Var.X.g(surfaceJ);
                yx1Var.l0.put(it8Var, surfaceJ);
                return;
            case 22:
                final yx1 yx1Var2 = (yx1) this.Y;
                final nt8 nt8Var = (nt8) this.Z;
                x06 x06Var = yx1Var2.X;
                v23.d(x06Var.a, true);
                v23.c(x06Var.c);
                final SurfaceTexture surfaceTexture = new SurfaceTexture(x06Var.m);
                Size size2 = nt8Var.b;
                surfaceTexture.setDefaultBufferSize(size2.getWidth(), size2.getHeight());
                final Surface surface = new Surface(surfaceTexture);
                Map map = (Map) yx1.o0.get();
                Objects.requireNonNull(map);
                map.put(surfaceTexture, surface);
                u83 u83Var = yx1Var2.Z;
                nt8Var.b(u83Var, new tc((Object) yx1Var2, (Object) nt8Var, (byte) 9));
                nt8Var.a(surface, u83Var, new vi1() { // from class: xx1
                    @Override // defpackage.vi1
                    public final void accept(Object obj3) {
                        yx1 yx1Var3 = yx1Var2;
                        nt8 nt8Var2 = nt8Var;
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        Surface surface2 = surface;
                        synchronized (nt8Var2.a) {
                            nt8Var2.m = null;
                            nt8Var2.n = null;
                        }
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface2.release();
                        Map map2 = (Map) yx1.o0.get();
                        Objects.requireNonNull(map2);
                        map2.remove(surfaceTexture2);
                        yx1Var3.d();
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(yx1Var2, yx1Var2.h0);
                return;
            case 23:
                ((iz1) this.Y).h.h(((hz1) this.Z).b.z);
                return;
            case 24:
                ((lz1) ((xd5) this.Y).Z).h.a((it9) this.Z);
                return;
            case 25:
                b();
                return;
            case 26:
                final pa2 pa2Var = (pa2) this.Y;
                nt8 nt8Var2 = (nt8) this.Z;
                na2 na2Var = pa2Var.X;
                boolean z2 = nt8Var2.e;
                Size size3 = nt8Var2.b;
                v23.d(na2Var.a, true);
                v23.c(na2Var.c);
                final SurfaceTexture surfaceTexture2 = new SurfaceTexture(z2 ? na2Var.n : na2Var.o);
                surfaceTexture2.setDefaultBufferSize(size3.getWidth(), size3.getHeight());
                final Surface surface2 = new Surface(surfaceTexture2);
                Map map2 = (Map) pa2.n0.get();
                Objects.requireNonNull(map2);
                map2.put(surfaceTexture2, surface2);
                nt8Var2.a(surface2, pa2Var.Z, new vi1() { // from class: oa2
                    @Override // defpackage.vi1
                    public final void accept(Object obj3) {
                        SurfaceTexture surfaceTexture3 = surfaceTexture2;
                        surfaceTexture3.setOnFrameAvailableListener(null);
                        surfaceTexture3.release();
                        surface2.release();
                        Map map3 = (Map) pa2.n0.get();
                        Objects.requireNonNull(map3);
                        map3.remove(surfaceTexture3);
                        pa2Var.d();
                    }
                });
                if (z2) {
                    pa2Var.l0 = surfaceTexture2;
                    return;
                } else {
                    pa2Var.m0 = surfaceTexture2;
                    surfaceTexture2.setOnFrameAvailableListener(pa2Var, pa2Var.h0);
                    return;
                }
            case 27:
                pa2 pa2Var2 = (pa2) this.Y;
                it8 it8Var2 = (it8) this.Z;
                Surface surfaceJ2 = it8Var2.j(pa2Var2.Z, new pr0(pa2Var2, it8Var2, b2));
                pa2Var2.X.g(surfaceJ2);
                pa2Var2.k0.put(it8Var2, surfaceJ2);
                return;
            case 28:
                el2 el2Var = (el2) this.Y;
                ll2 ll2Var = (ll2) this.Z;
                int i4 = el2Var.J - ll2Var.c;
                el2Var.J = i4;
                if (ll2Var.d) {
                    el2Var.K = ll2Var.e;
                    el2Var.L = true;
                }
                if (i4 == 0) {
                    la9 la9Var = ll2Var.b.a;
                    if (!el2Var.o0.a.p() && la9Var.p()) {
                        el2Var.p0 = -1;
                        el2Var.q0 = 0L;
                    }
                    if (!la9Var.p()) {
                        List listAsList = Arrays.asList(((rm6) la9Var).k);
                        w02.L(listAsList.size() == el2Var.p.size());
                        for (int i5 = 0; i5 < listAsList.size(); i5++) {
                            ((al2) el2Var.p.get(i5)).c = (la9) listAsList.get(i5);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (el2Var.L) {
                        boolean z3 = ll2Var.b.a.p() && el2Var.o0.a.p();
                        boolean zEquals = ll2Var.b.b.equals(el2Var.o0.b);
                        boolean z4 = ll2Var.b.d == el2Var.o0.s;
                        if (z3 || (zEquals && z4)) {
                            b3 = 0;
                        }
                        if (b3 != 0) {
                            iM0 = el2Var.m0();
                            if (la9Var.p() || ll2Var.b.b.b()) {
                                j2 = ll2Var.b.d;
                            } else {
                                ag6 ag6Var = ll2Var.b;
                                tf5 tf5Var = ag6Var.b;
                                long j3 = ag6Var.d;
                                Object obj3 = tf5Var.a;
                                ia9 ia9Var = el2Var.o;
                                la9Var.g(obj3, ia9Var);
                                j2 = j3 + ia9Var.e;
                            }
                        }
                        j = j2;
                        i = iM0;
                        z = b3;
                    } else {
                        j = -9223372036854775807L;
                        z = 0;
                        i = -1;
                    }
                    el2Var.L = false;
                    el2Var.z1(ll2Var.b, 1, z, el2Var.K, j, i, false);
                    return;
                }
                return;
            default:
                w30 w30Var = (w30) this.Y;
                ((mu2) w30Var.b).g(-1, new tc(w30Var, (td9) this.Z, b));
                return;
        }
    }

    public /* synthetic */ fb(AlarmReceiver alarmReceiver, Context context, qp5 qp5Var) {
        this.X = (byte) 0;
        this.Y = context;
        this.Z = qp5Var;
    }

    public /* synthetic */ fb(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }
}
