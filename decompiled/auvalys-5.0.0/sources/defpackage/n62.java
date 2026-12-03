package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Xml;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class n62 {
    public static dd4 a;
    public static Boolean b;
    public static hl3 c;
    public static hl3 d;
    public static hl3 e;

    public static b89 A(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b89 b89Var = ((dh9) b33Var.k(i89.b)).e;
        boolean zG = b33Var.g(b89Var);
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = b89.a(b89Var, 0L, hk8.h(13), null, null, null, null, 0L, null, 0, hk8.h(18), null, 0, 16646141);
            b33Var.k0(objP);
        }
        return (b89) objP;
    }

    public static final float B(Layout layout, int i, Paint paint) {
        float lineLeft = layout.getLineLeft(i);
        ThreadLocal threadLocal = e79.a;
        if (layout.getEllipsisCount(i) <= 0 || layout.getParagraphDirection(i) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment == null ? -1 : po3.a[paragraphAlignment.ordinal()]) == 1) {
            return wl1.B(layout.getWidth(), fMeasureText, 2.0f, Math.abs(lineLeft));
        }
        return (layout.getWidth() - fMeasureText) + Math.abs(lineLeft);
    }

    public static final float C(Layout layout, int i, Paint paint) {
        float width;
        float width2;
        ThreadLocal threadLocal = e79.a;
        if (layout.getEllipsisCount(i) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i) != -1 || layout.getWidth() >= layout.getLineRight(i)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment != null ? po3.a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }

    public static final int D(KeyEvent keyEvent) {
        return (keyEvent.isAltPressed() ? 1 : 0) | (keyEvent.isCtrlPressed() ? 2 : 0) | (keyEvent.isMetaPressed() ? 4 : 0) | (keyEvent.isShiftPressed() ? 8 : 0);
    }

    public static final hl3 E() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.MoreHoriz", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(6.0f, 10.0f);
        w86VarD.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.l(0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.l(2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.l(-0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.c();
        w86VarD.j(18.0f, 10.0f);
        w86VarD.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.l(0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.l(2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.l(-0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.c();
        w86VarD.j(12.0f, 10.0f);
        w86VarD.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.l(0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.l(2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.l(-0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 F() {
        hl3 hl3Var = d;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Pause", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(8.0f, 19.0f);
        w86VarD.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.h(10.0f, 7.0f);
        w86VarD.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.l(-2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.n(10.0f);
        w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.c();
        w86VarD.j(14.0f, 7.0f);
        w86VarD.n(10.0f);
        w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.l(2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.h(18.0f, 7.0f);
        w86VarD.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.l(-2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        d = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 G() {
        hl3 hl3Var = e;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("AutoMirrored.Rounded.PlaylistAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(13.0f, 10.0f, 3.0f, 10.0f);
        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarG.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.g(10.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarG.l(-0.45f, -1.0f, -1.0f, -1.0f);
        u06.y(w86VarG, 13.0f, 6.0f, 3.0f, 6.0f);
        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarG.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.g(10.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarG.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarG.c();
        w86VarG.j(18.0f, 14.0f);
        w86VarG.n(-3.0f);
        w86VarG.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarG.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86VarG.n(3.0f);
        w86VarG.g(-3.0f);
        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarG.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.g(3.0f);
        w86VarG.n(3.0f);
        w86VarG.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86VarG.n(-3.0f);
        w86VarG.g(3.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarG.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarG.g(-3.0f);
        w86VarG.c();
        w86VarG.j(3.0f, 16.0f);
        w86VarG.g(6.0f);
        w86VarG.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarG.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarG.h(3.0f, 14.0f);
        w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarG.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        e = hl3VarD;
        return hl3VarD;
    }

    public static float H(float f, int i, int i2) {
        float fFloor = (float) Math.floor(f);
        float f2 = f - fFloor;
        int iFloorMod = Math.floorMod((int) fFloor, i);
        float fJ = J(iFloorMod, i2);
        int i3 = iFloorMod + 1;
        if (i3 == i) {
            i3 = 0;
        }
        float f3 = fJ * f2;
        return (((((f2 - 1.0f) * J(i3, i2)) - f3) * ((((6.0f * f2) - 15.0f) * f2) + 10.0f) * f2 * f2 * f2) + f3) * 2.0f;
    }

    public static final float I(lf1 lf1Var) {
        return (1.0f / ((r02) ((b33) lf1Var).k(jg1.i)).a()) + 0.0f;
    }

    public static float J(int i, int i2) {
        int i3 = (i2 * 668265263) + (i * 374761393);
        int i4 = ((i3 >>> 13) ^ i3) * 1274126177;
        return (((i4 ^ (i4 >>> 16)) & 16777215) / 8388607.5f) - 1.0f;
    }

    public static float K(int i, int i2) {
        return (J(i, i2) + 1.0f) * 0.5f;
    }

    public static final void L(b33 b33Var, v13 v13Var) {
        v13Var.getClass();
        eh9.U(2, v13Var);
        v13Var.l(b33Var, 1);
    }

    public static final boolean M(ArrayList arrayList) {
        return !arrayList.isEmpty();
    }

    public static e86 N(Object obj) {
        return new e86(obj, s57.J0);
    }

    public static int O(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        return rp8.R(lowerCase, "no audio", false) ? R.string.downloads_reason_unavailable : rp8.R(lowerCase, "does not play", false) ? R.string.downloads_reason_corrupt : (rp8.R(lowerCase, "no space", false) || rp8.R(lowerCase, "enospc", false)) ? R.string.downloads_reason_storage : (rp8.R(lowerCase, "refused", false) || rp8.R(lowerCase, " 403", false) || rp8.R(lowerCase, " 410", false)) ? R.string.downloads_reason_blocked : (rp8.R(lowerCase, "resolve host", false) || rp8.R(lowerCase, "unreachable", false) || rp8.R(lowerCase, "timeout", false) || rp8.R(lowerCase, "timed out", false) || rp8.R(lowerCase, "reset", false) || rp8.R(lowerCase, "failed to connect", false) || rp8.R(lowerCase, "empty answer", false)) ? R.string.downloads_reason_network : R.string.downloads_reason_generic;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27, types: [android.content.res.TypedArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static pw2 P(XmlResourceParser xmlResourceParser, Resources resources) throws Exception {
        int next;
        int i;
        int i2;
        String str;
        int i3;
        ?? r4;
        long j;
        Throwable th;
        TypedArray typedArray;
        boolean zIsTerminated;
        boolean zIsTerminated2;
        TimeUnit timeUnit = TimeUnit.DAYS;
        do {
            next = xmlResourceParser.next();
            i = 2;
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            X(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), i57.b);
        int i4 = 0;
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(5);
        String string3 = typedArrayObtainAttributes.getString(6);
        String string4 = typedArrayObtainAttributes.getString(2);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        int i5 = 3;
        int integer = typedArrayObtainAttributes.getInteger(3, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(4, 500);
        String string5 = typedArrayObtainAttributes.getString(7);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), i57.c);
                        int i6 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i7 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                        String string6 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                        int i8 = typedArrayObtainAttributes2.getInt(i7, 0);
                        int i9 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i9, 0);
                        String string7 = typedArrayObtainAttributes2.getString(i9);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            X(xmlResourceParser);
                        }
                        arrayList.add(new rw2(i6, i8, resourceId2, string7, string6, z));
                    } else {
                        X(xmlResourceParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new qw2((rw2[]) arrayList.toArray(new rw2[0]));
        }
        List listS = S(resources, resourceId);
        ArrayList arrayList2 = new ArrayList();
        while (xmlResourceParser.next() != i5) {
            if (xmlResourceParser.getEventType() == i) {
                if (xmlResourceParser.getName().equals("fallback")) {
                    TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), i57.d);
                    int i10 = integer;
                    try {
                        String string8 = typedArrayObtainAttributes3.getString(i4);
                        String string9 = typedArrayObtainAttributes3.getString(1);
                        String string10 = typedArrayObtainAttributes3.getString(i);
                        if (string8 == null) {
                            r4 = typedArrayObtainAttributes3;
                            j = 1;
                            throw new XmlPullParserException("query attribute must be set in fallback element");
                        }
                        while (xmlResourceParser.next() != 3) {
                            try {
                                X(xmlResourceParser);
                            } catch (Throwable th2) {
                                th = th2;
                                typedArray = typedArrayObtainAttributes3;
                                j = 1;
                            }
                        }
                        try {
                            str = string5;
                            r4 = typedArrayObtainAttributes3;
                            i3 = i10;
                            i2 = integer2;
                            j = 1;
                            try {
                                jw2 jw2Var = new jw2(string, string2, string8, listS, string9, string10);
                                if (r4 instanceof AutoCloseable) {
                                    ((AutoCloseable) r4).close();
                                } else if (r4 instanceof ExecutorService) {
                                    ExecutorService executorService = (ExecutorService) r4;
                                    if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService.isTerminated())) {
                                        executorService.shutdown();
                                        boolean z2 = false;
                                        while (!zIsTerminated2) {
                                            try {
                                                zIsTerminated2 = executorService.awaitTermination(1L, timeUnit);
                                            } catch (InterruptedException unused) {
                                                if (!z2) {
                                                    executorService.shutdownNow();
                                                    z2 = true;
                                                }
                                            }
                                        }
                                        if (z2) {
                                            Thread.currentThread().interrupt();
                                        }
                                    }
                                } else {
                                    r4.recycle();
                                }
                                arrayList2.add(jw2Var);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            r4 = typedArrayObtainAttributes3;
                            j = 1;
                            th = th;
                            typedArray = r4;
                            if (typedArray != null) {
                            }
                        }
                        th = th3;
                    } catch (Throwable th5) {
                        th = th5;
                        r4 = typedArrayObtainAttributes3;
                    }
                    th = th;
                    typedArray = r4;
                    if (typedArray != null) {
                        throw th;
                    }
                    try {
                        if (typedArray instanceof AutoCloseable) {
                            typedArray.close();
                            throw th;
                        }
                        if (!(typedArray instanceof ExecutorService)) {
                            typedArray.recycle();
                            throw th;
                        }
                        ExecutorService executorService2 = (ExecutorService) typedArray;
                        if (executorService2 == ForkJoinPool.commonPool() || (zIsTerminated = executorService2.isTerminated())) {
                            throw th;
                        }
                        executorService2.shutdown();
                        boolean z3 = false;
                        while (!zIsTerminated) {
                            try {
                                zIsTerminated = executorService2.awaitTermination(j, timeUnit);
                            } catch (InterruptedException unused2) {
                                if (!z3) {
                                    executorService2.shutdownNow();
                                    z3 = true;
                                }
                            }
                        }
                        if (!z3) {
                            throw th;
                        }
                        Thread.currentThread().interrupt();
                        throw th;
                    } catch (Throwable th6) {
                        th.addSuppressed(th6);
                        throw th;
                    }
                }
                i2 = integer2;
                str = string5;
                i3 = integer;
                X(xmlResourceParser);
                integer = i3;
                integer2 = i2;
                string5 = str;
                i = 2;
                i4 = 0;
                i5 = 3;
            }
        }
        int i11 = integer2;
        String str2 = string5;
        int i12 = integer;
        if (!arrayList2.isEmpty()) {
            return new sw2(arrayList2, i12, i11, str2);
        }
        if (string3 == null) {
            qi0.n("The provider font XML requires query attribute or fallback children.");
            return null;
        }
        arrayList2.add(new jw2(string, string2, string3, listS, null, null));
        if (string4 != null) {
            arrayList2.add(new jw2(string, string2, string4, listS, null, null));
        }
        return new sw2(arrayList2, i12, i11, str2);
    }

    public static final Object Q(ArrayList arrayList) {
        return arrayList.remove(arrayList.size() - 1);
    }

    public static final ll5 R(long j, ll5 ll5Var) {
        ll5Var.getClass();
        return y06.K(ll5Var, new y5(j, (byte) 11));
    }

    public static List S(Resources resources, int i) throws Resources.NotFoundException {
        if (i == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i2 = 0; i2 < typedArrayObtainTypedArray.length(); i2++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i2, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static final zq5 T(Object obj, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (objP == kf1.a) {
            objP = N(obj);
            b33Var.k0(objP);
        }
        zq5 zq5Var = (zq5) objP;
        zq5Var.setValue(obj);
        return zq5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object U(wq7 wq7Var, float f, fk1 fk1Var) {
        eq7 eq7Var;
        xc7 xc7Var;
        if (fk1Var instanceof eq7) {
            eq7Var = (eq7) fk1Var;
            int i = eq7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                eq7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                eq7Var = new eq7(fk1Var);
            }
        }
        Object obj = eq7Var.i0;
        int i2 = eq7Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            xc7 xc7Var2 = new xc7();
            v13 fq7Var = new fq7(xc7Var2, f, null);
            eq7Var.h0 = xc7Var2;
            eq7Var.j0 = 1;
            Object objC = wq7Var.c(fr5.X, fq7Var, eq7Var);
            Object obj2 = jm1.X;
            if (objC == obj2) {
                return obj2;
            }
            xc7Var = xc7Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xc7Var = eq7Var.h0;
            x32.R(obj);
        }
        return new Float(xc7Var.X);
    }

    public static void V(EditorInfo editorInfo, CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            k4.j(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i >= 30) {
            k4.j(editorInfo, charSequence);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = charSequence.length();
        if (i4 < 0 || i2 > length) {
            W(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            W(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            W(editorInfo, charSequence, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int i8 = 2048 - i7;
        int iMin = Math.min(charSequence.length() - i2, i8 - Math.min(i4, (int) (i8 * 0.8d)));
        int iMin2 = Math.min(i4, i8 - iMin);
        int i9 = i4 - iMin2;
        if (Character.isLowSurrogate(charSequence.charAt(i9))) {
            i9++;
            iMin2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i2 + iMin) - 1))) {
            iMin--;
        }
        int i10 = iMin2 + i7;
        W(editorInfo, i7 != i6 ? TextUtils.concat(charSequence.subSequence(i9, i9 + iMin2), charSequence.subSequence(i2, iMin + i2)) : charSequence.subSequence(i9, i10 + iMin + i9), iMin2, i10);
    }

    public static void W(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    public static void X(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static final void a(List list, h13 h13Var, lf1 lf1Var, int i) {
        List list2;
        h13 h13Var2;
        byte b2;
        int i2;
        boolean z;
        float f;
        ne1 ne1Var = t.M0;
        ne1 ne1Var2 = t.P0;
        ne1 ne1Var3 = t.N0;
        ne1 ne1Var4 = t.O0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2119819945);
        byte b3 = 2;
        int i3 = (b33Var.g(list) ? 4 : 2) | i | (b33Var.i(h13Var) ? 32 : 16);
        if (!b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            list2 = list;
            h13Var2 = h13Var;
            b2 = 3;
            b33Var.V();
        } else {
            if (list.isEmpty()) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new sc(list, h13Var, i, b3);
                    return;
                }
                return;
            }
            long j = ((k76) b33Var.k(i89.a)).n ? -9199635401877225472L : 5565389497983565824L;
            float fI = I(b33Var);
            b2 = 3;
            il5 il5Var = il5.b;
            de0.a(R(j, l68.h(l68.f(il5Var, 1.0f), fI)), b33Var, 0);
            int size = list.size();
            do3 do3Var = p74.W0;
            if (size == 2) {
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        i2 = i3;
                        if (((oo6) it.next()).a.length() <= 15) {
                            i3 = i2;
                        }
                    }
                }
                int i4 = i3;
                b33Var.b0(1643505311);
                List listK1 = i81.k1(list, new d12((byte) 5));
                ll5 ll5VarW = bi1.w(l68.f(il5Var, 1.0f), mt3.X);
                el7 el7VarA = cl7.a(rw.c, t.s0, b33Var, 0);
                long j2 = j;
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarW);
                ff1.l.getClass();
                b33Var.e0();
                if (b33Var.T) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                nl8.B(b33Var, ne1Var4, el7VarA);
                nl8.B(b33Var, ne1Var3, sb6VarM);
                fo0.t(iHashCode, b33Var, ne1Var2, b33Var);
                nl8.B(b33Var, ne1Var, ll5VarB);
                oo6 oo6Var = (oo6) listK1.get(0);
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                int i5 = (i4 << 3) & 896;
                b(oo6Var, new e84(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), h13Var, b33Var, i5);
                de0.a(R(j2, l68.c(l68.o(il5Var, fI), 1.0f)), b33Var, 0);
                oo6 oo6Var2 = (oo6) listK1.get(1);
                if (1.0f <= 0.0d) {
                    eq3.a("invalid weight; must be greater than zero");
                }
                b(oo6Var2, new e84(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), h13Var, b33Var, i5);
                b33Var.q(true);
                b33Var.q(false);
                list2 = list;
                h13Var2 = h13Var;
            } else {
                i2 = i3;
            }
            b33Var.b0(1643871979);
            list2 = list;
            List listK12 = i81.k1(list2, new d12((byte) 6));
            ll5 ll5VarF = l68.f(il5Var, 1.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode2 = Long.hashCode(b33Var.U);
            sb6 sb6VarM2 = b33Var.m();
            ll5 ll5VarB2 = bi1.B(b33Var, ll5VarF);
            ff1.l.getClass();
            b33Var.e0();
            if (b33Var.T) {
                b33Var.l(do3Var);
            } else {
                b33Var.n0();
            }
            nl8.B(b33Var, ne1Var4, ka1VarA);
            nl8.B(b33Var, ne1Var3, sb6VarM2);
            fo0.t(iHashCode2, b33Var, ne1Var2, b33Var);
            nl8.B(b33Var, ne1Var, ll5VarB2);
            b33Var.b0(1813690458);
            int i6 = 0;
            for (Object obj : listK12) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    r55.l0();
                    throw null;
                }
                oo6 oo6Var3 = (oo6) obj;
                if (i6 > 0) {
                    b33Var.b0(694590331);
                    f = 1.0f;
                    z = false;
                    de0.a(R(j, l68.h(l68.f(il5Var, 1.0f), fI)), b33Var, 0);
                } else {
                    z = false;
                    f = 1.0f;
                    b33Var.b0(57514716);
                }
                b33Var.q(z);
                b(oo6Var3, l68.f(il5Var, f), h13Var, b33Var, ((i2 << 3) & 896) | 48);
                i6 = i7;
            }
            h13Var2 = h13Var;
            u06.w(b33Var, false, true, false);
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new sc(list2, h13Var2, i, b2);
        }
    }

    public static final void b(oo6 oo6Var, ll5 ll5Var, h13 h13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1571202134);
        if ((i & 6) == 0) {
            i2 = (b33Var2.g(oo6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var2.g(ll5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var2.i(h13Var) ? 256 : 128;
        }
        if (b33Var2.S(i2 & 1, (i2 & 147) != 146)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            long jC = oo6Var.c ? k76Var.n ? -205359566290944L : -216397632241664L : k76Var.h;
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP;
            ll5 ll5VarE = cw3.e(l68.j(ll5Var, 44.0f, 0.0f, 2), aq5Var, b33Var2, 48);
            boolean z = oo6Var.e;
            zi7 zi7Var = new zi7(0);
            boolean z2 = ((i2 & 14) == 4) | ((i2 & 896) == 256);
            Object objP2 = b33Var2.P();
            if (z2 || objP2 == zh0Var) {
                objP2 = new by1(h13Var, oo6Var, (byte) 23);
                b33Var2.k0(objP2);
            }
            ll5 ll5VarG0 = rr5.g0(eh9.Y(ll5VarE, aq5Var, null, z, null, zi7Var, (f13) objP2, 8), 10.0f, 11.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarG0);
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
            String str = oo6Var.a;
            b89 b89VarP = y32.p(oo6Var.b, b33Var2);
            if (!oo6Var.e) {
                jC = p81.c(jC, 0.3f);
            }
            z69.b(str, null, jC, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, b89VarP, b33Var2, 0, 24960, 109562);
            b33Var = b33Var2;
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) oo6Var, (Object) ll5Var, (w13) h13Var, i, (byte) 7);
        }
    }

    public static final void c(String str, List list, f13 f13Var, String str2, lf1 lf1Var, int i, int i2) {
        int i3;
        String str3;
        String strI;
        um umVar;
        um umVar2;
        list.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1280587291);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        ek1 ek1Var = null;
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= b33Var.g(null) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? b33Var.g(list) : b33Var.i(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var.i(f13Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= 8192;
        }
        if (b33Var.S(i3 & 1, (i3 & 9363) != 9362)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                strI = un9.i(R.string.look_cancel, b33Var);
            } else {
                b33Var.V();
                strI = str2;
            }
            b33Var.r();
            k76 k76Var = (k76) b33Var.k(i89.a);
            boolean z = k76Var.n;
            boolean z2 = ((ez4) b33Var.k(i89.c)).b;
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            im1 im1Var = (im1) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = rr5.a(0.0f);
                b33Var.k0(objP2);
            }
            um umVar3 = (um) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = rr5.a(0.0f);
                b33Var.k0(objP3);
            }
            um umVar4 = (um) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == obj) {
                objP4 = N(Boolean.FALSE);
                b33Var.k0(objP4);
            }
            zq5 zq5Var = (zq5) objP4;
            zq5 zq5VarT = T(f13Var, b33Var);
            boolean zI = b33Var.i(umVar4) | b33Var.i(umVar3) | b33Var.h(z2);
            Object objP5 = b33Var.P();
            if (zI || objP5 == obj) {
                umVar = umVar3;
                Object tu3Var = new tu3(umVar, z2, umVar4, ek1Var, (byte) 0);
                b33Var.k0(tu3Var);
                objP5 = tu3Var;
            } else {
                umVar = umVar3;
            }
            mj7.W(b33Var, (v13) objP5, dj9.a);
            boolean zI2 = b33Var.i(im1Var) | b33Var.i(umVar4) | b33Var.i(umVar) | b33Var.g(zq5VarT);
            Object objP6 = b33Var.P();
            if (zI2 || objP6 == obj) {
                umVar2 = umVar;
                Object su3Var = new su3(im1Var, zq5Var, umVar2, umVar4, zq5VarT, (byte) 0);
                b33Var.k0(su3Var);
                objP6 = su3Var;
            } else {
                umVar2 = umVar;
            }
            f13 f13Var2 = (f13) objP6;
            String str4 = strI;
            bi1.a(f13Var2, new h22(false, false, false, false, 4071), rw.Y(-1055701842, new ou3(umVar4, z, f13Var2, umVar2, str4, str, list, k76Var, (byte) 1), b33Var), b33Var, 432);
            str3 = str4;
        } else {
            b33Var.V();
            str3 = str2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fk(str, list, f13Var, str3, i, i2);
        }
    }

    public static final void d(final ll5 ll5Var, float f, long j, float f2, float f3, float f4, boolean z, final ce1 ce1Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        long j2;
        float f5;
        float f6;
        boolean z2;
        final float f7;
        final long j3;
        final float f8;
        final float f9;
        float f10;
        int i4;
        float f11;
        float f12;
        Object t73Var;
        w42 w42Var;
        float f13;
        final float f14 = f2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-858211071);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | 48;
        if ((i & 384) == 0) {
            j2 = j;
            i5 |= ((i2 & 4) == 0 && b33Var.f(j2)) ? 256 : 128;
        } else {
            j2 = j;
        }
        if ((i & 3072) == 0) {
            i5 |= b33Var.d(f14) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                f5 = f3;
                int i6 = b33Var.d(f5) ? 16384 : 8192;
                i5 |= i6;
            } else {
                f5 = f3;
            }
            i5 |= i6;
        } else {
            f5 = f3;
        }
        if ((i & 196608) == 0) {
            if ((i2 & 32) == 0) {
                f6 = f4;
                int i7 = b33Var.d(f6) ? 131072 : 65536;
                i5 |= i7;
            } else {
                f6 = f4;
            }
            i5 |= i7;
        } else {
            f6 = f4;
        }
        int i8 = i2 & 64;
        if (i8 != 0) {
            i5 |= 1572864;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 1572864) == 0) {
                i5 |= b33Var.h(z2) ? 1048576 : 524288;
            }
        }
        if ((i & 12582912) == 0) {
            i5 |= b33Var.i(ce1Var) ? 8388608 : 4194304;
        }
        if (b33Var.S(i5 & 1, (i5 & 4793491) != 4793490)) {
            b33Var.X();
            if ((i & 1) == 0 || b33Var.B()) {
                if ((i2 & 4) != 0) {
                    j2 = ((k76) b33Var.k(i89.a)).d;
                    i5 &= -897;
                }
                f10 = 16.0f;
                if ((i2 & 16) != 0) {
                    i5 &= -57345;
                    f5 = 16.0f;
                }
                if ((i2 & 32) != 0) {
                    i5 &= -458753;
                    f6 = 16.0f;
                }
                i4 = i5;
                f11 = f5;
                f12 = f6;
                if (i8 != 0) {
                    z2 = false;
                }
            } else {
                b33Var.V();
                if ((i2 & 4) != 0) {
                    i5 &= -897;
                }
                if ((i2 & 16) != 0) {
                    i5 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    i5 &= -458753;
                }
                f10 = f;
                i4 = i5;
                f11 = f5;
                f12 = f6;
            }
            long j4 = j2;
            b33Var.r();
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            Object obj = objP;
            if (objP == zh0Var) {
                w42 w42Var2 = new w42();
                w42Var2.a = new int[0];
                b33Var.k0(w42Var2);
                obj = w42Var2;
            }
            w42 w42Var3 = (w42) obj;
            int i9 = i4 & 7168;
            boolean zI = ((((57344 & i4) ^ 24576) > 16384 && b33Var.d(f11)) || (i4 & 24576) == 16384) | b33Var.i(w42Var3) | ((((458752 & i4) ^ 196608) > 131072 && b33Var.d(f12)) || (i4 & 196608) == 131072) | (i9 == 2048) | ((((i4 & 896) ^ 384) > 256 && b33Var.f(j4)) || (i4 & 384) == 256);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                t73Var = new t73(w42Var3, f11, f12, f2, j4);
                w42Var = w42Var3;
                f13 = f12;
                f14 = f2;
                b33Var.k0(t73Var);
            } else {
                t73Var = objP2;
                w42Var = w42Var3;
                f13 = f12;
                f14 = f2;
            }
            ll5 ll5VarM = y06.M(ll5Var, (h13) t73Var);
            boolean zI2 = ((i4 & 3670016) == 1048576) | (i9 == 2048) | b33Var.i(w42Var);
            Object objP3 = b33Var.P();
            if (zI2 || objP3 == zh0Var) {
                objP3 = new w73(z2, f14, w42Var);
                b33Var.k0(objP3);
            }
            b85 b85Var = (b85) objP3;
            float f15 = f13;
            float f16 = f11;
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarM);
            ff1.l.getClass();
            int i10 = ((((i4 >> 21) & 14) << 6) & 896) | 6;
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
            um2.p((i10 >> 6) & 14, ce1Var, b33Var, true);
            f7 = f16;
            j3 = j4;
            f8 = f10;
            f9 = f15;
        } else {
            b33Var.V();
            long j5 = j2;
            f7 = f5;
            j3 = j5;
            f8 = f;
            f9 = f6;
        }
        final boolean z3 = z2;
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: u73
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    n62.d(ll5Var, f8, j3, f14, f7, f9, z3, ce1Var, (lf1) obj2, o42.t0(i | 1), i2);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(final String str, ll5 ll5Var, hl3 hl3Var, float f, final f13 f13Var, lf1 lf1Var, final int i, final int i2) {
        String str2;
        int i3;
        ll5 ll5Var2;
        int i4;
        hl3 hl3Var2;
        int i5;
        float f2;
        int i6;
        final float f3;
        final ll5 ll5Var3;
        final hl3 hl3Var3;
        zb7 zb7VarU;
        k76 k76Var;
        hl3 hl3Var4;
        boolean z;
        boolean z2;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-593554130);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (b33Var.g(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                ll5Var2 = ll5Var;
                i3 |= b33Var.g(ll5Var2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    hl3Var2 = hl3Var;
                    i3 |= b33Var.g(hl3Var2) ? 256 : 128;
                }
                int i8 = i3 | 3072;
                i5 = i2 & 16;
                if (i5 == 0) {
                    if ((i & 24576) == 0) {
                        f2 = f;
                        i8 |= b33Var.d(f2) ? 16384 : 8192;
                    }
                    if ((196608 & i) == 0) {
                        i8 |= b33Var.i(f13Var) ? 131072 : 65536;
                    }
                    i6 = i8;
                    if (b33Var.S(i6 & 1, (74899 & i6) == 74898)) {
                        b33Var.V();
                        ll5 ll5Var4 = ll5Var2;
                        f3 = f2;
                        ll5Var3 = ll5Var4;
                        hl3Var3 = hl3Var2;
                    } else {
                        il5 il5Var = il5.b;
                        if (i7 != 0) {
                            ll5Var2 = il5Var;
                        }
                        hl3 hl3Var5 = i4 != 0 ? null : hl3Var2;
                        if (i5 != 0) {
                            f2 = 44.0f;
                        }
                        k76 k76Var2 = (k76) b33Var.k(i89.a);
                        Object objP = b33Var.P();
                        if (objP == kf1.a) {
                            objP = fo0.h(b33Var);
                        }
                        aq5 aq5Var = (aq5) objP;
                        ll5 ll5VarN = k02.N(l68.h(ll5Var2, f2), aq5Var, 0.0f, 0.0f, b33Var, 48, 6);
                        fk7 fk7Var = sy.a;
                        ll5 ll5VarH0 = rr5.h0(rw.D(rr5.B(w43.c(ll5VarN, fk7Var, m43.Z, null, b33Var, 384, 124), fk7Var), aq5Var, f13Var, null), 18.0f, 0.0f, 2);
                        el7 el7VarA = cl7.a(rw.g, t.t0, b33Var, 54);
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
                        nl8.B(b33Var, t.O0, el7VarA);
                        nl8.B(b33Var, t.N0, sb6VarM);
                        nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                        nl8.y(b33Var);
                        nl8.B(b33Var, t.M0, ll5VarB);
                        if (hl3Var5 != null) {
                            b33Var.b0(1015118743);
                            long j = k76Var2.e;
                            int i9 = ((i6 >> 6) & 14) | 432;
                            k76Var = k76Var2;
                            hl3 hl3Var6 = hl3Var5;
                            z2 = true;
                            fi3.a(hl3Var6, null, l68.m(il5Var, 20.0f), j, b33Var, i9, 0);
                            hl3Var4 = hl3Var6;
                            b33Var = b33Var;
                            d6.j(b33Var, l68.o(il5Var, 8.0f));
                            z = false;
                            b33Var.q(false);
                        } else {
                            k76Var = k76Var2;
                            hl3Var4 = hl3Var5;
                            z = false;
                            z2 = true;
                            b33Var.b0(1015242712);
                            b33Var.q(false);
                        }
                        b33 b33Var2 = b33Var;
                        z69.b(str2, null, k76Var.e, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).k, b33Var2, i6 & 14, 24960, 110586);
                        b33Var = b33Var2;
                        b33Var.b0(1015519480);
                        b33Var.q(z);
                        b33Var.q(z2);
                        ll5 ll5Var5 = ll5Var2;
                        f3 = f2;
                        ll5Var3 = ll5Var5;
                        hl3Var3 = hl3Var4;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: q73
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                n62.e(str, ll5Var3, hl3Var3, f3, f13Var, (lf1) obj, o42.t0(i | 1), i2);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 = i3 | 27648;
                f2 = f;
                if ((196608 & i) == 0) {
                }
                i6 = i8;
                if (b33Var.S(i6 & 1, (74899 & i6) == 74898)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            hl3Var2 = hl3Var;
            int i82 = i3 | 3072;
            i5 = i2 & 16;
            if (i5 == 0) {
            }
            f2 = f;
            if ((196608 & i) == 0) {
            }
            i6 = i82;
            if (b33Var.S(i6 & 1, (74899 & i6) == 74898)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        hl3Var2 = hl3Var;
        int i822 = i3 | 3072;
        i5 = i2 & 16;
        if (i5 == 0) {
        }
        f2 = f;
        if ((196608 & i) == 0) {
        }
        i6 = i822;
        if (b33Var.S(i6 & 1, (74899 & i6) == 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void f(ll5 ll5Var, long j, p08 p08Var, ce1 ce1Var, lf1 lf1Var, int i) {
        b33 b33Var;
        ll5 ll5Var2;
        long j2;
        p08 p08VarB;
        int i2;
        ll5 ll5Var3;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(272527322);
        int i3 = i | 6;
        if ((i & 48) == 0) {
            i3 = i | 22;
        }
        if ((i & 384) == 0) {
            i3 |= 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var2.i(ce1Var) ? 2048 : 1024;
        }
        if (b33Var2.S(i3 & 1, (i3 & 1171) != 1170)) {
            b33Var2.X();
            if ((i & 1) == 0 || b33Var2.B()) {
                j2 = ((k76) b33Var2.k(i89.a)).b;
                p08VarB = hk7.b(16.0f);
                i2 = i3 & (-1009);
                ll5Var3 = il5.b;
            } else {
                b33Var2.V();
                i2 = i3 & (-1009);
                ll5Var3 = ll5Var;
                j2 = j;
                p08VarB = p08Var;
            }
            b33Var2.r();
            b33Var = b33Var2;
            d(bi1.h(rr5.B(l68.f(ll5Var3, 1.0f), p08VarB), j2, oz.z), 0.0f, 0L, 1.0f, 0.0f, 0.0f, true, ce1Var, b33Var, ((i2 << 12) & 29360128) | 1575936, 54);
            ll5Var2 = ll5Var3;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            ll5Var2 = ll5Var;
            j2 = j;
            p08VarB = p08Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r11(ll5Var2, j2, p08VarB, ce1Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17, types: [ll5] */
    public static final void g(final String str, final hl3 hl3Var, String str2, long j, boolean z, boolean z2, final f13 f13Var, lf1 lf1Var, final int i, final int i2) {
        String str3;
        int i3;
        final boolean z3;
        final boolean z4;
        final String str4;
        b33 b33Var;
        final long j2;
        long j3;
        k76 k76Var;
        il5 il5Var;
        il5 il5Var2;
        ne1 ne1Var;
        ne1 ne1Var2;
        ne1 ne1Var3;
        long j4;
        k76 k76Var2;
        ne1 ne1Var4;
        do3 do3Var;
        String str5;
        k76 k76Var3;
        il5 il5Var3;
        boolean z5;
        ne1 ne1Var5;
        ne1 ne1Var6;
        long j5;
        str.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1640352914);
        int i4 = i | (b33Var2.g(str) ? 4 : 2) | (b33Var2.g(hl3Var) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i4 | (b33Var2.g(str3) ? 256 : 128);
        }
        int i6 = i3 | 115043328 | (b33Var2.i(f13Var) ? 536870912 : 268435456);
        if (b33Var2.S(i6 & 1, (i6 & 306783379) != 306783378)) {
            String str6 = i5 != 0 ? null : str3;
            di7 di7Var = l91.u;
            long jD = k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var);
            k76 k76Var4 = (k76) b33Var2.k(i89.a);
            Object objP = b33Var2.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP;
            il5 il5Var4 = il5.b;
            ll5 ll5VarJ = l68.j(l68.f(il5Var4, 1.0f), 56.0f, 0.0f, 2);
            if (f13Var != null) {
                b33Var2.b0(126172023);
                j3 = jD;
                k76Var = k76Var4;
                ?? P = t32.P(il5Var4, aq5Var, null, false, null, f13Var, b33Var2, ((i6 >> 9) & 3670016) | 196662, 14);
                il5Var = il5Var4;
                b33Var2 = b33Var2;
                b33Var2.q(false);
                il5Var2 = P;
            } else {
                j3 = jD;
                k76Var = k76Var4;
                il5Var = il5Var4;
                b33Var2.b0(126174362);
                b33Var2.q(false);
                il5Var2 = il5Var;
            }
            ll5 ll5VarG0 = rr5.g0(ll5VarJ.c(il5Var2), 16.0f, 8.0f);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var2, 48);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarG0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z6 = b33Var2.T;
            do3 do3Var2 = p74.W0;
            if (z6) {
                b33Var2.l(do3Var2);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var7 = t.O0;
            nl8.B(b33Var2, ne1Var7, el7VarA);
            ne1 ne1Var8 = t.N0;
            nl8.B(b33Var2, ne1Var8, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var9 = t.P0;
            nl8.B(b33Var2, ne1Var9, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var10 = t.M0;
            nl8.B(b33Var2, ne1Var10, ll5VarB);
            if (hl3Var != null) {
                b33Var2.b0(2027459329);
                boolean zA = di9.a(j3, k75.d(0.0f, 0.0f, 0.0f, 0.0f, di7Var));
                k76Var2 = k76Var;
                if (zA) {
                    ne1Var6 = ne1Var9;
                    ne1Var5 = ne1Var10;
                    j5 = k76Var2.e;
                } else {
                    ne1Var5 = ne1Var10;
                    ne1Var6 = ne1Var9;
                    j5 = j3;
                }
                ne1Var3 = ne1Var6;
                ne1Var = ne1Var8;
                ne1 ne1Var11 = ne1Var5;
                ne1Var4 = ne1Var7;
                ne1Var2 = ne1Var11;
                j4 = j3;
                do3Var = do3Var2;
                fi3.a(hl3Var, null, l68.m(il5Var, 22.0f), j5, b33Var2, ((i6 >> 3) & 14) | 432, 0);
                d6.j(b33Var2, l68.o(il5Var, 16.0f));
                b33Var2.q(false);
            } else {
                ne1Var = ne1Var8;
                ne1Var2 = ne1Var10;
                ne1Var3 = ne1Var9;
                j4 = j3;
                k76Var2 = k76Var;
                ne1Var4 = ne1Var7;
                do3Var = do3Var2;
                b33Var2.b0(2027631348);
                b33Var2.q(false);
            }
            ne1 ne1Var12 = ne1Var2;
            ne1 ne1Var13 = ne1Var3;
            if (1.0f <= 0.0d) {
                eq3.a("invalid weight; must be greater than zero");
            }
            e84 e84Var = new e84(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, e84Var);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var4, ka1VarA);
            nl8.B(b33Var2, ne1Var, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var13, b33Var2);
            nl8.B(b33Var2, ne1Var12, ll5VarB2);
            rb2 rb2Var = i89.b;
            long j6 = j4;
            b33 b33Var3 = b33Var2;
            il5 il5Var5 = il5Var;
            k76 k76Var5 = k76Var2;
            z69.b(str, null, k76Var2.e, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((dh9) b33Var2.k(rb2Var)).c, b33Var3, i6 & 14, 24960, 110586);
            b33 b33Var4 = b33Var3;
            if (str6 == null || str6.length() == 0) {
                str5 = str6;
                k76Var3 = k76Var5;
                il5Var3 = il5Var5;
                z5 = false;
                b33Var4.b0(93274154);
                b33Var4.q(false);
            } else {
                fo0.C(2.0f, 93058890, b33Var4, b33Var4, il5Var5);
                b89 b89Var = ((dh9) b33Var4.k(rb2Var)).e;
                String str7 = str6;
                il5Var3 = il5Var5;
                k76Var3 = k76Var5;
                z69.b(str7, null, k76Var5.f, 0L, null, 0L, null, 0L, 2, false, 3, 0, b89Var, b33Var4, (i6 >> 6) & 14, 24960, 110586);
                str5 = str7;
                b33Var4 = b33Var4;
                z5 = false;
                b33Var4.q(false);
            }
            b33Var4.q(true);
            if (f13Var != null) {
                il5 il5Var6 = il5Var3;
                fo0.s(8.0f, 2028244962, b33Var4, b33Var4, il5Var6);
                e86 e86Var = di3.a;
                fi3.a(wl1.f(null, "chevron_right"), null, l68.m(il5Var6, 20.0f), k76Var3.g, b33Var4, 432, 0);
                b33Var4.q(z5);
            } else {
                b33Var4.b0(2028385268);
                b33Var4.q(z5);
            }
            b33Var4.q(true);
            b33Var = b33Var4;
            z3 = true;
            z4 = true;
            str4 = str5;
            j2 = j6;
        } else {
            b33Var2.V();
            z3 = z;
            z4 = z2;
            str4 = str3;
            b33Var = b33Var2;
            j2 = j;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(str, hl3Var, str4, j2, z3, z4, f13Var, i, i2) { // from class: s73
                public final /* synthetic */ String X;
                public final /* synthetic */ hl3 Y;
                public final /* synthetic */ String Z;
                public final /* synthetic */ long h0;
                public final /* synthetic */ boolean i0;
                public final /* synthetic */ boolean j0;
                public final /* synthetic */ f13 k0;
                public final /* synthetic */ short l0;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.l0 = i2;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(1);
                    n62.g(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, (lf1) obj, iT0, this.l0);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(String str, ll5 ll5Var, hl3 hl3Var, boolean z, float f, f13 f13Var, lf1 lf1Var, int i, int i2) {
        ll5 ll5Var2;
        int i3;
        hl3 hl3Var2;
        int i4;
        int i5;
        boolean z2;
        int i6;
        ll5 ll5Var3;
        hl3 hl3Var3;
        boolean z3;
        zb7 zb7VarU;
        hl3 hl3Var4;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-420135910);
        int i7 = i | (b33Var.g(str) ? 4 : 2);
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                ll5Var2 = ll5Var;
                i7 |= b33Var.g(ll5Var2) ? 32 : 16;
            }
            i3 = i2 & 4;
            if (i3 == 0) {
                i4 = i7 | 384;
                hl3Var2 = hl3Var;
            } else {
                hl3Var2 = hl3Var;
                i4 = i7 | (b33Var.g(hl3Var2) ? 256 : 128);
            }
            i5 = i2 & 8;
            if (i5 == 0) {
                i6 = i4 | 3072;
                z2 = z;
            } else {
                z2 = z;
                i6 = i4 | (b33Var.h(z2) ? 2048 : 1024);
            }
            if ((i & 196608) == 0) {
                i6 |= b33Var.i(f13Var) ? 131072 : 65536;
            }
            if (b33Var.S(i6 & 1, (74899 & i6) == 74898)) {
                b33Var.V();
                ll5Var3 = ll5Var2;
                hl3Var3 = hl3Var2;
                z3 = z2;
            } else {
                il5 il5Var = il5.b;
                if (i8 != 0) {
                    ll5Var2 = il5Var;
                }
                hl3 hl3Var5 = i3 != 0 ? null : hl3Var2;
                if (i5 != 0) {
                    z2 = true;
                }
                k76 k76Var = (k76) b33Var.k(i89.a);
                Object objP = b33Var.P();
                zh0 zh0Var = kf1.a;
                if (objP == zh0Var) {
                    objP = fo0.h(b33Var);
                }
                aq5 aq5Var = (aq5) objP;
                boolean z4 = z2;
                ll5 ll5VarH = bi1.h(rr5.B(k02.N(l68.h(ll5Var2, f), aq5Var, 0.0f, 0.0f, b33Var, 48, 6), sy.a), z4 ? k76Var.h : p81.c(k76Var.h, 0.45f), oz.z);
                boolean z5 = ((458752 & i6) == 131072) | ((i6 & 7168) == 2048);
                Object objP2 = b33Var.P();
                if (z5 || objP2 == zh0Var) {
                    objP2 = new zj1(z4, f13Var, (byte) 1);
                    b33Var.k0(objP2);
                }
                ll5 ll5VarH0 = rr5.h0(rw.D(ll5VarH, aq5Var, (f13) objP2, null), 22.0f, 0.0f, 2);
                el7 el7VarA = cl7.a(rw.g, t.t0, b33Var, 54);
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
                nl8.B(b33Var, t.O0, el7VarA);
                nl8.B(b33Var, t.N0, sb6VarM);
                nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                nl8.y(b33Var);
                nl8.B(b33Var, t.M0, ll5VarB);
                if (hl3Var5 != null) {
                    b33Var.b0(448936134);
                    long j = k76Var.j;
                    hl3 hl3Var6 = hl3Var5;
                    fi3.a(hl3Var6, null, l68.m(il5Var, 22.0f), j, b33Var, ((i6 >> 6) & 14) | 432, 0);
                    hl3Var4 = hl3Var6;
                    b33Var = b33Var;
                    d6.j(b33Var, l68.o(il5Var, 10.0f));
                    b33Var.q(false);
                } else {
                    hl3Var4 = hl3Var5;
                    b33Var.b0(449064908);
                    b33Var.q(false);
                }
                b33 b33Var2 = b33Var;
                z69.b(str, null, k76Var.j, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).k, b33Var2, i6 & 14, 24960, 110586);
                b33Var = b33Var2;
                b33Var.q(true);
                ll5 ll5Var4 = ll5Var2;
                z3 = z4;
                ll5Var3 = ll5Var4;
                hl3Var3 = hl3Var4;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new r73(str, ll5Var3, hl3Var3, z3, f, f13Var, i, i2);
                return;
            }
            return;
        }
        i7 |= 48;
        ll5Var2 = ll5Var;
        i3 = i2 & 4;
        if (i3 == 0) {
        }
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        if ((i & 196608) == 0) {
        }
        if (b33Var.S(i6 & 1, (74899 & i6) == 74898)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(String str, yq yqVar, f13 f13Var, ll5 ll5Var, x13 x13Var, lf1 lf1Var, int i, int i2) {
        int i3;
        yq yqVar2;
        f13 f13Var2;
        int i4;
        ll5 ll5Var2;
        f13 f13Var3;
        x13 x13Var2;
        zb7 zb7VarU;
        str.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1914134744);
        if ((i & 6) == 0) {
            i3 = (b33Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            yqVar2 = yqVar;
            i3 |= b33Var.i(yqVar2) ? 32 : 16;
        } else {
            yqVar2 = yqVar;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                f13Var2 = f13Var;
                i3 |= b33Var.i(f13Var2) ? 256 : 128;
            }
            i4 = i3 | 27648;
            if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
                b33Var.V();
                ll5Var2 = ll5Var;
                f13Var3 = f13Var2;
                x13Var2 = x13Var;
            } else {
                f13 f13Var4 = null;
                if (i5 != 0) {
                    f13Var2 = null;
                }
                ce1 ce1Var = bi1.c;
                z83 z83Var = (z83) b33Var.k(jg1.m);
                Object objP = b33Var.P();
                Object obj = kf1.a;
                if (objP == obj) {
                    objP = fo0.h(b33Var);
                }
                aq5 aq5Var = (aq5) objP;
                il5 il5Var = il5.b;
                ll5 ll5VarJ0 = rr5.j0(l68.h(bi1.O(l68.f(il5Var, 1.0f), bi1.m), 64.0f), 4.0f, 0.0f, 8.0f, 0.0f, 10);
                el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
                int iHashCode = Long.hashCode(b33Var.U);
                sb6 sb6VarM = b33Var.m();
                ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
                ff1.l.getClass();
                b33Var.e0();
                boolean z = b33Var.T;
                do3 do3Var = p74.W0;
                if (z) {
                    b33Var.l(do3Var);
                } else {
                    b33Var.n0();
                }
                ne1 ne1Var = t.O0;
                nl8.B(b33Var, ne1Var, el7VarA);
                ne1 ne1Var2 = t.N0;
                nl8.B(b33Var, ne1Var2, sb6VarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                ne1 ne1Var3 = t.P0;
                nl8.B(b33Var, ne1Var3, numValueOf);
                nl8.y(b33Var);
                ne1 ne1Var4 = t.M0;
                nl8.B(b33Var, ne1Var4, ll5VarB);
                ll5 ll5VarN = k02.N(l68.m(il5Var, 48.0f), aq5Var, 0.0f, 0.8f, b33Var, 3126, 2);
                if (f13Var2 == null) {
                    b33Var.b0(1498778477);
                } else {
                    b33Var.b0(1498778478);
                    boolean zI = b33Var.i(z83Var) | b33Var.g(f13Var2);
                    Object objP2 = b33Var.P();
                    if (zI || objP2 == obj) {
                        objP2 = new sc0(z83Var, f13Var2, (byte) 2);
                        b33Var.k0(objP2);
                    }
                    f13Var4 = (f13) objP2;
                }
                b33Var.q(false);
                ll5 ll5VarA0 = eh9.a0(ll5VarN, aq5Var, null, false, null, null, f13Var4, yqVar2, 444);
                b85 b85VarC = de0.c(t.n0, false);
                int iHashCode2 = Long.hashCode(b33Var.U);
                sb6 sb6VarM2 = b33Var.m();
                ll5 ll5VarB2 = bi1.B(b33Var, ll5VarA0);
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
                hl3 hl3Var = tq1.c;
                e86 e86Var = di3.a;
                hl3 hl3VarF = wl1.f(hl3Var, "back");
                rb2 rb2Var = i89.a;
                fi3.a(hl3VarF, null, l68.m(il5Var, 24.0f), ((k76) b33Var.k(rb2Var)).e, b33Var, 432, 0);
                b33Var.q(true);
                b89 b89VarA = b89.a(((dh9) b33Var.k(i89.b)).b, 0L, hk8.h(20), ax2.l0, null, null, null, hk8.h(0), null, 0, hk8.h(26), null, 0, 16646009);
                long j = ((k76) b33Var.k(rb2Var)).e;
                gl7 gl7Var = gl7.a;
                z69.b(str, rr5.j0(gl7Var.a(il5Var, 1.0f, true), 8.0f, 0.0f, 0.0f, 0.0f, 14), j, 0L, null, 0L, null, 0L, 2, false, 1, 0, b89VarA, b33Var, i4 & 14, 24960, 110584);
                b33Var = b33Var;
                ce1Var.d(gl7Var, b33Var, Integer.valueOf(((i4 >> 9) & 112) | 6));
                b33Var.q(true);
                f13Var3 = f13Var2;
                x13Var2 = ce1Var;
                ll5Var2 = il5Var;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new nm(str, yqVar, f13Var3, ll5Var2, x13Var2, i, i2);
                return;
            }
            return;
        }
        i3 |= 384;
        f13Var2 = f13Var;
        i4 = i3 | 27648;
        if (b33Var.S(i4 & 1, (i4 & 9363) == 9362)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(final String str, final String str2, final List list, final f13 f13Var, hl3 hl3Var, boolean z, boolean z2, final x13 x13Var, lf1 lf1Var, final int i, final int i2) {
        int i3;
        hl3 hl3Var2;
        int i4;
        int i5;
        boolean z3;
        b33 b33Var;
        final boolean z4;
        final hl3 hl3Var3;
        final boolean z5;
        zb7 zb7VarU;
        um umVar;
        um umVar2;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1879376888);
        if ((i & 6) == 0) {
            i3 = (b33Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var2.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? b33Var2.g(list) : b33Var2.i(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var2.i(f13Var) ? 2048 : 1024;
        }
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 |= 24576;
        } else {
            if ((i & 24576) == 0) {
                hl3Var2 = hl3Var;
                i3 |= b33Var2.g(hl3Var2) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= 196608;
            } else {
                if ((196608 & i) == 0) {
                    i3 |= b33Var2.h(z) ? 131072 : 65536;
                }
                i5 = i2 & 64;
                if (i5 == 0) {
                    if ((1572864 & i) == 0) {
                        z3 = z2;
                        i3 |= b33Var2.h(z3) ? 1048576 : 524288;
                    }
                    if ((i & 12582912) == 0) {
                        i3 |= b33Var2.i(x13Var) ? 8388608 : 4194304;
                    }
                    if (b33Var2.S(i3 & 1, (i3 & 4793491) == 4793490)) {
                        b33Var = b33Var2;
                        b33Var.V();
                        z4 = z;
                        hl3Var3 = hl3Var2;
                        z5 = z3;
                    } else {
                        boolean z6 = false;
                        hl3 hl3Var4 = i6 != 0 ? null : hl3Var2;
                        z4 = i4 != 0 ? true : z;
                        boolean z7 = i5 != 0 ? true : z3;
                        k76 k76Var = (k76) b33Var2.k(i89.a);
                        int i7 = i3;
                        boolean z8 = k76Var.n;
                        boolean z9 = ((ez4) b33Var2.k(i89.c)).b;
                        Object objP = b33Var2.P();
                        zh0 zh0Var = kf1.a;
                        Object obj = objP;
                        if (objP == zh0Var) {
                            im1 im1VarS0 = mj7.s0(b33Var2);
                            b33Var2.k0(im1VarS0);
                            obj = im1VarS0;
                        }
                        im1 im1Var = (im1) obj;
                        Object objP2 = b33Var2.P();
                        Object obj2 = objP2;
                        if (objP2 == zh0Var) {
                            um umVarA = rr5.a(0.0f);
                            b33Var2.k0(umVarA);
                            obj2 = umVarA;
                        }
                        um umVar3 = (um) obj2;
                        Object objP3 = b33Var2.P();
                        Object obj3 = objP3;
                        if (objP3 == zh0Var) {
                            um umVarA2 = rr5.a(0.0f);
                            b33Var2.k0(umVarA2);
                            obj3 = umVarA2;
                        }
                        um umVar4 = (um) obj3;
                        Object objP4 = b33Var2.P();
                        Object obj4 = objP4;
                        if (objP4 == zh0Var) {
                            e86 e86VarN = N(Boolean.FALSE);
                            b33Var2.k0(e86VarN);
                            obj4 = e86VarN;
                        }
                        zq5 zq5Var = (zq5) obj4;
                        zq5 zq5VarT = T(f13Var, b33Var2);
                        boolean zI = b33Var2.i(umVar4) | b33Var2.i(umVar3) | b33Var2.h(z9);
                        Object objP5 = b33Var2.P();
                        if (zI || objP5 == zh0Var) {
                            objP5 = new tu3(umVar3, z9, umVar4, z6 ? 1 : 0, (byte) 1);
                            umVar = umVar3;
                            b33Var2.k0(objP5);
                        } else {
                            umVar = umVar3;
                        }
                        mj7.W(b33Var2, (v13) objP5, dj9.a);
                        boolean zI2 = b33Var2.i(im1Var) | b33Var2.i(umVar4) | b33Var2.g(zq5VarT);
                        Object objP6 = b33Var2.P();
                        if (zI2 || objP6 == zh0Var) {
                            objP6 = new a60(im1Var, zq5Var, umVar4, zq5VarT, (byte) 1);
                            umVar2 = umVar4;
                            b33Var2.k0(objP6);
                        } else {
                            umVar2 = umVar4;
                        }
                        f13 f13Var2 = (f13) objP6;
                        String str3 = str == null ? (str2 == null || x13Var != null) ? null : str2 : str;
                        String str4 = (str == null && x13Var == null) ? null : str2;
                        boolean zG = ((458752 & i7) == 131072) | b33Var2.g(f13Var2);
                        Object objP7 = b33Var2.P();
                        Object obj5 = objP7;
                        if (zG || objP7 == zh0Var) {
                            zj1 zj1Var = new zj1(z4, f13Var2, (byte) 2);
                            b33Var2.k0(zj1Var);
                            obj5 = zj1Var;
                        }
                        b33Var = b33Var2;
                        bi1.a((f13) obj5, new h22(z4, false, false, false, 4068), rw.Y(2138869313, new ru3(umVar2, z8, z4, f13Var2, x13Var, umVar, str3, str4, hl3Var4, list, z7, k76Var, (byte) 1), b33Var), b33Var, 384);
                        hl3Var3 = hl3Var4;
                        z5 = z7;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: qu3
                            @Override // defpackage.v13
                            public final Object l(Object obj6, Object obj7) {
                                ((Integer) obj7).getClass();
                                n62.j(str, str2, list, f13Var, hl3Var3, z4, z5, x13Var, (lf1) obj6, o42.t0(i | 1), i2);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i3 |= 1572864;
                z3 = z2;
                if ((i & 12582912) == 0) {
                }
                if (b33Var2.S(i3 & 1, (i3 & 4793491) == 4793490)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            i5 = i2 & 64;
            if (i5 == 0) {
            }
            z3 = z2;
            if ((i & 12582912) == 0) {
            }
            if (b33Var2.S(i3 & 1, (i3 & 4793491) == 4793490)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        hl3Var2 = hl3Var;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        i5 = i2 & 64;
        if (i5 == 0) {
        }
        z3 = z2;
        if ((i & 12582912) == 0) {
        }
        if (b33Var2.S(i3 & 1, (i3 & 4793491) == 4793490)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final qc7 k(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new qc7(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2));
    }

    public static final void l(int i, int i2, lf1 lf1Var, ll5 ll5Var) {
        ll5 ll5Var2;
        String strH;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(967494416);
        int i3 = (b33Var.e(i) ? 4 : 2) | i2 | 48;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            zq5 zq5VarN = m52.n(ln4.m, b33Var);
            zq5 zq5VarN2 = m52.n(rr4.c, b33Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = new c86(SystemClock.elapsedRealtime());
                b33Var.k0(objP);
            }
            c86 c86Var = (c86) objP;
            Long lValueOf = Long.valueOf(((Number) zq5VarN2.getValue()).longValue());
            boolean zG = b33Var.g(zq5VarN2);
            Object objP2 = b33Var.P();
            if (zG || objP2 == zh0Var) {
                objP2 = new kh1(c86Var, zq5VarN2, null, (byte) 28);
                b33Var.k0(objP2);
            }
            mj7.W(b33Var, (v13) objP2, lValueOf);
            k76 k76Var = (k76) b33Var.k(i89.a);
            Integer num = ((kp4) zq5VarN.getValue()).d;
            int iIntValue = num != null ? num.intValue() : 5;
            long jH = c86Var.h();
            long jLongValue = ((Number) zq5VarN2.getValue()).longValue();
            Object of7Var = i >= iIntValue ? new of7(iIntValue) : jLongValue > jH ? new qf7(iIntValue - i, jLongValue - jH) : new pf7(iIntValue - i);
            if (of7Var instanceof of7) {
                b33Var.b0(2049216815);
                int i4 = ((of7) of7Var).a;
                strH = un9.h(R.plurals.live_b57_req_full, i4, new Object[]{Integer.valueOf(i4)}, b33Var);
                b33Var.q(false);
            } else if (of7Var instanceof qf7) {
                b33Var.b0(-898658066);
                long j = ((qf7) of7Var).b;
                if (j < 0) {
                    j = 0;
                }
                int iCeil = (int) Math.ceil(j / 1000.0d);
                strH = un9.h(R.plurals.live_b57_req_wait, iCeil, new Object[]{Integer.valueOf(iCeil)}, b33Var);
                b33Var.q(false);
            } else {
                if (!(of7Var instanceof pf7)) {
                    throw yf9.c(b33Var, 2049213565, false);
                }
                b33Var.b0(2049224529);
                int i5 = ((pf7) of7Var).a;
                strH = un9.h(R.plurals.live_b57_req_left, i5, new Object[]{Integer.valueOf(i5)}, b33Var);
                b33Var.q(false);
            }
            b89 b89Var = ((dh9) b33Var.k(i89.b)).j;
            long j2 = k76Var.f;
            k39 k39Var = new k39(3);
            String str = strH;
            ll5Var2 = il5.b;
            z69.b(str, ll5Var2, j2, 0L, null, 0L, k39Var, 0L, 0, false, 0, 0, b89Var, b33Var, 48, 0, 130040);
            b33Var = b33Var;
        } else {
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new m8(i, i2, ll5Var2);
        }
    }

    public static final void m(String str, ll5 ll5Var, lf1 lf1Var, int i) {
        b33 b33Var;
        str.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1577701032);
        int i2 = i | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            b33Var = b33Var2;
            z69.b(str, rr5.g0(ll5Var, 16.0f, 8.0f), ((k76) b33Var2.k(i89.a)).f, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var2.k(i89.b)).l, b33Var, i2 & 14, 24960, 110584);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wc0(str, ll5Var, i, (byte) 1);
        }
    }

    public static final void n(h38 h38Var, f13 f13Var, lf1 lf1Var, int i) {
        b33 b33Var;
        byte b2;
        f13 f13Var2;
        long j;
        k76 k76Var;
        boolean z;
        ll5 ll5Var;
        ll5 ll5VarY;
        long j2;
        long jC;
        boolean z2;
        boolean z3;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(810201237);
        int i2 = (b33Var2.g(h38Var) ? 4 : 2) | i | (b33Var2.i(f13Var) ? 32 : 16);
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            k76 k76Var2 = (k76) b33Var2.k(i89.a);
            boolean z4 = h38Var.c;
            Boolean bool = h38Var.b;
            long j3 = z4 ? k76Var2.n ? -205359566290944L : -216397632241664L : k76Var2.h;
            Object objP = b33Var2.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var2);
            }
            aq5 aq5Var = (aq5) objP;
            boolean zO0 = tt3.o0(bool, Boolean.TRUE);
            il5 il5Var = il5.b;
            ll5 ll5VarE = cw3.e(l68.j(l68.f(il5Var, 1.0f), 57.0f, 0.0f, 2), aq5Var, b33Var2, 48);
            boolean z5 = h38Var.d;
            if (bool != null) {
                j = j3;
                k76Var = k76Var2;
                ll5VarY = k75.q0(il5Var, zO0, aq5Var, null, z5, new zi7(3), f13Var);
                z = zO0;
                ll5Var = ll5VarE;
            } else {
                j = j3;
                k76Var = k76Var2;
                z = zO0;
                ll5Var = ll5VarE;
                ll5VarY = eh9.Y(il5Var, aq5Var, null, z5, null, new zi7(0), f13Var, 8);
            }
            ll5 ll5VarG0 = rr5.g0(ll5Var.c(ll5VarY), 16.0f, 12.0f);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarG0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z6 = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z6) {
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
            ll5 ll5VarH0 = rr5.h0(il5Var, 30.0f, 0.0f, 2);
            ka1 ka1VarA = ia1.a(rw.e, t.w0, b33Var2, 48);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarH0);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, ka1VarA);
            nl8.B(b33Var2, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB2);
            String str = h38Var.a;
            b89 b89VarA0 = y32.a0(z, b33Var2);
            if (h38Var.d) {
                j2 = j;
                jC = j2;
            } else {
                j2 = j;
                jC = p81.c(j2, 0.3f);
            }
            boolean z7 = z;
            k76 k76Var3 = k76Var;
            z69.b(str, null, jC, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, b89VarA0, b33Var2, 0, 24960, 109562);
            String str2 = h38Var.e;
            if (str2 == null || str2.length() == 0) {
                b33Var = b33Var2;
                b33Var.b0(648955793);
                b33Var.q(false);
            } else {
                b33Var2.b0(648813131);
                z69.b(h38Var.e, rr5.j0(il5Var, 0.0f, 2.0f, 0.0f, 0.0f, 13), k76Var3.f, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, y32.O(b33Var2), b33Var2, 48, 0, 130040);
                b33Var = b33Var2;
                b33Var.q(false);
            }
            b33Var.q(true);
            if (z7) {
                b33Var.b0(1026979429);
                e86 e86Var = di3.a;
                b2 = 16;
                z2 = false;
                z3 = true;
                f13Var2 = f13Var;
                fi3.a(wl1.f(null, "check"), null, l68.m(pe0.a.a(il5Var, t.o0), 22.0f), j2, b33Var, 48, 0);
            } else {
                f13Var2 = f13Var;
                b2 = 16;
                z2 = false;
                z3 = true;
                b33Var.b0(1027073607);
            }
            b33Var.q(z2);
            b33Var.q(z3);
        } else {
            b33Var = b33Var2;
            b2 = 16;
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cy1(h38Var, f13Var2, i, b2);
        }
    }

    public static final void o(ja4 ja4Var, Object obj, int i, Object obj2, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1439843069);
        int i3 = (b33Var.g(ja4Var) ? 4 : 2) | i2 | (b33Var.g(obj) ? 32 : 16) | (b33Var.e(i) ? 256 : 128) | (b33Var.g(obj2) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            ((nn7) obj).b(obj2, rw.Y(980966366, new r(i, ja4Var, obj2), b33Var), b33Var, 48);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh(ja4Var, obj, i, obj2, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object p(wq7 wq7Var, float f, li8 li8Var, fk1 fk1Var) {
        cq7 cq7Var;
        xc7 xc7Var;
        if (fk1Var instanceof cq7) {
            cq7Var = (cq7) fk1Var;
            int i = cq7Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                cq7Var.j0 = i - Integer.MIN_VALUE;
            } else {
                cq7Var = new cq7(fk1Var);
            }
        }
        Object obj = cq7Var.i0;
        int i2 = cq7Var.j0;
        if (i2 == 0) {
            x32.R(obj);
            xc7 xc7Var2 = new xc7();
            v13 dq7Var = new dq7(f, li8Var, xc7Var2, (ek1) null);
            cq7Var.h0 = xc7Var2;
            cq7Var.j0 = 1;
            Object objC = wq7Var.c(fr5.X, dq7Var, cq7Var);
            Object obj2 = jm1.X;
            if (objC == obj2) {
                return obj2;
            }
            xc7Var = xc7Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xc7Var = cq7Var.h0;
            x32.R(obj);
        }
        return new Float(xc7Var.X);
    }

    public static final vx7 q(String str, v62 v62Var, tx7[] tx7VarArr, h13 h13Var) {
        if (rp8.e0(str)) {
            qi0.n("Blank serial names are prohibited");
            return null;
        }
        if (v62Var.equals(cq8.i)) {
            qi0.n("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        l21 l21Var = new l21(str);
        h13Var.b(l21Var);
        return new vx7(str, v62Var, l21Var.c.size(), rt.g1(tx7VarArr), l21Var);
    }

    public static vx7 r(String str, v62 v62Var, tx7[] tx7VarArr) {
        if (rp8.e0(str)) {
            qi0.n("Blank serial names are prohibited");
            return null;
        }
        if (v62Var.equals(cq8.i)) {
            qi0.n("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        l21 l21Var = new l21(str);
        return new vx7(str, v62Var, l21Var.c.size(), rt.g1(tx7VarArr), l21Var);
    }

    public static void s(Context context, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() - 172800000;
        File file = new File(context.getCacheDir(), "poster");
        file.mkdirs();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (!tt3.o0(file2.getName(), str) && file2.lastModified() < jCurrentTimeMillis) {
                    kp2.w0(file2);
                }
            }
        }
    }

    public static final void t(it0 it0Var, m52 m52Var, sj sjVar) {
        m52Var.getClass();
        if (m52Var instanceof u26) {
            it0.r(it0Var, ((u26) m52Var).f);
            return;
        }
        if (m52Var instanceof v26) {
            sjVar.getClass();
            sjVar.k();
            sj.c(sjVar, ((v26) m52Var).f);
            it0Var.l(sjVar);
            return;
        }
        if (m52Var instanceof t26) {
            it0Var.l(((t26) m52Var).f);
        } else {
            k91.d();
        }
    }

    public static void u(short[] sArr, int i, short[] sArr2, int i2, yf2 yf2Var, int i3, short[] sArr3) {
        if (i3 <= 0) {
            sArr[i] = 0;
            sArr2[i2] = 0;
        } else {
            short sD = (short) yf2Var.d(sArr3, w48.L[i3]);
            sArr[i] = sD;
            sArr2[i2] = (short) (i3 - sD);
        }
    }

    public static boolean v(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static float w(float f, float f2, int i) {
        int iMax = Math.max(1, (int) ((f2 * 60.0f) + 0.5f));
        int iMax2 = Math.max(1, (int) ((2.07f * f2 * 60.0f) + 0.5f));
        int iMax3 = Math.max(1, (int) ((f2 * 4.31f * 60.0f) + 0.5f));
        return ((H(f * iMax3, iMax3, i + 202) * 0.25f) + ((H(iMax2 * f, iMax2, i + 101) * 0.5f) + H(iMax * f, iMax, i))) / 1.75f;
    }

    public static hl3 x(String str) {
        switch (str.hashCode()) {
            case -2139862386:
                if (str.equals("discover_tune")) {
                    return w22.C();
                }
                return null;
            case -2008522753:
                if (str.equals("speaker")) {
                    return e32.w();
                }
                return null;
            case -2004880029:
                if (str.equals("graphic_eq")) {
                    return q42.y();
                }
                return null;
            case -1929091532:
                if (str.equals("explicit")) {
                    return f72.F();
                }
                return null;
            case -1884274053:
                if (str.equals("storage")) {
                    return tm8.a();
                }
                return null;
            case -1806623555:
                if (str.equals("slow_video")) {
                    return e32.v();
                }
                return null;
            case -1739141005:
                if (!str.equals("queue_add")) {
                    return null;
                }
                sw8 sw8Var = rg0.a;
                return (hl3) rg0.j.getValue();
            case -1716919957:
                if (str.equals("thumb_down")) {
                    return nl8.o();
                }
                return null;
            case -1613589672:
                if (str.equals("language")) {
                    return nl8.p();
                }
                return null;
            case -1552242998:
                if (str.equals("volume_off")) {
                    return or8.f();
                }
                return null;
            case -1548612125:
                if (str.equals("offline")) {
                    return ym8.q();
                }
                return null;
            case -1409097913:
                if (str.equals("artist")) {
                    return q42.B();
                }
                return null;
            case -1396673086:
                if (str.equals("backup")) {
                    return bi1.t();
                }
                return null;
            case -1368047326:
                if (str.equals("cached")) {
                    return l6a.u();
                }
                return null;
            case -1355030580:
                if (str.equals("coffee")) {
                    return bi1.u();
                }
                return null;
            case -1309148525:
                if (!str.equals("explore")) {
                    return null;
                }
                sw8 sw8Var2 = rg0.a;
                return (hl3) rg0.f.getValue();
            case -1291065759:
                if (str.equals("eye_off")) {
                    return sp8.o();
                }
                return null;
            case -1273775369:
                if (str.equals("previous")) {
                    return d6.L();
                }
                return null;
            case -1270583121:
                if (str.equals("clear_all")) {
                    return yd5.z();
                }
                return null;
            case -1253563503:
                if (str.equals("playlist_remove")) {
                    return k02.C();
                }
                return null;
            case -1196299650:
                if (str.equals("cloud_check")) {
                    return l6a.u();
                }
                return null;
            case -1109732030:
                if (str.equals("layers")) {
                    return n72.B();
                }
                return null;
            case -1097329270:
                if (str.equals("logout")) {
                    return x32.s();
                }
                return null;
            case -1087772684:
                if (!str.equals("lyrics")) {
                    return null;
                }
                sw8 sw8Var3 = rg0.a;
                return (hl3) rg0.k.getValue();
            case -1037596717:
                if (str.equals("text_size")) {
                    return k02.y();
                }
                return null;
            case -992211585:
                if (str.equals("android_auto")) {
                    return o42.P();
                }
                return null;
            case -982462475:
                if (str.equals("trending_up")) {
                    return lo8.e();
                }
                return null;
            case -934531685:
                if (str.equals("repeat")) {
                    return n72.E();
                }
                return null;
            case -934524953:
                if (str.equals("replay")) {
                    return kz7.e0();
                }
                return null;
            case -906336856:
                if (!str.equals("search")) {
                    return null;
                }
                sw8 sw8Var4 = rg0.a;
                return (hl3) rg0.e.getValue();
            case -878512670:
                if (str.equals("fast_forward")) {
                    return s22.I();
                }
                return null;
            case -875211097:
                if (str.equals("volume_down")) {
                    return aq8.h();
                }
                return null;
            case -840442044:
                if (str.equals("unlock")) {
                    return w22.y();
                }
                return null;
            case -838846263:
                if (str.equals("update")) {
                    return hl8.l();
                }
                return null;
            case -838595071:
                if (str.equals("upload")) {
                    return tm8.b();
                }
                return null;
            case -810883302:
                if (str.equals("volume")) {
                    return yr8.e();
                }
                return null;
            case -798910853:
                if (str.equals("palette")) {
                    return q42.A();
                }
                return null;
            case -710136232:
                if (str.equals("search_off")) {
                    return f72.J();
                }
                return null;
            case -620628193:
                if (str.equals("chevron_up")) {
                    return i52.x();
                }
                return null;
            case -600572037:
                if (!str.equals("heart_filled")) {
                    return null;
                }
                sw8 sw8Var5 = rg0.a;
                return (hl3) rg0.i.getValue();
            case -566947070:
                if (str.equals("contrast")) {
                    return l6a.v();
                }
                return null;
            case -560621193:
                if (str.equals("queue_music")) {
                    return y32.J();
                }
                return null;
            case -479587550:
                if (str.equals("fullscreen_exit")) {
                    return y12.Y();
                }
                return null;
            case -425813915:
                if (str.equals("cloud_off")) {
                    return oz.m0();
                }
                return null;
            case -416447130:
                if (str.equals("screenshot")) {
                    return i52.A();
                }
                return null;
            case -314498168:
                if (str.equals("privacy")) {
                    return hk8.j();
                }
                return null;
            case -254865410:
                if (str.equals("seek_forward")) {
                    return s22.I();
                }
                return null;
            case -240883145:
                if (str.equals("romanize")) {
                    return y06.Q();
                }
                return null;
            case -102270099:
                if (str.equals("bitrate")) {
                    return dt1.Z();
                }
                return null;
            case 3617:
                if (str.equals("qr")) {
                    return d6.K();
                }
                return null;
            case 96417:
                if (!str.equals("add")) {
                    return null;
                }
                sw8 sw8Var6 = rg0.a;
                return (hl3) rg0.m.getValue();
            case 97908:
                if (str.equals("bug")) {
                    return k75.P();
                }
                return null;
            case 98260:
                if (str.equals("car")) {
                    return e32.o();
                }
                return null;
            case 106079:
                if (str.equals("key")) {
                    return m52.x();
                }
                return null;
            case 108103:
                if (str.equals("mic")) {
                    return w22.A();
                }
                return null;
            case 110997:
                if (str.equals("pin")) {
                    return w02.b0();
                }
                return null;
            case 114252:
                if (str.equals("sun")) {
                    return k02.z();
                }
                return null;
            case 114581:
                if (str.equals("tab")) {
                    return zl8.c();
                }
                return null;
            case 119839:
                if (str.equals("you")) {
                    return w02.a0();
                }
                return null;
            case 3000946:
                if (str.equals("apps")) {
                    return dt1.X();
                }
                return null;
            case 3015911:
                if (str.equals("back")) {
                    return s55.A();
                }
                return null;
            case 3020035:
                if (str.equals("bell")) {
                    return i52.z();
                }
                return null;
            case 3029653:
                if (str.equals("bolt")) {
                    return sd0.P();
                }
                return null;
            case 3046207:
                if (str.equals("cast")) {
                    return st3.q();
                }
                return null;
            case 3059573:
                if (str.equals("copy")) {
                    return k75.Q();
                }
                return null;
            case 3062416:
                if (str.equals("crop")) {
                    return s38.G0();
                }
                return null;
            case 3088947:
                if (str.equals("dock")) {
                    return a52.F();
                }
                return null;
            case 3091764:
                if (str.equals("drag")) {
                    return d6.E();
                }
                return null;
            case 3108362:
                if (str.equals("edit")) {
                    return i52.w();
                }
                return null;
            case 3148879:
                if (str.equals("font")) {
                    return c0a.k();
                }
                return null;
            case 3181382:
                if (!str.equals("grid")) {
                    return null;
                }
                sw8 sw8Var7 = rg0.a;
                return (hl3) rg0.q.getValue();
            case 3194991:
                if (str.equals("hand")) {
                    return d6.G();
                }
                return null;
            case 3208415:
                if (!str.equals("home")) {
                    return null;
                }
                sw8 sw8Var8 = rg0.a;
                return (hl3) rg0.a.getValue();
            case 3237038:
                if (str.equals("info")) {
                    return w02.W();
                }
                return null;
            case 3321850:
                if (str.equals("link")) {
                    return y12.a0();
                }
                return null;
            case 3322014:
                if (!str.equals("list")) {
                    return null;
                }
                sw8 sw8Var9 = rg0.a;
                return (hl3) rg0.r.getValue();
            case 3327275:
                if (str.equals("lock")) {
                    return s22.L();
                }
                return null;
            case 3357441:
                if (str.equals("moon")) {
                    return rr5.O();
                }
                return null;
            case 3357525:
                if (str.equals("more")) {
                    return n72.C();
                }
                return null;
            case 3377907:
                if (str.equals("next")) {
                    return kz7.g0();
                }
                return null;
            case 3443508:
                if (!str.equals("play")) {
                    return null;
                }
                sw8 sw8Var10 = rg0.a;
                return (hl3) rg0.g.getValue();
            case 3522941:
                if (str.equals("save")) {
                    return w22.B();
                }
                return null;
            case 3526536:
                if (str.equals("send")) {
                    return i52.B();
                }
                return null;
            case 3540562:
                if (str.equals("star")) {
                    return v62.S();
                }
                return null;
            case 3545755:
                if (str.equals("sync")) {
                    return jl8.g();
                }
                return null;
            case 3571704:
                if (str.equals("tune")) {
                    return un9.g();
                }
                return null;
            case 3599307:
                if (str.equals("user")) {
                    return w02.a0();
                }
                return null;
            case 3649301:
                if (str.equals("wifi")) {
                    return tm8.c();
                }
                return null;
            case 36109281:
                if (str.equals("time_auto")) {
                    return kz7.c0();
                }
                return null;
            case 89650992:
                if (str.equals("gradient")) {
                    return y32.H();
                }
                return null;
            case 92896879:
                if (str.equals("album")) {
                    return y76.z();
                }
                return null;
            case 94623710:
                if (str.equals("chart")) {
                    return tt3.A0();
                }
                return null;
            case 94627080:
                if (!str.equals("check")) {
                    return null;
                }
                sw8 sw8Var11 = rg0.a;
                return (hl3) rg0.n.getValue();
            case 94756344:
                if (str.equals("close")) {
                    return mj7.B0();
                }
                return null;
            case 94756405:
                if (str.equals("cloud")) {
                    return rw.G();
                }
                return null;
            case 95852938:
                if (str.equals("drive")) {
                    return tm8.a();
                }
                return null;
            case 96784904:
                if (str.equals("error")) {
                    return e32.p();
                }
                return null;
            case 97513267:
                if (str.equals("flame")) {
                    return w02.Y();
                }
                return null;
            case 98449901:
                if (str.equals("globe")) {
                    return f72.H();
                }
                return null;
            case 99151942:
                if (!str.equals("heart")) {
                    return null;
                }
                sw8 sw8Var12 = rg0.a;
                return (hl3) rg0.h.getValue();
            case 100313435:
                if (str.equals("image")) {
                    return e32.q();
                }
                return null;
            case 104263205:
                if (!str.equals("music")) {
                    return null;
                }
                sw8 sw8Var13 = rg0.a;
                return (hl3) rg0.l.getValue();
            case 106440182:
                if (str.equals("pause")) {
                    return F();
                }
                return null;
            case 106642798:
                if (str.equals("phone")) {
                    return kz7.d0();
                }
                return null;
            case 107944209:
                if (!str.equals("queue")) {
                    return null;
                }
                sw8 sw8Var14 = rg0.a;
                return (hl3) rg0.j.getValue();
            case 108270587:
                if (str.equals("radio")) {
                    return m52.A();
                }
                return null;
            case 109250890:
                if (str.equals("scale")) {
                    return eh9.h0();
                }
                return null;
            case 109400031:
                if (str.equals("share")) {
                    return o42.R();
                }
                return null;
            case 109641799:
                if (str.equals("speed")) {
                    return x32.w();
                }
                return null;
            case 109854522:
                if (str.equals("swipe")) {
                    return hk8.i();
                }
                return null;
            case 110066619:
                if (str.equals("fullscreen")) {
                    return s22.J();
                }
                return null;
            case 110364485:
                if (str.equals("timer")) {
                    return lp8.g();
                }
                return null;
            case 110621496:
                if (str.equals("trash")) {
                    return k02.w();
                }
                return null;
            case 112202875:
                if (str.equals("video")) {
                    return zl8.f();
                }
                return null;
            case 112204398:
                if (str.equals("views")) {
                    return n72.F();
                }
                return null;
            case 166208699:
                if (!str.equals("library")) {
                    return null;
                }
                sw8 sw8Var15 = rg0.a;
                return (hl3) rg0.c.getValue();
            case 284940738:
                if (str.equals("manage_search")) {
                    return w22.z();
                }
                return null;
            case 370591058:
                if (str.equals("more_horiz")) {
                    return E();
                }
                return null;
            case 389014048:
                if (str.equals("open_external")) {
                    return e32.u();
                }
                return null;
            case 576257062:
                if (str.equals("chevron_down")) {
                    return m52.v();
                }
                return null;
            case 580513972:
                if (str.equals("playlist_add")) {
                    return G();
                }
                return null;
            case 684290078:
                if (str.equals("hide_image")) {
                    return w22.x();
                }
                return null;
            case 696834840:
                if (!str.equals("chevron_right")) {
                    return null;
                }
                sw8 sw8Var16 = rg0.a;
                return (hl3) rg0.o.getValue();
            case 697542153:
                if (str.equals("cast_connected")) {
                    return dt1.Y();
                }
                return null;
            case 816518529:
                if (str.equals("playlist_play")) {
                    return n72.D();
                }
                return null;
            case 828979790:
                if (str.equals("seek_back")) {
                    return w22.w();
                }
                return null;
            case 843529938:
                if (str.equals("equalizer")) {
                    return w22.v();
                }
                return null;
            case 926934164:
                if (str.equals("history")) {
                    return o32.L();
                }
                return null;
            case 949122880:
                if (str.equals("security")) {
                    return k02.E();
                }
                return null;
            case 1017542368:
                if (str.equals("event_repeat")) {
                    return t32.x();
                }
                return null;
            case 1049576761:
                if (str.equals("offline_pin")) {
                    return k02.B();
                }
                return null;
            case 1097519758:
                if (str.equals("restore")) {
                    return o32.N();
                }
                return null;
            case 1124446108:
                if (str.equals("warning")) {
                    return hk8.k();
                }
                return null;
            case 1159906754:
                if (str.equals("repeat_one")) {
                    return w02.e0();
                }
                return null;
            case 1167537664:
                if (str.equals("delete_history")) {
                    return t32.y();
                }
                return null;
            case 1427818632:
                if (str.equals("download")) {
                    return (hl3) rg0.p.getValue();
                }
                return null;
            case 1434631203:
                if (str.equals("settings")) {
                    return y12.c0();
                }
                return null;
            case 1439050117:
                if (str.equals("auto_fix")) {
                    return k75.O();
                }
                return null;
            case 1450415247:
                if (str.equals("arrow_forward")) {
                    return yd5.y();
                }
                return null;
            case 1522879408:
                if (str.equals("linear_scale")) {
                    return d6.I();
                }
                return null;
            case 1566927268:
                if (str.equals("thumb_up")) {
                    return zl8.d();
                }
                return null;
            case 1591835182:
                if (str.equals("add_circle")) {
                    return yd5.x();
                }
                return null;
            case 1602369892:
                if (str.equals("edit_pen")) {
                    return i52.w();
                }
                return null;
            case 1653422039:
                if (str.equals("file_export")) {
                    return zl8.e();
                }
                return null;
            case 1660983644:
                if (str.equals("timer_down")) {
                    return f72.G();
                }
                return null;
            case 1730087671:
                if (!str.equals("nav_bar")) {
                    return null;
                }
                e86 e86Var = di3.a;
                return di3.c("nav_bar", "24,24,0;S2.4,rr|M6 4h12a2 2 0 0 1 2 2v12a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V6a2 2 0 0 1 2-2Z;S2.4,|M4 15.1h16", null, false);
            case 1789464955:
                if (str.equals("database")) {
                    return dt1.Z();
                }
                return null;
            case 1813421431:
                if (str.equals("more_time")) {
                    return f72.I();
                }
                return null;
            case 1901043637:
                if (str.equals("location")) {
                    return y12.b0();
                }
                return null;
            case 1925732556:
                if (str.equals("droplet")) {
                    return hl8.m();
                }
                return null;
            case 1968882350:
                if (str.equals("bluetooth")) {
                    return rw.F();
                }
                return null;
            case 2005378358:
                if (str.equals("bookmark")) {
                    return sg0.R();
                }
                return null;
            case 2039141159:
                if (!str.equals("downloaded")) {
                    return null;
                }
                hl3 hl3Var = m52.a;
                if (hl3Var != null) {
                    return hl3Var;
                }
                gl3 gl3Var = new gl3("Rounded.DownloadDone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                nb8 nb8Var = new nb8(-72057594037927936L);
                w86 w86Var = new w86();
                w86Var.j(6.0f, 18.0f);
                w86Var.g(12.0f);
                w86Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                w86Var.l(-0.45f, 1.0f, -1.0f, 1.0f);
                w86Var.h(6.0f, 20.0f);
                w86Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                w86Var.l(0.45f, -1.0f, 1.0f, -1.0f);
                w86Var.c();
                w86Var.j(11.01f, 13.9f);
                w86Var.e(-0.78f, 0.77f, -2.04f, 0.77f, -2.82f, -0.01f);
                w86Var.h(6.0f, 11.7f);
                w86Var.e(-0.55f, -0.55f, -0.54f, -1.44f, 0.03f, -1.97f);
                w86Var.e(0.54f, -0.52f, 1.4f, -0.5f, 1.92f, 0.02f);
                w86Var.h(9.6f, 11.4f);
                w86Var.i(6.43f, -6.43f);
                w86Var.e(0.54f, -0.54f, 1.41f, -0.54f, 1.95f, 0.0f);
                w86Var.i(0.04f, 0.04f);
                w86Var.e(0.54f, 0.54f, 0.54f, 1.42f, -0.01f, 1.96f);
                w86Var.i(-7.0f, 6.93f);
                w86Var.c();
                gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
                hl3 hl3VarD = gl3Var.d();
                m52.a = hl3VarD;
                return hl3VarD;
            case 2061493789:
                if (!str.equals("sparkles")) {
                    return null;
                }
                hl3 hl3Var2 = tt3.i;
                if (hl3Var2 != null) {
                    return hl3Var2;
                }
                gl3 gl3Var2 = new gl3("Rounded.AutoAwesome", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                nb8 nb8Var2 = new nb8(-72057594037927936L);
                w86 w86VarE = um2.e(19.46f, 8.0f, 0.79f, -1.75f);
                w86VarE.h(22.0f, 5.46f);
                w86VarE.e(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
                w86VarE.i(-1.75f, -0.79f);
                w86VarE.h(19.46f, 2.0f);
                w86VarE.e(-0.18f, -0.39f, -0.73f, -0.39f, -0.91f, 0.0f);
                w86VarE.i(-0.79f, 1.75f);
                w86VarE.h(16.0f, 4.54f);
                w86VarE.e(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
                w86VarE.i(1.75f, 0.79f);
                w86VarE.h(18.54f, 8.0f);
                w86VarE.d(18.72f, 8.39f, 19.28f, 8.39f, 19.46f, 8.0f);
                u06.y(w86VarE, 11.5f, 9.5f, 9.91f, 6.0f);
                w86VarE.d(9.56f, 5.22f, 8.44f, 5.22f, 8.09f, 6.0f);
                w86VarE.h(6.5f, 9.5f);
                w86VarE.h(3.0f, 11.09f);
                w86VarE.e(-0.78f, 0.36f, -0.78f, 1.47f, 0.0f, 1.82f);
                w86VarE.i(3.5f, 1.59f);
                w86VarE.h(8.09f, 18.0f);
                w86VarE.e(0.36f, 0.78f, 1.47f, 0.78f, 1.82f, 0.0f);
                w86VarE.i(1.59f, -3.5f);
                w86VarE.i(3.5f, -1.59f);
                w86VarE.e(0.78f, -0.36f, 0.78f, -1.47f, 0.0f, -1.82f);
                w86VarE.h(11.5f, 9.5f);
                w86VarE.c();
                w86VarE.j(18.54f, 16.0f);
                w86VarE.i(-0.79f, 1.75f);
                w86VarE.h(16.0f, 18.54f);
                w86VarE.e(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
                w86VarE.i(1.75f, 0.79f);
                w86VarE.h(18.54f, 22.0f);
                w86VarE.e(0.18f, 0.39f, 0.73f, 0.39f, 0.91f, 0.0f);
                w86VarE.i(0.79f, -1.75f);
                w86VarE.h(22.0f, 19.46f);
                w86VarE.e(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
                w86VarE.i(-1.75f, -0.79f);
                w86VarE.h(19.46f, 16.0f);
                w86VarE.d(19.28f, 15.61f, 18.72f, 15.61f, 18.54f, 16.0f);
                w86VarE.c();
                gl3.c(gl3Var2, w86VarE.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
                hl3 hl3VarD2 = gl3Var2.d();
                tt3.i = hl3VarD2;
                return hl3VarD2;
            case 2072332025:
                if (!str.equals("shuffle")) {
                    return null;
                }
                hl3 hl3Var3 = v62.g;
                if (hl3Var3 != null) {
                    return hl3Var3;
                }
                gl3 gl3Var3 = new gl3("Rounded.Shuffle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                nb8 nb8Var3 = new nb8(-72057594037927936L);
                w86 w86VarG = u06.g(10.59f, 9.17f, 6.12f, 4.7f);
                w86VarG.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                w86VarG.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                w86VarG.i(4.46f, 4.46f);
                w86VarG.i(1.42f, -1.4f);
                w86VarG.c();
                w86VarG.j(15.35f, 4.85f);
                w86VarG.i(1.19f, 1.19f);
                w86VarG.h(4.7f, 17.88f);
                w86VarG.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                w86VarG.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                w86VarG.h(17.96f, 7.46f);
                w86VarG.i(1.19f, 1.19f);
                w86VarG.e(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.36f);
                w86VarG.h(20.0f, 4.5f);
                w86VarG.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
                w86VarG.g(-3.79f);
                w86VarG.e(-0.45f, 0.0f, -0.67f, 0.54f, -0.36f, 0.85f);
                w86VarG.c();
                w86VarG.j(14.83f, 13.41f);
                w86VarG.i(-1.41f, 1.41f);
                w86VarG.i(3.13f, 3.13f);
                w86VarG.i(-1.2f, 1.2f);
                w86VarG.e(-0.31f, 0.31f, -0.09f, 0.85f, 0.36f, 0.85f);
                w86VarG.g(3.79f);
                w86VarG.e(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
                w86VarG.n(-3.79f);
                w86VarG.e(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
                w86VarG.i(-1.19f, 1.19f);
                w86VarG.i(-3.13f, -3.14f);
                w86VarG.c();
                gl3.c(gl3Var3, w86VarG.a, 0, nb8Var3, null, 1.0f, 0, 2, 1.0f, 14336);
                hl3 hl3VarD3 = gl3Var3.d();
                v62.g = hl3VarD3;
                return hl3VarD3;
            case 2084132066:
                if (!str.equals("home_outline")) {
                    return null;
                }
                hl3 hl3Var4 = o42.a;
                if (hl3Var4 != null) {
                    return hl3Var4;
                }
                gl3 gl3Var4 = new gl3("Outlined.Home", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                nb8 nb8Var4 = new nb8(-72057594037927936L);
                w86 w86Var2 = new w86();
                w86Var2.j(12.0f, 5.69f);
                w86Var2.i(5.0f, 4.5f);
                w86Var2.m(18.0f);
                w86Var2.g(-2.0f);
                w86Var2.n(-6.0f);
                w86Var2.f(9.0f);
                w86Var2.n(6.0f);
                w86Var2.f(7.0f);
                w86Var2.n(-7.81f);
                w86Var2.i(5.0f, -4.5f);
                w86Var2.j(12.0f, 3.0f);
                w86Var2.h(2.0f, 12.0f);
                w86Var2.g(3.0f);
                w86Var2.n(8.0f);
                w86Var2.g(6.0f);
                w86Var2.n(-6.0f);
                w86Var2.g(2.0f);
                w86Var2.n(6.0f);
                w86Var2.g(6.0f);
                w86Var2.n(-8.0f);
                w86Var2.g(3.0f);
                w86Var2.h(12.0f, 3.0f);
                w86Var2.c();
                gl3.c(gl3Var4, w86Var2.a, 0, nb8Var4, null, 1.0f, 0, 2, 1.0f, 14336);
                hl3 hl3VarD4 = gl3Var4.d();
                o42.a = hl3VarD4;
                return hl3VarD4;
            case 2092349259:
                if (str.equals("cloud_upload")) {
                    return bi1.t();
                }
                return null;
            case 2093667819:
                if (!str.equals("similar")) {
                    return null;
                }
                hl3 hl3Var5 = q42.X;
                if (hl3Var5 != null) {
                    return hl3Var5;
                }
                gl3 gl3Var5 = new gl3("Rounded.FilterNone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                nb8 nb8Var5 = new nb8(-72057594037927936L);
                w86 w86VarD = yf9.d(2.0f, 5.0f);
                w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                w86VarD.n(15.0f);
                w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                w86VarD.g(15.0f);
                w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                w86VarD.l(-0.45f, -1.0f, -1.0f, -1.0f);
                w86VarD.h(4.0f, 21.0f);
                w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                w86VarD.h(3.0f, 6.0f);
                w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                u06.y(w86VarD, 21.0f, 1.0f, 7.0f, 1.0f);
                w86VarD.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                w86VarD.n(14.0f);
                w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                w86VarD.g(14.0f);
                w86VarD.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                w86VarD.h(23.0f, 3.0f);
                w86VarD.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                u06.y(w86VarD, 20.0f, 17.0f, 8.0f, 17.0f);
                w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                w86VarD.h(7.0f, 4.0f);
                w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                w86VarD.g(12.0f);
                w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                w86VarD.n(12.0f);
                w86VarD.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                w86VarD.c();
                gl3.c(gl3Var5, w86VarD.a, 0, nb8Var5, null, 1.0f, 0, 2, 1.0f, 14336);
                hl3 hl3VarD5 = gl3Var5.d();
                q42.X = hl3VarD5;
                return hl3VarD5;
            case 2094462387:
                if (str.equals("skip_next")) {
                    return kz7.g0();
                }
                return null;
            default:
                return null;
        }
    }

    public static wz6 y(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return wz6.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return wz6.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return wz6.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return wz6.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return wz6.SPDY_3;
        }
        if (str.equals("quic")) {
            return wz6.QUIC;
        }
        ju1.q("Unexpected protocol: ".concat(str));
        return null;
    }

    public static String z(String str) {
        switch (str.hashCode()) {
            case -2008522753:
                if (str.equals("speaker")) {
                    return "24,24,0;S2,rr|M6 2h12a2 2 0 0 1 2 2v16a2 2 0 0 1 -2 2h-12a2 2 0 0 1 -2 -2v-16a2 2 0 0 1 2 -2Z;S2,rr|M12 6h.01;S2,rr|M8 14a4 4 0 1 0 8 0a4 4 0 1 0 -8 0Z;S2,rr|M12 14h.01";
                }
                return null;
            case -1884274053:
                if (str.equals("storage")) {
                    return "24,24,0;S2,rr|M10 16h.01;S2,rr|M2.212 11.577a2 2 0 0 0-.212.896V18a2 2 0 0 0 2 2h16a2 2 0 0 0 2-2v-5.527a2 2 0 0 0-.212-.896L18.55 5.11A2 2 0 0 0 16.76 4H7.24a2 2 0 0 0-1.79 1.11z;S2,rr|M21.946 12.013H2.054;S2,rr|M6 16h.01";
                }
                return null;
            case -1613589672:
                if (str.equals("language")) {
                    return "24,24,0;S2,rr|m5 8 6 6;S2,rr|m4 14 6-6 2-3;S2,rr|M2 5h12;S2,rr|M7 2h1;S2,rr|m22 22-5-10-5 10;S2,rr|M14 18h6";
                }
                return null;
            case -1552242998:
                if (str.equals("volume_off")) {
                    return "24,24,0;S2,rr|M11 4.702a.7.7 0 0 0-1.203-.498L6.413 7.587A1.4 1.4 0 0 1 5.416 8H3a1 1 0 0 0-1 1v6a1 1 0 0 0 1 1h2.416a1.4 1.4 0 0 1 .997.413l3.383 3.384A.7.7 0 0 0 11 19.298z;S2,rr|m16.5 14.5 5-5;S2,rr|m16.5 9.5 5 5";
                }
                return null;
            case -1548612125:
                if (str.equals("offline")) {
                    return "24,24,0;S2,rr|M12 20h.01;S2,rr|M8.5 16.429a5 5 0 0 1 7 0;S2,rr|M5 12.859a10 10 0 0 1 5.17-2.69;S2,rr|M19 12.859a10 10 0 0 0-2.007-1.523;S2,rr|M2 8.82a15 15 0 0 1 4.177-2.643;S2,rr|M22 8.82a15 15 0 0 0-11.288-3.764;S2,rr|m2 2 20 20";
                }
                return null;
            case -1409097913:
                if (str.equals("artist")) {
                    return "24,24,0;S2,rr|M12 19v3;S2,rr|M19 10v2a7 7 0 0 1-14 0v-2;S2,rr|M12 2h0a3 3 0 0 1 3 3v7a3 3 0 0 1 -3 3h0a3 3 0 0 1 -3 -3v-7a3 3 0 0 1 3 -3Z";
                }
                return null;
            case -1396673086:
                if (str.equals("backup")) {
                    return "24,24,0;S2,rr|M3 3h18a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-18a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z;S2,rr|M4 8v11a2 2 0 0 0 2 2h2;S2,rr|M20 8v11a2 2 0 0 1-2 2h-2;S2,rr|m9 15 3-3 3 3;S2,rr|M12 12v9";
                }
                return null;
            case -1355030580:
                if (str.equals("coffee")) {
                    return "24,24,0;S2,rr|M10 2v2;S2,rr|M14 2v2;S2,rr|M16 8a1 1 0 0 1 1 1v8a4 4 0 0 1-4 4H7a4 4 0 0 1-4-4V9a1 1 0 0 1 1-1h14a4 4 0 1 1 0 8h-1;S2,rr|M6 2v2";
                }
                return null;
            case -1291065759:
                if (str.equals("eye_off")) {
                    return "24,24,0;S2,rr|M10.733 5.076a10.744 10.744 0 0 1 11.205 6.575 1 1 0 0 1 0 .696 10.747 10.747 0 0 1-1.444 2.49;S2,rr|M14.084 14.158a3 3 0 0 1-4.242-4.242;S2,rr|M17.479 17.499a10.75 10.75 0 0 1-15.417-5.151 1 1 0 0 1 0-.696 10.75 10.75 0 0 1 4.446-5.143;S2,rr|m2 2 20 20";
                }
                return null;
            case -1253563503:
                if (str.equals("playlist_remove")) {
                    return "24,24,0;S2,rr|M16 5H3;S2,rr|M11 12H3;S2,rr|M16 19H3;S2,rr|m15.5 9.5 5 5;S2,rr|m20.5 9.5-5 5";
                }
                return null;
            case -1179387371:
                if (str.equals("island")) {
                    return "24,24,0;S2,rr|m10.5 20.5 10-10a4.95 4.95 0 1 0-7-7l-10 10a4.95 4.95 0 1 0 7 7Z;S2,rr|m8.5 8.5 7 7";
                }
                return null;
            case -1109732030:
                if (str.equals("layers")) {
                    return "24,24,0;S2,rr|M12.83 2.18a2 2 0 0 0-1.66 0L2.6 6.08a1 1 0 0 0 0 1.83l8.58 3.91a2 2 0 0 0 1.66 0l8.58-3.9a1 1 0 0 0 0-1.83z;S2,rr|M2 12a1 1 0 0 0 .58.91l8.6 3.91a2 2 0 0 0 1.65 0l8.58-3.9A1 1 0 0 0 22 12;S2,rr|M2 17a1 1 0 0 0 .58.91l8.6 3.91a2 2 0 0 0 1.65 0l8.58-3.9A1 1 0 0 0 22 17";
                }
                return null;
            case -1097329270:
                if (str.equals("logout")) {
                    return "24,24,0;S2,rr|m16 17 5-5-5-5;S2,rr|M21 12H9;S2,rr|M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4";
                }
                return null;
            case -1087772684:
                if (str.equals("lyrics")) {
                    return "24,24,0;S2,rr|m11 7.601-5.994 8.19a1 1 0 0 0 .1 1.298l.817.818a1 1 0 0 0 1.314.087L15.09 12;S2,rr|M16.5 21.174C15.5 20.5 14.372 20 13 20c-2.058 0-3.928 2.356-6 2-2.072-.356-2.775-3.369-1.5-4.5;S2,rr|M11 7a5 5 0 1 0 10 0a5 5 0 1 0 -10 0Z";
                }
                return null;
            case -1037596717:
                if (str.equals("text_size")) {
                    return "24,24,0;S2,rr|m15 16 2.536-7.328a1.02 1.02 1 0 1 1.928 0L22 16;S2,rr|M15.697 14h5.606;S2,rr|m2 16 4.039-9.69a.5.5 0 0 1 .923 0L11 16;S2,rr|M3.304 13h6.392";
                }
                return null;
            case -934531685:
                if (str.equals("repeat")) {
                    return "24,24,0;S2,rr|m17 2 4 4-4 4;S2,rr|M3 11v-1a4 4 0 0 1 4-4h14;S2,rr|m7 22-4-4 4-4;S2,rr|M21 13v1a4 4 0 0 1-4 4H3";
                }
                return null;
            case -906336856:
                if (str.equals("search")) {
                    return "24,24,0;S2,rr|m21 21-4.34-4.34;S2,rr|M3 11a8 8 0 1 0 16 0a8 8 0 1 0 -16 0Z";
                }
                return null;
            case -840442044:
                if (str.equals("unlock")) {
                    return "24,24,0;S2,rr|M5 11h14a2 2 0 0 1 2 2v7a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-7a2 2 0 0 1 2 -2Z;S2,rr|M7 11V7a5 5 0 0 1 9.9-1";
                }
                return null;
            case -838846263:
                if (str.equals("update")) {
                    return "24,24,0;S2,rr|M3 12a9 9 0 0 1 9-9 9.75 9.75 0 0 1 6.74 2.74L21 8;S2,rr|M21 3v5h-5;S2,rr|M21 12a9 9 0 0 1-9 9 9.75 9.75 0 0 1-6.74-2.74L3 16;S2,rr|M8 16H3v5";
                }
                return null;
            case -810883302:
                if (str.equals("volume")) {
                    return "24,24,0;S2,rr|M11 4.702a.705.705 0 0 0-1.203-.498L6.413 7.587A1.4 1.4 0 0 1 5.416 8H3a1 1 0 0 0-1 1v6a1 1 0 0 0 1 1h2.416a1.4 1.4 0 0 1 .997.413l3.383 3.384A.705.705 0 0 0 11 19.298z;S2,rr|M16 9a5 5 0 0 1 0 6;S2,rr|M19.364 18.364a9 9 0 0 0 0-12.728";
                }
                return null;
            case -798910853:
                if (str.equals("palette")) {
                    return "24,24,0;S2,rr|M12 22a1 1 0 0 1 0-20 10 9 0 0 1 10 9 5 5 0 0 1-5 5h-2.25a1.75 1.75 0 0 0-1.4 2.8l.3.4a1.75 1.75 0 0 1-1.4 2.8z;B2,rr|M13 6.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z;B2,rr|M17 10.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z;B2,rr|M6 12.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z;B2,rr|M8 7.5a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z";
                }
                return null;
            case -620628193:
                if (str.equals("chevron_up")) {
                    return "24,24,0;S2,rr|m18 15-6-6-6 6";
                }
                return null;
            case -600572037:
                if (str.equals("heart_filled")) {
                    return "24,24,0;B2,rr|M2 9.5a5.5 5.5 0 0 1 9.591-3.676.56.56 0 0 0 .818 0A5.49 5.49 0 0 1 22 9.5c0 2.29-1.5 4-3 5.5l-5.492 5.313a2 2 0 0 1-3 .019L5 15c-1.5-1.5-3-3.2-3-5.5";
                }
                return null;
            case -566947070:
                if (str.equals("contrast")) {
                    return "24,24,0;S2,rr|M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z;S2,rr|M12 18a6 6 0 0 0 0-12v12z";
                }
                return null;
            case -314498168:
                if (str.equals("privacy")) {
                    return "24,24,0;S2,rr|M20 13c0 5-3.5 7.5-7.66 8.95a1 1 0 0 1-.67-.01C7.5 20.5 4 18 4 13V6a1 1 0 0 1 1-1c2 0 4.5-1.2 6.24-2.72a1.17 1.17 0 0 1 1.52 0C14.51 3.81 17 5 19 5a1 1 0 0 1 1 1z";
                }
                return null;
            case -254865410:
                if (str.equals("seek_forward")) {
                    return "24,24,0;S2,rr|M21 12a9 9 0 1 1-9-9c2.52 0 4.93 1 6.74 2.74L21 8;S2,rr|M21 3v5h-5";
                }
                return null;
            case 3617:
                if (str.equals("qr")) {
                    return "24,24,0;S2,rr|M4 3h3a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-3a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z;S2,rr|M17 3h3a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-3a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z;S2,rr|M4 16h3a1 1 0 0 1 1 1v3a1 1 0 0 1 -1 1h-3a1 1 0 0 1 -1 -1v-3a1 1 0 0 1 1 -1Z;S2,rr|M21 16h-3a2 2 0 0 0-2 2v3;S2,rr|M21 21v.01;S2,rr|M12 7v3a2 2 0 0 1-2 2H7;S2,rr|M3 12h.01;S2,rr|M12 3h.01;S2,rr|M12 16v.01;S2,rr|M16 12h1;S2,rr|M21 12v.01;S2,rr|M12 21v-1";
                }
                return null;
            case 96417:
                if (str.equals("add")) {
                    return "24,24,0;S2,rr|M5 12h14;S2,rr|M12 5v14";
                }
                return null;
            case 97908:
                if (str.equals("bug")) {
                    return "24,24,0;S2,rr|M12 20v-9;S2,rr|M14 7a4 4 0 0 1 4 4v3a6 6 0 0 1-12 0v-3a4 4 0 0 1 4-4z;S2,rr|M14.12 3.88 16 2;S2,rr|M21 21a4 4 0 0 0-3.81-4;S2,rr|M21 5a4 4 0 0 1-3.55 3.97;S2,rr|M22 13h-4;S2,rr|M3 21a4 4 0 0 1 3.81-4;S2,rr|M3 5a4 4 0 0 0 3.55 3.97;S2,rr|M6 13H2;S2,rr|m8 2 1.88 1.88;S2,rr|M9 7.13V6a3 3 0 1 1 6 0v1.13";
                }
                return null;
            case 98260:
                if (str.equals("car")) {
                    return "24,24,0;S2,rr|M19 17h2c.6 0 1-.4 1-1v-3c0-.9-.7-1.7-1.5-1.9C18.7 10.6 16 10 16 10s-1.3-1.4-2.2-2.3c-.5-.4-1.1-.7-1.8-.7H5c-.6 0-1.1.4-1.4.9l-1.4 2.9A3.7 3.7 0 0 0 2 12v4c0 .6.4 1 1 1h2;S2,rr|M5 17a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z;S2,rr|M9 17h6;S2,rr|M15 17a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z";
                }
                return null;
            case 108103:
                if (str.equals("mic")) {
                    return "24,24,0;S2,rr|M12 19v3;S2,rr|M19 10v2a7 7 0 0 1-14 0v-2;S2,rr|M12 2h0a3 3 0 0 1 3 3v7a3 3 0 0 1 -3 3h0a3 3 0 0 1 -3 -3v-7a3 3 0 0 1 3 -3Z";
                }
                return null;
            case 110997:
                if (str.equals("pin")) {
                    return "24,24,0;S2,rr|M12 17v5;S2,rr|M9 10.76a2 2 0 0 1-1.11 1.79l-1.78.9A2 2 0 0 0 5 15.24V16a1 1 0 0 0 1 1h12a1 1 0 0 0 1-1v-.76a2 2 0 0 0-1.11-1.79l-1.78-.9A2 2 0 0 1 15 10.76V7a1 1 0 0 1 1-1 2 2 0 0 0 0-4H8a2 2 0 0 0 0 4 1 1 0 0 1 1 1z";
                }
                return null;
            case 114252:
                if (str.equals("sun")) {
                    return "24,24,0;S2,rr|M8 12a4 4 0 1 0 8 0a4 4 0 1 0 -8 0Z;S2,rr|M12 2v2;S2,rr|M12 20v2;S2,rr|m4.93 4.93 1.41 1.41;S2,rr|m17.66 17.66 1.41 1.41;S2,rr|M2 12h2;S2,rr|M20 12h2;S2,rr|m6.34 17.66-1.41 1.41;S2,rr|m19.07 4.93-1.41 1.41";
                }
                return null;
            case 114581:
                if (str.equals("tab")) {
                    return "24,24,0;S2,rr|M4 4h16a2 2 0 0 1 2 2v12a2 2 0 0 1 -2 2h-16a2 2 0 0 1 -2 -2v-12a2 2 0 0 1 2 -2Z;S2,rr|M10 4v4;S2,rr|M2 8h20;S2,rr|M6 4v4";
                }
                return null;
            case 119839:
                if (str.equals("you")) {
                    return "24,24,0;S2,rr|M17.925 20.056a6 6 0 0 0-11.851.001;S2,rr|M8 11a4 4 0 1 0 8 0a4 4 0 1 0 -8 0Z;S2,rr|M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z";
                }
                return null;
            case 3000946:
                if (str.equals("apps")) {
                    return "24,24,0;S2,rr|M4 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z;S2,rr|M15 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z;S2,rr|M15 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z;S2,rr|M4 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z";
                }
                return null;
            case 3015911:
                if (str.equals("back")) {
                    return "24,24,0;S2,rr|m15 18-6-6 6-6";
                }
                return null;
            case 3020035:
                if (str.equals("bell")) {
                    return "24,24,0;S2,rr|M10.268 21a2 2 0 0 0 3.464 0;S2,rr|M3.262 15.326A1 1 0 0 0 4 17h16a1 1 0 0 0 .74-1.673C19.41 13.956 18 12.499 18 8A6 6 0 0 0 6 8c0 4.499-1.411 5.956-2.738 7.326";
                }
                return null;
            case 3029653:
                if (str.equals("bolt")) {
                    return "24,24,0;S2,rr|M15.914 4a1.5 1.5 0 00-2.474-1.561l-9 9A1.5 1.5 0 005.5 14h4.002a.5.5 0 01.471.666L8.086 20a1.5 1.5 0 002.475 1.56l9-9A1.5 1.5 0 0018.5 10h-3.997a.5.5 0 01-.472-.667z";
                }
                return null;
            case 3046207:
                if (str.equals("cast")) {
                    return "24,24,0;S2,rr|M2 8V6a2 2 0 0 1 2-2h16a2 2 0 0 1 2 2v12a2 2 0 0 1-2 2h-6;S2,rr|M2 12a9 9 0 0 1 8 8;S2,rr|M2 16a5 5 0 0 1 4 4;S2,rr|M2 20L2.01 20";
                }
                return null;
            case 3059573:
                if (str.equals("copy")) {
                    return "24,24,0;S2,rr|M10 8h10a2 2 0 0 1 2 2v10a2 2 0 0 1 -2 2h-10a2 2 0 0 1 -2 -2v-10a2 2 0 0 1 2 -2Z;S2,rr|M4 16c-1.1 0-2-.9-2-2V4c0-1.1.9-2 2-2h10c1.1 0 2 .9 2 2";
                }
                return null;
            case 3062416:
                if (str.equals("crop")) {
                    return "24,24,0;S2,rr|M6 2v14a2 2 0 0 0 2 2h14;S2,rr|M18 22V8a2 2 0 0 0-2-2H2";
                }
                return null;
            case 3088947:
                if (str.equals("dock")) {
                    return "24,24,0;S2,rr|M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z;S2,rr|M3 15h18";
                }
                return null;
            case 3091764:
                if (str.equals("drag")) {
                    return "24,24,0;S2,rr|M8 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z;S2,rr|M8 5a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z;S2,rr|M8 19a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z;S2,rr|M14 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z;S2,rr|M14 5a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z;S2,rr|M14 19a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z";
                }
                return null;
            case 3148879:
                if (str.equals("font")) {
                    return "24,24,0;S2,rr|M12 4v16;S2,rr|M4 7V5a1 1 0 0 1 1-1h14a1 1 0 0 1 1 1v2;S2,rr|M9 20h6";
                }
                return null;
            case 3181382:
                if (str.equals("grid")) {
                    return "24,24,0;S2,rr|M4 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z;S2,rr|M15 3h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z;S2,rr|M15 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z;S2,rr|M4 14h5a1 1 0 0 1 1 1v5a1 1 0 0 1 -1 1h-5a1 1 0 0 1 -1 -1v-5a1 1 0 0 1 1 -1Z";
                }
                return null;
            case 3194991:
                if (str.equals("hand")) {
                    return "24,24,0;S2,rr|M18 11V6a2 2 0 0 0-2-2a2 2 0 0 0-2 2;S2,rr|M14 10V4a2 2 0 0 0-2-2a2 2 0 0 0-2 2v2;S2,rr|M10 10.5V6a2 2 0 0 0-2-2a2 2 0 0 0-2 2v8;S2,rr|M18 8a2 2 0 1 1 4 0v6a8 8 0 0 1-8 8h-2c-2.8 0-4.5-.86-5.99-2.34l-3.6-3.6a2 2 0 0 1 2.83-2.82L7 15";
                }
                return null;
            case 3208415:
                if (str.equals("home")) {
                    return "24,24,0;S2,rr|M15 21v-8a1 1 0 0 0-1-1h-4a1 1 0 0 0-1 1v8;S2,rr|M3 10a2 2 0 0 1 .709-1.528l7-6a2 2 0 0 1 2.582 0l7 6A2 2 0 0 1 21 10v9a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z";
                }
                return null;
            case 3237038:
                if (str.equals("info")) {
                    return "24,24,0;S2,rr|M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z;S2,rr|M12 16v-4;S2,rr|M12 8h.01";
                }
                return null;
            case 3321850:
                if (str.equals("link")) {
                    return "24,24,0;S2,rr|M10 13a5 5 0 0 0 7.54.54l3-3a5 5 0 0 0-7.07-7.07l-1.72 1.71;S2,rr|M14 11a5 5 0 0 0-7.54-.54l-3 3a5 5 0 0 0 7.07 7.07l1.71-1.71";
                }
                return null;
            case 3322014:
                if (str.equals("list")) {
                    return "24,24,0;S2,rr|M3 5h.01;S2,rr|M3 12h.01;S2,rr|M3 19h.01;S2,rr|M8 5h13;S2,rr|M8 12h13;S2,rr|M8 19h13";
                }
                return null;
            case 3327275:
                if (str.equals("lock")) {
                    return "24,24,0;S2,rr|M5 11h14a2 2 0 0 1 2 2v7a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-7a2 2 0 0 1 2 -2Z;S2,rr|M7 11V7a5 5 0 0 1 10 0v4";
                }
                return null;
            case 3357441:
                if (str.equals("moon")) {
                    return "24,24,0;S2,rr|M20.985 12.486a9 9 0 1 1-9.473-9.472c.405-.022.617.46.402.803a6 6 0 0 0 8.268 8.268c.344-.215.825-.004.803.401";
                }
                return null;
            case 3357525:
                if (str.equals("more")) {
                    return "24,24,0;S2,rr|M11 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z;S2,rr|M11 5a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z;S2,rr|M11 19a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z";
                }
                return null;
            case 3522941:
                if (str.equals("save")) {
                    return "24,24,0;S2,rr|M15.2 3a2 2 0 0 1 1.4.6l3.8 3.8a2 2 0 0 1 .6 1.4V19a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2z;S2,rr|M17 21v-7a1 1 0 0 0-1-1H8a1 1 0 0 0-1 1v7;S2,rr|M7 3v4a1 1 0 0 0 1 1h7";
                }
                return null;
            case 3526536:
                if (str.equals("send")) {
                    return "24,24,0;S2,rr|M14.536 21.686a.5.5 0 0 0 .937-.024l6.5-19a.496.496 0 0 0-.635-.635l-19 6.5a.5.5 0 0 0-.024.937l7.93 3.18a2 2 0 0 1 1.112 1.11z;S2,rr|m21.854 2.147-10.94 10.939";
                }
                return null;
            case 3540562:
                if (str.equals("star")) {
                    return "24,24,0;S2,rr|M11.525 2.295a.53.53 0 0 1 .95 0l2.31 4.679a2.123 2.123 0 0 0 1.595 1.16l5.166.756a.53.53 0 0 1 .294.904l-3.736 3.638a2.123 2.123 0 0 0-.611 1.878l.882 5.14a.53.53 0 0 1-.771.56l-4.618-2.428a2.122 2.122 0 0 0-1.973 0L6.396 21.01a.53.53 0 0 1-.77-.56l.881-5.139a2.122 2.122 0 0 0-.611-1.879L2.16 9.795a.53.53 0 0 1 .294-.906l5.165-.755a2.122 2.122 0 0 0 1.597-1.16z";
                }
                return null;
            case 3599307:
                if (str.equals("user")) {
                    return "24,24,0;S2,rr|M19 21v-2a4 4 0 0 0-4-4H9a4 4 0 0 0-4 4v2;S2,rr|M8 7a4 4 0 1 0 8 0a4 4 0 1 0 -8 0Z";
                }
                return null;
            case 92896879:
                if (str.equals("album")) {
                    return "24,24,0;S2,rr|M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z;S2,rr|M6 12c0-1.7.7-3.2 1.8-4.2;S2,rr|M10 12a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z;S2,rr|M18 12c0 1.7-.7 3.2-1.8 4.2";
                }
                return null;
            case 94623710:
                if (str.equals("chart")) {
                    return "24,24,0;S2,rr|M3 3v16a2 2 0 0 0 2 2h16;S2,rr|M18 17V9;S2,rr|M13 17V5;S2,rr|M8 17v-3";
                }
                return null;
            case 94627080:
                if (str.equals("check")) {
                    return "24,24,0;S2,rr|M20 6 9 17l-5-5";
                }
                return null;
            case 94756344:
                if (str.equals("close")) {
                    return "24,24,0;S2,rr|M18 6 6 18;S2,rr|m6 6 12 12";
                }
                return null;
            case 97513267:
                if (str.equals("flame")) {
                    return "24,24,0;S2,rr|M12 3q1 4 4 6.5t3 5.5a1 1 0 0 1-14 0 5 5 0 0 1 1-3 1 1 0 0 0 5 0c0-2-1.5-3-1.5-5q0-2 2.5-4";
                }
                return null;
            case 98449901:
                if (str.equals("globe")) {
                    return "24,24,0;S2,rr|M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z;S2,rr|M12 2a14.5 14.5 0 0 0 0 20 14.5 14.5 0 0 0 0-20;S2,rr|M2 12h20";
                }
                return null;
            case 99151942:
                if (str.equals("heart")) {
                    return "24,24,0;S2,rr|M2 9.5a5.5 5.5 0 0 1 9.591-3.676.56.56 0 0 0 .818 0A5.49 5.49 0 0 1 22 9.5c0 2.29-1.5 4-3 5.5l-5.492 5.313a2 2 0 0 1-3 .019L5 15c-1.5-1.5-3-3.2-3-5.5";
                }
                return null;
            case 100313435:
                if (str.equals("image")) {
                    return "24,24,0;S2,rr|M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1 -2 2h-14a2 2 0 0 1 -2 -2v-14a2 2 0 0 1 2 -2Z;S2,rr|M7 9a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z;S2,rr|m21 15-3.086-3.086a2 2 0 0 0-2.828 0L6 21";
                }
                return null;
            case 104263205:
                if (str.equals("music")) {
                    return "24,24,0;S2,rr|M21 16V3a1 1 0 0 0-1.28-.96l-10 2.917a1 1 0 0 0-.72.96V19;S2,rr|M15 16a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z;S2,rr|M3 19a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z";
                }
                return null;
            case 106642798:
                if (str.equals("phone")) {
                    return "24,24,0;S2,rr|M7 2h10a2 2 0 0 1 2 2v16a2 2 0 0 1 -2 2h-10a2 2 0 0 1 -2 -2v-16a2 2 0 0 1 2 -2Z;S2,rr|M12 18h.01";
                }
                return null;
            case 107944209:
                if (str.equals("queue")) {
                    return "24,24,0;S2,rr|M16 5H3;S2,rr|M11 12H3;S2,rr|M11 19H3;S2,rr|M21 16V5;S2,rr|M15 16a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z";
                }
                return null;
            case 108270587:
                if (str.equals("radio")) {
                    return "24,24,0;S2,rr|M16.247 7.761a6 6 0 0 1 0 8.478;S2,rr|M19.075 4.933a10 10 0 0 1 0 14.134;S2,rr|M4.925 19.067a10 10 0 0 1 0-14.134;S2,rr|M7.753 16.239a6 6 0 0 1 0-8.478;S2,rr|M10 12a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z";
                }
                return null;
            case 109250890:
                if (str.equals("scale")) {
                    return "24,24,0;S2,rr|M12 3H5a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7;S2,rr|M14 15H9v-5;S2,rr|M16 3h5v5;S2,rr|M21 3 9 15";
                }
                return null;
            case 109400031:
                if (str.equals("share")) {
                    return "24,24,0;S2,rr|M15 5a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z;S2,rr|M3 12a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z;S2,rr|M15 19a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z;S2,rr|M8.59 13.51L15.42 17.49;S2,rr|M15.41 6.51L8.59 10.49";
                }
                return null;
            case 109641799:
                if (str.equals("speed")) {
                    return "24,24,0;S2,rr|m12 14 4-4;S2,rr|M3.34 19a10 10 0 1 1 17.32 0";
                }
                return null;
            case 109854522:
                if (str.equals("swipe")) {
                    return "24,24,0;S2,rr|m18 8 4 4-4 4;S2,rr|M2 12h20;S2,rr|m6 8-4 4 4 4";
                }
                return null;
            case 110066619:
                if (str.equals("fullscreen")) {
                    return "24,24,0;S2,rr|M15 3h6v6;S2,rr|m21 3-7 7;S2,rr|m3 21 7-7;S2,rr|M9 21H3v-6";
                }
                return null;
            case 110364485:
                if (str.equals("timer")) {
                    return "24,24,0;S2,rr|M10 2L14 2;S2,rr|M12 14L15 11;S2,rr|M4 14a8 8 0 1 0 16 0a8 8 0 1 0 -16 0Z";
                }
                return null;
            case 110621496:
                if (str.equals("trash")) {
                    return "24,24,0;S2,rr|M10 11v6;S2,rr|M14 11v6;S2,rr|M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6;S2,rr|M3 6h18;S2,rr|M8 6V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2";
                }
                return null;
            case 112202875:
                if (str.equals("video")) {
                    return "24,24,0;S2,rr|m16 13 5.223 3.482a.5.5 0 0 0 .777-.416V7.87a.5.5 0 0 0-.752-.432L16 10.5;S2,rr|M4 6h10a2 2 0 0 1 2 2v8a2 2 0 0 1 -2 2h-10a2 2 0 0 1 -2 -2v-8a2 2 0 0 1 2 -2Z";
                }
                return null;
            case 166208699:
                if (str.equals("library")) {
                    return "24,24,0;S2,rr|M4 3h6a1 1 0 0 1 1 1v16a1 1 0 0 1 -1 1h-6a1 1 0 0 1 -1 -1v-16a1 1 0 0 1 1 -1Z;S2,rr|M7 3v18;S2,rr|M20.4 18.9c.2.5-.1 1.1-.6 1.3l-1.9.7c-.5.2-1.1-.1-1.3-.6L11.1 5.1c-.2-.5.1-1.1.6-1.3l1.9-.7c.5-.2 1.1.1 1.3.6Z";
                }
                return null;
            case 370591058:
                if (str.equals("more_horiz")) {
                    return "24,24,0;S2,rr|M11 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z;S2,rr|M18 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z;S2,rr|M4 12a1 1 0 1 0 2 0a1 1 0 1 0 -2 0Z";
                }
                return null;
            case 389014048:
                if (str.equals("open_external")) {
                    return "24,24,0;S2,rr|M15 3h6v6;S2,rr|M10 14 21 3;S2,rr|M18 13v6a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V8a2 2 0 0 1 2-2h6";
                }
                return null;
            case 576257062:
                if (str.equals("chevron_down")) {
                    return "24,24,0;S2,rr|m6 9 6 6 6-6";
                }
                return null;
            case 580513972:
                if (str.equals("playlist_add")) {
                    return "24,24,0;S2,rr|M16 5H3;S2,rr|M11 12H3;S2,rr|M16 19H3;S2,rr|M18 9v6;S2,rr|M21 12h-6";
                }
                return null;
            case 696834840:
                if (str.equals("chevron_right")) {
                    return "24,24,0;S2,rr|m9 18 6-6-6-6";
                }
                return null;
            case 828979790:
                if (str.equals("seek_back")) {
                    return "24,24,0;S2,rr|M3 12a9 9 0 1 0 9-9 9.75 9.75 0 0 0-6.74 2.74L3 8;S2,rr|M3 3v5h5";
                }
                return null;
            case 843529938:
                if (str.equals("equalizer")) {
                    return "24,24,0;S2,rr|M10 5H3;S2,rr|M12 19H3;S2,rr|M14 3v4;S2,rr|M16 17v4;S2,rr|M21 12h-9;S2,rr|M21 19h-5;S2,rr|M21 5h-7;S2,rr|M8 10v4;S2,rr|M8 12H3";
                }
                return null;
            case 926934164:
                if (str.equals("history")) {
                    return "24,24,0;S2,rr|M3 12a9 9 0 1 0 9-9 9.75 9.75 0 0 0-6.74 2.74L3 8;S2,rr|M3 3v5h5;S2,rr|M12 7v5l4 2";
                }
                return null;
            case 1124446108:
                if (str.equals("warning")) {
                    return "24,24,0;S2,rr|m21.73 18-8-14a2 2 0 0 0-3.48 0l-8 14A2 2 0 0 0 4 21h16a2 2 0 0 0 1.73-3;S2,rr|M12 9v4;S2,rr|M12 17h.01";
                }
                return null;
            case 1159906754:
                if (str.equals("repeat_one")) {
                    return "24,24,0;S2,rr|m17 2 4 4-4 4;S2,rr|M3 11v-1a4 4 0 0 1 4-4h14;S2,rr|m7 22-4-4 4-4;S2,rr|M21 13v1a4 4 0 0 1-4 4H3;S2,rr|M11 10h1v4";
                }
                return null;
            case 1427818632:
                if (str.equals("download")) {
                    return "24,24,0;S2,rr|M12 17V3;S2,rr|m6 11 6 6 6-6;S2,rr|M19 21H5";
                }
                return null;
            case 1434631203:
                if (str.equals("settings")) {
                    return "24,24,0;S2,rr|M9.671 4.136a2.34 2.34 0 0 1 4.659 0 2.34 2.34 0 0 0 3.319 1.915 2.34 2.34 0 0 1 2.33 4.033 2.34 2.34 0 0 0 0 3.831 2.34 2.34 0 0 1-2.33 4.033 2.34 2.34 0 0 0-3.319 1.915 2.34 2.34 0 0 1-4.659 0 2.34 2.34 0 0 0-3.32-1.915 2.34 2.34 0 0 1-2.33-4.033 2.34 2.34 0 0 0 0-3.831A2.34 2.34 0 0 1 6.35 6.051a2.34 2.34 0 0 0 3.319-1.915;S2,rr|M9 12a3 3 0 1 0 6 0a3 3 0 1 0 -6 0Z";
                }
                return null;
            case 1925732556:
                if (str.equals("droplet")) {
                    return "24,24,0;S2,rr|M12 22a7 7 0 0 0 7-7c0-2-1-3.9-3-5.5s-3.5-4-4-6.5c-.5 2.5-2 4.9-4 6.5C6 11.1 5 13 5 15a7 7 0 0 0 7 7z";
                }
                return null;
            case 1968882350:
                if (str.equals("bluetooth")) {
                    return "24,24,0;S2,rr|m7 7 10 10-5 5V2l5 5L7 17";
                }
                return null;
            case 2039141159:
                if (str.equals("downloaded")) {
                    return "24,24,0;S2,rr|M2 12a10 10 0 1 0 20 0a10 10 0 1 0 -20 0Z;S2,rr|m16 9-5.5 5.5L8 12";
                }
                return null;
            case 2061493789:
                if (str.equals("sparkles")) {
                    return "24,24,0;S2,rr|M11.017 2.814a1 1 0 0 1 1.966 0l1.051 5.558a2 2 0 0 0 1.594 1.594l5.558 1.051a1 1 0 0 1 0 1.966l-5.558 1.051a2 2 0 0 0-1.594 1.594l-1.051 5.558a1 1 0 0 1-1.966 0l-1.051-5.558a2 2 0 0 0-1.594-1.594l-5.558-1.051a1 1 0 0 1 0-1.966l5.558-1.051a2 2 0 0 0 1.594-1.594z;S2,rr|M20 2v4;S2,rr|M22 4h-4;S2,rr|M2 20a2 2 0 1 0 4 0a2 2 0 1 0 -4 0Z";
                }
                return null;
            case 2072332025:
                if (str.equals("shuffle")) {
                    return "24,24,0;S2,rr|m18 14 4 4-4 4;S2,rr|m18 2 4 4-4 4;S2,rr|M2 18h1.973a4 4 0 0 0 3.3-1.7l5.454-8.6a4 4 0 0 1 3.3-1.7H22;S2,rr|M2 6h1.972a4 4 0 0 1 3.6 2.2;S2,rr|M22 18h-6.041a4 4 0 0 1-3.3-1.8l-.359-.45";
                }
                return null;
            default:
                return null;
        }
    }
}
