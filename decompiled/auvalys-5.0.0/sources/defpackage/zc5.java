package defpackage;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zc5 implements ze {
    public int A;
    public boolean B;
    public final Context a;
    public final mx1 c;
    public final PlaybackSession d;
    public String j;
    public PlaybackMetrics.Builder k;
    public int l;
    public vf6 o;
    public ya4 p;
    public ya4 q;
    public ya4 r;
    public jx2 s;
    public jx2 t;
    public jx2 u;
    public boolean v;
    public byte w;
    public boolean x;
    public int y;
    public int z;
    public final Executor b = l80.L();
    public final ka9 f = new ka9();
    public final ia9 g = new ia9();
    public final HashMap i = new HashMap();
    public final HashMap h = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public int m = 0;
    public int n = 0;

    public zc5(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        mx1 mx1Var = new mx1();
        this.c = mx1Var;
        mx1Var.d = this;
    }

    @Override // defpackage.ze
    public final void a(it9 it9Var) {
        ya4 ya4Var = this.p;
        if (ya4Var != null) {
            jx2 jx2Var = (jx2) ya4Var.X;
            if (jx2Var.w == -1) {
                ix2 ix2VarA = jx2Var.a();
                ix2VarA.u = it9Var.a;
                ix2VarA.v = it9Var.b;
                this.p = new ya4(new jx2(ix2VarA), (String) ya4Var.Y);
            }
        }
    }

    public final boolean b(ya4 ya4Var) {
        String str;
        if (ya4Var == null) {
            return false;
        }
        String str2 = (String) ya4Var.Y;
        mx1 mx1Var = this.c;
        synchronized (mx1Var) {
            str = mx1Var.f;
        }
        return str2.equals(str);
    }

    @Override // defpackage.ze
    public final void c(int i) {
        if (i == 1) {
            this.v = true;
        }
        this.l = i;
    }

    @Override // defpackage.ze
    public final void d(vf6 vf6Var) {
        this.o = vf6Var;
    }

    @Override // defpackage.ze
    public final void e(uc5 uc5Var) {
        this.w = uc5Var.a;
    }

    @Override // defpackage.ze
    public final void f(rt1 rt1Var) {
        this.y += rt1Var.g;
        this.z += rt1Var.e;
    }

    @Override // defpackage.ze
    public final void g(ye yeVar, int i, long j) {
        tf5 tf5Var = yeVar.d;
        if (tf5Var != null) {
            String strC = this.c.c(yeVar.b, tf5Var);
            HashMap map = this.i;
            Long l = (Long) map.get(strC);
            HashMap map2 = this.h;
            Long l2 = (Long) map2.get(strC);
            map.put(strC, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            map2.put(strC, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:338:0x0584 A[PHI: r7
      0x0584: PHI (r7v31 int) = (r7v30 int), (r7v29 int), (r7v29 int), (r7v29 int) binds: [B:345:0x0595, B:327:0x056a, B:328:0x056c, B:329:0x056e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0627 A[ORIG_RETURN, RETURN] */
    @Override // defpackage.ze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(nh6 nh6Var, yq3 yq3Var) throws NumberFormatException {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        j00 j00Var;
        j00 j00Var2;
        int i7;
        int i8;
        j00 j00Var3;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        int i13;
        zc5 zc5Var;
        jx2 jx2Var;
        z92 z92Var;
        int i14;
        if (((wq2) yq3Var.Y).a.size() == 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            boolean z3 = true;
            if (i15 >= ((wq2) yq3Var.Y).a.size()) {
                break;
            }
            int iB = ((wq2) yq3Var.Y).b(i15);
            ye yeVar = (ye) ((SparseArray) yq3Var.Z).get(iB);
            yeVar.getClass();
            mx1 mx1Var = this.c;
            if (iB == 0) {
                synchronized (mx1Var) {
                    try {
                        mx1Var.d.getClass();
                        la9 la9Var = mx1Var.e;
                        mx1Var.e = yeVar.b;
                        Iterator it = mx1Var.c.values().iterator();
                        while (it.hasNext()) {
                            lx1 lx1Var = (lx1) it.next();
                            if (!lx1Var.b(la9Var, mx1Var.e) || lx1Var.a(yeVar)) {
                                it.remove();
                                if (lx1Var.a.equals(mx1Var.f)) {
                                    mx1Var.a(lx1Var);
                                }
                                if (lx1Var.e) {
                                    mx1Var.d.n(yeVar, lx1Var.a);
                                }
                            }
                        }
                        mx1Var.d(yeVar);
                    } finally {
                    }
                }
            } else if (iB == 11) {
                int i16 = this.l;
                synchronized (mx1Var) {
                    try {
                        mx1Var.d.getClass();
                        if (i16 != 0) {
                            z3 = false;
                        }
                        Iterator it2 = mx1Var.c.values().iterator();
                        while (it2.hasNext()) {
                            lx1 lx1Var2 = (lx1) it2.next();
                            if (lx1Var2.a(yeVar)) {
                                it2.remove();
                                boolean zEquals = lx1Var2.a.equals(mx1Var.f);
                                if (zEquals) {
                                    mx1Var.a(lx1Var2);
                                }
                                if (lx1Var2.e) {
                                    if (z3 && zEquals) {
                                        boolean z4 = lx1Var2.f;
                                    }
                                    mx1Var.d.n(yeVar, lx1Var2.a);
                                }
                            }
                        }
                        mx1Var.d(yeVar);
                    } finally {
                    }
                }
            } else {
                mx1Var.e(yeVar);
            }
            i15++;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (yq3Var.Q(0)) {
            ye yeVar2 = (ye) ((SparseArray) yq3Var.Z).get(0);
            yeVar2.getClass();
            if (this.k != null) {
                l(yeVar2.b, yeVar2.d);
            }
        }
        if (yq3Var.Q(2) && this.k != null) {
            xt2 xt2VarListIterator = nh6Var.e0().a.listIterator(0);
            loop3: while (true) {
                if (!xt2VarListIterator.hasNext()) {
                    z92Var = null;
                    break;
                }
                hd9 hd9Var = (hd9) xt2VarListIterator.next();
                for (int i17 = 0; i17 < hd9Var.a; i17++) {
                    if (hd9Var.e[i17] && (z92Var = hd9Var.b.d[i17].s) != null) {
                        break loop3;
                    }
                }
            }
            if (z92Var != null) {
                PlaybackMetrics.Builder builder = this.k;
                String str = ao9.a;
                int i18 = 0;
                while (true) {
                    if (i18 >= z92Var.h0) {
                        i14 = 1;
                        break;
                    }
                    UUID uuid = z92Var.X[i18].Y;
                    if (uuid.equals(di0.e)) {
                        i14 = 3;
                        break;
                    } else if (uuid.equals(di0.f)) {
                        i14 = 2;
                        break;
                    } else {
                        if (uuid.equals(di0.d)) {
                            i14 = 6;
                            break;
                        }
                        i18++;
                    }
                }
                builder.setDrmType(i14);
            }
        }
        if (yq3Var.Q(1011)) {
            this.A++;
        }
        vf6 vf6Var = this.o;
        if (vf6Var == null) {
            i9 = 1;
            i10 = 2;
            i2 = 6;
            i6 = 13;
            i3 = 8;
            i4 = 7;
            i5 = 9;
        } else {
            int i19 = vf6Var.X;
            Context context = this.a;
            boolean z5 = this.w == 4;
            if (i19 == 1001) {
                j00Var = new j00(20, 0);
            } else {
                if (vf6Var instanceof hk2) {
                    hk2 hk2Var = (hk2) vf6Var;
                    z = hk2Var.n0 == 1;
                    i = hk2Var.r0;
                } else {
                    i = 0;
                    z = false;
                }
                Throwable cause = vf6Var.getCause();
                cause.getClass();
                int i20 = 27;
                if (cause instanceof IOException) {
                    if (cause instanceof vg3) {
                        j00Var3 = new j00(5, ((vg3) cause).Z);
                    } else {
                        if ((cause instanceof ug3) || (cause instanceof m86)) {
                            i2 = 6;
                            i5 = 9;
                            i4 = 7;
                            i3 = 8;
                            j00Var = new j00(z5 ? 10 : 11, 0);
                        } else {
                            boolean z6 = cause instanceof tg3;
                            if (z6 || (cause instanceof ni9)) {
                                i7 = 9;
                                if (ev5.b(context).c() == 1) {
                                    j00Var = new j00(3, 0);
                                } else {
                                    Throwable cause2 = cause.getCause();
                                    if (cause2 instanceof UnknownHostException) {
                                        i2 = 6;
                                        j00Var = new j00(6, 0);
                                        i5 = 9;
                                        i6 = 13;
                                        i3 = 8;
                                        i4 = 7;
                                        this.b.execute(new vp2((Object) this, (Object) new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(j00Var.X).setSubErrorCode(j00Var.Y).setException(vf6Var).build(), (byte) 16));
                                        i9 = 1;
                                        this.B = true;
                                        this.o = null;
                                        i10 = 2;
                                    } else {
                                        i2 = 6;
                                        if (cause2 instanceof SocketTimeoutException) {
                                            i8 = 7;
                                            j00Var = new j00(7, 0);
                                        } else {
                                            i8 = 7;
                                            if (z6 && ((tg3) cause).Y == 1) {
                                                j00Var = new j00(4, 0);
                                            } else {
                                                j00Var = new j00(8, 0);
                                                i5 = 9;
                                                i4 = 7;
                                                i3 = 8;
                                            }
                                        }
                                        i5 = 9;
                                        i4 = i8;
                                        i6 = 13;
                                        i3 = 8;
                                        this.b.execute(new vp2((Object) this, (Object) new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(j00Var.X).setSubErrorCode(j00Var.Y).setException(vf6Var).build(), (byte) 16));
                                        i9 = 1;
                                        this.B = true;
                                        this.o = null;
                                        i10 = 2;
                                    }
                                }
                            } else if (i19 == 1002) {
                                j00Var = new j00(21, 0);
                            } else if (cause instanceof aa2) {
                                Throwable cause3 = cause.getCause();
                                cause3.getClass();
                                if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                    int iV = ao9.v(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                    switch (ao9.u(iV)) {
                                        case 6002:
                                            i20 = 24;
                                            break;
                                        case 6003:
                                            i20 = 28;
                                            break;
                                        case 6004:
                                            i20 = 25;
                                            break;
                                        case 6005:
                                            i20 = 26;
                                            break;
                                    }
                                    j00Var3 = new j00(i20, iV);
                                } else {
                                    j00Var = cause3 instanceof MediaDrmResetException ? new j00(27, 0) : cause3 instanceof NotProvisionedException ? new j00(24, 0) : cause3 instanceof DeniedByServerException ? new j00(29, 0) : cause3 instanceof wj9 ? new j00(23, 0) : cause3 instanceof lv1 ? new j00(28, 0) : new j00(30, 0);
                                }
                            } else if ((cause instanceof mo2) && (cause.getCause() instanceof FileNotFoundException)) {
                                Throwable cause4 = cause.getCause();
                                cause4.getClass();
                                Throwable cause5 = cause4.getCause();
                                j00Var = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new j00(32, 0) : new j00(31, 0);
                            } else {
                                i7 = 9;
                                j00Var = new j00(9, 0);
                            }
                            i5 = i7;
                            i2 = 6;
                            i6 = 13;
                            i3 = 8;
                            i4 = 7;
                            this.b.execute(new vp2((Object) this, (Object) new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(j00Var.X).setSubErrorCode(j00Var.Y).setException(vf6Var).build(), (byte) 16));
                            i9 = 1;
                            this.B = true;
                            this.o = null;
                            i10 = 2;
                        }
                        i6 = 13;
                        this.b.execute(new vp2((Object) this, (Object) new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(j00Var.X).setSubErrorCode(j00Var.Y).setException(vf6Var).build(), (byte) 16));
                        i9 = 1;
                        this.B = true;
                        this.o = null;
                        i10 = 2;
                    }
                    j00Var = j00Var3;
                } else {
                    int i21 = 24;
                    i2 = 6;
                    i3 = 8;
                    i4 = 7;
                    i5 = 9;
                    if (z && (i == 0 || i == 1)) {
                        j00Var = new j00(35, 0);
                    } else if (z && i == 3) {
                        j00Var = new j00(15, 0);
                    } else if (z && i == 2) {
                        j00Var = new j00(23, 0);
                    } else {
                        if (cause instanceof g95) {
                            i6 = 13;
                            j00Var2 = new j00(13, ao9.v(((g95) cause).h0));
                        } else {
                            i6 = 13;
                            if (cause instanceof e95) {
                                j00Var = new j00(14, ((e95) cause).X);
                            } else if (cause instanceof OutOfMemoryError) {
                                j00Var = new j00(14, 0);
                            } else if (cause instanceof l00) {
                                j00Var = new j00(17, 0);
                            } else if (cause instanceof n00) {
                                j00Var2 = new j00(18, ((n00) cause).X);
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                switch (ao9.u(errorCode)) {
                                    case 6002:
                                        break;
                                    case 6003:
                                        i21 = 28;
                                        break;
                                    case 6004:
                                        i21 = 25;
                                        break;
                                    case 6005:
                                        i21 = 26;
                                        break;
                                    default:
                                        i21 = 27;
                                        break;
                                }
                                j00Var2 = new j00(i21, errorCode);
                            } else {
                                j00Var = new j00(22, 0);
                            }
                            this.b.execute(new vp2((Object) this, (Object) new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(j00Var.X).setSubErrorCode(j00Var.Y).setException(vf6Var).build(), (byte) 16));
                            i9 = 1;
                            this.B = true;
                            this.o = null;
                            i10 = 2;
                        }
                        j00Var = j00Var2;
                        this.b.execute(new vp2((Object) this, (Object) new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(j00Var.X).setSubErrorCode(j00Var.Y).setException(vf6Var).build(), (byte) 16));
                        i9 = 1;
                        this.B = true;
                        this.o = null;
                        i10 = 2;
                    }
                    i6 = 13;
                    this.b.execute(new vp2((Object) this, (Object) new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(j00Var.X).setSubErrorCode(j00Var.Y).setException(vf6Var).build(), (byte) 16));
                    i9 = 1;
                    this.B = true;
                    this.o = null;
                    i10 = 2;
                }
            }
            i2 = 6;
            i6 = 13;
            i3 = 8;
            i4 = 7;
            i5 = 9;
            this.b.execute(new vp2((Object) this, (Object) new PlaybackErrorEvent.Builder().setTimeSinceCreatedMillis(jElapsedRealtime - this.e).setErrorCode(j00Var.X).setSubErrorCode(j00Var.Y).setException(vf6Var).build(), (byte) 16));
            i9 = 1;
            this.B = true;
            this.o = null;
            i10 = 2;
        }
        if (yq3Var.Q(i10)) {
            id9 id9VarE0 = nh6Var.e0();
            boolean zA = id9VarE0.a(i10);
            boolean zA2 = id9VarE0.a(i9);
            boolean zA3 = id9VarE0.a(3);
            if (zA || zA2 || zA3) {
                if (zA) {
                    jx2Var = null;
                } else {
                    jx2Var = null;
                    if (!Objects.equals(this.s, null)) {
                        this.s = null;
                        o(1, jElapsedRealtime, null);
                    }
                }
                if (!zA2 && !Objects.equals(this.t, jx2Var)) {
                    this.t = jx2Var;
                    o(0, jElapsedRealtime, jx2Var);
                }
                if (!zA3 && !Objects.equals(this.u, jx2Var)) {
                    this.u = jx2Var;
                    o(2, jElapsedRealtime, jx2Var);
                }
            }
        }
        if (b(this.p)) {
            jx2 jx2Var2 = (jx2) this.p.X;
            if (jx2Var2.w != -1) {
                if (!Objects.equals(this.s, jx2Var2)) {
                    this.s = jx2Var2;
                    o(1, jElapsedRealtime, jx2Var2);
                }
                this.p = null;
            }
        }
        if (b(this.q)) {
            jx2 jx2Var3 = (jx2) this.q.X;
            if (!Objects.equals(this.t, jx2Var3)) {
                this.t = jx2Var3;
                o(0, jElapsedRealtime, jx2Var3);
            }
            this.q = null;
        }
        if (b(this.r)) {
            jx2 jx2Var4 = (jx2) this.r.X;
            if (!Objects.equals(this.u, jx2Var4)) {
                this.u = jx2Var4;
                o(2, jElapsedRealtime, jx2Var4);
            }
            this.r = null;
        }
        switch (ev5.b(this.a).c()) {
            case 0:
                i11 = 0;
                break;
            case 1:
                i11 = i5;
                break;
            case 2:
                i11 = 2;
                break;
            case 3:
                i11 = 4;
                break;
            case 4:
                i11 = 5;
                break;
            case 5:
                i11 = i2;
                break;
            case 6:
            case 8:
            default:
                i11 = 1;
                break;
            case 7:
                i11 = 3;
                break;
            case 9:
                i11 = i3;
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                i11 = i4;
                break;
        }
        if (i11 != this.n) {
            this.n = i11;
            this.b.execute(new vp2((Object) this, (Object) new NetworkEvent.Builder().setNetworkType(i11).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build(), (byte) 15));
        }
        if (nh6Var.i() != 2) {
            this.v = false;
        }
        if (nh6Var.U() == null) {
            this.x = false;
            i12 = 10;
        } else {
            i12 = 10;
            if (yq3Var.Q(10)) {
                this.x = true;
            }
        }
        int i22 = nh6Var.i();
        if (this.v) {
            i13 = 5;
        } else if (this.x) {
            i13 = i6;
        } else {
            if (i22 != 4) {
                int i23 = 2;
                if (i22 == 2) {
                    int i24 = this.m;
                    i13 = (i24 == 0 || i24 == 2 || i24 == 12) ? i23 : !nh6Var.s() ? i4 : nh6Var.t0() != 0 ? i12 : i2;
                } else {
                    i23 = 3;
                    if (i22 != 3) {
                        z2 = true;
                        i13 = (i22 != 1 || this.m == 0) ? this.m : 12;
                    } else if (!nh6Var.s()) {
                        i13 = 4;
                    } else if (nh6Var.t0() != 0) {
                        i13 = i5;
                    }
                }
                if (this.m != i13) {
                    this.m = i13;
                    this.B = z2;
                    this.b.execute(new vp2((Object) this, (Object) new PlaybackStateEvent.Builder().setState(this.m).setTimeSinceCreatedMillis(jElapsedRealtime - this.e).build(), (byte) 18));
                }
                if (yq3Var.Q(1028)) {
                    return;
                }
                mx1 mx1Var2 = this.c;
                ye yeVar3 = (ye) ((SparseArray) yq3Var.Z).get(1028);
                yeVar3.getClass();
                synchronized (mx1Var2) {
                    try {
                        String str2 = mx1Var2.f;
                        if (str2 != null) {
                            lx1 lx1Var3 = (lx1) mx1Var2.c.get(str2);
                            lx1Var3.getClass();
                            mx1Var2.a(lx1Var3);
                        }
                        Iterator it3 = mx1Var2.c.values().iterator();
                        while (it3.hasNext()) {
                            lx1 lx1Var4 = (lx1) it3.next();
                            it3.remove();
                            if (lx1Var4.e && (zc5Var = mx1Var2.d) != null) {
                                zc5Var.n(yeVar3, lx1Var4.a);
                            }
                        }
                    } finally {
                    }
                }
                return;
            }
            i13 = 11;
        }
        z2 = true;
        if (this.m != i13) {
        }
        if (yq3Var.Q(1028)) {
        }
    }

    @Override // defpackage.ze
    public final void j(ye yeVar, uc5 uc5Var) {
        tf5 tf5Var = yeVar.d;
        if (tf5Var == null) {
            return;
        }
        jx2 jx2Var = uc5Var.c;
        jx2Var.getClass();
        la9 la9Var = yeVar.b;
        tf5Var.getClass();
        ya4 ya4Var = new ya4(jx2Var, this.c.c(la9Var, tf5Var));
        int i = uc5Var.b;
        if (i != 0) {
            if (i == 1) {
                this.q = ya4Var;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.r = ya4Var;
                return;
            }
        }
        this.p = ya4Var;
    }

    public final void k() {
        PlaybackMetrics.Builder builder = this.k;
        if (builder != null && this.B) {
            builder.setAudioUnderrunCount(this.A);
            this.k.setVideoFramesDropped(this.y);
            this.k.setVideoFramesPlayed(this.z);
            Long l = (Long) this.h.get(this.j);
            this.k.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.i.get(this.j);
            this.k.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.k.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.b.execute(new vp2((Object) this, (Object) this.k.build(), (byte) 17));
        }
        this.k = null;
        this.j = null;
        this.A = 0;
        this.y = 0;
        this.z = 0;
        this.s = null;
        this.t = null;
        this.u = null;
        this.B = false;
    }

    public final void l(la9 la9Var, tf5 tf5Var) {
        int iB;
        PlaybackMetrics.Builder builder = this.k;
        if (tf5Var == null || (iB = la9Var.b(tf5Var.a)) == -1) {
            return;
        }
        ia9 ia9Var = this.g;
        int i = 0;
        la9Var.f(iB, ia9Var, false);
        int i2 = ia9Var.c;
        ka9 ka9Var = this.f;
        la9Var.n(i2, ka9Var);
        bc5 bc5Var = ka9Var.b.b;
        if (bc5Var != null) {
            int iC = ao9.C(bc5Var.a, bc5Var.b);
            i = iC != 0 ? iC != 1 ? iC != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i);
        if (ka9Var.k != -9223372036854775807L && !ka9Var.i && !ka9Var.g && !ka9Var.a()) {
            builder.setMediaDurationMillis(ao9.Z(ka9Var.k));
        }
        builder.setPlaybackType(ka9Var.a() ? 2 : 1);
        this.B = true;
    }

    public final void m(ye yeVar, String str) {
        tf5 tf5Var = yeVar.d;
        if (tf5Var == null || !tf5Var.b()) {
            k();
            this.j = str;
            this.k = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.10.1");
            l(yeVar.b, tf5Var);
        }
    }

    public final void n(ye yeVar, String str) {
        tf5 tf5Var = yeVar.d;
        if ((tf5Var == null || !tf5Var.b()) && str.equals(this.j)) {
            k();
        }
        this.h.remove(str);
        this.i.remove(str);
    }

    public final void o(int i, long j, jx2 jx2Var) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (jx2Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(2);
            String str = jx2Var.n;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = jx2Var.o;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = jx2Var.k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i2 = jx2Var.j;
            if (i2 != -1) {
                timeSinceCreatedMillis.setBitrate(i2);
            }
            int i3 = jx2Var.v;
            if (i3 != -1) {
                timeSinceCreatedMillis.setWidth(i3);
            }
            int i4 = jx2Var.w;
            if (i4 != -1) {
                timeSinceCreatedMillis.setHeight(i4);
            }
            int i5 = jx2Var.G;
            if (i5 != -1) {
                timeSinceCreatedMillis.setChannelCount(i5);
            }
            int i6 = jx2Var.H;
            if (i6 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i6);
            }
            String str4 = jx2Var.d;
            if (str4 != null) {
                String str5 = ao9.a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = jx2Var.z;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.B = true;
        this.b.execute(new vp2((Object) this, (Object) timeSinceCreatedMillis.build(), (byte) 14));
    }
}
