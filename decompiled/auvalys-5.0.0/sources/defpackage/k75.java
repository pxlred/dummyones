package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.media.AudioDeviceInfo;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLU;
import android.opengl.GLUtils;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public abstract class k75 {
    public static volatile String A;
    public static volatile AudioDeviceInfo B;
    public static volatile boolean C;
    public static final ln0 F;
    public static final ln0 G;
    public static hl3 H;
    public static hl3 I;
    public static hl3 J;
    public static hl3 K;
    public static final ce1 c;
    public static final ce1 d;
    public static final ce1 f;
    public static final ce1 j;
    public static final ce1 n;
    public static final ce1 p;
    public static final ln0 r;
    public static final ln0 s;
    public static final ov3 y;
    public static final n69 a = new n69(19);
    public static final int[] b = {0, 176, 351, 525, 698, 870, 1041, 1131, 1178, 1207, 1226, 1240, 1248, 1254, 1257};
    public static final ce1 e = new ce1(-1865593440, false, new ie1(14));
    public static final ce1 g = new ce1(-1884121767, false, new ie1(15));
    public static final ce1 h = new ce1(-1609470020, false, new ie1(16));
    public static final ce1 i = new ce1(1520720983, false, new ie1(17));
    public static final ce1 k = new ce1(-1380140555, false, new ie1(18));
    public static final ce1 l = new ce1(1498887453, false, new le1(4));
    public static final ce1 m = new ce1(74086292, false, new le1(5));
    public static final ce1 o = new ce1(-339317055, false, new le1(7));
    public static final ce1 q = new ce1(1847895975, false, new me1(22));
    public static final int[] t = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
    public static final int[] u = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};
    public static final int[] v = {12445, 13120, 12344, 12344};
    public static final int[] w = {12445, 13632, 12344, 12344};
    public static final int[] x = {12344};
    public static volatile vk7 z = vk7.X;
    public static final byte[] D = {112, 114, 111, 0};
    public static final byte[] E = {112, 114, 109, 0};

    static {
        byte b2 = 20;
        boolean z2 = false;
        c = new ce1(-2111679480, false, new je1(b2));
        byte b3 = 21;
        d = new ce1(840261489, false, new je1(b3));
        f = new ce1(2120171324, false, new wa1(b2));
        j = new ce1(1583239828, false, new wa1(b3));
        byte b4 = 6;
        n = new ce1(-777255312, false, new le1(b4));
        p = new ce1(2135796672, false, new me1(b3));
        r = new ln0(b4, "UNDEFINED", z2);
        s = new ln0(b4, "REUSABLE_CLAIMED", z2);
        y = new ov3(b2);
        F = new ln0(b4, "NONE", z2);
        G = new ln0(b4, "PENDING", z2);
    }

    public static EGLSurface A(EGLContext eGLContext, EGLDisplay eGLDisplay) throws k43 {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (W("EGL_KHR_surfaceless_context")) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, T(eGLDisplay, t), new int[]{12375, 1, 12374, 1, 12344}, 0);
            q("Error creating a new EGL Pbuffer surface");
        }
        K(eGLDisplay, eGLContext, eGLSurfaceEglCreatePbufferSurface, 1, 1);
        return eGLSurfaceEglCreatePbufferSurface;
    }

    public static void A0(ByteArrayOutputStream byteArrayOutputStream, z12 z12Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        n72.h0(byteArrayOutputStream, str.getBytes(charset).length);
        n72.h0(byteArrayOutputStream, z12Var.e);
        n72.g0(byteArrayOutputStream, z12Var.f, 4);
        n72.g0(byteArrayOutputStream, z12Var.c, 4);
        n72.g0(byteArrayOutputStream, z12Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static long B() {
        if (R() < 3) {
            return 0L;
        }
        long jGlFenceSync = GLES30.glFenceSync(37143, 0);
        r();
        GLES20.glFlush();
        r();
        return jGlFenceSync;
    }

    public static void B0(ByteArrayOutputStream byteArrayOutputStream, int i2, z12 z12Var) throws IOException {
        int i3 = z12Var.g;
        byte[] bArr = new byte[(((Integer.bitCount(i2 & (-2)) * i3) + 7) & (-8)) / 8];
        for (Map.Entry entry : z12Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (i5 != 1 && (i5 & i2) != 0) {
                    if ((i5 & iIntValue2) == i5) {
                        int i6 = (i4 * i3) + iIntValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static int C(int i2, int i3, boolean z2) {
        return z2 ? D(i2, i3, 34842, 5131) : D(i2, i3, 6408, 5121);
    }

    public static void C0(ByteArrayOutputStream byteArrayOutputStream, z12 z12Var) {
        int i2 = 0;
        for (Map.Entry entry : z12Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                n72.h0(byteArrayOutputStream, iIntValue - i2);
                n72.h0(byteArrayOutputStream, 0);
                i2 = iIntValue;
            }
        }
    }

    public static int D(int i2, int i3, int i4, int i5) throws k43 {
        o(i2, i3);
        int iN = N();
        p(3553, iN, 9729);
        GLES20.glTexImage2D(3553, 0, i4, i2, i3, 0, 6408, i5, null);
        r();
        return iN;
    }

    public static final int E(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' <= c2 && c2 < 'G') {
            return c2 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c2);
    }

    public static void F(int i2) {
        GLES20.glDeleteTextures(1, new int[]{i2}, 0);
        r();
    }

    public static void G(EGLContext eGLContext, EGLDisplay eGLDisplay) throws k43 {
        if (eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
            return;
        }
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        q("Error releasing context");
        if (eGLContext == null || eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
            return;
        }
        EGL14.eglDestroyContext(eGLDisplay, eGLContext);
        q("Error destroying context");
    }

    public static void H(EGLDisplay eGLDisplay, EGLSurface eGLSurface) throws k43 {
        if (eGLDisplay == null || eGLDisplay.equals(EGL14.EGL_NO_DISPLAY) || eGLSurface == null || eGLSurface.equals(EGL14.EGL_NO_SURFACE)) {
            return;
        }
        EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
        q("Error destroying surface");
    }

    public static final void I(oo5 oo5Var, it0 it0Var, nf0 nf0Var, float f2, g08 g08Var, l49 l49Var, o92 o92Var) {
        it0Var.i();
        ArrayList arrayList = oo5Var.h;
        if (arrayList.size() <= 1 || (nf0Var instanceof nb8)) {
            J(oo5Var, it0Var, nf0Var, f2, g08Var, l49Var, o92Var);
        } else {
            if (!(nf0Var instanceof b08)) {
                k91.d();
                return;
            }
            int size = arrayList.size();
            float fMax = 0.0f;
            float f3 = 0.0f;
            for (int i2 = 0; i2 < size; i2++) {
                nj njVar = ((o76) arrayList.get(i2)).a;
                f3 += njVar.f;
                fMax = Math.max(fMax, njVar.d());
            }
            Shader shaderB = ((b08) nf0Var).b((Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                nj njVar2 = ((o76) arrayList.get(i3)).a;
                njVar2.g(it0Var, new of0(shaderB), f2, g08Var, l49Var, o92Var);
                it0Var.p(0.0f, njVar2.f);
                matrix.setTranslate(0.0f, -njVar2.f);
                shaderB.setLocalMatrix(matrix);
            }
        }
        it0Var.q();
    }

    public static final void J(oo5 oo5Var, it0 it0Var, nf0 nf0Var, float f2, g08 g08Var, l49 l49Var, o92 o92Var) {
        ArrayList arrayList = oo5Var.h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            o76 o76Var = (o76) arrayList.get(i2);
            o76Var.a.g(it0Var, nf0Var, f2, g08Var, l49Var, o92Var);
            it0Var.p(0.0f, o76Var.a.f);
        }
    }

    public static void K(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i2, int i3) throws k43 {
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
        q("Error making context current");
        L(0, i2, i3);
        if (eGLSurface.equals(EGL14.EGL_NO_SURFACE) || R() < 3) {
            return;
        }
        GLES30.glDrawBuffers(1, new int[]{1029}, 0);
        r();
        GLES30.glReadBuffer(1029);
        r();
    }

    public static void L(int i2, int i3, int i4) {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        if (iArr[0] != i2) {
            GLES20.glBindFramebuffer(36160, i2);
        }
        r();
        GLES20.glViewport(0, 0, i3, i4);
        r();
    }

    public static String M(String str, String str2, byte[] bArr) {
        byte[] bArr2 = yd5.A;
        byte[] bArr3 = yd5.B;
        String str3 = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return u06.s(new StringBuilder(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int N() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        r();
        return iArr[0];
    }

    public static final hl3 O() {
        hl3 hl3Var = I;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.AutoFixHigh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(20.45f, 6.0f, 0.49f, -1.06f);
        w86VarE.h(22.0f, 4.45f);
        w86VarE.e(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        w86VarE.i(-1.06f, -0.49f);
        w86VarE.h(20.45f, 2.0f);
        w86VarE.e(-0.18f, -0.39f, -0.73f, -0.39f, -0.91f, 0.0f);
        w86VarE.i(-0.49f, 1.06f);
        w86VarE.h(18.0f, 3.55f);
        w86VarE.e(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        w86VarE.i(1.06f, 0.49f);
        w86VarE.h(19.55f, 6.0f);
        w86VarE.d(19.72f, 6.39f, 20.28f, 6.39f, 20.45f, 6.0f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        w86 w86VarE2 = um2.e(8.95f, 6.0f, 0.49f, -1.06f);
        w86VarE2.i(1.06f, -0.49f);
        w86VarE2.e(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        w86VarE2.h(9.44f, 3.06f);
        w86VarE2.h(8.95f, 2.0f);
        w86VarE2.d(8.78f, 1.61f, 8.22f, 1.61f, 8.05f, 2.0f);
        w86VarE2.h(7.56f, 3.06f);
        w86VarE2.h(6.5f, 3.55f);
        w86VarE2.e(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        w86VarE2.i(1.06f, 0.49f);
        w86VarE2.h(8.05f, 6.0f);
        w86VarE2.d(8.22f, 6.39f, 8.78f, 6.39f, 8.95f, 6.0f);
        w86VarE2.c();
        gl3.c(gl3Var, w86VarE2.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var3 = new nb8(-72057594037927936L);
        w86 w86VarE3 = um2.e(19.55f, 13.5f, -0.49f, 1.06f);
        w86VarE3.h(18.0f, 15.05f);
        w86VarE3.e(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        w86VarE3.i(1.06f, 0.49f);
        w86VarE3.i(0.49f, 1.06f);
        w86VarE3.e(0.18f, 0.39f, 0.73f, 0.39f, 0.91f, 0.0f);
        w86VarE3.i(0.49f, -1.06f);
        w86VarE3.h(22.0f, 15.95f);
        w86VarE3.e(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        w86VarE3.i(-1.06f, -0.49f);
        w86VarE3.i(-0.49f, -1.06f);
        w86VarE3.d(20.28f, 13.11f, 19.72f, 13.11f, 19.55f, 13.5f);
        w86VarE3.c();
        gl3.c(gl3Var, w86VarE3.a, 0, nb8Var3, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var4 = new nb8(-72057594037927936L);
        w86 w86VarE4 = um2.e(17.71f, 9.12f, -2.83f, -2.83f);
        w86VarE4.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86VarE4.h(2.29f, 17.46f);
        w86VarE4.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86VarE4.i(2.83f, 2.83f);
        w86VarE4.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86VarE4.i(11.17f, -11.17f);
        w86VarE4.d(18.1f, 10.15f, 18.1f, 9.51f, 17.71f, 9.12f);
        w86VarE4.c();
        w86VarE4.j(14.21f, 11.21f);
        w86VarE4.i(-1.41f, -1.41f);
        w86VarE4.i(1.38f, -1.38f);
        w86VarE4.i(1.41f, 1.41f);
        w86VarE4.h(14.21f, 11.21f);
        w86VarE4.c();
        gl3.c(gl3Var, w86VarE4.a, 0, nb8Var4, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        I = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 P() {
        hl3 hl3Var = J;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.BugReport", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(19.0f, 8.0f);
        w86Var.g(-1.81f);
        w86Var.e(-0.45f, -0.78f, -1.07f, -1.45f, -1.82f, -1.96f);
        w86Var.i(0.93f, -0.93f);
        w86Var.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        w86Var.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86Var.i(-1.47f, 1.47f);
        w86Var.d(12.96f, 5.06f, 12.49f, 5.0f, 12.0f, 5.0f);
        w86Var.l(-0.96f, 0.06f, -1.41f, 0.17f);
        w86Var.h(9.11f, 3.7f);
        w86Var.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        w86Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86Var.i(0.92f, 0.93f);
        w86Var.d(7.88f, 6.55f, 7.26f, 7.22f, 6.81f, 8.0f);
        w86Var.h(5.0f, 8.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(1.09f);
        w86Var.e(-0.05f, 0.33f, -0.09f, 0.66f, -0.09f, 1.0f);
        w86Var.n(1.0f);
        w86Var.h(5.0f, 12.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(1.0f);
        w86Var.n(1.0f);
        w86Var.e(0.0f, 0.34f, 0.04f, 0.67f, 0.09f, 1.0f);
        w86Var.h(5.0f, 16.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.l(0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(1.81f);
        w86Var.e(1.04f, 1.79f, 2.97f, 3.0f, 5.19f, 3.0f);
        w86Var.l(4.15f, -1.21f, 5.19f, -3.0f);
        w86Var.h(19.0f, 18.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.g(-1.09f);
        w86Var.e(0.05f, -0.33f, 0.09f, -0.66f, 0.09f, -1.0f);
        w86Var.n(-1.0f);
        w86Var.g(1.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.g(-1.0f);
        w86Var.n(-1.0f);
        w86Var.e(0.0f, -0.34f, -0.04f, -0.67f, -0.09f, -1.0f);
        w86Var.h(19.0f, 10.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        um2.x(w86Var, 13.0f, 16.0f, -2.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86Var.l(0.45f, -1.0f, 1.0f, -1.0f);
        w86Var.g(2.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86Var.l(-0.45f, 1.0f, -1.0f, 1.0f);
        um2.x(w86Var, 13.0f, 12.0f, -2.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86Var.l(0.45f, -1.0f, 1.0f, -1.0f);
        w86Var.g(2.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86Var.l(-0.45f, 1.0f, -1.0f, 1.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        J = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 Q() {
        hl3 hl3Var = K;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.ContentCopy", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(15.0f, 20.0f);
        w86Var.f(5.0f);
        w86Var.m(7.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.g(0.0f);
        w86Var.d(3.45f, 6.0f, 3.0f, 6.45f, 3.0f, 7.0f);
        w86Var.n(13.0f);
        w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var.g(10.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.n(0.0f);
        w86Var.d(16.0f, 20.45f, 15.55f, 20.0f, 15.0f, 20.0f);
        w86Var.c();
        w86Var.j(20.0f, 16.0f);
        w86Var.m(4.0f);
        w86Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86Var.f(9.0f);
        w86Var.d(7.9f, 2.0f, 7.0f, 2.9f, 7.0f, 4.0f);
        w86Var.n(12.0f);
        w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var.g(9.0f);
        w86Var.d(19.1f, 18.0f, 20.0f, 17.1f, 20.0f, 16.0f);
        w86Var.c();
        w86Var.j(18.0f, 16.0f);
        w86Var.f(9.0f);
        w86Var.m(4.0f);
        w86Var.g(9.0f);
        w86Var.m(16.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        K = hl3VarD;
        return hl3VarD;
    }

    public static long R() {
        EGL14.eglQueryContext(EGL14.eglGetDisplay(0), EGL14.eglGetCurrentContext(), 12440, new int[1], 0);
        r();
        return r0[0];
    }

    public static EGLDisplay S() throws k43 {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        s("No EGL display.", !eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        s("Error in eglInitialize.", EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0));
        q("Error in getDefaultEglDisplay");
        return eGLDisplayEglGetDisplay;
    }

    public static EGLConfig T(EGLDisplay eGLDisplay, int[] iArr) throws k43 {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            return eGLConfigArr[0];
        }
        throw new k43("eglChooseConfig failed.");
    }

    public static float[] U() {
        return new float[]{-1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    }

    public static boolean V() {
        return Build.VERSION.SDK_INT >= 33 && W("EGL_EXT_gl_colorspace_bt2020_pq");
    }

    public static boolean W(String str) {
        String strEglQueryString = EGL14.eglQueryString(S(), 12373);
        return strEglQueryString != null && strEglQueryString.contains(str);
    }

    public static vk7 X(int i2) {
        vk7 vk7Var = vk7.h0;
        if (i2 == 8) {
            return vk7Var;
        }
        if (i2 != 19) {
            if (i2 == 22 || i2 == 11 || i2 == 12) {
                return vk7.Z;
            }
            switch (i2) {
                case 1:
                case 2:
                    return vk7.X;
                case 3:
                case 4:
                case 5:
                case 6:
                    break;
                default:
                    return (Build.VERSION.SDK_INT < 31 || !(i2 == 26 || i2 == 27)) ? vk7.i0 : vk7Var;
            }
        }
        return vk7.Y;
    }

    public static final void Y(du9 du9Var, p74 p74Var) {
        long jM0 = ((lq3) p74Var.J0.d).m0(0L);
        int iRound = Math.round(Float.intBitsToFloat((int) (jM0 >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jM0 & 4294967295L)));
        du9Var.layout(iRound, iRound2, du9Var.getMeasuredWidth() + iRound, du9Var.getMeasuredHeight() + iRound2);
    }

    public static final long Z(long j2, long j3, float f2) {
        xy5 xy5Var = l91.x;
        long jB = p81.b(j2, xy5Var);
        long jB2 = p81.b(j3, xy5Var);
        float fD = p81.d(jB);
        float fH = p81.h(jB);
        float fG = p81.g(jB);
        float fE = p81.e(jB);
        float fD2 = p81.d(jB2);
        float fH2 = p81.h(jB2);
        float fG2 = p81.g(jB2);
        float fE2 = p81.e(jB2);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        return p81.b(n(x32.B(fH, fH2, f2), x32.B(fG, fG2, f2), x32.B(fE, fE2, f2), x32.B(fD, fD2, f2), xy5Var), p81.f(j3));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0287  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final cp cpVar, final ll5 ll5Var, final b89 b89Var, final h13 h13Var, final int i2, final boolean z2, final int i3, final int i4, final Map map, lf1 lf1Var, final int i5, final int i6) {
        boolean z3;
        int i7;
        yu7 yu7Var;
        boolean z4;
        boolean z5;
        zv2 zv2Var;
        boolean z6;
        Object objP;
        zq5 zq5Var;
        boolean zG;
        Object objP2;
        byte b2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1343466571);
        int i8 = (i5 & 6) == 0 ? (b33Var.g(cpVar) ? 4 : 2) | i5 : i5;
        if ((i5 & 48) == 0) {
            i8 |= b33Var.g(ll5Var) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i8 |= b33Var.g(b89Var) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i8 |= b33Var.i(h13Var) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i8 |= b33Var.e(i2) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            z3 = z2;
            i8 |= b33Var.h(z3) ? 131072 : 65536;
        } else {
            z3 = z2;
        }
        if ((1572864 & i5) == 0) {
            i8 |= b33Var.e(i3) ? 1048576 : 524288;
        }
        if ((12582912 & i5) == 0) {
            i8 |= b33Var.e(i4) ? 8388608 : 4194304;
        }
        if ((100663296 & i5) == 0) {
            i8 |= b33Var.i(map) ? 67108864 : 33554432;
        }
        int i9 = i8 | 805306368;
        int i10 = (i6 & 6) == 0 ? i6 | ((i6 & 8) == 0 ? b33Var.g(null) : b33Var.i(null) ? 4 : 2) : i6;
        if (b33Var.S(i9 & 1, ((i9 & 306783379) == 306783378 && (i10 & 3) == 2) ? false : true)) {
            s22.v0(i4, i3);
            hw7 hw7Var = (hw7) b33Var.k(iw7.a);
            Object obj = kf1.a;
            if (hw7Var != null) {
                b33Var.b0(1588272647);
                long j2 = ((t79) b33Var.k(u79.a)).b;
                Object[] objArr = {hw7Var};
                i7 = i9;
                ya4 ya4Var = new ya4(new w0(hw7Var, (byte) 4), new w10((byte) 19));
                boolean zI = b33Var.i(hw7Var);
                Object objP3 = b33Var.P();
                if (zI || objP3 == obj) {
                    b2 = 0;
                    objP3 = new ta0(hw7Var, b2);
                    b33Var.k0(objP3);
                } else {
                    b2 = 0;
                }
                long jLongValue = ((Number) f72.V(objArr, ya4Var, (f13) objP3, b33Var, b2)).longValue();
                boolean zF = b33Var.f(jLongValue) | b33Var.g(hw7Var) | b33Var.f(j2);
                Object objP4 = b33Var.P();
                if (zF || objP4 == obj) {
                    objP4 = new yu7(jLongValue, hw7Var, j2);
                    b33Var.k0(objP4);
                }
                yu7Var = (yu7) objP4;
                b33Var.q(false);
            } else {
                i7 = i9;
                b33Var.b0(1588900273);
                b33Var.q(false);
                yu7Var = null;
            }
            g76 g76Var = ep.a;
            int length = cpVar.Y.length();
            List list = cpVar.X;
            if (list != null) {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    bp bpVar = (bp) list.get(i11);
                    if ((bpVar.a instanceof ip8) && "androidx.compose.foundation.text.inlineContent".equals(bpVar.d)) {
                        z4 = false;
                        if (dp.b(0, length, bpVar.b, bpVar.c)) {
                            z5 = true;
                            break;
                        }
                    }
                }
                z4 = false;
                z5 = false;
                boolean zF2 = ur8.f(cpVar);
                zv2Var = (zv2) b33Var.k(jg1.l);
                if (!z5 || zF2) {
                    boolean z7 = z4;
                    yu7 yu7Var2 = yu7Var;
                    b33Var.b0(1590195670);
                    z6 = (i7 & 14) != 4 ? true : z7;
                    objP = b33Var.P();
                    if (!z6 || objP == obj) {
                        objP = n62.N(cpVar);
                        b33Var.k0(objP);
                    }
                    zq5Var = (zq5) objP;
                    cp cpVar2 = (cp) zq5Var.getValue();
                    zG = b33Var.g(zq5Var);
                    objP2 = b33Var.P();
                    if (!zG || objP2 == obj) {
                        objP2 = new q8(zq5Var, (byte) 9);
                        b33Var.k0(objP2);
                    }
                    int i12 = i7 << 6;
                    j(ll5Var, cpVar2, h13Var, z5, map, b89Var, i2, z2, i3, i4, zv2Var, yu7Var2, (h13) objP2, b33Var, ((i7 >> 3) & 910) | ((i7 >> 12) & 57344) | ((i7 << 9) & 458752) | (3670016 & i12) | (29360128 & i12) | (234881024 & i12) | (i12 & 1879048192), ((i7 >> 21) & 896) | (57344 & (i10 << 12)));
                    b33Var = b33Var;
                    b33Var.q(false);
                } else {
                    b33Var.b0(1589148149);
                    cb0.a(cpVar, b89Var, zv2Var, null, z3, b33Var);
                    boolean z8 = z4;
                    ll5 ll5VarU0 = u0(ll5Var, cpVar, b89Var, h13Var, i2, z2, i3, i4, zv2Var, null, null, yu7Var, null, null);
                    th thVar = th.f;
                    int iHashCode = Long.hashCode(b33Var.U);
                    ll5 ll5VarB = bi1.B(b33Var, ll5VarU0);
                    sb6 sb6VarM = b33Var.m();
                    ff1.l.getClass();
                    b33Var.e0();
                    if (b33Var.T) {
                        b33Var.l(p74.W0);
                    } else {
                        b33Var.n0();
                    }
                    nl8.B(b33Var, t.O0, thVar);
                    nl8.B(b33Var, t.N0, sb6VarM);
                    nl8.y(b33Var);
                    nl8.B(b33Var, t.M0, ll5VarB);
                    nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                    b33Var.q(true);
                    b33Var.q(z8);
                    b33Var = b33Var;
                }
            } else {
                z4 = false;
                z5 = false;
                boolean zF22 = ur8.f(cpVar);
                zv2Var = (zv2) b33Var.k(jg1.l);
                if (z5) {
                    boolean z72 = z4;
                    yu7 yu7Var22 = yu7Var;
                    b33Var.b0(1590195670);
                    if ((i7 & 14) != 4) {
                    }
                    objP = b33Var.P();
                    if (!z6) {
                        objP = n62.N(cpVar);
                        b33Var.k0(objP);
                        zq5Var = (zq5) objP;
                        cp cpVar22 = (cp) zq5Var.getValue();
                        zG = b33Var.g(zq5Var);
                        objP2 = b33Var.P();
                        if (!zG) {
                            objP2 = new q8(zq5Var, (byte) 9);
                            b33Var.k0(objP2);
                            int i122 = i7 << 6;
                            j(ll5Var, cpVar22, h13Var, z5, map, b89Var, i2, z2, i3, i4, zv2Var, yu7Var22, (h13) objP2, b33Var, ((i7 >> 3) & 910) | ((i7 >> 12) & 57344) | ((i7 << 9) & 458752) | (3670016 & i122) | (29360128 & i122) | (234881024 & i122) | (i122 & 1879048192), ((i7 >> 21) & 896) | (57344 & (i10 << 12)));
                            b33Var = b33Var;
                            b33Var.q(false);
                        }
                    }
                }
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: wa0
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT0 = o42.t0(i5 | 1);
                    int iT02 = o42.t0(i6);
                    cp cpVar3 = cpVar;
                    ll5 ll5Var2 = ll5Var;
                    b89 b89Var2 = b89Var;
                    h13 h13Var2 = h13Var;
                    byte b3 = i2;
                    boolean z9 = z2;
                    int i13 = i3;
                    boolean z10 = i4;
                    Map map2 = map;
                    k75.a(cpVar3, ll5Var2, b89Var2, h13Var2, b3, z9, i13, z10 ? 1 : 0, map2, (lf1) obj2, iT0, iT02);
                    return dj9.a;
                }
            };
        }
    }

    public static final float a0(long j2) {
        h91 h91VarF = p81.f(j2);
        if (!rr5.I(h91VarF.b, 12884901888L)) {
            fq3.a("The specified color must be encoded in an RGB color space. The supplied color space is ".concat(rr5.t0(h91VarF.b)));
        }
        ai7 ai7Var = ((di7) h91VarF).p;
        double dC = ai7Var.c(p81.h(j2));
        float fC = (float) ((ai7Var.c(p81.e(j2)) * 0.0722d) + (ai7Var.c(p81.g(j2)) * 0.7152d) + (dC * 0.2126d));
        if (fC < 0.0f) {
            fC = 0.0f;
        }
        if (fC > 1.0f) {
            return 1.0f;
        }
        return fC;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final String str, ll5 ll5Var, final b89 b89Var, int i2, boolean z2, final int i3, int i4, c30 c30Var, lf1 lf1Var, final int i5, final int i6) {
        int i7;
        ll5 ll5Var2;
        int i8;
        int i9;
        int i10;
        boolean z3;
        int i11;
        int i12;
        int i13;
        int i14;
        b33 b33Var;
        final c30 c30Var2;
        final int i15;
        final ll5 ll5Var3;
        final int i16;
        final boolean z4;
        zb7 zb7VarU;
        ll5 ll5Var4;
        boolean z5;
        yu7 yu7Var;
        ll5 ll5Var5;
        zv2 zv2Var;
        boolean z6;
        c30 c30Var3;
        ll5 ll5VarU0;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1040751001);
        if ((i5 & 6) == 0) {
            i7 = (b33Var2.g(str) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        int i17 = i6 & 2;
        if (i17 != 0) {
            i7 |= 48;
        } else {
            if ((i5 & 48) == 0) {
                ll5Var2 = ll5Var;
                i7 |= b33Var2.g(ll5Var2) ? 32 : 16;
            }
            if ((i5 & 384) == 0) {
                i7 |= b33Var2.g(b89Var) ? 256 : 128;
            }
            if ((i6 & 8) == 0) {
                i7 |= 3072;
            } else if ((i5 & 3072) == 0) {
                i7 |= b33Var2.i(null) ? 2048 : 1024;
            }
            i8 = i6 & 16;
            if (i8 == 0) {
                i7 |= 24576;
            } else {
                if ((i5 & 24576) == 0) {
                    i9 = i2;
                    i7 |= b33Var2.e(i9) ? 16384 : 8192;
                }
                i10 = i6 & 32;
                if (i10 == 0) {
                    if ((196608 & i5) == 0) {
                        z3 = z2;
                        i7 |= b33Var2.h(z3) ? 131072 : 65536;
                    }
                    if ((i5 & 1572864) == 0) {
                        i7 |= b33Var2.e(i3) ? 1048576 : 524288;
                    }
                    i11 = i6 & 128;
                    if (i11 == 0) {
                        i7 |= 12582912;
                        i12 = i4;
                    } else {
                        i12 = i4;
                        if ((i5 & 12582912) == 0) {
                            i7 |= b33Var2.e(i12) ? 8388608 : 4194304;
                        }
                    }
                    i13 = i7 | 100663296;
                    i14 = i6 & 512;
                    if (i14 == 0) {
                        i13 = i7 | 905969664;
                    } else if ((805306368 & i5) == 0) {
                        i13 |= (1073741824 & i5) == 0 ? b33Var2.g(c30Var) : b33Var2.i(c30Var) ? 536870912 : 268435456;
                    }
                    if (b33Var2.S(i13 & 1, (i13 & 306783379) == 306783378)) {
                        b33Var = b33Var2;
                        b33Var.V();
                        c30Var2 = c30Var;
                        i15 = i12;
                        ll5Var3 = ll5Var2;
                        i16 = i9;
                        z4 = z3;
                    } else {
                        ll5 ll5Var6 = i17 != 0 ? il5.b : ll5Var2;
                        if (i8 != 0) {
                            i9 = 1;
                        }
                        boolean z7 = i10 != 0 ? true : z3;
                        int i18 = i11 != 0 ? 1 : i12;
                        c30 c30Var4 = i14 != 0 ? null : c30Var;
                        s22.v0(i18, i3);
                        hw7 hw7Var = (hw7) b33Var2.k(iw7.a);
                        if (hw7Var != null) {
                            b33Var2.b0(356427477);
                            long j2 = ((t79) b33Var2.k(u79.a)).b;
                            Object[] objArr = {hw7Var};
                            ya4 ya4Var = new ya4(new w0(hw7Var, (byte) 4), new w10((byte) 19));
                            boolean zI = b33Var2.i(hw7Var);
                            Object objP = b33Var2.P();
                            ll5Var4 = ll5Var6;
                            Object obj = kf1.a;
                            if (zI || objP == obj) {
                                objP = new ta0(hw7Var, (byte) 1);
                                b33Var2.k0(objP);
                            }
                            z5 = z7;
                            long jLongValue = ((Number) f72.V(objArr, ya4Var, (f13) objP, b33Var2, 0)).longValue();
                            boolean zF = b33Var2.f(jLongValue) | b33Var2.g(hw7Var) | b33Var2.f(j2);
                            Object objP2 = b33Var2.P();
                            if (zF || objP2 == obj) {
                                objP2 = new yu7(jLongValue, hw7Var, j2);
                                b33Var2.k0(objP2);
                            }
                            yu7Var = (yu7) objP2;
                            b33Var2.q(false);
                        } else {
                            ll5Var4 = ll5Var6;
                            z5 = z7;
                            b33Var2.b0(357055103);
                            b33Var2.q(false);
                            yu7Var = null;
                        }
                        zv2 zv2Var2 = (zv2) b33Var2.k(jg1.l);
                        Executor executor = (Executor) b33Var2.k(cb0.a);
                        if (executor == null || !cb0.b(str.length())) {
                            ll5Var5 = ll5Var4;
                            zv2Var = zv2Var2;
                            z4 = z5;
                            z6 = false;
                            b33Var2.b0(-1248455541);
                            b33Var2.q(false);
                        } else {
                            b33Var2.b0(-1250263182);
                            zv2Var = zv2Var2;
                            try {
                                ll5Var5 = ll5Var4;
                                try {
                                    z4 = z5;
                                    try {
                                        executor.execute(new bb0((byte) 0, b89Var, (y64) b33Var2.k(jg1.o), str, (r02) b33Var2.k(jg1.i), zv2Var, z5));
                                    } catch (RejectedExecutionException unused) {
                                    }
                                } catch (RejectedExecutionException unused2) {
                                    z4 = z5;
                                }
                            } catch (RejectedExecutionException unused3) {
                                ll5Var5 = ll5Var4;
                                z4 = z5;
                            }
                            z6 = false;
                            b33Var2.q(false);
                        }
                        if (yu7Var == null && c30Var4 == null) {
                            b33Var2.b0(358076243);
                            b33Var2.q(z6);
                            i16 = i9;
                            i15 = i18;
                            ll5VarU0 = ll5Var5.c(new v79(str, b89Var, zv2Var, i16, z4, i3, i15));
                            b33Var = b33Var2;
                            c30Var3 = c30Var4;
                        } else {
                            i16 = i9;
                            int i19 = i18;
                            b33Var2.b0(357432497);
                            boolean z8 = z6;
                            i15 = i19;
                            b33Var = b33Var2;
                            ll5 ll5Var7 = ll5Var5;
                            c30Var3 = c30Var4;
                            ll5VarU0 = u0(ll5Var7, new cp(str), b89Var, null, i16, z4, i3, i15, (zv2) b33Var2.k(jg1.l), null, null, yu7Var, null, c30Var3);
                            ll5Var5 = ll5Var7;
                            b33Var.q(z8);
                        }
                        th thVar = th.f;
                        int iHashCode = Long.hashCode(b33Var.U);
                        ll5 ll5VarB = bi1.B(b33Var, ll5VarU0);
                        sb6 sb6VarM = b33Var.m();
                        ff1.l.getClass();
                        b33Var.e0();
                        if (b33Var.T) {
                            b33Var.l(p74.W0);
                        } else {
                            b33Var.n0();
                        }
                        nl8.B(b33Var, t.O0, thVar);
                        nl8.B(b33Var, t.N0, sb6VarM);
                        nl8.y(b33Var);
                        nl8.B(b33Var, t.M0, ll5VarB);
                        nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
                        b33Var.q(true);
                        ll5Var3 = ll5Var5;
                        c30Var2 = c30Var3;
                    }
                    zb7VarU = b33Var.u();
                    if (zb7VarU == null) {
                        zb7VarU.d = new v13() { // from class: va0
                            @Override // defpackage.v13
                            public final Object l(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                k75.b(str, ll5Var3, b89Var, i16, z4, i3, i15, c30Var2, (lf1) obj2, o42.t0(i5 | 1), i6);
                                return dj9.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i7 |= 196608;
                z3 = z2;
                if ((i5 & 1572864) == 0) {
                }
                i11 = i6 & 128;
                if (i11 == 0) {
                }
                i13 = i7 | 100663296;
                i14 = i6 & 512;
                if (i14 == 0) {
                }
                if (b33Var2.S(i13 & 1, (i13 & 306783379) == 306783378)) {
                }
                zb7VarU = b33Var.u();
                if (zb7VarU == null) {
                }
            }
            i9 = i2;
            i10 = i6 & 32;
            if (i10 == 0) {
            }
            z3 = z2;
            if ((i5 & 1572864) == 0) {
            }
            i11 = i6 & 128;
            if (i11 == 0) {
            }
            i13 = i7 | 100663296;
            i14 = i6 & 512;
            if (i14 == 0) {
            }
            if (b33Var2.S(i13 & 1, (i13 & 306783379) == 306783378)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
            }
        }
        ll5Var2 = ll5Var;
        if ((i5 & 384) == 0) {
        }
        if ((i6 & 8) == 0) {
        }
        i8 = i6 & 16;
        if (i8 == 0) {
        }
        i9 = i2;
        i10 = i6 & 32;
        if (i10 == 0) {
        }
        z3 = z2;
        if ((i5 & 1572864) == 0) {
        }
        i11 = i6 & 128;
        if (i11 == 0) {
        }
        i13 = i7 | 100663296;
        i14 = i6 & 512;
        if (i14 == 0) {
        }
        if (b33Var2.S(i13 & 1, (i13 & 306783379) == 306783378)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    public static final ArrayList b0(List list, f13 f13Var) {
        my5 my5Var;
        if (!((Boolean) f13Var.a()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            x75 x75Var = (x75) list.get(i2);
            Object objZ = x75Var.Z();
            objZ.getClass();
            nv5 nv5Var = ((r79) objZ).b;
            g79 g79Var = (g79) nv5Var.Y;
            bp bpVar = (bp) nv5Var.Z;
            c79 c79Var = (c79) g79Var.a.getValue();
            byte b3 = 8;
            if (c79Var == null) {
                my5Var = new my5(b3, b2, b2, new zg8((byte) 29));
            } else {
                bp bpVarC = g79.c(bpVar, c79Var);
                if (bpVarC == null) {
                    my5Var = new my5(b3, b2, b2, new f79(b2));
                } else {
                    qs3 qs3VarM = x32.M(c79Var.k(bpVarC.b, bpVarC.c).f());
                    my5Var = new my5(b3, qs3VarM.c - qs3VarM.a, qs3VarM.d - qs3VarM.b, new qg8((Object) qs3VarM, (byte) 10));
                }
            }
            int i3 = my5Var.Y;
            int i4 = my5Var.Z;
            arrayList.add(new g76(x75Var.S(s55.z(i3, i3, i4, i4)), (f13) my5Var.h0));
        }
        return arrayList;
    }

    public static long c(int i2, int i3) {
        long[] jArr = jv0.j;
        int i4 = b[i2 < i3 ? i2 : i3];
        if (i2 <= i3) {
            i2 = i3;
        }
        return jArr[i4 + i2];
    }

    public static int[] c0(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int iU = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iU += (int) n72.U(byteArrayInputStream, 2);
            iArr[i3] = iU;
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(float f2, float f3, float f4, float f5, h91 h91Var) {
        int i2;
        int i3;
        int i4;
        float fB;
        float fA;
        int i5;
        int i6;
        int i7;
        int i8;
        float fB2;
        float fA2;
        int i9;
        int i10;
        int i11;
        if (h91Var.c()) {
            float f6 = f5 < 0.0f ? 0.0f : f5;
            if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            int i12 = ((int) ((f6 * 255.0f) + 0.5f)) << 24;
            float f7 = f2 < 0.0f ? 0.0f : f2;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i13 = i12 | (((int) ((f7 * 255.0f) + 0.5f)) << 16);
            float f8 = f3 < 0.0f ? 0.0f : f3;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i14 = i13 | (((int) ((f8 * 255.0f) + 0.5f)) << 8);
            return (i14 | ((int) ((((f4 >= 0.0f ? f4 : 0.0f) <= 1.0f ? r6 : 1.0f) * 255.0f) + 0.5f))) << 32;
        }
        int i15 = h91Var.c;
        if (i15 == -1) {
            fq3.a("Unknown color space, please use a color space in ColorSpaces");
        }
        float fB3 = h91Var.b(0);
        float fA3 = h91Var.a(0);
        if (f2 >= fB3) {
            fB3 = f2;
        }
        if (fB3 <= fA3) {
            fA3 = fB3;
        }
        int iFloatToRawIntBits = Float.floatToRawIntBits(fA3);
        int i16 = iFloatToRawIntBits >>> 31;
        int i17 = (iFloatToRawIntBits >>> 23) & 255;
        int i18 = iFloatToRawIntBits & 8388607;
        if (i17 == 255) {
            i3 = i18 != 0 ? 512 : 0;
            i2 = 31;
        } else {
            i2 = i17 - 112;
            if (i2 >= 31) {
                i3 = 0;
                i2 = 49;
            } else if (i2 > 0) {
                int i19 = i18 >> 13;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i4 = (((i2 << 10) | i19) + 1) | (i16 << 15);
                    short s2 = (short) i4;
                    fB = h91Var.b(1);
                    fA = h91Var.a(1);
                    if (f3 >= fB) {
                        fB = f3;
                    }
                    if (fB <= fA) {
                        fA = fB;
                    }
                    int iFloatToRawIntBits2 = Float.floatToRawIntBits(fA);
                    int i20 = iFloatToRawIntBits2 >>> 31;
                    i5 = (iFloatToRawIntBits2 >>> 23) & 255;
                    int i21 = iFloatToRawIntBits2 & 8388607;
                    if (i5 != 255) {
                        i7 = i21 != 0 ? 512 : 0;
                        i6 = 31;
                    } else {
                        i6 = i5 - 112;
                        if (i6 >= 31) {
                            i7 = 0;
                            i6 = 49;
                        } else if (i6 > 0) {
                            int i22 = i21 >> 13;
                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                i8 = (((i6 << 10) | i22) + 1) | (i20 << 15);
                                short s3 = (short) i8;
                                fB2 = h91Var.b(2);
                                fA2 = h91Var.a(2);
                                if (f4 >= fB2) {
                                    fB2 = f4;
                                }
                                if (fB2 <= fA2) {
                                    fA2 = fB2;
                                }
                                int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA2);
                                int i23 = iFloatToRawIntBits3 >>> 31;
                                i9 = (iFloatToRawIntBits3 >>> 23) & 255;
                                int i24 = 8388607 & iFloatToRawIntBits3;
                                if (i9 == 255) {
                                    i10 = i24 != 0 ? 512 : 0;
                                    i = 31;
                                } else {
                                    int i25 = i9 - 112;
                                    if (i25 >= 31) {
                                        i10 = 0;
                                        i = 49;
                                    } else if (i25 > 0) {
                                        int i26 = i24 >> 13;
                                        if ((iFloatToRawIntBits3 & 4096) != 0) {
                                            i11 = (((i25 << 10) | i26) + 1) | (i23 << 15);
                                            return (i15 & 63) | ((s2 & 65535) << 48) | ((s3 & 65535) << 32) | ((65535 & ((short) i11)) << 16) | ((((int) ((((f5 >= 0.0f ? f5 : 0.0f) <= 1.0f ? r6 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6);
                                        }
                                        i10 = i26;
                                        i = i25;
                                    } else if (i25 >= -10) {
                                        int i27 = (i24 | 8388608) >> (1 - i25);
                                        if ((i27 & 4096) != 0) {
                                            i27 += 8192;
                                        }
                                        i10 = i27 >> 13;
                                    } else {
                                        i10 = 0;
                                    }
                                }
                                i11 = i10 | (i23 << 15) | (i << 10);
                                if (f5 >= 0.0f) {
                                }
                                return (i15 & 63) | ((s2 & 65535) << 48) | ((s3 & 65535) << 32) | ((65535 & ((short) i11)) << 16) | ((((int) ((((f5 >= 0.0f ? f5 : 0.0f) <= 1.0f ? r6 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6);
                            }
                            i7 = i22;
                        } else if (i6 >= -10) {
                            int i28 = (i21 | 8388608) >> (1 - i6);
                            if ((i28 & 4096) != 0) {
                                i28 += 8192;
                            }
                            i7 = i28 >> 13;
                            i6 = 0;
                        } else {
                            i7 = 0;
                            i6 = 0;
                        }
                    }
                    i8 = i7 | (i20 << 15) | (i6 << 10);
                    short s32 = (short) i8;
                    fB2 = h91Var.b(2);
                    fA2 = h91Var.a(2);
                    if (f4 >= fB2) {
                    }
                    if (fB2 <= fA2) {
                    }
                    int iFloatToRawIntBits32 = Float.floatToRawIntBits(fA2);
                    int i232 = iFloatToRawIntBits32 >>> 31;
                    i9 = (iFloatToRawIntBits32 >>> 23) & 255;
                    int i242 = 8388607 & iFloatToRawIntBits32;
                    if (i9 == 255) {
                    }
                    i11 = i10 | (i232 << 15) | (i << 10);
                    if (f5 >= 0.0f) {
                    }
                    return (i15 & 63) | ((s2 & 65535) << 48) | ((s32 & 65535) << 32) | ((65535 & ((short) i11)) << 16) | ((((int) ((((f5 >= 0.0f ? f5 : 0.0f) <= 1.0f ? r6 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6);
                }
                i3 = i19;
            } else if (i2 >= -10) {
                int i29 = (i18 | 8388608) >> (1 - i2);
                if ((i29 & 4096) != 0) {
                    i29 += 8192;
                }
                i3 = i29 >> 13;
                i2 = 0;
            } else {
                i3 = 0;
                i2 = 0;
            }
        }
        i4 = i3 | (i16 << 15) | (i2 << 10);
        short s22 = (short) i4;
        fB = h91Var.b(1);
        fA = h91Var.a(1);
        if (f3 >= fB) {
        }
        if (fB <= fA) {
        }
        int iFloatToRawIntBits22 = Float.floatToRawIntBits(fA);
        int i202 = iFloatToRawIntBits22 >>> 31;
        i5 = (iFloatToRawIntBits22 >>> 23) & 255;
        int i212 = iFloatToRawIntBits22 & 8388607;
        if (i5 != 255) {
        }
        i8 = i7 | (i202 << 15) | (i6 << 10);
        short s322 = (short) i8;
        fB2 = h91Var.b(2);
        fA2 = h91Var.a(2);
        if (f4 >= fB2) {
        }
        if (fB2 <= fA2) {
        }
        int iFloatToRawIntBits322 = Float.floatToRawIntBits(fA2);
        int i2322 = iFloatToRawIntBits322 >>> 31;
        i9 = (iFloatToRawIntBits322 >>> 23) & 255;
        int i2422 = 8388607 & iFloatToRawIntBits322;
        if (i9 == 255) {
        }
        i11 = i10 | (i2322 << 15) | (i << 10);
        if (f5 >= 0.0f) {
        }
        return (i15 & 63) | ((s22 & 65535) << 48) | ((s322 & 65535) << 32) | ((65535 & ((short) i11)) << 16) | ((((int) ((((f5 >= 0.0f ? f5 : 0.0f) <= 1.0f ? r6 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6);
    }

    public static z12[] d0(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, z12[] z12VarArr) throws IOException {
        byte[] bArr3 = yd5.C;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, yd5.D)) {
                qi0.p("Unsupported meta version");
                return null;
            }
            int iU = (int) n72.U(fileInputStream, 2);
            byte[] bArrT = n72.T(fileInputStream, (int) n72.U(fileInputStream, 4), (int) n72.U(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                qi0.p("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrT);
            try {
                z12[] z12VarArrF0 = f0(byteArrayInputStream, bArr2, iU, z12VarArr);
                byteArrayInputStream.close();
                return z12VarArrF0;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(yd5.x, bArr2)) {
            qi0.p("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            qi0.p("Unsupported meta version");
            return null;
        }
        int iU2 = (int) n72.U(fileInputStream, 1);
        byte[] bArrT2 = n72.T(fileInputStream, (int) n72.U(fileInputStream, 4), (int) n72.U(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            qi0.p("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrT2);
        try {
            z12[] z12VarArrE0 = e0(byteArrayInputStream2, iU2, z12VarArr);
            byteArrayInputStream2.close();
            return z12VarArrE0;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static long e(float f2, float f3, float f4, float f5, int i2) {
        if ((i2 & 8) != 0) {
            f5 = 1.0f;
        }
        return d(f2, f3, f4, f5, l91.e);
    }

    public static z12[] e0(ByteArrayInputStream byteArrayInputStream, int i2, z12[] z12VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new z12[0];
        }
        if (i2 != z12VarArr.length) {
            qi0.p("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i2];
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iU = (int) n72.U(byteArrayInputStream, 2);
            iArr[i3] = (int) n72.U(byteArrayInputStream, 2);
            strArr[i3] = new String(n72.S(byteArrayInputStream, iU), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            z12 z12Var = z12VarArr[i4];
            if (!z12Var.b.equals(strArr[i4])) {
                qi0.p("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i5 = iArr[i4];
            z12Var.e = i5;
            z12Var.h = c0(byteArrayInputStream, i5);
        }
        return z12VarArr;
    }

    public static long f(int i2, int i3, int i4) {
        return (((((i2 & 255) << 16) | (-16777216)) | ((i3 & 255) << 8)) | (i4 & 255)) << 32;
    }

    public static z12[] f0(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, z12[] z12VarArr) {
        z12 z12Var;
        if (byteArrayInputStream.available() == 0) {
            return new z12[0];
        }
        if (i2 != z12VarArr.length) {
            qi0.p("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            n72.U(byteArrayInputStream, 2);
            String str = new String(n72.S(byteArrayInputStream, (int) n72.U(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jU = n72.U(byteArrayInputStream, 4);
            int iU = (int) n72.U(byteArrayInputStream, 2);
            if (z12VarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i4 = 0; i4 < z12VarArr.length; i4++) {
                    if (z12VarArr[i4].b.equals(strSubstring)) {
                        z12Var = z12VarArr[i4];
                        break;
                    }
                }
                z12Var = null;
            } else {
                z12Var = null;
            }
            if (z12Var == null) {
                qi0.p("Missing profile key: ".concat(str));
                return null;
            }
            z12Var.d = jU;
            int[] iArrC0 = c0(byteArrayInputStream, iU);
            if (Arrays.equals(bArr, yd5.B)) {
                z12Var.e = iU;
                z12Var.h = iArrC0;
            }
        }
        return z12VarArr;
    }

    public static final void g(final String str, final String str2, final List list, final boolean z2, final long j2, final f13 f13Var, lf1 lf1Var, final int i2) {
        str.getClass();
        str2.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-664686803);
        int i3 = i2 | (b33Var.g(str) ? 4 : 2) | (b33Var.g(str2) ? 32 : 16) | (b33Var.g(list) ? 256 : 128) | (b33Var.h(z2) ? 2048 : 1024) | (b33Var.f(j2) ? 16384 : 8192) | (b33Var.i(f13Var) ? 131072 : 65536);
        if (b33Var.S(i3 & 1, (74899 & i3) != 74898)) {
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = rr5.a(0.0f);
                b33Var.k0(objP);
            }
            final um umVar = (um) objP;
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = rr5.a(0.0f);
                b33Var.k0(objP2);
            }
            final um umVar2 = (um) objP2;
            zq5 zq5VarT = n62.T(f13Var, b33Var);
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = n62.N(Boolean.FALSE);
                b33Var.k0(objP3);
            }
            zq5 zq5Var = (zq5) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == obj) {
                objP4 = mj7.s0(b33Var);
                b33Var.k0(objP4);
            }
            im1 im1Var = (im1) objP4;
            boolean zI = b33Var.i(umVar2) | b33Var.i(umVar);
            Object objP5 = b33Var.P();
            if (zI || objP5 == obj) {
                objP5 = new m0((Object) umVar, (Object) umVar2, (ek1) null, (byte) 19);
                b33Var.k0(objP5);
            }
            mj7.W(b33Var, (v13) objP5, dj9.a);
            boolean zI2 = b33Var.i(im1Var) | b33Var.i(umVar2);
            Object objP6 = b33Var.P();
            if (zI2 || objP6 == obj) {
                objP6 = new do1(im1Var, zq5Var, umVar2, (byte) 0);
                b33Var.k0(objP6);
            }
            final h13 h13Var = (h13) objP6;
            boolean zG = b33Var.g(h13Var) | b33Var.g(zq5VarT);
            Object objP7 = b33Var.P();
            if (zG || objP7 == obj) {
                objP7 = new ub(h13Var, zq5VarT, (byte) 1);
                b33Var.k0(objP7);
            }
            bi1.a((f13) objP7, new h22(false, false, false, false, 4069), rw.Y(-404435772, new v13() { // from class: eo1
                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    eo1 eo1Var = this;
                    bf3 bf3Var = oz.z;
                    ne1 ne1Var = t.M0;
                    ne1 ne1Var2 = t.P0;
                    ne1 ne1Var3 = t.N0;
                    ne1 ne1Var4 = t.O0;
                    lf1 lf1Var2 = (lf1) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    nb0 nb0Var = t.n0;
                    b33 b33Var2 = (b33) lf1Var2;
                    boolean zS = b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2);
                    dj9 dj9Var = dj9.a;
                    if (!zS) {
                        b33Var2.V();
                        return dj9Var;
                    }
                    View view = (View) b33Var2.k(ch.f);
                    boolean zI3 = b33Var2.i(view);
                    Object objP8 = b33Var2.P();
                    Object obj4 = kf1.a;
                    if (zI3 || objP8 == obj4) {
                        objP8 = new go1(view, (byte) 0);
                        b33Var2.k0(objP8);
                    }
                    mj7.R(view, (h13) objP8, b33Var2);
                    boolean z3 = z2;
                    long j3 = z3 ? -9199635401877225472L : 5565389497983565824L;
                    mp2 mp2Var = l68.c;
                    b85 b85VarC = de0.c(nb0Var, false);
                    int iHashCode = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM = b33Var2.m();
                    long j4 = j3;
                    ll5 ll5VarB = bi1.B(b33Var2, mp2Var);
                    ff1.l.getClass();
                    b33Var2.e0();
                    boolean z4 = b33Var2.T;
                    f13 f13Var2 = p74.W0;
                    if (z4) {
                        b33Var2.l(f13Var2);
                    } else {
                        b33Var2.n0();
                    }
                    nb0 nb0Var2 = nb0Var;
                    nl8.B(b33Var2, ne1Var4, b85VarC);
                    nl8.B(b33Var2, ne1Var3, sb6VarM);
                    fo0.t(iHashCode, b33Var2, ne1Var2, b33Var2);
                    nl8.B(b33Var2, ne1Var, ll5VarB);
                    um umVar3 = umVar2;
                    boolean zI4 = b33Var2.i(umVar3);
                    Object objP9 = b33Var2.P();
                    if (zI4 || objP9 == obj4) {
                        objP9 = new cc1(umVar3, (byte) 1);
                        b33Var2.k0(objP9);
                    }
                    ll5 ll5VarC = yd5.C(mp2Var, (h13) objP9);
                    boolean zH = b33Var2.h(z3);
                    Object objP10 = b33Var2.P();
                    if (zH || objP10 == obj4) {
                        objP10 = new x10((byte) 7, z3);
                        b33Var2.k0(objP10);
                    }
                    de0.a(y06.K(ll5VarC, (h13) objP10), b33Var2, 0);
                    fk7 fk7VarB = hk7.b(14.0f);
                    xu9 xu9Var = bi1.k;
                    il5 il5Var = il5.b;
                    ll5 ll5VarJ = l68.j(l68.o(rr5.f0(bi1.O(il5Var, xu9Var), 16.0f), 270.0f), 0.0f, 560.0f, 1);
                    um umVar4 = umVar;
                    boolean zI5 = b33Var2.i(umVar4) | b33Var2.i(umVar3);
                    Object objP11 = b33Var2.P();
                    if (zI5 || objP11 == obj4) {
                        objP11 = new ho1(umVar4, umVar3, (byte) 0);
                        b33Var2.k0(objP11);
                    }
                    ll5 ll5VarH = bi1.h(rr5.B(yd5.C(ll5VarJ, (h13) objP11), fk7VarB), z3 ? -60471855332458496L : -4238677454618624L, bf3Var);
                    Object objP12 = b33Var2.P();
                    if (objP12 == obj4) {
                        objP12 = io1.b;
                        b33Var2.k0(objP12);
                    }
                    ll5 ll5VarB2 = xt8.b(ll5VarH, dj9Var, (PointerInputEventHandler) objP12);
                    String str3 = str;
                    boolean zG2 = b33Var2.g(str3);
                    Object objP13 = b33Var2.P();
                    byte b2 = 29;
                    if (zG2 || objP13 == obj4) {
                        objP13 = new w5(str3, b2);
                        b33Var2.k0(objP13);
                    }
                    ll5 ll5VarB3 = nw7.b(ll5VarB2, false, (h13) objP13);
                    vs vsVar = rw.e;
                    ka1 ka1VarA = ia1.a(vsVar, t.v0, b33Var2, 0);
                    int iHashCode2 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM2 = b33Var2.m();
                    ll5 ll5VarB4 = bi1.B(b33Var2, ll5VarB3);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(f13Var2);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var4, ka1VarA);
                    nl8.B(b33Var2, ne1Var3, sb6VarM2);
                    fo0.t(iHashCode2, b33Var2, ne1Var2, b33Var2);
                    nl8.B(b33Var2, ne1Var, ll5VarB4);
                    il5 il5Var2 = il5Var;
                    ll5 ll5VarI0 = rr5.i0(st3.N(l68.f(il5Var2, 1.0f).c(new e84(1.0f, false)), st3.E(b33Var2), false, 14), 16.0f, 19.0f, 16.0f, 19.0f);
                    ka1 ka1VarA2 = ia1.a(vsVar, t.w0, b33Var2, 48);
                    int iHashCode3 = Long.hashCode(b33Var2.U);
                    sb6 sb6VarM3 = b33Var2.m();
                    ll5 ll5VarB5 = bi1.B(b33Var2, ll5VarI0);
                    b33Var2.e0();
                    if (b33Var2.T) {
                        b33Var2.l(f13Var2);
                    } else {
                        b33Var2.n0();
                    }
                    nl8.B(b33Var2, ne1Var4, ka1VarA2);
                    nl8.B(b33Var2, ne1Var3, sb6VarM3);
                    fo0.t(iHashCode3, b33Var2, ne1Var2, b33Var2);
                    nl8.B(b33Var2, ne1Var, ll5VarB5);
                    b89 b89Var = new b89(0L, hk8.h(17), ax2.k0, null, hk8.g(-0.2d), null, 0, hk8.h(22), null, 16646009);
                    k39 k39Var = new k39(3);
                    long j5 = j2;
                    long j6 = j4;
                    z69.b(str3, null, j5, 0L, null, 0L, k39Var, 0L, 0, false, 0, 0, b89Var, b33Var2, 0, 0, 130042);
                    d6.j(b33Var2, l68.h(il5Var2, 3.0f));
                    z69.b(str2, null, j5, 0L, null, 0L, new k39(3), 0L, 0, false, 0, 0, new b89(0L, hk8.h(13), null, null, 0L, null, 0, hk8.h(18), null, 16646141), b33Var2, 0, 12582912, 130042);
                    b33Var2.q(true);
                    List<co1> listK1 = i81.k1(list, new vv2((byte) 27));
                    b33Var2.b0(-1908788974);
                    for (co1 co1Var : listK1) {
                        de0.a(bi1.h(l68.h(l68.f(il5Var2, 1.0f), 1.0f), j6, bf3Var), b33Var2, 0);
                        Object objP14 = b33Var2.P();
                        if (objP14 == obj4) {
                            objP14 = fo0.h(b33Var2);
                        }
                        aq5 aq5Var = (aq5) objP14;
                        long j7 = j6;
                        il5 il5Var3 = il5Var2;
                        ll5 ll5VarH2 = bi1.h(l68.j(l68.f(il5Var2, 1.0f), 44.0f, 0.0f, 2), ((Boolean) w22.o(aq5Var, b33Var2, 6).getValue()).booleanValue() ? z3 ? 2666130975108366336L : 1657324662872342528L : 0L, bf3Var);
                        zi7 zi7Var = new zi7(0);
                        Object obj5 = h13Var;
                        boolean zG3 = b33Var2.g(obj5) | b33Var2.g(co1Var);
                        Object objP15 = b33Var2.P();
                        if (zG3 || objP15 == obj4) {
                            objP15 = new r4(obj5, co1Var, (byte) 29);
                            b33Var2.k0(objP15);
                        }
                        ll5 ll5VarG0 = rr5.g0(eh9.Y(ll5VarH2, aq5Var, null, false, null, zi7Var, (f13) objP15, 12), 10.0f, 11.0f);
                        nb0 nb0Var3 = nb0Var2;
                        b85 b85VarC2 = de0.c(nb0Var3, false);
                        bf3 bf3Var2 = bf3Var;
                        int iHashCode4 = Long.hashCode(b33Var2.U);
                        sb6 sb6VarM4 = b33Var2.m();
                        ll5 ll5VarB6 = bi1.B(b33Var2, ll5VarG0);
                        ff1.l.getClass();
                        b33Var2.e0();
                        if (b33Var2.T) {
                            b33Var2.l(f13Var2);
                        } else {
                            b33Var2.n0();
                        }
                        nl8.B(b33Var2, ne1Var4, b85VarC2);
                        nl8.B(b33Var2, ne1Var3, sb6VarM4);
                        fo0.t(iHashCode4, b33Var2, ne1Var2, b33Var2);
                        nl8.B(b33Var2, ne1Var, ll5VarB6);
                        z69.b(co1Var.a, null, j5, 0L, null, 0L, new k39(3), 0L, 2, false, 2, 0, new b89(0L, hk8.h(17), co1Var.b ? ax2.k0 : ax2.i0, null, hk8.g(-0.2d), null, 0, hk8.h(22), null, 16646009), b33Var2, 0, 24960, 109562);
                        b33Var2.q(true);
                        eo1Var = this;
                        bf3Var = bf3Var2;
                        nb0Var2 = nb0Var3;
                        il5Var2 = il5Var3;
                        j6 = j7;
                    }
                    u06.w(b33Var2, false, true, true);
                    return dj9Var;
                }
            }, b33Var), b33Var, 432);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(str, str2, list, z2, j2, f13Var, i2) { // from class: fo1
                public final /* synthetic */ String X;
                public final /* synthetic */ String Y;
                public final /* synthetic */ List Z;
                public final /* synthetic */ boolean h0;
                public final /* synthetic */ long i0;
                public final /* synthetic */ f13 j0;

                @Override // defpackage.v13
                public final Object l(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT0 = o42.t0(1);
                    k75.g(this.X, this.Y, this.Z, this.h0, this.i0, this.j0, (lf1) obj2, iT0);
                    return dj9.a;
                }
            };
        }
    }

    public static z12[] g0(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, yd5.y)) {
            qi0.p("Unsupported version");
            return null;
        }
        int iU = (int) n72.U(fileInputStream, 1);
        byte[] bArrT = n72.T(fileInputStream, (int) n72.U(fileInputStream, 4), (int) n72.U(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            qi0.p("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrT);
        try {
            z12[] z12VarArrH0 = h0(byteArrayInputStream, str, iU);
            byteArrayInputStream.close();
            return z12VarArrH0;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static final void h(f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1692706599);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            aj0 aj0Var = y76.D((Context) b33Var.k(ch.b)).e;
            pj8 pj8VarV1 = aj0Var.v1(cz4.z, b33Var, 0);
            k76 k76Var = (k76) b33Var.k(i89.a);
            String strI = un9.i(R.string.look_cancel, b33Var);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new bv4((byte) 10);
                b33Var.k0(objP);
            }
            s22.a(null, null, r55.Y(new d22(strI, false, false, (f13) objP, 126)), f13Var, null, false, rw.Y(-1763006990, new la4((Object) k76Var, (Object) aj0Var, (Object) f13Var, (Object) pj8VarV1, (byte) 20), b33Var), b33Var, 1575990, 48);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var, i2, (byte) 5);
        }
    }

    public static z12[] h0(ByteArrayInputStream byteArrayInputStream, String str, int i2) throws IOException {
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new z12[0];
        }
        z12[] z12VarArr = new z12[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int iU = (int) n72.U(byteArrayInputStream, 2);
            int iU2 = (int) n72.U(byteArrayInputStream, 2);
            z12VarArr[i4] = new z12(str, new String(n72.S(byteArrayInputStream, iU), StandardCharsets.UTF_8), n72.U(byteArrayInputStream, 4), iU2, (int) n72.U(byteArrayInputStream, 4), (int) n72.U(byteArrayInputStream, 4), new int[iU2], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i2) {
            z12 z12Var = z12VarArr[i5];
            int iAvailable = byteArrayInputStream.available();
            int i6 = z12Var.f;
            int i7 = z12Var.g;
            TreeMap treeMap = z12Var.i;
            int i8 = iAvailable - i6;
            int iU3 = i3;
            while (byteArrayInputStream.available() > i8) {
                iU3 += (int) n72.U(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iU3), 1);
                int iU4 = (int) n72.U(byteArrayInputStream, 2);
                while (iU4 > 0) {
                    n72.U(byteArrayInputStream, 2);
                    int iU5 = (int) n72.U(byteArrayInputStream, 1);
                    if (iU5 != 6 && iU5 != 7) {
                        while (iU5 > 0) {
                            n72.U(byteArrayInputStream, 1);
                            int i9 = i3;
                            int i10 = i5;
                            for (int iU6 = (int) n72.U(byteArrayInputStream, 1); iU6 > 0; iU6--) {
                                n72.U(byteArrayInputStream, 2);
                            }
                            iU5--;
                            i3 = i9;
                            i5 = i10;
                        }
                    }
                    iU4--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i11 = i3;
            int i12 = i5;
            if (byteArrayInputStream.available() != i8) {
                qi0.p("Read too much data during profile line parse");
                return null;
            }
            z12Var.h = c0(byteArrayInputStream, z12Var.e);
            BitSet bitSetValueOf = BitSet.valueOf(n72.S(byteArrayInputStream, (((i7 * 2) + 7) & (-8)) / 8));
            for (int i13 = i11; i13 < i7; i13++) {
                int i14 = bitSetValueOf.get(i13) ? 2 : i11;
                if (bitSetValueOf.get(i13 + i7)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | numValueOf.intValue()));
                }
            }
            i5 = i12 + 1;
            i3 = i11;
        }
        return z12VarArr;
    }

    public static final void i(f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1658845748);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) b33Var.k(ch.b);
            aj0 aj0Var = y76.D(context).e;
            pj8 pj8VarV1 = aj0Var.v1(cz4.j, b33Var, 0);
            pj8 pj8VarV12 = aj0Var.v1(cz4.i, b33Var, 0);
            boolean zG = b33Var.g((String) pj8VarV1.getValue());
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (zG || objP == obj) {
                objP = n62.N((String) pj8VarV1.getValue());
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            k76 k76Var = (k76) b33Var.k(i89.a);
            String strI = un9.i(R.string.look_app_icon, b33Var);
            String strI2 = un9.i(R.string.look_cancel, b33Var);
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = new bv4((byte) 8);
                b33Var.k0(objP2);
            }
            d22 d22Var = new d22(strI2, false, false, (f13) objP2, 126);
            String strI3 = un9.i(R.string.look_ok, b33Var);
            boolean zG2 = b33Var.g(zq5Var) | b33Var.g(pj8VarV1) | b33Var.i(aj0Var) | b33Var.i(context) | b33Var.g(pj8VarV12);
            Object objP3 = b33Var.P();
            if (zG2 || objP3 == obj) {
                Object qhVar = new qh((Object) aj0Var, (Object) context, (Object) zq5Var, (Object) pj8VarV1, (Object) pj8VarV12, (byte) 17);
                b33Var.k0(qhVar);
                objP3 = qhVar;
            }
            s22.a(strI, null, r55.Z(d22Var, new d22(strI3, false, false, (f13) objP3, 124)), f13Var, null, false, rw.Y(981598291, new z6(context, zq5Var, k76Var), b33Var), b33Var, 1575984, 48);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var, i2, (byte) 6);
        }
    }

    public static final u55 i0(tt3 tt3Var, h13 h13Var, lf1 lf1Var, int i2) {
        Object obj;
        n62.T(tt3Var, lf1Var);
        Object objT = n62.T(h13Var, lf1Var);
        Object[] objArr = new Object[0];
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        Object obj2 = kf1.a;
        if (objP == obj2) {
            objP = new w6((byte) 2);
            b33Var.k0(objP);
        }
        Object obj3 = (String) f72.T(objArr, (f13) objP, b33Var, 48);
        da daVar = (da) b33Var.k(yu4.a);
        if (daVar == null) {
            b33Var.b0(1213380307);
            Object baseContext = (Context) b33Var.k(ch.b);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof da) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            daVar = (da) baseContext;
        } else {
            b33Var.b0(1213379439);
        }
        b33Var.q(false);
        if (daVar == null) {
            qi0.p("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
            return null;
        }
        Object obj4 = ((td1) daVar).m0;
        Object objP2 = b33Var.P();
        if (objP2 == obj2) {
            objP2 = new v9();
            b33Var.k0(objP2);
        }
        v9 v9Var = (v9) objP2;
        Object objP3 = b33Var.P();
        if (objP3 == obj2) {
            objP3 = new u55(v9Var);
            b33Var.k0(objP3);
        }
        u55 u55Var = (u55) objP3;
        boolean zI = b33Var.i(v9Var) | b33Var.i(obj4) | b33Var.g(obj3) | b33Var.i(tt3Var) | b33Var.g(objT);
        Object objP4 = b33Var.P();
        if (zI || objP4 == obj2) {
            obj = tt3Var;
            objP4 = new aa((Object) v9Var, obj4, obj3, obj, objT, (byte) 0);
            b33Var.k0(objP4);
        } else {
            obj = tt3Var;
        }
        h13 h13Var2 = (h13) objP4;
        boolean zG = b33Var.g(obj4) | b33Var.g(obj3) | b33Var.g(obj);
        Object objP5 = b33Var.P();
        if (zG || objP5 == obj2) {
            objP5 = new i42(h13Var2);
            b33Var.k0(objP5);
        }
        return u55Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0204  */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, zq5] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r11v2, types: [g79, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v43, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v59, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [b33, lf1] */
    /* JADX WARN: Type inference failed for: r9v20, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(final ll5 ll5Var, final cp cpVar, final h13 h13Var, final boolean z2, final Map map, final b89 b89Var, final int i2, final boolean z3, final int i3, final int i4, final zv2 zv2Var, final yu7 yu7Var, final h13 h13Var2, lf1 lf1Var, final int i5, final int i6) {
        g79 g79Var;
        r4 r4Var;
        g79 g79Var2;
        f13 f13Var;
        g76 g76Var;
        q8 q8Var;
        ?? r10;
        boolean z4;
        Object obj;
        Object pv3Var;
        boolean z5;
        boolean z6;
        Object obj2;
        ge2 ge2Var;
        ?? r5 = (b33) lf1Var;
        r5.c0(-2118572703);
        int i7 = (i5 & 6) == 0 ? (r5.g(ll5Var) ? 4 : 2) | i5 : i5;
        if ((i5 & 48) == 0) {
            i7 |= r5.g(cpVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= r5.i(h13Var) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= r5.h(z2) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= r5.i(map) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i7 |= r5.g(b89Var) ? 131072 : 65536;
        }
        if ((i5 & 1572864) == 0) {
            i7 |= r5.e(i2) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) == 0) {
            i7 |= r5.h(z3) ? 8388608 : 4194304;
        }
        if ((i5 & 100663296) == 0) {
            i7 |= r5.e(i3) ? 67108864 : 33554432;
        }
        if ((i5 & 805306368) == 0) {
            i7 |= r5.e(i4) ? 536870912 : 268435456;
        }
        int i8 = (i6 & 6) == 0 ? i6 | (r5.i(zv2Var) ? 4 : 2) : i6;
        if ((i6 & 48) == 0) {
            i8 |= r5.i(yu7Var) ? 32 : 16;
        }
        int i9 = i7;
        if ((i6 & 384) == 0) {
            i8 |= r5.i(null) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i8 |= r5.i(h13Var2) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i8 |= (32768 & i6) == 0 ? r5.g(null) : r5.i(null) ? 16384 : 8192;
        }
        if (r5.S(i9 & 1, ((i9 & 306783379) == 306783378 && (i8 & 9363) == 9362) ? false : true)) {
            boolean zF = ur8.f(cpVar);
            zh0 zh0Var = kf1.a;
            if (zF) {
                r5.b0(145641571);
                boolean z7 = (i9 & 112) == 32;
                ?? P = r5.P();
                g79 g79Var3 = P;
                if (z7 || P == zh0Var) {
                    g79 g79Var4 = new g79(cpVar);
                    r5.k0(g79Var4);
                    g79Var3 = g79Var4;
                }
                r5.q(false);
                g79Var = g79Var3;
            } else {
                r5.b0(145707228);
                r5.q(false);
                g79Var = null;
            }
            if (ur8.f(cpVar)) {
                r5.b0(145905443);
                boolean zG = ((i9 & 112) == 32) | r5.g(g79Var);
                ?? P2 = r5.P();
                r4 r4Var2 = P2;
                if (zG || P2 == zh0Var) {
                    r4 r4Var3 = new r4(g79Var, cpVar, (byte) 14);
                    r5.k0(r4Var3);
                    r4Var2 = r4Var3;
                }
                r4Var = r4Var2;
                r5.q(false);
            } else {
                r5.b0(146002721);
                boolean z8 = (i9 & 112) == 32;
                Object objP = r5.P();
                Object obj3 = objP;
                if (z8 || objP == zh0Var) {
                    x6 x6Var = new x6(cpVar, (byte) 13);
                    r5.k0(x6Var);
                    obj3 = x6Var;
                }
                r4Var = (f13) obj3;
                r5.q(false);
            }
            if (!z2) {
                g79Var2 = g79Var;
                f13Var = r4Var;
                q8Var = null;
                g76Var = new g76(null, null);
            } else if (map != null) {
                g76 g76Var2 = ep.a;
                if (map.isEmpty()) {
                    g79Var2 = g79Var;
                    f13Var = r4Var;
                    g76Var = ep.a;
                } else {
                    int length = cpVar.Y.length();
                    g79Var2 = g79Var;
                    List list = cpVar.X;
                    if (list != null) {
                        ?? arrayList = new ArrayList(list.size());
                        int size = list.size();
                        int i10 = 0;
                        while (i10 < size) {
                            List list2 = list;
                            bp bpVar = (bp) list.get(i10);
                            int i11 = size;
                            Object obj4 = bpVar.a;
                            int i12 = i10;
                            int i13 = bpVar.c;
                            f13 f13Var2 = r4Var;
                            int i14 = bpVar.b;
                            String str = bpVar.d;
                            if ((obj4 instanceof ip8) && "androidx.compose.foundation.text.inlineContent".equals(str) && dp.b(0, length, i14, i13)) {
                                Object obj5 = bpVar.a;
                                obj5.getClass();
                                arrayList.add(new bp(((ip8) obj5).a, i14, i13, str));
                            }
                            i10 = i12 + 1;
                            size = i11;
                            list = list2;
                            r4Var = f13Var2;
                        }
                        f13Var = r4Var;
                        ge2Var = arrayList;
                    } else {
                        f13Var = r4Var;
                        ge2Var = ge2.X;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = ge2Var.size();
                    for (int i15 = 0; i15 < size2; i15++) {
                        if (map.get(((bp) ge2Var.get(i15)).a) != null) {
                            df5.b();
                            return;
                        }
                    }
                    g76Var = new g76(arrayList2, arrayList3);
                }
                q8Var = null;
            }
            List list3 = (List) g76Var.X;
            List list4 = (List) g76Var.Y;
            if (z2) {
                r5.b0(146318828);
                Object objP2 = r5.P();
                Object obj6 = objP2;
                if (objP2 == zh0Var) {
                    e86 e86VarN = n62.N(q8Var);
                    r5.k0(e86VarN);
                    obj6 = e86VarN;
                }
                r5.q(false);
                r10 = (zq5) obj6;
            } else {
                r5.b0(146406588);
                r5.q(false);
                r10 = q8Var;
            }
            if (z2) {
                r5.b0(146499837);
                boolean zG2 = r5.g(r10);
                ?? P3 = r5.P();
                q8 q8Var2 = P3;
                if (zG2 || P3 == zh0Var) {
                    q8 q8Var3 = new q8(r10, (byte) 10);
                    r5.k0(q8Var3);
                    q8Var2 = q8Var3;
                }
                q8Var = q8Var2;
                r5.q(false);
            } else {
                r5.b0(146571260);
                r5.q(false);
            }
            h13 h13Var3 = q8Var;
            int i16 = (i9 >> 3) & 14;
            ?? r11 = g79Var2;
            cb0.a(cpVar, b89Var, zv2Var, list3, z3, r5);
            cp cpVar2 = (cp) f13Var.a();
            boolean zI = r5.i(r11) | ((i9 & 896) == 256);
            Object objP3 = r5.P();
            Object obj7 = objP3;
            if (zI || objP3 == zh0Var) {
                xa0 xa0Var = new xa0(r11, h13Var, (byte) 0);
                r5.k0(xa0Var);
                obj7 = xa0Var;
            }
            ll5 ll5VarU0 = u0(ll5Var, cpVar2, b89Var, (h13) obj7, i2, z3, i3, i4, zv2Var, list3, h13Var3, yu7Var, h13Var2, null);
            if (z2) {
                r5.b0(147956465);
                boolean zI2 = r5.i(r11);
                Object objP4 = r5.P();
                Object obj8 = objP4;
                if (zI2 || objP4 == zh0Var) {
                    ya0 ya0Var = new ya0(r11, (byte) 1);
                    r5.k0(ya0Var);
                    obj8 = ya0Var;
                }
                f13 f13Var3 = (f13) obj8;
                boolean zG3 = r5.g(r10);
                Object objP5 = r5.P();
                if (zG3 || objP5 == zh0Var) {
                    z4 = false;
                    za0 za0Var = new za0(r10, false ? 1 : 0);
                    r5.k0(za0Var);
                    obj = za0Var;
                } else {
                    z4 = false;
                    obj = objP5;
                }
                hk hkVar = new hk(f13Var3, (f13) obj, (byte) 2);
                r5.q(z4);
                pv3Var = hkVar;
            } else {
                r5.b0(147779703);
                boolean zI3 = r5.i(r11);
                Object objP6 = r5.P();
                if (zI3 || objP6 == zh0Var) {
                    z6 = false;
                    ya0 ya0Var2 = new ya0(r11, false ? 1 : 0);
                    r5.k0(ya0Var2);
                    obj2 = ya0Var2;
                } else {
                    z6 = false;
                    obj2 = objP6;
                }
                pv3Var = new pv3((f13) obj2, (byte) 1);
                r5.q(z6);
            }
            int iHashCode = Long.hashCode(r5.U);
            sb6 sb6VarM = r5.m();
            ll5 ll5VarB = bi1.B(r5, ll5VarU0);
            ff1.l.getClass();
            r5.e0();
            if (r5.T) {
                r5.l(p74.W0);
            } else {
                r5.n0();
            }
            nl8.B(r5, t.O0, pv3Var);
            nl8.B(r5, t.N0, sb6VarM);
            nl8.B(r5, t.P0, Integer.valueOf(iHashCode));
            nl8.y(r5);
            nl8.B(r5, t.M0, ll5VarB);
            if (r11 == 0) {
                r5.b0(-433557001);
                z5 = false;
            } else {
                z5 = false;
                r5.b0(-291080374);
                r11.a(0, r5);
            }
            r5.q(z5);
            if (list4 == null) {
                r5.b0(-433506223);
            } else {
                r5.b0(-433506222);
                ep.a(cpVar, list4, r5, i16);
            }
            r5.q(z5);
            r5.q(true);
        } else {
            r5.V();
        }
        zb7 zb7VarU = r5.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: ua0
                @Override // defpackage.v13
                public final Object l(Object obj9, Object obj10) {
                    ((Integer) obj10).getClass();
                    int iT0 = o42.t0(i5 | 1);
                    int iT02 = o42.t0(i6);
                    ll5 ll5Var2 = ll5Var;
                    cp cpVar3 = cpVar;
                    h13 h13Var4 = h13Var;
                    boolean z9 = z2;
                    Map map2 = map;
                    b89 b89Var2 = b89Var;
                    byte b2 = i2;
                    boolean z10 = z3;
                    int i17 = i3;
                    boolean z11 = i4;
                    zv2 zv2Var2 = zv2Var;
                    yu7 yu7Var2 = yu7Var;
                    h13 h13Var5 = h13Var2;
                    k75.j(ll5Var2, cpVar3, h13Var4, z9, map2, b89Var2, b2, z10, i17, z11 ? 1 : 0, zv2Var2, yu7Var2, h13Var5, (lf1) obj9, iT0, iT02);
                    return dj9.a;
                }
            };
        }
    }

    public static final q64 j0(h13 h13Var, lf1 lf1Var, int i2) {
        v63 v63VarS = i52.S(lf1Var);
        if ((i2 & 2) != 0) {
            h13Var = y;
        }
        boolean zG = ((b33) lf1Var).g(v63VarS) | ((b33) lf1Var).g(h13Var);
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        if (zG || objP == kf1.a) {
            objP = new q64(v63VarS, h13Var);
            b33Var.k0(objP);
        }
        return (q64) objP;
    }

    public static final sj8 k(Object obj) {
        if (obj == null) {
            obj = sd0.k;
        }
        return new sj8(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a A[Catch: all -> 0x0069, DONT_GENERATE, TryCatch #2 {all -> 0x0069, blocks: (B:16:0x0049, B:18:0x0057, B:20:0x005d, B:33:0x008d, B:23:0x006b, B:25:0x0079, B:30:0x0084, B:32:0x008a, B:38:0x009a, B:41:0x00a3, B:40:0x00a0, B:28:0x007f), top: B:54:0x0049, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k0(ek1 ek1Var, Object obj) throws p32 {
        t14 t14Var;
        if (!(ek1Var instanceof q32)) {
            ek1Var.u(obj);
            return;
        }
        q32 q32Var = (q32) ek1Var;
        bm1 bm1Var = q32Var.h0;
        fk1 fk1Var = q32Var.i0;
        Throwable thA = ug7.a(obj);
        Object hd1Var = thA == null ? obj : new hd1(thA, false);
        if (p0(bm1Var, fk1Var.z())) {
            q32Var.j0 = hd1Var;
            q32Var.Z = 1;
            o0(bm1Var, fk1Var.z(), q32Var);
            return;
        }
        yi2 yi2VarA = q89.a();
        if (yi2VarA.Z >= 4294967296L) {
            q32Var.j0 = hd1Var;
            q32Var.Z = 1;
            yi2VarA.H0(q32Var);
            return;
        }
        yi2VarA.I0(true);
        try {
            t14Var = (t14) fk1Var.z().k0(u02.t0);
        } finally {
            try {
            } finally {
            }
        }
        if (t14Var == null || t14Var.d()) {
            Object obj2 = q32Var.k0;
            zl1 zl1VarZ = fk1Var.z();
            Object objO0 = r55.o0(zl1VarZ, obj2);
            yi9 yi9VarR0 = objO0 != r55.r ? dt1.r0(fk1Var, zl1VarZ, objO0) : null;
            try {
                fk1Var.u(obj);
            } finally {
                if (yi9VarR0 == null || yi9VarR0.u0()) {
                    r55.g0(zl1VarZ, objO0);
                }
            }
        }
        q32Var.u(x32.i(t14Var.B()));
        while (yi2VarA.K0()) {
        }
    }

    public static final void l(yz7 yz7Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2029930287);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var.g(yz7Var) : b33Var.i(yz7Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(ce1Var) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            ll5 ll5VarJ0 = rr5.j0(st3.N(l68.c, st3.E(b33Var), false, 14), 0.0f, 0.0f, 0.0f, yz7Var.a.h.a() + 16.0f + 0.0f, 7);
            int i4 = (i3 << 6) & 7168;
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var, 0);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarJ0);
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
            ce1Var.d(ma1.b, b33Var, Integer.valueOf(((i4 >> 6) & 112) | 6));
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(yz7Var, ce1Var, i2);
        }
    }

    public static int l0(double d2) {
        if (Double.isNaN(d2)) {
            qi0.n("Cannot round NaN value.");
            return 0;
        }
        if (d2 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d2 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d2);
    }

    public static final void m(f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1019474033);
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            aj0 aj0Var = y76.D((Context) b33Var.k(ch.b)).e;
            pj8 pj8VarV1 = aj0Var.v1(cz4.u, b33Var, 0);
            k76 k76Var = (k76) b33Var.k(i89.a);
            boolean z2 = ((ez4) b33Var.k(i89.c)).a;
            String strI = un9.i(R.string.look_cancel, b33Var);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = new bv4((byte) 9);
                b33Var.k0(objP);
            }
            s22.a(null, null, r55.Y(new d22(strI, false, false, (f13) objP, 126)), f13Var, null, false, rw.Y(-142276342, new s8(k76Var, aj0Var, f13Var, pj8VarV1, z2), b33Var), b33Var, 1575990, 48);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var, i2, (byte) 7);
        }
    }

    public static int m0(float f2) {
        if (!Float.isNaN(f2)) {
            return Math.round(f2);
        }
        qi0.n("Cannot round NaN value.");
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long n(float f2, float f3, float f4, float f5, h91 h91Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        if (h91Var.c()) {
            return ((((((int) ((f5 * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16)) | (((int) ((f3 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f4) + 0.5f))) << 32;
        }
        int iFloatToRawIntBits = Float.floatToRawIntBits(f2);
        int i11 = iFloatToRawIntBits >>> 31;
        int i12 = (iFloatToRawIntBits >>> 23) & 255;
        int i13 = iFloatToRawIntBits & 8388607;
        int i14 = 49;
        int i15 = 0;
        if (i12 == 255) {
            i3 = i13 != 0 ? 512 : 0;
            i2 = 31;
        } else {
            i2 = i12 - 112;
            if (i2 >= 31) {
                i2 = 49;
                i3 = 0;
            } else if (i2 > 0) {
                int i16 = i13 >> 13;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i4 = (((i2 << 10) | i16) + 1) | (i11 << 15);
                    short s2 = (short) i4;
                    int iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                    int i17 = iFloatToRawIntBits2 >>> 31;
                    i5 = (iFloatToRawIntBits2 >>> 23) & 255;
                    int i18 = iFloatToRawIntBits2 & 8388607;
                    if (i5 != 255) {
                        i7 = i18 != 0 ? 512 : 0;
                        i6 = 31;
                    } else {
                        i6 = i5 - 112;
                        if (i6 >= 31) {
                            i6 = 49;
                            i7 = 0;
                        } else if (i6 > 0) {
                            int i19 = i18 >> 13;
                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                i8 = (((i6 << 10) | i19) + 1) | (i17 << 15);
                                short s3 = (short) i8;
                                int iFloatToRawIntBits3 = Float.floatToRawIntBits(f4);
                                int i20 = iFloatToRawIntBits3 >>> 31;
                                i9 = (iFloatToRawIntBits3 >>> 23) & 255;
                                int i21 = 8388607 & iFloatToRawIntBits3;
                                if (i9 != 255) {
                                    int i22 = i9 - 112;
                                    if (i22 < 31) {
                                        if (i22 > 0) {
                                            i15 = i21 >> 13;
                                            if ((iFloatToRawIntBits3 & 4096) != 0) {
                                                i10 = (((i22 << 10) | i15) + 1) | (i20 << 15);
                                            } else {
                                                i14 = i22;
                                            }
                                        } else if (i22 >= -10) {
                                            int i23 = (i21 | 8388608) >> (1 - i22);
                                            if ((i23 & 4096) != 0) {
                                                i23 += 8192;
                                            }
                                            i14 = 0;
                                            i15 = i23 >> 13;
                                        } else {
                                            i14 = 0;
                                        }
                                    }
                                    return ((((short) i10) & 65535) << 16) | ((s2 & 65535) << 48) | ((s3 & 65535) << 32) | ((((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (h91Var.c & 63);
                                }
                                i15 = i21 == 0 ? 0 : 512;
                                i14 = 31;
                                i10 = (i20 << 15) | (i14 << 10) | i15;
                                return ((((short) i10) & 65535) << 16) | ((s2 & 65535) << 48) | ((s3 & 65535) << 32) | ((((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (h91Var.c & 63);
                            }
                            i7 = i19;
                        } else if (i6 >= -10) {
                            int i24 = (i18 | 8388608) >> (1 - i6);
                            if ((i24 & 4096) != 0) {
                                i24 += 8192;
                            }
                            i7 = i24 >> 13;
                            i6 = 0;
                        } else {
                            i7 = 0;
                            i6 = 0;
                        }
                    }
                    i8 = i7 | (i17 << 15) | (i6 << 10);
                    short s32 = (short) i8;
                    int iFloatToRawIntBits32 = Float.floatToRawIntBits(f4);
                    int i202 = iFloatToRawIntBits32 >>> 31;
                    i9 = (iFloatToRawIntBits32 >>> 23) & 255;
                    int i212 = 8388607 & iFloatToRawIntBits32;
                    if (i9 != 255) {
                    }
                    i10 = (i202 << 15) | (i14 << 10) | i15;
                    return ((((short) i10) & 65535) << 16) | ((s2 & 65535) << 48) | ((s32 & 65535) << 32) | ((((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (h91Var.c & 63);
                }
                i3 = i16;
            } else if (i2 >= -10) {
                int i25 = (i13 | 8388608) >> (1 - i2);
                if ((i25 & 4096) != 0) {
                    i25 += 8192;
                }
                i3 = i25 >> 13;
                i2 = 0;
            } else {
                i3 = 0;
                i2 = 0;
            }
        }
        i4 = i3 | (i11 << 15) | (i2 << 10);
        short s22 = (short) i4;
        int iFloatToRawIntBits22 = Float.floatToRawIntBits(f3);
        int i172 = iFloatToRawIntBits22 >>> 31;
        i5 = (iFloatToRawIntBits22 >>> 23) & 255;
        int i182 = iFloatToRawIntBits22 & 8388607;
        if (i5 != 255) {
        }
        i8 = i7 | (i172 << 15) | (i6 << 10);
        short s322 = (short) i8;
        int iFloatToRawIntBits322 = Float.floatToRawIntBits(f4);
        int i2022 = iFloatToRawIntBits322 >>> 31;
        i9 = (iFloatToRawIntBits322 >>> 23) & 255;
        int i2122 = 8388607 & iFloatToRawIntBits322;
        if (i9 != 255) {
        }
        i10 = (i2022 << 15) | (i14 << 10) | i15;
        return ((((short) i10) & 65535) << 16) | ((s22 & 65535) << 48) | ((s322 & 65535) << 32) | ((((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (h91Var.c & 63);
    }

    public static long n0(double d2) {
        if (!Double.isNaN(d2)) {
            return Math.round(d2);
        }
        qi0.n("Cannot round NaN value.");
        return 0L;
    }

    public static void o(int i2, int i3) throws k43 {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        int i4 = iArr[0];
        w02.K("Create a OpenGL context first or run the GL methods on an OpenGL thread.", i4 > 0);
        if (i2 < 0 || i3 < 0) {
            throw new k43("width or height is less than 0");
        }
        if (i2 > i4 || i3 > i4) {
            throw new k43(u06.k(i4, "width or height is greater than GL_MAX_TEXTURE_SIZE "));
        }
    }

    public static final void o0(bm1 bm1Var, zl1 zl1Var, Runnable runnable) throws p32 {
        try {
            bm1Var.C0(zl1Var, runnable);
        } catch (Throwable th) {
            throw new p32(th, bm1Var, zl1Var);
        }
    }

    public static void p(int i2, int i3, int i4) {
        GLES20.glBindTexture(i2, i3);
        r();
        GLES20.glTexParameteri(i2, 10240, i4);
        r();
        GLES20.glTexParameteri(i2, 10241, i4);
        r();
        GLES20.glTexParameteri(i2, 10242, 33071);
        r();
        GLES20.glTexParameteri(i2, 10243, 33071);
        r();
    }

    public static final boolean p0(bm1 bm1Var, zl1 zl1Var) throws p32 {
        try {
            return bm1Var.E0(zl1Var);
        } catch (Throwable th) {
            throw new p32(th, bm1Var, zl1Var);
        }
    }

    public static void q(String str) throws k43 {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new k43(str + ", error code: 0x" + Integer.toHexString(iEglGetError), fm3.n(Integer.valueOf(iEglGetError)));
    }

    public static final ll5 q0(ll5 ll5Var, boolean z2, aq5 aq5Var, ep3 ep3Var, boolean z3, zi7 zi7Var, f13 f13Var) {
        ll5 ll5VarC;
        if (ep3Var != null) {
            ll5VarC = new yt7(z2, aq5Var, ep3Var, z3, zi7Var, f13Var);
        } else if (ep3Var == null) {
            ll5VarC = new yt7(z2, aq5Var, null, z3, zi7Var, f13Var);
        } else {
            il5 il5Var = il5.b;
            ll5VarC = aq5Var != null ? bp3.a(il5Var, aq5Var, ep3Var).c(new yt7(z2, aq5Var, null, z3, zi7Var, f13Var)) : bi1.n(il5Var, new au7(ep3Var, z2, z3, zi7Var, f13Var, (byte) 0));
        }
        return ll5Var.c(ll5VarC);
    }

    public static void r() {
        StringBuilder sb = new StringBuilder();
        dt1.J(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z2) {
                sb.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb.append("glError: ");
            sb.append(strGluErrorString);
            Integer numValueOf = Integer.valueOf(iGlGetError);
            int i3 = i2 + 1;
            int iB = yl3.b(objArrCopyOf.length, i3);
            if (iB > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iB);
            }
            objArrCopyOf[i2] = numValueOf;
            z2 = true;
            i2 = i3;
        }
        if (z2) {
            throw new k43(sb.toString(), fm3.i(i2, objArrCopyOf));
        }
    }

    public static void r0(int i2, Bitmap bitmap) throws k43 {
        o(bitmap.getWidth(), bitmap.getHeight());
        p(3553, i2, 9729);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        r();
    }

    public static void s(String str, boolean z2) throws k43 {
        if (!z2) {
            throw new k43(str);
        }
    }

    public static void s0(ny5 ny5Var) {
        c17 c17Var = (c17) ny5Var.e;
        u48[] u48VarArr = (u48[]) ny5Var.d;
        for (int i2 = 0; i2 < 2; i2++) {
            u48VarArr[i2].a();
        }
        Arrays.fill(c17Var.a, 0, 2, (short) 0);
        Arrays.fill(c17Var.b, 0, 2, (short) 0);
        Arrays.fill(c17Var.c, 0, 2, (short) 0);
        ny5Var.a = false;
        ny5Var.b = 0;
        ny5Var.c = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            u48VarArr[i3].c();
        }
        Arrays.fill(c17Var.a, 0, 2, (short) 0);
        Arrays.fill(c17Var.b, 0, 2, (short) 0);
        Arrays.fill(c17Var.c, 0, 2, (short) 0);
        ny5Var.c = 0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static String t(String str) {
        int iHashCode = str.hashCode();
        switch (iHashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "kotlin.Double.Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "kotlin.Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "kotlin.Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "kotlin.Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "kotlin.Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "kotlin.collections.Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "kotlin.collections.Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "kotlin.Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "kotlin.Byte.Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "kotlin.CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "kotlin.collections.Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "kotlin.Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "kotlin.Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "kotlin.Char.Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "kotlin.Long.Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "kotlin.collections.Map.Entry";
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return "kotlin.Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "kotlin.Char";
                }
                return null;
            case 3327612:
                if (str.equals("long")) {
                    return "kotlin.Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "kotlin.collections.List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "kotlin.Short.Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "kotlin.Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "kotlin.Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "kotlin.Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "kotlin.Enum.Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "kotlin.Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "kotlin.Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "kotlin.Float.Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "kotlin.collections.Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "kotlin.collections.ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "kotlin.String.Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "kotlin.Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "kotlin.Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "kotlin.Any";
                }
                return null;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "kotlin.String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "kotlin.collections.Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "kotlin.Boolean.Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "kotlin.Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "kotlin.Int.Companion";
                }
                return null;
            default:
                switch (iHashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (iHashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (iHashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static String t0(String str) {
        int iHashCode = str.hashCode();
        switch (iHashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "Entry";
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return "Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "Char";
                }
                return null;
            case 3327612:
                if (str.equals("long")) {
                    return "Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "Any";
                }
                return null;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "Companion";
                }
                return null;
            default:
                switch (iHashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (iHashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (iHashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static final ll5 u0(ll5 ll5Var, cp cpVar, b89 b89Var, h13 h13Var, int i2, boolean z2, int i3, int i4, zv2 zv2Var, List list, h13 h13Var2, yu7 yu7Var, h13 h13Var3, c30 c30Var) {
        if (yu7Var == null) {
            return ll5Var.c(il5.b).c(new n39(cpVar, b89Var, zv2Var, h13Var, i2, z2, i3, i4, list, h13Var2, c30Var, h13Var3));
        }
        return ll5Var.c(yu7Var.g).c(new cu7(cpVar, b89Var, zv2Var, h13Var, i2, z2, i3, i4, list, h13Var2, yu7Var, c30Var));
    }

    public static void v() {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClearDepthf(1.0f);
        GLES20.glClear(16640);
        r();
    }

    public static final int v0(long j2) {
        return (int) (p81.b(j2, l91.e) >>> 32);
    }

    public static float[] w() {
        float[] fArr = new float[16];
        android.opengl.Matrix.setIdentityM(fArr, 0);
        return fArr;
    }

    public static final ll5 w0(ll5 ll5Var, boolean z2, aq5 aq5Var, ep3 ep3Var, boolean z3, zi7 zi7Var, h13 h13Var) {
        ll5 ll5VarC;
        if (ep3Var != null) {
            ll5VarC = new rb9(z2, aq5Var, ep3Var, z3, zi7Var, h13Var);
        } else if (ep3Var == null) {
            ll5VarC = new rb9(z2, aq5Var, null, z3, zi7Var, h13Var);
        } else {
            il5 il5Var = il5.b;
            ll5VarC = aq5Var != null ? bp3.a(il5Var, aq5Var, ep3Var).c(new rb9(z2, aq5Var, null, z3, zi7Var, h13Var)) : bi1.n(il5Var, new au7(ep3Var, z2, z3, zi7Var, h13Var, (byte) 1));
        }
        return ll5Var.c(ll5VarC);
    }

    public static byte[] x(z12[] z12VarArr, byte[] bArr) throws IOException {
        int i2 = 0;
        int length = 0;
        for (z12 z12Var : z12VarArr) {
            length += ((((z12Var.g * 2) + 7) & (-8)) / 8) + (z12Var.e * 2) + M(z12Var.a, z12Var.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + z12Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, yd5.z)) {
            int length2 = z12VarArr.length;
            while (i2 < length2) {
                z12 z12Var2 = z12VarArr[i2];
                A0(byteArrayOutputStream, z12Var2, M(z12Var2.a, z12Var2.b, bArr));
                z0(byteArrayOutputStream, z12Var2);
                i2++;
            }
        } else {
            for (z12 z12Var3 : z12VarArr) {
                A0(byteArrayOutputStream, z12Var3, M(z12Var3.a, z12Var3.b, bArr));
            }
            int length3 = z12VarArr.length;
            while (i2 < length3) {
                z0(byteArrayOutputStream, z12VarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    /* JADX WARN: Finally extract failed */
    public static boolean x0(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, z12[] z12VarArr) throws IOException {
        int i2;
        int i3;
        int length;
        byte[] bArr2 = yd5.B;
        byte[] bArr3 = yd5.A;
        byte[] bArr4 = yd5.x;
        int i4 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = yd5.y;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrX = x(z12VarArr, bArr5);
                n72.g0(byteArrayOutputStream, z12VarArr.length, 1);
                n72.g0(byteArrayOutputStream, bArrX.length, 4);
                byte[] bArrQ = n72.q(bArrX);
                n72.g0(byteArrayOutputStream, bArrQ.length, 4);
                byteArrayOutputStream.write(bArrQ);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                n72.g0(byteArrayOutputStream, z12VarArr.length, 1);
                for (z12 z12Var : z12VarArr) {
                    int size = z12Var.i.size() * 4;
                    String strM = M(z12Var.a, z12Var.b, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    n72.h0(byteArrayOutputStream, strM.getBytes(charset).length);
                    n72.h0(byteArrayOutputStream, z12Var.h.length);
                    n72.g0(byteArrayOutputStream, size, 4);
                    n72.g0(byteArrayOutputStream, z12Var.c, 4);
                    byteArrayOutputStream.write(strM.getBytes(charset));
                    Iterator it = z12Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        n72.h0(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        n72.h0(byteArrayOutputStream, 0);
                    }
                    for (int i5 : z12Var.h) {
                        n72.h0(byteArrayOutputStream, i5);
                    }
                }
                return true;
            }
            byte[] bArr6 = yd5.z;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrX2 = x(z12VarArr, bArr6);
                n72.g0(byteArrayOutputStream, z12VarArr.length, 1);
                n72.g0(byteArrayOutputStream, bArrX2.length, 4);
                byte[] bArrQ2 = n72.q(bArrX2);
                n72.g0(byteArrayOutputStream, bArrQ2.length, 4);
                byteArrayOutputStream.write(bArrQ2);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            n72.h0(byteArrayOutputStream, z12VarArr.length);
            for (z12 z12Var2 : z12VarArr) {
                String str = z12Var2.a;
                TreeMap treeMap = z12Var2.i;
                String strM2 = M(str, z12Var2.b, bArr2);
                Charset charset2 = StandardCharsets.UTF_8;
                n72.h0(byteArrayOutputStream, strM2.getBytes(charset2).length);
                n72.h0(byteArrayOutputStream, treeMap.size());
                n72.h0(byteArrayOutputStream, z12Var2.h.length);
                n72.g0(byteArrayOutputStream, z12Var2.c, 4);
                byteArrayOutputStream.write(strM2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    n72.h0(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i6 : z12Var2.h) {
                    n72.h0(byteArrayOutputStream, i6);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            n72.h0(byteArrayOutputStream2, z12VarArr.length);
            int i7 = 2;
            int i8 = 2;
            for (z12 z12Var3 : z12VarArr) {
                n72.g0(byteArrayOutputStream2, z12Var3.c, 4);
                n72.g0(byteArrayOutputStream2, z12Var3.d, 4);
                n72.g0(byteArrayOutputStream2, z12Var3.g, 4);
                String strM3 = M(z12Var3.a, z12Var3.b, bArr4);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strM3.getBytes(charset3).length;
                n72.h0(byteArrayOutputStream2, length2);
                i8 = i8 + 14 + length2;
                byteArrayOutputStream2.write(strM3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i8 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray.length);
            }
            u1a u1aVar = new u1a(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList.add(u1aVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i9 = 0;
            int i10 = 0;
            while (i9 < z12VarArr.length) {
                try {
                    z12 z12Var4 = z12VarArr[i9];
                    n72.h0(byteArrayOutputStream3, i9);
                    n72.h0(byteArrayOutputStream3, z12Var4.e);
                    i10 = i10 + 4 + (z12Var4.e * i7);
                    int[] iArr = z12Var4.h;
                    int length3 = iArr.length;
                    int i11 = i4;
                    while (i4 < length3) {
                        int i12 = iArr[i4];
                        n72.h0(byteArrayOutputStream3, i12 - i11);
                        i4++;
                        i7 = i7;
                        i11 = i12;
                    }
                    i9++;
                    i4 = 0;
                } catch (Throwable th) {
                }
            }
            int i13 = i7;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i10 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray2.length);
            }
            u1a u1aVar2 = new u1a(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList.add(u1aVar2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i14 = 0;
            for (int i15 = 0; i15 < z12VarArr.length; i15++) {
                try {
                    z12 z12Var5 = z12VarArr[i15];
                    Iterator it3 = z12Var5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        B0(byteArrayOutputStream4, iIntValue, z12Var5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            C0(byteArrayOutputStream4, z12Var5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            n72.h0(byteArrayOutputStream3, i15);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i16 = i14 + 6;
                            n72.g0(byteArrayOutputStream3, length4, 4);
                            n72.h0(byteArrayOutputStream3, iIntValue);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i14 = i16 + length4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i14 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i14 + ", does not match actual size " + byteArray5.length);
            }
            u1a u1aVar3 = new u1a(4, true, byteArray5);
            byteArrayOutputStream3.close();
            arrayList.add(u1aVar3);
            long size2 = 12 + (arrayList.size() * 16);
            n72.g0(byteArrayOutputStream, arrayList.size(), 4);
            int i17 = 0;
            while (i17 < arrayList.size()) {
                u1a u1aVar4 = (u1a) arrayList.get(i17);
                int i18 = u1aVar4.a;
                byte[] bArr7 = u1aVar4.b;
                if (i18 != 1) {
                    i2 = i13;
                    if (i18 == i2) {
                        i3 = 1;
                    } else if (i18 == 3) {
                        i3 = i2;
                    } else if (i18 == 4) {
                        i3 = 3;
                    } else {
                        if (i18 != 5) {
                            throw null;
                        }
                        i3 = 4;
                    }
                } else {
                    i2 = i13;
                    i3 = 0;
                }
                n72.g0(byteArrayOutputStream, i3, 4);
                n72.g0(byteArrayOutputStream, size2, 4);
                if (u1aVar4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrQ3 = n72.q(bArr7);
                    arrayList2.add(bArrQ3);
                    n72.g0(byteArrayOutputStream, bArrQ3.length, 4);
                    n72.g0(byteArrayOutputStream, length5, 4);
                    length = bArrQ3.length;
                } else {
                    arrayList2.add(bArr7);
                    n72.g0(byteArrayOutputStream, bArr7.length, 4);
                    n72.g0(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i17++;
                i13 = i2;
            }
            for (int i19 = 0; i19 < arrayList2.size(); i19++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i19));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public static EGLContext y(EGLContext eGLContext, EGLDisplay eGLDisplay, int i2, int[] iArr) throws k43 {
        boolean z2 = true;
        w02.A(Arrays.equals(iArr, t) || Arrays.equals(iArr, u));
        if (i2 != 2 && i2 != 3) {
            z2 = false;
        }
        w02.A(z2);
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, T(eGLDisplay, iArr), eGLContext, new int[]{12440, i2, 12344}, 0);
        if (eGLContextEglCreateContext == null || eGLContextEglCreateContext.equals(EGL14.EGL_NO_CONTEXT)) {
            EGL14.eglTerminate(eGLDisplay);
            throw new k43(u06.k(i2, "eglCreateContext() failed to create a valid context. The device may not support EGL version "));
        }
        q("Error in createEglContext");
        return eGLContextEglCreateContext;
    }

    public static final ll5 y0(il5 il5Var, tb9 tb9Var, xi7 xi7Var, boolean z2, zi7 zi7Var, f13 f13Var) {
        if (xi7Var != null) {
            return new rf9(tb9Var, null, xi7Var, z2, zi7Var, f13Var);
        }
        if (xi7Var == null) {
            return new rf9(tb9Var, null, null, z2, zi7Var, f13Var);
        }
        return bi1.n(il5.b, new r21(xi7Var, tb9Var, z2, zi7Var, f13Var));
    }

    public static int z(int i2) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        r();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        r();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
        r();
        return iArr[0];
    }

    public static void z0(ByteArrayOutputStream byteArrayOutputStream, z12 z12Var) throws IOException {
        C0(byteArrayOutputStream, z12Var);
        int i2 = z12Var.g;
        int[] iArr = z12Var.h;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            n72.h0(byteArrayOutputStream, i5 - i4);
            i3++;
            i4 = i5;
        }
        byte[] bArr = new byte[(((i2 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : z12Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i6 = iIntValue / 8;
                bArr[i6] = (byte) (bArr[i6] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i7 = iIntValue + i2;
                int i8 = i7 / 8;
                bArr[i8] = (byte) ((1 << (i7 % 8)) | bArr[i8]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public abstract List u(String str, List list);
}
