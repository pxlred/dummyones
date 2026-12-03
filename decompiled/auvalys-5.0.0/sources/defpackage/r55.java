package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.TypedArray;
import android.graphics.ColorSpace;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.ImageWriter;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class r55 {
    public static volatile Handler a;
    public static final ce1 b = new ce1(-751094785, false, new je1(17));
    public static final ce1 c = new ce1(2076162236, false, new je1(18));
    public static final ce1 d = new ce1(-1114413704, false, new ie1(11));
    public static final ce1 e = new ce1(-1315343219, false, new wa1(16));
    public static final ce1 f = new ce1(-1783284845, false, new wa1(17));
    public static final ce1 g = new ce1(237847398, false, new wa1(18));
    public static final ce1 h = new ce1(-190303157, false, new ie1(12));
    public static final ce1 i = new ce1(-1356366846, false, new ie1(13));
    public static final ce1 j = new ce1(-195774489, false, new ke1(16));
    public static final ce1 k = new ce1(-1541547667, false, new je1(1));
    public static final ww6 l = new ww6((byte) 4);
    public static final or1 m = new or1((Object) new r24(1), (byte) 24);
    public static final Object n = new Object();
    public static final vq6 o = new vq6(19);
    public static final he1 p = new he1(4);
    public static final qq7 q = new qq7();
    public static final ln0 r = new ln0(6, "NO_THREAD_ELEMENTS", false);
    public static final mh8 s = new mh8(10);
    public static final mh8 t = new mh8(11);
    public static final mh8 u = new mh8(12);
    public static final int[] v = new int[0];

    public static jk4 A(jk4 jk4Var) {
        jk4Var.g();
        jk4Var.Z = true;
        return jk4Var.Y > 0 ? jk4Var : jk4.h0;
    }

    public static final void B(im1 im1Var, CancellationException cancellationException) {
        t14 t14Var = (t14) im1Var.H().k0(u02.t0);
        if (t14Var != null) {
            t14Var.j(cancellationException);
        } else {
            ju1.n("Scope cannot be cancelled because it does not have a job: ", im1Var);
        }
    }

    public static void C(int[] iArr, int[] iArr2, int i2) {
        int iQ = iArr2[0];
        int[] iArr3 = new int[i2];
        if (iQ != 0) {
            int i3 = 0;
            while (i3 < i2) {
                int iQ2 = 0;
                for (int i4 = 0; i4 < i3; i4++) {
                    iQ2 += sd0.q(iArr3[i4], iArr2[i3 - i4]);
                }
                int i5 = i3 + 1;
                int iN = 0 - sd0.N((int) ((iQ2 + (iArr2[i5] >> 3)) << 3), iQ);
                iArr3[i3] = iN >> 3;
                for (int i6 = 0; i6 < (i5 >> 1); i6++) {
                    int i7 = iArr3[i6];
                    int i8 = (i3 - 1) - i6;
                    int i9 = iArr3[i8];
                    iArr3[i6] = sd0.q(iN, i9) + i7;
                    iArr3[i8] = sd0.q(iN, i7) + i9;
                }
                iQ -= sd0.q(sd0.q(iN, iN), iQ);
                if (iQ < (iArr2[0] >> 10)) {
                    break;
                } else {
                    i3 = i5;
                }
            }
        }
        for (int i10 = 0; i10 < i2; i10++) {
            iArr[i10] = sd0.t(iArr3[i10], 16);
        }
    }

    public static final void D(AutoCloseable autoCloseable, Throwable th) {
        boolean zIsTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    yf9.j(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    x32.e(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                }
                if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else if (autoCloseable instanceof MediaDrm) {
                    ((MediaDrm) autoCloseable).release();
                    return;
                } else {
                    w57.a();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static List E(lp0 lp0Var) {
        Size[] inputSizes;
        lp0Var.getClass();
        uk0 uk0Var = (uk0) lp0Var;
        Set set = (Set) uk0Var.m0.getValue();
        if (set.isEmpty()) {
            CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
            key.getClass();
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) uk0Var.h(key);
            if (streamConfigurationMap != null && (inputSizes = streamConfigurationMap.getInputSizes(34)) != null) {
                return rt.g1(inputSizes);
            }
        } else {
            Iterator it = set.iterator();
            Set setW1 = null;
            while (true) {
                if (it.hasNext()) {
                    lp0 lp0VarG = uk0Var.g(((vo0) it.next()).a);
                    lp0.i.getClass();
                    if (!kp0.b(lp0VarG)) {
                        break;
                    }
                    CameraCharacteristics.Key key2 = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                    key2.getClass();
                    StreamConfigurationMap streamConfigurationMap2 = (StreamConfigurationMap) ((uk0) lp0VarG).h(key2);
                    if (streamConfigurationMap2 == null) {
                        break;
                    }
                    Size[] inputSizes2 = streamConfigurationMap2.getInputSizes(34);
                    if (inputSizes2 == null) {
                        inputSizes2 = new Size[0];
                    }
                    int[] validOutputFormatsForInput = streamConfigurationMap2.getValidOutputFormatsForInput(34);
                    if (validOutputFormatsForInput == null) {
                        validOutputFormatsForInput = v;
                    }
                    if (!rt.t0(256, validOutputFormatsForInput)) {
                        break;
                    }
                    Set setI1 = rt.i1(inputSizes2);
                    if (setW1 == null) {
                        setW1 = i81.w1(setI1);
                    } else {
                        setW1.retainAll(setI1);
                    }
                    if (setW1.isEmpty()) {
                        break;
                    }
                } else if (setW1 != null) {
                    return i81.s1(setW1);
                }
            }
        }
        return ge2.X;
    }

    public static final void F(int i2, int i3) {
        if (i2 <= i3) {
            return;
        }
        ju1.m(wl1.l("toIndex (", i2, ") is greater than size (", i3, ")."));
    }

    public static final Object G(v13 v13Var, ek1 ek1Var) {
        rp7 rp7Var = new rp7(ek1Var, ek1Var.z());
        return ur8.h(rp7Var, true, rp7Var, v13Var);
    }

    public static yi H(Surface surface, int i2, nn8 nn8Var, Handler handler) {
        ImageWriter imageWriterNewInstance;
        handler.getClass();
        int i3 = Build.VERSION.SDK_INT;
        int i4 = nn8Var.a;
        if (i3 >= 29) {
            imageWriterNewInstance = ImageWriter.newInstance(surface, 1, i4);
            imageWriterNewInstance.getClass();
        } else {
            StringBuilder sbO = um2.o("Ignoring format (", nn8.a(i4), ") for ", u06.k(i2, "Input-"), ". Android ");
            sbO.append(i3);
            sbO.append(" does not support creating ImageWriters with formats. This may lead to unexpected behaviors.");
            Log.w("CXCP", sbO.toString());
            imageWriterNewInstance = ImageWriter.newInstance(surface, 1);
            imageWriterNewInstance.getClass();
        }
        yi yiVar = new yi(imageWriterNewInstance, i2);
        imageWriterNewInstance.setOnImageReleasedListener(yiVar, handler);
        return yiVar;
    }

    public static jk4 I() {
        return new jk4(10);
    }

    public static void J(String str, String str2) {
        synchronized (n) {
            Log.d(str, w(str2, null));
        }
    }

    public static void K(String str, String str2, Exception exc) {
        synchronized (n) {
            Log.d(str, w(str2, exc));
        }
    }

    public static final long L(float f2, int i2) {
        float f3 = 1.0f - f2;
        return k75.e((((i2 >> 16) & 255) * f3) / 255.0f, (((i2 >> 8) & 255) * f3) / 255.0f, ((i2 & 255) * f3) / 255.0f, 0.0f, 24);
    }

    public static void M(String str, String str2) {
        synchronized (n) {
            Log.e(str, w(str2, null));
        }
    }

    public static void N(String str, String str2, Throwable th) {
        synchronized (n) {
            Log.e(str, w(str2, th));
        }
    }

    public static final void O(im1 im1Var) {
        y12.T(im1Var.H());
    }

    public static Object P(Future future) {
        d6.w("Future was expected to be done, " + future, future.isDone());
        return T(future);
    }

    public static ps3 Q(Collection collection) {
        collection.getClass();
        return new ps3(0, collection.size() - 1, 1);
    }

    public static int R(List list) {
        list.getClass();
        return list.size() - 1;
    }

    public static ResolveInfo S(Context context) {
        return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
    }

    public static Object T(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static String U(u9 u9Var) {
        if (u9Var instanceof s9) {
            return "image/*";
        }
        if (u9Var instanceof t9) {
            return "video/*";
        }
        if (u9Var instanceof r9) {
            return null;
        }
        k91.d();
        return null;
    }

    public static void V(String str, String str2) {
        synchronized (n) {
            Log.i(str, w(str2, null));
        }
    }

    public static sl3 W(Object obj) {
        return obj == null ? sl3.Z : new sl3(obj, (byte) 0);
    }

    public static final boolean X(im1 im1Var) {
        t14 t14Var = (t14) im1Var.H().k0(u02.t0);
        if (t14Var != null) {
            return t14Var.d();
        }
        return true;
    }

    public static List Y(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    public static List Z(Object... objArr) {
        objArr.getClass();
        if (objArr.length <= 0) {
            return ge2.X;
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static final void a(th6 th6Var, f13 f13Var, lf1 lf1Var, int i2) {
        f13 f13Var2;
        byte b2;
        Object tg7Var;
        Object peVar;
        fc5 fc5Var;
        ei4 ei4Var;
        ek1 ek1Var;
        wc5 wc5Var;
        th6 th6Var2 = th6Var;
        Object obj = kf1.a;
        th6Var2.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-106998120);
        int i3 = (b33Var.i(f13Var) ? 32 : 16) | i2 | (b33Var.i(th6Var2) ? 4 : 2);
        byte b3 = 0;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            fc5 fc5VarC = th6Var2.c();
            Object objP = b33Var.P();
            if (objP == obj) {
                try {
                    tg7Var = (Boolean) tt3.a.a();
                    tg7Var.getClass();
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                Object obj2 = Boolean.TRUE;
                if (tg7Var instanceof tg7) {
                    tg7Var = obj2;
                }
                objP = (Boolean) tg7Var;
                b33Var.k0(objP);
            }
            boolean zBooleanValue = ((Boolean) objP).booleanValue();
            Boolean boolValueOf = Boolean.valueOf(th6Var2.b() == null);
            Boolean boolValueOf2 = Boolean.valueOf(fc5VarC == null);
            boolean zI = ((i3 & 14) == 4 || b33Var.i(th6Var2)) | b33Var.i(fc5VarC) | ((i3 & 112) == 32);
            Object objP2 = b33Var.P();
            ek1 ek1Var2 = null;
            if (zI || objP2 == obj) {
                fc5Var = fc5VarC;
                peVar = new pe(th6Var2, fc5Var, f13Var, ek1Var2, (byte) 0);
                b33Var.k0(peVar);
            } else {
                peVar = objP2;
                fc5Var = fc5VarC;
            }
            mj7.X(boolValueOf, boolValueOf2, (v13) peVar, b33Var);
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = n62.N(ee.d);
                b33Var.k0(objP3);
            }
            zq5 zq5Var = (zq5) objP3;
            Uri uri = (fc5Var == null || (wc5Var = fc5Var.d) == null) ? null : wc5Var.n;
            boolean zI2 = b33Var.i(uri) | b33Var.i(context);
            Object objP4 = b33Var.P();
            if (zI2 || objP4 == obj) {
                objP4 = new re(uri, context, zq5Var, (ek1) null);
                b33Var.k0(objP4);
            }
            mj7.W(b33Var, (v13) objP4, uri);
            vm vmVarA = w58.a(((ee) zq5Var.getValue()).a, rw.h0(1600, 0, null, 6), "glow", b33Var, 432, 8);
            vm vmVarA2 = w58.a(((ee) zq5Var.getValue()).b, rw.h0(1600, 0, null, 6), "glow2", b33Var, 432, 8);
            vm vmVarA3 = w58.a(((ee) zq5Var.getValue()).c, rw.h0(1600, 0, null, 6), "base", b33Var, 432, 8);
            Object objP5 = b33Var.P();
            if (objP5 == obj) {
                objP5 = wl1.i(0.0f, b33Var);
            }
            a86 a86Var = (a86) objP5;
            ei4 ei4VarG = ((bi4) b33Var.k(mv4.a)).g();
            e86 e86Var = hb6.a;
            boolean z = hb6.a().e;
            Boolean boolValueOf3 = Boolean.valueOf(z);
            boolean zH = b33Var.h(z) | b33Var.i(ei4VarG);
            Object objP6 = b33Var.P();
            if (zH || objP6 == obj) {
                objP6 = new s6(z, (Object) ei4VarG, (Object) a86Var, ek1Var2, (byte) 3);
                ei4Var = ei4VarG;
                a86Var = a86Var;
                ek1Var = null;
                b33Var.k0(objP6);
            } else {
                ek1Var = null;
                ei4Var = ei4VarG;
            }
            mj7.X(ei4Var, boolValueOf3, (v13) objP6, b33Var);
            Object objP7 = b33Var.P();
            if (objP7 == obj) {
                objP7 = n62.N(Boolean.TRUE);
                b33Var.k0(objP7);
            }
            zq5 zq5Var2 = (zq5) objP7;
            Object objP8 = b33Var.P();
            if (objP8 == obj) {
                objP8 = fo0.i(0, b33Var);
            }
            b86 b86Var = (b86) objP8;
            Boolean bool = (Boolean) zq5Var2.getValue();
            bool.getClass();
            Integer numValueOf = Integer.valueOf(b86Var.h());
            Object objP9 = b33Var.P();
            if (objP9 == obj) {
                objP9 = new te(zq5Var2, ek1Var, b3);
                b33Var.k0(objP9);
            }
            mj7.X(bool, numValueOf, (v13) objP9, b33Var);
            il5 il5Var = il5.b;
            mp2 mp2Var = l68.c;
            ll5 ll5VarH = bi1.h(mp2Var, -72057594037927936L, oz.z);
            Object objP10 = b33Var.P();
            if (objP10 == obj) {
                objP10 = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP10;
            Object objP11 = b33Var.P();
            if (objP11 == obj) {
                objP11 = new ke(zq5Var2, b86Var);
                b33Var.k0(objP11);
            }
            ll5 ll5VarY = eh9.Y(ll5VarH, aq5Var, null, false, null, null, (f13) objP11, 28);
            nb0 nb0Var = t.j0;
            b85 b85VarC = de0.c(nb0Var, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarY);
            ff1.l.getClass();
            do3 do3Var = p74.W0;
            b33Var.e0();
            fc5 fc5Var2 = fc5Var;
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            pe0 pe0Var = pe0.a;
            boolean zG = b33Var.g(vmVarA3) | b33Var.g(vmVarA) | b33Var.g(vmVarA2);
            Object objP12 = b33Var.P();
            if (zG || objP12 == obj) {
                objP12 = new kb((Object) vmVarA3, (Object) a86Var, (Object) vmVarA, (Object) vmVarA2, (byte) 1);
                b33Var.k0(objP12);
            }
            l80.a(mp2Var, (h13) objP12, b33Var, 6);
            f13Var2 = f13Var;
            st3.c(mp2Var, null, rw.Y(595408500, new le(zBooleanValue, fc5Var2, zq5Var2, th6Var, b86Var), b33Var), b33Var, 3078, 6);
            f(rr5.j0(pe0Var.a(il5Var, t.l0), 0.0f, 22.0f, 24.0f, 0.0f, 9), b33Var, 0);
            b2 = 6;
            th6Var2 = th6Var;
            mj7.G(((Boolean) zq5Var2.getValue()).booleanValue(), rr5.j0(pe0Var.a(il5Var, nb0Var), 16.0f, 16.0f, 0.0f, 0.0f, 12), qf2.c(rw.h0(250, 0, null, 6), 0.0f, 2), qf2.d(rw.h0(400, 0, null, 6), 0.0f, 2), null, rw.Y(-1452188810, new me(zBooleanValue, f13Var2), b33Var), b33Var, 200064);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            f13Var2 = f13Var;
            b2 = 6;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new i(th6Var2, f13Var2, i2, b2);
        }
    }

    public static List a0(Object obj) {
        return obj != null ? Y(obj) : ge2.X;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(ll5 ll5Var, float f2, long j2, lf1 lf1Var, final int i2, final int i3) {
        ll5 ll5Var2;
        int i4;
        float f3;
        int i5;
        long jD;
        int i6;
        final ll5 ll5Var3;
        final float f4;
        zb7 zb7VarU;
        long j3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1230831219);
        int i7 = i3 & 1;
        if (i7 != 0) {
            i4 = i2 | 6;
            ll5Var2 = ll5Var;
        } else if ((i2 & 6) == 0) {
            ll5Var2 = ll5Var;
            i4 = i2 | (b33Var.g(ll5Var2) ? 4 : 2);
        } else {
            ll5Var2 = ll5Var;
            i4 = i2;
        }
        int i8 = i3 & 2;
        if (i8 == 0) {
            if ((i2 & 48) == 0) {
                f3 = f2;
                i4 |= b33Var.d(f3) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i6 = i4 | 384;
                jD = j2;
            } else {
                jD = j2;
                i6 = i4 | (b33Var.f(jD) ? 256 : 128);
            }
            byte b2 = 1;
            if (b33Var.S(i6 & 1, (i6 & 147) == 146)) {
                b33Var.V();
                ll5Var3 = ll5Var2;
                f4 = f3;
            } else {
                ll5 ll5Var4 = i7 != 0 ? il5.b : ll5Var2;
                float f5 = i8 != 0 ? 40.0f : f3;
                if (i5 != 0) {
                    jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
                }
                up3 up3VarL = k02.l(k02.P("brand", b33Var, 0), 0.0f, 1.0f, rw.J(rw.h0(1300, 0, ec2.c, 2), null, 0L, 6), "bars", b33Var, 29112, 0);
                rb2 rb2Var = i89.a;
                long j4 = ((k76) b33Var.k(rb2Var)).e;
                if (jD != 16) {
                    b33Var.b0(1712805401);
                    b33Var.q(false);
                    j3 = jD;
                } else {
                    b33Var.b0(1712806105);
                    j3 = ((k76) b33Var.k(rb2Var)).h;
                    b33Var.q(false);
                }
                Object objP = b33Var.P();
                zh0 zh0Var = kf1.a;
                if (objP == zh0Var) {
                    objP = new float[3];
                    b33Var.k0(objP);
                }
                float[] fArr = (float[]) objP;
                boolean zF = b33Var.f(j4) | b33Var.f(j3);
                Object objP2 = b33Var.P();
                if (zF || objP2 == zh0Var) {
                    objP2 = new q50(j4, j3);
                    b33Var.k0(objP2);
                }
                q50 q50Var = (q50) objP2;
                ll5 ll5VarM = l68.m(ll5Var4, f5);
                boolean zI = b33Var.i(q50Var) | b33Var.g(up3VarL) | b33Var.i(fArr);
                Object objP3 = b33Var.P();
                if (zI || objP3 == zh0Var) {
                    objP3 = new r40(q50Var, up3VarL, fArr, b2);
                    b33Var.k0(objP3);
                }
                l80.a(ll5VarM, (h13) objP3, b33Var, 0);
                ll5Var3 = ll5Var4;
                f4 = f5;
            }
            final long j5 = jD;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new v13() { // from class: te0
                    @Override // defpackage.v13
                    public final Object l(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        r55.b(ll5Var3, f4, j5, (lf1) obj, o42.t0(i2 | 1), i3);
                        return dj9.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 48;
        f3 = f2;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        byte b22 = 1;
        if (b33Var.S(i6 & 1, (i6 & 147) == 146)) {
        }
        final long j52 = jD;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static ArrayList b0(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new ct(objArr, true));
    }

    public static final void c(ll5 ll5Var, lf1 lf1Var, int i2) {
        long j2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1904190000);
        int i3 = i2 | 6;
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            boolean z = ((k76) b33Var.k(i89.a)).n;
            boolean zH = b33Var.h(z);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zH || objP == zh0Var) {
                if (z) {
                    List list = s50.a;
                    j2 = -4294967296L;
                } else {
                    List list2 = s50.a;
                    j2 = -64710545671979008L;
                }
                objP = new q50(j2, j2);
                b33Var.k0(objP);
            }
            q50 q50Var = (q50) objP;
            ll5Var = il5.b;
            ll5 ll5VarM = l68.m(ll5Var, 72.0f);
            boolean zI = b33Var.i(q50Var);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new s40(q50Var, b2);
                b33Var.k0(objP2);
            }
            l80.a(ll5VarM, (h13) objP2, b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z(ll5Var, i2, (byte) 3);
        }
    }

    public static tk4 c0(tk4 tk4Var) {
        tk4Var.getClass();
        if (tk4Var.isDone()) {
            return tk4Var;
        }
        qj0 qj0Var = new qj0();
        qj0Var.c = new zf7();
        tj0 tj0Var = new tj0(qj0Var);
        qj0Var.b = tj0Var;
        qj0Var.a = wl1.class;
        try {
            e0(false, tk4Var, qj0Var, a32.a());
            qj0Var.a = "nonCancellationPropagating[" + tk4Var + "]";
        } catch (Exception e2) {
            tj0Var.b(e2);
        }
        return tj0Var;
    }

    public static final void d(String str, boolean z, ll5 ll5Var, f13 f13Var, lf1 lf1Var, int i2) {
        String str2;
        int i3;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1320959286);
        if ((i2 & 6) == 0) {
            str2 = str;
            i3 = i2 | (b33Var2.g(str2) ? 4 : 2);
        } else {
            str2 = str;
            i3 = i2;
        }
        int i4 = i3 | (b33Var2.h(z) ? 32 : 16) | (b33Var2.g(ll5Var) ? 256 : 128) | (b33Var2.i(f13Var) ? 2048 : 1024);
        if (b33Var2.S(i4 & 1, (i4 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            ll5 ll5VarZ = eh9.Z(bi1.h(rr5.B(l68.h(ll5Var, 36.0f), hk7.b(10.0f)), z ? k76Var.e : p81.c(k76Var.e, 0.08f), oz.z), false, null, null, f13Var, 15);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarZ);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, b85VarC);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            z69.b(str2, null, z ? k76Var.a : k76Var.e, 0L, null, 0L, new k39(3), 0L, 0, false, 1, 0, b89.a(((dh9) b33Var2.k(i89.b)).l, 0L, hk8.h(13), null, null, null, null, 0L, null, 0, 0L, null, 0, 16777213), b33Var2, i4 & 14, 24576, 113658);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t01(str, z, ll5Var, f13Var, i2);
        }
    }

    public static final List d0(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : Y(list.get(0)) : ge2.X;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(rb8 rb8Var, c21 c21Var, z01 z01Var, f13 f13Var, lf1 lf1Var, int i2) {
        f17 f17Var;
        boolean z;
        boolean z2;
        jk4 jk4VarI;
        Object objP;
        boolean z3;
        boolean zG;
        Object u01Var;
        b86 b86Var;
        zq5 zq5Var;
        zq5 zq5Var2;
        jk4 jk4Var;
        long j2 = z01Var.a;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(772266865);
        int i3 = i2 | (b33Var.i(rb8Var) ? 4 : 2) | (b33Var.i(c21Var) ? 32 : 16) | (b33Var.i(z01Var) ? 256 : 128) | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            Context context = (Context) b33Var.k(ch.b);
            z11 z11Var = c21Var.b;
            mp5 mp5VarC = c21Var.c(z01Var);
            py0 py0Var = mp5VarC != null ? mp5VarC.b : null;
            y44 y44VarB = c21Var.a.b(j2);
            y44 y44VarA = y44VarB != null ? y44VarB.a(c21Var.h) : null;
            boolean zG2 = b33Var.g(z01Var);
            Object objP2 = b33Var.P();
            Object obj = kf1.a;
            if (zG2 || objP2 == obj) {
                objP2 = fo0.i(py0Var != null ? py0Var.a : y44VarA != null ? y44VarA.a : 0, b33Var);
            }
            b86 b86Var2 = (b86) objP2;
            boolean zG3 = b33Var.g(z01Var);
            Object objP3 = b33Var.P();
            if (zG3 || objP3 == obj) {
                if (py0Var == null || (f17Var = py0Var.b) == null) {
                    f17Var = f17.h0;
                }
                objP3 = n62.N(f17Var);
                b33Var.k0(objP3);
            }
            zq5 zq5Var3 = (zq5) objP3;
            boolean zG4 = b33Var.g(z01Var);
            Object objP4 = b33Var.P();
            if (zG4 || objP4 == obj) {
                objP4 = n62.N(Boolean.valueOf(z01Var.c == null));
                b33Var.k0(objP4);
            }
            zq5 zq5Var4 = (zq5) objP4;
            List<pz0> list = z11Var.d;
            long j3 = (j2 + z01Var.b) / 2;
            list.getClass();
            if (list.isEmpty()) {
                z = false;
                k76 k76Var = (k76) b33Var.k(i89.a);
                z2 = z;
                long jV = s55.v(k76Var.e, b33Var, 0);
                b33Var.b0(-880863893);
                jk4VarI = I();
                String strI = un9.i(R.string.chord_cancel, b33Var);
                objP = b33Var.P();
                if (objP == obj) {
                    objP = new gs0((byte) 15);
                    b33Var.k0(objP);
                }
                jk4VarI.add(new f22(strI, false, false, false, false, (f13) objP, 62));
                if (z2) {
                    z3 = false;
                    b33Var.b0(-603708254);
                } else {
                    b33Var.b0(-158025853);
                    String strI2 = un9.i(R.string.chord_edit_auto, b33Var);
                    boolean zI = b33Var.i(context) | ((i3 & 14) == 4 || b33Var.i(rb8Var)) | b33Var.i(z01Var);
                    Object objP5 = b33Var.P();
                    if (zI || objP5 == obj) {
                        objP5 = new eb((Object) context, (Object) rb8Var, (Object) z01Var, (byte) 10);
                        b33Var.k0(objP5);
                    }
                    jk4VarI.add(new f22(strI2, false, false, false, false, (f13) objP5, 62));
                    z3 = false;
                }
                b33Var.q(z3);
                String strI3 = un9.i(R.string.chord_save, b33Var);
                zG = ((i3 & 112) != 32 || b33Var.i(c21Var)) | b33Var.g(zq5Var4) | b33Var.g(b86Var2) | b33Var.g(zq5Var3) | b33Var.i(context) | ((i3 & 14) != 4 || b33Var.i(rb8Var)) | b33Var.i(z01Var);
                Object objP6 = b33Var.P();
                if (!zG || objP6 == obj) {
                    b86Var = b86Var2;
                    zq5Var = zq5Var3;
                    zq5Var2 = zq5Var4;
                    jk4Var = jk4VarI;
                    u01Var = new u01(c21Var, context, rb8Var, z01Var, zq5Var2, b86Var, zq5Var);
                    b33Var.k0(u01Var);
                } else {
                    u01Var = objP6;
                    b86Var = b86Var2;
                    zq5Var = zq5Var3;
                    zq5Var2 = zq5Var4;
                    jk4Var = jk4VarI;
                }
                jk4Var.add(new f22(strI3, true, false, false, false, (f13) u01Var, 60));
                jk4 jk4VarA = A(jk4Var);
                b33Var.q(false);
                w02.c(un9.i(R.string.chord_edit_title, b33Var), null, jk4VarA, f13Var, null, false, rw.Y(1281443313, new v01(y44VarA, k76Var, jV, b86Var, zq5Var, zq5Var2), b33Var), b33Var, (i3 & 7168) | 12582912, 114);
            } else {
                for (pz0 pz0Var : list) {
                    long j4 = j3;
                    if (j4 >= pz0Var.a && j4 < pz0Var.b) {
                        z = true;
                        break;
                    }
                    j3 = j4;
                }
                z = false;
                k76 k76Var2 = (k76) b33Var.k(i89.a);
                z2 = z;
                long jV2 = s55.v(k76Var2.e, b33Var, 0);
                b33Var.b0(-880863893);
                jk4VarI = I();
                String strI4 = un9.i(R.string.chord_cancel, b33Var);
                objP = b33Var.P();
                if (objP == obj) {
                }
                jk4VarI.add(new f22(strI4, false, false, false, false, (f13) objP, 62));
                if (z2) {
                }
                b33Var.q(z3);
                String strI32 = un9.i(R.string.chord_save, b33Var);
                if ((i3 & 112) != 32) {
                    if ((i3 & 14) != 4) {
                        zG = ((i3 & 112) != 32 || b33Var.i(c21Var)) | b33Var.g(zq5Var4) | b33Var.g(b86Var2) | b33Var.g(zq5Var3) | b33Var.i(context) | ((i3 & 14) != 4 || b33Var.i(rb8Var)) | b33Var.i(z01Var);
                        Object objP62 = b33Var.P();
                        if (zG) {
                            b86Var = b86Var2;
                            zq5Var = zq5Var3;
                            zq5Var2 = zq5Var4;
                            jk4Var = jk4VarI;
                            u01Var = new u01(c21Var, context, rb8Var, z01Var, zq5Var2, b86Var, zq5Var);
                            b33Var.k0(u01Var);
                            jk4Var.add(new f22(strI32, true, false, false, false, (f13) u01Var, 60));
                            jk4 jk4VarA2 = A(jk4Var);
                            b33Var.q(false);
                            w02.c(un9.i(R.string.chord_edit_title, b33Var), null, jk4VarA2, f13Var, null, false, rw.Y(1281443313, new v01(y44VarA, k76Var2, jV2, b86Var, zq5Var, zq5Var2), b33Var), b33Var, (i3 & 7168) | 12582912, 114);
                        }
                    }
                }
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 4, i2, rb8Var, c21Var, z01Var, f13Var);
        }
    }

    public static void e0(boolean z, tk4 tk4Var, qj0 qj0Var, a32 a32Var) {
        tk4Var.getClass();
        qj0Var.getClass();
        a32Var.getClass();
        tk4Var.a(new n23(tk4Var, new or1((Object) qj0Var, (byte) 16), (byte) 0), a32Var);
        if (z) {
            og ogVar = new og(tk4Var, (byte) 1);
            a32 a32VarA = a32.a();
            zf7 zf7Var = qj0Var.c;
            if (zf7Var != null) {
                zf7Var.a(ogVar, a32VarA);
            }
        }
    }

    public static final void f(ll5 ll5Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1517370474);
        int i3 = i2 | (b33Var2.g(ll5Var) ? 4 : 2);
        byte b2 = 1;
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Long.valueOf(System.currentTimeMillis()));
                b33Var2.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = new te(zq5Var, null, b2);
                b33Var2.k0(objP2);
            }
            mj7.W(b33Var2, (v13) objP2, dj9.a);
            b33Var = b33Var2;
            z69.b(DateFormat.format(DateFormat.is24HourFormat(context) ? "HH:mm" : "h:mm", ((Number) zq5Var.getValue()).longValue()).toString(), ll5Var, p81.c(-4294967296L, 0.78f), hk8.h(18), ax2.j0, 0L, null, 0L, 0, false, 0, 0, null, b33Var, ((i3 << 3) & 112) | 1597824, 0, 262056);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z(ll5Var, i2, (byte) 1);
        }
    }

    public static final void f0(int i2, int i3) {
        if (i3 < 0) {
            qi0.n(u06.l("fromIndex (0) is greater than toIndex (", i3, ")."));
        } else {
            if (i3 <= i2) {
                return;
            }
            ju1.m(wl1.l("toIndex (", i3, ") is greater than size (", i2, ")."));
        }
    }

    public static final void g(ll5 ll5Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(298321000);
        int i3 = i2 | 6;
        byte b2 = 2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            il5 il5Var = il5.b;
            ll5 ll5VarH = bi1.h(rr5.B(l68.m(il5Var, 56.0f), hk7.b(16.0f)), ((k76) b33Var.k(i89.a)).b, oz.z);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            b(null, 36.0f, 0L, b33Var, 48, 5);
            b33Var.q(true);
            ll5Var = il5Var;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new z(ll5Var, i2, b2);
        }
    }

    public static final void g0(zl1 zl1Var, Object obj) {
        if (obj == r) {
            return;
        }
        if (!(obj instanceof u89)) {
            Object objE = zl1Var.E(t, null);
            objE.getClass();
            ((p89) objE).a(obj);
            return;
        }
        u89 u89Var = (u89) obj;
        p89[] p89VarArr = u89Var.c;
        int length = p89VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = length - 1;
            p89 p89Var = p89VarArr[length];
            p89Var.getClass();
            p89Var.a(u89Var.b[length]);
            if (i2 < 0) {
                return;
            } else {
                length = i2;
            }
        }
    }

    public static final ck1 h(zl1 zl1Var) {
        if (zl1Var.k0(u02.t0) == null) {
            zl1Var = zl1Var.f0(new v14(null));
        }
        return new ck1(zl1Var);
    }

    public static ll5 h0(s59 s59Var, q26 q26Var, boolean z, boolean z2, aq5 aq5Var) {
        return new pq7(s59Var, q26Var, z, z2, aq5Var);
    }

    public static final void i(final hl3 hl3Var, final String str, final float f2, final float f3, final boolean z, final boolean z2, final f13 f13Var, lf1 lf1Var, final int i2) {
        int i3;
        b33 b33Var;
        float f4;
        ll5 ll5VarJ;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1906260435);
        if ((i2 & 6) == 0) {
            i3 = (b33Var2.g(hl3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var2.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var2.d(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var2.d(f3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var2.h(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= b33Var2.h(z2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= b33Var2.i(f13Var) ? 1048576 : 524288;
        }
        int i4 = i3;
        if (b33Var2.S(i4 & 1, (599187 & i4) != 599186)) {
            il5 il5Var = il5.b;
            ll5 ll5VarM = l68.m(il5Var, f2);
            fk7 fk7Var = hk7.a;
            ll5 ll5VarB = rr5.B(ll5VarM, fk7Var);
            if (z) {
                f4 = 1.0f;
                ll5VarJ = bi1.j(bi1.h(il5Var, p81.c(-4294967296L, 0.14f), oz.z), 1.0f, p81.c(-4294967296L, 0.24f), fk7Var);
            } else {
                f4 = 1.0f;
                ll5VarJ = bi1.j(il5Var, 1.5f, p81.c(-4294967296L, 0.38f), fk7Var);
            }
            ll5 ll5VarZ = eh9.Z(mj7.k0(ll5VarB.c(ll5VarJ), z2 ? f4 : 0.4f), z2, null, null, f13Var, 14);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarZ);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, b85VarC);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB2);
            b33Var = b33Var2;
            fi3.a(hl3Var, str, l68.m(il5Var, f3), -4294967296L, b33Var, (i4 & 14) | 3072 | (i4 & 112), 0);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: ne
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    r55.i(hl3Var, str, f2, f3, z, z2, f13Var, (lf1) obj, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object i0(er7 er7Var, long j2, fk1 fk1Var) {
        rq7 rq7Var;
        xc7 xc7Var;
        er7 er7Var2;
        if (fk1Var instanceof rq7) {
            rq7Var = (rq7) fk1Var;
            int i2 = rq7Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rq7Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                rq7Var = new rq7(fk1Var);
            }
        }
        Object obj = rq7Var.j0;
        int i3 = rq7Var.k0;
        if (i3 == 0) {
            x32.R(obj);
            xc7Var = new xc7();
            sz0 sz0Var = new sz0(er7Var, j2, xc7Var, (ek1) null);
            rq7Var.h0 = er7Var;
            rq7Var.i0 = xc7Var;
            rq7Var.k0 = 1;
            Object objG = er7Var.g(fr5.X, sz0Var, rq7Var);
            jm1 jm1Var = jm1.X;
            if (objG == jm1Var) {
                return jm1Var;
            }
            er7Var2 = er7Var;
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xc7 xc7Var2 = rq7Var.i0;
            er7 er7Var3 = rq7Var.h0;
            x32.R(obj);
            xc7Var = xc7Var2;
            er7Var2 = er7Var3;
        }
        return new dy5(er7Var2.i(xc7Var.X));
    }

    public static final void j(String str, ll5 ll5Var, lf1 lf1Var, int i2) {
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1288494795);
        int i3 = (b33Var.g(str) ? 4 : 2) | i2 | 48;
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            int i4 = i3 & 126;
            il5 il5Var = il5.b;
            gf8.e(str, il5Var, b33Var, i4, 0);
            ll5Var = il5Var;
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wc0(str, ll5Var, i2, b2);
        }
    }

    public static final Object j0(zl1 zl1Var) {
        Object objE = zl1Var.E(s, 0);
        objE.getClass();
        return objE;
    }

    public static final void k(String str, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(974045344);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.j0(il5.b, 0.0f, 4.0f, 0.0f, 2.0f, 5), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).j, b33Var, (i3 & 14) | 48, 0, 131064);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 0, i2, str);
        }
    }

    public static void k0() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static final void l(int i2, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1760521256);
        if (b33Var.S(i2 & 1, i2 != 0)) {
            gf8.v(3, 6, b33Var, null);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new n(i2, (byte) 28);
        }
    }

    public static void l0() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x079b  */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(zf2 zf2Var, final String str, ny3 ny3Var, h13 h13Var, f13 f13Var, z46 z46Var, String str2, wp7 wp7Var, lf1 lf1Var, int i2) {
        h13 h13Var2;
        b33 b33Var;
        String str3;
        zq5 zq5Var;
        int i3;
        Object obj;
        zq5 zq5Var2;
        b66 b66Var;
        int i4;
        boolean z;
        Object obj2;
        List list;
        final boolean z2;
        wp7 wp7Var2;
        boolean z3;
        int i5;
        ny3 ny3Var2;
        boolean z4;
        boolean zG;
        Object obj3;
        b33 b33Var2;
        final r98 r98Var;
        zq5 zq5Var3;
        String str4;
        boolean z5;
        zh0 zh0Var;
        zq5 zq5Var4;
        b66 b66Var2;
        mu7 mu7Var;
        pk6 pk6Var;
        b66 b66Var3;
        r98 r98Var2;
        List list2;
        wb4 wb4Var;
        uj8 uj8Var;
        boolean z6;
        b33 b33Var3;
        ?? r1;
        zh0 zh0Var2;
        mu7 mu7Var2;
        zq5 zq5Var5;
        zq5 zq5Var6;
        b33 b33Var4;
        Object objP;
        boolean z7;
        Object objP2;
        boolean zI;
        Object objP3;
        boolean zI2;
        Object objP4;
        th6 th6Var;
        th6 th6Var2;
        fc5 fc5VarC;
        ny3Var.getClass();
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var5 = (b33) lf1Var;
        b33Var5.c0(-1875245068);
        int i6 = (i2 & 6) == 0 ? ((i2 & 8) == 0 ? b33Var5.g(zf2Var) : b33Var5.i(zf2Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i6 |= b33Var5.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i6 |= (i2 & 512) == 0 ? b33Var5.g(ny3Var) : b33Var5.i(ny3Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            h13Var2 = h13Var;
            i6 |= b33Var5.i(h13Var2) ? 2048 : 1024;
        } else {
            h13Var2 = h13Var;
        }
        if ((i2 & 24576) == 0) {
            i6 |= b33Var5.i(f13Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i6 |= b33Var5.g(z46Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i6 |= b33Var5.g(str2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i6 |= (i2 & 16777216) == 0 ? b33Var5.g(wp7Var) : b33Var5.i(wp7Var) ? 8388608 : 4194304;
        }
        if (b33Var5.S(i6 & 1, (4793491 & i6) != 4793490)) {
            final Context context = (Context) b33Var5.k(ch.b);
            bq bqVarD = y76.D(context);
            int i7 = i6 & 112;
            boolean zI3 = b33Var5.i(bqVarD) | (i7 == 32);
            Object objP5 = b33Var5.P();
            zh0 zh0Var3 = kf1.a;
            byte b2 = 6;
            if (zI3 || objP5 == zh0Var3) {
                objP5 = new hc(bqVarD, str, b2);
                b33Var5.k0(objP5);
            }
            final m06 m06Var = (m06) zf2Var.a((h13) objP5, "pages.online");
            final bj1 bj1VarU = yd5.u(bqVarD.e, b33Var5);
            int i8 = i6 >> 3;
            int i9 = i6;
            b66 b66VarU = a66.u(wp7Var, ny3Var, h13Var2, b33Var5, 8 | ((i6 >> 21) & 14) | (i8 & 112) | (i8 & 896), 0);
            zq5 zq5VarN = m52.n(m06Var.h, b33Var5);
            zq5 zq5VarN2 = m52.n(m06Var.i, b33Var5);
            wb4 wb4VarA = yb4.a(0, 3, b33Var5);
            Object objP6 = b33Var5.P();
            if (objP6 == zh0Var3) {
                objP6 = n62.N(Boolean.FALSE);
                b33Var5.k0(objP6);
            }
            zq5 zq5Var7 = (zq5) objP6;
            Object objP7 = b33Var5.P();
            if (objP7 == zh0Var3) {
                objP7 = n62.N("");
                b33Var5.k0(objP7);
            }
            zq5 zq5Var8 = (zq5) objP7;
            final zq5 zq5Var9 = zq5Var7;
            Object objP8 = b33Var5.P();
            if (objP8 == zh0Var3) {
                objP8 = new mu7();
                b33Var5.k0(objP8);
            }
            final mu7 mu7Var3 = (mu7) objP8;
            if (wp7Var == null || (th6Var2 = wp7Var.b) == null || (fc5VarC = th6Var2.c()) == null || (str3 = fc5VarC.a) == null) {
                str3 = str2;
            }
            boolean z8 = (wp7Var == null || (th6Var = wp7Var.b) == null || !th6Var.e()) ? false : true;
            r98 r98Var3 = m06Var.e;
            boolean zE = b33Var5.e(r98Var3.size()) | b33Var5.g(bj1VarU);
            Object objP9 = b33Var5.P();
            if (zE || objP9 == zh0Var3) {
                ps3 ps3VarQ = Q(r98Var3);
                ArrayList arrayList = new ArrayList();
                Iterator it = ps3VarQ.iterator();
                zq5Var = zq5VarN2;
                while (true) {
                    os3 os3Var = (os3) it;
                    if (!os3Var.Z) {
                        break;
                    }
                    Object next = os3Var.next();
                    int iIntValue = ((Number) next).intValue();
                    int i10 = i9;
                    if (!bj1VarU.b || !((oc9) r98Var3.get(iIntValue)).h) {
                        arrayList.add(next);
                    }
                    i9 = i10;
                }
                i3 = i9;
                b33Var5.k0(arrayList);
                obj = arrayList;
            } else {
                zq5Var = zq5VarN2;
                i3 = i9;
                obj = objP9;
            }
            List list3 = (List) obj;
            String str5 = (String) zq5Var8.getValue();
            str5.getClass();
            b33Var5.b0(-1446700160);
            String string = rp8.D0(str5).toString();
            if (string.length() == 0) {
                b33Var5.q(false);
                zq5Var2 = zq5VarN;
                b66Var = b66VarU;
                i4 = i7;
                list = null;
            } else {
                boolean zG2 = b33Var5.g(r98Var3) | b33Var5.g(string);
                Object objP10 = b33Var5.P();
                if (zG2 || objP10 == zh0Var3) {
                    String strQ = a66.q(string);
                    ps3 ps3VarQ2 = Q(r98Var3);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = ps3VarQ2.iterator();
                    while (true) {
                        os3 os3Var2 = (os3) it2;
                        zq5Var2 = zq5VarN;
                        if (!os3Var2.Z) {
                            break;
                        }
                        Object next2 = os3Var2.next();
                        int iIntValue2 = ((Number) next2).intValue();
                        int i11 = i7;
                        b66 b66Var4 = b66VarU;
                        if (rp8.R(a66.q(((oc9) r98Var3.get(iIntValue2)).b), strQ, false) || rp8.R(a66.q(((oc9) r98Var3.get(iIntValue2)).c()), strQ, false)) {
                            arrayList2.add(next2);
                        }
                        zq5VarN = zq5Var2;
                        i7 = i11;
                        b66VarU = b66Var4;
                    }
                    b66Var = b66VarU;
                    i4 = i7;
                    z = false;
                    b33Var5.k0(arrayList2);
                    obj2 = arrayList2;
                } else {
                    zq5Var2 = zq5VarN;
                    b66Var = b66VarU;
                    i4 = i7;
                    z = false;
                    obj2 = objP10;
                }
                list = (List) obj2;
                b33Var5.q(z);
            }
            boolean zG3 = b33Var5.g(list3) | b33Var5.g(list);
            Object objP11 = b33Var5.P();
            if (zG3 || objP11 == zh0Var3) {
                if (list != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : list3) {
                        if (list.contains(Integer.valueOf(((Number) obj4).intValue()))) {
                            arrayList3.add(obj4);
                        }
                    }
                    list3 = arrayList3;
                }
                b33Var5.k0(list3);
                objP11 = list3;
            }
            final List list4 = (List) objP11;
            boolean zG4 = b33Var5.g(list4) | b33Var5.g(bj1VarU);
            Object objP12 = b33Var5.P();
            Object obj5 = objP12;
            if (zG4 || objP12 == zh0Var3) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj6 : list4) {
                    int iIntValue3 = ((Number) obj6).intValue();
                    if (!bj1VarU.a || !((oc9) r98Var3.get(iIntValue3)).g) {
                        arrayList4.add(obj6);
                    }
                }
                b33Var5.k0(arrayList4);
                obj5 = arrayList4;
            }
            List list5 = (List) obj5;
            boolean zE2 = b33Var5.e(r98Var3.size()) | b33Var5.g(list5);
            Object objP13 = b33Var5.P();
            Object obj7 = objP13;
            if (zE2 || objP13 == zh0Var3) {
                ArrayList arrayList5 = new ArrayList(j81.r0(list5, 10));
                Iterator it3 = list5.iterator();
                while (it3.hasNext()) {
                    arrayList5.add((oc9) r98Var3.get(((Number) it3.next()).intValue()));
                }
                b33Var5.k0(arrayList5);
                obj7 = arrayList5;
            }
            final List list6 = (List) obj7;
            final pk6 pk6Var2 = (pk6) m06Var.d.getValue();
            Throwable th = (Throwable) m06Var.f.getValue();
            mp2 mp2Var = l68.c;
            final List list7 = list;
            ll5 ll5VarH = bi1.h(mp2Var, ((k76) b33Var5.k(i89.a)).a, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var5.U);
            sb6 sb6VarM = b33Var5.m();
            ll5 ll5VarB = bi1.B(b33Var5, ll5VarH);
            ff1.l.getClass();
            b33Var5.e0();
            boolean z9 = b33Var5.T;
            do3 do3Var = p74.W0;
            if (z9) {
                b33Var5.l(do3Var);
            } else {
                b33Var5.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var5, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var5, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var5, ne1Var3, numValueOf);
            nl8.y(b33Var5);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var5, ne1Var4, ll5VarB);
            if (pk6Var2 == null && th != null) {
                b33Var5.b0(842559774);
                b85 b85VarC2 = de0.c(t.n0, false);
                int iHashCode2 = Long.hashCode(b33Var5.U);
                sb6 sb6VarM2 = b33Var5.m();
                ll5 ll5VarB2 = bi1.B(b33Var5, mp2Var);
                b33Var5.e0();
                if (b33Var5.T) {
                    b33Var5.l(do3Var);
                } else {
                    b33Var5.n0();
                }
                nl8.B(b33Var5, ne1Var, b85VarC2);
                nl8.B(b33Var5, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var5, ne1Var3, b33Var5);
                nl8.B(b33Var5, ne1Var4, ll5VarB2);
                boolean zI4 = b33Var5.i(m06Var);
                Object objP14 = b33Var5.P();
                if (zI4 || objP14 == zh0Var3) {
                    objP14 = new de(0, m06Var, m06.class, "load", "load()V", 0, (byte) 15);
                    b33Var5.k0(objP14);
                }
                p(th, (f13) ((h23) objP14), null, b33Var5, 0);
                b33Var5.q(true);
                b33Var5.q(false);
                str4 = null;
                pk6Var = pk6Var2;
                z6 = false;
            } else if (pk6Var2 == null) {
                b33Var5.b0(842563858);
                ll5 ll5VarJ0 = rr5.j0(il5.b, 0.0f, 96.0f, 0.0f, 0.0f, 13);
                ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var5, 0);
                int iHashCode3 = Long.hashCode(b33Var5.U);
                sb6 sb6VarM3 = b33Var5.m();
                ll5 ll5VarB3 = bi1.B(b33Var5, ll5VarJ0);
                b33Var5.e0();
                if (b33Var5.T) {
                    b33Var5.l(do3Var);
                } else {
                    b33Var5.n0();
                }
                nl8.B(b33Var5, ne1Var, ka1VarA);
                nl8.B(b33Var5, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var5, ne1Var3, b33Var5);
                nl8.B(b33Var5, ne1Var4, ll5VarB3);
                s(8, 6, 0, b33Var5);
                b33Var5.q(true);
                b33Var5.q(false);
                str4 = null;
                pk6Var = pk6Var2;
                z6 = false;
            } else {
                b33Var5.b0(349857484);
                if (str3 == null || r98Var3.isEmpty()) {
                    z2 = false;
                    boolean zI5 = b33Var5.i(pk6Var2) | b33Var5.g(r98Var3) | b33Var5.i(context);
                    if ((i3 & 29360128) == 8388608) {
                        if ((i3 & 16777216) != 0) {
                            wp7Var2 = wp7Var;
                            if (b33Var5.i(wp7Var2)) {
                            }
                            boolean zH = zI5 | z3 | b33Var5.h(z2) | b33Var5.h(z8);
                            final b66 b66Var5 = b66Var;
                            boolean zI6 = (i4 != 32) | zH | b33Var5.i(b66Var5) | b33Var5.i(list6) | b33Var5.g(zq5Var2) | b33Var5.i(m06Var) | b33Var5.i(list4) | b33Var5.i(list7) | b33Var5.i(bj1VarU);
                            i5 = i3;
                            if ((i5 & 896) == 256) {
                                if ((i5 & 512) != 0) {
                                    ny3Var2 = ny3Var;
                                    if (b33Var5.i(ny3Var2)) {
                                    }
                                    i3 = i5;
                                    zG = zI6 | z4 | b33Var5.g(str3) | b33Var5.g(zq5Var);
                                    Object objP15 = b33Var5.P();
                                    if (!zG || objP15 == zh0Var3) {
                                        b33Var2 = b33Var5;
                                        final String str6 = str3;
                                        final boolean z10 = z8;
                                        r98Var = r98Var3;
                                        final zq5 zq5Var10 = zq5Var;
                                        zq5Var3 = zq5Var8;
                                        str4 = null;
                                        final ny3 ny3Var3 = ny3Var2;
                                        z5 = false;
                                        final wp7 wp7Var3 = wp7Var2;
                                        zh0Var = zh0Var3;
                                        final zq5 zq5Var11 = zq5Var2;
                                        obj3 = new h13() { // from class: o06
                                            @Override // defpackage.h13
                                            public final Object b(Object obj8) {
                                                boolean z11;
                                                b66 b66Var6;
                                                List list8;
                                                lb4 lb4Var = (lb4) obj8;
                                                lb4Var.getClass();
                                                boolean zBooleanValue = ((Boolean) zq5Var9.getValue()).booleanValue();
                                                byte b3 = 2;
                                                m06 m06Var2 = m06Var;
                                                r98 r98Var4 = r98Var;
                                                b66 b66Var7 = b66Var5;
                                                List list9 = list6;
                                                if (zBooleanValue) {
                                                    z11 = true;
                                                    b66Var6 = b66Var7;
                                                    list8 = list9;
                                                } else {
                                                    z11 = true;
                                                    b66Var6 = b66Var7;
                                                    list8 = list9;
                                                    lb4.b0(lb4Var, "header", new ce1(-1211228757, true, new n06(pk6Var2, r98Var4, context, wp7Var3, z2, z10, b66Var7, list9, str, m06Var2, zq5Var11, (byte) 1)), 2);
                                                }
                                                List list10 = list4;
                                                if (list10.isEmpty()) {
                                                    lb4.b0(lb4Var, "empty", new ce1(1178534882, z11, new ew(list7, b3)), 2);
                                                }
                                                lb4Var.c0(list10.size(), new yf4(new gk5(r98Var4, (byte) 3), list10, (byte) 19), new vv4(list10, (byte) 5), new ce1(2039820996, z11, new n45(list10, r98Var4, bj1VarU, ny3Var3, str6, b66Var6, list8, list10, mu7Var3, zq5Var10, (byte) 1)));
                                                if (((Boolean) m06Var2.g.getValue()).booleanValue()) {
                                                    lb4.b0(lb4Var, "more", sd0.f, 2);
                                                }
                                                return dj9.a;
                                            }
                                        };
                                        zq5Var4 = zq5Var9;
                                        b66Var2 = b66Var5;
                                        mu7Var = mu7Var3;
                                        b33Var2.k0(obj3);
                                    } else {
                                        obj3 = objP15;
                                        b33Var2 = b33Var5;
                                        r98Var = r98Var3;
                                        zh0Var = zh0Var3;
                                        zq5Var4 = zq5Var9;
                                        zq5Var3 = zq5Var8;
                                        mu7Var = mu7Var3;
                                        z5 = false;
                                        str4 = null;
                                        b66Var2 = b66Var5;
                                    }
                                    pk6Var = pk6Var2;
                                    b66Var3 = b66Var2;
                                    zq5Var9 = zq5Var4;
                                    r98Var2 = r98Var;
                                    b33 b33Var6 = b33Var2;
                                    list2 = list4;
                                    wb4Var = wb4VarA;
                                    e32.b(null, wb4Var, z46Var, false, null, null, null, false, null, (h13) obj3, b33Var6, (i3 >> 9) & 896, 505);
                                    b33 b33Var7 = b33Var6;
                                    b33Var7.q(z5);
                                    r1 = z5;
                                    b33Var3 = b33Var7;
                                    if (mu7Var.a()) {
                                        b33Var3.b0(842679324);
                                        int size = mu7Var.b().size();
                                        if (list2 == null || !list2.isEmpty()) {
                                            Iterator it4 = list2.iterator();
                                            while (it4.hasNext()) {
                                                if (!mu7Var.b().contains(Integer.valueOf(((Number) it4.next()).intValue()))) {
                                                    z7 = r1;
                                                    break;
                                                }
                                            }
                                            z7 = true;
                                            objP2 = b33Var3.P();
                                            zh0Var2 = zh0Var;
                                            if (objP2 != zh0Var2) {
                                                mu7 mu7Var4 = mu7Var;
                                                objP2 = new de(0, mu7Var4, mu7.class, "clear", "clear()V", 0, (byte) 16);
                                                mu7Var2 = mu7Var4;
                                                b33Var3.k0(objP2);
                                            } else {
                                                mu7Var2 = mu7Var;
                                            }
                                            f13 f13Var2 = (f13) ((h23) objP2);
                                            zI = b33Var3.i(list2);
                                            objP3 = b33Var3.P();
                                            if (!zI || objP3 == zh0Var2) {
                                                objP3 = new ic(mu7Var2, list2, (byte) 1);
                                                b33Var3.k0(objP3);
                                            }
                                            h13 h13Var3 = (h13) objP3;
                                            zI2 = b33Var3.i(list2) | b33Var3.g(r98Var2);
                                            objP4 = b33Var3.P();
                                            if (!zI2 || objP4 == zh0Var2) {
                                                objP4 = new wz3(list2, mu7Var2, r98Var2, (byte) 25);
                                                b33Var3.k0(objP4);
                                            }
                                            lf1 lf1Var2 = b33Var3;
                                            a66.n(size, z7, f13Var2, h13Var3, b66Var3, null, null, (f13) objP4, lf1Var2, 32768, 224);
                                            b33 b33Var8 = lf1Var2;
                                            b33Var8.q(r1);
                                            zq5Var5 = zq5Var9;
                                            zq5Var6 = zq5Var3;
                                            b33Var4 = b33Var8;
                                        } else {
                                            z7 = true;
                                            objP2 = b33Var3.P();
                                            zh0Var2 = zh0Var;
                                            if (objP2 != zh0Var2) {
                                            }
                                            f13 f13Var22 = (f13) ((h23) objP2);
                                            zI = b33Var3.i(list2);
                                            objP3 = b33Var3.P();
                                            if (!zI) {
                                                objP3 = new ic(mu7Var2, list2, (byte) 1);
                                                b33Var3.k0(objP3);
                                                h13 h13Var32 = (h13) objP3;
                                                zI2 = b33Var3.i(list2) | b33Var3.g(r98Var2);
                                                objP4 = b33Var3.P();
                                                if (!zI2) {
                                                    objP4 = new wz3(list2, mu7Var2, r98Var2, (byte) 25);
                                                    b33Var3.k0(objP4);
                                                    lf1 lf1Var22 = b33Var3;
                                                    a66.n(size, z7, f13Var22, h13Var32, b66Var3, null, null, (f13) objP4, lf1Var22, 32768, 224);
                                                    b33 b33Var82 = lf1Var22;
                                                    b33Var82.q(r1);
                                                    zq5Var5 = zq5Var9;
                                                    zq5Var6 = zq5Var3;
                                                    b33Var4 = b33Var82;
                                                }
                                            }
                                        }
                                    } else {
                                        zh0Var2 = zh0Var;
                                        mu7Var2 = mu7Var;
                                        if (((Boolean) zq5Var9.getValue()).booleanValue()) {
                                            b33Var3.b0(842687319);
                                            String str7 = (String) zq5Var3.getValue();
                                            Object objP16 = b33Var3.P();
                                            if (objP16 == zh0Var2) {
                                                zq5Var6 = zq5Var3;
                                                objP16 = new mq4(zq5Var6, (byte) 18);
                                                b33Var3.k0(objP16);
                                            } else {
                                                zq5Var6 = zq5Var3;
                                            }
                                            h13 h13Var4 = (h13) objP16;
                                            String strI = un9.i(R.string.pages_search_hint, b33Var3);
                                            Object objP17 = b33Var3.P();
                                            if (objP17 == zh0Var2) {
                                                zq5Var5 = zq5Var9;
                                                objP17 = new q71(zq5Var5, zq5Var6, (byte) 15);
                                                b33Var3.k0(objP17);
                                            } else {
                                                zq5Var5 = zq5Var9;
                                            }
                                            a66.j(str7, h13Var4, strI, (f13) objP17, b33Var3, 3120);
                                            b33Var3.q(r1);
                                            b33Var4 = b33Var3;
                                        } else {
                                            zq5Var5 = zq5Var9;
                                            zq5Var6 = zq5Var3;
                                            b33Var3.b0(353683442);
                                            pk6 pk6Var3 = pk6Var;
                                            f13 f13VarR = a66.r(wb4Var, pk6Var3 == null ? true : r1, b33Var3, r1);
                                            String str8 = pk6Var3 != null ? pk6Var3.a.b : str4;
                                            a66.g(str8 == null ? "" : str8, f13VarR, f13Var, rw.Y(-1448072331, new p06(f13VarR, zq5Var5, r1), b33Var3), b33Var3, ((i3 >> 6) & 896) | 3072, 0);
                                            b33Var3.q(r1);
                                            b33Var4 = b33Var3;
                                        }
                                    }
                                    b33Var4.q(true);
                                    boolean z11 = (mu7Var2.a() || ((Boolean) zq5Var5.getValue()).booleanValue()) ? true : r1;
                                    objP = b33Var4.P();
                                    if (objP == zh0Var2) {
                                        objP = new wz3(mu7Var2, zq5Var5, false, zq5Var6, (byte) 26);
                                        b33Var4.k0(objP);
                                    }
                                    sd0.a(z11, (f13) objP, b33Var4, 48, r1);
                                    b33Var = b33Var4;
                                } else {
                                    ny3Var2 = ny3Var;
                                }
                                z4 = false;
                                i3 = i5;
                                zG = zI6 | z4 | b33Var5.g(str3) | b33Var5.g(zq5Var);
                                Object objP152 = b33Var5.P();
                                if (zG) {
                                    b33Var2 = b33Var5;
                                    final String str62 = str3;
                                    final boolean z102 = z8;
                                    r98Var = r98Var3;
                                    final zq5 zq5Var102 = zq5Var;
                                    zq5Var3 = zq5Var8;
                                    str4 = null;
                                    final ny3 ny3Var32 = ny3Var2;
                                    z5 = false;
                                    final wp7 wp7Var32 = wp7Var2;
                                    zh0Var = zh0Var3;
                                    final zq5 zq5Var112 = zq5Var2;
                                    obj3 = new h13() { // from class: o06
                                        @Override // defpackage.h13
                                        public final Object b(Object obj8) {
                                            boolean z112;
                                            b66 b66Var6;
                                            List list8;
                                            lb4 lb4Var = (lb4) obj8;
                                            lb4Var.getClass();
                                            boolean zBooleanValue = ((Boolean) zq5Var9.getValue()).booleanValue();
                                            byte b3 = 2;
                                            m06 m06Var2 = m06Var;
                                            r98 r98Var4 = r98Var;
                                            b66 b66Var7 = b66Var5;
                                            List list9 = list6;
                                            if (zBooleanValue) {
                                                z112 = true;
                                                b66Var6 = b66Var7;
                                                list8 = list9;
                                            } else {
                                                z112 = true;
                                                b66Var6 = b66Var7;
                                                list8 = list9;
                                                lb4.b0(lb4Var, "header", new ce1(-1211228757, true, new n06(pk6Var2, r98Var4, context, wp7Var32, z2, z102, b66Var7, list9, str, m06Var2, zq5Var112, (byte) 1)), 2);
                                            }
                                            List list10 = list4;
                                            if (list10.isEmpty()) {
                                                lb4.b0(lb4Var, "empty", new ce1(1178534882, z112, new ew(list7, b3)), 2);
                                            }
                                            lb4Var.c0(list10.size(), new yf4(new gk5(r98Var4, (byte) 3), list10, (byte) 19), new vv4(list10, (byte) 5), new ce1(2039820996, z112, new n45(list10, r98Var4, bj1VarU, ny3Var32, str62, b66Var6, list8, list10, mu7Var3, zq5Var102, (byte) 1)));
                                            if (((Boolean) m06Var2.g.getValue()).booleanValue()) {
                                                lb4.b0(lb4Var, "more", sd0.f, 2);
                                            }
                                            return dj9.a;
                                        }
                                    };
                                    zq5Var4 = zq5Var9;
                                    b66Var2 = b66Var5;
                                    mu7Var = mu7Var3;
                                    b33Var2.k0(obj3);
                                    pk6Var = pk6Var2;
                                    b66Var3 = b66Var2;
                                    zq5Var9 = zq5Var4;
                                    r98Var2 = r98Var;
                                    b33 b33Var62 = b33Var2;
                                    list2 = list4;
                                    wb4Var = wb4VarA;
                                    e32.b(null, wb4Var, z46Var, false, null, null, null, false, null, (h13) obj3, b33Var62, (i3 >> 9) & 896, 505);
                                    b33 b33Var72 = b33Var62;
                                    b33Var72.q(z5);
                                    r1 = z5;
                                    b33Var3 = b33Var72;
                                    if (mu7Var.a()) {
                                    }
                                    b33Var4.q(true);
                                    if (mu7Var2.a()) {
                                        objP = b33Var4.P();
                                        if (objP == zh0Var2) {
                                        }
                                        sd0.a(z11, (f13) objP, b33Var4, 48, r1);
                                        b33Var = b33Var4;
                                    }
                                }
                            } else {
                                ny3Var2 = ny3Var;
                            }
                            z4 = true;
                            i3 = i5;
                            zG = zI6 | z4 | b33Var5.g(str3) | b33Var5.g(zq5Var);
                            Object objP1522 = b33Var5.P();
                            if (zG) {
                            }
                        } else {
                            wp7Var2 = wp7Var;
                        }
                        z3 = false;
                        boolean zH2 = zI5 | z3 | b33Var5.h(z2) | b33Var5.h(z8);
                        final b66 b66Var52 = b66Var;
                        boolean zI62 = (i4 != 32) | zH2 | b33Var5.i(b66Var52) | b33Var5.i(list6) | b33Var5.g(zq5Var2) | b33Var5.i(m06Var) | b33Var5.i(list4) | b33Var5.i(list7) | b33Var5.i(bj1VarU);
                        i5 = i3;
                        if ((i5 & 896) == 256) {
                        }
                        z4 = true;
                        i3 = i5;
                        zG = zI62 | z4 | b33Var5.g(str3) | b33Var5.g(zq5Var);
                        Object objP15222 = b33Var5.P();
                        if (zG) {
                        }
                    } else {
                        wp7Var2 = wp7Var;
                    }
                    z3 = true;
                    boolean zH22 = zI5 | z3 | b33Var5.h(z2) | b33Var5.h(z8);
                    final b66 b66Var522 = b66Var;
                    boolean zI622 = (i4 != 32) | zH22 | b33Var5.i(b66Var522) | b33Var5.i(list6) | b33Var5.g(zq5Var2) | b33Var5.i(m06Var) | b33Var5.i(list4) | b33Var5.i(list7) | b33Var5.i(bj1VarU);
                    i5 = i3;
                    if ((i5 & 896) == 256) {
                    }
                    z4 = true;
                    i3 = i5;
                    zG = zI622 | z4 | b33Var5.g(str3) | b33Var5.g(zq5Var);
                    Object objP152222 = b33Var5.P();
                    if (zG) {
                    }
                } else {
                    ListIterator listIterator = r98Var3.listIterator();
                    do {
                        uj8Var = (uj8) listIterator;
                        if (!uj8Var.hasNext()) {
                            z2 = false;
                            break;
                        }
                    } while (!tt3.o0(((oc9) uj8Var.next()).a, str3));
                    z2 = true;
                    boolean zI52 = b33Var5.i(pk6Var2) | b33Var5.g(r98Var3) | b33Var5.i(context);
                    if ((i3 & 29360128) == 8388608) {
                    }
                    z3 = true;
                    boolean zH222 = zI52 | z3 | b33Var5.h(z2) | b33Var5.h(z8);
                    final b66 b66Var5222 = b66Var;
                    boolean zI6222 = (i4 != 32) | zH222 | b33Var5.i(b66Var5222) | b33Var5.i(list6) | b33Var5.g(zq5Var2) | b33Var5.i(m06Var) | b33Var5.i(list4) | b33Var5.i(list7) | b33Var5.i(bj1VarU);
                    i5 = i3;
                    if ((i5 & 896) == 256) {
                    }
                    z4 = true;
                    i3 = i5;
                    zG = zI6222 | z4 | b33Var5.g(str3) | b33Var5.g(zq5Var);
                    Object objP1522222 = b33Var5.P();
                    if (zG) {
                    }
                }
            }
            zh0Var = zh0Var3;
            wb4Var = wb4VarA;
            zq5Var3 = zq5Var8;
            mu7Var = mu7Var3;
            b66Var3 = b66Var;
            list2 = list4;
            b33Var3 = b33Var5;
            r98Var2 = r98Var3;
            r1 = z6;
            if (mu7Var.a()) {
            }
            b33Var4.q(true);
            if (mu7Var2.a()) {
            }
        } else {
            b33Var5.V();
            b33Var = b33Var5;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q06(zf2Var, str, ny3Var, h13Var, f13Var, z46Var, str2, wp7Var, i2);
        }
    }

    public static final ColorSpace.Named m0(String str) {
        if (tt3.o0(str, "UNKNOWN")) {
            return null;
        }
        if (tt3.o0(str, "SRGB")) {
            return ColorSpace.Named.SRGB;
        }
        if (tt3.o0(str, "LINEAR_SRGB")) {
            return ColorSpace.Named.LINEAR_SRGB;
        }
        if (tt3.o0(str, "EXTENDED_SRGB")) {
            return ColorSpace.Named.EXTENDED_SRGB;
        }
        if (tt3.o0(str, "LINEAR_EXTENDED_SRGB")) {
            return ColorSpace.Named.LINEAR_EXTENDED_SRGB;
        }
        if (tt3.o0(str, "BT709")) {
            return ColorSpace.Named.BT709;
        }
        if (tt3.o0(str, "BT2020")) {
            return ColorSpace.Named.BT2020;
        }
        if (tt3.o0(str, "DCI_P3")) {
            return ColorSpace.Named.DCI_P3;
        }
        if (tt3.o0(str, "DISPLAY_P3")) {
            return ColorSpace.Named.DISPLAY_P3;
        }
        if (tt3.o0(str, "NTSC_1953")) {
            return ColorSpace.Named.NTSC_1953;
        }
        if (tt3.o0(str, "SMPTE_C")) {
            return ColorSpace.Named.SMPTE_C;
        }
        if (tt3.o0(str, "ADOBE_RGB")) {
            return ColorSpace.Named.ADOBE_RGB;
        }
        if (tt3.o0(str, "PRO_PHOTO_RGB")) {
            return ColorSpace.Named.PRO_PHOTO_RGB;
        }
        if (tt3.o0(str, "ACES")) {
            return ColorSpace.Named.ACES;
        }
        if (tt3.o0(str, "ACESCG")) {
            return ColorSpace.Named.ACESCG;
        }
        if (tt3.o0(str, "CIE_XYZ")) {
            return ColorSpace.Named.CIE_XYZ;
        }
        if (tt3.o0(str, "CIE_LAB")) {
            return ColorSpace.Named.CIE_LAB;
        }
        if (Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (tt3.o0(str, "BT2020_HLG")) {
            return ColorSpace.Named.BT2020_HLG;
        }
        if (tt3.o0(str, "BT2020_PQ")) {
            return ColorSpace.Named.BT2020_PQ;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void n(String str, f13 f13Var, boolean z, f13 f13Var2, x13 x13Var, lf1 lf1Var, int i2) {
        int i3;
        boolean z2;
        f13 f13Var3;
        x13 x13Var2;
        f13 f13Var4;
        int i4;
        x13 x13Var3;
        boolean z3;
        ne1 ne1Var;
        boolean z4;
        f13 f13Var5;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1884051467);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(f13Var) ? 32 : 16;
        }
        int i5 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i5 = i3 | 1408;
        }
        int i6 = i5 | 24576;
        if (b33Var.S(i6 & 1, (i6 & 9363) != 9362)) {
            b33Var.X();
            int i7 = i2 & 1;
            byte b2 = 9;
            zh0 zh0Var = kf1.a;
            if (i7 == 0 || b33Var.B()) {
                zt5 zt5Var = (zt5) b33Var.k(cu5.a);
                if (zt5Var == null) {
                    b33Var.b0(-1144457683);
                    b33Var.q(false);
                    f13Var4 = null;
                } else {
                    b33Var.b0(-1144457682);
                    boolean zI = b33Var.i(zt5Var);
                    Object objP = b33Var.P();
                    if (zI || objP == zh0Var) {
                        objP = new yq(zt5Var, b2);
                        b33Var.k0(objP);
                    }
                    f13Var4 = (f13) objP;
                    b33Var.q(false);
                }
                i4 = i6 & (-7169);
                x13Var3 = y76.b;
                f13Var3 = f13Var4;
                z3 = true;
            } else {
                b33Var.V();
                f13Var3 = f13Var2;
                x13Var3 = x13Var;
                i4 = i6 & (-7169);
                z3 = z;
            }
            b33Var.r();
            z83 z83Var = (z83) b33Var.k(jg1.m);
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            rb2 rb2Var = i89.a;
            ll5 ll5VarH0 = rr5.h0(l68.h(bi1.O(bi1.h(ll5VarF, ((k76) b33Var.k(rb2Var)).a, oz.z), bi1.m), 64.0f), 4.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
            ff1.l.getClass();
            b33Var.e0();
            boolean z5 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var2 = t.O0;
            nl8.B(b33Var, ne1Var2, el7VarA);
            ne1 ne1Var3 = t.N0;
            nl8.B(b33Var, ne1Var3, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var4 = t.P0;
            nl8.B(b33Var, ne1Var4, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var5 = t.M0;
            nl8.B(b33Var, ne1Var5, ll5VarB);
            boolean z6 = z3;
            ll5 ll5VarB2 = rr5.B(l68.m(il5Var, 48.0f), hk7.a(50));
            if (f13Var3 == null) {
                b33Var.b0(-689916872);
                b33Var.q(false);
                ne1Var = ne1Var2;
                f13Var5 = null;
                z4 = false;
            } else {
                ne1Var = ne1Var2;
                b33Var.b0(-689916871);
                boolean zI2 = b33Var.i(z83Var) | b33Var.g(f13Var3);
                Object objP2 = b33Var.P();
                if (zI2 || objP2 == zh0Var) {
                    z4 = false;
                    objP2 = new sc0(z83Var, f13Var3, 0 == true ? 1 : 0);
                    b33Var.k0(objP2);
                } else {
                    z4 = false;
                }
                f13Var5 = (f13) objP2;
                b33Var.q(z4);
            }
            ll5 ll5VarB0 = eh9.b0(ll5VarB2, f13Var5, f13Var);
            b85 b85VarC = de0.c(t.n0, z4);
            x13 x13Var4 = x13Var3;
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB3 = bi1.B(b33Var, ll5VarB0);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var3, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var4, b33Var);
            nl8.B(b33Var, ne1Var5, ll5VarB3);
            hl3 hl3Var = tq1.c;
            e86 e86Var = di3.a;
            fi3.a(wl1.f(hl3Var, "back"), un9.i(R.string.yt_back, b33Var), l68.m(il5Var, 24.0f), ((k76) b33Var.k(rb2Var)).e, b33Var, 384, 0);
            b33Var.q(true);
            String str2 = str == null ? "" : str;
            b89 b89Var = ((dh9) b33Var.k(i89.b)).b;
            long j2 = ((k76) b33Var.k(rb2Var)).e;
            gl7 gl7Var = gl7.a;
            z69.b(str2, mj7.k0(rr5.j0(gl7Var.a(il5Var, 1.0f, true), 4.0f, 0.0f, 0.0f, 0.0f, 14), z6 ? 1.0f : 0.0f), j2, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89Var, b33Var, 0, 24960, 110584);
            b33Var = b33Var;
            x13Var4.d(gl7Var, b33Var, Integer.valueOf(((i4 >> 9) & 112) | 6));
            b33Var.q(true);
            x13Var2 = x13Var4;
            z2 = z6;
        } else {
            b33Var.V();
            z2 = z;
            f13Var3 = f13Var2;
            x13Var2 = x13Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new tc0(str, f13Var, z2, f13Var3, x13Var2, i2);
        }
    }

    public static nv0 n0(tk4 tk4Var, hx hxVar, Executor executor) {
        nv0 nv0Var = new nv0(hxVar, tk4Var);
        tk4Var.a(nv0Var, executor);
        return nv0Var;
    }

    public static final void o(kh8 kh8Var, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1455731862);
        int i3 = i2 | (b33Var.i(kh8Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            gf8.H(kh8Var.b, kh8Var.c, null, null, false, null, null, null, null, rw.Y(-1758507266, new yf0((Object) kh8Var, (byte) 25), b33Var), null, null, f13Var, b33Var, 805306368, (i3 << 3) & 896, 3580);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8((Object) kh8Var, (Object) f13Var, i2, (byte) 1);
        }
    }

    public static final Object o0(zl1 zl1Var, Object obj) {
        if (obj == null) {
            obj = j0(zl1Var);
        }
        if (obj == 0) {
            return r;
        }
        if (!(obj instanceof Integer)) {
            return ((p89) obj).b();
        }
        return zl1Var.E(u, new u89(((Number) obj).intValue(), zl1Var));
    }

    public static final void p(Throwable th, f13 f13Var, ll5 ll5Var, lf1 lf1Var, int i2) {
        int i3;
        ll5 ll5Var2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-935388596);
        if ((i2 & 6) == 0) {
            i3 = i2 | (b33Var.i(th) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(f13Var) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (b33Var.S(i4 & 1, (i4 & 147) != 146)) {
            Context context = (Context) b33Var.k(ch.b);
            il5 il5Var = il5.b;
            ll5 ll5VarF0 = rr5.f0(l68.f(il5Var, 1.0f), 32.0f);
            ka1 ka1VarA = ia1.a(rw.g, t.w0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, ka1VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            z69.b(x32.K(context, th), null, ((k76) b33Var.k(i89.a)).e, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, 0, 0, 130042);
            b33Var = b33Var;
            gf8.m(wl1.k(16.0f, R.string.retry, b33Var, b33Var, il5Var), f13Var, null, 0L, b33Var, i4 & 112, 12);
            b33Var.q(true);
            ll5Var2 = il5Var;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) th, f13Var, (Object) ll5Var2, i2, (byte) 3);
        }
    }

    public static void p0(String str, String str2) {
        synchronized (n) {
            Log.w(str, w(str2, null));
        }
    }

    public static final void q(ll5 ll5Var, xz6 xz6Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        ce1 ce1Var2 = ah.f;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-714464401);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.g(xz6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(ce1Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.i(ce1Var) ? 2048 : 1024;
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                e86 e86Var = new e86(null, js5.Z);
                b33Var.k0(e86Var);
                objP = e86Var;
            }
            qa0 qa0VarY = y(ce1Var2, b33Var, (i3 >> 6) & 14);
            st3.d(xz6Var.a(qa0VarY), rw.Y(274270255, new gh4(ll5Var, (zq5) objP, ce1Var, qa0VarY, (byte) 3), b33Var), b33Var, 56);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) ll5Var, (Object) xz6Var, (w13) ce1Var, i2, (byte) 2);
        }
    }

    public static void q0(String str, String str2, Throwable th) {
        synchronized (n) {
            Log.w(str, w(str2, th));
        }
    }

    public static final void r(p08 p08Var, float f2, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1321878852);
        int i3 = i2 | 128;
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            b33Var.X();
            if ((i2 & 1) == 0 || b33Var.B()) {
                p08Var = hk7.b(8.0f);
                f2 = 1.0f;
            } else {
                b33Var.V();
            }
            b33Var.r();
            de0.a(bi1.h(rr5.B(l68.n(il5.b, 150.0f, 150.0f), p08Var), gf8.J(b33Var), oz.z), b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new xc0(p08Var, f2, i2, b2);
        }
    }

    public static final void s(final int i2, final int i3, final int i4, lf1 lf1Var) {
        int i5;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-305726186);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (b33Var.e(i2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if (b33Var.S(i5 & 1, (i5 & 3) != 2)) {
            if (i6 != 0) {
                i2 = 8;
            }
            gf8.v(i2, i5 & 14, b33Var, null);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: vc0
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i3 | 1);
                    r55.s(i2, iT0, i4 ? 1 : 0, (lf1) obj);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0284  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(wp7 wp7Var, lf1 lf1Var, int i2) {
        zh0 zh0Var;
        boolean z;
        float f2;
        wb4 wb4Var;
        byte b2;
        boolean zG;
        Object objP;
        Object ii6Var;
        sh8 sh8Var;
        nb0 nb0Var = t.n0;
        zh0 zh0Var2 = kf1.a;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(805766733);
        int i3 = i2 | (b33Var.i(wp7Var) ? 4 : 2);
        byte b3 = 0;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            ig8 ig8Var = k.e;
            if (ig8Var == null) {
                qi0.p("Spotify not started");
                return;
            }
            y67 y67Var = ig8Var.a.e;
            zq5 zq5VarM = m52.m(y67Var, y67Var.getValue(), b33Var, 0, 0);
            zq5 zq5VarN = m52.n(ig8Var.A, b33Var);
            zf2 zf2Var = wp7Var.g;
            boolean zI = b33Var.i(context);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var2) {
                objP2 = new o40(context, (byte) 7);
                b33Var.k0(objP2);
            }
            eh8 eh8Var = (eh8) zf2Var.a((h13) objP2, "spotify_library");
            Boolean bool = (Boolean) zq5VarM.getValue();
            bool.booleanValue();
            int i4 = i3 & 14;
            boolean zG2 = b33Var.g(zq5VarM) | (i4 == 4 || b33Var.i(wp7Var));
            Object objP3 = b33Var.P();
            ek1 ek1Var = null;
            if (zG2 || objP3 == zh0Var2) {
                objP3 = new dh8(wp7Var, zq5VarM, ek1Var, b3);
                b33Var.k0(objP3);
            }
            mj7.W(b33Var, (v13) objP3, bool);
            Integer numValueOf = Integer.valueOf(((Number) zq5VarN.getValue()).intValue());
            boolean zI2 = b33Var.i(eh8Var) | b33Var.g(zq5VarN);
            Object objP4 = b33Var.P();
            if (zI2 || objP4 == zh0Var2) {
                objP4 = new qd6(eh8Var, zq5VarN, ek1Var, (byte) 28);
                b33Var.k0(objP4);
            }
            mj7.W(b33Var, (v13) objP4, numValueOf);
            wb4 wb4VarA = yb4.a(0, 3, b33Var);
            float fA = ((r02) b33Var.k(jg1.i)).a();
            mp2 mp2Var = l68.c;
            ll5 ll5VarH = bi1.h(mp2Var, ((k76) b33Var.k(i89.a)).a, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            do3 do3Var = p74.W0;
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf2);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            List list = (List) eh8Var.c.getValue();
            sh8 sh8Var2 = (sh8) eh8Var.d.getValue();
            if (sh8Var2 != null) {
                b33Var.b0(855756585);
                b85 b85VarC2 = de0.c(nb0Var, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, mp2Var);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, b85VarC2);
                nl8.B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB2);
                boolean zI3 = b33Var.i(ig8Var) | b33Var.e(sh8Var2.ordinal()) | (i4 == 4 || b33Var.i(wp7Var)) | b33Var.i(eh8Var);
                Object objP5 = b33Var.P();
                zh0Var = zh0Var2;
                if (zI3 || objP5 == zh0Var) {
                    sh8Var = sh8Var2;
                    ii6Var = new ii6((Object) ig8Var, (Object) sh8Var, (Object) wp7Var, (Object) eh8Var, (byte) 12);
                    b33Var.k0(ii6Var);
                } else {
                    ii6Var = objP5;
                    sh8Var = sh8Var2;
                }
                m52.h(sh8Var, (f13) ii6Var, null, b33Var, 0);
                z = true;
                b33Var.q(true);
                b33Var.q(false);
                wb4Var = wb4VarA;
                f2 = fA;
            } else {
                zh0Var = zh0Var2;
                z = true;
                if (list == null) {
                    b33Var.b0(855768633);
                    b85 b85VarC3 = de0.c(nb0Var, false);
                    int iHashCode3 = Long.hashCode(b33Var.U);
                    sb6 sb6VarM3 = b33Var.m();
                    ll5 ll5VarB3 = bi1.B(b33Var, mp2Var);
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(do3Var);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, ne1Var, b85VarC3);
                    nl8.B(b33Var, ne1Var2, sb6VarM3);
                    fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                    nl8.B(b33Var, ne1Var4, ll5VarB3);
                    f2 = fA;
                    z = true;
                    b(null, 0.0f, 0L, b33Var, 0, 7);
                    b33Var.q(true);
                    b33Var.q(false);
                    wb4Var = wb4VarA;
                } else {
                    f2 = fA;
                    b33Var.b0(855774833);
                    z46 z46VarR = sp8.r(wp7Var.h, b33Var, 2);
                    boolean zI4 = (i4 == 4 || b33Var.i(wp7Var)) | b33Var.i(list);
                    Object objP6 = b33Var.P();
                    if (zI4 || objP6 == zh0Var) {
                        objP6 = new t8((byte) 3, wp7Var, list);
                        b33Var.k0(objP6);
                    }
                    wb4Var = wb4VarA;
                    b2 = 4;
                    e32.b(mp2Var, wb4Var, z46VarR, false, null, null, null, false, null, (h13) objP6, b33Var, 6, 504);
                    b33Var = b33Var;
                    b33Var.q(false);
                    String strI = un9.i(R.string.spotify_title, b33Var);
                    yq yqVar = wp7Var.f;
                    zG = b33Var.g(wb4Var) | b33Var.d(f2);
                    objP = b33Var.P();
                    if (!zG || objP == zh0Var) {
                        objP = new lb3(wb4Var, f2, b2);
                        b33Var.k0(objP);
                    }
                    b33 b33Var2 = b33Var;
                    sp8.e(strI, yqVar, (f13) objP, null, null, null, false, false, null, null, b33Var2, 6, 0, 1016);
                    b33Var = b33Var2;
                    b33Var.q(z);
                }
            }
            b2 = 4;
            String strI2 = un9.i(R.string.spotify_title, b33Var);
            yq yqVar2 = wp7Var.f;
            zG = b33Var.g(wb4Var) | b33Var.d(f2);
            objP = b33Var.P();
            if (!zG) {
                objP = new lb3(wb4Var, f2, b2);
                b33Var.k0(objP);
                b33 b33Var22 = b33Var;
                sp8.e(strI2, yqVar2, (f13) objP, null, null, null, false, false, null, null, b33Var22, 6, 0, 1016);
                b33Var = b33Var22;
                b33Var.q(z);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wv4(wp7Var, i2, (byte) 20);
        }
    }

    public static final void u(th6 th6Var, boolean z, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(341493825);
        byte b2 = 2;
        int i3 = i2 | (b33Var.i(th6Var) ? 4 : 2);
        byte b3 = 0;
        byte b4 = 1;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            y95 y95VarB = th6Var.b();
            th6Var.l.h();
            th6Var.d();
            boolean z2 = y95VarB != null && y95VarB.Q0(7);
            boolean z3 = y95VarB != null && y95VarB.Q0(9) && (y95VarB.f0() || y95VarB.k() != 0);
            el7 el7VarA = cl7.a(new ys(22.0f, true, new qi0((byte) 6)), t.t0, b33Var, 54);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, il5.b);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, el7VarA);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            hl3 hl3VarV = l80.V();
            String strI = un9.i(R.string.ambient_previous, b33Var);
            int i4 = i3 & 14;
            boolean z4 = i4 == 4 || b33Var.i(th6Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z4 || objP == zh0Var) {
                objP = new ie(f13Var, th6Var, b3);
                b33Var.k0(objP);
            }
            i(hl3VarV, strI, 52.0f, 24.0f, z, z2, (f13) objP, b33Var, 28032);
            hl3 hl3VarK = th6Var.e() ? l80.K(tq1.h, "pause") : l80.U();
            String strI2 = un9.i(th6Var.e() ? R.string.ambient_pause : R.string.ambient_play, b33Var);
            boolean z5 = y95VarB != null;
            boolean z6 = i4 == 4 || b33Var.i(th6Var);
            Object objP2 = b33Var.P();
            if (z6 || objP2 == zh0Var) {
                objP2 = new ie(f13Var, th6Var, b4);
                b33Var.k0(objP2);
            }
            i(hl3VarK, strI2, 68.0f, 32.0f, z, z5, (f13) objP2, b33Var, 28032);
            hl3 hl3VarR = l80.R();
            String strI3 = un9.i(R.string.ambient_next, b33Var);
            boolean z7 = i4 == 4 || b33Var.i(th6Var);
            Object objP3 = b33Var.P();
            if (z7 || objP3 == zh0Var) {
                objP3 = new ie(f13Var, th6Var, b2);
                b33Var.k0(objP3);
            }
            i(hl3VarR, strI3, 52.0f, 24.0f, z, z3, (f13) objP3, b33Var, 28032);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new je((Object) th6Var, z, (Object) f13Var, i2, (byte) 0);
        }
    }

    public static final void v(final e5a e5aVar, final f13 f13Var, v13 v13Var, final ce1 ce1Var, lf1 lf1Var, final int i2, final int i3) {
        e5aVar.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1860491739);
        int i4 = (b33Var.g(e5aVar) ? 4 : 2) | i2 | (b33Var.i(f13Var) ? 32 : 16);
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= b33Var.i(v13Var) ? 256 : 128;
        }
        if (b33Var.S(i4 & 1, (i4 & 1171) != 1170)) {
            if (i5 != 0) {
                v13Var = y76.c;
            }
            if (e5aVar instanceof c5a) {
                b33Var.b0(1226172260);
                v13Var.l(b33Var, Integer.valueOf((i4 >> 6) & 14));
                b33Var.q(false);
            } else if (e5aVar instanceof b5a) {
                b33Var.b0(1226173569);
                mp2 mp2Var = l68.c;
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, mp2Var);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(p74.W0);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, t.O0, b85VarC);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB);
                p(((b5a) e5aVar).a, f13Var, null, b33Var, i4 & 112);
                b33Var.q(true);
                b33Var.q(false);
            } else {
                if (!(e5aVar instanceof d5a)) {
                    throw yf9.c(b33Var, 1226171081, false);
                }
                b33Var.b0(1226177647);
                ce1Var.d(((d5a) e5aVar).a, b33Var, 48);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        final v13 v13Var2 = v13Var;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: uc0
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    r55.v(e5aVar, f13Var, v13Var2, ce1Var, (lf1) obj, o42.t0(i2 | 1), i3);
                    return dj9.a;
                }
            };
        }
    }

    public static String w(String str, Throwable th) {
        String strReplace;
        if (th != null) {
            synchronized (n) {
                Throwable cause = th;
                while (true) {
                    if (cause == null) {
                        strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                        } else {
                            cause = cause.getCause();
                        }
                    } finally {
                    }
                }
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        return str + "\n  " + strReplace.replace("\n", "\n  ") + '\n';
    }

    public static ArrayList x(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new ct(objArr, true));
    }

    public static final qa0 y(ce1 ce1Var, lf1 lf1Var, int i2) {
        boolean z = (((i2 & 14) ^ 6) > 4 && ((b33) lf1Var).g(ce1Var)) || (i2 & 6) == 4;
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (z || objP == zh0Var) {
            objP = new qa0(ce1Var);
            b33Var.k0(objP);
        }
        qa0 qa0Var = (qa0) objP;
        boolean zG = b33Var.g(qa0Var);
        Object objP2 = b33Var.P();
        if (zG || objP2 == zh0Var) {
            objP2 = new t0(qa0Var, (byte) 12);
            b33Var.k0(objP2);
        }
        mj7.R(qa0Var, (h13) objP2, b33Var);
        return qa0Var;
    }

    public static int z(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        arrayList.getClass();
        f0(arrayList.size(), size);
        int i2 = size - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            int iD0 = eh9.d0((Comparable) arrayList.get(i4), comparable);
            if (iD0 < 0) {
                i3 = i4 + 1;
            } else {
                if (iD0 <= 0) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return -(i3 + 1);
    }
}
