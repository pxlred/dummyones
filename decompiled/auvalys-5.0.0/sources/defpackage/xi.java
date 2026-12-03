package defpackage;

import android.graphics.Bitmap;
import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xi implements rk3, a95, j23 {
    public final /* synthetic */ byte X;
    public boolean Y;
    public final Object Z;
    public final Object h0;

    public xi(lp0 lp0Var) {
        this.X = (byte) 3;
        lp0Var.getClass();
        this.Z = lp0Var;
        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        key.getClass();
        int[] iArr = (int[]) ((uk0) lp0Var).h(key);
        this.Y = iArr != null ? rt.t0(18, iArr) : false;
        this.h0 = y32.A(lp0Var);
    }

    public static boolean j(sb2 sb2Var, sb2 sb2Var2) {
        int i;
        boolean zB = sb2Var2.b();
        int i2 = sb2Var2.a;
        if (zB) {
            int i3 = sb2Var.a;
            return !(i3 == 2 && i2 == 1) && (i3 == 2 || i3 == 0 || i3 == i2) && ((i = sb2Var.b) == 0 || i == sb2Var2.b);
        }
        k91.e("Fully specified range ", sb2Var2, " not actually fully specified.");
        return false;
    }

    public static boolean k(sb2 sb2Var, sb2 sb2Var2, Set set) {
        if (set.contains(sb2Var2)) {
            return j(sb2Var, sb2Var2);
        }
        if (!o32.P(3, "CXCP")) {
            return false;
        }
        Log.d("CXCP", "DynamicRangeResolver: Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  " + sb2Var + "\nCandidate dynamic range:\n  " + sb2Var2);
        return false;
    }

    public static sb2 m(sb2 sb2Var, LinkedHashSet linkedHashSet, Set set) {
        if (sb2Var.a != 1) {
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                sb2 sb2Var2 = (sb2) it.next();
                int i = sb2Var2.a;
                if (!sb2Var2.b()) {
                    qi0.p("Fully specified DynamicRange must have fully defined encoding.");
                    break;
                }
                if (i != 1 && k(sb2Var, sb2Var2, set)) {
                    return sb2Var2;
                }
            }
        }
        return null;
    }

    public static void w(Set set, sb2 sb2Var, or1 or1Var) {
        Set set2 = set;
        d6.w("Cannot update already-empty constraints.", !set2.isEmpty());
        or1Var.getClass();
        sb2Var.getClass();
        Set setC = ((vb2) or1Var.Y).c(sb2Var);
        Set set3 = setC;
        if (set3.isEmpty()) {
            return;
        }
        Set setX1 = i81.x1(set);
        set.retainAll(set3);
        if (set2.isEmpty()) {
            throw new IllegalArgumentException(("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  " + sb2Var + "\nConstraints:\n  " + setC + "\nExisting constraints:\n  " + setX1).toString());
        }
    }

    @Override // defpackage.rk3
    public int a() {
        int height;
        synchronized (this.h0) {
            height = ((ImageReader) this.Z).getHeight();
        }
        return height;
    }

    @Override // defpackage.rk3
    public int b() {
        int width;
        synchronized (this.h0) {
            width = ((ImageReader) this.Z).getWidth();
        }
        return width;
    }

    @Override // defpackage.rk3
    public nk3 c() {
        Image imageAcquireLatestImage;
        synchronized (this.h0) {
            try {
                imageAcquireLatestImage = ((ImageReader) this.Z).acquireLatestImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new vi(imageAcquireLatestImage);
        }
    }

    @Override // defpackage.rk3
    public void close() {
        synchronized (this.h0) {
            ((ImageReader) this.Z).close();
        }
    }

    @Override // defpackage.j23
    public void e(Object obj) {
        byte b = this.X;
        Object obj2 = this.h0;
        Object obj3 = this.Z;
        switch (b) {
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                sw5 sw5Var = (sw5) obj3;
                if (!this.Y) {
                    sw5Var.e(bitmap);
                    vk2 vk2Var = (vk2) obj2;
                    cj4 cj4Var = new cj4(sw5Var.b());
                    ed5 ed5Var = (ed5) vk2Var.Z;
                    ed5Var.i0.execute(new bd5((byte) 0, vk2Var.Y, ed5Var, (jc5) vk2Var.h0, cj4Var));
                    break;
                }
                break;
            default:
                md5 md5Var = (md5) obj3;
                boolean z = this.Y;
                tc5 tc5Var = (tc5) obj2;
                kg5.f(tc5Var.t, (nd5) obj);
                ao9.B(tc5Var.t);
                if (z) {
                    tc5Var.u(md5Var);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.rk3
    public int f() {
        int imageFormat;
        synchronized (this.h0) {
            imageFormat = ((ImageReader) this.Z).getImageFormat();
        }
        return imageFormat;
    }

    @Override // defpackage.rk3
    public void g() {
        synchronized (this.h0) {
            this.Y = true;
            ((ImageReader) this.Z).setOnImageAvailableListener(null, null);
        }
    }

    @Override // defpackage.rk3
    public Surface getSurface() {
        Surface surface;
        synchronized (this.h0) {
            surface = ((ImageReader) this.Z).getSurface();
        }
        return surface;
    }

    public boolean h(long j) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((z44) this.h0).Y;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            if (qn6.a(((tn6) obj).a, j)) {
                break;
            }
            i++;
        }
        tn6 tn6Var = (tn6) obj;
        return (tn6Var != null ? tn6Var.h : false) || n() == in6.i0;
    }

    @Override // defpackage.j23
    public void i(Throwable th) {
        switch (this.X) {
            case 2:
                if (!this.Y) {
                    r55.p0("NotificationProvider", "Failed to load bitmap: " + th.getMessage());
                    break;
                }
                break;
            default:
                tc5 tc5Var = (tc5) this.h0;
                if (th instanceof UnsupportedOperationException) {
                    r55.q0("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    r55.N("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                ao9.B(tc5Var.t);
                if (this.Y) {
                    tc5Var.u((md5) this.Z);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.a95
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public ey d(w30 w30Var) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        d95 hyVar;
        int i;
        ey eyVar;
        String str = ((f95) w30Var.a).a;
        ey eyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                if (!this.Y || Build.VERSION.SDK_INT < 36) {
                    hyVar = new hy(mediaCodecCreateByCodecName, (HandlerThread) ((dy) this.h0).get());
                    i = 0;
                } else {
                    hyVar = new tc7((Object) mediaCodecCreateByCodecName, (byte) 17);
                    i = 4;
                }
                eyVar = new ey(mediaCodecCreateByCodecName, (HandlerThread) ((dy) this.Z).get(), hyVar, (ka4) w30Var.f);
            } catch (Exception e) {
                e = e;
            }
            try {
                Trace.endSection();
                Surface surface = (Surface) w30Var.d;
                if (surface == null && ((f95) w30Var.a).i && Build.VERSION.SDK_INT >= 35) {
                    i |= 8;
                }
                eyVar.e((MediaFormat) w30Var.b, surface, (MediaCrypto) w30Var.e, i);
                return eyVar;
            } catch (Exception e2) {
                e = e2;
                eyVar2 = eyVar;
                if (eyVar2 != null) {
                    eyVar2.a();
                } else if (mediaCodecCreateByCodecName != null) {
                    mediaCodecCreateByCodecName.release();
                }
                throw e;
            }
        } catch (Exception e3) {
            e = e3;
            mediaCodecCreateByCodecName = null;
        }
    }

    public in6 n() {
        int i;
        z44 z44Var = (z44) this.h0;
        in6 in6Var = (in6) z44Var.h0;
        in6 in6Var2 = in6.X;
        if (in6Var != in6Var2) {
            return in6Var;
        }
        MotionEvent motionEvent = (MotionEvent) z44Var.Z;
        if (motionEvent != null && (i = Build.VERSION.SDK_INT) >= 29) {
            int classification = motionEvent.getClassification();
            if (classification == 1) {
                return in6.Y;
            }
            if (classification == 2) {
                return in6.Z;
            }
            if (classification != 3) {
                if (classification == 5 && i >= 34) {
                    return in6.h0;
                }
            } else if (i >= 34) {
                return in6.i0;
            }
        }
        return in6Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k05 o(Long l, Long l2, ya yaVar, boolean z) {
        List list;
        String str;
        Long lValueOf;
        long j;
        long jLongValue;
        Iterator it;
        ya yaVar2;
        boolean z2;
        long jLongValue2;
        String string = ((StringBuilder) this.Z).toString();
        Long lValueOf2 = null;
        if (rp8.e0(string)) {
            return null;
        }
        List<kd6> listK1 = i81.k1((ArrayList) this.h0, new sp7((byte) 21));
        if (z) {
            g76 g76VarE = rg9.e(string);
            Object obj = g76VarE.Y;
            Object obj2 = g76VarE.X;
            Number number = (Number) obj;
            if (number.intValue() > 0 || ((String) obj2).length() != string.length()) {
                int iIntValue = number.intValue();
                String str2 = (String) obj2;
                int length = str2.length();
                ArrayList arrayList = new ArrayList();
                for (kd6 kd6Var : listK1) {
                    int iB = v62.B(kd6Var.a - iIntValue, 0, length);
                    int iB2 = v62.B(kd6Var.b - iIntValue, 0, length);
                    kd6 kd6VarA = iB2 > iB ? kd6.a(kd6Var, iB, iB2, 0L, 0L, 12) : null;
                    if (kd6VarA != null) {
                        arrayList.add(kd6VarA);
                    }
                }
                str = str2;
                list = arrayList;
            } else {
                list = listK1;
                str = string;
            }
        }
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                lValueOf = Long.valueOf(((kd6) it2.next()).c);
                while (it2.hasNext()) {
                    Long lValueOf3 = Long.valueOf(((kd6) it2.next()).c);
                    if (lValueOf.compareTo(lValueOf3) > 0) {
                        lValueOf = lValueOf3;
                    }
                }
            } else {
                lValueOf = null;
            }
            if (lValueOf == null) {
                j = -1;
                it = list.iterator();
                if (it.hasNext()) {
                    lValueOf2 = Long.valueOf(((kd6) it.next()).d);
                    while (it.hasNext()) {
                        Long lValueOf4 = Long.valueOf(((kd6) it.next()).d);
                        if (lValueOf2.compareTo(lValueOf4) < 0) {
                            lValueOf2 = lValueOf4;
                        }
                    }
                }
                long jLongValue3 = lValueOf2 == null ? lValueOf2.longValue() : l2 != null ? l2.longValue() : -1L;
                if (list.isEmpty()) {
                    yaVar2 = yaVar;
                    z2 = z;
                    jLongValue2 = jLongValue3;
                } else {
                    yaVar2 = yaVar;
                    z2 = z;
                    jLongValue2 = l2 != null ? l2.longValue() : -1L;
                }
                return new k05(str, j, jLongValue2, list, yaVar2, z2);
            }
            jLongValue = lValueOf.longValue();
        }
        j = jLongValue;
        it = list.iterator();
        if (it.hasNext()) {
        }
        if (lValueOf2 == null) {
        }
        if (list.isEmpty()) {
        }
        return new k05(str, j, jLongValue2, list, yaVar2, z2);
    }

    @Override // defpackage.rk3
    public void p(final qk3 qk3Var, final Executor executor) {
        Handler handler;
        synchronized (this.h0) {
            this.Y = false;
            ImageReader.OnImageAvailableListener onImageAvailableListener = new ImageReader.OnImageAvailableListener() { // from class: wi
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    xi xiVar = this.X;
                    Executor executor2 = executor;
                    qk3 qk3Var2 = qk3Var;
                    synchronized (xiVar.h0) {
                        try {
                            if (!xiVar.Y) {
                                executor2.execute(new fb((Object) xiVar, (Object) qk3Var2, (byte) 3));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            };
            ImageReader imageReader = (ImageReader) this.Z;
            if (r55.a != null) {
                handler = r55.a;
            } else {
                synchronized (r55.class) {
                    try {
                        if (r55.a == null) {
                            r55.a = f72.z(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
                handler = r55.a;
            }
            imageReader.setOnImageAvailableListener(onImageAvailableListener, handler);
        }
    }

    @Override // defpackage.rk3
    public int q() {
        int maxImages;
        synchronized (this.h0) {
            maxImages = ((ImageReader) this.Z).getMaxImages();
        }
        return maxImages;
    }

    @Override // defpackage.rk3
    public nk3 r() {
        Image imageAcquireNextImage;
        synchronized (this.h0) {
            try {
                imageAcquireNextImage = ((ImageReader) this.Z).acquireNextImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new vi(imageAcquireNextImage);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object s(v21 v21Var, String str, fk1 fk1Var) throws lj9 {
        ao8 ao8Var;
        v21 v21Var2;
        String str2;
        Long lQ;
        Double D;
        String str3;
        zg3 zg3VarC;
        String str4;
        String strX;
        Long lU;
        jz jzVar;
        String strX2;
        Long lU2;
        sq9 sq9Var;
        if (fk1Var instanceof ao8) {
            ao8Var = (ao8) fk1Var;
            int i = ao8Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ao8Var.l0 = i - Integer.MIN_VALUE;
            } else {
                ao8Var = new ao8(this, fk1Var);
            }
        }
        ao8 ao8Var2 = ao8Var;
        Object objB = ao8Var2.j0;
        int i2 = ao8Var2.l0;
        Double D2 = null;
        byte b = 1;
        if (i2 == 0) {
            x32.R(objB);
            wq3 wq3Var = (wq3) this.Z;
            boolean z = v21Var.g;
            ub8 ub8Var = new ub8(str, b);
            ao8Var2.h0 = v21Var;
            ao8Var2.i0 = str;
            ao8Var2.l0 = 1;
            objB = wq3.b(wq3Var, v21Var, "player", null, z, null, ub8Var, ao8Var2, 20);
            jm1 jm1Var = jm1.X;
            if (objB == jm1Var) {
                return jm1Var;
            }
            v21Var2 = v21Var;
            str2 = str;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str5 = ao8Var2.i0;
            v21Var2 = ao8Var2.h0;
            x32.R(objB);
            str2 = str5;
        }
        x34 x34Var = (x34) objB;
        String str6 = v21Var2.a;
        String strB = v21Var2.b();
        x34Var.getClass();
        str2.getClass();
        str6.getClass();
        strB.getClass();
        String strX3 = ym8.x(ym8.f(x34Var, "playabilityStatus", "status"));
        if (!tt3.o0(strX3, "OK")) {
            String strX4 = ym8.x(ym8.f(x34Var, "playabilityStatus", "reason"));
            if (strX4 != null) {
                strX3 = strX4;
            } else if (strX3 == null) {
                strX3 = "unknown";
            }
            throw new lj9(str2, strX3);
        }
        List listR = ym8.r(ym8.f(x34Var, "streamingData", "adaptiveFormats"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            h34 h34Var = (h34) it.next();
            String strX5 = ym8.x(ym8.f(h34Var, "mimeType"));
            if (strX5 == null || !zp8.N(strX5, "video/mp4", false) || !rp8.R(strX5, "avc1", false) || (strX2 = ym8.x(ym8.f(h34Var, "url"))) == null || (lU2 = ym8.u(ym8.f(h34Var, "itag"))) == null) {
                sq9Var = null;
            } else {
                int iLongValue = (int) lU2.longValue();
                Long lU3 = ym8.u(ym8.f(h34Var, "width"));
                int iLongValue2 = lU3 != null ? (int) lU3.longValue() : 0;
                Long lU4 = ym8.u(ym8.f(h34Var, "height"));
                sq9Var = new sq9(iLongValue, iLongValue2, lU4 != null ? (int) lU4.longValue() : 0, strX5, strX2);
            }
            if (sq9Var != null) {
                arrayList.add(sq9Var);
            }
        }
        List listK1 = i81.k1(arrayList, new sp7((byte) 9));
        List<h34> listR2 = ym8.r(ym8.f(x34Var, "streamingData", "adaptiveFormats"));
        ArrayList arrayList2 = new ArrayList();
        for (h34 h34Var2 : listR2) {
            String strX6 = ym8.x(ym8.f(h34Var2, "mimeType"));
            if (strX6 == null || !zp8.N(strX6, "audio/", false) || (strX = ym8.x(ym8.f(h34Var2, "url"))) == null || (lU = ym8.u(ym8.f(h34Var2, "itag"))) == null) {
                jzVar = null;
            } else {
                int iLongValue3 = (int) lU.longValue();
                Long lU5 = ym8.u(ym8.f(h34Var2, "bitrate"));
                int iLongValue4 = lU5 != null ? (int) lU5.longValue() : 0;
                Long lU6 = ym8.u(ym8.f(h34Var2, "contentLength"));
                Long lU7 = ym8.u(ym8.f(h34Var2, "audioSampleRate"));
                Integer numValueOf = lU7 != null ? Integer.valueOf((int) lU7.longValue()) : null;
                Long lU8 = ym8.u(ym8.f(h34Var2, "audioChannels"));
                jzVar = new jz(iLongValue3, strX6, iLongValue4, strX, lU6, numValueOf, lU8 != null ? Integer.valueOf((int) lU8.longValue()) : null, ym8.x(ym8.f(h34Var2, "audioQuality")));
            }
            if (jzVar != null) {
                arrayList2.add(jzVar);
            }
        }
        List listK12 = i81.k1(arrayList2, new sp7((byte) 10));
        jz jzVar2 = (jz) i81.L0(listK12);
        if (jzVar2 == null || (str3 = jzVar2.d) == null) {
            lQ = null;
        } else {
            try {
                yg3 yg3Var = new yg3();
                yg3Var.f(null, str3);
                zg3VarC = yg3Var.c();
            } catch (IllegalArgumentException unused) {
                zg3VarC = null;
            }
            if (zg3VarC != null) {
                List list = zg3VarC.f;
                if (list == null) {
                    str4 = null;
                    if (str4 == null) {
                        lQ = zp8.Q(str4);
                    }
                } else {
                    ns3 ns3VarI0 = v62.i0(v62.n0(0, list.size()), 2);
                    int i3 = ns3VarI0.X;
                    int i4 = ns3VarI0.Y;
                    int i5 = ns3VarI0.Z;
                    if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                        while (!"expire".equals(list.get(i3))) {
                            if (i3 == i4) {
                                str4 = null;
                                break;
                            }
                            i3 += i5;
                        }
                        str4 = (String) list.get(i3 + 1);
                        if (str4 == null) {
                        }
                    }
                }
            }
        }
        h34 h34VarF = ym8.f(x34Var, "playerConfig", "audioConfig", "loudnessDb");
        c44 c44Var = h34VarF instanceof c44 ? (c44) h34VarF : null;
        if (c44Var != null) {
            cq3 cq3Var = i34.a;
            D = yp8.D(c44Var.a());
        } else {
            D = null;
        }
        Long lU9 = ym8.u(ym8.f(x34Var, "videoDetails", "lengthSeconds"));
        Integer numValueOf2 = lU9 != null ? Integer.valueOf((int) lU9.longValue()) : null;
        String strX7 = ym8.x(ym8.f(x34Var, "videoDetails", "title"));
        String strX8 = ym8.x(ym8.f(x34Var, "videoDetails", "author"));
        h34 h34VarF2 = ym8.f(x34Var, "playerConfig", "audioConfig", "perceptualLoudnessDb");
        c44 c44Var2 = h34VarF2 instanceof c44 ? (c44) h34VarF2 : null;
        if (c44Var2 != null) {
            cq3 cq3Var2 = i34.a;
            D2 = yp8.D(c44Var2.a());
        }
        return new co8(str2, listK12, lQ, D, numValueOf2, strX7, strX8, str6, strB, D2, listK1);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:32|18|70|33|34|(2:37|(1:39)(3:40|41|(0)(0)))(3:36|26|(2:68|69)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01b7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01b9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v6, types: [co8, java.lang.Object, java.util.Collection, java.util.Iterator] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c5 -> B:26:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00e4 -> B:41:0x00f5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0141 -> B:47:0x0146). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object t(String str, fk1 fk1Var) {
        bo8 bo8Var;
        ArrayList arrayList;
        Iterator it;
        bo8 bo8Var2;
        String str2;
        Iterator it2;
        bo8 bo8Var3;
        v21 v21Var;
        Exception e;
        ArrayList arrayList2;
        Iterator it3;
        Iterator it4;
        lj9 e2;
        Iterator it5;
        co8 co8Var;
        xi xiVar = this;
        if (fk1Var instanceof bo8) {
            bo8Var = (bo8) fk1Var;
            int i = bo8Var.r0;
            if ((i & Integer.MIN_VALUE) != 0) {
                bo8Var.r0 = i - Integer.MIN_VALUE;
            } else {
                bo8Var = new bo8(xiVar, fk1Var);
            }
        }
        Object objS = bo8Var.p0;
        int i2 = bo8Var.r0;
        int i3 = 2;
        int i4 = 1;
        ?? r4 = 0;
        boolean z = false;
        z = false;
        z = false;
        boolean z2 = false;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(objS);
            arrayList = new ArrayList();
            it = ((List) xiVar.h0).iterator();
            bo8Var2 = bo8Var;
            str2 = str;
            if (it.hasNext()) {
            }
        } else if (i2 == 1) {
            v21Var = bo8Var.k0;
            Iterator it6 = bo8Var.j0;
            arrayList = bo8Var.i0;
            String str3 = bo8Var.h0;
            try {
                x32.R(objS);
                it5 = it6;
                bo8Var3 = bo8Var;
                str2 = str3;
            } catch (lj9 e3) {
                e2 = e3;
                it4 = it6;
                bo8Var3 = bo8Var;
                str2 = str3;
                arrayList2 = arrayList;
                it3 = it4;
                arrayList2.add(v21Var.a + ": " + e2.X);
                bo8Var2 = bo8Var3;
                it = it3;
                arrayList = arrayList2;
                i3 = 2;
                i4 = 1;
                xiVar = this;
                r4 = z2;
                if (it.hasNext()) {
                }
            } catch (Exception e4) {
                e = e4;
                it2 = it6;
                bo8Var3 = bo8Var;
                str2 = str3;
                arrayList2 = arrayList;
                it3 = it2;
                arrayList2.add(v21Var.a + ": " + e.getMessage());
                bo8Var2 = bo8Var3;
                it = it3;
                arrayList = arrayList2;
                i3 = 2;
                i4 = 1;
                xiVar = this;
                r4 = z2;
                if (it.hasNext()) {
                }
            }
            arrayList2 = arrayList;
            it3 = it5;
            co8Var = (co8) objS;
            if (co8Var.b.isEmpty()) {
            }
        } else {
            if (i2 != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj = bo8Var.o0;
            Iterator it7 = bo8Var.n0;
            Collection collection = bo8Var.m0;
            co8 co8Var2 = bo8Var.l0;
            v21 v21Var2 = bo8Var.k0;
            Iterator it8 = bo8Var.j0;
            ArrayList arrayList3 = bo8Var.i0;
            String str4 = bo8Var.h0;
            x32.R(objS);
            ArrayList arrayList4 = collection;
            String str5 = str4;
            ArrayList arrayList5 = arrayList3;
            co8 co8Var3 = co8Var2;
            bo8 bo8Var4 = bo8Var;
            v21 v21Var3 = v21Var2;
            Iterator it9 = it7;
            if (((Boolean) objS).booleanValue()) {
                arrayList4.add(obj);
            }
            co8Var = co8Var3;
            i3 = 2;
            xiVar = this;
            z2 = z;
            if (it9.hasNext()) {
                Object next = it9.next();
                String str6 = ((jz) next).d;
                String strB = v21Var3.b();
                bo8Var4.h0 = str5;
                bo8Var4.i0 = arrayList5;
                bo8Var4.j0 = it8;
                bo8Var4.k0 = v21Var3;
                bo8Var4.l0 = co8Var;
                bo8Var4.m0 = arrayList4;
                bo8Var4.n0 = it9;
                bo8Var4.o0 = next;
                bo8Var4.r0 = i3;
                px1 px1Var = w32.a;
                v21 v21Var4 = v21Var3;
                co8Var3 = co8Var;
                String str7 = str5;
                z = false;
                objS = rr5.x0(mw1.Z, new h71(str6, strB, xiVar, false ? 1 : 0, (byte) 14), bo8Var4);
                if (objS != jm1Var) {
                    v21Var3 = v21Var4;
                    obj = next;
                    str5 = str7;
                    if (((Boolean) objS).booleanValue()) {
                    }
                    co8Var = co8Var3;
                    i3 = 2;
                    xiVar = this;
                    z2 = z;
                    if (it9.hasNext()) {
                        co8 co8Var4 = co8Var;
                        v21 v21Var5 = v21Var3;
                        String str8 = str5;
                        ArrayList arrayList6 = arrayList4;
                        if (!arrayList6.isEmpty()) {
                            String str9 = co8Var4.a;
                            Long l = co8Var4.c;
                            Double d = co8Var4.d;
                            Integer num = co8Var4.e;
                            String str10 = co8Var4.f;
                            String str11 = co8Var4.g;
                            String str12 = co8Var4.h;
                            String str13 = co8Var4.i;
                            Double d2 = co8Var4.j;
                            List list = co8Var4.k;
                            str12.getClass();
                            return new co8(str9, arrayList6, l, d, num, str10, str11, str12, str13, d2, list);
                        }
                        arrayList5.add(v21Var5.a + ": URLs refused");
                        bo8Var2 = bo8Var4;
                        it = it8;
                        arrayList = arrayList5;
                        str2 = str8;
                        i3 = 2;
                        i4 = 1;
                        xiVar = this;
                        r4 = z2;
                        if (it.hasNext()) {
                            v21 v21Var6 = (v21) it.next();
                            try {
                            } catch (lj9 e5) {
                                e2 = e5;
                                it4 = it;
                                bo8Var3 = bo8Var2;
                                v21Var = v21Var6;
                                z2 = r4;
                                arrayList2 = arrayList;
                                it3 = it4;
                                arrayList2.add(v21Var.a + ": " + e2.X);
                                bo8Var2 = bo8Var3;
                                it = it3;
                                arrayList = arrayList2;
                                i3 = 2;
                                i4 = 1;
                                xiVar = this;
                                r4 = z2;
                                if (it.hasNext()) {
                                }
                            } catch (Exception e6) {
                                e = e6;
                                it2 = it;
                                bo8Var3 = bo8Var2;
                                v21Var = v21Var6;
                                z2 = r4;
                                arrayList2 = arrayList;
                                it3 = it2;
                                arrayList2.add(v21Var.a + ": " + e.getMessage());
                                bo8Var2 = bo8Var3;
                                it = it3;
                                arrayList = arrayList2;
                                i3 = 2;
                                i4 = 1;
                                xiVar = this;
                                r4 = z2;
                                if (it.hasNext()) {
                                }
                            }
                            bo8Var2.h0 = str2;
                            bo8Var2.i0 = arrayList;
                            bo8Var2.j0 = it;
                            bo8Var2.k0 = v21Var6;
                            bo8Var2.l0 = r4;
                            bo8Var2.m0 = r4;
                            bo8Var2.n0 = r4;
                            bo8Var2.o0 = r4;
                            bo8Var2.r0 = i4;
                            objS = xiVar.s(v21Var6, str2, bo8Var2);
                            if (objS != jm1Var) {
                                it5 = it;
                                bo8Var3 = bo8Var2;
                                v21Var = v21Var6;
                                z2 = r4;
                                arrayList2 = arrayList;
                                it3 = it5;
                                co8Var = (co8) objS;
                                if (co8Var.b.isEmpty()) {
                                    arrayList2.add(v21Var.a + ": no audio");
                                    bo8Var2 = bo8Var3;
                                    it = it3;
                                    arrayList = arrayList2;
                                    r4 = z2;
                                    if (it.hasNext()) {
                                        throw new lj9(str2, i81.Q0(arrayList, "; ", null, null, null, 62));
                                    }
                                } else {
                                    if (!xiVar.Y) {
                                        return co8Var;
                                    }
                                    List list2 = co8Var.b;
                                    ArrayList arrayList7 = new ArrayList();
                                    it9 = list2.iterator();
                                    arrayList5 = arrayList2;
                                    arrayList4 = arrayList7;
                                    bo8Var4 = bo8Var3;
                                    it8 = it3;
                                    str5 = str2;
                                    v21Var3 = v21Var;
                                    z2 = z2;
                                    if (it9.hasNext()) {
                                    }
                                }
                            }
                        }
                    }
                }
                return jm1Var;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LinkedHashMap u(ArrayList arrayList, List list, List list2) {
        sb2 sb2Var;
        int i;
        int i2;
        sb2 sb2Var2;
        ArrayList arrayList2;
        Set set;
        LinkedHashSet linkedHashSet;
        sb2 sb2VarF;
        or1 or1Var = (or1) this.h0;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            sb2 sb2Var3 = ((d30) obj).d;
            sb2Var3.getClass();
            linkedHashSet2.add(sb2Var3);
        }
        Set setB = ((vb2) or1Var.Y).b();
        Set<sb2> setW1 = i81.w1(setB);
        Iterator it = linkedHashSet2.iterator();
        while (it.hasNext()) {
            w(setW1, (sb2) it.next(), or1Var);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            sb2Var = sb2.c;
            if (!zHasNext) {
                break;
            }
            im9 im9Var = (im9) list.get(((Number) it2.next()).intValue());
            sb2 sb2Var4 = (sb2) im9Var.a(bk3.s, sb2Var);
            sb2Var4.getClass();
            if (sb2Var4.equals(sb2Var)) {
                arrayList5.add(im9Var);
            } else {
                int i5 = sb2Var4.a;
                int i6 = sb2Var4.b;
                if (i5 == 2 || ((i5 != 0 && i6 == 0) || (i5 == 0 && i6 != 0))) {
                    arrayList4.add(im9Var);
                } else {
                    arrayList3.add(im9Var);
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        ArrayList arrayList6 = new ArrayList();
        arrayList6.addAll(arrayList3);
        arrayList6.addAll(arrayList4);
        arrayList6.addAll(arrayList5);
        int size2 = arrayList6.size();
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            int i7 = i3 + 1;
            im9 im9Var2 = (im9) obj2;
            sb2 sb2Var5 = (sb2) im9Var2.a(bk3.s, sb2Var);
            sb2Var5.getClass();
            String str = (String) im9Var2.d(ty8.K);
            str.getClass();
            if (sb2Var5.b()) {
                linkedHashSet = linkedHashSet2;
                set = setB;
                i = i7;
                i2 = size2;
                if (setW1.contains(sb2Var5)) {
                    sb2VarM = sb2Var5;
                    sb2Var2 = sb2Var;
                    arrayList2 = arrayList6;
                }
                sb2Var2 = sb2Var;
                arrayList2 = arrayList6;
                sb2VarM = null;
            } else {
                int i8 = sb2Var5.a;
                int i9 = sb2Var5.b;
                i = i7;
                i2 = size2;
                sb2 sb2Var6 = sb2.d;
                if (i8 == 1 && i9 == 0) {
                    linkedHashSet = linkedHashSet2;
                    set = setB;
                    if (setW1.contains(sb2Var6)) {
                        sb2VarM = sb2Var6;
                        sb2Var2 = sb2Var;
                        arrayList2 = arrayList6;
                    }
                    sb2Var2 = sb2Var;
                    arrayList2 = arrayList6;
                    sb2VarM = null;
                } else {
                    sb2 sb2VarM = m(sb2Var5, linkedHashSet2, setW1);
                    sb2Var2 = sb2Var;
                    arrayList2 = arrayList6;
                    set = setB;
                    linkedHashSet = linkedHashSet2;
                    if (sb2VarM == null) {
                        sb2VarM = m(sb2Var5, linkedHashSet3, setW1);
                        if (sb2VarM != null) {
                            if (o32.P(3, "CXCP")) {
                                Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " from concurrently bound use case.\n" + sb2Var5 + "\n->\n" + sb2VarM);
                            }
                        } else if (k(sb2Var5, sb2Var6, setW1)) {
                            if (o32.P(3, "CXCP")) {
                                Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " to no compatible HDR dynamic ranges.\n" + sb2Var5 + "\n->\n" + sb2Var6);
                            }
                            sb2VarM = sb2Var6;
                        } else if (i8 == 2 && (i9 == 10 || i9 == 0)) {
                            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                            if (Build.VERSION.SDK_INT >= 33) {
                                sb2VarF = l4.f((lp0) this.Z);
                                if (sb2VarF != null) {
                                    linkedHashSet4.add(sb2VarF);
                                }
                            } else {
                                sb2VarF = null;
                            }
                            linkedHashSet4.add(sb2.e);
                            sb2VarM = m(sb2Var5, linkedHashSet4, setW1);
                            if (sb2VarM != null) {
                                if (o32.P(3, "CXCP")) {
                                    StringBuilder sbO = um2.o("DynamicRangeResolver: Resolved dynamic range for use case ", str, "from ", sb2VarM.equals(sb2VarF) ? "recommended" : "required", " 10-bit supported dynamic range.\n");
                                    sbO.append(sb2Var5);
                                    sbO.append("\n->\n");
                                    sbO.append(sb2VarM);
                                    Log.d("CXCP", sbO.toString());
                                }
                            }
                        } else {
                            for (sb2 sb2VarM2 : setW1) {
                                if (!sb2VarM2.b()) {
                                    qi0.p("Candidate dynamic range must be fully specified.");
                                    return null;
                                }
                                if (!sb2VarM2.equals(sb2Var6) && j(sb2Var5, sb2VarM2)) {
                                    if (o32.P(3, "CXCP")) {
                                        Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " from validated dynamic range constraints or supported HDR dynamic ranges.\n" + sb2Var5 + "\n->\n" + sb2VarM2);
                                    }
                                }
                            }
                            sb2VarM2 = null;
                        }
                    } else if (o32.P(3, "CXCP")) {
                        Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " from existing attached surface.\n" + sb2Var5 + "\n->\n" + sb2VarM);
                    }
                    sb2VarM2 = sb2VarM;
                }
            }
            if (sb2VarM2 == null) {
                throw new IllegalArgumentException("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  " + ((String) im9Var2.d(ty8.K)) + "\nRequested dynamic range:\n  " + sb2Var5 + "\nSupported dynamic ranges:\n  " + set + "\nConstrained set of concurrent dynamic ranges:\n  " + setW1);
            }
            w(setW1, sb2VarM2, or1Var);
            linkedHashMap.put(im9Var2, sb2VarM2);
            linkedHashSet2 = linkedHashSet;
            if (!linkedHashSet2.contains(sb2VarM2)) {
                linkedHashSet3.add(sb2VarM2);
            }
            i3 = i;
            size2 = i2;
            sb2Var = sb2Var2;
            arrayList6 = arrayList2;
            setB = set;
        }
        return linkedHashMap;
    }

    public void v() {
        if (((StringBuilder) this.Z).length() > 0) {
            this.Y = true;
        }
    }

    public xi(List list, List list2, boolean z) {
        this.X = (byte) 6;
        list2.getClass();
        this.Z = list;
        this.h0 = list2;
        this.Y = z;
    }

    public /* synthetic */ xi(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Z = obj;
        this.h0 = obj2;
    }

    public xi(ImageReader imageReader) {
        this.X = (byte) 0;
        this.h0 = new Object();
        this.Y = true;
        this.Z = imageReader;
    }

    public xi(dy dyVar, dy dyVar2) {
        this.X = (byte) 1;
        this.Z = dyVar;
        this.h0 = dyVar2;
        this.Y = true;
    }

    public xi(wq3 wq3Var, ArrayList arrayList, int i) {
        this.X = (byte) 7;
        Collection collection = (i & 2) != 0 ? w21.d : arrayList;
        boolean z = (i & 4) != 0;
        collection.getClass();
        this.Z = wq3Var;
        this.h0 = collection;
        this.Y = z;
    }

    public xi() {
        this.X = (byte) 8;
        this.Z = new StringBuilder();
        this.h0 = new ArrayList();
    }

    public xi(tc5 tc5Var, md5 md5Var, boolean z, jh6 jh6Var) {
        this.X = (byte) 5;
        this.h0 = tc5Var;
        this.Z = md5Var;
        this.Y = z;
    }
}
