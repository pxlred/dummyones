package defpackage;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import com.auvalys.music.playback.PlaybackService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jx8 {
    public static final g76[] l;
    public final PlaybackService a;
    public final aj0 b;
    public final eg6 c;
    public final aw9 d;
    public final AudioManager e;
    public final byte f;
    public final int g;
    public double[] h;
    public int i;
    public boolean j;
    public final ix8 k;

    static {
        Double dValueOf = Double.valueOf(0.0d);
        l = new g76[]{new g76(dValueOf, Double.valueOf(-70.0d)), new g76(Double.valueOf(0.01d), Double.valueOf(-58.0d)), new g76(Double.valueOf(0.2d), Double.valueOf(-40.0d)), new g76(Double.valueOf(0.6d), Double.valueOf(-17.0d)), new g76(Double.valueOf(1.0d), dValueOf)};
    }

    public jx8(PlaybackService playbackService, aj0 aj0Var, eg6 eg6Var, aw9 aw9Var) {
        int streamMaxVolume;
        Object tg7Var;
        double d;
        aj0Var.getClass();
        aw9Var.getClass();
        this.a = playbackService;
        this.b = aj0Var;
        this.c = eg6Var;
        this.d = aw9Var;
        AudioManager audioManager = (AudioManager) playbackService.getSystemService(AudioManager.class);
        this.e = audioManager;
        this.f = (byte) 3;
        if (audioManager != null) {
            try {
                streamMaxVolume = audioManager.getStreamMaxVolume(3);
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
        } else {
            streamMaxVolume = 15;
        }
        tg7Var = Integer.valueOf(streamMaxVolume);
        int iIntValue = ((Number) (tg7Var instanceof tg7 ? 15 : tg7Var)).intValue();
        iIntValue = iIntValue < 1 ? 1 : iIntValue;
        this.g = iIntValue;
        int i = iIntValue + 1;
        double[] dArr = new double[i];
        byte b = 0;
        for (int i2 = 0; i2 < i; i2++) {
            double d2 = i2 / this.g;
            int i3 = 1;
            while (true) {
                if (i3 >= 5) {
                    d = 0.0d;
                    break;
                }
                g76[] g76VarArr = l;
                g76 g76Var = g76VarArr[i3];
                double dDoubleValue = ((Number) g76Var.X).doubleValue();
                double dDoubleValue2 = ((Number) g76Var.Y).doubleValue();
                g76 g76Var2 = g76VarArr[i3 - 1];
                double dDoubleValue3 = ((Number) g76Var2.X).doubleValue();
                double dDoubleValue4 = ((Number) g76Var2.Y).doubleValue();
                if (d2 <= dDoubleValue) {
                    d = (((d2 - dDoubleValue3) * (dDoubleValue2 - dDoubleValue4)) / (dDoubleValue - dDoubleValue3)) + dDoubleValue4;
                    break;
                }
                i3++;
            }
            dArr[i2] = d;
        }
        this.h = dArr;
        this.i = -1;
        this.k = new ix8(this, new Handler(Looper.getMainLooper()), b);
    }

    public final int a() {
        Object tg7Var;
        try {
            AudioManager audioManager = this.e;
            tg7Var = Integer.valueOf(audioManager != null ? audioManager.getStreamVolume(this.f) : 0);
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = 0;
        }
        return ((Number) tg7Var).intValue();
    }

    public final void b(float f, boolean z) {
        sj8 sj8Var = yf6.a;
        sj8 sj8Var2 = yf6.k;
        kx8 kx8Var = new kx8(f, this.g, z || f <= 0.0f);
        sj8Var2.getClass();
        sj8Var2.n(null, kx8Var);
    }
}
