package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.text.Layout;
import android.view.DragEvent;
import android.view.inputmethod.HandwritingGesture;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class k02 {
    public static hl3 a;
    public static hl3 b;
    public static hl3 c;
    public static hl3 d;
    public static hl3 e;
    public static hl3 f;

    public static final int A(Layout layout, int i, boolean z) {
        if (i <= 0) {
            return 0;
        }
        if (i >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i || lineEnd == i) {
            if (lineStart == i) {
                if (z) {
                    return lineForOffset - 1;
                }
            } else if (!z) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }

    public static final hl3 B() {
        hl3 hl3Var = d;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.OfflinePin", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 2.0f);
        w86VarD.d(6.5f, 2.0f, 2.0f, 6.5f, 2.0f, 12.0f);
        w86VarD.l(4.5f, 10.0f, 10.0f, 10.0f);
        w86VarD.l(10.0f, -4.5f, 10.0f, -10.0f);
        w86VarD.k(17.5f, 2.0f, 12.0f, 2.0f);
        u06.y(w86VarD, 16.0f, 18.0f, 8.0f, 18.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86VarD.l(0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.g(8.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.l(-0.45f, 1.0f, -1.0f, 1.0f);
        u06.y(w86VarD, 9.59f, 13.29f, 7.7f, 11.4f);
        w86VarD.e(-0.39f, -0.39f, -0.39f, -1.01f, 0.0f, -1.4f);
        w86VarD.e(0.39f, -0.39f, 1.01f, -0.39f, 1.4f, 0.0f);
        w86VarD.i(1.2f, 1.2f);
        w86VarD.i(4.6f, -4.6f);
        w86VarD.e(0.39f, -0.39f, 1.01f, -0.39f, 1.4f, 0.0f);
        w86VarD.e(0.39f, 0.39f, 0.39f, 1.01f, 0.0f, 1.4f);
        w86VarD.i(-5.29f, 5.29f);
        w86VarD.e(-0.39f, 0.39f, -1.03f, 0.39f, -1.42f, 0.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        d = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 C() {
        hl3 hl3Var = e;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.PlaylistRemove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(13.71f, 21.3f);
        w86VarD.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarD.h(17.0f, 19.41f);
        w86VarD.i(1.89f, 1.89f);
        w86VarD.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarD.l(0.39f, -1.02f, 0.0f, -1.41f);
        w86VarD.h(18.41f, 18.0f);
        w86VarD.i(1.89f, -1.89f);
        w86VarD.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86VarD.l(-1.02f, -0.39f, -1.41f, 0.0f);
        w86VarD.h(17.0f, 16.59f);
        w86VarD.i(-1.89f, -1.89f);
        w86VarD.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarD.l(-0.39f, 1.02f, 0.0f, 1.41f);
        w86VarD.h(15.59f, 18.0f);
        w86VarD.i(-1.89f, 1.89f);
        w86VarD.d(13.32f, 20.27f, 13.32f, 20.91f, 13.71f, 21.3f);
        w86VarD.c();
        w86VarD.j(14.0f, 11.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.f(4.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(9.0f);
        w86VarD.d(13.55f, 12.0f, 14.0f, 11.55f, 14.0f, 11.0f);
        w86VarD.c();
        w86VarD.j(14.0f, 7.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.f(4.0f);
        w86VarD.d(3.45f, 6.0f, 3.0f, 6.45f, 3.0f, 7.0f);
        w86VarD.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(9.0f);
        w86VarD.d(13.55f, 8.0f, 14.0f, 7.55f, 14.0f, 7.0f);
        w86VarD.c();
        w86VarD.j(3.0f, 15.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(5.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.f(4.0f);
        w86VarD.d(3.45f, 14.0f, 3.0f, 14.45f, 3.0f, 15.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        e = hl3VarD;
        return hl3VarD;
    }

    public static final long D(or1 or1Var) {
        DragEvent dragEvent = (DragEvent) or1Var.Y;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        return (Float.floatToRawIntBits(x) << 32) | (Float.floatToRawIntBits(y) & 4294967295L);
    }

    public static final hl3 E() {
        hl3 hl3Var = f;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Security", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(11.19f, 1.36f, -7.0f, 3.11f);
        w86VarE.d(3.47f, 4.79f, 3.0f, 5.51f, 3.0f, 6.3f);
        w86VarE.m(11.0f);
        w86VarE.e(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        w86VarE.e(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        w86VarE.m(6.3f);
        w86VarE.e(0.0f, -0.79f, -0.47f, -1.51f, -1.19f, -1.83f);
        w86VarE.i(-7.0f, -3.11f);
        w86VarE.e(-0.51f, -0.23f, -1.11f, -0.23f, -1.62f, 0.0f);
        um2.x(w86VarE, 12.0f, 11.99f, 7.0f);
        w86VarE.e(-0.53f, 4.12f, -3.28f, 7.79f, -7.0f, 8.94f);
        w86VarE.m(12.0f);
        w86VarE.f(5.0f);
        w86VarE.m(6.3f);
        w86VarE.i(7.0f, -3.11f);
        w86VarE.n(8.8f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        f = hl3VarD;
        return hl3VarD;
    }

    public static final ll5 F(ll5 ll5Var, aq5 aq5Var, lf1 lf1Var, int i) {
        ll5Var.getClass();
        aq5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(-1035219171);
        if (!((ez4) b33Var.k(i89.c)).b) {
            b33Var.q(false);
            return ll5Var;
        }
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = rr5.a(1.0f);
            b33Var.k0(objP);
        }
        um umVar = (um) objP;
        boolean zI = b33Var.i(umVar);
        Object objP2 = b33Var.P();
        if (zI || objP2 == zh0Var) {
            objP2 = new aw3(aq5Var, umVar, null, (byte) 1);
            b33Var.k0(objP2);
        }
        mj7.W(b33Var, (v13) objP2, aq5Var);
        boolean zI2 = b33Var.i(umVar);
        Object objP3 = b33Var.P();
        if (zI2 || objP3 == zh0Var) {
            objP3 = new cc1(umVar, (byte) 7);
            b33Var.k0(objP3);
        }
        ll5 ll5VarC = yd5.C(ll5Var, (h13) objP3);
        b33Var.q(false);
        return ll5VarC;
    }

    public static final ll5 G(int i, int i2, lf1 lf1Var, ll5 ll5Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(-859842942);
        if (((ez4) b33Var.k(i89.c)).b && i < 10) {
            e86 e86Var = hb6.a;
            if (hb6.a().e) {
                Object objP = b33Var.P();
                zh0 zh0Var = kf1.a;
                if (objP == zh0Var) {
                    objP = rr5.a(0.0f);
                    b33Var.k0(objP);
                }
                um umVar = (um) objP;
                byte b2 = 1;
                boolean zI = ((((i2 & 112) ^ 48) > 32 && b33Var.e(i)) || (i2 & 48) == 32) | b33Var.i(umVar);
                Object objP2 = b33Var.P();
                if (zI || objP2 == zh0Var) {
                    objP2 = new qd3(b2, i, null, umVar);
                    b33Var.k0(objP2);
                }
                mj7.W(b33Var, (v13) objP2, dj9.a);
                boolean zI2 = b33Var.i(umVar);
                Object objP3 = b33Var.P();
                if (zI2 || objP3 == zh0Var) {
                    objP3 = new cc1(umVar, (byte) 6);
                    b33Var.k0(objP3);
                }
                ll5 ll5VarC = yd5.C(ll5Var, (h13) objP3);
                b33Var.q(false);
                return ll5VarC;
            }
        }
        b33Var.q(false);
        return ll5Var;
    }

    public static final void H(Context context, vr4 vr4Var) {
        context.getClass();
        vr4Var.getClass();
        if (vr4Var instanceof ur4) {
            e86 e86Var = jb9.a;
            String string = context.getString(a52.S(((ur4) vr4Var).a));
            string.getClass();
            jb9.b(string, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object I(Context context, String str, int i, fk1 fk1Var) {
        lt6 lt6Var;
        ti3 ti3Var;
        if (fk1Var instanceof lt6) {
            lt6Var = (lt6) fk1Var;
            int i2 = lt6Var.i0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lt6Var.i0 = i2 - Integer.MIN_VALUE;
            } else {
                lt6Var = new lt6(fk1Var);
            }
        }
        Object objB = lt6Var.h0;
        int i3 = lt6Var.i0;
        try {
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
        }
        if (i3 == 0) {
            x32.R(objB);
            if (str != null && str.length() != 0) {
                vk3 vk3Var = new vk3(context);
                vk3Var.c = str;
                vk3Var.c(i);
                bl3.a(vk3Var);
                yk3 yk3VarA = vk3Var.a();
                p77 p77VarA = y58.a(context);
                lt6Var.i0 = 1;
                objB = p77VarA.b(yk3VarA, lt6Var);
                jm1 jm1Var = jm1.X;
                if (objB == jm1Var) {
                    return jm1Var;
                }
            }
            return null;
        }
        if (i3 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(objB);
        lr8 lr8Var = objB instanceof lr8 ? (lr8) objB : null;
        if (lr8Var != null && (ti3Var = lr8Var.a) != null) {
            return q42.b0(ti3Var);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float J(td6 td6Var, boolean z, ze3[] ze3VarArr, float f2) {
        float f3 = Float.NaN;
        for (ze3 ze3Var : ze3VarArr) {
            float fD = td6Var.d(ze3Var);
            if (Float.isNaN(f3)) {
                f3 = fD;
            } else if (z == (fD > f3)) {
            }
        }
        return Float.isNaN(f3) ? f2 : f3;
    }

    public static void K(Context context) {
        try {
            try {
                context.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
            } catch (RuntimeException unused) {
                context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
            }
        } catch (RuntimeException unused2) {
        }
    }

    public static void L(long j, cp cpVar, boolean z, xn6 xn6Var) {
        if (z) {
            int i = q79.c;
            int iCharCount = (int) (j >> 32);
            int iCharCount2 = (int) (j & 4294967295L);
            int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(cpVar, iCharCount) : 10;
            int iCodePointAt = iCharCount2 < cpVar.Y.length() ? Character.codePointAt(cpVar, iCharCount2) : 10;
            if (w02.p0(iCodePointBefore) && (w02.o0(iCodePointAt) || w02.m0(iCodePointAt))) {
                do {
                    iCharCount -= Character.charCount(iCodePointBefore);
                    if (iCharCount == 0) {
                        break;
                    } else {
                        iCodePointBefore = Character.codePointBefore(cpVar, iCharCount);
                    }
                } while (w02.p0(iCodePointBefore));
                j = or8.a(iCharCount, iCharCount2);
            } else if (w02.p0(iCodePointAt) && (w02.o0(iCodePointBefore) || w02.m0(iCodePointBefore))) {
                do {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 == cpVar.Y.length()) {
                        break;
                    } else {
                        iCodePointAt = Character.codePointAt(cpVar, iCharCount2);
                    }
                } while (w02.p0(iCodePointAt));
                j = or8.a(iCharCount, iCharCount2);
            }
        }
        int i2 = (int) (4294967295L & j);
        xn6Var.b(new y83(new sc2[]{new fz7(i2, i2), new l02(q79.d(j), 0)}));
    }

    public static final boolean M(String str) {
        str.getClass();
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static final ll5 N(ll5 ll5Var, aq5 aq5Var, float f2, float f3, lf1 lf1Var, int i, int i2) {
        aq5 aq5Var2;
        ll5Var.getClass();
        aq5Var.getClass();
        if ((i2 & 2) != 0) {
            f2 = 0.97f;
        }
        if ((i2 & 4) != 0) {
            f3 = f2 - 0.05f;
        }
        b33 b33Var = (b33) lf1Var;
        boolean z = ((ez4) b33Var.k(i89.c)).b;
        float f4 = z ? f3 : f2;
        Object objP = b33Var.P();
        Object obj = kf1.a;
        if (objP == obj) {
            objP = rr5.a(1.0f);
            b33Var.k0(objP);
        }
        um umVar = (um) objP;
        Float fValueOf = Float.valueOf(f4);
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zI = ((((i & 112) ^ 48) > 32 && b33Var.g(aq5Var)) || (i & 48) == 32) | b33Var.i(umVar) | b33Var.d(f4) | b33Var.h(z);
        Object objP2 = b33Var.P();
        if (zI || objP2 == obj) {
            aq5Var2 = aq5Var;
            objP2 = new rm5(aq5Var2, umVar, f4, z, (ek1) null, (byte) 0);
            b33Var.k0(objP2);
        } else {
            aq5Var2 = aq5Var;
        }
        mj7.Y(aq5Var2, fValueOf, boolValueOf, (v13) objP2, b33Var);
        boolean zI2 = b33Var.i(umVar);
        Object objP3 = b33Var.P();
        if (zI2 || objP3 == obj) {
            objP3 = new cc1(umVar, (byte) 8);
            b33Var.k0(objP3);
        }
        return yd5.C(ll5Var, (h13) objP3);
    }

    public static ew3 O(aj0 aj0Var) {
        aj0Var.getClass();
        return new ew3(((Boolean) aj0Var.T0(vw3.a)).booleanValue(), (ly3) aj0Var.T0(vw3.b), ((Number) aj0Var.T0(vw3.c)).floatValue(), ((Number) aj0Var.T0(vw3.d)).floatValue(), ((Number) aj0Var.T0(vw3.e)).floatValue(), ((Number) aj0Var.T0(vw3.f)).floatValue(), ((Number) aj0Var.T0(vw3.g)).intValue(), ((Number) aj0Var.T0(vw3.h)).intValue(), ((Number) aj0Var.T0(vw3.i)).intValue(), ((Number) aj0Var.T0(vw3.j)).intValue(), ((Number) aj0Var.T0(vw3.k)).floatValue(), ((Number) aj0Var.T0(vw3.l)).intValue(), ((Boolean) aj0Var.T0(vw3.m)).booleanValue(), ((Number) aj0Var.T0(vw3.n)).floatValue(), (k53) aj0Var.T0(vw3.o), (in1) aj0Var.T0(vw3.p), ((Boolean) aj0Var.T0(vw3.q)).booleanValue(), ((Number) aj0Var.T0(vw3.r)).floatValue(), ((Number) aj0Var.T0(vw3.s)).floatValue(), (yo6) aj0Var.T0(vw3.t), (ld6) aj0Var.T0(vw3.u), ((Boolean) aj0Var.T0(vw3.v)).booleanValue(), ((Number) aj0Var.T0(vw3.w)).floatValue(), (lh2) aj0Var.T0(vw3.x), (sg2) aj0Var.T0(vw3.y), (ru0) aj0Var.T0(vw3.z), ((Number) aj0Var.T0(vw3.A)).floatValue(), ((Boolean) aj0Var.T0(vw3.B)).booleanValue(), ((Number) aj0Var.T0(vw3.C)).floatValue(), ((Number) aj0Var.T0(vw3.D)).floatValue(), ((Number) aj0Var.T0(vw3.E)).floatValue(), ((Boolean) aj0Var.T0(vw3.F)).booleanValue(), ((Boolean) aj0Var.T0(vw3.G)).booleanValue(), ((Boolean) aj0Var.T0(vw3.H)).booleanValue(), ((Boolean) aj0Var.T0(vw3.I)).booleanValue(), (gh0) aj0Var.T0(vw3.J), ((Number) aj0Var.T0(vw3.K)).floatValue(), (ay8) aj0Var.T0(vw3.L), (gy4) aj0Var.T0(vw3.M), ((Boolean) aj0Var.T0(vw3.N)).booleanValue(), ((Number) aj0Var.T0(vw3.O)).floatValue(), ((Number) aj0Var.T0(vw3.P)).floatValue(), ((Number) aj0Var.T0(vw3.Q)).floatValue(), ((Number) aj0Var.T0(vw3.R)).floatValue(), ((Number) aj0Var.T0(vw3.S)).floatValue(), ((Number) aj0Var.T0(vw3.T)).floatValue());
    }

    public static final wp3 P(String str, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (objP == kf1.a) {
            objP = new wp3();
            b33Var.k0(objP);
        }
        wp3 wp3Var = (wp3) objP;
        wp3Var.a(0, b33Var);
        return wp3Var;
    }

    public static final b17 Q(lf1 lf1Var) {
        Object[] objArr = new Object[0];
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (objP == kf1.a) {
            objP = new yi6((byte) 24);
            b33Var.k0(objP);
        }
        return (b17) f72.V(objArr, b17.b, (f13) objP, b33Var, 384);
    }

    public static final Object R(ei4 ei4Var, oh4 oh4Var, v13 v13Var, vt8 vt8Var) {
        Object objG;
        if (oh4Var != oh4.Y) {
            return (ei4Var.i != oh4.X && (objG = r55.G(new ji6((Object) ei4Var, (Object) oh4Var, (Object) v13Var, (ek1) null, (byte) 5), vt8Var)) == jm1.X) ? objG : dj9.a;
        }
        qi0.n("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        return null;
    }

    public static final float S(float f2) {
        float fA = v62.A(f2, 0.0f, 1.0f);
        return yf9.i(fA, 2.0f, 3.0f, fA * fA);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final te2 T(te2 te2Var, yk3 yk3Var, j26 j26Var, u02 u02Var, fk1 fk1Var) {
        ze2 ze2Var;
        List list;
        int i;
        Bitmap bitmapQ;
        int size;
        Bitmap bitmap;
        u02 u02Var2;
        te2 te2Var2 = te2Var;
        yk3 yk3Var2 = yk3Var;
        j26 j26Var2 = j26Var;
        if (fk1Var instanceof ze2) {
            ze2Var = (ze2) fk1Var;
            int i2 = ze2Var.p0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ze2Var.p0 = i2 - Integer.MIN_VALUE;
            } else {
                ze2Var = new ze2(fk1Var);
            }
        }
        Object obj = ze2Var.o0;
        int i3 = ze2Var.p0;
        if (i3 == 0) {
            x32.R(obj);
            list = (List) y12.W(yk3Var2, al3.a);
            if (list.isEmpty()) {
                return te2Var2;
            }
            ti3 ti3Var = te2Var2.a;
            boolean z = ti3Var instanceof jc0;
            if (!z && !((Boolean) y12.W(yk3Var2, al3.d)).booleanValue()) {
                return te2Var2;
            }
            i = 0;
            if (z) {
                Bitmap bitmap2 = ((jc0) ti3Var).a;
                Bitmap.Config config = bitmap2.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (rt.v0(fo9.a, config)) {
                    bitmapQ = bitmap2;
                }
                u02Var.getClass();
                size = list.size();
                bitmap = bitmapQ;
                u02Var2 = u02Var;
            } else {
                bitmapQ = w22.q(q42.k(ti3Var, j26Var2.a.getResources()), (Bitmap.Config) y12.X(j26Var2, bl3.b), j26Var2.b, j26Var2.c, (e68) y12.X(j26Var2, al3.b), j26Var2.d == nt6.Y);
                u02Var.getClass();
                size = list.size();
                bitmap = bitmapQ;
                u02Var2 = u02Var;
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = ze2Var.n0;
            int i5 = ze2Var.m0;
            List list2 = ze2Var.l0;
            u02Var2 = ze2Var.k0;
            j26 j26Var3 = ze2Var.j0;
            yk3 yk3Var3 = ze2Var.i0;
            te2 te2Var3 = ze2Var.h0;
            x32.R(obj);
            zl1 zl1Var = ze2Var.Y;
            zl1Var.getClass();
            y12.T(zl1Var);
            size = i4;
            te2Var2 = te2Var3;
            bitmap = (Bitmap) obj;
            list = list2;
            j26Var2 = j26Var3;
            i = i5 + 1;
            yk3Var2 = yk3Var3;
        }
        if (i >= size) {
            u02Var2.getClass();
            return new te2(new jc0(bitmap), te2Var2.b, te2Var2.c, te2Var2.d);
        }
        if (list.get(i) != null) {
            df5.b();
            return null;
        }
        e68 e68Var = j26Var2.b;
        ze2Var.h0 = te2Var2;
        ze2Var.i0 = yk3Var2;
        ze2Var.j0 = j26Var2;
        ze2Var.k0 = u02Var2;
        ze2Var.l0 = list;
        ze2Var.m0 = i;
        ze2Var.n0 = size;
        ze2Var.p0 = 1;
        throw null;
    }

    public static void U(jm2 jm2Var, fm3 fm3Var, String str, String str2) {
        jm2Var.a.d(fm3Var);
        if (str != null) {
            jm2Var.g = str;
        }
        if (str2 != null) {
            jm2Var.n = str2;
        }
    }

    public static final void a(Object obj, ll5 ll5Var, lj1 lj1Var, lf1 lf1Var, int i) {
        nb0 nb0Var = t.n0;
        b33 b33Var = (b33) lf1Var;
        int i2 = i << 3;
        int i3 = (i & 126) | (i2 & 7168) | (i2 & 57344) | (i2 & 458752) | (i2 & 3670016) | (i2 & 29360128) | (i2 & 234881024) | (i2 & 1879048192);
        int i4 = i3 >> 3;
        l6a.a(new ux(obj, (jx) b33Var.k(cv4.a), y58.a((Context) b33Var.k(ch.b))), ll5Var, qx.x0, nb0Var, lj1Var, b33Var, (i3 & 112) | (i4 & 896) | (i4 & 7168) | (i4 & 57344) | (i4 & 458752) | (i4 & 3670016) | (i4 & 29360128) | (i4 & 234881024) | ((((i >> 27) & 14) << 27) & 1879048192), 0);
    }

    public static final void b(es2 es2Var, long j, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1353562852);
        int i2 = i | (b33Var2.g(es2Var) ? 4 : 2) | (b33Var2.f(j) ? 32 : 16);
        if (b33Var2.S(i2 & 1, (i2 & 19) != 18)) {
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            Object obj = objP;
            if (objP == zh0Var) {
                sj sjVarA = vj.a();
                sjVarA.l(1);
                b33Var2.k0(sjVarA);
                obj = sjVarA;
            }
            sj sjVar = (sj) obj;
            Object objP2 = b33Var2.P();
            byte b2 = 12;
            if (objP2 == zh0Var) {
                objP2 = o98.b(new vy5(es2Var, b2));
                b33Var2.k0(objP2);
            }
            vm vmVarB = wm.b(((Number) ((pj8) objP2).getValue()).floatValue(), d6.g0(3, b33Var2), null, b33Var2, 0, 28);
            b33Var = b33Var2;
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objP3 = b33Var.P();
            if (z || objP3 == zh0Var) {
                objP3 = new xn6(es2Var, b2);
                b33Var.k0(objP3);
            }
            ll5 ll5VarM = l68.m(nw7.a(il5.b, (h13) objP3), 16.0f);
            boolean zG = ((i2 & 112) == 32) | (i3 == 4) | b33Var.g(vmVarB) | b33Var.i(sjVar);
            Object objP4 = b33Var.P();
            if (zG || objP4 == zh0Var) {
                h60 h60Var = new h60((Object) es2Var, (Object) vmVarB, j, (Object) sjVar, (byte) 5);
                b33Var.k0(h60Var);
                objP4 = h60Var;
            }
            l80.a(ll5VarM, (h13) objP4, b33Var, 0);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jh(es2Var, j, i, (byte) 3);
        }
    }

    public static final void c(String str, boolean z, y13 y13Var, f13 f13Var, lf1 lf1Var, int i) {
        str.getClass();
        y13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1671099738);
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.h(z) ? 32 : 16) | (b33Var.i(y13Var) ? 256 : 128);
        if (b33Var.S(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z2 = (i2 & 14) == 4;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z2 || objP == zh0Var) {
                objP = n62.N(rp8.A0(40, str));
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(Boolean.FALSE);
                b33Var.k0(objP2);
            }
            zq5 zq5Var2 = (zq5) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var.k0(objP3);
            }
            zq5 zq5Var3 = (zq5) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var) {
                objP4 = n62.N(Boolean.TRUE);
                b33Var.k0(objP4);
            }
            w02.d(f13Var, false, false, false, 0.0f, 0.0f, false, rw.Y(-152501148, new rz3((byte) 1, y13Var, zq5Var, zq5Var2, zq5Var3, (zq5) objP4, z), b33Var), b33Var, 12582918, 126);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zo1(str, z, (Object) y13Var, f13Var, i, (byte) 4);
        }
    }

    public static final void d(js4 js4Var, h13 h13Var, f13 f13Var, lf1 lf1Var, int i) {
        h13 h13Var2;
        h13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2047552582);
        int i2 = i | (b33Var.i(js4Var) ? 4 : 2);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            h13Var2 = h13Var;
            w02.d(f13Var, false, false, false, 0.0f, 0.0f, false, rw.Y(-663362224, new z6((Object) i81.k1(js4Var.i, eh9.c0(new wr4((byte) 5), new wr4((byte) 6))), (Object) js4Var, (Object) h13Var2, (byte) 17), b33Var), b33Var, 12582918, 126);
        } else {
            h13Var2 = h13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 27, i, (Object) js4Var, (Object) h13Var2, (Object) f13Var);
        }
    }

    public static final void e(Object obj, int i, ua4 ua4Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(872548579);
        if ((i2 & 6) == 0) {
            i3 = (b33Var.i(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(ua4Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= b33Var.i(ce1Var) ? 2048 : 1024;
        }
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zG = b33Var.g(obj) | b33Var.g(ua4Var);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                objP = new ta4(obj, ua4Var);
                b33Var.k0(objP);
            }
            ta4 ta4Var = (ta4) objP;
            ta4Var.c = i;
            e86 e86Var = ta4Var.g;
            rb2 rb2Var = od6.a;
            ta4 ta4Var2 = (ta4) b33Var.k(rb2Var);
            z88 z88VarC = ww6.c();
            h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
            z88 z88VarG = ww6.g(z88VarC);
            try {
                if (ta4Var2 != ((ta4) e86Var.getValue())) {
                    e86Var.setValue(ta4Var2);
                    if (ta4Var.d > 0) {
                        ta4 ta4Var3 = ta4Var.e;
                        if (ta4Var3 != null) {
                            ta4Var3.b();
                        }
                        if (ta4Var2 != null) {
                            ta4Var2.a();
                        } else {
                            ta4Var2 = null;
                        }
                        ta4Var.e = ta4Var2;
                    }
                }
                ww6.v(z88VarC, z88VarG, h13VarE);
                boolean zG2 = b33Var.g(ta4Var);
                Object objP2 = b33Var.P();
                if (zG2 || objP2 == zh0Var) {
                    objP2 = new g94(ta4Var, (byte) 2);
                    b33Var.k0(objP2);
                }
                mj7.R(ta4Var, (h13) objP2, b33Var);
                st3.d(rb2Var.a(ta4Var), ce1Var, b33Var, ((i3 >> 6) & 112) | 8);
            } catch (Throwable th) {
                ww6.v(z88VarC, z88VarG, h13VarE);
                throw th;
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r71(obj, i, ua4Var, ce1Var, i2);
        }
    }

    public static final void f(String str, long j, lf1 lf1Var, int i) {
        b33 b33Var;
        long j2;
        long j3;
        int i2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-393482751);
        int i3 = i | (b33Var2.g(str) ? 4 : 2) | 16;
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            b33Var2.X();
            if ((i & 1) == 0 || b33Var2.B()) {
                j3 = ((k76) b33Var2.k(i89.a)).f;
                i2 = i3 & (-113);
            } else {
                b33Var2.V();
                i2 = i3 & (-113);
                j3 = j;
            }
            b33Var2.r();
            long j4 = j3;
            b33Var = b33Var2;
            z69.b(str, rr5.h0(il5.b, 20.0f, 0.0f, 2), j4, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(i89.b)).e, b33Var, (i2 & 14) | 48, 0, 131064);
            j2 = j4;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            j2 = j;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new jh(str, j2, i, (byte) 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v6, types: [ce1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(final boolean z, final f13 f13Var, ll5 ll5Var, b17 b17Var, qd qdVar, x13 x13Var, boolean z2, float f2, ce1 ce1Var, lf1 lf1Var, final int i, final int i2) {
        ll5 ll5Var2;
        b17 b17VarQ;
        int i3;
        x13 x13Var2;
        int i4;
        ce1 ce1Var2;
        final boolean z3;
        final float f3;
        final ll5 ll5Var3;
        final b17 b17Var2;
        final qd qdVar2;
        x13 x13Var3;
        zb7 zb7VarU;
        qd qdVar3;
        float f4;
        int i5;
        boolean z4;
        x13 x13Var4;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(492221845);
        int i6 = (b33Var.h(z) ? 4 : 2) | i | (b33Var.i(f13Var) ? 32 : 16);
        int i7 = i2 & 4;
        if (i7 != 0) {
            i6 |= 384;
        } else {
            if ((i & 384) == 0) {
                ll5Var2 = ll5Var;
                i6 |= b33Var.g(ll5Var2) ? 256 : 128;
            }
            if ((i2 & 8) != 0) {
                b17VarQ = b17Var;
                int i8 = b33Var.g(b17VarQ) ? 2048 : 1024;
                int i9 = i6 | i8;
                int i10 = i9 | 24576;
                i3 = i2 & 32;
                if (i3 == 0) {
                    if ((196608 & i) == 0) {
                        x13 x13Var5 = x13Var;
                        i10 |= b33Var.i(x13Var5) ? 131072 : 65536;
                        x13Var2 = x13Var5;
                    }
                    i4 = i10 | 14155776;
                    if (b33Var.S(i4 & 1, (38347923 & i4) == 38347922)) {
                        ce1Var2 = ce1Var;
                        b33Var.V();
                        z3 = z2;
                        f3 = f2;
                        ll5Var3 = ll5Var2;
                        b17Var2 = b17VarQ;
                        qdVar2 = qdVar;
                        x13Var3 = x13Var2;
                    } else {
                        b33Var.X();
                        if ((i & 1) == 0 || b33Var.B()) {
                            if (i7 != 0) {
                                ll5Var2 = il5.b;
                            }
                            if ((i2 & 8) != 0) {
                                i4 &= -7169;
                                b17VarQ = Q(b33Var);
                            }
                            qdVar3 = t.j0;
                            x13 x13VarY = x13Var2;
                            if (i3 != 0) {
                                x13VarY = rw.Y(419143791, new uh2(b17VarQ, z), b33Var);
                            }
                            f4 = s07.c;
                            i5 = i4;
                            z4 = true;
                            x13Var4 = x13VarY;
                        } else {
                            b33Var.V();
                            if ((i2 & 8) != 0) {
                                i4 &= -7169;
                            }
                            qdVar3 = qdVar;
                            f4 = f2;
                            i5 = i4;
                            z4 = z2;
                            x13Var4 = x13Var2;
                        }
                        b33Var.r();
                        boolean z5 = z4;
                        ll5 ll5VarC = ll5Var2.c(new t07(z, f13Var, z5, b17VarQ, f4));
                        b85 b85VarC = de0.c(qdVar3, false);
                        int iHashCode = Long.hashCode(b33Var.U);
                        sb6 sb6VarM = b33Var.m();
                        ll5 ll5VarB = bi1.B(b33Var, ll5VarC);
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
                        pe0 pe0Var = pe0.a;
                        ?? r11 = ce1Var;
                        r11.d(pe0Var, b33Var, 54);
                        x13Var4.d(pe0Var, b33Var, Integer.valueOf(((i5 >> 12) & 112) | 6));
                        b33Var.q(true);
                        b17 b17Var3 = b17VarQ;
                        qdVar2 = qdVar3;
                        ll5Var3 = ll5Var2;
                        b17Var2 = b17Var3;
                        f3 = f4;
                        z3 = z5;
                        x13Var3 = x13Var4;
                        ce1Var2 = r11;
                    }
                    final x13 x13Var6 = x13Var3;
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        final ce1 ce1Var3 = ce1Var2;
                        zb7VarU.d = new v13() { // from class: u07
                            @Override // defpackage.v13
                            public final Object l(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                k02.g(z, f13Var, ll5Var3, b17Var2, qdVar2, x13Var6, z3, f3, ce1Var3, (lf1) obj, o42.t0(i | 1), i2);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i10 = 221184 | i9;
                x13Var2 = x13Var;
                i4 = i10 | 14155776;
                if (b33Var.S(i4 & 1, (38347923 & i4) == 38347922)) {
                }
                final x13 x13Var62 = x13Var3;
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            } else {
                b17VarQ = b17Var;
            }
            int i92 = i6 | i8;
            int i102 = i92 | 24576;
            i3 = i2 & 32;
            if (i3 == 0) {
            }
            x13Var2 = x13Var;
            i4 = i102 | 14155776;
            if (b33Var.S(i4 & 1, (38347923 & i4) == 38347922)) {
            }
            final x13 x13Var622 = x13Var3;
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        if ((i2 & 8) != 0) {
        }
        int i922 = i6 | i8;
        int i1022 = i922 | 24576;
        i3 = i2 & 32;
        if (i3 == 0) {
        }
        x13Var2 = x13Var;
        i4 = i1022 | 14155776;
        if (b33Var.S(i4 & 1, (38347923 & i4) == 38347922)) {
        }
        final x13 x13Var6222 = x13Var3;
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final void h(js4 js4Var, f13 f13Var, lf1 lf1Var, int i) {
        f13 f13Var2;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1392203403);
        int i2 = (b33Var.i(js4Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            String str = js4Var.b;
            str.getClass();
            String strE = hr7.a.e();
            if (strE == null) {
                strE = "auvalys://room/";
            }
            la4 la4Var = new la4((Object) js4Var, (Object) strE.concat(str), (Object) context, (Object) f13Var, (byte) 18);
            f13Var2 = f13Var;
            w02.d(f13Var2, false, false, false, 0.0f, 0.0f, false, rw.Y(1308194687, la4Var, b33Var), b33Var, 12582918, 126);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new bo4(js4Var, f13Var2, i, (byte) 3);
        }
    }

    public static final void i(boolean z, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i) {
        int i2;
        f13 f13Var3;
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1825091075);
        if ((i & 48) == 0) {
            i2 = (b33Var.i(f13Var) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(f13Var2) ? 256 : 128;
        }
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            f13Var3 = f13Var2;
            w02.d(f13Var3, false, false, false, 0.0f, 0.0f, false, rw.Y(230521869, new rb1(z, f13Var, f13Var2, (k76) b33Var.k(i89.a)), b33Var), b33Var, ((i2 >> 6) & 14) | 12582912, 126);
        } else {
            f13Var3 = f13Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new oe4(z, f13Var, f13Var3, i);
        }
    }

    public static final void j(String str, boolean z, h13 h13Var, lf1 lf1Var, int i) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(282589893);
        int i2 = i | (b33Var.g(str) ? 4 : 2) | (b33Var.h(z) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            ll5 ll5VarH0 = rr5.h0(l68.j(l68.f(il5.b, 1.0f), 52.0f, 0.0f, 2), 20.0f, 0.0f, 2);
            el7 el7VarA = cl7.a(rw.c, t.t0, b33Var, 48);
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
            z69.b(str, new e84(1.0f, true), ((k76) b33Var.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).c, b33Var, i2 & 14, 0, 131064);
            b33Var = b33Var;
            rw.c(z, h13Var, false, null, b33Var, (i2 >> 3) & 126, 12);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new a20(str, z, h13Var, i, (byte) 1);
        }
    }

    public static final void k(String str, lf1 lf1Var, int i) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(2049743490);
        int i2 = i | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i2 & 1, (i2 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.h0(il5.b, 20.0f, 0.0f, 2), ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((dh9) b33Var2.k(i89.b)).b, b33Var, (i2 & 14) | 48, 24960, 110584);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 15, i, str);
        }
    }

    public static final up3 l(wp3 wp3Var, float f2, float f3, tp3 tp3Var, String str, lf1 lf1Var, int i, int i2) {
        up3 up3Var;
        Float fValueOf = Float.valueOf(f2);
        Float fValueOf2 = Float.valueOf(f3);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = new up3(wp3Var, fValueOf, fValueOf2, tp3Var);
            b33Var.k0(objP);
        }
        up3 up3Var2 = (up3) objP;
        boolean zI = b33Var.i(tp3Var);
        Object objP2 = b33Var.P();
        if (zI || objP2 == zh0Var) {
            up3Var = up3Var2;
            y40 y40Var = new y40((Object) fValueOf, (Object) up3Var, (Object) fValueOf2, (Object) tp3Var, (byte) 12);
            b33Var.k0(y40Var);
            objP2 = y40Var;
        } else {
            up3Var = up3Var2;
        }
        mj7.e0((f13) objP2, b33Var);
        boolean zI2 = b33Var.i(wp3Var);
        Object objP3 = b33Var.P();
        if (zI2 || objP3 == zh0Var) {
            objP3 = new jr2(wp3Var, up3Var, (byte) 20);
            b33Var.k0(objP3);
        }
        mj7.R(up3Var, (h13) objP3, b33Var);
        return up3Var;
    }

    public static final de8 m(rg3 rg3Var) {
        rg3Var.getClass();
        return rg3Var instanceof og3 ? new ce8(((og3) rg3Var).a) : be8.a;
    }

    public static int n(Context context, String str, int i) {
        if (str == null) {
            return 1;
        }
        String[] packagesForUid = context.getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || packagesForUid.length == 0) {
            return 2;
        }
        for (String str2 : packagesForUid) {
            if (str2.equals(str)) {
                return 0;
            }
        }
        return 1;
    }

    public static int o(Context context, String str) {
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, fq.d(context)) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static final Object p(js2 js2Var, v13 v13Var, ek1 ek1Var) {
        int i = dt2.a;
        Object objA = w02.w(dt2.a(js2Var, new ct2((w13) v13Var, (ek1) null, (byte) 0)), 0).a(lw5.X, ek1Var);
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        if (objA != jm1Var) {
            objA = dj9Var;
        }
        return objA == jm1Var ? objA : dj9Var;
    }

    public static void q(jh3 jh3Var) {
        if (jh3Var != null) {
            try {
                jh3Var.b();
            } catch (RemoteException unused) {
            }
        }
    }

    public static final void r(n92 n92Var, sj sjVar, qc7 qc7Var, long j, float f2, ut utVar) {
        sjVar.j();
        sjVar.h(0.0f, 0.0f);
        float fD0 = n92Var.D0(10.0f);
        float f3 = utVar.Y;
        sjVar.g((fD0 * f3) / 2.0f, n92Var.D0(5.0f) * f3);
        sjVar.g(n92Var.D0(10.0f) * f3, 0.0f);
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (qc7Var.c() >> 32)) + (Math.min(qc7Var.c - qc7Var.a, qc7Var.d - qc7Var.b) / 2.0f)) - ((n92Var.D0(10.0f) * f3) / 2.0f);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (qc7Var.c() & 4294967295L)) - n92Var.D0(2.5f);
        sjVar.m((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L));
        float fD02 = utVar.X - n92Var.D0(2.5f);
        long jP0 = n92Var.P0();
        eq eqVarH0 = n92Var.H0();
        long jF = eqVarH0.F();
        eqVarH0.z().i();
        try {
            ((n85) eqVarH0.Y).H(jP0, fD02);
            n92.d1(n92Var, sjVar, j, f2, new bq8(n92Var.D0(2.5f), 0.0f, 0, 0, null, 30), 48);
        } finally {
            wl1.t(eqVarH0, jF);
        }
    }

    public static final Object s(ks2 ks2Var, js2 js2Var, vt8 vt8Var) throws Throwable {
        if (ks2Var instanceof a99) {
            throw ((a99) ks2Var).X;
        }
        Object objA = js2Var.a(ks2Var, vt8Var);
        return objA == jm1.X ? objA : dj9.a;
    }

    public static int t(HandwritingGesture handwritingGesture, xn6 xn6Var) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        xn6Var.b(new kb1(fallbackText, 1));
        return 5;
    }

    public static final Object u(ek1 ek1Var, h13 h13Var) {
        ql5 ql5Var = (ql5) ek1Var.z().k0(u02.J0);
        return ql5Var == null ? h13Var.b(ek1Var) : rr5.x0(new tt0(ql5Var), new qg5(h13Var, null, (byte) 3), ek1Var);
    }

    public static ig5 v(String str) {
        str.getClass();
        Matcher matcher = ig5.c.matcher(str);
        if (!matcher.lookingAt()) {
            qi0.m(yf9.f('\"', "No subtype found for: \"", str));
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        Locale locale = Locale.US;
        locale.getClass();
        strGroup.toLowerCase(locale).getClass();
        String strGroup2 = matcher.group(2);
        strGroup2.getClass();
        strGroup2.toLowerCase(locale).getClass();
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = ig5.d.matcher(str);
        int iEnd = matcher.end();
        while (iEnd < str.length()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(iEnd) + "\" for: \"" + str + '\"').toString());
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 == null) {
                iEnd = matcher2.end();
            } else {
                String strGroup4 = matcher2.group(2);
                if (strGroup4 == null) {
                    strGroup4 = matcher2.group(3);
                } else if (zp8.N(strGroup4, "'", false) && zp8.F(strGroup4, "'", false) && strGroup4.length() > 2) {
                    strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                }
                arrayList.add(strGroup3);
                arrayList.add(strGroup4);
                iEnd = matcher2.end();
            }
        }
        return new ig5((String[]) arrayList.toArray(new String[0]), str);
    }

    public static final hl3 w() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Delete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(6.0f, 19.0f);
        w86VarD.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.g(8.0f);
        w86VarD.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.m(9.0f);
        w86VarD.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.f(8.0f);
        w86VarD.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.n(10.0f);
        w86VarD.c();
        w86VarD.j(18.0f, 4.0f);
        w86VarD.g(-2.5f);
        w86VarD.i(-0.71f, -0.71f);
        w86VarD.e(-0.18f, -0.18f, -0.44f, -0.29f, -0.7f, -0.29f);
        w86VarD.f(9.91f);
        w86VarD.e(-0.26f, 0.0f, -0.52f, 0.11f, -0.7f, 0.29f);
        w86VarD.h(8.5f, 4.0f);
        w86VarD.f(6.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.g(12.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final h42 x(yk3 yk3Var, qz1 qz1Var) {
        py8 py8Var = yk3Var.c;
        if (!(py8Var instanceof r33)) {
            return new cj4(qz1Var);
        }
        tu9 tu9VarP = ym8.p(((r33) py8Var).getView());
        synchronized (tu9VarP) {
            og5 og5Var = tu9VarP.X;
            if (og5Var != null) {
                Bitmap.Config[] configArr = fo9.a;
                if (tt3.o0(Looper.myLooper(), Looper.getMainLooper()) && tu9VarP.h0) {
                    tu9VarP.h0 = false;
                    og5Var.X = qz1Var;
                    return og5Var;
                }
            }
            yi8 yi8Var = tu9VarP.Y;
            if (yi8Var != null) {
                yi8Var.j(null);
            }
            tu9VarP.Y = null;
            og5 og5Var2 = new og5();
            og5Var2.X = qz1Var;
            tu9VarP.X = og5Var2;
            return og5Var2;
        }
    }

    public static final hl3 y() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.FormatSize", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(9.0f, 5.5f);
        w86VarD.e(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        w86VarD.f(14.0f);
        w86VarD.n(10.5f);
        w86VarD.e(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        w86VarD.l(1.5f, -0.67f, 1.5f, -1.5f);
        w86VarD.m(7.0f);
        w86VarD.g(3.5f);
        w86VarD.e(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        w86VarD.k(21.33f, 4.0f, 20.5f, 4.0f);
        w86VarD.g(-10.0f);
        w86VarD.d(9.67f, 4.0f, 9.0f, 4.67f, 9.0f, 5.5f);
        w86VarD.c();
        w86VarD.j(4.5f, 12.0f);
        w86VarD.f(6.0f);
        w86VarD.n(5.5f);
        w86VarD.e(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        w86VarD.k(9.0f, 18.33f, 9.0f, 17.5f);
        w86VarD.m(12.0f);
        w86VarD.g(1.5f);
        w86VarD.e(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        w86VarD.k(11.33f, 9.0f, 10.5f, 9.0f);
        w86VarD.g(-6.0f);
        w86VarD.d(3.67f, 9.0f, 3.0f, 9.67f, 3.0f, 10.5f);
        w86VarD.k(3.67f, 12.0f, 4.5f, 12.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 z() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.LightMode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 7.0f);
        w86VarD.e(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        w86VarD.l(2.24f, 5.0f, 5.0f, 5.0f);
        w86VarD.l(5.0f, -2.24f, 5.0f, -5.0f);
        w86VarD.k(14.76f, 7.0f, 12.0f, 7.0f);
        w86VarD.h(12.0f, 7.0f);
        w86VarD.c();
        w86VarD.j(2.0f, 13.0f);
        w86VarD.i(2.0f, 0.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.i(-2.0f, 0.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.k(1.45f, 13.0f, 2.0f, 13.0f);
        w86VarD.c();
        w86VarD.j(20.0f, 13.0f);
        w86VarD.i(2.0f, 0.0f);
        w86VarD.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.i(-2.0f, 0.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86VarD.k(19.45f, 13.0f, 20.0f, 13.0f);
        w86VarD.c();
        w86VarD.j(11.0f, 2.0f);
        w86VarD.n(2.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.m(2.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.k(11.0f, 1.45f, 11.0f, 2.0f);
        w86VarD.c();
        w86VarD.j(11.0f, 20.0f);
        w86VarD.n(2.0f);
        w86VarD.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarD.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86VarD.n(-2.0f);
        w86VarD.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86VarD.d(11.45f, 19.0f, 11.0f, 19.45f, 11.0f, 20.0f);
        w86VarD.c();
        w86VarD.j(5.99f, 4.58f);
        w86VarD.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        w86VarD.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        w86VarD.i(1.06f, 1.06f);
        w86VarD.e(0.39f, 0.39f, 1.03f, 0.39f, 1.41f, 0.0f);
        w86VarD.l(0.39f, -1.03f, 0.0f, -1.41f);
        w86VarD.h(5.99f, 4.58f);
        w86VarD.c();
        w86VarD.j(18.36f, 16.95f);
        w86VarD.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        w86VarD.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        w86VarD.i(1.06f, 1.06f);
        w86VarD.e(0.39f, 0.39f, 1.03f, 0.39f, 1.41f, 0.0f);
        w86VarD.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
        w86VarD.h(18.36f, 16.95f);
        w86VarD.c();
        w86VarD.j(19.42f, 5.99f);
        w86VarD.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
        w86VarD.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        w86VarD.i(-1.06f, 1.06f);
        w86VarD.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        w86VarD.l(1.03f, 0.39f, 1.41f, 0.0f);
        w86VarD.h(19.42f, 5.99f);
        w86VarD.c();
        w86VarD.j(7.05f, 18.36f);
        w86VarD.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
        w86VarD.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        w86VarD.i(-1.06f, 1.06f);
        w86VarD.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        w86VarD.l(1.03f, 0.39f, 1.41f, 0.0f);
        w86VarD.h(7.05f, 18.36f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }
}
