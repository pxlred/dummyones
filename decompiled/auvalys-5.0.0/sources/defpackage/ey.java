package defpackage;

import android.app.ActivityOptions;
import android.content.Intent;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.LocaleList;
import android.os.Trace;
import android.text.TextUtils;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ey implements b95 {
    public byte X;
    public boolean Y;
    public final Object Z;
    public final Object h0;
    public Object i0;
    public Object j0;

    public ey(wq1 wq1Var) {
        Intent intent = new Intent("android.intent.action.VIEW");
        this.Z = intent;
        this.h0 = new zh0((byte) 23);
        this.X = (byte) 0;
        this.Y = true;
        if (wq1Var != null) {
            intent.setPackage(wq1Var.c.getPackageName());
            vq1 vq1Var = wq1Var.b;
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", vq1Var);
            intent.putExtras(bundle);
        }
    }

    public static String c(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // defpackage.b95
    public void A(ArrayList arrayList) {
        ((MediaCodec) this.Z).subscribeToVendorParameters(arrayList);
    }

    @Override // defpackage.b95
    public void B(t95 t95Var, Handler handler) {
        ((MediaCodec) this.Z).setOnFrameRenderedListener(new cy(this, t95Var, (byte) 0), handler);
    }

    @Override // defpackage.b95
    public void D(ArrayList arrayList) {
        ((MediaCodec) this.Z).unsubscribeFromVendorParameters(arrayList);
    }

    @Override // defpackage.b95
    public void a() {
        ka4 ka4Var;
        ka4 ka4Var2;
        try {
            if (this.X == 1) {
                ((d95) this.i0).shutdown();
                iy iyVar = (iy) this.h0;
                synchronized (iyVar.a) {
                    iyVar.m = true;
                    iyVar.b.quit();
                    iyVar.a();
                }
            }
            this.X = (byte) 2;
            if (this.Y) {
                return;
            }
            try {
                int i = Build.VERSION.SDK_INT;
                if (i >= 30 && i < 33) {
                    ((MediaCodec) this.Z).stop();
                }
                if (i >= 35 && (ka4Var2 = (ka4) this.j0) != null) {
                    ka4Var2.f0((MediaCodec) this.Z);
                }
                ((MediaCodec) this.Z).release();
                this.Y = true;
            } finally {
            }
        } catch (Throwable th) {
            if (!this.Y) {
                try {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30 && i2 < 33) {
                        ((MediaCodec) this.Z).stop();
                    }
                    if (i2 >= 35 && (ka4Var = (ka4) this.j0) != null) {
                        ka4Var.f0((MediaCodec) this.Z);
                    }
                    ((MediaCodec) this.Z).release();
                    this.Y = true;
                } finally {
                }
            }
            throw th;
        }
    }

    public yq3 b() {
        Intent intent = (Intent) this.Z;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.Y);
        ((zh0) this.h0).getClass();
        intent.putExtras(new Bundle());
        Bundle bundle2 = (Bundle) this.j0;
        if (bundle2 != null) {
            intent.putExtras(bundle2);
        }
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", (int) this.X);
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        String languageTag = adjustedDefault.size() > 0 ? adjustedDefault.get(0).toLanguageTag() : null;
        if (!TextUtils.isEmpty(languageTag)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", languageTag);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ActivityOptions activityOptionsMakeBasic = (ActivityOptions) this.i0;
            if (activityOptionsMakeBasic == null) {
                activityOptionsMakeBasic = ActivityOptions.makeBasic();
                this.i0 = activityOptionsMakeBasic;
            }
            y3.k(activityOptionsMakeBasic);
        }
        if (i >= 36) {
            if (((ActivityOptions) this.i0) == null) {
                this.i0 = ActivityOptions.makeBasic();
            }
            m4.e((ActivityOptions) this.i0, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
        }
        ActivityOptions activityOptions = (ActivityOptions) this.i0;
        return new yq3(intent, activityOptions != null ? activityOptions.toBundle() : null, (byte) 14);
    }

    @Override // defpackage.b95
    public MediaFormat d() {
        MediaFormat mediaFormat;
        iy iyVar = (iy) this.h0;
        synchronized (iyVar.a) {
            try {
                mediaFormat = iyVar.h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public void e(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        ka4 ka4Var;
        LoudnessCodecController loudnessCodecController;
        iy iyVar = (iy) this.h0;
        MediaCodec mediaCodec = (MediaCodec) this.Z;
        HandlerThread handlerThread = iyVar.b;
        w02.L(iyVar.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(iyVar, handler);
        iyVar.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        ((d95) this.i0).start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (ka4Var = (ka4) this.j0) != null && ((loudnessCodecController = (LoudnessCodecController) ka4Var.Z) == null || loudnessCodecController.addMediaCodec(mediaCodec))) {
            w02.L(((HashSet) ka4Var.Y).add(mediaCodec));
        }
        this.X = (byte) 1;
    }

    @Override // defpackage.b95
    public void f(Bundle bundle) {
        ((d95) this.i0).f(bundle);
    }

    @Override // defpackage.b95
    public void flush() {
        ((d95) this.i0).flush();
        ((MediaCodec) this.Z).flush();
        iy iyVar = (iy) this.h0;
        synchronized (iyVar.a) {
            iyVar.l++;
            Handler handler = iyVar.c;
            String str = ao9.a;
            handler.post(new x0((Object) iyVar, (byte) 4));
        }
        ((MediaCodec) this.Z).start();
    }

    @Override // defpackage.b95
    public void g(int i, eq1 eq1Var, long j, int i2) {
        ((d95) this.i0).g(i, eq1Var, j, i2);
    }

    @Override // defpackage.b95
    public void h(int i, int i2, int i3, long j) {
        ((d95) this.i0).h(i, i2, i3, j);
    }

    @Override // defpackage.b95
    public void j(int i) {
        ((MediaCodec) this.Z).releaseOutputBuffer(i, false);
    }

    @Override // defpackage.b95
    public boolean k(cj4 cj4Var) {
        iy iyVar = (iy) this.h0;
        synchronized (iyVar.a) {
            iyVar.o = cj4Var;
        }
        return true;
    }

    @Override // defpackage.b95
    public void l(vp2 vp2Var) {
        iy iyVar = (iy) this.h0;
        fb fbVar = new fb((Object) this, (Object) vp2Var, (byte) 4);
        synchronized (iyVar.a) {
            iyVar.b();
            fbVar.run();
        }
    }

    @Override // defpackage.b95
    public void n() {
        ((MediaCodec) this.Z).detachOutputSurface();
    }

    @Override // defpackage.b95
    public void o(int i, long j) {
        ((MediaCodec) this.Z).releaseOutputBuffer(i, j);
    }

    @Override // defpackage.b95
    public int p() {
        ((d95) this.i0).l();
        iy iyVar = (iy) this.h0;
        synchronized (iyVar.a) {
            try {
                iyVar.b();
                int i = -1;
                if (iyVar.l > 0 || iyVar.m) {
                    return -1;
                }
                h21 h21Var = iyVar.d;
                int i2 = h21Var.Y;
                int i3 = h21Var.Z;
                if (!(i2 == i3)) {
                    if (i2 == i3) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    i = ((int[]) h21Var.i0)[i2];
                    h21Var.Y = (i2 + 1) & h21Var.h0;
                }
                return i;
            } finally {
            }
        }
    }

    @Override // defpackage.b95
    public int r(MediaCodec.BufferInfo bufferInfo) {
        ((d95) this.i0).l();
        iy iyVar = (iy) this.h0;
        synchronized (iyVar.a) {
            try {
                iyVar.b();
                if (iyVar.l > 0 || iyVar.m) {
                    return -1;
                }
                h21 h21Var = iyVar.e;
                int i = h21Var.Y;
                int i2 = h21Var.Z;
                if (i == i2) {
                    return -1;
                }
                if (i == i2) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i3 = ((int[]) h21Var.i0)[i];
                h21Var.Y = h21Var.h0 & (i + 1);
                if (i3 >= 0) {
                    iyVar.h.getClass();
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) iyVar.f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (i3 == -2) {
                    iyVar.h = (MediaFormat) iyVar.g.remove();
                }
                return i3;
            } finally {
            }
        }
    }

    @Override // defpackage.b95
    public void t(int i) {
        ((MediaCodec) this.Z).setVideoScalingMode(i);
    }

    @Override // defpackage.b95
    public ByteBuffer v(int i) {
        return ((MediaCodec) this.Z).getInputBuffer(i);
    }

    @Override // defpackage.b95
    public void w(Surface surface) {
        ((MediaCodec) this.Z).setOutputSurface(surface);
    }

    @Override // defpackage.b95
    public ByteBuffer x(int i) {
        return ((MediaCodec) this.Z).getOutputBuffer(i);
    }

    public ey(MediaCodec mediaCodec, HandlerThread handlerThread, d95 d95Var, ka4 ka4Var) {
        this.Z = mediaCodec;
        this.h0 = new iy(handlerThread);
        this.i0 = d95Var;
        this.j0 = ka4Var;
        this.X = (byte) 0;
    }
}
