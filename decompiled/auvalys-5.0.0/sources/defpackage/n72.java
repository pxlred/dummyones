package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Size;
import android.view.TextureView;
import android.view.View;
import android.view.Window;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class n72 {
    public static hl3 a;
    public static hl3 b;
    public static hl3 c;
    public static hl3 d;
    public static hl3 e;
    public static boolean f;

    public static final Integer A(fc5 fc5Var) {
        fc5Var.getClass();
        Bundle bundle = fc5Var.d.J;
        if (bundle != null) {
            Integer numValueOf = Integer.valueOf(bundle.getInt("duration_sec"));
            if (numValueOf.intValue() > 0) {
                return numValueOf;
            }
        }
        return null;
    }

    public static final hl3 B() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Layers", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.6f, 18.06f);
        w86VarD.e(-0.36f, 0.28f, -0.87f, 0.28f, -1.23f, 0.0f);
        w86VarD.i(-6.15f, -4.78f);
        w86VarD.e(-0.36f, -0.28f, -0.86f, -0.28f, -1.22f, 0.0f);
        w86VarD.e(-0.51f, 0.4f, -0.51f, 1.17f, 0.0f, 1.57f);
        w86VarD.i(6.76f, 5.26f);
        w86VarD.e(0.72f, 0.56f, 1.73f, 0.56f, 2.46f, 0.0f);
        w86VarD.i(6.76f, -5.26f);
        w86VarD.e(0.51f, -0.4f, 0.51f, -1.17f, 0.0f, -1.57f);
        w86VarD.i(-0.01f, -0.01f);
        w86VarD.e(-0.36f, -0.28f, -0.86f, -0.28f, -1.22f, 0.0f);
        w86VarD.i(-6.15f, 4.79f);
        w86VarD.c();
        w86VarD.j(13.23f, 15.04f);
        w86VarD.i(6.76f, -5.26f);
        w86VarD.e(0.51f, -0.4f, 0.51f, -1.18f, 0.0f, -1.58f);
        w86VarD.i(-6.76f, -5.26f);
        w86VarD.e(-0.72f, -0.56f, -1.73f, -0.56f, -2.46f, 0.0f);
        w86VarD.h(4.01f, 8.21f);
        w86VarD.e(-0.51f, 0.4f, -0.51f, 1.18f, 0.0f, 1.58f);
        w86VarD.i(6.76f, 5.26f);
        w86VarD.e(0.72f, 0.56f, 1.74f, 0.56f, 2.46f, -0.01f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 C() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 8.0f);
        w86VarD.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.l(-0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.l(-2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.l(0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.c();
        w86VarD.j(12.0f, 10.0f);
        w86VarD.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.l(0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.l(2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.l(-0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.c();
        w86VarD.j(12.0f, 16.0f);
        w86VarD.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarD.l(0.9f, 2.0f, 2.0f, 2.0f);
        w86VarD.l(2.0f, -0.9f, 2.0f, -2.0f);
        w86VarD.l(-0.9f, -2.0f, -2.0f, -2.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 D() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("AutoMirrored.Rounded.PlaylistPlay", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(5.0f, 10.0f);
        w86Var.g(10.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86Var.l(-0.45f, 1.0f, -1.0f, 1.0f);
        w86Var.h(5.0f, 12.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86Var.l(0.45f, -1.0f, 1.0f, -1.0f);
        um2.x(w86Var, 5.0f, 6.0f, 10.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86Var.l(-0.45f, 1.0f, -1.0f, 1.0f);
        w86Var.h(5.0f, 8.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86Var.l(0.45f, -1.0f, 1.0f, -1.0f);
        um2.x(w86Var, 5.0f, 14.0f, 6.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        w86Var.l(-0.45f, 1.0f, -1.0f, 1.0f);
        w86Var.h(5.0f, 16.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86Var.l(0.45f, -1.0f, 1.0f, -1.0f);
        w86Var.c();
        w86Var.j(14.0f, 14.88f);
        w86Var.n(4.23f);
        w86Var.e(0.0f, 0.39f, 0.42f, 0.63f, 0.76f, 0.43f);
        w86Var.i(3.53f, -2.12f);
        w86Var.e(0.32f, -0.19f, 0.32f, -0.66f, 0.0f, -0.86f);
        w86Var.i(-3.53f, -2.12f);
        w86Var.e(-0.34f, -0.19f, -0.76f, 0.05f, -0.76f, 0.44f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 E() {
        hl3 hl3Var = d;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Repeat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(7.0f, 7.0f);
        w86Var.g(10.0f);
        w86Var.n(1.79f);
        w86Var.e(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
        w86Var.i(2.79f, -2.79f);
        w86Var.e(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        w86Var.i(-2.79f, -2.79f);
        w86Var.e(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
        w86Var.h(17.0f, 5.0f);
        w86Var.h(6.0f, 5.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(4.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.h(7.0f, 7.0f);
        w86Var.c();
        w86Var.j(17.0f, 17.0f);
        w86Var.h(7.0f, 17.0f);
        w86Var.n(-1.79f);
        w86Var.e(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        w86Var.i(-2.79f, 2.79f);
        w86Var.e(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        w86Var.i(2.79f, 2.79f);
        w86Var.e(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.36f);
        w86Var.h(7.0f, 19.0f);
        w86Var.g(11.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.n(-4.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(3.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        d = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 F() {
        hl3 hl3Var = e;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.RssFeed", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new d96(6.18f, 17.82f));
        arrayList.add(new l96(-2.18f, 0.0f));
        arrayList.add(new h96(2.18f, 2.18f, 0.0f, true, true, 4.36f, 0.0f));
        arrayList.add(new h96(2.18f, 2.18f, 0.0f, true, true, -4.36f, 0.0f));
        gl3.c(gl3Var, arrayList, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        nb8 nb8Var2 = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(5.59f, 10.23f);
        w86VarD.e(-0.84f, -0.14f, -1.59f, 0.55f, -1.59f, 1.4f);
        w86VarD.e(0.0f, 0.71f, 0.53f, 1.28f, 1.23f, 1.4f);
        w86VarD.e(2.92f, 0.51f, 5.22f, 2.82f, 5.74f, 5.74f);
        w86VarD.e(0.12f, 0.7f, 0.69f, 1.23f, 1.4f, 1.23f);
        w86VarD.e(0.85f, 0.0f, 1.54f, -0.75f, 1.41f, -1.59f);
        w86VarD.e(-0.68f, -4.2f, -3.99f, -7.51f, -8.19f, -8.18f);
        w86VarD.c();
        w86VarD.j(5.56f, 4.52f);
        w86VarD.d(4.73f, 4.43f, 4.0f, 5.1f, 4.0f, 5.93f);
        w86VarD.e(0.0f, 0.73f, 0.55f, 1.33f, 1.27f, 1.4f);
        w86VarD.e(6.01f, 0.6f, 10.79f, 5.38f, 11.39f, 11.39f);
        w86VarD.e(0.07f, 0.73f, 0.67f, 1.28f, 1.4f, 1.28f);
        w86VarD.e(0.84f, 0.0f, 1.5f, -0.73f, 1.42f, -1.56f);
        w86VarD.e(-0.73f, -7.34f, -6.57f, -13.19f, -13.92f, -13.92f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var2, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        e = hl3VarD;
        return hl3VarD;
    }

    public static final boolean G(fc5 fc5Var) {
        fc5Var.getClass();
        Bundle bundle = fc5Var.d.J;
        return bundle != null && bundle.getBoolean("episode");
    }

    public static final boolean H(fc5 fc5Var) {
        fc5Var.getClass();
        String str = fc5Var.a;
        str.getClass();
        return zp8.N(str, "local:", false);
    }

    public static final boolean I(xb8 xb8Var) {
        xb8Var.getClass();
        String str = xb8Var.a;
        return str != null && zp8.N(str, "local:", false);
    }

    public static final boolean J(fc5 fc5Var) {
        fc5Var.getClass();
        Bundle bundle = fc5Var.d.J;
        return bundle != null && bundle.getBoolean("is_video");
    }

    public static int K(int i, int i2, int i3) {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        ju1.q(u06.j(i3, i, "PROTOCOL_ERROR padding ", " > remaining length "));
        return 0;
    }

    public static final String L(h34 h34Var) {
        h34Var.getClass();
        String strY = ym8.y(ym8.f(h34Var, "header", "musicHeaderRenderer", "title"));
        if (strY != null || (strY = ym8.y(ym8.f(h34Var, "header", "musicImmersiveHeaderRenderer", "title"))) != null || (strY = ym8.y(ym8.f(h34Var, "header", "musicVisualHeaderRenderer", "title"))) != null) {
            return strY;
        }
        String strY2 = ym8.y(ym8.f(h34Var, "header", "musicDetailHeaderRenderer", "title"));
        return (strY2 == null && (strY2 = ym8.y(ym8.f(h34Var, "contents", "twoColumnBrowseResultsRenderer", "tabs", 0, "tabRenderer", "content", "sectionListRenderer", "contents", 0, "musicResponsiveHeaderRenderer", "title"))) == null) ? ym8.x(ym8.f(h34Var, "microformat", "microformatDataRenderer", "title")) : strY2;
    }

    public static final lf0 M(h34 h34Var) {
        h34Var.getClass();
        h34 h34VarA = c76.a(h34Var);
        String strL = L(h34Var);
        List listR = ym8.r(ym8.f(h34VarA, "contents"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            m38 m38VarF = c76.f((h34) it.next());
            if (m38VarF != null) {
                arrayList.add(m38VarF);
            }
        }
        return new lf0(strL, c76.b(h34VarA), arrayList);
    }

    public static final d14 N(h34 h34Var) {
        h34Var.getClass();
        h34 h34VarA = c76.a(h34Var);
        if (h34VarA == null) {
            h34VarA = ym8.f(h34Var, "contents", "sectionListRenderer");
        }
        List<h34> listR = ym8.r(ym8.f(h34VarA, "contents"));
        ArrayList arrayList = new ArrayList();
        String strB = null;
        for (h34 h34Var2 : listR) {
            h34 h34VarF = ym8.f(h34Var2, "gridRenderer");
            if (h34VarF != null || (h34VarF = ym8.f(h34Var2, "musicShelfRenderer")) != null || (h34VarF = ym8.f(h34Var2, "musicPlaylistShelfRenderer")) != null || (h34VarF = ym8.f(h34Var2, "musicCarouselShelfRenderer")) != null) {
                List listR2 = ym8.r(ym8.f(h34VarF, "items"));
                if (listR2.isEmpty()) {
                    listR2 = ym8.r(ym8.f(h34VarF, "contents"));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = listR2.iterator();
                while (it.hasNext()) {
                    sp5 sp5VarA = c14.a((h34) it.next());
                    if (sp5VarA != null) {
                        arrayList2.add(sp5VarA);
                    }
                }
                n81.v0(arrayList, arrayList2);
                if (strB == null) {
                    strB = c76.b(h34VarF);
                }
            }
        }
        String strL = L(h34Var);
        if (strB == null) {
            strB = c76.b(h34VarA);
        }
        return new d14(strL, strB, arrayList);
    }

    public static final fc5 O(fc5 fc5Var) {
        Uri uri;
        fc5Var.getClass();
        List list = md8.a;
        bc5 bc5Var = fc5Var.b;
        if (md8.a((bc5Var == null || (uri = bc5Var.a) == null) ? null : uri.getScheme())) {
            return fc5Var;
        }
        tb5 tb5VarA = fc5Var.a();
        String str = fc5Var.a;
        str.getClass();
        tb5VarA.b = X(str);
        return tb5VarA.a();
    }

    public static final long P(jp3 jp3Var, q26 q26Var, ip3 ip3Var, boolean z) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j;
        long j2 = jp3Var.g;
        if (q26Var != null) {
            int i = ip3Var.a;
            if (i == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            } else if (i == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
            }
            if (q26Var == q26.Y) {
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
                jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                j = jFloatToRawIntBits2 << 32;
            } else {
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
                jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
                j = jFloatToRawIntBits3 << 32;
            }
            j2 = j | (jFloatToRawIntBits & 4294967295L);
        }
        long jE = dy5.e(Q(jp3Var, q26Var, ip3Var), j2);
        if (z || !jp3Var.j) {
            return jE;
        }
        return 0L;
    }

    public static final long Q(jp3 jp3Var, q26 q26Var, ip3 ip3Var) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j;
        if (q26Var == null) {
            return jp3Var.c;
        }
        int i = ip3Var.a;
        if (i == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (jp3Var.c >> 32));
        } else {
            if (i != 2) {
                return jp3Var.c;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (jp3Var.c & 4294967295L));
        }
        if (q26Var == q26.Y) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            j = jFloatToRawIntBits3 << 32;
        }
        return j | (4294967295L & jFloatToRawIntBits);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static k67 R(yc8 yc8Var, ht0 ht0Var) {
        boolean z;
        yc8Var.getClass();
        ht0Var.getClass();
        b15 b15Var = ht0Var.b;
        boolean zC = b15Var.c();
        c67 c67Var = c67.k0;
        if (zC) {
            return new k67(ht0Var, c67Var, sd7.i0);
        }
        String str = ht0Var.c;
        sd7 sd7Var = sd7.Y;
        if (str != null) {
            Map map = ab9.a;
            va9 va9VarB = ab9.b(yc8Var, str, ht0Var.d);
            int iOrdinal = va9VarB.a.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    return new k67(ht0Var, c67Var, sd7.X);
                }
                if (iOrdinal == 2) {
                    return new k67(ht0Var, c67Var, sd7Var);
                }
                k91.d();
                return null;
            }
            z = va9VarB.b;
        } else {
            z = false;
        }
        if (ht0Var.g) {
            return new k67(ht0Var, c67Var, sd7Var);
        }
        if (!b15Var.b()) {
            return new k67(ht0Var, c67.j0, null);
        }
        long jIntValue = (yc8Var.d != null ? r5.intValue() : 0) * 1000;
        long jA = b15Var.a();
        if (jIntValue > 0) {
            if (jA > jIntValue + 8000) {
                return new k67(ht0Var, c67Var, sd7.Z);
            }
            if (jA < jIntValue / 2) {
                return new k67(ht0Var, c67.i0, null);
            }
        }
        su8 su8Var = b15Var.b;
        su8 su8Var2 = su8.X;
        c67 c67Var2 = c67.Y;
        c67 c67Var3 = c67.X;
        c67 c67Var4 = su8Var == su8Var2 ? c67Var3 : c67Var2;
        Long l = ht0Var.e;
        if (l == null || l.longValue() <= 0) {
            l = null;
        }
        long j = ht0Var.a.Z ? 10000L : 3000L;
        c67 c67Var5 = c67.Z;
        if (jIntValue > 0 && l != null) {
            long jAbs = Math.abs(l.longValue() - jIntValue);
            if (jAbs > j) {
                sd7 sd7Var2 = sd7.h0;
                if (z) {
                    return new k67(ht0Var, c67Var, sd7Var2);
                }
                if (jAbs > 8000) {
                    if (!yc8Var.f || jAbs > v62.C((long) (jIntValue * 0.15d), 30000L, 45000L) || jA > jIntValue + 8000) {
                        return new k67(ht0Var, c67Var, sd7Var2);
                    }
                    c67Var4 = c67.h0;
                }
            }
        } else if (z) {
            c67Var4 = c67Var5;
        }
        if ((c67Var4 == c67Var3 || c67Var4 == c67Var2) && !ht0Var.f) {
            Map map2 = ab9.a;
            if (!ab9.r(yc8Var.a).isEmpty()) {
                c67Var4 = c67Var5;
            }
        }
        return new k67(ht0Var, c67Var4, null);
    }

    public static byte[] S(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                qi0.p(u06.k(i, "Not enough bytes to read: "));
                return null;
            }
            i2 += i3;
        }
        return bArr;
    }

    public static byte[] T(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i3 == i) {
                if (inflater.finished()) {
                    return bArr;
                }
                throw new IllegalStateException("Inflater did not finish");
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } finally {
            inflater.end();
        }
    }

    public static long U(InputStream inputStream, int i) {
        byte[] bArrS = S(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += (bArrS[i2] & 255) << (i2 * 8);
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String V(String str, String str2) {
        char c2;
        Character chValueOf;
        int i;
        int iB0;
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (i2 < lowerCase.length()) {
            char cCharAt = lowerCase.charAt(i2);
            if (cCharAt == '(') {
                c2 = ')';
            } else if (cCharAt != '[') {
                chValueOf = null;
                if (chValueOf == null && (iB0 = rp8.b0(lowerCase, chValueOf.charValue(), (i = i2 + 1), 4)) > i2) {
                    String string = rp8.D0(lowerCase.substring(i, iB0)).toString();
                    List<String> list = qy7.c;
                    if (list == null || !list.isEmpty()) {
                        for (String str3 : list) {
                            if (tt3.o0(string, str3)) {
                                break;
                            }
                            if (zp8.N(string, str3 + " ", false)) {
                                break;
                            }
                            if (zp8.F(string, " " + str3, false)) {
                                break;
                            }
                        }
                        if (string.length() != 0) {
                            i2 = iB0 + 1;
                        }
                    } else if (string.length() != 0) {
                    }
                }
                sb.append(cCharAt);
                i2++;
            } else {
                c2 = ']';
            }
            chValueOf = Character.valueOf(c2);
            if (chValueOf == null) {
            }
            sb.append(cCharAt);
            i2++;
        }
        String string2 = sb.toString();
        Iterator it = qy7.c.iterator();
        while (it.hasNext()) {
            string2 = zp8.L(string2, " - " + ((String) it.next()), " ");
        }
        ArrayList arrayList = new ArrayList(string2.length());
        int i3 = 0;
        while (true) {
            char c3 = ' ';
            if (i3 >= string2.length()) {
                break;
            }
            char cCharAt2 = string2.charAt(i3);
            if (Character.isLetterOrDigit(cCharAt2)) {
                c3 = cCharAt2;
            }
            arrayList.add(Character.valueOf(c3));
            i3++;
        }
        List listR0 = rp8.r0(i81.Q0(arrayList, "", null, null, null, 62), new char[]{' '});
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listR0) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (str2 == null) {
            str2 = "";
        }
        String lowerCase2 = str2.toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        return u06.n(i81.Q0(arrayList2, " ", null, null, null, 62), "|", rp8.D0(rp8.n0(lowerCase2, " - topic")).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dw3 W(ew3 ew3Var, hn1 hn1Var, boolean z, int i, Boolean bool) {
        float f2;
        float f3;
        jq2 jq2Var;
        int iE0;
        int iE02;
        k53 k53Var;
        int i2;
        jq2 jq2Var2;
        jq2 jq2Var3;
        ew3Var.getClass();
        ly3 ly3Var = ew3Var.b;
        int i3 = ew3Var.j;
        int iS = i3 != 0 ? i3 : s(hn1Var);
        int iOrdinal = ly3Var.ordinal();
        float f4 = 0.9f;
        if (iOrdinal == 0) {
            f2 = 0.7152f;
            f3 = 0.2126f;
            jq2Var = new jq2(false, -16777216, -16777216, -16777216, -1);
        } else if (iOrdinal != 1) {
            f2 = 0.7152f;
            f3 = 0.2126f;
            if (iOrdinal == 2) {
                int iU = hn1Var == null ? -13750208 : u(0.38f, 0.22f, hn1Var.d);
                int iU2 = hn1Var == null ? -15395299 : u(0.62f, 0.08f, hn1Var.e);
                int iO = o(0.5f, iU, iU2);
                boolean z2 = (s55.E(Color.blue(iO)) * 0.0722f) + ((s55.E(Color.green(iO)) * 0.7152f) + (s55.E(Color.red(iO)) * 0.2126f)) > 0.45f;
                jq2Var2 = new jq2(z2, iU, iO, iU2, z2 ? -15658732 : -1);
            } else if (iOrdinal != 3) {
                if (iOrdinal == 4) {
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : !z;
                    int i4 = zBooleanValue ? -1 : -15461862;
                    jq2Var3 = new jq2(zBooleanValue, o(zBooleanValue ? 0.3f : 0.34f, -10919814, i4), o(zBooleanValue ? 0.4f : 0.46f, -10919814, i4), o(zBooleanValue ? 0.48f : 0.58f, -10919814, i4), zBooleanValue ? -15330022 : -1);
                } else {
                    if (iOrdinal != 5) {
                        k91.d();
                        return null;
                    }
                    int iO2 = o(0.5f, ew3Var.g, ew3Var.h);
                    boolean z3 = (s55.E(Color.blue(iO2)) * 0.0722f) + ((s55.E(Color.green(iO2)) * 0.7152f) + (s55.E(Color.red(iO2)) * 0.2126f)) > 0.45f;
                    jq2Var3 = new jq2(z3, ew3Var.g, iO2, ew3Var.h, z3 ? -15658732 : -1);
                }
                jq2Var = jq2Var3;
            } else {
                jq2Var2 = new jq2(true, -1, o(0.5f, -1, -986636), -986636, -15592938);
            }
            jq2Var = jq2Var2;
        } else {
            f2 = 0.7152f;
            f3 = 0.2126f;
            jq2Var = new jq2(false, e0(0.9f, -13092285), e0(0.85f, -15000542), e0(0.89f, -15790060), -1);
        }
        ly3 ly3Var2 = ly3.h0;
        if (ly3Var == ly3Var2 && i3 == 0) {
            if ((s55.E(Color.blue(iS)) * 0.0722f) + (s55.E(Color.green(iS)) * f2) + (s55.E(Color.red(iS)) * f3) > 0.45f) {
                iS = o(0.45f, iS, -16777216);
            }
        }
        int i5 = iS;
        int i6 = ew3Var.i;
        if (i6 == 0) {
            i6 = jq2Var.d;
        }
        int i7 = i6;
        int iOrdinal2 = ly3Var.ordinal();
        if (iOrdinal2 == 1) {
            f4 = 0.8f;
        } else if (iOrdinal2 != 4) {
            f4 = 0.6f;
        }
        float f5 = ew3Var.k;
        float f6 = f5 < 0.0f ? f4 : f5;
        int iOrdinal3 = ly3Var.ordinal();
        boolean z4 = jq2Var.e;
        if (iOrdinal3 == 0) {
            iE0 = e0(0.09f, -1);
        } else if (iOrdinal3 != 3) {
            iE0 = e0(z4 ? 0.1f : 0.14f, z4 ? -16777216 : -1);
        } else {
            iE0 = e0(0.08f, -16777216);
        }
        int i8 = ew3Var.l;
        int i9 = i8 != 0 ? i8 : iE0;
        ly3 ly3Var3 = ly3.i0;
        if (i3 != 0) {
            iE02 = i3;
        } else if (ly3Var == ly3Var3 || (k53Var = ew3Var.o) == k53.X) {
            iE02 = hn1Var == null ? e0(0.35f, -1) : s(hn1Var);
        } else {
            iE02 = k53Var == k53.Y ? i : -1;
        }
        if (ly3Var != ly3Var3) {
            i2 = ew3Var.y == sg2.Y ? z4 ? i7 : -1 : i5;
        }
        return new dw3(jq2Var.a, jq2Var.b, jq2Var.c, i7, i5, i9, f6, iE02, i2, ly3Var != ly3Var2, z4);
    }

    public static final Uri X(String str) {
        str.getClass();
        List list = md8.a;
        return Uri.parse("auvalys://song/".concat(str));
    }

    public static ArrayList Y(ByteBuffer byteBuffer) {
        int iRemaining;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            try {
                byte b2 = byteBufferAsReadOnlyBuffer.get();
                int i = (b2 >> 3) & 15;
                if (((b2 >> 2) & 1) != 0) {
                    byteBufferAsReadOnlyBuffer.get();
                }
                if (((b2 >> 1) & 1) != 0) {
                    iRemaining = 0;
                    for (int i2 = 0; i2 < 8; i2++) {
                        byte b3 = byteBufferAsReadOnlyBuffer.get();
                        iRemaining |= (b3 & 127) << (i2 * 7);
                        if ((b3 & 128) == 0) {
                            break;
                        }
                    }
                } else {
                    iRemaining = byteBufferAsReadOnlyBuffer.remaining();
                }
                if (byteBufferAsReadOnlyBuffer.position() + iRemaining > byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iRemaining);
                arrayList.add(new wx5(i, byteBufferDuplicate));
                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iRemaining);
            } catch (BufferUnderflowException unused) {
            }
        }
        return arrayList;
    }

    public static final xb8 Z(oc9 oc9Var) {
        String str;
        String strQ0;
        oc9Var.getClass();
        String str2 = oc9Var.a;
        String str3 = oc9Var.b;
        String strC = oc9Var.c();
        String strG0 = rp8.G0(i81.Q0(oc9Var.c, ",", null, null, new tb8((byte) 17), 30), ',');
        ad adVar = oc9Var.d;
        String str4 = adVar != null ? adVar.b : null;
        if (adVar != null) {
            str = adVar.a;
            strQ0 = null;
        } else {
            str = null;
            strQ0 = null;
        }
        Integer num = oc9Var.e;
        e99 e99VarJ0 = o42.j0(300, oc9Var.f);
        if (e99VarJ0 != null) {
            strQ0 = o42.q0(e99VarJ0, 544);
        }
        return new xb8(str2, str3, strC, strG0, str4, str, num, strQ0, oc9Var.g, oc9Var.h, null, null, null, false, false, false, 523264);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [ll5] */
    public static final void a(final float f2, final int i, final int i2, final mb0 mb0Var, final hf0 hf0Var, final ce1 ce1Var, lf1 lf1Var, final h13 h13Var, final ll5 ll5Var, final js5 js5Var, final gu5 gu5Var, final i46 i46Var, final x46 x46Var, v66 v66Var, final s57 s57Var, t88 t88Var, final boolean z) {
        int i3;
        int i4;
        t88 t88Var2;
        v66 v66Var2;
        b33 b33Var;
        b33 b33Var2;
        im1 im1Var;
        v66 v66Var3;
        t44 t44Var;
        boolean z2;
        il5 il5Var;
        lb0 lb0Var = t.w0;
        b33 b33Var3 = (b33) lf1Var;
        b33Var3.c0(-1281159999);
        if ((i & 6) == 0) {
            i3 = i | (b33Var3.g(ll5Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= b33Var3.g(v66Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= b33Var3.g(x46Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= b33Var3.h(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= b33Var3.e(1) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= b33Var3.g(t88Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= b33Var3.h(z) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= b33Var3.g(i46Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= b33Var3.e(0) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= b33Var3.d(f2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (b33Var3.g(js5Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var3.i(gu5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= b33Var3.i(h13Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= b33Var3.g(lb0Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= b33Var3.g(mb0Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= b33Var3.g(s57Var) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= b33Var3.g(hf0Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= b33Var3.i(ce1Var) ? 8388608 : 4194304;
        }
        int i5 = i4;
        if (b33Var3.S(i3 & 1, ((i3 & 306783379) == 306783378 && (4793491 & i5) == 4793490) ? false : true)) {
            int i6 = i3 & 112;
            boolean z3 = i6 == 32;
            Object objP = b33Var3.P();
            zh0 zh0Var = kf1.a;
            if (z3 || objP == zh0Var) {
                objP = new v03(v66Var, (byte) 2);
                b33Var3.k0(objP);
            }
            f13 f13Var = (f13) objP;
            int i7 = i3 >> 3;
            int i8 = i7 & 14;
            int i9 = i8 | ((i5 >> 18) & 112) | (i5 & 896);
            zq5 zq5VarT = n62.T(ce1Var, b33Var3);
            zq5 zq5VarT2 = n62.T(h13Var, b33Var3);
            boolean zG = ((((i9 & 14) ^ 6) > 4 && b33Var3.g(v66Var)) || (i9 & 6) == 4) | b33Var3.g(zq5VarT) | b33Var3.g(zq5VarT2) | b33Var3.g(f13Var);
            Object objP2 = b33Var3.P();
            if (zG || objP2 == zh0Var) {
                s57 s57Var2 = s57.i0;
                wz3 wz3Var = new wz3(zq5VarT, zq5VarT2, f13Var);
                z44 z44Var = o98.a;
                objP2 = new r84(new j12(new ra4(new j12(wz3Var, s57Var2), v66Var, (byte) 0), s57Var2), pj8.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 1);
                b33Var3.k0(objP2);
            }
            t44 t44Var2 = (t44) objP2;
            Object objP3 = b33Var3.P();
            if (objP3 == zh0Var) {
                objP3 = mj7.s0(b33Var3);
                b33Var3.k0(objP3);
            }
            im1 im1Var2 = (im1) objP3;
            boolean z4 = i6 == 32;
            Object objP4 = b33Var3.P();
            if (z4 || objP4 == zh0Var) {
                objP4 = new v03(v66Var, (byte) 3);
                b33Var3.k0(objP4);
            }
            f13 f13Var2 = (f13) objP4;
            int i10 = i3 >> 9;
            int i11 = (i3 & 65520) | (i10 & 458752) | (i10 & 3670016) | ((i5 << 21) & 29360128);
            int i12 = i5 << 15;
            int i13 = i11 | (i12 & 234881024) | (i12 & 1879048192);
            int i14 = i5 >> 15;
            boolean zG2 = ((((i13 & 896) ^ 384) > 256 && b33Var3.g(x46Var)) || (i13 & 384) == 256) | ((((i13 & 112) ^ 48) > 32 && b33Var3.g(v66Var)) || (i13 & 48) == 32) | ((((i13 & 7168) ^ 3072) > 2048 && b33Var3.h(false)) || (i13 & 3072) == 2048) | ((((57344 & i13) ^ 24576) > 16384 && b33Var3.e(1)) || (i13 & 24576) == 16384) | ((((i13 & 234881024) ^ 100663296) > 67108864 && b33Var3.g(lb0Var)) || (i13 & 100663296) == 67108864) | ((((i13 & 1879048192) ^ 805306368) > 536870912 && b33Var3.g(mb0Var)) || (i13 & 805306368) == 536870912) | ((((i13 & 3670016) ^ 1572864) > 1048576 && b33Var3.d(f2)) || (i13 & 1572864) == 1048576) | ((((i13 & 29360128) ^ 12582912) > 8388608 && b33Var3.g(js5Var)) || (i13 & 12582912) == 8388608) | ((((i14 & 14) ^ 6) > 4 && b33Var3.g(s57Var)) || (i14 & 6) == 4) | b33Var3.g(f13Var2) | ((((i13 & 458752) ^ 196608) > 131072 && b33Var3.e(0)) || (i13 & 196608) == 131072) | b33Var3.g(im1Var2);
            Object objP5 = b33Var3.P();
            if (zG2 || objP5 == zh0Var) {
                t88Var2 = t88Var;
                b33Var2 = b33Var3;
                im1Var = im1Var2;
                m66 m66Var = new m66(v66Var, x46Var, f2, js5Var, t44Var2, f13Var2, mb0Var, s57Var, im1Var);
                v66Var3 = v66Var;
                t44Var = t44Var2;
                b33Var2.k0(m66Var);
                objP5 = m66Var;
            } else {
                v66Var3 = v66Var;
                t88Var2 = t88Var;
                im1Var = im1Var2;
                b33Var2 = b33Var3;
                t44Var = t44Var2;
            }
            ma4 ma4Var = (ma4) objP5;
            boolean zH = (((i8 ^ 6) > 4 && b33Var2.g(v66Var3)) || (i7 & 6) == 4) | b33Var2.h(false);
            Object objP6 = b33Var2.P();
            if (zH || objP6 == zh0Var) {
                objP6 = new cb4(v66Var3, false);
                b33Var2.k0(objP6);
            }
            bb4 bb4Var = (bb4) objP6;
            boolean z5 = (i6 == 32) | ((i3 & 458752) == 131072);
            Object objP7 = b33Var2.P();
            if (z5 || objP7 == zh0Var) {
                objP7 = new y66(t88Var2, v66Var3);
                b33Var2.k0(objP7);
            }
            y66 y66Var = (y66) objP7;
            il5 il5Var2 = il5.b;
            q26 q26Var = q26.Y;
            if (z) {
                b33Var2.b0(-1954962807);
                int i15 = i8 | ((i3 >> 21) & 112);
                boolean z6 = ((((i15 & 112) ^ 48) > 32 && b33Var2.e(0)) || (i15 & 48) == 32) | ((((i15 & 14) ^ 6) > 4 && b33Var2.g(v66Var3)) || (i15 & 6) == 4);
                Object objP8 = b33Var2.P();
                if (z6 || objP8 == zh0Var) {
                    objP8 = new e66(v66Var3);
                    b33Var2.k0(objP8);
                }
                ?? H0 = mj7.H0((e66) objP8, v66Var3.v, false, q26Var);
                z2 = false;
                b33Var2.q(false);
                il5Var = H0;
            } else {
                z2 = false;
                b33Var2.b0(-1954533023);
                b33Var2.q(false);
                il5Var = il5Var2;
            }
            ll5 ll5VarF = ah.F(ll5Var.c(v66Var3.y).c(v66Var3.w), t44Var, bb4Var, q26Var, z, false);
            t44 t44Var3 = t44Var;
            v66 v66Var4 = v66Var3;
            ll5 ll5VarK0 = tt3.K0((z ? ll5VarF.c(nw7.b(il5Var2, z2, new yo1(z2, (Object) v66Var3, (Object) im1Var, (byte) 7))) : ll5VarF.c(il5Var2)).c(il5Var), v66Var4, q26Var, i46Var, z, false, y66Var, v66Var3.p, hf0Var);
            v66Var2 = v66Var4;
            b33Var = b33Var2;
            f72.c(t44Var3, l80.i0(ll5VarK0.c(xt8.b(il5Var2, v66Var2, new zh(v66Var2, (byte) 1))), gu5Var, null), v66Var2.t, ma4Var, b33Var, 0);
        } else {
            t88Var2 = t88Var;
            v66Var2 = v66Var;
            b33Var = b33Var3;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final t88 t88Var3 = t88Var2;
            final v66 v66Var5 = v66Var2;
            zb7VarU.d = new v13() { // from class: qa4
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i | 1);
                    int iT02 = o42.t0(i2);
                    n72.a(f2, iT0, iT02, mb0Var, hf0Var, ce1Var, (lf1) obj, h13Var, ll5Var, js5Var, gu5Var, i46Var, x46Var, v66Var5, s57Var, t88Var3, z);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [bc5] */
    /* JADX WARN: Type inference failed for: r8v2, types: [bc5] */
    public static final fc5 a0(zn7 zn7Var) {
        zn7Var.getClass();
        String str = zn7Var.a;
        Bundle bundle = new Bundle();
        int i = zn7Var.f;
        if (i > 0) {
            bundle.putInt("duration_sec", i);
        }
        String str2 = zn7Var.g;
        if (str2 != null) {
            bundle.putString("artist_ids", str2);
            String str3 = (String) i81.L0(rp8.r0(str2, new char[]{','}));
            if (str3 != null) {
                if (rp8.e0(str3)) {
                    str3 = null;
                }
                if (str3 != null) {
                    bundle.putString("artist_id", str3);
                }
            }
        }
        String str4 = zn7Var.h;
        if (str4 != null) {
            bundle.putString("artist_names", str4);
        }
        String str5 = zn7Var.i;
        if (str5 != null) {
            bundle.putString("album_id", str5);
        }
        if (zn7Var.j) {
            bundle.putBoolean("explicit", true);
        }
        if (zn7Var.k) {
            bundle.putBoolean("is_video", true);
        }
        if (zn7Var.l) {
            bundle.putBoolean("episode", true);
        }
        String str6 = zn7Var.m;
        if (str6 != null) {
            bundle.putString("local_uri", str6);
        }
        String str7 = zn7Var.n;
        if (str7 != null) {
            bundle.putString("queue_origin", str7);
        }
        ub5 ub5Var = new ub5();
        xb5 xb5Var = new xb5();
        List list = Collections.EMPTY_LIST;
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        zb5 zb5Var = new zb5();
        cc5 cc5Var = cc5.d;
        str.getClass();
        Uri uriX = X(str);
        vc5 vc5Var = new vc5();
        vc5Var.a = zn7Var.b;
        vc5Var.b = zn7Var.c;
        vc5Var.c = zn7Var.d;
        String str8 = zn7Var.e;
        vc5Var.n = str8 != null ? Uri.parse(str8) : null;
        vc5Var.s = Boolean.TRUE;
        vc5Var.r = Boolean.FALSE;
        vc5Var.H = 1;
        vc5Var.I = bundle;
        yb5 bc5Var = null;
        wc5 wc5Var = new wc5(vc5Var);
        w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
        if (uriX != null) {
            if (((UUID) xb5Var.d) != null) {
                bc5Var = new yb5(xb5Var);
            }
            bc5Var = new bc5(uriX, null, bc5Var, null, list, null, jd7Var, -9223372036854775807L);
        }
        return new fc5(str, new wb5(ub5Var), bc5Var, new ac5(zb5Var), wc5Var, cc5Var);
    }

    public static final void b(bb6 bb6Var, bb6 bb6Var2, h13 h13Var, lf1 lf1Var, int i) {
        String strI;
        h13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1808934191);
        int i2 = i | (b33Var.e(bb6Var.ordinal()) ? 4 : 2) | (b33Var.e(bb6Var2.ordinal()) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(Boolean.FALSE);
                b33Var.k0(objP);
            }
            zq5 zq5Var = (zq5) objP;
            bb6 bb6Var3 = bb6.X;
            if (bb6Var == bb6Var3) {
                b33Var.b0(-1075991357);
                strI = gb6.i(bb6Var3, b33Var) + " · " + gb6.i(bb6Var2, b33Var);
            } else {
                b33Var.b0(-1075989536);
                strI = gb6.i(bb6Var, b33Var);
            }
            b33Var.q(false);
            String str = strI;
            String strI2 = un9.i(R.string.perf_mode, b33Var);
            e86 e86Var = di3.a;
            hl3 hl3VarF = wl1.f(null, "tune");
            Object objP2 = b33Var.P();
            if (objP2 == zh0Var) {
                objP2 = new o56(zq5Var, (byte) 5);
                b33Var.k0(objP2);
            }
            am7.i(strI2, null, hl3VarF, false, (f13) objP2, str, null, null, 0, 0, 0L, false, null, b33Var, 24576, 0, 65450);
            b33Var = b33Var;
            if (((Boolean) zq5Var.getValue()).booleanValue()) {
                b33Var.b0(1004217599);
                String strI3 = un9.i(R.string.perf_mode, b33Var);
                rf4 rf4Var = new rf4((byte) 17);
                Object objP3 = b33Var.P();
                if (objP3 == zh0Var) {
                    objP3 = new o56(zq5Var, (byte) 6);
                    b33Var.k0(objP3);
                }
                s22.c(strI3, bb6.k0, bb6Var, rf4Var, h13Var, (f13) objP3, new rf4((byte) 18), b33Var, ((i2 << 6) & 896) | 221184, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(1004513587);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new hx4((byte) 5, i, (Object) bb6Var, (Object) bb6Var2, (Object) h13Var);
        }
    }

    public static final fc5 b0(oc9 oc9Var) {
        bc5 bc5Var;
        String strQ0;
        String str;
        String str2;
        oc9Var.getClass();
        String str3 = oc9Var.a;
        ad adVar = oc9Var.d;
        Bundle bundle = new Bundle();
        Integer num = oc9Var.e;
        if (num != null) {
            bundle.putInt("duration_sec", num.intValue());
        }
        fv fvVar = (fv) i81.L0(oc9Var.c);
        if (fvVar != null && (str2 = fvVar.b) != null) {
            bundle.putString("artist_id", str2);
        }
        bundle.putString("artist_ids", i81.Q0(oc9Var.c, ",", null, null, new n15((byte) 20), 30));
        bundle.putString("artist_names", i81.Q0(oc9Var.c, "\u001f", null, null, new n15((byte) 21), 30));
        if (adVar != null && (str = adVar.b) != null) {
            bundle.putString("album_id", str);
        }
        if (oc9Var.g) {
            bundle.putBoolean("explicit", true);
        }
        if (oc9Var.h) {
            bundle.putBoolean("is_video", true);
        }
        if (oc9Var.k) {
            bundle.putBoolean("episode", true);
        }
        ub5 ub5Var = new ub5();
        xb5 xb5Var = new xb5();
        List list = Collections.EMPTY_LIST;
        xt2 xt2Var = fm3.Y;
        jd7 jd7Var = jd7.i0;
        zb5 zb5Var = new zb5();
        cc5 cc5Var = cc5.d;
        str3.getClass();
        Uri uriX = X(str3);
        vc5 vc5Var = new vc5();
        vc5Var.a = oc9Var.b;
        vc5Var.b = oc9Var.c();
        vc5Var.c = adVar != null ? adVar.a : null;
        e99 e99VarJ0 = o42.j0(300, oc9Var.f);
        vc5Var.n = (e99VarJ0 == null || (strQ0 = o42.q0(e99VarJ0, 720)) == null) ? null : Uri.parse(strQ0);
        vc5Var.s = Boolean.TRUE;
        vc5Var.r = Boolean.FALSE;
        vc5Var.H = 1;
        vc5Var.I = bundle;
        boolean z = true;
        wc5 wc5Var = new wc5(vc5Var);
        if (((Uri) xb5Var.e) != null && ((UUID) xb5Var.d) == null) {
            z = false;
        }
        w02.L(z);
        if (uriX != null) {
            bc5Var = new bc5(uriX, null, ((UUID) xb5Var.d) != null ? new yb5(xb5Var) : null, null, list, null, jd7Var, -9223372036854775807L);
        } else {
            bc5Var = null;
        }
        return new fc5(str3, new wb5(ub5Var), bc5Var, new ac5(zb5Var), wc5Var, cc5Var);
    }

    public static final void c(f13 f13Var, lf1 lf1Var, int i) {
        f13 f13Var2;
        String strI;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-192156258);
        int i2 = (b33Var.i(f13Var) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            e86 e86Var = hb6.a;
            ib6 ib6Var = (ib6) hb6.a.getValue();
            bb6 bb6Var = ib6Var.a;
            bb6 bb6Var2 = bb6.X;
            if (bb6Var == bb6Var2) {
                b33Var.b0(21433526);
                strI = gb6.i(bb6Var2, b33Var) + " · " + gb6.i(ib6Var.b, b33Var);
            } else {
                b33Var.b0(21435475);
                strI = gb6.i(ib6Var.a, b33Var);
            }
            b33Var.q(false);
            String str = strI;
            e86 e86Var2 = di3.a;
            f13Var2 = f13Var;
            am7.a(R.string.perf_title, null, wl1.f(null, "speed"), false, str, null, f13Var2, b33Var, (i2 << 24) & 234881024, 218);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new x(f13Var2, i, (byte) 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b A[PHI: r9
      0x003b: PHI (r9v9 java.lang.String) = (r9v1 java.lang.String), (r9v11 java.lang.String) binds: [B:23:0x0047, B:17:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final xb8 c0(fc5 fc5Var) {
        String str;
        fc5Var.getClass();
        wc5 wc5Var = fc5Var.d;
        wc5Var.getClass();
        Bundle bundle = wc5Var.J;
        String str2 = fc5Var.a;
        str2.getClass();
        CharSequence charSequence = wc5Var.a;
        String string = charSequence != null ? charSequence.toString() : null;
        if (string == null) {
            string = "";
        }
        CharSequence charSequence2 = wc5Var.b;
        String string2 = charSequence2 != null ? charSequence2.toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        if (bundle == null || (string = bundle.getString("artist_ids")) == null) {
            String string3 = bundle != null ? bundle.getString("artist_id") : null;
            str = string3 != null ? string3 : "";
        }
        String string4 = bundle != null ? bundle.getString("album_id") : null;
        CharSequence charSequence3 = wc5Var.c;
        String string5 = charSequence3 != null ? charSequence3.toString() : null;
        Integer numA = A(fc5Var);
        Uri uri = wc5Var.n;
        String string6 = uri != null ? uri.toString() : null;
        boolean z = false;
        if (bundle != null && bundle.getBoolean("explicit")) {
            z = true;
        }
        return new xb8(str2, string, string2, str, string4, string5, numA, string6, z, J(fc5Var), null, null, bundle != null ? bundle.getString("local_uri") : null, false, false, false, 490496);
    }

    public static final void d(it6 it6Var, final cs6 cs6Var, ym5 ym5Var, final float f2, ll5 ll5Var, lf1 lf1Var, int i) {
        pp2 pp2Var;
        Object tg7Var;
        bc5 bc5Var;
        boolean z;
        Object obj;
        it6Var.getClass();
        cs6Var.getClass();
        String str = cs6Var.a;
        long j = cs6Var.f;
        ll5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(587175773);
        int i2 = (b33Var.g(ll5Var) ? 16384 : 8192) | i | (b33Var.i(it6Var) ? 4 : 2) | (b33Var.g(cs6Var) ? 32 : 16) | (b33Var.i(ym5Var) ? 256 : 128) | (b33Var.d(f2) ? 2048 : 1024);
        if (b33Var.S(i2 & 1, (i2 & 9363) != 9362)) {
            Context context = (Context) b33Var.k(ch.b);
            long j2 = ym5Var.c;
            hf2 hf2Var = it6Var.s().h.k;
            boolean zG = b33Var.g(str) | b33Var.f(j) | b33Var.f(j2) | b33Var.e(hf2Var.ordinal());
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                el2 el2VarA = new ik2(context).a();
                oy1 oy1Var = (oy1) el2VarA.C0();
                oy1Var.getClass();
                ny1 ny1Var = new ny1(oy1Var);
                ny1Var.f(1);
                el2VarA.N(new oy1(ny1Var));
                el2VarA.f(0.0f);
                el2VarA.n0(1);
                int iOrdinal = hf2Var.ordinal();
                if (iOrdinal == 0) {
                    pp2Var = null;
                } else if (iOrdinal == 1) {
                    pp2Var = new pp2(3.5f, 1.0f, 0.12f, 0.15f);
                } else {
                    if (iOrdinal != 2) {
                        k91.d();
                        return;
                    }
                    pp2Var = new pp2(5.0f, 1.6f, 0.06f, 0.25f);
                }
                List listY = pp2Var == null ? ge2.X : r55.Y(new ft1(pp2Var, new ne1((byte) 19), (byte) 1));
                if (!listY.isEmpty()) {
                    try {
                        el2VarA.t1(listY);
                        tg7Var = dj9.a;
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    if (!(tg7Var instanceof tg7)) {
                        el2VarA.m.a(new ff2(el2VarA));
                    }
                }
                xb5 xb5Var = new xb5();
                List list = Collections.EMPTY_LIST;
                xt2 xt2Var = fm3.Y;
                jd7 jd7Var = jd7.i0;
                zb5 zb5Var = new zb5();
                cc5 cc5Var = cc5.d;
                Uri uri = Uri.parse(str);
                ub5 ub5Var = new ub5();
                ub5Var.c(j);
                ub5Var.a(j + j2);
                ub5 ub5VarA = new vb5(ub5Var).a();
                w02.L(((Uri) xb5Var.e) == null || ((UUID) xb5Var.d) != null);
                if (uri != null) {
                    bc5Var = new bc5(uri, null, ((UUID) xb5Var.d) != null ? new yb5(xb5Var) : null, null, list, null, jd7Var, -9223372036854775807L);
                } else {
                    bc5Var = null;
                }
                el2VarA.q0(new fc5("", new wb5(ub5VarA), bc5Var, new ac5(zb5Var), wc5.L, cc5Var));
                el2VarA.c();
                z = true;
                el2VarA.V(true);
                b33Var.k0(el2VarA);
                obj = el2VarA;
            } else {
                z = true;
                obj = objP;
            }
            final el2 el2Var = (el2) obj;
            el2Var.getClass();
            ei4 ei4VarG = ((bi4) b33Var.k(mv4.a)).g();
            boolean zI = b33Var.i(el2Var) | b33Var.i(ei4VarG);
            Object objP2 = b33Var.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new z66(ei4VarG, el2Var, (byte) 19);
                b33Var.k0(objP2);
            }
            mj7.S(el2Var, ei4VarG, (h13) objP2, b33Var);
            final fp6 fp6VarS = it6Var.s();
            final wm5 wm5Var = ym5Var.b;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new br6();
                b33Var.k0(objP3);
            }
            final br6 br6Var = (br6) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var) {
                objP4 = new vq6((byte) 13);
                b33Var.k0(objP4);
            }
            h13 h13Var = (h13) objP4;
            boolean zI2 = b33Var.i(el2Var) | ((i2 & 112) != 32 ? false : z) | b33Var.i(br6Var) | b33Var.i(fp6VarS) | b33Var.i(wm5Var);
            if ((i2 & 7168) != 2048) {
                z = false;
            }
            boolean z2 = zI2 | z;
            Object objP5 = b33Var.P();
            if (z2 || objP5 == zh0Var) {
                h13 h13Var2 = new h13() { // from class: gs6
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        TextureView textureView = (TextureView) obj2;
                        textureView.getClass();
                        Object tag = textureView.getTag();
                        el2 el2Var2 = el2Var;
                        if (tag != el2Var2) {
                            textureView.setTag(el2Var2);
                            el2Var2.v1(textureView);
                        }
                        if (textureView.getWidth() > 0 && textureView.getHeight() > 0) {
                            Matrix matrix = new Matrix();
                            cs6 cs6Var2 = cs6Var;
                            int i3 = cs6Var2.c;
                            int i4 = cs6Var2.d;
                            matrix.setScale(i3 / textureView.getWidth(), i4 / textureView.getHeight());
                            int i5 = cs6Var2.c;
                            br6Var.getClass();
                            matrix.postConcat(br6.k(fp6VarS, i5, i4, i5, i4));
                            wm5 wm5Var2 = wm5Var;
                            boolean zA = wm5Var2.a();
                            float f3 = wm5Var2.k;
                            float f4 = wm5Var2.j;
                            if (!zA) {
                                matrix.postTranslate(-f4, -f3);
                                float f5 = wm5Var2.g;
                                matrix.postScale(f5, f5);
                                matrix.postTranslate(f4 + wm5Var2.h, f3 + wm5Var2.i);
                            }
                            float f6 = f2;
                            matrix.postScale(f6, f6);
                            textureView.setTransform(matrix);
                        }
                        return dj9.a;
                    }
                };
                b33Var.k0(h13Var2);
                objP5 = h13Var2;
            }
            yd5.a(h13Var, ll5Var, (h13) objP5, b33Var, ((i2 >> 9) & 112) | 6, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new q35(it6Var, cs6Var, ym5Var, f2, ll5Var, i, (byte) 2);
        }
    }

    public static final oc9 d0(xb8 xb8Var) {
        xb8Var.getClass();
        String str = xb8Var.a;
        String str2 = xb8Var.b;
        ArrayList arrayListI = i(xb8Var);
        String str3 = xb8Var.f;
        ad adVar = str3 != null ? new ad(str3, xb8Var.e) : null;
        Integer num = xb8Var.g;
        String str4 = xb8Var.h;
        return new oc9(str, str2, arrayListI, adVar, num, str4 != null ? r55.Y(new e99(str4, 544, 544)) : ge2.X, xb8Var.i, xb8Var.j, null, null, false, null, null, 130816);
    }

    public static final void e(int i, lf1 lf1Var) {
        Window window;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-300810119);
        byte b2 = 1;
        if (b33Var.S(i & 1, i != 0)) {
            Context context = ((View) b33Var.k(ch.f)).getContext();
            context.getClass();
            Activity activityF0 = eh9.f0(context);
            if (activityF0 == null || (window = activityF0.getWindow()) == null) {
                zb7 zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new hs7(i, b2);
                    return;
                }
                return;
            }
            boolean zI = b33Var.i(window);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new v(window, b2);
                b33Var.k0(objP);
            }
            mj7.R(window, (h13) objP, b33Var);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU2 = b33Var.u();
        if (zb7VarU2 != null) {
            zb7VarU2.d = new hs7(i, (byte) 2);
        }
    }

    public static int e0(float f2, int i) {
        return Color.argb(v62.B(k75.m0(f2 * 255.0f), 0, 255), Color.red(i), Color.green(i), Color.blue(i));
    }

    public static final void f(bq bqVar, String str, v13 v13Var, f13 f13Var, cp cpVar, v13 v13Var2, boolean z, Set set, v13 v13Var3, lf1 lf1Var, int i) {
        um umVar;
        um umVar2;
        ek1 ek1Var;
        um umVar3;
        im1 im1Var;
        String str2;
        dj9 dj9Var;
        ek1 ek1Var2;
        bqVar.getClass();
        str.getClass();
        v13Var.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1974890380);
        int i2 = i | (b33Var.i(bqVar) ? 4 : 2) | (b33Var.g(str) ? 32 : 16) | (b33Var.g(v13Var) ? 256 : 128) | (b33Var.g(cpVar) ? 16384 : 8192) | (b33Var.i(v13Var2) ? 131072 : 65536) | (b33Var.h(z) ? 1048576 : 524288) | (b33Var.g(set) ? 8388608 : 4194304) | (b33Var.i(v13Var3) ? 67108864 : 33554432);
        if (b33Var.S(i2 & 1, (38347923 & i2) != 38347922)) {
            k76 k76Var = (k76) b33Var.k(i89.a);
            boolean z2 = k76Var.n;
            boolean z3 = ((ez4) b33Var.k(i89.c)).b;
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = mj7.s0(b33Var);
                b33Var.k0(objP);
            }
            im1 im1Var2 = (im1) objP;
            xu2 xu2Var = (xu2) b33Var.k(jg1.j);
            Object objP2 = b33Var.P();
            if (objP2 == obj) {
                objP2 = rr5.a(0.0f);
                b33Var.k0(objP2);
            }
            um umVar4 = (um) objP2;
            Object objP3 = b33Var.P();
            if (objP3 == obj) {
                objP3 = rr5.a(0.0f);
                b33Var.k0(objP3);
            }
            um umVar5 = (um) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == obj) {
                objP4 = n62.N(Boolean.FALSE);
                b33Var.k0(objP4);
            }
            zq5 zq5Var = (zq5) objP4;
            zq5 zq5VarT = n62.T(f13Var, b33Var);
            boolean zI = b33Var.i(umVar5) | b33Var.i(umVar4) | b33Var.h(z3);
            Object objP5 = b33Var.P();
            ek1 ek1Var3 = null;
            if (zI || objP5 == obj) {
                objP5 = new tu3(umVar4, z3, umVar5, ek1Var3, (byte) 3);
                umVar = umVar4;
                umVar2 = umVar5;
                ek1Var = null;
                b33Var.k0(objP5);
            } else {
                umVar = umVar4;
                umVar2 = umVar5;
                ek1Var = null;
            }
            ek1 ek1Var4 = ek1Var;
            dj9 dj9Var2 = dj9.a;
            mj7.W(b33Var, (v13) objP5, dj9Var2);
            boolean zI2 = b33Var.i(im1Var2) | b33Var.i(umVar2) | b33Var.g(zq5VarT);
            Object objP6 = b33Var.P();
            if (zI2 || objP6 == obj) {
                umVar3 = umVar2;
                im1Var = im1Var2;
                objP6 = new a60(im1Var, zq5Var, umVar3, zq5VarT, (byte) 2);
                b33Var.k0(objP6);
            } else {
                umVar3 = umVar2;
                im1Var = im1Var2;
            }
            f13 f13Var2 = (f13) objP6;
            Object objP7 = b33Var.P();
            if (objP7 == obj) {
                objP7 = n62.N("");
                b33Var.k0(objP7);
            }
            zq5 zq5Var2 = (zq5) objP7;
            Object objP8 = b33Var.P();
            if (objP8 == obj) {
                objP8 = n62.N(ge2.X);
                b33Var.k0(objP8);
            }
            zq5 zq5Var3 = (zq5) objP8;
            Object objP9 = b33Var.P();
            if (objP9 == obj) {
                objP9 = n62.N(Boolean.FALSE);
                b33Var.k0(objP9);
            }
            zq5 zq5Var4 = (zq5) objP9;
            Object objP10 = b33Var.P();
            if (objP10 == obj) {
                objP10 = n62.N(ek1Var4);
                b33Var.k0(objP10);
            }
            zq5 zq5Var5 = (zq5) objP10;
            Object objP11 = b33Var.P();
            if (objP11 == obj) {
                objP11 = n62.N(ek1Var4);
                b33Var.k0(objP11);
            }
            zq5 zq5Var6 = (zq5) objP11;
            Object objP12 = b33Var.P();
            if (objP12 == obj) {
                objP12 = new t98();
                b33Var.k0(objP12);
            }
            t98 t98Var = (t98) objP12;
            String str3 = (String) zq5Var2.getValue();
            boolean z4 = (i2 & 14) == 4 || b33Var.i(bqVar);
            Object objP13 = b33Var.P();
            if (z4 || objP13 == obj) {
                str2 = str3;
                dj9Var = dj9Var2;
                ek1Var2 = ek1Var4;
                objP13 = new pv(zq5Var2, zq5Var3, zq5Var4, bqVar, (ek1) null);
                b33Var.k0(objP13);
            } else {
                str2 = str3;
                dj9Var = dj9Var2;
                ek1Var2 = ek1Var4;
            }
            mj7.W(b33Var, (v13) objP13, str2);
            Object objP14 = b33Var.P();
            if (objP14 == obj) {
                objP14 = new kv2();
                b33Var.k0(objP14);
            }
            kv2 kv2Var = (kv2) objP14;
            Object objP15 = b33Var.P();
            if (objP15 == obj) {
                objP15 = new mb3(kv2Var, ek1Var2, (byte) 3);
                b33Var.k0(objP15);
            }
            mj7.W(b33Var, (v13) objP15, dj9Var);
            bi1.a(f13Var2, new h22(false, false, false, false, 4071), rw.Y(-1879249141, new et4(umVar3, z2, f13Var2, umVar, str, zq5Var2, k76Var, v13Var2, v13Var3, kv2Var, xu2Var, zq5Var5, zq5Var4, zq5Var3, set, z, cpVar, im1Var, v13Var, t98Var, zq5Var6, (byte) 1), b33Var), b33Var, 432);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new dt4(bqVar, str, v13Var, f13Var, cpVar, v13Var2, z, set, v13Var3, i);
        }
    }

    public static final fc5 f0(fc5 fc5Var, String str, String str2) {
        wc5 wc5Var = fc5Var.d;
        Bundle bundle = wc5Var.J;
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = new Bundle(bundle);
        bundle2.putString(str, str2);
        tb5 tb5VarA = fc5Var.a();
        vc5 vc5VarA = wc5Var.a();
        vc5VarA.I = bundle2;
        tb5VarA.k = new wc5(vc5VarA);
        return tb5VarA.a();
    }

    public static final boolean g(bu8 bu8Var) {
        List list = bu8Var.i0.x0.a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (((rn6) list.get(i)).d) {
                z = true;
                break;
            }
            i++;
        }
        return !z;
    }

    public static void g0(OutputStream outputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    public static final float h(c79 c79Var, int i, float f2) {
        c79Var.getClass();
        int length = c79Var.a.a.Y.length();
        int iB = v62.B(i, 0, length);
        oo5 oo5Var = c79Var.b;
        int iD = iB >= length ? oo5Var.f - 1 : oo5Var.d(iB);
        float fH = 0.0f;
        for (int i2 = 0; i2 < iD; i2++) {
            fH += (c79Var.h(i2) - c79Var.g(i2)) + f2;
        }
        float fH2 = (iB >= length ? c79Var.h(iD) : c79Var.f(iB, true)) - c79Var.g(iD);
        return fH + (fH2 >= 0.0f ? fH2 : 0.0f);
    }

    public static void h0(ByteArrayOutputStream byteArrayOutputStream, int i) {
        g0(byteArrayOutputStream, i, 2);
    }

    public static final ArrayList i(xb8 xb8Var) {
        String string;
        xb8Var.getClass();
        List listS0 = rp8.s0(xb8Var.c, new String[]{", "}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS0) {
            if (!rp8.e0((String) obj)) {
                arrayList.add(obj);
            }
        }
        List listS02 = rp8.s0(xb8Var.d, new String[]{","}, 6);
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            String str = null;
            if (i < 0) {
                r55.l0();
                throw null;
            }
            String str2 = (String) obj2;
            String str3 = (String) i81.M0(i, listS02);
            if (str3 != null && (string = rp8.D0(str3).toString()) != null && string.length() > 0) {
                str = string;
            }
            arrayList2.add(new fv(str2, str));
            i = i3;
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (g(r6) == false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0048 -> B:19:0x004b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object j(bu8 bu8Var, kn6 kn6Var, t90 t90Var) {
        ex2 ex2Var;
        if (t90Var instanceof ex2) {
            ex2Var = (ex2) t90Var;
            int i = ex2Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ex2Var.k0 = i - Integer.MIN_VALUE;
            } else {
                ex2Var = new ex2(t90Var);
            }
        }
        Object objD = ex2Var.j0;
        int i2 = ex2Var.k0;
        if (i2 != 0) {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kn6 kn6Var2 = ex2Var.i0;
            bu8 bu8Var2 = ex2Var.h0;
            x32.R(objD);
            kn6Var = kn6Var2;
            bu8Var = bu8Var2;
            List list = ((jn6) objD).a;
            int size = list.size();
            int i3 = 0;
            while (i3 < size) {
                if (((rn6) list.get(i3)).d) {
                    ex2Var.h0 = bu8Var;
                    ex2Var.i0 = kn6Var;
                    ex2Var.k0 = 1;
                    objD = bu8Var.d(kn6Var, ex2Var);
                    jm1 jm1Var = jm1.X;
                    if (objD == jm1Var) {
                        return jm1Var;
                    }
                    List list2 = ((jn6) objD).a;
                    int size2 = list2.size();
                    int i32 = 0;
                    while (i32 < size2) {
                    }
                } else {
                    i32++;
                }
            }
            return dj9.a;
        }
        x32.R(objD);
    }

    public static final Object k(vn6 vn6Var, v13 v13Var, ek1 ek1Var) {
        Object objR1 = ((cu8) vn6Var).r1(new fx2(ek1Var.z(), v13Var, null, (byte) 0), ek1Var);
        return objR1 == jm1.X ? objR1 : dj9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object l(ei4 ei4Var, fk1 fk1Var) throws Throwable {
        li4 li4Var;
        ei4 ei4Var2;
        ad7 ad7Var;
        Throwable th;
        ai4 ai4Var;
        ai4 ai4Var2;
        if (fk1Var instanceof li4) {
            li4Var = (li4) fk1Var;
            int i = li4Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                li4Var.k0 = i - Integer.MIN_VALUE;
            } else {
                li4Var = new li4(fk1Var);
            }
        }
        Object obj = li4Var.j0;
        int i2 = li4Var.k0;
        dj9 dj9Var = dj9.a;
        if (i2 != 0) {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7Var = li4Var.i0;
            ei4Var2 = li4Var.h0;
            try {
                x32.R(obj);
                ai4Var2 = (ai4) ad7Var.X;
                if (ai4Var2 != null) {
                    ei4Var2.f(ai4Var2);
                }
                return dj9Var;
            } catch (Throwable th2) {
                th = th2;
                ai4Var = (ai4) ad7Var.X;
                if (ai4Var != null) {
                }
                throw th;
            }
        }
        x32.R(obj);
        if (ei4Var.i.compareTo(oh4.h0) >= 0) {
            return dj9Var;
        }
        ad7 ad7Var2 = new ad7();
        try {
            li4Var.h0 = ei4Var;
            li4Var.i0 = ad7Var2;
            li4Var.k0 = 1;
            dt0 dt0Var = new dt0(1, a52.N(li4Var));
            dt0Var.q();
            mi4 mi4Var = new mi4(dt0Var);
            ad7Var2.X = mi4Var;
            ei4Var.a(mi4Var);
            Object objO = dt0Var.o();
            jm1 jm1Var = jm1.X;
            if (objO == jm1Var) {
                return jm1Var;
            }
            ei4Var2 = ei4Var;
            ad7Var = ad7Var2;
            ai4Var2 = (ai4) ad7Var.X;
            if (ai4Var2 != null) {
            }
            return dj9Var;
        } catch (Throwable th3) {
            ei4Var2 = ei4Var;
            ad7Var = ad7Var2;
            th = th3;
            ai4Var = (ai4) ad7Var.X;
            if (ai4Var != null) {
                ei4Var2.f(ai4Var);
            }
            throw th;
        }
    }

    public static k67 m(yc8 yc8Var, de8 de8Var) {
        yc8Var.getClass();
        if (!(de8Var instanceof ae8)) {
            return null;
        }
        List list = ((ae8) de8Var).a;
        byte b2 = 10;
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(R(yc8Var, (ht0) it.next()));
        }
        xo3 xo3Var = (xo3) i81.Y0(i81.y1(arrayList), eh9.c0(new n07((byte) 9), new n07(b2)));
        if (xo3Var != null) {
            return (k67) xo3Var.b;
        }
        return null;
    }

    public static String n(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 > -1 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte b2 = bArr2[i10][i11];
                    byte[] bArr3 = zn9.a;
                    int i13 = b2 & 255;
                    z = z2;
                    i3 = i13;
                }
                byte b3 = bArr[i7 + i12];
                byte[] bArr4 = zn9.a;
                i4 = i3 - (b3 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (bArr2[i10].length != i11) {
                    z2 = z;
                } else {
                    if (i10 == bArr2.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    int length3 = bArr2.length;
                    for (int i15 = i10 + 1; i15 < length3; i15++) {
                        length2 += bArr2[i15].length;
                    }
                    if (length2 >= i14) {
                        if (length2 <= i14) {
                            Charset charset = StandardCharsets.UTF_8;
                            charset.getClass();
                            return new String(bArr, i7, i9, charset);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i6;
        }
        return null;
    }

    public static int o(float f2, int i, int i2) {
        float fA = v62.A(f2, 0.0f, 1.0f);
        return Color.argb(k75.m0(((Color.alpha(i2) - Color.alpha(i)) * fA) + Color.alpha(i)), k75.m0(((Color.red(i2) - Color.red(i)) * fA) + Color.red(i)), k75.m0(((Color.green(i2) - Color.green(i)) * fA) + Color.green(i)), k75.m0(((Color.blue(i2) - Color.blue(i)) * fA) + Color.blue(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7, types: [short] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007f -> B:25:0x0082). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable p(Collection collection, int i, v13 v13Var, fk1 fk1Var) {
        nd8 nd8Var;
        Iterator it;
        ?? r5;
        ArrayList arrayList;
        v13 v13Var2;
        if (fk1Var instanceof nd8) {
            nd8Var = (nd8) fk1Var;
            int i2 = nd8Var.n0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nd8Var.n0 = i2 - Integer.MIN_VALUE;
            } else {
                nd8Var = new nd8(fk1Var);
            }
        }
        Object obj = nd8Var.m0;
        int i3 = nd8Var.n0;
        if (i3 == 0) {
            x32.R(obj);
            if (collection.isEmpty()) {
                return ge2.X;
            }
            ArrayList arrayList2 = new ArrayList(collection.size());
            it = i81.C0(i81.s1(collection), i).iterator();
            r5 = i;
            arrayList = arrayList2;
            v13Var2 = v13Var;
            if (it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            short s = nd8Var.l0;
            arrayList = nd8Var.k0;
            it = nd8Var.j0;
            ArrayList arrayList3 = nd8Var.i0;
            v13 v13Var3 = nd8Var.h0;
            x32.R(obj);
            short s2 = s;
            n81.v0(arrayList, (Iterable) obj);
            arrayList = arrayList3;
            v13Var2 = v13Var3;
            r5 = s2;
            if (it.hasNext()) {
                List list = (List) it.next();
                nd8Var.h0 = v13Var2;
                nd8Var.i0 = arrayList;
                nd8Var.j0 = it;
                nd8Var.k0 = arrayList;
                nd8Var.l0 = r5;
                nd8Var.n0 = 1;
                Object objL = v13Var2.l(list, nd8Var);
                jm1 jm1Var = jm1.X;
                if (objL == jm1Var) {
                    return jm1Var;
                }
                v13Var3 = v13Var2;
                obj = objL;
                arrayList3 = arrayList;
                s2 = r5;
                n81.v0(arrayList, (Iterable) obj);
                arrayList = arrayList3;
                v13Var2 = v13Var3;
                r5 = s2;
                if (it.hasNext()) {
                    return arrayList;
                }
            }
        }
    }

    public static byte[] q(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static final boolean r(m72 m72Var, long j) {
        if (!m72Var.X.r0) {
            return false;
        }
        lq3 lq3Var = (lq3) eh9.A0(m72Var).J0.d;
        if (!lq3Var.g1.r0) {
            return false;
        }
        long jM0 = lq3Var.m0(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM0 & 4294967295L));
        long j2 = m72Var.u0;
        float f2 = ((int) (j2 >> 32)) + fIntBitsToFloat;
        float f3 = ((int) (j2 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f2) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f3;
    }

    public static int s(hn1 hn1Var) {
        if (hn1Var == null) {
            return -6441729;
        }
        Integer num = hn1Var.c;
        int iIntValue = (num == null && (num = hn1Var.b) == null) ? hn1Var.a : num.intValue();
        return (s55.E(Color.blue(iIntValue)) * 0.0722f) + ((s55.E(Color.green(iIntValue)) * 0.7152f) + (s55.E(Color.red(iIntValue)) * 0.2126f)) < 0.35f ? o(0.45f, iIntValue, -1) : iIntValue;
    }

    public static q36 t(Size size, int i, String str, js5 js5Var, s36 s36Var, w36 w36Var, r36 r36Var, u36 u36Var, v36 v36Var, List list) {
        size.getClass();
        js5Var.getClass();
        list.getClass();
        if (js5Var == js5.s0 || js5Var == js5.r0 || ((js5Var == js5.u0 || js5Var == js5.v0) && Build.VERSION.SDK_INT >= 35)) {
            return new o36(size, i, str, js5Var, s36Var, w36Var, r36Var, u36Var, v36Var, list);
        }
        if (js5Var == js5.q0) {
            return new p36(size, i, str, s36Var, w36Var, r36Var, u36Var, v36Var, list);
        }
        qi0.p("Check failed.");
        return null;
    }

    public static int u(float f2, float f3, int i) {
        int iO = o(f2, i, -16777216);
        int i2 = 0;
        while (true) {
            if ((s55.E(Color.blue(iO)) * 0.0722f) + (s55.E(Color.green(iO)) * 0.7152f) + (s55.E(Color.red(iO)) * 0.2126f) <= f3) {
                break;
            }
            int i3 = i2 + 1;
            if (i2 >= 30) {
                break;
            }
            iO = o(0.08f, iO, -16777216);
            i2 = i3;
        }
        return iO;
    }

    public static final long x(k67 k67Var) {
        Object next;
        Iterator it = k67Var.a.b.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            k05 k05Var = (k05) next;
            if (!k05Var.f && !rp8.e0(k05Var.a) && k05Var.b >= 0) {
                break;
            }
        }
        k05 k05Var2 = (k05) next;
        if (k05Var2 != null) {
            return k05Var2.b;
        }
        return -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r1.h(r10, r0) == r5) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0054, B:29:0x0069, B:31:0x0071, B:20:0x0045, B:24:0x0050), top: B:50:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object y(ks2 ks2Var, rv0 rv0Var, boolean z, ek1 ek1Var) {
        ms2 ms2Var;
        zf0 it;
        zf0 zf0Var;
        ks2 ks2Var2;
        Object objB;
        if (ek1Var instanceof ms2) {
            ms2Var = (ms2) ek1Var;
            int i = ms2Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ms2Var.m0 = i - Integer.MIN_VALUE;
            } else {
                ms2Var = new ms2(ek1Var);
            }
        }
        Object obj = ms2Var.l0;
        int i2 = ms2Var.m0;
        CancellationException cancellationException = null;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(obj);
                if (ks2Var instanceof a99) {
                    throw ((a99) ks2Var).X;
                }
                it = rv0Var.iterator();
                ms2Var.h0 = ks2Var;
                ms2Var.i0 = rv0Var;
                ms2Var.j0 = it;
                ms2Var.k0 = z;
                ms2Var.m0 = 1;
                objB = it.b(ms2Var);
                if (objB != jm1Var) {
                }
            } else if (i2 == 1) {
                z = ms2Var.k0;
                zf0Var = ms2Var.j0;
                rv0Var = ms2Var.i0;
                ks2Var2 = ms2Var.h0;
                x32.R(obj);
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = ms2Var.k0;
                zf0Var = ms2Var.j0;
                rv0Var = ms2Var.i0;
                ks2Var2 = ms2Var.h0;
                x32.R(obj);
                it = zf0Var;
                ks2Var = ks2Var2;
                ms2Var.h0 = ks2Var;
                ms2Var.i0 = rv0Var;
                ms2Var.j0 = it;
                ms2Var.k0 = z;
                ms2Var.m0 = 1;
                objB = it.b(ms2Var);
                if (objB != jm1Var) {
                    return jm1Var;
                }
                ks2Var2 = ks2Var;
                zf0Var = it;
                obj = objB;
                if (((Boolean) obj).booleanValue()) {
                    if (z) {
                        rv0Var.j(null);
                    }
                    return dj9.a;
                }
                Object objC = zf0Var.c();
                ms2Var.h0 = ks2Var2;
                ms2Var.i0 = rv0Var;
                ms2Var.j0 = zf0Var;
                ms2Var.k0 = z;
                ms2Var.m0 = 2;
            }
        } finally {
        }
    }

    public static w83 z(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        List listL = ge2.X;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            qi0.p("cipherSuite == null");
            return null;
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            ju1.q("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        g21 g21VarM = g21.b.m(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            qi0.p("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            ju1.q("tlsVersion == NONE");
            return null;
        }
        bb9 bb9VarC = un9.c(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
        }
        List listL2 = peerCertificates != null ? zn9.l(Arrays.copyOf(peerCertificates, peerCertificates.length)) : listL;
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listL = zn9.l(Arrays.copyOf(localCertificates, localCertificates.length));
        }
        return new w83(bb9VarC, g21VarM, listL, new v83(listL2, (byte) 0));
    }

    public li5 v(oi5 oi5Var) {
        ByteBuffer byteBuffer = oi5Var.i0;
        byteBuffer.getClass();
        w02.A(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return w(oi5Var, byteBuffer);
    }

    public abstract li5 w(oi5 oi5Var, ByteBuffer byteBuffer);
}
