package defpackage;

import ai.onnxruntime.R;
import android.os.Build;
import android.util.Range;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class lo8 {
    public static hl3 a;
    public static aj0 b;

    public static final void a(boolean z, bg7 bg7Var, b69 b69Var, lf1 lf1Var, int i) {
        int i2;
        boolean z2;
        bg7 bg7Var2;
        d79 d79VarD;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1344558920);
        if ((i & 6) == 0) {
            i2 = (b33Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.e(bg7Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(b69Var) ? 256 : 128;
        }
        byte b2 = 1;
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 & 14;
            boolean zG = (i3 == 4) | b33Var.g(b69Var);
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (zG || objP == obj) {
                objP = new x59(b69Var, z);
                b33Var.k0(objP);
            }
            o49 o49Var = (o49) objP;
            boolean zI = b33Var.i(b69Var) | (i3 == 4);
            Object objP2 = b33Var.P();
            if (zI || objP2 == obj) {
                objP2 = new c69(b69Var, z);
                b33Var.k0(objP2);
            }
            iy5 iy5Var = (iy5) objP2;
            boolean zG2 = q79.g(b69Var.l().b);
            h69 h69VarL = b69Var.l();
            int i4 = (int) (z ? h69VarL.b >> 32 : h69VarL.b & 4294967295L);
            rc4 rc4Var = b69Var.d;
            float fL = (rc4Var == null || (d79VarD = rc4Var.d()) == null) ? 0.0f : op8.l(i4, d79VarD.a);
            boolean zI2 = b33Var.i(o49Var);
            Object objP3 = b33Var.P();
            if (zI2 || objP3 == obj) {
                objP3 = new vu7(o49Var, b2);
                b33Var.k0(objP3);
            }
            bg7Var2 = bg7Var;
            float f = fL;
            z2 = z;
            rr5.n(iy5Var, z2, bg7Var2, zG2, 0L, f, xt8.b(il5.b, o49Var, (PointerInputEventHandler) objP3), b33Var, (i2 << 3) & 1008);
        } else {
            z2 = z;
            bg7Var2 = bg7Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq(z2, bg7Var2, b69Var, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '(') {
                i++;
            } else if (cCharAt == ')') {
                if (i > 0) {
                    i--;
                }
            } else if (cCharAt != '[') {
                if (cCharAt != ']') {
                    if (cCharAt != '{') {
                        if (cCharAt != '}') {
                            if (i == 0) {
                                sb.append(cCharAt);
                            }
                        }
                    }
                }
            }
        }
        return rp8.D0(sb.toString()).toString();
    }

    public static String c(int i) {
        ArrayList arrayList = new ArrayList();
        if ((i & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return String.join("|", arrayList);
    }

    public static final ViewParent d(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(R.id.view_tree_disjoint_parent);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    public static final hl3 e() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("AutoMirrored.Rounded.TrendingUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(16.85f, 6.85f, 1.44f, 1.44f);
        w86VarE.i(-4.88f, 4.88f);
        w86VarE.i(-3.29f, -3.29f);
        w86VarE.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarE.i(-6.0f, 6.01f);
        w86VarE.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarE.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarE.h(9.41f, 12.0f);
        w86VarE.i(3.29f, 3.29f);
        w86VarE.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarE.i(5.59f, -5.58f);
        w86VarE.i(1.44f, 1.44f);
        w86VarE.e(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.35f);
        w86VarE.m(6.5f);
        w86VarE.e(0.01f, -0.28f, -0.21f, -0.5f, -0.49f, -0.5f);
        w86VarE.g(-4.29f);
        w86VarE.e(-0.45f, 0.0f, -0.67f, 0.54f, -0.36f, 0.85f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final boolean f(b69 b69Var, boolean z) {
        x64 x64VarC;
        rc4 rc4Var = b69Var.d;
        if (rc4Var == null || (x64VarC = rc4Var.c()) == null) {
            return false;
        }
        return yd5.s(yd5.R(x64VarC), b69Var.j(z));
    }

    public static void g(Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            k4.h(window, z);
        } else {
            if (i >= 30) {
                k4.g(window, z);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    public static final void h(cp0 cp0Var, qc4 qc4Var, ag7 ag7Var) {
        fj0 fj0VarS;
        aj0 aj0Var = b;
        if (aj0Var == null) {
            qi0.p("mCameraUseCaseAdapterProvider must be initialized first!");
            return;
        }
        String strI = cp0Var.i();
        strI.getClass();
        ep0 ep0VarB = ((mq0) aj0Var.X).b(strI);
        ja jaVar = new ja(ep0VarB.r(), null, on0.a);
        xd5 xd5Var = xd5.h0;
        wr0 wr0Var = new wr0(ep0VarB, null, jaVar, null, xd5Var, xd5Var, (wn0) aj0Var.Y, (ya4) aj0Var.h0, (lm9) aj0Var.Z);
        synchronized (wr0Var.o0) {
        }
        List list = qc4Var.a;
        synchronized (wr0Var.o0) {
            wr0Var.l0 = list;
        }
        synchronized (wr0Var.o0) {
        }
        Range range = qc4Var.b;
        synchronized (wr0Var.o0) {
            wr0Var.m0 = range;
        }
        List list2 = qc4Var.g;
        o32.z("CameraUseCaseAdapter", "simulateAddUseCases: appUseCasesToAdd = " + list2 + ", featureGroup = " + ag7Var);
        synchronized (wr0Var.o0) {
            ka kaVar = wr0Var.X;
            kn0 kn0Var = wr0Var.n0;
            kaVar.i(kn0Var);
            ka kaVar2 = wr0Var.Y;
            if (kaVar2 != null) {
                kaVar2.i(kn0Var);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(wr0Var.i0);
            linkedHashSet.addAll(list2);
            HashMap mapH = wr0.h(linkedHashSet, ag7Var);
            try {
                try {
                    fj0VarS = wr0Var.s(linkedHashSet, wr0Var.Y != null);
                    wr0.C(mapH);
                } catch (IllegalArgumentException e) {
                    throw new qr0(e);
                }
            } catch (Throwable th) {
                wr0.C(mapH);
                throw th;
            }
        }
        fj0VarS.getClass();
    }

    public static ArrayList i(String str) {
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        ArrayList arrayList = new ArrayList(lowerCase.length());
        int i = 0;
        while (true) {
            char c = ' ';
            if (i >= lowerCase.length()) {
                break;
            }
            char cCharAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                c = cCharAt;
            }
            arrayList.add(Character.valueOf(c));
            i++;
        }
        List listR0 = rp8.r0(i81.Q0(arrayList, "", null, null, null, 62), new char[]{' '});
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listR0) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
