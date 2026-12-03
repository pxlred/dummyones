package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class zl8 {
    public static hl3 a;
    public static hl3 b;
    public static hl3 c;
    public static hl3 d;

    public static final void a(final String str, final h13 h13Var, final ll5 ll5Var, boolean z, final b89 b89Var, final v13 v13Var, final v13 v13Var2, final boolean z2, final k54 k54Var, i54 i54Var, final boolean z3, final int i, int i2, final p08 p08Var, final r49 r49Var, lf1 lf1Var, final int i3, final int i4) {
        int i5;
        boolean z4;
        final boolean z5;
        final i54 i54Var2;
        final int i6;
        i54 i54Var3;
        boolean z6;
        w57 w57Var = n69.q0;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-154966360);
        if ((i3 & 6) == 0) {
            i5 = (b33Var.g(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= b33Var.i(h13Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= b33Var.g(ll5Var) ? 256 : 128;
        }
        int i7 = i5 | 3072;
        if ((i3 & 24576) == 0) {
            i7 |= b33Var.h(false) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i7 |= b33Var.g(b89Var) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i7 |= b33Var.i(v13Var) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i7 |= b33Var.i(v13Var2) ? 8388608 : 4194304;
        }
        int i8 = i7 | 100663296;
        if ((i3 & 805306368) == 0) {
            i8 |= b33Var.i(null) ? 536870912 : 268435456;
        }
        int i9 = i4 | 438;
        if ((i4 & 3072) == 0) {
            i9 |= b33Var.h(z2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i9 |= b33Var.g(w57Var) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i9 |= b33Var.g(k54Var) ? 131072 : 65536;
        }
        int i10 = i9 | 1572864;
        if ((i4 & 12582912) == 0) {
            z4 = z3;
            i10 |= b33Var.h(z4) ? 8388608 : 4194304;
        } else {
            z4 = z3;
        }
        if ((i4 & 100663296) == 0) {
            i10 |= b33Var.e(i) ? 67108864 : 33554432;
        }
        final int i11 = 1;
        if (b33Var.S(i8 & 1, ((i8 & 306783379) == 306783378 && ((i10 | 805306368) & 306783379) == 306783378 && (((6 | (b33Var.g(p08Var) ? ' ' : (char) 16)) | (b33Var.g(r49Var) ? 256 : 128)) & 147) == 146) ? false : true)) {
            b33Var.X();
            if ((i3 & 1) == 0 || b33Var.B()) {
                i54Var3 = i54.c;
                z6 = true;
            } else {
                b33Var.V();
                z6 = z;
                i54Var3 = i54Var;
                i11 = i2;
            }
            b33Var.r();
            b33Var.b0(488158419);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            final aq5 aq5Var = (aq5) objP;
            b33Var.q(false);
            b33Var.b0(1401225826);
            long jB = b89Var.b();
            if (jB == 16) {
                jB = r49Var.e(z6, z2, ((Boolean) o42.M(aq5Var, b33Var, 0).getValue()).booleanValue());
            }
            long j = jB;
            b33Var.q(false);
            final b89 b89VarD = b89Var.d(new b89(j, 0L, null, null, 0L, null, 0, 0L, null, 16777214));
            final boolean z7 = z6;
            final i54 i54Var4 = i54Var3;
            final boolean z8 = z4;
            st3.d(u79.a.a(r49Var.k), rw.Y(1459735400, new v13() { // from class: h59
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    w57 w57Var2 = n69.q0;
                    lf1 lf1Var2 = (lf1) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    b33 b33Var2 = (b33) lf1Var2;
                    if (b33Var2.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                        String strF = aq8.f(R.string.default_error_message, b33Var2);
                        ll5 ll5VarB = ll5Var;
                        final boolean z9 = z2;
                        if (z9) {
                            ll5VarB = nw7.b(ll5VarB, false, new ub8(strF, (byte) 11));
                        }
                        ll5 ll5VarA = l68.a(ll5VarB, 280.0f, 56.0f);
                        final r49 r49Var2 = r49Var;
                        nb8 nb8Var = new nb8(z9 ? r49Var2.j : r49Var2.i);
                        final String str2 = str;
                        final boolean z10 = z7;
                        final boolean z11 = z8;
                        final aq5 aq5Var2 = aq5Var;
                        final v13 v13Var3 = v13Var;
                        final v13 v13Var4 = v13Var2;
                        final p08 p08Var2 = p08Var;
                        s55.c(str2, h13Var, ll5VarA, z10, false, b89VarD, k54Var, i54Var4, z11, i, i11 ? 1 : 0, w57Var2, null, aq5Var2, nb8Var, rw.Y(1451491557, new x13() { // from class: j59
                            @Override // defpackage.x13
                            public final Object d(Object obj3, Object obj4, Object obj5) {
                                v13 v13Var5 = (v13) obj3;
                                lf1 lf1Var3 = (lf1) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= ((b33) lf1Var3).i(v13Var5) ? 4 : 2;
                                }
                                b33 b33Var3 = (b33) lf1Var3;
                                if (b33Var3.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    s57.N0.i(str2, v13Var5, z10, z11, aq5Var2, z9, v13Var3, v13Var4, p08Var2, r49Var2, null, null, b33Var3, (iIntValue2 << 3) & 112);
                                } else {
                                    b33Var3.V();
                                }
                                return dj9.a;
                            }
                        }, b33Var2), b33Var2, 0, 196608, 4096);
                    } else {
                        b33Var2.V();
                    }
                    return dj9.a;
                }
            }, b33Var), b33Var, 56);
            i54Var2 = i54Var4;
            z5 = z7;
            i6 = i11;
        } else {
            b33Var.V();
            z5 = z;
            i54Var2 = i54Var;
            i6 = i2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: i59
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(i3 | 1);
                    int iT02 = o42.t0(i4);
                    String str2 = str;
                    h13 h13Var2 = h13Var;
                    ll5 ll5Var2 = ll5Var;
                    boolean z9 = z5;
                    b89 b89Var2 = b89Var;
                    v13 v13Var3 = v13Var;
                    v13 v13Var4 = v13Var2;
                    boolean z10 = z2;
                    k54 k54Var2 = k54Var;
                    i54 i54Var5 = i54Var2;
                    boolean z11 = z3;
                    int i12 = i;
                    boolean z12 = i6;
                    p08 p08Var2 = p08Var;
                    r49 r49Var2 = r49Var;
                    zl8.a(str2, h13Var2, ll5Var2, z9, b89Var2, v13Var3, v13Var4, z10, k54Var2, i54Var5, z11, i12, z12 ? 1 : 0, p08Var2, r49Var2, (lf1) obj, iT0, iT02);
                    return dj9.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0050 A[EXC_TOP_SPLITTER, PHI: r0
      0x0050: PHI (r0v4 java.io.File) = (r0v3 java.io.File), (r0v20 java.io.File) binds: [B:6:0x0037, B:11:0x004c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static am8 b(Context context, mr6 mr6Var, String str) throws IOException {
        Object tg7Var;
        Bitmap bitmap;
        Object tg7Var2;
        context.getClass();
        mr6Var.getClass();
        str.getClass();
        File file = new File(mr6Var.a, "sticker");
        file.mkdirs();
        File file2 = new File(context.getFilesDir(), "poster_stickers");
        file2.mkdirs();
        File file3 = new File(file2, str.concat(".orig.png"));
        if (!file3.isFile()) {
            file3 = null;
        }
        if (file3 == null) {
            file3 = new File(file2, str.concat(".orig.jpg"));
            if (!file3.isFile()) {
                file3 = null;
            }
            if (file3 == null) {
                bitmap = null;
            } else {
                try {
                    String absolutePath = file3.getAbsolutePath();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inMutable = false;
                    tg7Var = BitmapFactory.decodeFile(absolutePath, options);
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (tg7Var instanceof tg7) {
                    tg7Var = null;
                }
                bitmap = (Bitmap) tg7Var;
            }
        }
        if (bitmap != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "current.png"));
                try {
                    boolean zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    tg7Var2 = Boolean.valueOf(zCompress);
                } finally {
                }
            } catch (Throwable th2) {
                tg7Var2 = new tg7(th2);
            }
            if (tg7Var2 instanceof tg7) {
                tg7Var2 = null;
            }
            if (((Boolean) tg7Var2) != null) {
                hm8 hm8VarK0 = rr5.k0(new File(rr5.H(context), str.concat(".mask")));
                if (hm8VarK0 != null) {
                    rr5.z0(new File(file, "current.mask"), hm8VarK0);
                }
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                ge2 ge2Var = ge2.X;
                am8 am8Var = new am8(applicationContext, file, ge2Var, ge2Var, str, false);
                am8Var.b();
                return am8Var;
            }
        }
        return null;
    }

    public static final hl3 c() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Tab", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(21.0f, 3.0f, 3.0f, 3.0f);
        w86VarG.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarG.n(14.0f);
        w86VarG.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarG.g(18.0f);
        w86VarG.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarG.h(23.0f, 5.0f);
        w86VarG.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        u06.y(w86VarG, 20.0f, 19.0f, 4.0f, 19.0f);
        w86VarG.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86VarG.h(3.0f, 6.0f);
        w86VarG.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarG.g(9.0f);
        w86VarG.n(3.0f);
        w86VarG.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86VarG.g(7.0f);
        w86VarG.n(9.0f);
        w86VarG.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 d() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.ThumbUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(13.12f, 2.06f, 7.58f, 7.6f);
        w86VarG.e(-0.37f, 0.37f, -0.58f, 0.88f, -0.58f, 1.41f);
        w86VarG.m(19.0f);
        w86VarG.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarG.g(9.0f);
        w86VarG.e(0.8f, 0.0f, 1.52f, -0.48f, 1.84f, -1.21f);
        w86VarG.i(3.26f, -7.61f);
        w86VarG.d(23.94f, 10.2f, 22.49f, 8.0f, 20.34f, 8.0f);
        w86VarG.g(-5.65f);
        w86VarG.i(0.95f, -4.58f);
        w86VarG.e(0.1f, -0.5f, -0.05f, -1.01f, -0.41f, -1.37f);
        w86VarG.e(-0.59f, -0.58f, -1.53f, -0.58f, -2.11f, 0.01f);
        w86VarG.c();
        w86VarG.j(3.0f, 21.0f);
        w86VarG.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarG.n(-8.0f);
        w86VarG.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarG.l(-2.0f, 0.9f, -2.0f, 2.0f);
        w86VarG.n(8.0f);
        w86VarG.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 e() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.UploadFile", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarE = um2.e(19.41f, 7.41f, -4.83f, -4.83f);
        w86VarE.d(14.21f, 2.21f, 13.7f, 2.0f, 13.17f, 2.0f);
        w86VarE.f(6.0f);
        w86VarE.d(4.9f, 2.0f, 4.01f, 2.9f, 4.01f, 4.0f);
        w86VarE.h(4.0f, 20.0f);
        w86VarE.e(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        w86VarE.f(18.0f);
        w86VarE.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarE.m(8.83f);
        w86VarE.d(20.0f, 8.3f, 19.79f, 7.79f, 19.41f, 7.41f);
        w86VarE.c();
        w86VarE.j(14.8f, 15.0f);
        w86VarE.f(13.0f);
        w86VarE.n(3.0f);
        w86VarE.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarE.l(-1.0f, -0.45f, -1.0f, -1.0f);
        w86VarE.n(-3.0f);
        w86VarE.f(9.21f);
        w86VarE.e(-0.45f, 0.0f, -0.67f, -0.54f, -0.35f, -0.85f);
        w86VarE.i(2.8f, -2.79f);
        w86VarE.e(0.2f, -0.19f, 0.51f, -0.19f, 0.71f, 0.0f);
        w86VarE.i(2.79f, 2.79f);
        w86VarE.d(15.46f, 14.46f, 15.24f, 15.0f, 14.8f, 15.0f);
        w86VarE.c();
        w86VarE.j(14.0f, 9.0f);
        w86VarE.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86VarE.m(3.5f);
        w86VarE.h(18.5f, 9.0f);
        w86VarE.f(14.0f);
        w86VarE.c();
        gl3.c(gl3Var, w86VarE.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 f() {
        hl3 hl3Var = d;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Videocam", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(17.0f, 10.5f);
        w86Var.m(7.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.f(4.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(10.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(12.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.n(-3.5f);
        w86Var.i(2.29f, 2.29f);
        w86Var.e(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        w86Var.m(8.91f);
        w86Var.e(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        w86Var.h(17.0f, 10.5f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        d = hl3VarD;
        return hl3VarD;
    }

    public static ky9 g(int i, Context context) {
        Object tg7Var;
        iy9 iy9Var;
        gy9 gy9Var;
        jy9 jy9Var;
        context.getClass();
        List list = ky9.q;
        int i2 = 0;
        hy9 hy9Var = null;
        String string = context.getApplicationContext().getSharedPreferences("widget_settings", 0).getString("w_" + i, null);
        if (string == null || string.length() == 0) {
            return new ky9();
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            ky9 ky9Var = new ky9();
            String strOptString = jSONObject.optString("style");
            iy9 iy9Var2 = iy9.X;
            iy9[] iy9VarArrValues = iy9.values();
            int length = iy9VarArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    iy9Var = null;
                    break;
                }
                iy9Var = iy9VarArrValues[i3];
                if (tt3.o0(iy9Var.name(), strOptString)) {
                    break;
                }
                i3++;
            }
            iy9 iy9Var3 = iy9Var == null ? iy9Var2 : iy9Var;
            Integer numValueOf = jSONObject.isNull("accent") ? null : Integer.valueOf(jSONObject.optInt("accent"));
            int iB = v62.B(jSONObject.optInt("opacity", ky9Var.c), 30, 100);
            int iB2 = v62.B(jSONObject.optInt("shine", ky9Var.d), 0, 100);
            int iB3 = v62.B(jSONObject.optInt("thickness", ky9Var.e), 0, 100);
            int iB4 = v62.B(jSONObject.optInt("corners", ky9Var.f), 0, 100);
            int iB5 = v62.B(jSONObject.optInt("frost", ky9Var.g), 0, 100);
            String strOptString2 = jSONObject.optString("coverShape");
            gy9 gy9Var2 = ky9Var.h;
            gy9[] gy9VarArrValues = gy9.values();
            int length2 = gy9VarArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length2) {
                    gy9Var = null;
                    break;
                }
                gy9Var = gy9VarArrValues[i4];
                if (tt3.o0(gy9Var.name(), strOptString2)) {
                    break;
                }
                i4++;
            }
            gy9 gy9Var3 = gy9Var == null ? gy9Var2 : gy9Var;
            String strOptString3 = jSONObject.optString("textSize");
            jy9 jy9Var2 = ky9Var.i;
            jy9[] jy9VarArrValues = jy9.values();
            int length3 = jy9VarArrValues.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length3) {
                    jy9Var = null;
                    break;
                }
                jy9Var = jy9VarArrValues[i5];
                if (tt3.o0(jy9Var.name(), strOptString3)) {
                    break;
                }
                i5++;
            }
            jy9 jy9Var3 = jy9Var == null ? jy9Var2 : jy9Var;
            String strOptString4 = jSONObject.optString("playButton");
            hy9 hy9Var2 = ky9Var.j;
            hy9[] hy9VarArrValues = hy9.values();
            int length4 = hy9VarArrValues.length;
            while (true) {
                if (i2 >= length4) {
                    break;
                }
                hy9 hy9Var3 = hy9VarArrValues[i2];
                if (tt3.o0(hy9Var3.name(), strOptString4)) {
                    hy9Var = hy9Var3;
                    break;
                }
                i2++;
            }
            tg7Var = new ky9(iy9Var3, numValueOf, iB, iB2, iB3, iB4, iB5, gy9Var3, jy9Var3, hy9Var == null ? hy9Var2 : hy9Var, jSONObject.optBoolean("showCover", true), jSONObject.optBoolean("showProgress", true), jSONObject.optBoolean("showTime", true), jSONObject.optBoolean("showLike", true), jSONObject.optBoolean("showPrevNext", true), jSONObject.optBoolean("showStreak", true));
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Object ky9Var2 = new ky9();
        if (tg7Var instanceof tg7) {
            tg7Var = ky9Var2;
        }
        return (ky9) tg7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [h13] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [kl5] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [kl5] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static final void h(b02 b02Var, Object obj, h13 h13Var) {
        go0 go0Var;
        if (!((kl5) b02Var).X.r0) {
            gq3.b("visitAncestors called on an unattached node");
        }
        kl5 kl5Var = ((kl5) b02Var).X.i0;
        p74 p74VarA0 = eh9.A0(b02Var);
        while (p74VarA0 != null) {
            if ((((kl5) p74VarA0.J0.g).h0 & 262144) != 0) {
                while (kl5Var != null) {
                    if ((kl5Var.Z & 262144) != 0) {
                        c02 c02VarT0 = kl5Var;
                        ?? dr5Var = 0;
                        while (c02VarT0 != 0) {
                            if (c02VarT0 instanceof of9) {
                                of9 of9Var = (of9) c02VarT0;
                                if (!(obj.equals(of9Var.E()) ? ((Boolean) h13Var.b(of9Var)).booleanValue() : true)) {
                                    return;
                                }
                            } else if ((c02VarT0.Z & 262144) != 0 && (c02VarT0 instanceof c02)) {
                                kl5 kl5Var2 = c02VarT0.t0;
                                int i = 0;
                                c02VarT0 = c02VarT0;
                                dr5Var = dr5Var;
                                while (kl5Var2 != null) {
                                    if ((kl5Var2.Z & 262144) != 0) {
                                        i++;
                                        dr5Var = dr5Var;
                                        if (i == 1) {
                                            c02VarT0 = kl5Var2;
                                        } else {
                                            if (dr5Var == 0) {
                                                dr5Var = new dr5(new kl5[16]);
                                            }
                                            if (c02VarT0 != 0) {
                                                dr5Var.b(c02VarT0);
                                                c02VarT0 = 0;
                                            }
                                            dr5Var.b(kl5Var2);
                                        }
                                    }
                                    kl5Var2 = kl5Var2.j0;
                                    c02VarT0 = c02VarT0;
                                    dr5Var = dr5Var;
                                }
                                if (i == 1) {
                                }
                            }
                            c02VarT0 = eh9.t0(dr5Var);
                        }
                    }
                    kl5Var = kl5Var.i0;
                }
            }
            p74VarA0 = p74VarA0.u();
            kl5Var = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [b02, java.lang.Object, of9] */
    /* JADX WARN: Type inference failed for: r11v0, types: [h13] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [kl5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [kl5] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final void i(of9 of9Var, h13 h13Var) {
        go0 go0Var;
        kl5 kl5Var = (kl5) of9Var;
        if (!kl5Var.X.r0) {
            gq3.b("visitAncestors called on an unattached node");
        }
        kl5 kl5Var2 = kl5Var.X.i0;
        p74 p74VarA0 = eh9.A0(of9Var);
        while (p74VarA0 != null) {
            if ((((kl5) p74VarA0.J0.g).h0 & 262144) != 0) {
                while (kl5Var2 != null) {
                    if ((kl5Var2.Z & 262144) != 0) {
                        c02 c02VarT0 = kl5Var2;
                        ?? dr5Var = 0;
                        while (c02VarT0 != 0) {
                            boolean zBooleanValue = true;
                            if (c02VarT0 instanceof of9) {
                                of9 of9Var2 = (of9) c02VarT0;
                                if (tt3.o0(of9Var.E(), of9Var2.E()) && of9Var.getClass() == of9Var2.getClass()) {
                                    zBooleanValue = ((Boolean) h13Var.b(of9Var2)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else if ((c02VarT0.Z & 262144) != 0 && (c02VarT0 instanceof c02)) {
                                kl5 kl5Var3 = c02VarT0.t0;
                                int i = 0;
                                c02VarT0 = c02VarT0;
                                dr5Var = dr5Var;
                                while (kl5Var3 != null) {
                                    if ((kl5Var3.Z & 262144) != 0) {
                                        i++;
                                        dr5Var = dr5Var;
                                        if (i == 1) {
                                            c02VarT0 = kl5Var3;
                                        } else {
                                            if (dr5Var == 0) {
                                                dr5Var = new dr5(new kl5[16]);
                                            }
                                            if (c02VarT0 != 0) {
                                                dr5Var.b(c02VarT0);
                                                c02VarT0 = 0;
                                            }
                                            dr5Var.b(kl5Var3);
                                        }
                                    }
                                    kl5Var3 = kl5Var3.j0;
                                    c02VarT0 = c02VarT0;
                                    dr5Var = dr5Var;
                                }
                                if (i == 1) {
                                }
                            }
                            c02VarT0 = eh9.t0(dr5Var);
                        }
                    }
                    kl5Var2 = kl5Var2.i0;
                }
            }
            p74VarA0 = p74VarA0.u();
            kl5Var2 = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [h13] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [kl5] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void j(kl5 kl5Var, String str, h13 h13Var) {
        if (!kl5Var.X.r0) {
            gq3.b("visitSubtreeIf called on an unattached node");
        }
        dr5 dr5Var = new dr5(new kl5[16]);
        kl5 kl5Var2 = kl5Var.X;
        kl5 kl5Var3 = kl5Var2.j0;
        if (kl5Var3 == null) {
            eh9.N(dr5Var, kl5Var2);
        } else {
            dr5Var.b(kl5Var3);
        }
        while (true) {
            int i = dr5Var.Z;
            if (i == 0) {
                return;
            }
            kl5 kl5Var4 = (kl5) dr5Var.k(i - 1);
            if ((kl5Var4.h0 & 262144) != 0) {
                for (kl5 kl5Var5 = kl5Var4; kl5Var5 != null && kl5Var5.r0; kl5Var5 = kl5Var5.j0) {
                    if ((kl5Var5.Z & 262144) != 0) {
                        c02 c02VarT0 = kl5Var5;
                        ?? dr5Var2 = 0;
                        while (c02VarT0 != 0) {
                            if (c02VarT0 instanceof of9) {
                                of9 of9Var = (of9) c02VarT0;
                                nf9 nf9Var = str.equals(of9Var.E()) ? (nf9) h13Var.b(of9Var) : nf9.X;
                                if (nf9Var == nf9.Z) {
                                    return;
                                }
                                if (nf9Var == nf9.Y) {
                                    break;
                                }
                            } else if ((c02VarT0.Z & 262144) != 0 && (c02VarT0 instanceof c02)) {
                                kl5 kl5Var6 = c02VarT0.t0;
                                int i2 = 0;
                                c02VarT0 = c02VarT0;
                                dr5Var2 = dr5Var2;
                                while (kl5Var6 != null) {
                                    if ((kl5Var6.Z & 262144) != 0) {
                                        i2++;
                                        dr5Var2 = dr5Var2;
                                        if (i2 == 1) {
                                            c02VarT0 = kl5Var6;
                                        } else {
                                            if (dr5Var2 == 0) {
                                                dr5Var2 = new dr5(new kl5[16]);
                                            }
                                            if (c02VarT0 != 0) {
                                                dr5Var2.b(c02VarT0);
                                                c02VarT0 = 0;
                                            }
                                            dr5Var2.b(kl5Var6);
                                        }
                                    }
                                    kl5Var6 = kl5Var6.j0;
                                    c02VarT0 = c02VarT0;
                                    dr5Var2 = dr5Var2;
                                }
                                if (i2 == 1) {
                                }
                            }
                            c02VarT0 = eh9.t0(dr5Var2);
                        }
                    }
                }
            }
            eh9.N(dr5Var, kl5Var4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, of9] */
    /* JADX WARN: Type inference failed for: r13v0, types: [h13] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [kl5] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [kl5] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [dr5] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final void k(of9 of9Var, h13 h13Var) {
        kl5 kl5Var = (kl5) of9Var;
        if (!kl5Var.X.r0) {
            gq3.b("visitSubtreeIf called on an unattached node");
        }
        dr5 dr5Var = new dr5(new kl5[16]);
        kl5 kl5Var2 = kl5Var.X;
        kl5 kl5Var3 = kl5Var2.j0;
        if (kl5Var3 == null) {
            eh9.N(dr5Var, kl5Var2);
        } else {
            dr5Var.b(kl5Var3);
        }
        while (true) {
            int i = dr5Var.Z;
            if (i == 0) {
                return;
            }
            kl5 kl5Var4 = (kl5) dr5Var.k(i - 1);
            if ((kl5Var4.h0 & 262144) != 0) {
                for (kl5 kl5Var5 = kl5Var4; kl5Var5 != null && kl5Var5.r0; kl5Var5 = kl5Var5.j0) {
                    if ((kl5Var5.Z & 262144) != 0) {
                        c02 c02VarT0 = kl5Var5;
                        ?? dr5Var2 = 0;
                        while (c02VarT0 != 0) {
                            if (c02VarT0 instanceof of9) {
                                of9 of9Var2 = (of9) c02VarT0;
                                nf9 nf9Var = (tt3.o0(of9Var.E(), of9Var2.E()) && of9Var.getClass() == of9Var2.getClass()) ? (nf9) h13Var.b(of9Var2) : nf9.X;
                                if (nf9Var == nf9.Z) {
                                    return;
                                }
                                if (nf9Var == nf9.Y) {
                                    break;
                                }
                            } else if ((c02VarT0.Z & 262144) != 0 && (c02VarT0 instanceof c02)) {
                                kl5 kl5Var6 = c02VarT0.t0;
                                int i2 = 0;
                                c02VarT0 = c02VarT0;
                                dr5Var2 = dr5Var2;
                                while (kl5Var6 != null) {
                                    if ((kl5Var6.Z & 262144) != 0) {
                                        i2++;
                                        dr5Var2 = dr5Var2;
                                        if (i2 == 1) {
                                            c02VarT0 = kl5Var6;
                                        } else {
                                            if (dr5Var2 == 0) {
                                                dr5Var2 = new dr5(new kl5[16]);
                                            }
                                            if (c02VarT0 != 0) {
                                                dr5Var2.b(c02VarT0);
                                                c02VarT0 = 0;
                                            }
                                            dr5Var2.b(kl5Var6);
                                        }
                                    }
                                    kl5Var6 = kl5Var6.j0;
                                    c02VarT0 = c02VarT0;
                                    dr5Var2 = dr5Var2;
                                }
                                if (i2 == 1) {
                                }
                            }
                            c02VarT0 = eh9.t0(dr5Var2);
                        }
                    }
                }
            }
            eh9.N(dr5Var, kl5Var4);
        }
    }
}
