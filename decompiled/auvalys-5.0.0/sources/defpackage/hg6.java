package defpackage;

import ai.onnxruntime.R;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.SystemClock;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.auvalys.music.playback.PlaybackService;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hg6 implements lh6 {
    public final /* synthetic */ PlaybackService X;

    public hg6(PlaybackService playbackService) {
        this.X = playbackService;
    }

    @Override // defpackage.lh6
    public final void H(la9 la9Var, int i) {
        la9Var.getClass();
        PlaybackService playbackService = this.X;
        j27 j27Var = playbackService.B0;
        if (j27Var == null) {
            tt3.N0("queue");
            throw null;
        }
        el2 el2Var = (el2) j27Var.d.a();
        int[] iArr = j27Var.q;
        if (iArr != null && iArr.length == el2Var.O0()) {
            j27Var.q = null;
            int iO0 = el2Var.O0();
            if (iArr.length != iO0 || !rt.Y0(iArr).equals(i81.s1(v62.n0(0, iO0)))) {
                iArr = new int[iO0];
                for (int i2 = 0; i2 < iO0; i2++) {
                    iArr[i2] = i2;
                }
            }
            el2Var.r1(new t47(iArr, y57.X));
        }
        if (el2Var.O0() == 0) {
            sj8 sj8Var = yf6.g;
            sj8Var.getClass();
            sj8Var.n(null, ge2.X);
        }
        if (i == 0) {
            j27 j27Var2 = playbackService.B0;
            if (j27Var2 == null) {
                tt3.N0("queue");
                throw null;
            }
            j27Var2.f(false);
            j27 j27Var3 = playbackService.B0;
            if (j27Var3 == null) {
                tt3.N0("queue");
                throw null;
            }
            j27Var3.r();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(28:6|(1:8)(1:9)|10|(26:15|(3:18|(3:21|(1:304)(1:25)|19)|303)|17|26|(2:27|(3:29|(1:31)(1:32)|(1:275)(1:35))(2:276|36))|(3:38|(2:40|24)|41)(4:42|(3:45|(3:48|(2:277|41)(1:279)|46)|278)|51|(2:(1:61)(5:62|(2:63|(4:65|(1:67)(1:68)|(2:70|286)(2:71|285)|(1:284)(1:287))(2:283|74))|(2:76|(1:78)(0))(1:79)|80|(1:89)(4:83|(3:86|(1:289)(1:290)|84)|288|89))|24)(5:54|(3:57|(1:281)(1:282)|55)|280|(0)(0)|24))|143|267|144|145|(1:147)(1:148)|(1:150)|151|(5:154|(1:159)|(3:269|161|273)(1:272)|271|152)|270|162|(2:165|163)|274|166|(1:175)(3:170|(1:172)(1:173)|174)|176|(3:180|(1:182)|183)|184|(1:188)|(1:190)|(2:195|196)(2:194|305))(1:14)|23|24|143|267|144|145|(0)(0)|(0)|151|(1:152)|270|162|(1:163)|274|166|(2:168|175)(0)|176|(4:178|180|(0)|183)(0)|184|(2:186|188)|(0)|(1:192)|195|196) */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0290 A[LOOP:1: B:163:0x028a->B:165:0x0290, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016e  */
    @Override // defpackage.lh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(vf6 vf6Var) {
        boolean z;
        qv5 qv5Var;
        Integer numValueOf;
        oi2 oi2Var;
        oi2 oi2Var2;
        String str;
        Iterator it;
        Iterator it2;
        String str2;
        oi2 oi2Var3;
        nc7 nc7Var;
        nc7 nc7Var2;
        String str3;
        oi2 oi2Var4 = oi2.l0;
        oi2 oi2Var5 = oi2.Y;
        oi2 oi2Var6 = oi2.Z;
        oi2 oi2Var7 = oi2.j0;
        oi2 oi2Var8 = oi2.h0;
        vf6Var.getClass();
        dq1 dq1Var = this.X.H0;
        if (dq1Var == null) {
            tt3.N0("crossfader");
            throw null;
        }
        dq1Var.b();
        xf6 xf6Var = this.X.C0;
        if (xf6Var == null) {
            tt3.N0("guard");
            throw null;
        }
        el2 el2Var = (el2) xf6Var.d.a();
        fc5 fc5VarA = el2Var.a();
        String str4 = fc5VarA != null ? fc5VarA.a : null;
        fv5 fv5Var = fv5.a;
        boolean z2 = ((su5) fv5.b.getValue()).a;
        int i = vf6Var.X;
        List<Throwable> listI0 = nx7.i0(nx7.h0(nx7.e0(vf6Var, new mc7((byte) 0)), 16));
        boolean z3 = true;
        if (fc5VarA == null || !n72.H(fc5VarA)) {
            if (!listI0.isEmpty()) {
                Iterator it3 = listI0.iterator();
                while (it3.hasNext()) {
                    z = z3;
                    if (!(((Throwable) it3.next()) instanceof rc6)) {
                        z3 = z;
                    }
                }
            }
            z = z3;
            Iterator it4 = listI0.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    qv5Var = null;
                    break;
                }
                Throwable th = (Throwable) it4.next();
                qv5Var = th instanceof qv5 ? (qv5) th : null;
                if (qv5Var != null) {
                    break;
                }
            }
            if (qv5Var != null) {
                if (qv5Var.X) {
                    oi2Var6 = oi2.k0;
                    oi2Var2 = oi2Var6;
                }
                oi2Var2 = oi2Var7;
                break;
            }
            if (!listI0.isEmpty()) {
                Iterator it5 = listI0.iterator();
                while (it5.hasNext()) {
                    if (((Throwable) it5.next()) instanceof lj9) {
                        oi2Var2 = oi2Var7;
                        break;
                    }
                }
            }
            if (listI0.isEmpty()) {
                if (z2) {
                    oi2Var6 = oi2.X;
                } else {
                    Iterator it6 = listI0.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            numValueOf = null;
                            break;
                        }
                        Throwable th2 = (Throwable) it6.next();
                        vg3 vg3Var = th2 instanceof vg3 ? (vg3) th2 : null;
                        numValueOf = vg3Var != null ? Integer.valueOf(vg3Var.Z) : null;
                        if (numValueOf != null) {
                            break;
                        }
                    }
                    if (numValueOf != null) {
                        oi2Var = oi2Var6;
                        if (rt.i1(new Integer[]{401, 403, 404, 410, 416}).contains(numValueOf)) {
                            oi2Var2 = oi2Var8;
                        }
                    } else {
                        oi2Var = oi2Var6;
                    }
                    if (listI0.isEmpty()) {
                        switch (i) {
                            case 4001:
                            case 4002:
                            case 4003:
                            case 4004:
                            case 4005:
                                oi2Var2 = oi2Var4;
                                break;
                            default:
                                switch (i) {
                                    case 5001:
                                    case 5002:
                                    case 5003:
                                    case 5004:
                                        oi2Var6 = oi2.m0;
                                        break;
                                    default:
                                        if (!listI0.isEmpty()) {
                                            Iterator it7 = listI0.iterator();
                                            while (it7.hasNext()) {
                                                if (((Throwable) it7.next()) instanceof SocketTimeoutException) {
                                                    oi2Var2 = oi2Var;
                                                }
                                            }
                                            if (i != 2002) {
                                            }
                                        } else if (i != 2002) {
                                            oi2Var2 = oi2Var;
                                            break;
                                        } else if (listI0.isEmpty()) {
                                            if (i != 2001) {
                                                if (numValueOf == null) {
                                                    if ((3001 > i || i >= 3005) && i != 2008) {
                                                        if (!listI0.isEmpty()) {
                                                            Iterator it8 = listI0.iterator();
                                                            while (it8.hasNext()) {
                                                                if (((Throwable) it8.next()) instanceof m86) {
                                                                    oi2Var6 = oi2.i0;
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        oi2Var6 = oi2.o0;
                                                        break;
                                                    } else {
                                                        oi2Var6 = oi2.i0;
                                                    }
                                                }
                                                oi2Var2 = oi2Var8;
                                                break;
                                            }
                                            oi2Var2 = oi2Var5;
                                            break;
                                        } else {
                                            for (Throwable th3 : listI0) {
                                                if ((th3 instanceof UnknownHostException) || (th3 instanceof ConnectException) || (th3 instanceof NoRouteToHostException) || (th3 instanceof SSLException)) {
                                                    oi2Var2 = oi2Var5;
                                                }
                                            }
                                            if (i != 2001) {
                                            }
                                            oi2Var2 = oi2Var5;
                                        }
                                        break;
                                }
                        }
                    } else {
                        Iterator it9 = listI0.iterator();
                        while (it9.hasNext()) {
                            if (((Throwable) it9.next()) instanceof a67) {
                                break;
                            }
                        }
                        switch (i) {
                        }
                    }
                }
                oi2Var2 = oi2Var6;
            } else {
                Iterator it10 = listI0.iterator();
                while (it10.hasNext()) {
                    if (((Throwable) it10.next()) instanceof u78) {
                        break;
                    }
                }
                if (z2) {
                }
                oi2Var2 = oi2Var6;
            }
            List listI02 = nx7.i0(nx7.h0(nx7.e0(vf6Var, new r46((byte) 22)), 16));
            StringWriter stringWriter = new StringWriter();
            vf6Var.printStackTrace(new PrintWriter(stringWriter));
            sj8 sj8Var = yf6.c;
            str = fc5VarA == null ? fc5VarA.a : null;
            if (str == null) {
                str = "";
            }
            String str5 = str;
            String str6 = vf6Var.b() + " (" + vf6Var.X + ")";
            ArrayList arrayList = new ArrayList();
            it = listI02.iterator();
            while (it.hasNext()) {
                String message = ((Throwable) it.next()).getMessage();
                if (message == null || rp8.e0(message)) {
                    message = null;
                }
                if (message != null) {
                    arrayList.add(message);
                }
            }
            List listS1 = i81.s1(i81.w1(arrayList));
            ArrayList arrayList2 = new ArrayList(j81.r0(listI02, 10));
            it2 = listI02.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Throwable) it2.next()).getClass().getSimpleName());
            }
            String string = stringWriter.toString();
            string.getClass();
            String strA0 = rp8.A0(8000, string);
            if (fc5VarA != null || (str3 = fc5VarA.a) == null) {
                str2 = null;
            } else {
                un8 un8Var = (un8) yf6.m.get(str3);
                str2 = un8Var != null ? un8Var.f : null;
            }
            fv5 fv5Var2 = fv5.a;
            bg6 bg6Var = new bg6(str5, oi2Var2, str6, listS1, arrayList2, strA0, str2, !((su5) fv5.b.getValue()).a);
            oi2Var3 = oi2Var2;
            sj8Var.getClass();
            sj8Var.n(null, bg6Var);
            if (tt3.o0(str4, xf6Var.i) || oi2Var3 != xf6Var.g) {
                if (!tt3.o0(str4, xf6Var.i)) {
                    xf6Var.j = 0L;
                }
                xf6Var.h = 0;
            }
            xf6Var.i = str4;
            xf6Var.g = oi2Var3;
            if (oi2Var3 == oi2Var5 && xf6Var.j == 0) {
                xf6Var.j = SystemClock.elapsedRealtime();
            }
            if (oi2Var3 == oi2Var4) {
                x32.c = z;
            }
            if (oi2Var3 != oi2Var5 && SystemClock.elapsedRealtime() - xf6Var.j > 300000) {
                xf6Var.g(R.string.playback_msg_connection_lost);
                xf6Var.n = z;
                xf6Var.o = false;
                return;
            }
            int i2 = xf6Var.h;
            double dB = (y57.Y.b() * 0.4d) + 0.8d;
            switch (oi2Var3.ordinal()) {
                case 0:
                    long j = (i2 < 0 || i2 >= 4) ? 30000L : new long[]{3000, 6000, 12000, 24000}[i2];
                    if (i2 < 10) {
                        nc7Var = new nc7(j, false, false, 28);
                        nc7Var2 = nc7Var;
                        if (nc7Var2 == null) {
                            xf6Var.h++;
                            yi8 yi8Var = xf6Var.f;
                            ek1 ek1Var = null;
                            if (yi8Var != null) {
                                yi8Var.j(null);
                            }
                            xf6Var.f = rr5.Y(xf6Var.c, null, null, new vs4(nc7Var2, xf6Var, ek1Var, (byte) 14), 3);
                            return;
                        }
                        int iOrdinal = oi2Var3.ordinal();
                        if (iOrdinal == 0) {
                            xf6Var.m = true;
                            el2Var.V(false);
                            return;
                        } else if (iOrdinal == 2) {
                            xf6Var.g(R.string.playback_msg_too_slow);
                            return;
                        } else if (iOrdinal != 8) {
                            xf6Var.c(oi2Var3);
                            return;
                        } else {
                            xf6Var.g(R.string.playback_msg_audio_output);
                            return;
                        }
                    }
                    nc7Var2 = null;
                    if (nc7Var2 == null) {
                    }
                case 1:
                    nc7Var = new nc7((long) (((i2 < 0 || i2 >= 5) ? 90000L : new long[]{1000, 3000, 8000, 20000, 45000}[i2]) * dB), i2 >= 1, false, 28);
                    nc7Var2 = nc7Var;
                    if (nc7Var2 == null) {
                    }
                    break;
                case 2:
                    long[] jArr = {1500, 4000, 8000, 15000};
                    if (i2 < 4) {
                        nc7Var = new nc7(jArr[i2], i2 >= 2, false, 28);
                        nc7Var2 = nc7Var;
                        if (nc7Var2 == null) {
                        }
                    }
                    nc7Var2 = null;
                    if (nc7Var2 == null) {
                    }
                    break;
                case 3:
                    long[] jArr2 = {800, 2000, 4000};
                    if (i2 < 3) {
                        nc7Var = new nc7(jArr2[i2], true, i2 >= 1, 16);
                        nc7Var2 = nc7Var;
                        if (nc7Var2 == null) {
                        }
                    }
                    nc7Var2 = null;
                    if (nc7Var2 == null) {
                    }
                    break;
                case 4:
                case DictionaryEntry.BASE_FORM /* 10 */:
                    long[] jArr3 = {600, 2000};
                    if (i2 < 2) {
                        nc7Var = new nc7(jArr3[i2], true, true, 24);
                        nc7Var2 = nc7Var;
                        if (nc7Var2 == null) {
                        }
                    }
                    nc7Var2 = null;
                    if (nc7Var2 == null) {
                    }
                    break;
                case 5:
                case 6:
                case 9:
                    nc7Var2 = null;
                    if (nc7Var2 == null) {
                    }
                    break;
                case 7:
                    if (i2 < 1) {
                        nc7Var = new nc7(500L, false, false, 12);
                        nc7Var2 = nc7Var;
                        if (nc7Var2 == null) {
                        }
                    }
                    nc7Var2 = null;
                    if (nc7Var2 == null) {
                    }
                    break;
                case 8:
                    long[] jArr4 = {1500, 3000};
                    if (i2 < 2) {
                        nc7Var = new nc7(jArr4[i2], false, false, 28);
                        nc7Var2 = nc7Var;
                        if (nc7Var2 == null) {
                        }
                    }
                    nc7Var2 = null;
                    if (nc7Var2 == null) {
                    }
                    break;
                default:
                    k91.d();
                    return;
            }
        } else {
            z = true;
        }
        oi2Var6 = oi2.n0;
        oi2Var2 = oi2Var6;
        List listI022 = nx7.i0(nx7.h0(nx7.e0(vf6Var, new r46((byte) 22)), 16));
        StringWriter stringWriter2 = new StringWriter();
        vf6Var.printStackTrace(new PrintWriter(stringWriter2));
        sj8 sj8Var2 = yf6.c;
        if (fc5VarA == null) {
        }
        if (str == null) {
        }
        String str52 = str;
        String str62 = vf6Var.b() + " (" + vf6Var.X + ")";
        ArrayList arrayList3 = new ArrayList();
        it = listI022.iterator();
        while (it.hasNext()) {
        }
        List listS12 = i81.s1(i81.w1(arrayList3));
        ArrayList arrayList22 = new ArrayList(j81.r0(listI022, 10));
        it2 = listI022.iterator();
        while (it2.hasNext()) {
        }
        String string2 = stringWriter2.toString();
        string2.getClass();
        String strA02 = rp8.A0(8000, string2);
        if (fc5VarA != null) {
            str2 = null;
        }
        fv5 fv5Var22 = fv5.a;
        bg6 bg6Var2 = new bg6(str52, oi2Var2, str62, listS12, arrayList22, strA02, str2, !((su5) fv5.b.getValue()).a);
        oi2Var3 = oi2Var2;
        sj8Var2.getClass();
        sj8Var2.n(null, bg6Var2);
        if (tt3.o0(str4, xf6Var.i)) {
            if (!tt3.o0(str4, xf6Var.i)) {
            }
            xf6Var.h = 0;
        }
        xf6Var.i = str4;
        xf6Var.g = oi2Var3;
        if (oi2Var3 == oi2Var5) {
            xf6Var.j = SystemClock.elapsedRealtime();
        }
        if (oi2Var3 == oi2Var4) {
        }
        if (oi2Var3 != oi2Var5) {
        }
        int i22 = xf6Var.h;
        double dB2 = (y57.Y.b() * 0.4d) + 0.8d;
        switch (oi2Var3.ordinal()) {
        }
    }

    @Override // defpackage.lh6
    public final void e(int i) {
        PlaybackService playbackService = this.X;
        j27 j27Var = playbackService.B0;
        if (j27Var == null) {
            tt3.N0("queue");
            throw null;
        }
        j27Var.r();
        PlaybackService.y(playbackService, 3);
    }

    @Override // defpackage.lh6
    public final void n(int i, boolean z) {
        Object tg7Var;
        int i2;
        int i3;
        PlaybackService playbackService = this.X;
        if (!z) {
            if (i == 5) {
                x36 x36Var = playbackService.G0;
                if (x36Var == null) {
                    tt3.N0("sleep");
                    throw null;
                }
                if (yf6.a.getValue() instanceof c78) {
                    x36Var.a();
                }
            }
            fg2 fg2Var = playbackService.I0;
            if (fg2Var == null) {
                tt3.N0("episodes");
                throw null;
            }
            el2 el2Var = playbackService.p0;
            if (el2Var == null) {
                tt3.N0("exo");
                throw null;
            }
            fc5 fc5VarA = el2Var.a();
            el2 el2Var2 = playbackService.p0;
            if (el2Var2 == null) {
                tt3.N0("exo");
                throw null;
            }
            long jK0 = el2Var2.K0();
            mf6 mf6Var = playbackService.u0;
            fg2Var.d(fc5VarA, jK0, mf6Var != null ? mf6Var.c() : 0L);
            j27 j27Var = playbackService.B0;
            if (j27Var != null) {
                j27Var.q();
                return;
            } else {
                tt3.N0("queue");
                throw null;
            }
        }
        mu2 mu2Var = playbackService.D0;
        if (mu2Var == null) {
            tt3.N0("focus");
            throw null;
        }
        mu2Var.b = false;
        if (!mu2Var.a) {
            try {
                AudioManager audioManager = (AudioManager) mu2Var.g;
                tg7Var = audioManager != null ? Integer.valueOf(audioManager.requestAudioFocus((AudioFocusRequest) mu2Var.j)) : null;
            } catch (Throwable th) {
                tg7Var = new tg7(th);
            }
            if (tg7Var instanceof tg7) {
                tg7Var = null;
            }
            Integer num = (Integer) tg7Var;
            boolean z2 = (num != null ? num.intValue() : 1) == 1;
            mu2Var.a = z2;
            if (!z2 && !((Boolean) ((aj0) mu2Var.c).T0(dg6.E)).booleanValue()) {
                el2 el2Var3 = playbackService.p0;
                if (el2Var3 != null) {
                    el2Var3.V(false);
                    return;
                } else {
                    tt3.N0("exo");
                    throw null;
                }
            }
        }
        x36 x36Var2 = playbackService.G0;
        if (x36Var2 == null) {
            tt3.N0("sleep");
            throw null;
        }
        aj0 aj0Var = (aj0) x36Var2.b;
        if (tt3.o0(yf6.a.getValue(), d78.a) && ((Boolean) aj0Var.T0(dg6.j)).booleanValue()) {
            u68 u68VarA = u68.Companion.a((String) aj0Var.T0(dg6.k));
            LocalDateTime localDateTimeNow = LocalDateTime.now();
            localDateTimeNow.getClass();
            u68VarA.getClass();
            int second = localDateTimeNow.getSecond() + (localDateTimeNow.getMinute() * 60) + (localDateTimeNow.getHour() * 3600);
            int value = localDateTimeNow.getDayOfWeek().getValue();
            h78 h78VarB = u68VarA.b(value);
            if (h78VarB == null || (((i2 = h78VarB.a * 60) >= (i3 = h78VarB.b * 60) || second <= i2 || second >= i3) && (i2 <= i3 || second <= i2))) {
                h78 h78VarB2 = u68VarA.b(value == 1 ? 7 : value - 1);
                if (h78VarB2 == null) {
                    return;
                }
                int i4 = h78VarB2.a * 60;
                int i5 = h78VarB2.b * 60;
                if (i4 <= i5 || second >= i5) {
                    return;
                }
            }
            x36Var2.c(((Number) aj0Var.T0(dg6.n)).intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    @Override // defpackage.lh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(int i, fc5 fc5Var) {
        String strX0;
        String string;
        String string2;
        PlaybackService playbackService = this.X;
        if (playbackService.O0) {
            playbackService.O0 = false;
            el2 el2Var = playbackService.p0;
            if (el2Var == null) {
                tt3.N0("exo");
                throw null;
            }
            el2Var.B1();
            if (el2Var.H == 1) {
                el2 el2Var2 = this.X.p0;
                if (el2Var2 == null) {
                    tt3.N0("exo");
                    throw null;
                }
                el2Var2.n0(2);
            }
        }
        x36 x36Var = this.X.G0;
        if (x36Var == null) {
            tt3.N0("sleep");
            throw null;
        }
        if (yf6.a.getValue() instanceof c78) {
            ((el2) ((eg6) x36Var.d).a()).V(false);
            x36Var.a();
        }
        r17 r17Var = this.X.J0;
        if (r17Var == null) {
            tt3.N0("quality");
            throw null;
        }
        r17Var.d++;
        r17Var.e = null;
        sj8 sj8Var = yf6.o;
        ax5 ax5Var = (ax5) sj8Var.getValue();
        if (ax5Var != null) {
            if (!tt3.o0(ax5Var.a, fc5Var != null ? fc5Var.a : null)) {
                sj8Var.m(null);
            }
        }
        xf6 xf6Var = this.X.C0;
        if (xf6Var == null) {
            tt3.N0("guard");
            throw null;
        }
        el2 el2Var3 = (el2) xf6Var.d.a();
        String str = xf6Var.p;
        int i2 = xf6Var.q;
        long j = xf6Var.v;
        long j2 = xf6Var.w;
        long j3 = xf6Var.s;
        boolean z = xf6Var.t;
        boolean z2 = i == 1;
        xf6Var.a(el2Var3.m0(), fc5Var);
        if (!z2 || str == null) {
            if (i == 2 || i == 3) {
                xf6Var.A = 0;
            }
        } else if (!xf6Var.b(str, i2, j, j2, false)) {
            if (j2 < 60000 || z || j3 >= j2 / 4) {
                xf6Var.A = 0;
            } else {
                int i3 = xf6Var.A + 1;
                xf6Var.A = i3;
                if (i3 >= 3) {
                    xf6Var.A = 0;
                    xf6Var.g(R.string.playback_msg_run_through);
                }
            }
        }
        j27 j27Var = this.X.B0;
        if (j27Var == null) {
            tt3.N0("queue");
            throw null;
        }
        el2 el2Var4 = (el2) j27Var.d.a();
        if (fc5Var != null) {
            qy7 qy7Var = j27Var.g;
            String str2 = fc5Var.a;
            str2.getClass();
            List list = qy7.c;
            CharSequence charSequence = fc5Var.d.a;
            String string3 = charSequence != null ? charSequence.toString() : null;
            if (string3 == null) {
                string3 = "";
            }
            wc5 wc5Var = fc5Var.d;
            Bundle bundle = wc5Var.J;
            if (bundle == null || (string2 = bundle.getString("artist_names")) == null || (strX0 = (String) i81.L0(rp8.r0(string2, new char[]{31}))) == null) {
                CharSequence charSequence2 = wc5Var.b;
                strX0 = (charSequence2 == null || (string = charSequence2.toString()) == null) ? null : rp8.x0(string, ", ");
            }
            if (strX0 == null) {
                strX0 = "";
            }
            qy7Var.a(str2, n72.V(string3, rp8.n0(strX0, " - Topic")));
            uk5 uk5Var = uk5.a;
            String str3 = fc5Var.a;
            str3.getClass();
            synchronized (uk5.b) {
                uk5.d.put(str3, Long.valueOf(System.currentTimeMillis()));
            }
        }
        boolean z3 = i == 0;
        el2Var4.B1();
        if (el2Var4.I) {
            el2Var4.B1();
            if (el2Var4.H == 2 && el2Var4.O0() >= 3 && j27Var.o() == 0) {
                int iO0 = el2Var4.O0();
                int iM0 = el2Var4.m0();
                int i4 = j27Var.m;
                x57 x57Var = y57.X;
                ps3 ps3VarN0 = v62.n0(0, iO0);
                ArrayList arrayList = new ArrayList();
                Iterator it = ps3VarN0.iterator();
                while (true) {
                    os3 os3Var = (os3) it;
                    if (!os3Var.Z) {
                        break;
                    }
                    Object next = os3Var.next();
                    if (((Number) next).intValue() != iM0) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(arrayList);
                i81.g1(arrayList2, x57Var);
                if (arrayList2.size() >= 2 && ((Number) arrayList2.get(0)).intValue() == i4) {
                    int iE = y57.Y.e(arrayList2.size() - 1) + 1;
                    Object obj = arrayList2.get(iE);
                    ((Number) obj).intValue();
                    arrayList2.set(iE, arrayList2.get(0));
                    arrayList2.set(0, obj);
                }
                el2Var4.r1(new t47(i81.r1(i81.a1(Integer.valueOf(iM0), arrayList2)), x57Var));
                la9 la9VarV0 = el2Var4.v0();
                if (la9VarV0.p()) {
                    la9VarV0 = null;
                }
                j27Var.m = la9VarV0 != null ? la9VarV0.a(true) : -1;
                j27Var.t = false;
                j27Var.u = -1;
                j27Var.i(ge2.X, false, Integer.valueOf(el2Var4.m0()));
            } else {
                el2Var4.B1();
                if (el2Var4.I && !j27Var.t) {
                    if (j27Var.u >= 0) {
                        uk5 uk5Var2 = uk5.a;
                        if (uk5.h - j27Var.u >= 5) {
                            j27Var.k();
                        }
                    }
                }
            }
        }
        j27Var.f(z3);
        j27Var.r();
        PlaybackService playbackService2 = this.X;
        fg2 fg2Var = playbackService2.I0;
        if (fg2Var == null) {
            tt3.N0("episodes");
            throw null;
        }
        el2 el2Var5 = playbackService2.p0;
        if (el2Var5 == null) {
            tt3.N0("exo");
            throw null;
        }
        fc5 fc5VarA = el2Var5.a();
        if (fc5VarA != null && n72.G(fc5VarA)) {
            long j4 = fg2Var.X.getLong(fc5VarA.a, 0L);
            long jIntValue = n72.A(fc5VarA) != null ? r2.intValue() * 1000 : Long.MAX_VALUE;
            if (j4 > 3000 && j4 < jIntValue - 10000 && el2Var5.K0() < 2000) {
                el2Var5.m1(j4);
            }
        }
        this.X.v();
        PlaybackService.y(this.X, 2);
    }

    @Override // defpackage.lh6
    public final void r(int i) {
        sj8 sj8Var = yf6.a;
        sj8 sj8Var2 = yf6.r;
        Integer numValueOf = Integer.valueOf(i);
        sj8Var2.getClass();
        sj8Var2.n(null, numValueOf);
    }

    @Override // defpackage.lh6
    public final void s(int i) {
        if (i == 4) {
            PlaybackService playbackService = this.X;
            el2 el2Var = playbackService.p0;
            if (el2Var == null) {
                tt3.N0("exo");
                throw null;
            }
            el2Var.B1();
            playbackService.O0 = el2Var.H == 1;
            xf6 xf6Var = playbackService.C0;
            if (xf6Var == null) {
                tt3.N0("guard");
                throw null;
            }
            xf6Var.d.a();
            String str = xf6Var.p;
            if (str != null) {
                xf6Var.b(str, xf6Var.q, xf6Var.v, xf6Var.w, true);
            }
            x36 x36Var = playbackService.G0;
            if (x36Var == null) {
                tt3.N0("sleep");
                throw null;
            }
            if (yf6.a.getValue() instanceof c78) {
                x36Var.a();
            }
            j27 j27Var = playbackService.B0;
            if (j27Var == null) {
                tt3.N0("queue");
                throw null;
            }
            el2 el2Var2 = (el2) j27Var.d.a();
            if (!el2Var2.f0() || !((Boolean) j27Var.e.T0(dg6.r)).booleanValue()) {
                j27Var.f(false);
            } else {
                el2Var2.c0();
                el2Var2.V(true);
            }
        }
    }

    @Override // defpackage.lh6
    public final void u(boolean z) {
        t47 t47VarO;
        PlaybackService playbackService = this.X;
        j27 j27Var = playbackService.B0;
        if (j27Var == null) {
            tt3.N0("queue");
            throw null;
        }
        x57 x57Var = y57.X;
        el2 el2Var = (el2) j27Var.d.a();
        if (!z || el2Var.O0() == 0) {
            j27Var.r();
        } else {
            int iM0 = el2Var.m0();
            if (iM0 < 0) {
                iM0 = 0;
            }
            if (((Boolean) j27Var.e.T0(dg6.y)).booleanValue()) {
                int iO0 = el2Var.O0();
                ps3 ps3VarN0 = v62.n0(0, iO0);
                ArrayList arrayList = new ArrayList();
                Iterator it = ps3VarN0.iterator();
                while (true) {
                    os3 os3Var = (os3) it;
                    if (!os3Var.Z) {
                        break;
                    }
                    Object next = os3Var.next();
                    int iIntValue = ((Number) next).intValue();
                    if (iIntValue != iM0) {
                        Bundle bundle = el2Var.M0(iIntValue).d.J;
                        if (!tt3.o0(bundle != null ? bundle.getString("queue_origin") : null, "added")) {
                            arrayList.add(next);
                        }
                    }
                }
                List listV1 = i81.v1(arrayList);
                i81.g1(listV1, x57Var);
                ps3 ps3VarN02 = v62.n0(0, iO0);
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = ps3VarN02.iterator();
                while (true) {
                    os3 os3Var2 = (os3) it2;
                    if (!os3Var2.Z) {
                        break;
                    }
                    Object next2 = os3Var2.next();
                    int iIntValue2 = ((Number) next2).intValue();
                    if (iIntValue2 != iM0) {
                        Bundle bundle2 = el2Var.M0(iIntValue2).d.J;
                        if (tt3.o0(bundle2 != null ? bundle2.getString("queue_origin") : null, "added")) {
                            arrayList2.add(next2);
                        }
                    }
                }
                List listV12 = i81.v1(arrayList2);
                i81.g1(listV12, x57Var);
                t47VarO = new t47(i81.r1(i81.b1(i81.b1(r55.Y(Integer.valueOf(iM0)), listV1), listV12)), x57Var);
            } else {
                t47VarO = o42.O(el2Var.O0(), iM0, x57Var);
            }
            el2Var.r1(t47VarO);
            j27Var.j(iM0);
            j27Var.m = iM0;
            j27Var.r();
        }
        PlaybackService.y(playbackService, 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x0033, code lost:
    
        continue;
     */
    @Override // defpackage.lh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(id9 id9Var) {
        jx2 jx2Var;
        int i;
        Integer num;
        Integer num2;
        Long l;
        Object tg7Var;
        Integer num3;
        id9Var.getClass();
        PlaybackService playbackService = this.X;
        r17 r17Var = playbackService.J0;
        if (r17Var == null) {
            tt3.N0("quality");
            throw null;
        }
        el2 el2Var = playbackService.p0;
        if (el2Var == null) {
            tt3.N0("exo");
            throw null;
        }
        fc5 fc5VarA = el2Var.a();
        if (fc5VarA == null) {
            r17Var.d++;
            r17Var.e = null;
            yf6.o.m(null);
            return;
        }
        String str = fc5VarA.a;
        xt2 xt2VarListIterator = id9Var.a.listIterator(0);
        xt2VarListIterator.getClass();
        loop0: while (true) {
            if (!xt2VarListIterator.hasNext()) {
                jx2Var = null;
                break;
            }
            hd9 hd9Var = (hd9) xt2VarListIterator.next();
            sc9 sc9Var = hd9Var.b;
            boolean[] zArr = hd9Var.e;
            if (sc9Var.c == 1) {
                int length = zArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (zArr[i2]) {
                        int i3 = hd9Var.a;
                        for (int i4 = 0; i4 < i3; i4++) {
                            if (zArr[i4]) {
                                jx2Var = hd9Var.b.d[i4];
                                break loop0;
                            }
                        }
                    } else {
                        i2++;
                    }
                }
            }
        }
        if (jx2Var == null) {
            return;
        }
        int i5 = jx2Var.I;
        int i6 = jx2Var.j;
        int i7 = jx2Var.G;
        int i8 = jx2Var.H;
        String str2 = jx2Var.o;
        String str3 = jx2Var.k;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        wl1.s(i8, i7, "|", "|", sb);
        sb.append("|");
        sb.append(i6);
        sb.append("|");
        sb.append(i5);
        String string = sb.toString();
        if (string.equals(r17Var.e)) {
            return;
        }
        r17Var.e = string;
        long j = 1 + r17Var.d;
        r17Var.d = j;
        str.getClass();
        String str4 = jx2Var.o;
        String str5 = jx2Var.k;
        Integer numValueOf = Integer.valueOf(i8);
        if (i8 > 0) {
            num = numValueOf;
            i = i7;
        } else {
            i = i7;
            num = null;
        }
        Integer numValueOf2 = Integer.valueOf(i);
        if (i <= 0) {
            numValueOf2 = null;
        }
        Integer numValueOf3 = i6 > 0 ? Integer.valueOf(i6) : null;
        if (i5 == -1 || i5 == 0) {
            num2 = null;
        } else {
            if (i5 == 4) {
                num3 = 32;
            } else {
                try {
                    tg7Var = Integer.valueOf(ao9.r(i5) * 8);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                num3 = (Integer) tg7Var;
                if (num3 == null || num3.intValue() <= 0) {
                    num3 = null;
                }
            }
            num2 = num3;
        }
        long duration = el2Var.getDuration();
        Long lValueOf = Long.valueOf(duration);
        if (duration == -9223372036854775807L || duration <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            l = lValueOf;
        } else {
            if (n72.A(fc5VarA) != null) {
                lValueOf = Long.valueOf(r0.intValue() * 1000);
                l = lValueOf;
            } else {
                l = null;
            }
        }
        rr5.Y(r17Var.b, null, null, new lu0(j, r17Var, new lu1(str, str4, str5, num, numValueOf2, numValueOf3, num2, l), (ek1) null), 3);
    }
}
