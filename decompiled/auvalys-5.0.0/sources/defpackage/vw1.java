package defpackage;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vw1 implements pu4 {
    public static final jd7 r = fm3.r("file", "content", "data", "android.resource", "rawresource", "asset");
    public final ka9 a;
    public final ia9 b;
    public final h21 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final int l;
    public final boolean m;
    public final long n;
    public final im3 o;
    public final ConcurrentHashMap p;
    public long q;

    public vw1(h21 h21Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, Map map) {
        k(i5, 0, "bufferForPlaybackMs", "0");
        k(i6, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        k(i7, 0, "bufferForPlaybackAfterRebufferMs", "0");
        k(i8, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        k(i, i5, "minBufferMs", "bufferForPlaybackMs");
        k(i2, i6, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        k(i, i7, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        k(i2, i8, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        k(i3, i, "maxBufferMs", "minBufferMs");
        k(i4, i2, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        k(0, 0, "backBufferDurationMs", "0");
        this.a = new ka9();
        this.b = new ia9();
        this.c = h21Var;
        this.d = ao9.L(i);
        this.e = ao9.L(i2);
        this.f = ao9.L(i3);
        this.g = ao9.L(i4);
        this.h = ao9.L(i5);
        this.i = ao9.L(i6);
        this.j = ao9.L(i7);
        this.k = ao9.L(i8);
        this.l = i9;
        this.m = z;
        this.n = ao9.L(0L);
        this.p = new ConcurrentHashMap();
        this.o = im3.a(map);
        this.q = -1L;
    }

    public static void k(int i, int i2, String str, String str2) {
        if (i >= i2) {
            return;
        }
        qi0.n(qp8.g("%s cannot be less than %s", str, str2));
    }

    @Override // defpackage.pu4
    public final boolean a() {
        Iterator it = this.p.values().iterator();
        while (it.hasNext()) {
            if (((uw1) it.next()).b) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.pu4
    public final void b(wh6 wh6Var) {
        ConcurrentHashMap concurrentHashMap = this.p;
        uw1 uw1Var = (uw1) concurrentHashMap.get(wh6Var);
        if (uw1Var != null) {
            int i = uw1Var.a - 1;
            uw1Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(wh6Var);
                m();
            }
        }
        if (concurrentHashMap.isEmpty()) {
            this.q = -1L;
        }
    }

    @Override // defpackage.pu4
    public final void c(wh6 wh6Var) {
        ConcurrentHashMap concurrentHashMap = this.p;
        uw1 uw1Var = (uw1) concurrentHashMap.get(wh6Var);
        if (uw1Var != null) {
            int i = uw1Var.a - 1;
            uw1Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(wh6Var);
                m();
            }
        }
    }

    @Override // defpackage.pu4
    public final boolean d(wh6 wh6Var) {
        return false;
    }

    @Override // defpackage.pu4
    public final void e(wh6 wh6Var) {
        long id = Thread.currentThread().getId();
        long j = this.q;
        w02.K("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        this.q = id;
        ConcurrentHashMap concurrentHashMap = this.p;
        uw1 uw1Var = (uw1) concurrentHashMap.get(wh6Var);
        if (uw1Var == null) {
            uw1 uw1Var2 = new uw1();
            uw1Var2.a = 1;
            concurrentHashMap.put(wh6Var, uw1Var2);
        } else {
            uw1Var.a++;
        }
        uw1 uw1Var3 = (uw1) concurrentHashMap.get(wh6Var);
        uw1Var3.getClass();
        Integer num = (Integer) this.o.get(wh6Var.a);
        int iIntValue = (num == null || num.intValue() == -1) ? this.l : num.intValue();
        if (iIntValue == -1) {
            iIntValue = 13107200;
        }
        uw1Var3.c = iIntValue;
        uw1Var3.b = false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.pu4
    public final void f(ou4 ou4Var, tc9 tc9Var, rl2[] rl2VarArr) {
        wh6 wh6Var = ou4Var.a;
        Integer num = (Integer) this.o.get(wh6Var.a);
        int iIntValue = (num == null || num.intValue() == -1) ? this.l : num.intValue();
        uw1 uw1Var = (uw1) this.p.get(wh6Var);
        uw1Var.getClass();
        if (iIntValue == -1) {
            boolean zL = l(ou4Var);
            int length = rl2VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = 13107200;
                if (i < length) {
                    rl2 rl2Var = rl2VarArr[i];
                    if (rl2Var != null) {
                        switch (rl2Var.a().c) {
                            case -2:
                                i3 = 0;
                                i2 += i3;
                                break;
                            case -1:
                            case 1:
                                i2 += i3;
                                break;
                            case 0:
                                i3 = 144310272;
                                i2 += i3;
                                break;
                            case 2:
                                i3 = zL ? 19660800 : 131072000;
                                i2 += i3;
                                break;
                            case 3:
                            case 5:
                            case 6:
                                i3 = 131072;
                                i2 += i3;
                                break;
                            case 4:
                                i3 = 26214400;
                                i2 += i3;
                                break;
                            default:
                                w57.a();
                                break;
                        }
                        return;
                    }
                    i++;
                } else {
                    iIntValue = ao9.h(i2, 13107200, 210239488);
                }
            }
        }
        uw1Var.c = iIntValue;
        m();
    }

    @Override // defpackage.pu4
    public final be g(wh6 wh6Var) {
        return new eq(this, wh6Var);
    }

    @Override // defpackage.pu4
    public final boolean h(ou4 ou4Var) {
        int i;
        wh6 wh6Var = ou4Var.a;
        long j = ou4Var.d;
        uw1 uw1Var = (uw1) this.p.get(wh6Var);
        uw1Var.getClass();
        uw1 uw1Var2 = (uw1) this.p.get(wh6Var);
        uw1Var2.getClass();
        synchronized (uw1Var2) {
            i = uw1Var2.d;
        }
        int i2 = i * 65536;
        uw1 uw1Var3 = (uw1) this.p.get(wh6Var);
        uw1Var3.getClass();
        boolean z = i2 >= uw1Var3.c;
        if (wh6Var.equals(wh6.c)) {
            return !z;
        }
        boolean zL = l(ou4Var);
        long jMin = zL ? this.e : this.d;
        long j2 = zL ? this.g : this.f;
        float f = ou4Var.e;
        if (f > 1.0f) {
            jMin = Math.min(ao9.w(jMin, f), j2);
        }
        if (j < Math.max(jMin, 500000L)) {
            boolean z2 = (zL ? this.m : false) || !z;
            uw1Var.b = z2;
            if (!z2 && j < 500000) {
                r55.p0("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j >= j2 || z) {
            uw1Var.b = false;
        }
        return uw1Var.b;
    }

    @Override // defpackage.pu4
    public final long i(wh6 wh6Var) {
        return this.n;
    }

    @Override // defpackage.pu4
    public final boolean j(ou4 ou4Var) {
        int i;
        boolean zL = l(ou4Var);
        wh6 wh6Var = ou4Var.a;
        long jY = ao9.y(ou4Var.d, ou4Var.e);
        long jMin = ou4Var.f ? zL ? this.k : this.j : zL ? this.i : this.h;
        long j = ou4Var.g;
        if (j != -9223372036854775807L) {
            jMin = Math.min(j / 2, jMin);
        }
        if (jMin <= 0 || jY >= jMin) {
            return true;
        }
        if (!(zL ? this.m : false)) {
            uw1 uw1Var = (uw1) this.p.get(wh6Var);
            uw1Var.getClass();
            synchronized (uw1Var) {
                i = uw1Var.d;
            }
            int i2 = i * 65536;
            uw1 uw1Var2 = (uw1) this.p.get(wh6Var);
            uw1Var2.getClass();
            if (i2 >= uw1Var2.c) {
                return true;
            }
        }
        return false;
    }

    public final boolean l(ou4 ou4Var) {
        la9 la9Var = ou4Var.b;
        bc5 bc5Var = la9Var.m(la9Var.g(ou4Var.c.a, this.b).c, this.a, 0L).b.b;
        if (bc5Var == null) {
            return false;
        }
        String scheme = bc5Var.a.getScheme();
        return TextUtils.isEmpty(scheme) || r.contains(scheme);
    }

    public final void m() {
        ConcurrentHashMap concurrentHashMap = this.p;
        boolean zIsEmpty = concurrentHashMap.isEmpty();
        h21 h21Var = this.c;
        int i = 0;
        if (zIsEmpty) {
            synchronized (h21Var) {
                h21Var.H(0);
            }
        } else {
            Iterator it = concurrentHashMap.values().iterator();
            while (it.hasNext()) {
                i += ((uw1) it.next()).c;
            }
            h21Var.H(i);
        }
    }
}
