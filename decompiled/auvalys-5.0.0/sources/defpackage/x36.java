package defpackage;

import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.SystemClock;
import com.auvalys.music.playback.PlaybackService;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x36 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public x36(PlaybackService playbackService, aj0 aj0Var, eg6 eg6Var, eg6 eg6Var2) {
        aj0Var.getClass();
        this.b = aj0Var;
        this.c = eg6Var;
        this.d = eg6Var2;
        this.e = (AudioManager) playbackService.getSystemService(AudioManager.class);
        this.a = true;
        this.f = new yy(this, (byte) 1);
    }

    public void a() {
        yi8 yi8Var = (yi8) this.f;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        sj8 sj8Var = yf6.a;
        sj8Var.getClass();
        sj8Var.n(null, d78.a);
        this.a = false;
        ((aw9) this.e).a(1.0f);
        try {
            ((el2) ((eg6) this.d).a()).q1(false);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v26, types: [android.media.AudioDeviceInfo[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [tg7] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [android.media.AudioDeviceInfo] */
    /* JADX WARN: Type inference failed for: r9v6, types: [tg7] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public void b() {
        AudioDeviceInfo audioDeviceInfo;
        ?? tg7Var;
        CharSequence productName;
        String string;
        Object tg7Var2;
        AudioManager audioManager;
        ?? tg7Var3;
        vk7 vk7VarX = vk7.X;
        vk7 vk7Var = vk7.h0;
        vk7 vk7Var2 = vk7.Z;
        String str = null;
        if (!((Boolean) ((aj0) this.b).T0(dg6.J)).booleanValue() || (audioManager = (AudioManager) this.e) == null) {
            audioDeviceInfo = null;
        } else {
            try {
                ?? devices = audioManager.getDevices(2);
                devices.getClass();
                int length = devices.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        tg7Var3 = 0;
                        break;
                    }
                    tg7Var3 = devices[i];
                    if (tg7Var3.isSink() && k75.X(tg7Var3.getType()) == vk7Var2) {
                        break;
                    } else {
                        i++;
                    }
                }
            } catch (Throwable th) {
                tg7Var3 = new tg7(th);
            }
            boolean z = tg7Var3 instanceof tg7;
            AudioDeviceInfo audioDeviceInfo2 = tg7Var3;
            if (z) {
                audioDeviceInfo2 = null;
            }
            audioDeviceInfo = audioDeviceInfo2;
        }
        Integer numValueOf = audioDeviceInfo != null ? Integer.valueOf(audioDeviceInfo.getId()) : null;
        AudioDeviceInfo audioDeviceInfo3 = k75.B;
        if (!tt3.o0(numValueOf, audioDeviceInfo3 != null ? Integer.valueOf(audioDeviceInfo3.getId()) : null)) {
            k75.B = audioDeviceInfo;
            try {
                el2 el2Var = (el2) ((eg6) this.c).a();
                el2Var.B1();
                el2Var.o1(1, 12, audioDeviceInfo);
            } catch (Throwable unused) {
            }
        }
        AudioManager audioManager2 = (AudioManager) this.e;
        AudioDeviceInfo audioDeviceInfo4 = k75.B;
        if (audioDeviceInfo4 == null) {
            if (audioManager2 == null || Build.VERSION.SDK_INT < 33) {
                audioDeviceInfo4 = null;
            } else {
                try {
                    List audioDevicesForAttributes = audioManager2.getAudioDevicesForAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build());
                    audioDevicesForAttributes.getClass();
                    tg7Var2 = (AudioDeviceInfo) i81.L0(audioDevicesForAttributes);
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (tg7Var2 instanceof tg7) {
                    tg7Var2 = null;
                }
                audioDeviceInfo4 = (AudioDeviceInfo) tg7Var2;
            }
        }
        if (audioDeviceInfo4 != null) {
            vk7VarX = k75.X(audioDeviceInfo4.getType());
        } else if (audioManager2 != null) {
            try {
                AudioDeviceInfo[] devices2 = audioManager2.getDevices(2);
                devices2.getClass();
                tg7Var = new ArrayList(devices2.length);
                for (AudioDeviceInfo audioDeviceInfo5 : devices2) {
                    tg7Var.add(k75.X(audioDeviceInfo5.getType()));
                }
            } catch (Throwable th3) {
                tg7Var = new tg7(th3);
            }
            ge2 ge2Var = ge2.X;
            boolean z2 = tg7Var instanceof tg7;
            ge2 ge2Var2 = tg7Var;
            if (z2) {
                ge2Var2 = ge2Var;
            }
            ge2 ge2Var3 = ge2Var2;
            if (ge2Var3.contains(vk7Var2)) {
                vk7VarX = vk7Var2;
            } else {
                vk7 vk7Var3 = vk7.Y;
                if (ge2Var3.contains(vk7Var3)) {
                    vk7VarX = vk7Var3;
                } else if (ge2Var3.contains(vk7Var)) {
                    vk7VarX = vk7Var;
                }
            }
        }
        k75.z = vk7VarX;
        if ((vk7VarX == vk7Var2 || vk7VarX == vk7Var) && audioDeviceInfo4 != null && (productName = audioDeviceInfo4.getProductName()) != null && (string = productName.toString()) != null && !rp8.e0(string)) {
            str = string;
        }
        k75.A = str;
        ((eg6) this.d).a();
    }

    public void c(int i) {
        int iB = v62.B(i, 1, 1440);
        sj8 sj8Var = yf6.a;
        long jElapsedRealtime = (iB * 60000) + SystemClock.elapsedRealtime();
        aj0 aj0Var = (aj0) this.b;
        b78 b78Var = new b78(jElapsedRealtime, ((Boolean) aj0Var.T0(dg6.m)).booleanValue(), ((Boolean) aj0Var.T0(dg6.l)).booleanValue());
        sj8Var.getClass();
        ek1 ek1Var = null;
        sj8Var.n(null, b78Var);
        yi8 yi8Var = (yi8) this.f;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.f = rr5.Y((im1) this.c, null, null, new ub7(this, ek1Var, (byte) 11), 3);
    }

    public void d(boolean z) {
        sj8 sj8Var = yf6.a;
        sj8Var.getClass();
        ek1 ek1Var = null;
        sj8Var.n(null, c78.a);
        this.a = z;
        ((el2) ((eg6) this.d).a()).q1(true);
        yi8 yi8Var = (yi8) this.f;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        this.f = rr5.Y((im1) this.c, null, null, new ub7(this, ek1Var, (byte) 11), 3);
    }

    public x36(int i, float f, v66 v66Var) {
        this.b = v66Var;
        this.c = new b86(i);
        this.d = new a86(f);
        this.f = new pa4(i, 30, 100);
    }

    public x36(aj0 aj0Var, ck1 ck1Var, eg6 eg6Var, aw9 aw9Var) {
        aj0Var.getClass();
        ck1Var.getClass();
        aw9Var.getClass();
        this.b = aj0Var;
        this.c = ck1Var;
        this.d = eg6Var;
        this.e = aw9Var;
    }
}
