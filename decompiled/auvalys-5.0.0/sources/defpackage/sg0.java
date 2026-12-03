package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.params.InputConfiguration;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class sg0 {
    public static boolean A;
    public static final ce1 j;
    public static final ww6 o;
    public static hl3 x;
    public static Method y;
    public static Method z;
    public static final int[] a = {1, 2, 3, 6};
    public static final int[] b = {48000, 44100, 32000};
    public static final int[] c = {24000, 22050, 16000};
    public static final int[] d = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
    public static final int[] f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    public static final ce1 g = new ce1(-1669942589, false, new je1(12));
    public static final ce1 h = new ce1(-227499170, false, new je1(0));
    public static final ce1 i = new ce1(1751929368, false, new ke1(11));
    public static final int[] k = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    public static final int[] l = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};
    public static final int[] m = {3, 6};
    public static final int[] n = {1, 2, 4, 5, 7, 8};
    public static final ww6 p = new ww6((byte) 16);
    public static final ww6 q = new ww6((byte) 17);
    public static final s89 r = new s89(0, new long[0], new Object[0]);
    public static final Object s = new Object();
    public static final Object t = new Object();
    public static final Object u = new Object();
    public static final Object v = new Object();
    public static final Object w = new Object();

    static {
        byte b2 = 15;
        j = new ce1(-1774206410, false, new me1(b2));
        o = new ww6(b2);
    }

    public static final float A(float f2, j38 j38Var, r02 r02Var, boolean z2) {
        return (B(j38Var, z2) * (r02Var.D0(j38Var.c) - r02Var.D0(64.0f))) + r02Var.D0(64.0f) + r02Var.D0(8.0f) + r02Var.D0(((d72) j38Var.a.getValue()).X) + f2;
    }

    public static final float B(j38 j38Var, boolean z2) {
        if (j38Var.d || !z2) {
            return 0.0f;
        }
        return v62.A(((Number) j38Var.b.getValue()).floatValue(), 0.0f, 1.0f);
    }

    public static final void C(int i2, int i3, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1017400777);
        int i4 = (b33Var.e(i2) ? 4 : 2) | i3;
        if (b33Var.S(i4 & 1, (i4 & 3) != 2)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            ll5 ll5VarH0 = rr5.h0(bi1.h(rr5.B(l68.q(l68.j(il5.b, 16.0f, 0.0f, 2), 16.0f, 0.0f, 2), hk7.a(50)), k76Var.h, oz.z), 4.0f, 0.0f, 2);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH0);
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
            String strValueOf = i2 > 9 ? "9+" : String.valueOf(i2);
            z69.b(strValueOf, null, k76Var.j, 0L, null, 0L, new k39(3), 0L, 0, false, 1, 0, b89.a(((dh9) b33Var.k(i89.b)).j, 0L, hk8.h(10), null, null, null, null, 0L, null, 0, hk8.h(12), null, 0, 16646141), b33Var, 0, 24576, 113658);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zn3(i2, i3, (byte) 3);
        }
    }

    public static final tj0 D(ed1 ed1Var, String str) {
        qj0 qj0Var = new qj0();
        qj0Var.c = new zf7();
        tj0 tj0Var = new tj0(qj0Var);
        qj0Var.b = tj0Var;
        qj0Var.a = wl1.class;
        try {
            ed1Var.n0(new p70((Object) qj0Var, (Object) ed1Var, (byte) 19));
            qj0Var.a = str;
            return tj0Var;
        } catch (Exception e2) {
            tj0Var.b(e2);
            return tj0Var;
        }
    }

    public static final ll5 E(ll5 ll5Var, aq5 aq5Var, lf1 lf1Var, int i2, int i3) {
        float f2 = (i3 & 2) != 0 ? 0.97f : 0.9f;
        zq5 zq5VarO = w22.o(aq5Var, lf1Var, (i2 >> 3) & 14);
        vm vmVarB = wm.b(((Boolean) zq5VarO.getValue()).booleanValue() ? f2 : 1.0f, rw.f0(1.0f, 900.0f, null, 4), "crash-press-scale", lf1Var, 3120, 20);
        byte b2 = 0;
        vm vmVarB2 = wm.b(((Boolean) zq5VarO.getValue()).booleanValue() ? 0.8f : 1.0f, rw.h0(90, 0, null, 6), "crash-press-dim", lf1Var, 3120, 20);
        b33 b33Var = (b33) lf1Var;
        boolean zG = b33Var.g(vmVarB) | b33Var.g(vmVarB2);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = new bp1(vmVarB, vmVarB2, b2);
            b33Var.k0(objP);
        }
        return yd5.C(ll5Var, (h13) objP);
    }

    public static final jo7 F(vp5 vp5Var) {
        LinkedHashMap linkedHashMap = vp5Var.a;
        qo7 qo7Var = (qo7) linkedHashMap.get(o);
        Bundle bundle = null;
        if (qo7Var == null) {
            qi0.n("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        pu9 pu9Var = (pu9) linkedHashMap.get(p);
        if (pu9Var == null) {
            qi0.n("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) linkedHashMap.get(q);
        String str = (String) linkedHashMap.get(l6a.A);
        if (str == null) {
            qi0.n("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        po7 po7VarL = qo7Var.f().L("androidx.lifecycle.internal.SavedStateHandlesProvider");
        mo7 mo7Var = po7VarL instanceof mo7 ? (mo7) po7VarL : null;
        if (mo7Var == null) {
            qi0.p("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap2 = U(pu9Var).b;
        jo7 jo7Var = (jo7) linkedHashMap2.get(str);
        if (jo7Var != null) {
            return jo7Var;
        }
        mo7Var.b();
        Bundle bundle3 = mo7Var.c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = s38.r0((g76[]) Arrays.copyOf(new g76[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                mo7Var.c = null;
            }
            bundle = bundle4;
        }
        jo7 jo7VarX = o32.x(bundle, bundle2);
        linkedHashMap2.put(str, jo7VarX);
        return jo7VarX;
    }

    public static void G(Canvas canvas, boolean z2) {
        Method method;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            if (z2) {
                canvas.enableZ();
                return;
            } else {
                canvas.disableZ();
                return;
            }
        }
        if (!A) {
            try {
                if (i2 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    y = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    z = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    y = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    z = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = y;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = z;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            A = true;
        }
        if (z2) {
            try {
                Method method4 = y;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z2 || (method = z) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static final int H(View view, int i2) {
        int i3 = 0;
        int i4 = Integer.MAX_VALUE;
        Object obj = null;
        while (view != null) {
            Object tag = view.getTag(i2);
            if (tag != null) {
                if (obj != null) {
                    if (!tag.equals(obj)) {
                        break;
                    }
                } else {
                    obj = tag;
                }
                i4 = i3;
            }
            i3++;
            Object objD = lo8.d(view);
            view = objD instanceof View ? (View) objD : null;
        }
        return i4;
    }

    public static final View I(View view) {
        if (!view.isAttachedToWindow()) {
            return view;
        }
        int iMin = Math.min(H(view, R.id.view_tree_lifecycle_owner), H(view, R.id.view_tree_saved_state_registry_owner));
        View view2 = view;
        int i2 = 0;
        View view3 = view2;
        while (view != null) {
            if (i2 == iMin) {
                if (!(view.getParent() instanceof ViewGroup)) {
                    return view2;
                }
            } else if (S(view) == null) {
                i2++;
                Object objD = lo8.d(view);
                View view4 = view2;
                view2 = view;
                view = objD instanceof View ? (View) objD : null;
                view3 = view4;
            }
            return view;
        }
        return view3;
    }

    public static final ll5 J(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new fv2(new hv2(h13Var)));
    }

    public static final void K(StringBuilder sb, StringBuilder sb2, int i2) {
        if (i2 < 10) {
            sb.append('0');
        }
        sb2.append(i2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static String L(String str) {
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1606874997:
                if (lowerCase.equals("audio/amr-wb")) {
                    return "AMR";
                }
                break;
            case -1003765268:
                if (lowerCase.equals("audio/vorbis")) {
                    return "Vorbis";
                }
                break;
            case -53558318:
                if (lowerCase.equals("audio/mp4a-latm")) {
                    return "AAC";
                }
                break;
            case 187078296:
                if (lowerCase.equals("audio/ac3")) {
                    return "AC-3";
                }
                break;
            case 187094639:
                if (lowerCase.equals("audio/raw")) {
                    return "WAV";
                }
                break;
            case 1503095341:
                if (lowerCase.equals("audio/3gpp")) {
                    return "AMR";
                }
                break;
            case 1504470054:
                if (lowerCase.equals("audio/alac")) {
                    return "ALAC";
                }
                break;
            case 1504578661:
                if (lowerCase.equals("audio/eac3")) {
                    return "E-AC-3";
                }
                break;
            case 1504619009:
                if (lowerCase.equals("audio/flac")) {
                    return "FLAC";
                }
                break;
            case 1504831518:
                if (lowerCase.equals("audio/mpeg")) {
                    return "MP3";
                }
                break;
            case 1504891608:
                if (lowerCase.equals("audio/opus")) {
                    return "Opus";
                }
                break;
        }
        String upperCase = rp8.t0('/', str, str).toUpperCase(locale);
        upperCase.getClass();
        return upperCase;
    }

    public static jd7 M(r13 r13Var, List list) {
        cm3 cm3VarJ = fm3.j();
        for (int i2 = 0; i2 < list.size(); i2++) {
            Bundle bundle = (Bundle) list.get(i2);
            bundle.getClass();
            cm3VarJ.c(r13Var.apply(bundle));
        }
        return cm3VarJ.f();
    }

    public static cz N(Context context, Uri uri) {
        Integer num;
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            mediaExtractor.setDataSource(context, uri, (Map<String, String>) null);
            int trackCount = mediaExtractor.getTrackCount();
            for (int i2 = 0; i2 < trackCount; i2++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i2);
                trackFormat.getClass();
                String string = trackFormat.getString("mime");
                if (string != null && zp8.N(string, "audio/", false)) {
                    Integer numO = O(trackFormat, "bits-per-sample");
                    if (numO != null) {
                        num = numO;
                    } else {
                        Integer numO2 = O(trackFormat, "pcm-encoding");
                        if (numO2 != null) {
                            int iIntValue = numO2.intValue();
                            numO = iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? null : 32 : 8 : 16;
                            num = numO;
                        } else {
                            num = null;
                        }
                    }
                    String strL = L(string);
                    Integer numO3 = O(trackFormat, "sample-rate");
                    Integer numO4 = O(trackFormat, "channel-count");
                    Integer numO5 = O(trackFormat, "bitrate");
                    cz czVar = new cz(strL, numO3, num, numO4, (numO5 == null || numO5.intValue() <= 0) ? null : numO5);
                    mediaExtractor.release();
                    return czVar;
                }
            }
            mediaExtractor.release();
            return null;
        } catch (Throwable th) {
            mediaExtractor.release();
            throw th;
        }
    }

    public static final Integer O(MediaFormat mediaFormat, String str) {
        Object tg7Var;
        if (!mediaFormat.containsKey(str)) {
            return null;
        }
        try {
            tg7Var = Integer.valueOf(mediaFormat.getInteger(str));
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        return (Integer) (tg7Var instanceof tg7 ? null : tg7Var);
    }

    public static int P(int i2) {
        x33 x33Var = x33.a;
        float[] fArrP = x33.p(i2);
        return x33.i(fArrP[0], v62.A(fArrP[1], 0.18f, 0.62f), v62.A(fArrP[2], 0.5f, 0.6f));
    }

    public static int Q(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0 || i2 >= 3 || i3 < 0 || i4 >= 19) {
            return -1;
        }
        int i5 = b[i2];
        if (i5 == 44100) {
            return ((i3 % 2) + f[i4]) * 2;
        }
        int i6 = e[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }

    public static final hl3 R() {
        hl3 hl3Var = x;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Bookmark", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(17.0f, 3.0f);
        w86Var.f(7.0f);
        w86Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86Var.n(16.0f);
        w86Var.i(7.0f, -3.0f);
        w86Var.i(7.0f, 3.0f);
        w86Var.m(5.0f);
        w86Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        x = hl3VarD;
        return hl3VarD;
    }

    public static final if1 S(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_compose_view_context);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (if1) weakReference.get();
        }
        return null;
    }

    public static tj0 T(rj0 rj0Var) {
        qj0 qj0Var = new qj0();
        qj0Var.c = new zf7();
        tj0 tj0Var = new tj0(qj0Var);
        qj0Var.b = tj0Var;
        qj0Var.a = rj0Var.getClass();
        try {
            Object objO = rj0Var.o(qj0Var);
            if (objO == null) {
                return tj0Var;
            }
            qj0Var.a = objO;
            return tj0Var;
        } catch (Exception e2) {
            tj0Var.b(e2);
            return tj0Var;
        }
    }

    public static final no7 U(pu9 pu9Var) {
        lo7 lo7Var = new lo7();
        pp1 pp1VarC = pu9Var instanceof d93 ? ((td1) ((d93) pu9Var)).c() : op1.b;
        pp1VarC.getClass();
        return (no7) new aj0(((td1) pu9Var).d(), lo7Var, pp1VarC).z0(dd7.a(no7.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static void V(Canvas canvas, int i2, int i3, gn1 gn1Var) {
        gn1Var.getClass();
        List listY = gn1Var.a;
        if (listY.isEmpty()) {
            listY = r55.Y(-9462584);
        }
        ArrayList arrayList = new ArrayList(3);
        for (int i4 = 0; i4 < 3; i4++) {
            arrayList.add(Integer.valueOf(((Number) listY.get(i4 % listY.size())).intValue()));
        }
        float[] fArr = {0.3f, 0.24f, 0.12f};
        int[] iArr = new int[3];
        for (int i5 = 0; i5 < 3; i5++) {
            x33 x33Var = x33.a;
            float[] fArrP = x33.p(((Number) arrayList.get(i5)).intValue());
            iArr[i5] = x33.i(listY.size() == 1 ? (i5 * 14.0f) + fArrP[0] : fArrP[0], v62.A(fArrP[1], 0.38f, 0.72f), fArr[i5]);
        }
        float f2 = i2;
        float f3 = i3;
        Paint paint = new Paint(4);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new LinearGradient(0.0f, 0.0f, f2 * 0.7f, f3, iArr, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        canvas.drawRect(0.0f, 0.0f, f2, f3, paint);
        float fMax = Math.max(i2, i3) * 0.7f;
        float f4 = f2 * 0.15f;
        float f5 = f3 * 0.1f;
        Paint paint2 = new Paint(5);
        x33 x33Var2 = x33.a;
        paint2.setShader(new RadialGradient(f4, f5, fMax, x33.r(0.1f, -1), x33.r(0.0f, -1), tileMode));
        canvas.drawCircle(f4, f5, fMax, paint2);
    }

    public static final boolean W(lf1 lf1Var) {
        return (((Configuration) ((b33) lf1Var).k(ch.a)).uiMode & 48) == 32;
    }

    public static boolean X(byte[] bArr, int i2, String str) {
        int iNextInt;
        if (bArr.length >= i2 + 4) {
            Iterable iterableN0 = v62.n0(0, 4);
            if ((iterableN0 instanceof Collection) && ((Collection) iterableN0).isEmpty()) {
                return true;
            }
            Iterator it = iterableN0.iterator();
            do {
                os3 os3Var = (os3) it;
                if (!os3Var.Z) {
                    return true;
                }
                iNextInt = os3Var.nextInt();
            } while (bArr[i2 + iNextInt] == ((byte) str.charAt(iNextInt)));
        }
        return false;
    }

    public static final InputConfiguration Y(String str, List list) {
        list.getClass();
        str.getClass();
        if (list.isEmpty()) {
            qi0.p("Call to create InputConfiguration but list of InputConfigData is empty.");
            return null;
        }
        if (list.size() == 1) {
            xq3 xq3Var = (xq3) i81.J0(list);
            return new InputConfiguration(xq3Var.a, xq3Var.b, xq3Var.c);
        }
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xq3 xq3Var2 = (xq3) it.next();
            hb.z();
            arrayList.add(hb.h(xq3Var2.a, xq3Var2.b, str));
        }
        return hb.g(((xq3) i81.J0(list)).c, arrayList);
    }

    public static yy0 Z(Context context, jz0 jz0Var) {
        context.getClass();
        if (!(jz0Var instanceof gz0)) {
            if (!(jz0Var instanceof hz0)) {
                if (jz0Var instanceof iz0) {
                    return null;
                }
                k91.d();
                return null;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(((hz0) jz0Var).a, "r");
            return new yy0(randomAccessFile.length(), new qj((Object) randomAccessFile, (byte) 1), new de(0, randomAccessFile, RandomAccessFile.class, "close", "close()V", 0, (byte) 6));
        }
        gz0 gz0Var = (gz0) jz0Var;
        long j2 = gz0Var.b;
        zy0 zy0Var = new zy0(context, gz0Var.a, j2);
        int i2 = 0;
        Class<zy0> cls = zy0.class;
        return new yy0(j2, new xy0(4, zy0Var, cls, "readAt", "readAt(J[BII)I", i2, (byte) 0), new de(0, zy0Var, cls, "close", "close()V", i2, (byte) 5));
    }

    public static final void a(bq bqVar, lf1 lf1Var, int i2) {
        bqVar.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1378336884);
        int i3 = 2;
        int i4 = (b33Var.i(bqVar) ? 4 : 2) | i2;
        byte b2 = 1;
        byte b3 = 0;
        if (b33Var.S(i4 & 1, (i4 & 3) != 2)) {
            Object objP = b33Var.P();
            ek1 ek1Var = null;
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new b7(i3, ek1Var, b3);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, dj9.a);
            zq5 zq5VarN = m52.n(p50.d, b33Var);
            k50 k50Var = (k50) zq5VarN.getValue();
            int i5 = i4 & 14;
            boolean zG = b33Var.g(zq5VarN) | (i5 == 4 || b33Var.i(bqVar));
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new c7(zq5VarN, bqVar, ek1Var, b3);
                b33Var.k0(objP2);
            }
            mj7.W(b33Var, (v13) objP2, k50Var);
            u6 u6Var = u6.a;
            q6 q6VarB = u6.b();
            if (q6VarB instanceof o6) {
                b33Var.b0(-1731806566);
                boolean zI = (i5 == 4 || b33Var.i(bqVar)) | b33Var.i(q6VarB);
                Object objP3 = b33Var.P();
                if (zI || objP3 == zh0Var) {
                    objP3 = new r4(bqVar, (o6) q6VarB, b2);
                    b33Var.k0(objP3);
                }
                f13 f13Var = (f13) objP3;
                Object objP4 = b33Var.P();
                if (objP4 == zh0Var) {
                    objP4 = new w6(b3);
                    b33Var.k0(objP4);
                }
                b(f13Var, (f13) objP4, b33Var, 48);
                b33Var.q(false);
            } else if (q6VarB instanceof p6) {
                b33Var.b0(-2146245053);
                p6 p6Var = (p6) q6VarB;
                boolean zG2 = b33Var.g(p6Var);
                Object objP5 = b33Var.P();
                if (zG2 || objP5 == zh0Var) {
                    objP5 = new x6(p6Var, b3);
                    b33Var.k0(objP5);
                }
                f13 f13Var2 = (f13) objP5;
                c0a.e(bqVar, rn9.X, f13Var2, f13Var2, b33Var, 56 | i5);
                b33Var.q(false);
            } else {
                if (q6VarB != null) {
                    throw yf9.c(b33Var, -1731808492, false);
                }
                b33Var.b0(-2146056108);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new y6(bqVar, i2, b3);
        }
    }

    public static final ll5 a0(ll5 ll5Var, h13 h13Var) {
        return ll5Var.c(new jy5(h13Var));
    }

    public static final void b(f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        int i3;
        f13 f13Var3;
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-947644514);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.i(f13Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(f13Var2) ? 32 : 16;
        }
        byte b2 = 0;
        byte b3 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            f13Var3 = f13Var2;
            w02.d(f13Var3, false, false, false, 0.0f, 0.0f, false, rw.Y(-1606524632, new z6(b33Var.k(i89.a), (Object) f13Var, (Object) f13Var2, b2), b33Var), b33Var, ((i3 >> 3) & 14) | 12582912, 126);
        } else {
            f13Var3 = f13Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(f13Var, f13Var3, i2, b3);
        }
    }

    public static final ll5 b0(ll5 ll5Var, float f2, float f3) {
        return ll5Var.c(new ey5(f2, f3));
    }

    public static final void c(bq bqVar, Uri uri, f13 f13Var, lf1 lf1Var, int i2) {
        Uri uri2;
        zq5 zq5Var;
        Object a60Var;
        Object unVar;
        zq5 zq5Var2;
        f13 f13Var2;
        bqVar.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1540267957);
        int i3 = i2 | (b33Var.i(bqVar) ? 4 : 2) | (b33Var.i(uri) ? 32 : 16);
        boolean z2 = true;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Object obj = (Context) b33Var.k(ch.b);
            Object objP = b33Var.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            im1 im1Var = (im1) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj2) {
                objP2 = rr5.a(0.0f);
                b33Var.k0(objP2);
            }
            um umVar = (um) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj2) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var.k0(objP3);
            }
            zq5 zq5Var3 = (zq5) objP3;
            zq5 zq5VarT = n62.T(f13Var, b33Var);
            Object objP4 = b33Var.P();
            if (objP4 == obj2) {
                objP4 = n62.N(null);
                b33Var.k0(objP4);
            }
            zq5 zq5Var4 = (zq5) objP4;
            boolean zI = b33Var.i(im1Var) | b33Var.i(umVar) | b33Var.g(zq5VarT);
            Object objP5 = b33Var.P();
            if (zI || objP5 == obj2) {
                zq5Var = zq5Var4;
                a60Var = new a60(im1Var, zq5Var3, umVar, zq5VarT, (byte) 0);
                b33Var.k0(a60Var);
            } else {
                a60Var = objP5;
                zq5Var = zq5Var4;
            }
            f13 f13Var3 = (f13) a60Var;
            Object objP6 = b33Var.P();
            if (objP6 == obj2) {
                objP6 = new q8(zq5Var, (byte) 7);
                b33Var.k0(objP6);
            }
            mj7.R(dj9.a, (h13) objP6, b33Var);
            boolean zI2 = b33Var.i(umVar);
            if ((i3 & 14) != 4 && !b33Var.i(bqVar)) {
                z2 = false;
            }
            boolean zI3 = zI2 | z2 | b33Var.i(uri) | b33Var.i(obj) | b33Var.g(f13Var3);
            Object objP7 = b33Var.P();
            if (zI3 || objP7 == obj2) {
                zq5Var2 = zq5Var;
                f13Var2 = f13Var3;
                uri2 = uri;
                unVar = new un((Object) zq5Var2, obj, (Object) f13Var2, (Object) umVar, (Object) bqVar, (Object) uri2, (ek1) null, (byte) 2);
                b33Var.k0(unVar);
            } else {
                unVar = objP7;
                zq5Var2 = zq5Var;
                f13Var2 = f13Var3;
                uri2 = uri;
            }
            mj7.W(b33Var, (v13) unVar, uri2);
            zq5 zq5Var5 = zq5Var2;
            f13 f13Var4 = f13Var2;
            bi1.a(f13Var4, new h22(false, false, false, false, 4069), rw.Y(1612448290, new k60(f13Var4, zq5Var5, umVar, bqVar, zq5Var3), b33Var), b33Var, 432);
        } else {
            uri2 = uri;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 8, i2, (Object) bqVar, (Object) uri2, (Object) f13Var);
        }
    }

    public static ll5 c0(ll5 ll5Var, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        return b0(ll5Var, f2, f3);
    }

    public static final void d(String str, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1794893452);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.j0(l68.f(il5.b, 1.0f), 32.0f, 160.0f, 32.0f, 0.0f, 8), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).d, b33Var, i3 & 14, 0, 130040);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 11, i2, str);
        }
    }

    public static final yq3 d0(int i2, h13 h13Var, String str, String str2) {
        char cCharAt = str.charAt(i2);
        if (((Boolean) h13Var.b(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return e0(str, "Expected " + str2 + ", but got '" + cCharAt + "' at position " + i2);
    }

    public static final void e(final long j2, final float f2, lf1 lf1Var, final int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(768636575);
        int i3 = (b33Var.f(j2) ? 4 : 2) | i2 | (b33Var.d(f2) ? 32 : 16);
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            mp2 mp2Var = l68.c;
            boolean z2 = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objP = b33Var.P();
            if (z2 || objP == kf1.a) {
                objP = new c60(j2, f2, b2);
                b33Var.k0(objP);
            }
            d6.j(b33Var, y06.L(mp2Var, (h13) objP));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(j2, f2, i2) { // from class: f60
                public final /* synthetic */ long X;
                public final /* synthetic */ float Y;

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    sg0.e(this.X, this.Y, (lf1) obj, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static final yq3 e0(String str, String str2) {
        return new yq3(str2 + " when parsing an Instant from \"" + q0(64, str) + '\"', str, (byte) 27);
    }

    public static final void f(lo1 lo1Var, boolean z2, boolean z3, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        boolean z4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-781036520);
        int i3 = i2 | (b33Var.g(lo1Var) ? 4 : 2) | (b33Var.h(z2) ? 32 : 16) | (b33Var.h(z3) ? 256 : 128) | (b33Var.i(f13Var) ? 2048 : 1024) | (b33Var.i(f13Var2) ? 16384 : 8192);
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            vm vmVarB = wm.b(z3 ? 1.0f : 0.0f, rw.h0(150, 0, null, 6), "crash-bar-line", b33Var, 3120, 20);
            il5 il5Var = il5.b;
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            vs vsVar = rw.e;
            lb0 lb0Var = t.v0;
            ka1 ka1VarA = ia1.a(vsVar, lb0Var, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF);
            ff1.l.getClass();
            b33Var.e0();
            boolean z5 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z5) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            ll5 ll5VarH = l68.h(l68.f(il5Var, 1.0f), 1.0f);
            boolean zG = b33Var.g(vmVarB);
            Object objP = b33Var.P();
            byte b2 = 3;
            if (zG || objP == kf1.a) {
                objP = new lq(vmVarB, b2);
                b33Var.k0(objP);
            }
            de0.a(bi1.h(yd5.C(ll5VarH, (h13) objP), lo1Var.g, oz.z), b33Var, 0);
            ll5 ll5VarF2 = l68.f(il5Var, 1.0f);
            b85 b85VarC = de0.c(t.k0, false);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF2);
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var, b85VarC);
            nl8.B(b33Var, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            ll5 ll5VarI0 = rr5.i0(l68.f(l68.q(il5Var, 0.0f, 520.0f, 1), 1.0f), 24.0f, 12.0f, 24.0f, 12.0f);
            if (z2) {
                b33Var.b0(952223444);
                el7 el7VarA = cl7.a(new ys(12.0f, true, new qi0((byte) 6)), t.s0, b33Var, 6);
                int iHashCode3 = Long.hashCode(b33Var.U);
                sb6 sb6VarM3 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarI0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, el7VarA);
                nl8.B(b33Var, ne1Var2, sb6VarM3);
                fo0.t(iHashCode3, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB3);
                String strI = un9.i(R.string.look_crash_share, b33Var);
                long j2 = lo1Var.e;
                b33Var = b33Var;
                long j3 = lo1Var.b;
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                g(strI, j2, j3, f13Var2, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), b33Var, (i3 >> 3) & 7168);
                String strI2 = un9.i(R.string.crash_reopen, b33Var);
                long j4 = lo1Var.b;
                long j5 = lo1Var.a;
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                z4 = true;
                g(strI2, j4, j5, f13Var, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), b33Var, i3 & 7168);
                b33Var.q(true);
                b33Var.q(false);
            } else {
                b33Var.b0(952581835);
                ka1 ka1VarA2 = ia1.a(new ys(10.0f, true, new qi0((byte) 6)), lb0Var, b33Var, 6);
                int iHashCode4 = Long.hashCode(b33Var.U);
                sb6 sb6VarM4 = b33Var.m();
                ll5 ll5VarB4 = bi1.B(b33Var, ll5VarI0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var, ka1VarA2);
                nl8.B(b33Var, ne1Var2, sb6VarM4);
                fo0.t(iHashCode4, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB4);
                b33Var = b33Var;
                g(un9.i(R.string.crash_reopen, b33Var), lo1Var.b, lo1Var.a, f13Var, l68.f(il5Var, 1.0f), b33Var, (i3 & 7168) | 24576);
                g(un9.i(R.string.look_crash_share, b33Var), lo1Var.e, lo1Var.b, f13Var2, l68.f(il5Var, 1.0f), b33Var, ((i3 >> 3) & 7168) | 24576);
                z4 = true;
                b33Var.q(true);
                b33Var.q(false);
            }
            b33Var.q(z4);
            b33Var.q(z4);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new uq(lo1Var, z2, z3, f13Var, f13Var2, i2);
        }
    }

    public static final int f0(int i2, String str) {
        return (str.charAt(i2 + 1) - '0') + ((str.charAt(i2) - '0') * 10);
    }

    public static final void g(final String str, final long j2, final long j3, final f13 f13Var, final ll5 ll5Var, lf1 lf1Var, final int i2) {
        int i3;
        f13 f13Var2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1498989728);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.f(j2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.f(j3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            f13Var2 = f13Var;
            i3 |= b33Var.i(f13Var2) ? 2048 : 1024;
        } else {
            f13Var2 = f13Var;
        }
        if ((i2 & 24576) == 0) {
            i3 |= b33Var.g(ll5Var) ? 16384 : 8192;
        }
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            ll5 ll5VarG0 = rr5.g0(eh9.Y(bi1.h(rr5.B(l68.j(E(ll5Var, aq5Var, b33Var, ((i3 >> 12) & 14) | 48, 2), 52.0f, 0.0f, 2), hk7.b(14.0f)), j2, oz.z), aq5Var, null, false, null, new zi7(0), f13Var2, 12), 16.0f, 12.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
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
            z69.b(str, null, j3, 0L, null, 0L, null, 0L, 0, false, 0, 0, new b89(0L, hk8.h(16), ax2.k0, null, 0L, null, 3, hk8.h(22), null, 16613369), b33Var, i3 & 910, 0, 131066);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: cp1
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    sg0.g(str, j2, j3, f13Var, ll5Var, (lf1) obj, o42.t0(i2 | 1));
                    return dj9.a;
                }
            };
        }
    }

    public static final int g0(int i2, byte[] bArr) {
        return ((bArr[i2 + 1] & 255) << 8) | (bArr[i2] & 255);
    }

    public static final void h(lo1 lo1Var, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        f13 f13Var2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1034504347);
        int i3 = (b33Var2.g(lo1Var) ? 4 : 2) | i2 | (b33Var2.i(f13Var) ? 32 : 16);
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            il5 il5Var = il5.b;
            ll5 ll5VarH = l68.h(l68.f(il5Var, 1.0f), 56.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarH);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z2 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z2) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            Object objP = b33Var2.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP;
            ll5 ll5VarY = eh9.Y(E(l68.m(rr5.j0(pe0.a.a(il5Var, t.o0), 0.0f, 0.0f, 4.0f, 0.0f, 11), 48.0f), aq5Var, b33Var2, 432, 0), aq5Var, null, false, null, new zi7(0), f13Var, 12);
            nb0 nb0Var = t.n0;
            b85 b85VarC2 = de0.c(nb0Var, false);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarY);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, b85VarC2);
            nl8.B(b33Var2, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB2);
            ll5 ll5VarH2 = bi1.h(l68.m(il5Var, 32.0f), lo1Var.e, hk7.a);
            b85 b85VarC3 = de0.c(nb0Var, false);
            int iHashCode3 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM3 = b33Var2.m();
            ll5 ll5VarB3 = bi1.B(b33Var2, ll5VarH2);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, b85VarC3);
            nl8.B(b33Var2, ne1Var2, sb6VarM3);
            fo0.t(iHashCode3, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB3);
            b33Var = b33Var2;
            f13Var2 = f13Var;
            fi3.a(tq1.e, un9.i(R.string.close, b33Var2), l68.m(il5Var, 18.0f), lo1Var.b, b33Var, 384, 0);
            u06.w(b33Var, true, true, true);
        } else {
            b33Var = b33Var2;
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new i(lo1Var, f13Var2, i2, (byte) 27);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h0(pz1 pz1Var, ed1 ed1Var) {
        pz1Var.getClass();
        ed1Var.getClass();
        ((g24) pz1Var).n0(new p70((Object) pz1Var, (Object) ed1Var, (byte) 18));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x030e  */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(String str, boolean z2, f13 f13Var, lo1 lo1Var, lf1 lf1Var, int i2) {
        zh0 zh0Var;
        ?? r10;
        hl3 hl3VarD;
        boolean zG;
        Object objP;
        byte b2;
        String str2 = str;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1888551336);
        int i3 = i2 | (b33Var.g(str2) ? 4 : 2) | (b33Var.h(z2) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128) | (b33Var.g(lo1Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            fk7 fk7VarB = hk7.b(16.0f);
            String strI = un9.i(R.string.crash_details_expanded, b33Var);
            String strI2 = un9.i(R.string.crash_details_collapsed, b33Var);
            il5 il5Var = il5.b;
            ll5 ll5VarB = rr5.B(l68.f(il5Var, 1.0f), fk7VarB);
            long j2 = lo1Var.d;
            bf3 bf3Var = oz.z;
            ll5 ll5VarH = bi1.h(ll5VarB, j2, bf3Var);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            boolean z3 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z3) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB2);
            Object objP2 = b33Var.P();
            zh0 zh0Var2 = kf1.a;
            if (objP2 == zh0Var2) {
                objP2 = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP2;
            zq5 zq5VarO = w22.o(aq5Var, b33Var, 6);
            vm vmVarB = wm.b(z2 ? 90.0f : 0.0f, rw.f0(1.0f, 1500.0f, null, 4), "crash-chevron", b33Var, 3120, 20);
            ll5 ll5VarH2 = bi1.h(l68.j(l68.f(il5Var, 1.0f), 52.0f, 0.0f, 2), ((Boolean) zq5VarO.getValue()).booleanValue() ? lo1Var.h : 0L, bf3Var);
            int i4 = i3 & 112;
            boolean zG2 = (i4 == 32) | b33Var.g(strI) | b33Var.g(strI2);
            Object objP3 = b33Var.P();
            if (zG2) {
                zh0Var = zh0Var2;
            } else {
                zh0Var = zh0Var2;
                if (objP3 != zh0Var) {
                    r10 = 0;
                }
                ll5 ll5VarG0 = rr5.g0(eh9.Y(nw7.b(ll5VarH2, r10, (h13) objP3), aq5Var, null, false, null, new zi7(r10), f13Var, 12), 16.0f, 8.0f);
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB3 = bi1.B(b33Var, ll5VarG0);
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.n0();
                } else {
                    b33Var.l(do3Var);
                }
                nl8.B(b33Var, ne1Var, el7VarA);
                nl8.B(b33Var, ne1Var2, sb6VarM2);
                fo0.t(iHashCode2, b33Var, ne1Var3, b33Var);
                nl8.B(b33Var, ne1Var4, ll5VarB3);
                zh0 zh0Var3 = zh0Var;
                z69.b(un9.i(!z2 ? R.string.crash_details_hide : R.string.crash_details_show, b33Var), new e84(1.0f, true), lo1Var.b, 0L, null, 0L, null, 0L, 0, false, 0, 0, new b89(0L, hk8.h(16), null, null, 0L, null, 0, hk8.h(22), null, 16646141), b33Var, 0, 12582912, 131064);
                b33Var = b33Var;
                hl3VarD = oz.A;
                if (hl3VarD == null) {
                    gl3 gl3Var = new gl3("Rounded.ChevronRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    nb8 nb8Var = new nb8(-72057594037927936L);
                    w86 w86VarD = yf9.d(9.29f, 6.71f);
                    w86VarD.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    w86VarD.h(13.17f, 12.0f);
                    w86VarD.i(-3.88f, 3.88f);
                    w86VarD.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                    w86VarD.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                    w86VarD.i(4.59f, -4.59f);
                    w86VarD.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                    w86VarD.h(10.7f, 6.7f);
                    w86VarD.e(-0.38f, -0.38f, -1.02f, -0.38f, -1.41f, 0.01f);
                    w86VarD.c();
                    gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
                    hl3VarD = gl3Var.d();
                    oz.A = hl3VarD;
                }
                long j3 = lo1Var.c;
                ll5 ll5VarM = l68.m(il5Var, 22.0f);
                zG = b33Var.g(vmVarB);
                objP = b33Var.P();
                if (!zG || objP == zh0Var3) {
                    b2 = 4;
                    objP = new lq(vmVarB, b2);
                    b33Var.k0(objP);
                } else {
                    b2 = 4;
                }
                fi3.a(hl3VarD, null, yd5.C(ll5VarM, (h13) objP), j3, b33Var, 48, 0);
                b33Var.q(true);
                str2 = str;
                mj7.I(z2, null, qf2.b(rw.f0(1.0f, 400.0f, null, b2), 14).a(qf2.c(rw.h0(200, 0, null, 6), 0.0f, 2)), qf2.g(rw.f0(1.0f, 400.0f, null, b2), 14).a(qf2.d(rw.h0(120, 0, null, 6), 0.0f, 2)), null, rw.Y(237463498, new w(lo1Var, str2, (byte) 10), b33Var), b33Var, 1600518 | i4);
                b33Var.q(true);
            }
            r10 = 0;
            objP3 = new yo1(z2, (Object) strI, (Object) strI2, (byte) (0 == true ? 1 : 0));
            b33Var.k0(objP3);
            ll5 ll5VarG02 = rr5.g0(eh9.Y(nw7.b(ll5VarH2, r10, (h13) objP3), aq5Var, null, false, null, new zi7(r10), f13Var, 12), 16.0f, 8.0f);
            el7 el7VarA2 = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode22 = Long.hashCode(b33Var.U);
            sb6 sb6VarM22 = b33Var.m();
            ll5 ll5VarB32 = bi1.B(b33Var, ll5VarG02);
            b33Var.e0();
            if (b33Var.T) {
            }
            nl8.B(b33Var, ne1Var, el7VarA2);
            nl8.B(b33Var, ne1Var2, sb6VarM22);
            fo0.t(iHashCode22, b33Var, ne1Var3, b33Var);
            nl8.B(b33Var, ne1Var4, ll5VarB32);
            zh0 zh0Var32 = zh0Var;
            z69.b(un9.i(!z2 ? R.string.crash_details_hide : R.string.crash_details_show, b33Var), new e84(1.0f, true), lo1Var.b, 0L, null, 0L, null, 0L, 0, false, 0, 0, new b89(0L, hk8.h(16), null, null, 0L, null, 0, hk8.h(22), null, 16646141), b33Var, 0, 12582912, 131064);
            b33Var = b33Var;
            hl3VarD = oz.A;
            if (hl3VarD == null) {
            }
            long j32 = lo1Var.c;
            ll5 ll5VarM2 = l68.m(il5Var, 22.0f);
            zG = b33Var.g(vmVarB);
            objP = b33Var.P();
            if (zG) {
                b2 = 4;
                objP = new lq(vmVarB, b2);
                b33Var.k0(objP);
                fi3.a(hl3VarD, null, yd5.C(ll5VarM2, (h13) objP), j32, b33Var, 48, 0);
                b33Var.q(true);
                str2 = str;
                mj7.I(z2, null, qf2.b(rw.f0(1.0f, 400.0f, null, b2), 14).a(qf2.c(rw.h0(200, 0, null, 6), 0.0f, 2)), qf2.g(rw.f0(1.0f, 400.0f, null, b2), 14).a(qf2.d(rw.h0(120, 0, null, 6), 0.0f, 2)), null, rw.Y(237463498, new w(lo1Var, str2, (byte) 10), b33Var), b33Var, 1600518 | i4);
                b33Var.q(true);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zo1((byte) 0, i2, f13Var, (Object) str2, (Object) lo1Var, z2);
        }
    }

    public static cz i0(Context context, String str, Long l2, Integer num) {
        Object tg7Var;
        Object tg7Var2;
        context.getClass();
        Uri uriFromFile = Uri.parse(str);
        if (uriFromFile.getScheme() == null) {
            uriFromFile = Uri.fromFile(new File(str));
        }
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriFromFile);
            if (inputStreamOpenInputStream != null) {
                try {
                    tg7Var = k0(inputStreamOpenInputStream);
                    inputStreamOpenInputStream.close();
                } finally {
                }
            } else {
                tg7Var = null;
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        cz czVar = (cz) tg7Var;
        Integer numValueOf = (l2 == null || l2.longValue() <= 0 || num == null || num.intValue() <= 0) ? null : Integer.valueOf((int) ((l2.longValue() * 8) / num.intValue()));
        if (czVar != null) {
            Integer num2 = czVar.e;
            if (num2 != null) {
                numValueOf = num2;
            }
            return cz.a(czVar, numValueOf);
        }
        try {
            uriFromFile.getClass();
            tg7Var2 = N(context, uriFromFile);
        } catch (Throwable th2) {
            tg7Var2 = new tg7(th2);
        }
        if (tg7Var2 instanceof tg7) {
            tg7Var2 = null;
        }
        cz czVar2 = (cz) tg7Var2;
        if (czVar2 == null) {
            return null;
        }
        Integer num3 = czVar2.e;
        if (num3 != null) {
            numValueOf = num3;
        }
        return cz.a(czVar2, numValueOf);
    }

    public static final void j(int i2, lf1 lf1Var, boolean z2) {
        Object tg7Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1715589067);
        int i3 = (b33Var.h(z2) ? 4 : 2) | i2;
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            boolean zG = b33Var.g(context);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                try {
                    Drawable drawable = context.getDrawable(R.drawable.brand_tile);
                    tg7Var = drawable != null ? drawable.mutate() : null;
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                objP = (Drawable) (tg7Var instanceof tg7 ? null : tg7Var);
                b33Var.k0(objP);
            }
            Drawable drawable2 = (Drawable) objP;
            ll5 ll5VarM = l68.m(il5.b, 72.0f);
            boolean zI = b33Var.i(drawable2) | ((i3 & 14) == 4);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new e60((Object) drawable2, z2, (byte) 3);
                b33Var.k0(objP2);
            }
            l80.a(ll5VarM, (h13) objP2, b33Var, 6);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ap1(z2, i2, b2);
        }
    }

    public static byte[] j0(InputStream inputStream, int i2) throws IOException {
        int i3 = 0;
        if (i2 <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i2];
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 < 0) {
                return null;
            }
            i3 += i4;
        }
        return bArr;
    }

    public static final void k(final String str, final mp1 mp1Var, final boolean z2, final boolean z3, final h13 h13Var, final f13 f13Var, final f13 f13Var2, final f13 f13Var3, final f13 f13Var4, lf1 lf1Var, final int i2) {
        byte b2;
        mp1Var.getClass();
        h13Var.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        f13Var3.getClass();
        f13Var4.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(444658182);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.e(mp1Var.ordinal()) ? 32 : 16) | (b33Var.h(z2) ? 256 : 128) | (b33Var.h(z3) ? 2048 : 1024) | (b33Var.i(h13Var) ? 16384 : 8192) | (b33Var.i(f13Var) ? 131072 : 65536) | (b33Var.i(f13Var2) ? 1048576 : 524288) | (b33Var.i(f13Var3) ? 8388608 : 4194304) | (b33Var.i(f13Var4) ? 67108864 : 33554432);
        if (b33Var.S(i3 & 1, (38347923 & i3) != 38347922)) {
            boolean zW = W(b33Var);
            boolean zH = b33Var.h(zW);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (zH || objP == obj) {
                objP = new lo1(zW);
                b33Var.k0(objP);
            }
            lo1 lo1Var = (lo1) objP;
            Object[] objArr = new Object[0];
            Object objP2 = b33Var.P();
            byte b3 = 3;
            if (objP2 == obj) {
                objP2 = new un1(b3);
                b33Var.k0(objP2);
            }
            zq5 zq5Var = (zq5) f72.T(objArr, (f13) objP2, b33Var, 48);
            lq7 lq7VarE = st3.E(b33Var);
            Boolean bool = (Boolean) zq5Var.getValue();
            bool.getClass();
            boolean zG = b33Var.g(zq5Var) | b33Var.g(lq7VarE);
            Object objP3 = b33Var.P();
            if (zG || objP3 == obj) {
                objP3 = new kh1(zq5Var, lq7VarE, null, (byte) 5);
                b33Var.k0(objP3);
            }
            mj7.W(b33Var, (v13) objP3, bool);
            byte b4 = 1;
            st3.c(bi1.h(l68.c, lo1Var.a, oz.z), null, rw.Y(2137013616, new dp1(lo1Var, f13Var2, lq7VarE, f13Var3, f13Var4, zW, mp1Var, f13Var, z2, str, zq5Var), b33Var), b33Var, 3072, 6);
            if (z3) {
                b33Var.b0(1136200255);
                String strI = un9.i(R.string.crash_ask_title, b33Var);
                String strI2 = un9.i(R.string.crash_ask_message, b33Var);
                String strI3 = un9.i(R.string.crash_ask_send, b33Var);
                int i4 = i3 & 57344;
                boolean z4 = i4 == 16384;
                Object objP4 = b33Var.P();
                if (z4 || objP4 == obj) {
                    objP4 = new ep1(h13Var, (byte) 0);
                    b33Var.k0(objP4);
                }
                co1 co1Var = new co1(strI3, (f13) objP4, 4);
                String strI4 = un9.i(R.string.crash_ask_always, b33Var);
                boolean z5 = i4 == 16384;
                Object objP5 = b33Var.P();
                if (z5 || objP5 == obj) {
                    objP5 = new ep1(h13Var, b4);
                    b33Var.k0(objP5);
                }
                co1 co1Var2 = new co1(strI4, (f13) objP5, 6);
                String strI5 = un9.i(R.string.crash_ask_no, b33Var);
                boolean z6 = i4 == 16384;
                Object objP6 = b33Var.P();
                if (z6 || objP6 == obj) {
                    b2 = 2;
                    objP6 = new ep1(h13Var, b2);
                    b33Var.k0(objP6);
                } else {
                    b2 = 2;
                }
                List listZ = r55.Z(co1Var, co1Var2, new co1(strI5, (f13) objP6, b2));
                long j2 = lo1Var.b;
                boolean z7 = i4 == 16384;
                Object objP7 = b33Var.P();
                if (z7 || objP7 == obj) {
                    objP7 = new ep1(h13Var, (byte) 3);
                    b33Var.k0(objP7);
                }
                k75.g(strI, strI2, listZ, zW, j2, (f13) objP7, b33Var, 0);
                b33Var = b33Var;
                b33Var.q(false);
            } else {
                b33Var.b0(1136812412);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(str, mp1Var, z2, z3, h13Var, f13Var, f13Var2, f13Var3, f13Var4, i2) { // from class: fp1
                public final /* synthetic */ String X;
                public final /* synthetic */ mp1 Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ boolean h0;
                public final /* synthetic */ h13 i0;
                public final /* synthetic */ f13 j0;
                public final /* synthetic */ f13 k0;
                public final /* synthetic */ f13 l0;
                public final /* synthetic */ f13 m0;

                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT0 = o42.t0(1);
                    sg0.k(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, (lf1) obj2, iT0);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064 A[PHI: r2
      0x0064: PHI (r2v1 byte[]) = (r2v0 byte[]), (r2v0 byte[]), (r2v0 byte[]), (r2v21 byte[]) binds: [B:6:0x001d, B:8:0x0023, B:10:0x0029, B:22:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static cz k0(InputStream inputStream) throws IOException {
        byte[] bArrJ0;
        byte[] bArrJ02;
        byte[] bArrJ03 = j0(inputStream, 4);
        if (bArrJ03 != null) {
            char c2 = 5;
            char c3 = 7;
            if (bArrJ03[0] == 73 && bArrJ03[1] == 68 && bArrJ03[2] == 51) {
                byte[] bArrJ04 = j0(inputStream, 6);
                if (bArrJ04 != null) {
                    if (n0(inputStream, (((bArrJ04[2] & 127) << 21) | ((bArrJ04[3] & 127) << 14) | ((bArrJ04[4] & 127) << 7) | (bArrJ04[5] & 127)) + ((bArrJ04[1] & 16) != 0 ? 10 : 0)) && (bArrJ03 = j0(inputStream, 4)) != null) {
                    }
                }
            } else if (X(bArrJ03, 0, "fLaC")) {
                byte[] bArrJ05 = j0(inputStream, 38);
                if (bArrJ05 != null && bArrJ05.length >= 22 && (bArrJ05[0] & 127) == 0) {
                    int i2 = ((bArrJ05[14] & 255) << 12) | ((bArrJ05[15] & 255) << 4);
                    byte b2 = bArrJ05[16];
                    int i3 = b2 & 255;
                    int i4 = i2 | (i3 >> 4);
                    int i5 = ((i3 >> 1) & 7) + 1;
                    int i6 = (((bArrJ05[17] & 255) >> 4) | ((b2 & 1) << 4)) + 1;
                    if (i4 > 0) {
                        return new cz("FLAC", Integer.valueOf(i4), Integer.valueOf(i6), Integer.valueOf(i5), null);
                    }
                }
            } else if (X(bArrJ03, 0, "RIFF") && (bArrJ0 = j0(inputStream, 8)) != null && X(bArrJ0, 4, "WAVE")) {
                int i7 = 0;
                while (true) {
                    if (i7 >= 64 || (bArrJ02 = j0(inputStream, 8)) == null) {
                        break;
                    }
                    char c4 = c2;
                    char c5 = c3;
                    long j2 = (bArrJ02[4] & 255) | ((bArrJ02[c4] & 255) << 8) | ((bArrJ02[6] & 255) << 16) | ((bArrJ02[c5] & 255) << 24);
                    if (X(bArrJ02, 0, "fmt ")) {
                        byte[] bArrJ06 = j0(inputStream, 16);
                        if (bArrJ06 != null) {
                            int iG0 = g0(0, bArrJ06);
                            int iG02 = g0(2, bArrJ06);
                            int iG03 = g0(4, bArrJ06) | (g0(6, bArrJ06) << 16);
                            int iG04 = g0(8, bArrJ06) | (g0(10, bArrJ06) << 16);
                            int iG05 = g0(14, bArrJ06);
                            String str = iG0 == 3 ? "WAV (float)" : "WAV";
                            Integer numValueOf = iG03 > 0 ? Integer.valueOf(iG03) : null;
                            Integer numValueOf2 = iG05 > 0 ? Integer.valueOf(iG05) : null;
                            int i8 = (int) (iG04 * 8);
                            return new cz(str, numValueOf, numValueOf2, iG02 > 0 ? Integer.valueOf(iG02) : null, i8 > 0 ? Integer.valueOf(i8) : null);
                        }
                    } else {
                        if (!n0(inputStream, j2 + (j2 & 1))) {
                            break;
                        }
                        i7++;
                        c2 = c4;
                        c3 = c5;
                    }
                }
            }
        }
        return null;
    }

    public static final void l(mp1 mp1Var, lo1 lo1Var, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1687529805);
        int i3 = i2 | (b33Var.e(mp1Var.ordinal()) ? 4 : 2) | (b33Var.g(lo1Var) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128);
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            ll5 ll5VarJ = l68.j(l68.f(il5.b, 1.0f), 24.0f, 0.0f, 2);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new nj1((byte) 17);
                b33Var.k0(objP);
            }
            ll5 ll5VarB = nw7.b(ll5VarJ, true, (h13) objP);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarB);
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
            nl8.B(b33Var, t.M0, ll5VarB2);
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new nj1((byte) 18);
                b33Var.k0(objP2);
            }
            y76.b(mp1Var, null, (h13) objP2, null, "crash-status", null, rw.Y(1416699866, new n71(f13Var, lo1Var, b2), b33Var), b33Var, (i3 & 14) | 1597824, 42);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 14, i2, (Object) mp1Var, (Object) lo1Var, (Object) f13Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Boolean l0(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        Context context = (Context) b33Var.k(ch.b);
        zq5 zq5VarN = m52.n(b8.d, b33Var);
        zq5 zq5VarN2 = m52.n(fb8.d, b33Var);
        Boolean bool = Boolean.FALSE;
        boolean zI = b33Var.i(context);
        Object objP = b33Var.P();
        boolean z2 = false;
        z2 = false;
        z2 = false;
        Object[] objArr = 0;
        if (zI || objP == kf1.a) {
            objP = new d7((Object) context, (ek1) (objArr == true ? 1 : 0), z2 ? (byte) 1 : (byte) 0);
            b33Var.k0(objP);
        }
        if (!((Boolean) i52.O(b33Var, (v13) objP, bool).getValue()).booleanValue()) {
            return null;
        }
        q7 q7Var = (q7) zq5VarN.getValue();
        String str = q7Var != null ? q7Var.a : null;
        hb8 hb8Var = (hb8) zq5VarN2.getValue();
        String str2 = hb8Var != null ? hb8Var.a : null;
        if (str != null && !rp8.e0(str) && str.equals(str2)) {
            z2 = true;
        }
        return Boolean.valueOf(z2);
    }

    public static final x02 m(Context context) {
        float f2 = context.getResources().getConfiguration().fontScale;
        float f3 = context.getResources().getDisplayMetrics().density;
        tw2 tw2VarA = uw2.a(f2);
        if (tw2VarA == null) {
            tw2VarA = new dj4(f2);
        }
        return new x02(f3, f2, tw2VarA);
    }

    public static final Boolean m0(yq yqVar, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        Context context = (Context) b33Var.k(ch.b);
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = mj7.s0(b33Var);
            b33Var.k0(objP);
        }
        im1 im1Var = (im1) objP;
        Object objP2 = b33Var.P();
        ek1 ek1Var = null;
        if (objP2 == zh0Var) {
            objP2 = n62.N(null);
            b33Var.k0(objP2);
        }
        zq5 zq5Var = (zq5) objP2;
        boolean zI = b33Var.i(context);
        Object objP3 = b33Var.P();
        byte b2 = 0;
        if (zI || objP3 == zh0Var) {
            objP3 = new e7(context, zq5Var, ek1Var, b2);
            b33Var.k0(objP3);
        }
        mj7.W(b33Var, (v13) objP3, dj9.a);
        Boolean boolL0 = l0(b33Var);
        boolean zG = b33Var.g(boolL0);
        Object objP4 = b33Var.P();
        if (zG || objP4 == zh0Var) {
            objP4 = new f7(boolL0, zq5Var, ek1Var, b2);
            b33Var.k0(objP4);
        }
        mj7.W(b33Var, (v13) objP4, boolL0);
        if (tt3.o0((Boolean) zq5Var.getValue(), Boolean.FALSE)) {
            b33Var.b0(-277509412);
            boolean zI2 = b33Var.i(context) | b33Var.i(im1Var);
            Object objP5 = b33Var.P();
            if (zI2 || objP5 == zh0Var) {
                objP5 = new v6(context, zq5Var, im1Var);
                b33Var.k0(objP5);
            }
            b((f13) objP5, yqVar, b33Var, 0);
            b33Var.q(false);
        } else {
            b33Var.b0(-277155764);
            b33Var.q(false);
        }
        return (Boolean) zq5Var.getValue();
    }

    public static final void n(String str, boolean z2, boolean z3, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-893626226);
        byte b2 = 2;
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.h(z3) ? 256 : 128) | (b33Var.i(f13Var) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            zq5 zq5VarO = w22.o(aq5Var, b33Var, 6);
            float f2 = 0.35f;
            if (z3 && !((Boolean) zq5VarO.getValue()).booleanValue()) {
                f2 = 1.0f;
            }
            vm vmVarB = wm.b(f2, rw.h0(((Boolean) zq5VarO.getValue()).booleanValue() ? 40 : 200, 0, null, 6), "press", b33Var, 3072, 20);
            zi7 zi7Var = new zi7(0);
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(eh9.Y(il5Var, aq5Var, null, z3, null, zi7Var, f13Var, 8), 16.0f, 11.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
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
            b89 b89VarP = y32.p(z2, b33Var);
            long j2 = ((k76) b33Var.k(i89.a)).e;
            boolean zG = b33Var.g(vmVarB);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new lq(vmVarB, b2);
                b33Var.k0(objP2);
            }
            z69.b(str, yd5.C(il5Var, (h13) objP2), j2, 0L, null, 0L, null, 0L, 0, false, 1, 0, b89VarP, b33Var, i3 & 14, 24576, 114680);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new g60(str, z2, z3, f13Var, i2, (byte) 0);
        }
    }

    public static boolean n0(InputStream inputStream, long j2) throws IOException {
        while (j2 > 0) {
            long jSkip = inputStream.skip(j2);
            if (jSkip > 0) {
                j2 -= jSkip;
            } else {
                if (inputStream.read() < 0) {
                    return false;
                }
                j2--;
            }
        }
        return true;
    }

    public static final void o(d70 d70Var, f13 f13Var, boolean z2, f13 f13Var2, v13 v13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1946844775);
        int i3 = i2 | (b33Var.i(d70Var) ? 4 : 2) | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.h(z2) ? 256 : 128) | (b33Var.i(f13Var2) ? 2048 : 1024) | (b33Var.i(v13Var) ? 16384 : 8192);
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            r02 r02Var = (r02) b33Var.k(jg1.i);
            y64 y64Var = (y64) b33Var.k(jg1.o);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            im1 im1Var = (im1) objP;
            mp2 mp2Var = l68.c;
            boolean z3 = (i3 & 112) == 32;
            Object objP2 = b33Var.P();
            if (z3 || objP2 == zh0Var) {
                objP2 = new m60(f13Var, b2);
                b33Var.k0(objP2);
            }
            st3.c(e32.P(b33Var, bi1.h(yd5.C(mp2Var, (h13) objP2), -72057594037927936L, oz.z)), null, rw.Y(190113745, new n60(r02Var, y64Var, d70Var, im1Var, z2, f13Var2, v13Var), b33Var), b33Var, 3072, 6);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new b60((Object) d70Var, (Object) f13Var, z2, (Object) f13Var2, (Object) v13Var, i2, (byte) 0);
        }
    }

    public static void o0(short[] sArr, int i2, short[] sArr2, int i3, short[] sArr3, int i4, int i5, int i6, int[] iArr, int i7) {
        int i8 = 48000 / i7;
        for (int i9 = 0; i9 < i6; i9++) {
            for (int i10 = 0; i10 < i5; i10++) {
                int i11 = iArr[i10 * i8];
                int iN = sd0.n(i11, i11);
                int i12 = i10 * i6;
                sArr3[i4 + i12 + i9] = (short) ((((32767 - iN) * sArr[(i12 + i2) + i9]) + (sArr2[(i3 + i12) + i9] * iN)) >> 15);
            }
        }
    }

    public static final void p(int i2, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1583348535);
        byte b2 = 0;
        if (b33Var.S(i2 & 1, i2 != 0)) {
            View view = (View) b33Var.k(ch.f);
            boolean zI = b33Var.i(view);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new r60(view, null, b2);
                b33Var.k0(objP);
            }
            mj7.W(b33Var, (v13) objP, view);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new n(i2, (byte) 27);
        }
    }

    public static ArrayList p0(Collection collection, r13 r13Var) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) r13Var.apply(it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(final ll5 ll5Var, h13 h13Var, lf1 lf1Var, final int i2, final int i3) {
        int i4;
        h13 h13Var2;
        ll5 ll5Var2;
        final h13 h13Var3;
        zb7 zb7VarU;
        v13 v13Var;
        byte b2;
        final h13 h13Var4;
        String str;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-165486583);
        if ((i2 & 6) == 0) {
            i4 = i2 | (b33Var.g(ll5Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 == 0) {
            if ((i2 & 48) == 0) {
                h13Var2 = h13Var;
                i4 |= b33Var.i(h13Var2) ? 32 : 16;
            }
            byte b3 = 0;
            if (b33Var.S(i4 & 1, (i4 & 19) == 18)) {
                ll5Var2 = ll5Var;
                b33Var.V();
                h13Var3 = h13Var2;
            } else {
                if (i5 != 0) {
                    b2 = 4;
                    h13Var4 = null;
                } else {
                    b2 = 4;
                    h13Var4 = h13Var2;
                }
                gs4 gs4Var = gs4.a;
                js4 js4Var = (js4) m52.n(gs4.c, b33Var).getValue();
                if (js4Var == null) {
                    zb7VarU = b33Var.u();
                    if (zb7VarU != null) {
                        final byte b4 = 1;
                        v13Var = new v13() { // from class: rn4
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                byte b5 = b4;
                                dj9 dj9Var = dj9.a;
                                byte b6 = i3;
                                int i6 = i2;
                                h13 h13Var5 = h13Var4;
                                ll5 ll5Var3 = ll5Var;
                                lf1 lf1Var2 = (lf1) obj;
                                ((Integer) obj2).getClass();
                                switch (b5) {
                                    case 0:
                                        sg0.q(ll5Var3, h13Var5, lf1Var2, o42.t0(i6 | 1), b6);
                                        break;
                                    default:
                                        sg0.q(ll5Var3, h13Var5, lf1Var2, o42.t0(i6 | 1), b6);
                                        break;
                                }
                                return dj9Var;
                            }
                        };
                        zb7VarU.d = v13Var;
                        return;
                    }
                    return;
                }
                ll5Var2 = ll5Var;
                h13 h13Var5 = h13Var4;
                int size = gs4.b(js4Var) ? ((List) m52.n(gs4.n, b33Var).getValue()).size() : 0;
                Object obj = (zt5) b33Var.k(cu5.a);
                int size2 = js4Var.i.size();
                String strJ = un9.j(R.string.live_pill, new Object[]{Integer.valueOf(size2)}, b33Var);
                if (size > 0) {
                    b33Var.b0(-118801990);
                    str = strJ + ", " + un9.h(R.plurals.live_b56_waiting, size, new Object[]{Integer.valueOf(size)}, b33Var);
                    b33Var.q(false);
                } else {
                    b33Var.b0(-118799282);
                    b33Var.q(false);
                    str = strJ;
                }
                boolean zI = b33Var.i(obj) | ((i4 & 112) == 32);
                Object objP = b33Var.P();
                byte b5 = 13;
                Object obj2 = kf1.a;
                if (zI || objP == obj2) {
                    objP = new ra4(h13Var5, obj, b5);
                    b33Var.k0(objP);
                }
                f13 f13Var = (f13) objP;
                ce1 ce1VarY = rw.Y(-1654059079, new s01(strJ, b5), b33Var);
                ce1 ce1VarY2 = rw.Y(1654325528, new zn3(size2, b2), b33Var);
                byte b6 = 5;
                ce1 ce1VarY3 = rw.Y(667742839, new zn3(size, b6), b33Var);
                boolean zG = b33Var.g(str) | b33Var.g(f13Var);
                Object objP2 = b33Var.P();
                if (zG || objP2 == obj2) {
                    objP2 = new qn4(str, f13Var, b3);
                    b33Var.k0(objP2);
                }
                ll5 ll5VarA = nw7.a(ll5Var2, (h13) objP2);
                Object objP3 = b33Var.P();
                if (objP3 == obj2) {
                    objP3 = fo0.h(b33Var);
                }
                aq5 aq5Var = (aq5) objP3;
                boolean zG2 = b33Var.g(f13Var);
                Object objP4 = b33Var.P();
                if (zG2 || objP4 == obj2) {
                    objP4 = new u50(f13Var, b6);
                    b33Var.k0(objP4);
                }
                y(ce1VarY, ce1VarY2, ce1VarY3, eh9.Y(ll5VarA, aq5Var, null, false, null, null, (f13) objP4, 28), b33Var, 438);
                h13Var3 = h13Var5;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                final byte b7 = 0;
                final ll5 ll5Var3 = ll5Var2;
                v13Var = new v13() { // from class: rn4
                    @Override // defpackage.v13
                    public final Object l(Object obj3, Object obj22) {
                        byte b52 = b7;
                        dj9 dj9Var = dj9.a;
                        byte b62 = i3;
                        int i6 = i2;
                        h13 h13Var52 = h13Var3;
                        ll5 ll5Var32 = ll5Var3;
                        lf1 lf1Var2 = (lf1) obj3;
                        ((Integer) obj22).getClass();
                        switch (b52) {
                            case 0:
                                sg0.q(ll5Var32, h13Var52, lf1Var2, o42.t0(i6 | 1), b62);
                                break;
                            default:
                                sg0.q(ll5Var32, h13Var52, lf1Var2, o42.t0(i6 | 1), b62);
                                break;
                        }
                        return dj9Var;
                    }
                };
                zb7VarU.d = v13Var;
                return;
            }
            return;
        }
        i4 |= 48;
        h13Var2 = h13Var;
        byte b32 = 0;
        if (b33Var.S(i4 & 1, (i4 & 19) == 18)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final String q0(int i2, String str) {
        if (str.length() <= i2) {
            return str.toString();
        }
        return str.subSequence(0, i2).toString() + "...";
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0227  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(wp7 wp7Var, lf1 lf1Var, int i2) {
        boolean z2;
        zh0 zh0Var;
        Object objP;
        boolean z3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-501097711);
        byte b2 = 4;
        int i3 = i2 | (b33Var.i(wp7Var) ? 4 : 2);
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            bq bqVar = wp7Var.a;
            Context context = (Context) b33Var.k(ch.b);
            k76 k76Var = (k76) b33Var.k(i89.a);
            Object objP2 = b33Var.P();
            zh0 zh0Var2 = kf1.a;
            if (objP2 == zh0Var2) {
                objP2 = mj7.s0(b33Var);
                b33Var.k0(objP2);
            }
            im1 im1Var = (im1) objP2;
            zq5 zq5VarN = m52.n(fb8.d, b33Var);
            Object objP3 = b33Var.P();
            ek1 ek1Var = null;
            if (objP3 == zh0Var2) {
                objP3 = n62.N(null);
                b33Var.k0(objP3);
            }
            zq5 zq5Var = (zq5) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var2) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var.k0(objP4);
            }
            zq5 zq5Var2 = (zq5) objP4;
            boolean zI = b33Var.i(bqVar);
            Object objP5 = b33Var.P();
            if (zI || objP5 == zh0Var2) {
                objP5 = new t40(bqVar, b2);
                b33Var.k0(objP5);
            }
            dj9 dj9Var = dj9.a;
            mj7.R(dj9Var, (h13) objP5, b33Var);
            Object objP6 = b33Var.P();
            if (objP6 == zh0Var2) {
                objP6 = new d7(zq5Var2, zq5Var, ek1Var, (byte) 11);
                b33Var.k0(objP6);
            }
            mj7.W(b33Var, (v13) objP6, dj9Var);
            mp2 mp2Var = l68.c;
            ll5 ll5VarH = bi1.h(mp2Var, k76Var.a, oz.z);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarH);
            ff1.l.getClass();
            b33Var.e0();
            boolean z4 = b33Var.T;
            do3 do3Var = p74.W0;
            if (z4) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var, ne1Var, b85VarC);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var, ne1Var3, numValueOf);
            nl8.y(b33Var);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var, ne1Var4, ll5VarB);
            hb8 hb8Var = (hb8) zq5VarN.getValue();
            if (hb8Var == null) {
                z2 = true;
            } else if (hb8Var.a()) {
                if (((List) zq5Var.getValue()) == null && ((Boolean) zq5Var2.getValue()).booleanValue()) {
                    b33Var.b0(830219100);
                    d(un9.i(R.string.social_err_later, b33Var), b33Var, 0);
                    b33Var.q(false);
                    zh0Var = zh0Var2;
                    z2 = true;
                } else {
                    if (((List) zq5Var.getValue()) == null) {
                        b33Var.b0(830221665);
                        b85 b85VarC2 = de0.c(t.n0, false);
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
                        r55.g(null, b33Var, 0);
                        z3 = true;
                        b33Var.q(true);
                        b33Var.q(false);
                    } else {
                        z3 = true;
                        List list = (List) zq5Var.getValue();
                        list.getClass();
                        if (list.isEmpty()) {
                            b33Var.b0(830225470);
                            d(un9.i(R.string.live_reports_empty, b33Var), b33Var, 0);
                            b33Var.q(false);
                        } else {
                            b33Var.b0(830231864);
                            z46 z46VarJ = rr5.j(0.0f, sp8.y(b33Var) + 8.0f + 0.0f, 0.0f, wp7Var.h.a() + 16.0f + 0.0f, 5);
                            boolean zG = b33Var.g(k76Var) | b33Var.i(im1Var) | b33Var.i(context);
                            Object objP7 = b33Var.P();
                            if (zG || objP7 == zh0Var2) {
                                objP7 = new kb(zq5Var, k76Var, im1Var, context);
                                b33Var.k0(objP7);
                            }
                            z2 = true;
                            zh0Var = zh0Var2;
                            e32.b(mp2Var, null, z46VarJ, false, null, null, null, false, null, (h13) objP7, b33Var, 6, 506);
                            b33Var.q(false);
                        }
                    }
                    z2 = z3;
                    zh0Var = zh0Var2;
                }
                String strI = un9.i(R.string.live_reports_title, b33Var);
                yq yqVar = wp7Var.f;
                objP = b33Var.P();
                if (objP == zh0Var) {
                    objP = new bd4((byte) 13);
                    b33Var.k0(objP);
                }
                sp8.e(strI, yqVar, (f13) objP, null, null, null, false, false, null, null, b33Var, 3078, 0, 1016);
                b33Var.q(z2);
            } else {
                z2 = true;
            }
            zh0Var = zh0Var2;
            b33Var.b0(830216190);
            d(un9.i(R.string.live_err_forbidden, b33Var), b33Var, 0);
            b33Var.q(false);
            String strI2 = un9.i(R.string.live_reports_title, b33Var);
            yq yqVar2 = wp7Var.f;
            objP = b33Var.P();
            if (objP == zh0Var) {
            }
            sp8.e(strI2, yqVar2, (f13) objP, null, null, null, false, false, null, null, b33Var, 3078, 0, 1016);
            b33Var.q(z2);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var, i2, (byte) 24);
        }
    }

    public static final ll5 r0(ll5 ll5Var, zy9 zy9Var) {
        return ll5Var.c(new qr3(zy9Var));
    }

    public static final void s(im1 im1Var, Context context, zq5 zq5Var, h13 h13Var, String str) {
        rr5.Y(im1Var, null, null, new yb((Object) h13Var, (Object) context, (Object) zq5Var, (Object) str, (ek1) null, (byte) 16), 3);
    }

    public static final void t(zq5 zq5Var, boolean z2) {
        zq5Var.setValue(Boolean.valueOf(z2));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object u(zq5 zq5Var, zq5 zq5Var2, fk1 fk1Var) {
        zn4 zn4Var;
        if (fk1Var instanceof zn4) {
            zn4Var = (zn4) fk1Var;
            int i2 = zn4Var.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zn4Var.k0 = i2 - Integer.MIN_VALUE;
            } else {
                zn4Var = new zn4(fk1Var);
            }
        }
        Object objG = zn4Var.j0;
        int i3 = zn4Var.k0;
        if (i3 == 0) {
            x32.R(objG);
            sl4 sl4Var = sl4.a;
            zn4Var.h0 = zq5Var;
            zn4Var.i0 = zq5Var2;
            zn4Var.k0 = 1;
            objG = sl4Var.g(zn4Var);
            jm1 jm1Var = jm1.X;
            if (objG == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zq5Var2 = zn4Var.i0;
            zq5Var = zn4Var.h0;
            x32.R(objG);
        }
        List list = (List) objG;
        if (list == null) {
            zq5Var.setValue(Boolean.TRUE);
        } else {
            zq5Var2.setValue(list);
        }
        return dj9.a;
    }

    public static final void v(wp7 wp7Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1858369363);
        byte b2 = 2;
        int i3 = (b33Var.i(wp7Var) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            zq5 zq5VarN = m52.n(gs4.c, b33Var);
            String strI = un9.i(R.string.live_title, b33Var);
            sw8 sw8Var = dp4.a;
            hl3 hl3VarA = dp4.a();
            js4 js4Var = (js4) zq5VarN.getValue();
            String str = js4Var != null ? js4Var.c : null;
            boolean zG = b33Var.g(zq5VarN) | ((i3 & 14) == 4 || b33Var.i(wp7Var));
            Object objP = b33Var.P();
            if (zG || objP == kf1.a) {
                objP = new u8(wp7Var, zq5VarN, b2);
                b33Var.k0(objP);
            }
            n62.g(strI, hl3VarA, str, 0L, false, false, (f13) objP, b33Var, 0, 504);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new h(wp7Var, i2, (byte) 23);
        }
    }

    public static final void w(d70 d70Var, sp1 sp1Var, long j2, lf1 lf1Var, int i2) {
        lj3 lj3Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1603842262);
        int i3 = i2 | (b33Var.i(d70Var) ? 4 : 2) | (b33Var.g(sp1Var) ? 32 : 16) | (b33Var.f(j2) ? 256 : 128);
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            int i4 = i3 & 14;
            boolean z2 = i4 == 4 || b33Var.g(d70Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            Object obj = objP;
            if (z2 || objP == zh0Var) {
                ti tiVar = new ti(d70Var.a);
                b33Var.k0(tiVar);
                obj = tiVar;
            }
            lj3 lj3Var2 = (lj3) obj;
            boolean z3 = i4 == 4 || b33Var.g(d70Var);
            Object objP2 = b33Var.P();
            Object obj2 = objP2;
            if (z3 || objP2 == zh0Var) {
                Boolean boolValueOf = Boolean.valueOf(d70Var.a.hasAlpha());
                b33Var.k0(boolValueOf);
                obj2 = boolValueOf;
            }
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            boolean z4 = i4 == 4 || b33Var.g(d70Var);
            Object objP3 = b33Var.P();
            Object obj3 = objP3;
            if (z4 || objP3 == zh0Var) {
                um umVarA = rr5.a(0.0f);
                b33Var.k0(umVarA);
                obj3 = umVarA;
            }
            um umVar = (um) obj3;
            boolean zI = b33Var.i(umVar);
            Object objP4 = b33Var.P();
            Object obj4 = objP4;
            if (zI || objP4 == zh0Var) {
                o60 o60Var = new o60(umVar, null, b);
                b33Var.k0(o60Var);
                obj4 = o60Var;
            }
            mj7.W(b33Var, (v13) obj4, d70Var);
            int i5 = (b33Var.i(lj3Var2) ? 1 : 0) | ((i3 & 112) == 32 ? (char) 1 : (char) 0) | ((i3 & 896) != 256 ? (byte) 0 : (byte) 1) | (b33Var.i(umVar) ? 1 : 0);
            Object objP5 = b33Var.P();
            if (i5 != 0 || objP5 == zh0Var) {
                lj3Var = lj3Var2;
                d60 d60Var = new d60(lj3Var, sp1Var, j2, umVar);
                b33Var.k0(d60Var);
                objP5 = d60Var;
            } else {
                lj3Var = lj3Var2;
            }
            ll5 ll5VarO = y76.O(il5.b, (x13) objP5);
            boolean zH = b33Var.h(zBooleanValue) | b33Var.i(lj3Var);
            Object objP6 = b33Var.P();
            Object obj5 = objP6;
            if (zH || objP6 == zh0Var) {
                e60 e60Var = new e60(zBooleanValue, lj3Var, b2);
                b33Var.k0(e60Var);
                obj5 = e60Var;
            }
            d6.j(b33Var, y06.K(ll5VarO, (h13) obj5));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kh(d70Var, sp1Var, j2, i2, (byte) 1);
        }
    }

    public static final void x(String str, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-771133518);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2);
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            fk7 fk7VarA = hk7.a(50);
            il5 il5Var = il5.b;
            ll5 ll5VarG0 = rr5.g0(bi1.h(rr5.B(il5Var, fk7VarA), p81.c(k76Var.h, 0.16f), oz.z), 8.0f, 2.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarG0);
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
            sw8 sw8Var = dp4.a;
            fi3.a(dp4.a(), null, l68.m(il5Var, 12.0f), k76Var.e, b33Var, 432, 0);
            d6.j(b33Var, l68.o(il5Var, 4.0f));
            z69.b(str, null, k76Var.e, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((dh9) b33Var.k(i89.b)).j, b33Var, i3 & 14, 27648, 106490);
            b33Var = b33Var;
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 12, i2, str);
        }
    }

    public static final void y(ce1 ce1Var, ce1 ce1Var2, ce1 ce1Var3, ll5 ll5Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(120397617);
        int i3 = (b33Var.g(ll5Var) ? 2048 : 1024) | i2;
        byte b2 = 1;
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            List listZ = r55.Z(ce1Var, ce1Var2, ce1Var3);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = ao4.a;
                b33Var.k0(objP);
            }
            jo5 jo5Var = (jo5) objP;
            ce1 ce1Var4 = new ce1(1271844412, true, new p93(listZ, b2));
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new ko5(jo5Var);
                b33Var.k0(objP2);
            }
            b85 b85Var = (b85) objP2;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5Var);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(p74.W0);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, t.O0, b85Var);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            um2.p(0, ce1Var4, b33Var, true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gh4((byte) 20, i2, ce1Var, ce1Var2, ce1Var3, ll5Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static final void z(final th6 th6Var, final bq bqVar, final ej6 ej6Var, final j38 j38Var, final h13 h13Var, lf1 lf1Var, final int i2) {
        j38 j38Var2;
        b33 b33Var;
        zb7 zb7VarU;
        v13 v13Var;
        Object h71Var;
        fc5 fc5Var;
        zq5 zq5Var;
        zq5 zq5Var2;
        Object obj;
        boolean z2;
        char c2;
        ?? r9;
        boolean z3;
        b33 b33Var2;
        th6Var.getClass();
        j38Var.getClass();
        h13Var.getClass();
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-1916199001);
        int i3 = i2 | (b33Var3.i(th6Var) ? 4 : 2) | (b33Var3.i(bqVar) ? 32 : 16) | (b33Var3.g(j38Var) ? 2048 : 1024) | (b33Var3.i(h13Var) ? 16384 : 8192);
        if (b33Var3.S(i3 & 1, (i3 & 9363) != 9362)) {
            k76 k76Var = (k76) b33Var3.k(i89.a);
            boolean z4 = ((ez4) b33Var3.k(i89.c)).a;
            final r02 r02Var = (r02) b33Var3.k(jg1.i);
            boolean z5 = b33Var3.k(jg1.o) == y64.Y;
            fc5 fc5VarC = th6Var.c();
            Object objP = b33Var3.P();
            Object obj2 = kf1.a;
            if (objP == obj2) {
                objP = n62.N(fc5VarC);
                b33Var3.k0(objP);
            }
            zq5 zq5Var3 = (zq5) objP;
            if (fc5VarC != null) {
                zq5Var3.setValue(fc5VarC);
            }
            Object objP2 = b33Var3.P();
            if (objP2 == obj2) {
                objP2 = n62.N(Boolean.valueOf(fc5VarC != null));
                b33Var3.k0(objP2);
            }
            zq5 zq5Var4 = (zq5) objP2;
            Boolean boolValueOf = Boolean.valueOf(fc5VarC != null);
            boolean zI = b33Var3.i(fc5VarC) | ((i3 & 14) == 4 || b33Var3.i(th6Var));
            Object objP3 = b33Var3.P();
            if (zI || objP3 == obj2) {
                fc5Var = fc5VarC;
                zq5Var = zq5Var4;
                zq5Var2 = zq5Var3;
                obj = obj2;
                z2 = z4;
                h71Var = new h71(fc5Var, ej6Var, zq5Var, th6Var, null, (byte) 8);
                b33Var3.k0(h71Var);
            } else {
                z2 = z4;
                h71Var = objP3;
                fc5Var = fc5VarC;
                zq5Var2 = zq5Var3;
                obj = obj2;
                zq5Var = zq5Var4;
            }
            mj7.W(b33Var3, (v13) h71Var, boolValueOf);
            if (((Boolean) zq5Var.getValue()).booleanValue() || fc5Var != null) {
                final fc5 fc5Var2 = (fc5) zq5Var2.getValue();
                if (fc5Var2 == null) {
                    zb7VarU = b33Var3.u();
                    if (zb7VarU == null) {
                        return;
                    }
                    final byte b2 = 2;
                    v13Var = new v13(th6Var, bqVar, ej6Var, j38Var, h13Var, i2, b2) { // from class: ti6
                        public final /* synthetic */ byte X;
                        public final /* synthetic */ th6 Y;
                        public final /* synthetic */ bq Z;
                        public final /* synthetic */ ej6 h0;
                        public final /* synthetic */ j38 i0;
                        public final /* synthetic */ h13 j0;

                        {
                            this.X = b2;
                        }

                        @Override // defpackage.v13
                        public final Object l(Object obj3, Object obj4) {
                            byte b3 = this.X;
                            dj9 dj9Var = dj9.a;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    int iT0 = o42.t0(457);
                                    sg0.z(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj3, iT0);
                                    break;
                                case 1:
                                    ((Integer) obj4).getClass();
                                    int iT02 = o42.t0(457);
                                    sg0.z(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj3, iT02);
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    int iT03 = o42.t0(457);
                                    sg0.z(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj3, iT03);
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                } else {
                    Object objP4 = b33Var3.P();
                    if (objP4 == obj) {
                        objP4 = new fj6(new gq(ej6Var, (byte) 11), o98.b(new gq(ej6Var, (byte) 12)), o98.b(new gq(ej6Var, (byte) 13)));
                        b33Var3.k0(objP4);
                    }
                    final fj6 fj6Var = (fj6) objP4;
                    Object objP5 = b33Var3.P();
                    Object obj3 = objP5;
                    if (objP5 == obj) {
                        boolean[] zArr = {false};
                        b33Var3.k0(zArr);
                        obj3 = zArr;
                    }
                    boolean[] zArr2 = (boolean[]) obj3;
                    e86 e86Var = hb6.a;
                    boolean z6 = hb6.a().h;
                    Object objP6 = b33Var3.P();
                    if (objP6 == obj) {
                        c2 = 0;
                        objP6 = fo0.i(0, b33Var3);
                    } else {
                        c2 = 0;
                    }
                    b86 b86Var = (b86) objP6;
                    b86Var.h();
                    if (zArr2[c2] || (((Boolean) fj6Var.c.getValue()).booleanValue() && !(z6 && ((Boolean) ej6Var.e.getValue()).booleanValue()))) {
                        r9 = 0;
                        z3 = true;
                    } else {
                        r9 = 0;
                        z3 = true;
                        zArr2[0] = true;
                    }
                    final boolean z7 = zArr2[r9];
                    if (z6) {
                        b33Var3.b0(1073819226);
                        zi6.b(ej6Var, b33Var3, 6);
                        b33Var3.q(r9);
                        b33Var2 = b33Var3;
                    } else {
                        b33Var3.b0(1073821586);
                        js5.z0.m(fj6Var, zArr2, b86Var, b33Var3, 3072);
                        b33 b33Var4 = b33Var3;
                        b33Var4.q(r9);
                        b33Var2 = b33Var4;
                    }
                    Object objP7 = b33Var2.P();
                    if (objP7 == obj) {
                        objP7 = o98.b(new gq(ej6Var, (byte) 14));
                        b33Var2.k0(objP7);
                    }
                    final pj8 pj8Var = (pj8) objP7;
                    Object objP8 = b33Var2.P();
                    if (objP8 == obj) {
                        objP8 = new s47();
                        b33Var2.k0(objP8);
                    }
                    final s47 s47Var = (s47) objP8;
                    final boolean z8 = k76Var.n;
                    mp2 mp2Var = l68.c;
                    boolean z9 = r9;
                    Object obj4 = obj;
                    final boolean z10 = z2;
                    final boolean z11 = z5;
                    x13 x13Var = new x13() { // from class: si6
                        @Override // defpackage.x13
                        public final Object d(Object obj5, Object obj6, Object obj7) {
                            pj8 pj8Var2;
                            float f2;
                            float fA;
                            final boolean z12;
                            j38 j38Var3;
                            r02 r02Var2;
                            th6 th6Var2;
                            ej6 ej6Var2;
                            j38 j38Var4;
                            boolean z13;
                            pj8 pj8Var3;
                            si6 si6Var;
                            float f3;
                            final j38 j38Var5;
                            pj8 pj8Var4;
                            qe0 qe0Var = (qe0) obj5;
                            lf1 lf1Var2 = (lf1) obj6;
                            int iIntValue = ((Integer) obj7).intValue();
                            qe0Var.getClass();
                            long j2 = qe0Var.b;
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((b33) lf1Var2).g(qe0Var) ? 4 : 2;
                            }
                            final byte b3 = 0;
                            b33 b33Var5 = (b33) lf1Var2;
                            if (b33Var5.S(iIntValue & 1, (iIntValue & 19) != 18)) {
                                float fG = qi1.g(j2);
                                if (fG < 1.0f) {
                                    fG = 1.0f;
                                }
                                float fH = qi1.h(j2);
                                if (fH < 1.0f) {
                                    fH = 1.0f;
                                }
                                WeakHashMap weakHashMap = f0a.v;
                                final float f4 = lp8.c(b33Var5).e.e().d;
                                qm qmVar = lp8.c(b33Var5).e;
                                xz6 xz6Var = jg1.o;
                                final float f5 = qmVar.e().a;
                                qm qmVar2 = lp8.c(b33Var5).e;
                                final float f6 = qmVar2.e().c;
                                final j38 j38Var6 = j38Var;
                                final r02 r02Var3 = r02Var;
                                boolean z14 = z10;
                                float fA2 = sg0.A(f4, j38Var6, r02Var3, z14);
                                float f7 = j38Var6.c;
                                final ej6 ej6Var3 = ej6Var;
                                ej6Var3.f = fA2;
                                float f8 = fG - fA2;
                                if (f8 < 1.0f) {
                                    f8 = 1.0f;
                                }
                                ej6Var3.g = f8;
                                Object objP9 = b33Var5.P();
                                Object obj8 = kf1.a;
                                if (objP9 == obj8) {
                                    objP9 = o98.b(new f13() { // from class: ui6
                                        @Override // defpackage.f13
                                        public final Object a() {
                                            byte b4 = b3;
                                            j38 j38Var7 = j38Var6;
                                            switch (b4) {
                                                case 0:
                                                    float f9 = ((d72) j38Var7.a.getValue()).X;
                                                    return Boolean.valueOf(f9 == 0.0f || f9 == 68.0f || f9 == 80.0f);
                                                default:
                                                    return Float.valueOf((((j38Var7.c - 64.0f) * (j38Var7.d ? 0.0f : v62.A(((Number) j38Var7.b.getValue()).floatValue(), 0.0f, 1.0f))) + 64.0f) / 2.0f);
                                            }
                                        }
                                    });
                                    b33Var5.k0(objP9);
                                }
                                pj8 pj8Var5 = (pj8) objP9;
                                final float fD0 = r02Var3.D0((((((f7 / 2.0f) + 0.0f) + 46.0f) + 0.0f) - ((((f7 - 64.0f) + 0.0f) / 2.0f) + 0.0f)) + 0.0f);
                                if (j38Var6.d) {
                                    pj8Var2 = pj8Var5;
                                    f2 = f7;
                                    fA = 1.0f;
                                } else {
                                    pj8Var2 = pj8Var5;
                                    f2 = f7;
                                    fA = v62.A((fH - r02Var3.D0(24.0f)) / fH, 0.5f, 1.0f);
                                }
                                float fFloatValue = 16.0f;
                                float f9 = z14 ? 32.0f : 16.0f;
                                float f10 = lp8.c(b33Var5).f.e().b;
                                mp2 mp2Var2 = l68.c;
                                boolean zG = b33Var5.g(ej6Var3) | b33Var5.d(fG) | b33Var5.d(f4) | b33Var5.g(r02Var3) | b33Var5.g(j38Var6) | b33Var5.h(z14) | b33Var5.d(fD0);
                                final float f11 = fG;
                                Object objP10 = b33Var5.P();
                                if (zG || objP10 == obj8) {
                                    z12 = z14;
                                    objP10 = new h13() { // from class: wi6
                                        @Override // defpackage.h13
                                        public final Object b(Object obj9) {
                                            z63 z63Var = (z63) obj9;
                                            z63Var.getClass();
                                            float fFloatValue2 = ((Number) ej6Var3.b.e()).floatValue();
                                            float f12 = f4;
                                            j38 j38Var7 = j38Var6;
                                            r02 r02Var4 = r02Var3;
                                            boolean z15 = z12;
                                            float fA3 = f11 - sg0.A(f12, j38Var7, r02Var4, z15);
                                            if (fA3 < 1.0f) {
                                                fA3 = 1.0f;
                                            }
                                            z63Var.f(((1.0f - v62.A(fFloatValue2, 0.0f, 1.0f)) * fD0 * sg0.B(j38Var7, z15)) + ((1.0f - fFloatValue2) * fA3));
                                            return dj9.a;
                                        }
                                    };
                                    j38Var3 = j38Var6;
                                    r02Var2 = r02Var3;
                                    b33Var5.k0(objP10);
                                } else {
                                    j38Var3 = j38Var6;
                                    r02Var2 = r02Var3;
                                    z12 = z14;
                                }
                                ll5 ll5VarC = yd5.C(mp2Var2, (h13) objP10);
                                nb0 nb0Var = t.j0;
                                b85 b85VarC = de0.c(nb0Var, false);
                                final float f12 = fH;
                                final r02 r02Var4 = r02Var2;
                                int iHashCode = Long.hashCode(b33Var5.U);
                                sb6 sb6VarM = b33Var5.m();
                                ll5 ll5VarB = bi1.B(b33Var5, ll5VarC);
                                ff1.l.getClass();
                                b33Var5.e0();
                                boolean z15 = b33Var5.T;
                                f13 f13Var = p74.W0;
                                if (z15) {
                                    b33Var5.l(f13Var);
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
                                boolean z16 = z7;
                                th6 th6Var3 = th6Var;
                                if (z16) {
                                    j38Var4 = j38Var3;
                                    b33Var5.b0(1389320338);
                                    boolean zG2 = b33Var5.g(ej6Var3);
                                    Object objP11 = b33Var5.P();
                                    if (zG2 || objP11 == obj8) {
                                        objP11 = new vg6((byte) 11);
                                        b33Var5.k0(objP11);
                                    }
                                    ll5 ll5VarC2 = yd5.C(mp2Var2, (h13) objP11);
                                    bf3 bf3Var = oz.z;
                                    de0.a(bi1.h(ll5VarC2, -72057594037927936L, bf3Var), b33Var5, 0);
                                    fj6 fj6Var2 = fj6Var;
                                    j12 j12Var = fj6Var2.c;
                                    mp2Var2.getClass();
                                    ll5 ll5VarO = y76.O(mp2Var2, new zv4(j12Var, (byte) 1));
                                    boolean zG3 = b33Var5.g(ej6Var3) | b33Var5.d(fA) | b33Var5.d(f10) | b33Var5.d(f9);
                                    Object objP12 = b33Var5.P();
                                    float f13 = fA;
                                    s47 s47Var2 = s47Var;
                                    if (zG3 || objP12 == obj8) {
                                        objP12 = new xi6(ej6Var3, f13, f10, f9, s47Var2);
                                        ej6Var2 = ej6Var3;
                                        b33Var5.k0(objP12);
                                    } else {
                                        ej6Var2 = ej6Var3;
                                    }
                                    ll5 ll5VarC3 = yd5.C(ll5VarO, (h13) objP12);
                                    b85 b85VarC2 = de0.c(nb0Var, false);
                                    int iHashCode2 = Long.hashCode(b33Var5.U);
                                    sb6 sb6VarM2 = b33Var5.m();
                                    ll5 ll5VarB2 = bi1.B(b33Var5, ll5VarC3);
                                    b33Var5.e0();
                                    if (b33Var5.T) {
                                        b33Var5.l(f13Var);
                                    } else {
                                        b33Var5.n0();
                                    }
                                    nl8.B(b33Var5, ne1Var, b85VarC2);
                                    nl8.B(b33Var5, ne1Var2, sb6VarM2);
                                    fo0.t(iHashCode2, b33Var5, ne1Var3, b33Var5);
                                    nl8.B(b33Var5, ne1Var4, ll5VarB2);
                                    boolean zG4 = b33Var5.g(ej6Var2);
                                    Object objP13 = b33Var5.P();
                                    if (zG4 || objP13 == obj8) {
                                        objP13 = new ar(ej6Var2, (byte) 7);
                                        b33Var5.k0(objP13);
                                    }
                                    ll5 ll5VarC4 = yd5.C(mp2Var2, (h13) objP13);
                                    b85 b85VarC3 = de0.c(nb0Var, false);
                                    int iHashCode3 = Long.hashCode(b33Var5.U);
                                    sb6 sb6VarM3 = b33Var5.m();
                                    ll5 ll5VarB3 = bi1.B(b33Var5, ll5VarC4);
                                    b33Var5.e0();
                                    if (b33Var5.T) {
                                        b33Var5.l(f13Var);
                                    } else {
                                        b33Var5.n0();
                                    }
                                    nl8.B(b33Var5, ne1Var, b85VarC3);
                                    nl8.B(b33Var5, ne1Var2, sb6VarM3);
                                    fo0.t(iHashCode3, b33Var5, ne1Var3, b33Var5);
                                    nl8.B(b33Var5, ne1Var4, ll5VarB3);
                                    byte b4 = 8;
                                    tt3.I(th6Var3, ej6Var2, b33Var5, 8);
                                    b33Var5.q(true);
                                    boolean zG5 = b33Var5.g(ej6Var2);
                                    Object objP14 = b33Var5.P();
                                    if (zG5 || objP14 == obj8) {
                                        objP14 = new ar(ej6Var2, b4);
                                        b33Var5.k0(objP14);
                                    }
                                    ll5 ll5VarC5 = yd5.C(mp2Var2, (h13) objP14);
                                    b85 b85VarC4 = de0.c(nb0Var, false);
                                    int iHashCode4 = Long.hashCode(b33Var5.U);
                                    sb6 sb6VarM4 = b33Var5.m();
                                    ll5 ll5VarB4 = bi1.B(b33Var5, ll5VarC5);
                                    b33Var5.e0();
                                    if (b33Var5.T) {
                                        b33Var5.l(f13Var);
                                    } else {
                                        b33Var5.n0();
                                    }
                                    nl8.B(b33Var5, ne1Var, b85VarC4);
                                    nl8.B(b33Var5, ne1Var2, sb6VarM4);
                                    fo0.t(iHashCode4, b33Var5, ne1Var3, b33Var5);
                                    nl8.B(b33Var5, ne1Var4, ll5VarB4);
                                    zz6[] zz6VarArr = {bo2.a.a(fj6Var2), o47.b.a(s47Var2)};
                                    si6Var = this;
                                    bq bqVar2 = bqVar;
                                    h13 h13Var2 = h13Var;
                                    st3.e(zz6VarArr, rw.Y(622005528, new gh4(th6Var3, bqVar2, ej6Var2, h13Var2, (byte) 28), b33Var5), b33Var5, 48);
                                    b33Var5.q(true);
                                    boolean z17 = z8;
                                    boolean zH = b33Var5.h(z17);
                                    Object objP15 = b33Var5.P();
                                    if (zH || objP15 == obj8) {
                                        objP15 = new e60((Object) s47Var2, z17, (byte) 11);
                                        b33Var5.k0(objP15);
                                    }
                                    de0.a(bi1.h(yd5.C(mp2Var2, (h13) objP15), -72057594037927936L, bf3Var), b33Var5, 0);
                                    b33Var5.q(true);
                                    boolean zG6 = b33Var5.g(ej6Var2) | b33Var5.g(h13Var2);
                                    Object objP16 = b33Var5.P();
                                    if (zG6 || objP16 == obj8) {
                                        objP16 = new ri6(ej6Var2, h13Var2, (byte) 1);
                                        b33Var5.k0(objP16);
                                    }
                                    z13 = z12;
                                    pj8Var3 = pj8Var2;
                                    f3 = f2;
                                    o47.j(s47Var2, th6Var3, bqVar2, ej6Var2, (h13) objP16, b33Var5, 582);
                                    th6Var2 = th6Var3;
                                    b33Var5.q(false);
                                } else {
                                    th6Var2 = th6Var3;
                                    ej6Var2 = ej6Var3;
                                    j38Var4 = j38Var3;
                                    z13 = z12;
                                    pj8Var3 = pj8Var2;
                                    si6Var = this;
                                    f3 = f2;
                                    b33Var5.b0(1392930815);
                                    b33Var5.q(false);
                                }
                                b33Var5.b0(-1063441680);
                                final float fD02 = r02Var4.D0(f3);
                                boolean zG7 = b33Var5.g(ej6Var2);
                                Object objP17 = b33Var5.P();
                                if (zG7 || objP17 == obj8) {
                                    objP17 = new gq(ej6Var2, (byte) 10);
                                    b33Var5.k0(objP17);
                                }
                                f13 f13Var2 = (f13) objP17;
                                boolean zG8 = b33Var5.g(ej6Var2);
                                Object objP18 = b33Var5.P();
                                if (zG8 || objP18 == obj8) {
                                    objP18 = new ar(ej6Var2, (byte) 4);
                                    b33Var5.k0(objP18);
                                }
                                h13 h13Var3 = (h13) objP18;
                                boolean zG9 = b33Var5.g(ej6Var2);
                                Object objP19 = b33Var5.P();
                                if (zG9 || objP19 == obj8) {
                                    objP19 = new ar(ej6Var2, (byte) 5);
                                    b33Var5.k0(objP19);
                                }
                                h13 h13Var4 = (h13) objP19;
                                boolean zG10 = b33Var5.g(ej6Var2);
                                Object objP20 = b33Var5.P();
                                byte b5 = 6;
                                if (zG10 || objP20 == obj8) {
                                    objP20 = new gq(ej6Var2, b5);
                                    b33Var5.k0(objP20);
                                }
                                f13 f13Var3 = (f13) objP20;
                                boolean zG11 = b33Var5.g(ej6Var2);
                                Object objP21 = b33Var5.P();
                                if (zG11 || objP21 == obj8) {
                                    objP21 = new z66(ej6Var2, pj8Var3, (byte) 6);
                                    b33Var5.k0(objP21);
                                }
                                h13 h13Var5 = (h13) objP21;
                                boolean zG12 = b33Var5.g(ej6Var2);
                                Object objP22 = b33Var5.P();
                                if (zG12 || objP22 == obj8) {
                                    objP22 = new gq(ej6Var2, (byte) 7);
                                    b33Var5.k0(objP22);
                                }
                                yj5 yj5Var = new yj5(f13Var2, h13Var3, h13Var4, f13Var3, h13Var5, (f13) objP22);
                                b33Var5.b0(1292738061);
                                if (z13) {
                                    j38Var5 = j38Var4;
                                    boolean zG13 = b33Var5.g(j38Var5);
                                    Object objP23 = b33Var5.P();
                                    if (zG13 || objP23 == obj8) {
                                        final byte b6 = 1;
                                        objP23 = o98.b(new f13() { // from class: ui6
                                            @Override // defpackage.f13
                                            public final Object a() {
                                                byte b42 = b6;
                                                j38 j38Var7 = j38Var5;
                                                switch (b42) {
                                                    case 0:
                                                        float f92 = ((d72) j38Var7.a.getValue()).X;
                                                        return Boolean.valueOf(f92 == 0.0f || f92 == 68.0f || f92 == 80.0f);
                                                    default:
                                                        return Float.valueOf((((j38Var7.c - 64.0f) * (j38Var7.d ? 0.0f : v62.A(((Number) j38Var7.b.getValue()).floatValue(), 0.0f, 1.0f))) + 64.0f) / 2.0f);
                                                }
                                            }
                                        });
                                        b33Var5.k0(objP23);
                                    }
                                    fFloatValue = ((Number) ((pj8) objP23).getValue()).floatValue() + 0.0f;
                                    b33Var5.q(false);
                                } else {
                                    b33Var5.q(false);
                                    j38Var5 = j38Var4;
                                }
                                boolean zG14 = b33Var5.g(j38Var5) | b33Var5.h(z13) | b33Var5.g(r02Var4) | b33Var5.d(fD02) | b33Var5.d(f12);
                                final boolean z18 = z11;
                                boolean zH2 = zG14 | b33Var5.h(z18) | b33Var5.d(f6) | b33Var5.d(f5);
                                Object objP24 = b33Var5.P();
                                final pj8 pj8Var6 = pj8Var;
                                if (zH2 || objP24 == obj8) {
                                    final boolean z19 = z13;
                                    final j38 j38Var7 = j38Var5;
                                    objP24 = new x13() { // from class: vi6
                                        @Override // defpackage.x13
                                        public final Object d(Object obj9, Object obj10, Object obj11) {
                                            float f14;
                                            float fB;
                                            float fD03;
                                            e85 e85Var = (e85) obj9;
                                            x75 x75Var = (x75) obj10;
                                            e85Var.getClass();
                                            x75Var.getClass();
                                            j38 j38Var8 = j38Var7;
                                            float fB2 = sg0.B(j38Var8, z19);
                                            r02 r02Var5 = r02Var4;
                                            float fD04 = r02Var5.D0(64.0f);
                                            float fD05 = r02Var5.D0(64.0f);
                                            float f15 = fD02;
                                            float f16 = ((f15 - fD05) * fB2) + fD04;
                                            float fD06 = r02Var5.D0(j38Var8.f);
                                            float fD07 = r02Var5.D0(j38Var8.g);
                                            boolean z20 = j38Var8.d;
                                            float f17 = f12;
                                            boolean z21 = z18;
                                            if (z20) {
                                                float f18 = (f17 - fD06) - fD07;
                                                f14 = f18 >= 1.0f ? f18 : 1.0f;
                                                fD03 = fD06 > 0.0f ? f14 - r02Var5.D0(160.0f) : f14;
                                                float fD08 = r02Var5.D0(500.0f);
                                                if (fD08 <= fD03) {
                                                    fD03 = fD08;
                                                }
                                                float fMin = Math.min(r02Var5.D0(280.0f), f14);
                                                if (fD03 < fMin) {
                                                    fD03 = fMin;
                                                }
                                                if (z21) {
                                                    fD06 = fD07;
                                                }
                                                fB = wl1.B(f14, fD03, 2.0f, fD06);
                                            } else {
                                                float fD09 = (((r02Var5.D0(10.0f) + (r02Var5.D0(22.0f) + f15)) - r02Var5.D0(12.0f)) * fB2) + r02Var5.D0(12.0f);
                                                float f19 = f6;
                                                float f20 = f5;
                                                float f21 = fD09 + (z21 ? f19 : f20) + fD06;
                                                float fD010 = ((r02Var5.D0(22.0f) - r02Var5.D0(12.0f)) * fB2) + r02Var5.D0(12.0f);
                                                if (z21) {
                                                    f19 = f20;
                                                }
                                                float f22 = fD010 + f19 + fD07;
                                                float f23 = (f17 - f21) - f22;
                                                f14 = f23 >= 1.0f ? f23 : 1.0f;
                                                fB = z21 ? f22 : f21;
                                                fD03 = f14;
                                            }
                                            int iM0 = k75.m0(fD03);
                                            int iM02 = k75.m0(f16);
                                            if (iM02 < 1) {
                                                iM02 = 1;
                                            }
                                            if (!((iM02 >= 0) & (iM0 >= 0))) {
                                                iq3.a("width and height must be >= 0");
                                            }
                                            ud6 ud6VarS = x75Var.S(ri1.h(iM0, iM0, iM02, iM02));
                                            return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new mh((Object) pj8Var6, (Object) ud6VarS, fB, (byte) 3));
                                        }
                                    };
                                    pj8Var4 = pj8Var6;
                                    b33Var5.k0(objP24);
                                } else {
                                    pj8Var4 = pj8Var6;
                                }
                                ll5 ll5VarO2 = y76.O(il5.b, (x13) objP24);
                                boolean zG15 = b33Var5.g(ej6Var2);
                                Object objP25 = b33Var5.P();
                                if (zG15 || objP25 == obj8) {
                                    objP25 = new ar(ej6Var2, (byte) 6);
                                    b33Var5.k0(objP25);
                                }
                                ll5 ll5VarC6 = yd5.C(ll5VarO2, (h13) objP25);
                                boolean zG16 = b33Var5.g(ej6Var2);
                                Object objP26 = b33Var5.P();
                                if (zG16 || objP26 == obj8) {
                                    objP26 = new gq(ej6Var2, (byte) 9);
                                    b33Var5.k0(objP26);
                                }
                                s38.G(th6Var2, yj5Var, ll5VarC6, fFloatValue, (f13) objP26, fc5Var2, pj8Var4, b33Var5, 1572872);
                                b33Var5.q(false);
                                b33Var5.q(true);
                            } else {
                                b33Var5.V();
                            }
                            return dj9.a;
                        }
                    };
                    j38Var2 = j38Var;
                    st3.c(mp2Var, null, rw.Y(1843754877, x13Var, b33Var2), b33Var2, 3078, 6);
                    boolean z12 = (i3 & 7168) == 2048 ? z3 : z9;
                    Object objP9 = b33Var2.P();
                    if (z12 || objP9 == obj4) {
                        objP9 = new vs4(ej6Var, j38Var2, null, (byte) 17);
                        b33Var2.k0(objP9);
                    }
                    mj7.W(b33Var2, (v13) objP9, ej6Var);
                    b33Var = b33Var2;
                }
            } else {
                zb7VarU = b33Var3.u();
                if (zb7VarU == null) {
                    return;
                }
                final byte b3 = 1;
                v13Var = new v13(th6Var, bqVar, ej6Var, j38Var, h13Var, i2, b3) { // from class: ti6
                    public final /* synthetic */ byte X;
                    public final /* synthetic */ th6 Y;
                    public final /* synthetic */ bq Z;
                    public final /* synthetic */ ej6 h0;
                    public final /* synthetic */ j38 i0;
                    public final /* synthetic */ h13 j0;

                    {
                        this.X = b3;
                    }

                    @Override // defpackage.v13
                    public final Object l(Object obj32, Object obj42) {
                        byte b32 = this.X;
                        dj9 dj9Var = dj9.a;
                        switch (b32) {
                            case 0:
                                ((Integer) obj42).getClass();
                                int iT0 = o42.t0(457);
                                sg0.z(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj32, iT0);
                                break;
                            case 1:
                                ((Integer) obj42).getClass();
                                int iT02 = o42.t0(457);
                                sg0.z(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj32, iT02);
                                break;
                            default:
                                ((Integer) obj42).getClass();
                                int iT03 = o42.t0(457);
                                sg0.z(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj32, iT03);
                                break;
                        }
                        return dj9Var;
                    }
                };
            }
            zb7VarU.d = v13Var;
        }
        j38Var2 = j38Var;
        b33 b33Var5 = b33Var3;
        b33Var5.V();
        b33Var = b33Var5;
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b4 = 0;
            final j38 j38Var3 = j38Var2;
            v13Var = new v13(th6Var, bqVar, ej6Var, j38Var3, h13Var, i2, b4) { // from class: ti6
                public final /* synthetic */ byte X;
                public final /* synthetic */ th6 Y;
                public final /* synthetic */ bq Z;
                public final /* synthetic */ ej6 h0;
                public final /* synthetic */ j38 i0;
                public final /* synthetic */ h13 j0;

                {
                    this.X = b4;
                }

                @Override // defpackage.v13
                public final Object l(Object obj32, Object obj42) {
                    byte b32 = this.X;
                    dj9 dj9Var = dj9.a;
                    switch (b32) {
                        case 0:
                            ((Integer) obj42).getClass();
                            int iT0 = o42.t0(457);
                            sg0.z(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj32, iT0);
                            break;
                        case 1:
                            ((Integer) obj42).getClass();
                            int iT02 = o42.t0(457);
                            sg0.z(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj32, iT02);
                            break;
                        default:
                            ((Integer) obj42).getClass();
                            int iT03 = o42.t0(457);
                            sg0.z(this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj32, iT03);
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }
}
