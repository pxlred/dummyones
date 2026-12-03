package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.view.MotionEvent;
import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.auvalys.music.feature.lockscreen.LockScreenActivity;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class e32 {
    public static hl3 a = null;
    public static hl3 b = null;
    public static hl3 c = null;
    public static nx4 d = null;
    public static WeakReference e = null;
    public static hl3 f = null;
    public static volatile float g = Float.NaN;
    public static volatile float h = Float.NaN;
    public static volatile long i;
    public static volatile boolean j;
    public static hl3 k;
    public static hl3 l;

    public static boolean A(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }

    public static boolean B(v86 v86Var) {
        return !zp8.F(v86Var.b(), ".class", true);
    }

    public static final CharSequence C(CharSequence charSequence, int i2) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i2 != -1) {
                int i3 = i2 - 30;
                int i4 = i2 + 30;
                String str = i3 <= 0 ? "" : ".....";
                String str2 = i4 >= charSequence.length() ? "" : ".....";
                StringBuilder sb = new StringBuilder(str);
                if (i3 < 0) {
                    i3 = 0;
                }
                int length = charSequence.length();
                if (i4 > length) {
                    i4 = length;
                }
                sb.append(charSequence.subSequence(i3, i4).toString());
                sb.append(str2);
                return sb.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static final String D(Number number, String str) {
        StringBuilder sb = new StringBuilder("Unexpected special floating-point value ");
        sb.append(number);
        return u06.s(sb, str != null ? u06.n(" with key ", str, ". ") : ". ", "By default, non-finite floating point values are prohibited because they do not conform JSON specification.");
    }

    public static o97 E(m87 m87Var) {
        m87Var.getClass();
        return new o97(m87Var, (int[]) q65.h0(m87Var, o97.b));
    }

    public static void F(Context context) {
        LockScreenActivity lockScreenActivity;
        LockScreenActivity lockScreenActivity2;
        el2 el2Var = vh6.a;
        el2 el2Var2 = vh6.a;
        boolean zCanDrawOverlays = false;
        if (el2Var2 != null && el2Var2.s() && el2Var2.a() != null && el2Var2.i() != 1 && el2Var2.i() != 4) {
            AudioManager audioManager = (AudioManager) context.getSystemService(AudioManager.class);
            int mode = audioManager != null ? audioManager.getMode() : 0;
            if (mode != 1 && mode != 2 && mode != 3) {
                try {
                    zCanDrawOverlays = Settings.canDrawOverlays(context);
                } catch (RuntimeException unused) {
                }
            }
        }
        if (!zCanDrawOverlays) {
            WeakReference weakReference = e;
            if (weakReference != null && (lockScreenActivity2 = (LockScreenActivity) weakReference.get()) != null && !lockScreenActivity2.isFinishing()) {
                lockScreenActivity2.finish();
            }
            e = null;
            return;
        }
        WeakReference weakReference2 = e;
        if (weakReference2 == null || (lockScreenActivity = (LockScreenActivity) weakReference2.get()) == null || lockScreenActivity.isFinishing()) {
            Intent intentAddFlags = new Intent(context, (Class<?>) LockScreenActivity.class).addFlags(276889600);
            intentAddFlags.getClass();
            try {
                context.startActivity(intentAddFlags);
            } catch (RuntimeException e2) {
                Log.w("AuvalysLock", "could not start the lock-screen page", e2);
            }
        }
    }

    public static float G(zz7 zz7Var) {
        zz7Var.getClass();
        int iOrdinal = zz7Var.ordinal();
        if (iOrdinal == 0) {
            return 0.0f;
        }
        if (iOrdinal == 1) {
            return 0.55f;
        }
        if (iOrdinal == 2) {
            return 0.68f;
        }
        k91.d();
        return 0.0f;
    }

    public static final on7 H(lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.b0(1967007413);
        Object[] objArr = new Object[0];
        Object objP = b33Var.P();
        if (objP == kf1.a) {
            objP = new e87((byte) 22);
            b33Var.k0(objP);
        }
        on7 on7Var = (on7) f72.V(objArr, on7.i0, (f13) objP, b33Var, 384);
        on7Var.Z = (qn7) b33Var.k(sn7.a);
        b33Var.q(false);
        return on7Var;
    }

    public static void I(c43 c43Var, Gainmap gainmap, int i2) {
        int i3 = gainmap.getGainmapContents().getConfig() == Bitmap.Config.ALPHA_8 ? 1 : 0;
        float[] gamma = gainmap.getGamma();
        int i4 = (gamma[0] == 1.0f && gamma[1] == 1.0f && gamma[2] == 1.0f) ? 1 : 0;
        int i5 = (g(gamma) && g(gainmap.getRatioMax()) && g(gainmap.getRatioMin())) ? 1 : 0;
        c43Var.g(i3, e(i2, "uGainmapIsAlpha"));
        c43Var.g(i4, e(i2, "uNoGamma"));
        c43Var.g(i5, e(i2, "uSingleChannel"));
        String strE = e(i2, "uLogRatioMin");
        float[] ratioMin = gainmap.getRatioMin();
        c43Var.f(strE, new float[]{(float) Math.log(ratioMin[0]), (float) Math.log(ratioMin[1]), (float) Math.log(ratioMin[2])});
        String strE2 = e(i2, "uLogRatioMax");
        float[] ratioMax = gainmap.getRatioMax();
        c43Var.f(strE2, new float[]{(float) Math.log(ratioMax[0]), (float) Math.log(ratioMax[1]), (float) Math.log(ratioMax[2])});
        c43Var.f(e(i2, "uEpsilonSdr"), gainmap.getEpsilonSdr());
        c43Var.f(e(i2, "uEpsilonHdr"), gainmap.getEpsilonHdr());
        c43Var.f(e(i2, "uGainmapGamma"), gamma);
        c43Var.e(e(i2, "uDisplayRatioHdr"), gainmap.getDisplayRatioForFullHdr());
        c43Var.e(e(i2, "uDisplayRatioSdr"), gainmap.getMinDisplayRatioForHdrTransition());
        k75.r();
    }

    public static double J(double d2, double d3, double d4, double d5, double d6) {
        if (d2 <= d3 || d2 >= d6) {
            return 0.0d;
        }
        if (d2 < d4) {
            return 0.5d - (Math.cos(((d2 - d3) * 3.141592653589793d) / (d4 - d3)) * 0.5d);
        }
        if (d2 <= d5) {
            return 1.0d;
        }
        return (Math.cos(((d2 - d5) * 3.141592653589793d) / (d6 - d5)) * 0.5d) + 0.5d;
    }

    public static final ExtractedText K(h69 h69Var) {
        ExtractedText extractedText = new ExtractedText();
        String str = h69Var.a.Y;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j2 = h69Var.b;
        extractedText.selectionStart = q79.f(j2);
        extractedText.selectionEnd = q79.e(j2);
        extractedText.flags = !rp8.S(h69Var.a.Y, '\n') ? 1 : 0;
        return extractedText;
    }

    public static final void L(jn6 jn6Var, long j2, h13 h13Var, boolean z) {
        MotionEvent motionEventA = jn6Var.a();
        if (motionEventA == null) {
            qi0.n("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = motionEventA.getAction();
        if (z) {
            motionEventA.setAction(3);
        }
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        motionEventA.offsetLocation(-Float.intBitsToFloat(i2), -Float.intBitsToFloat(i3));
        h13Var.b(motionEventA);
        motionEventA.offsetLocation(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
        motionEventA.setAction(action);
    }

    public static float M(zz7 zz7Var, boolean z, boolean z2) {
        zz7Var.getClass();
        int iOrdinal = zz7Var.ordinal();
        if (iOrdinal == 0) {
            return 0.0f;
        }
        if (iOrdinal == 1) {
            if (z) {
                return z2 ? 0.32f : 0.36f;
            }
            return 0.26f;
        }
        if (iOrdinal != 2) {
            k91.d();
            return 0.0f;
        }
        if (z) {
            return z2 ? 0.5f : 0.58f;
        }
        return 0.38f;
    }

    public static int N(u17 u17Var, v17 v17Var, int i2, int[] iArr) {
        int i3;
        int i4;
        iArr.getClass();
        int iOrdinal = v17Var.ordinal();
        if (iOrdinal == 0) {
            i3 = (iArr[r(i2, u17Var.d, u17Var.f)] - iArr[r(i2, u17Var.d, u17Var.e)]) - iArr[r(i2, u17Var.c, u17Var.f)];
            i4 = iArr[r(i2, u17Var.c, u17Var.e)];
        } else if (iOrdinal == 1) {
            i3 = (iArr[r(u17Var.b, i2, u17Var.f)] - iArr[r(u17Var.b, i2, u17Var.e)]) - iArr[r(u17Var.a, i2, u17Var.f)];
            i4 = iArr[r(u17Var.a, i2, u17Var.e)];
        } else {
            if (iOrdinal != 2) {
                k91.d();
                return 0;
            }
            i3 = (iArr[r(u17Var.b, u17Var.d, i2)] - iArr[r(u17Var.b, u17Var.c, i2)]) - iArr[r(u17Var.a, u17Var.d, i2)];
            i4 = iArr[r(u17Var.a, u17Var.c, i2)];
        }
        return i3 + i4;
    }

    public static int O(u17 u17Var, int[] iArr) {
        iArr.getClass();
        u17Var.getClass();
        return ((((((iArr[r(u17Var.b, u17Var.d, u17Var.f)] - iArr[r(u17Var.b, u17Var.d, u17Var.e)]) - iArr[r(u17Var.b, u17Var.c, u17Var.f)]) + iArr[r(u17Var.b, u17Var.c, u17Var.e)]) - iArr[r(u17Var.a, u17Var.d, u17Var.f)]) + iArr[r(u17Var.a, u17Var.d, u17Var.e)]) + iArr[r(u17Var.a, u17Var.c, u17Var.f)]) - iArr[r(u17Var.a, u17Var.c, u17Var.e)];
    }

    public static ll5 P(lf1 lf1Var, ll5 ll5Var) {
        ll5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        Object objP = b33Var.P();
        zh0 zh0Var = kf1.a;
        if (objP == zh0Var) {
            objP = new float[2];
            b33Var.k0(objP);
        }
        float[] fArr = (float[]) objP;
        boolean zI = b33Var.i(fArr);
        Object objP2 = b33Var.P();
        if (zI || objP2 == zh0Var) {
            objP2 = new sv3(fArr, (byte) 4);
            b33Var.k0(objP2);
        }
        ll5 ll5VarF0 = dt1.f0(ll5Var, (h13) objP2);
        boolean zI2 = b33Var.i(fArr);
        Object objP3 = b33Var.P();
        if (zI2 || objP3 == zh0Var) {
            objP3 = new zh(fArr, (byte) 3);
            b33Var.k0(objP3);
        }
        return xt8.b(ll5VarF0, dj9.a, (PointerInputEventHandler) objP3);
    }

    public static float Q(long j2) {
        return (k02.S(((Math.max(p81.h(j2), Math.max(p81.g(j2), p81.e(j2))) - Math.min(p81.h(j2), Math.min(p81.g(j2), p81.e(j2)))) - 0.06f) / 0.29f) * 0.25f) + 0.75f;
    }

    public static final m34 a(tx7 tx7Var) {
        String str = "Value of type '" + tx7Var.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + tx7Var.e() + '\'';
        tx7Var.a();
        return new m34(str, "Use 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(ll5 ll5Var, wb4 wb4Var, x46 x46Var, boolean z, at atVar, lb0 lb0Var, tr2 tr2Var, boolean z2, i46 i46Var, final h13 h13Var, lf1 lf1Var, final int i2, final int i3) {
        ll5 ll5Var2;
        int i4;
        wb4 wb4VarA;
        x46 z46Var;
        int i5;
        boolean z3;
        at atVar2;
        int i6;
        h13 h13Var2;
        b33 b33Var;
        final tr2 tr2Var2;
        final ll5 ll5Var3;
        final wb4 wb4Var2;
        final x46 x46Var2;
        final boolean z4;
        final at atVar3;
        final lb0 lb0Var2;
        final boolean z5;
        final i46 i46Var2;
        zb7 zb7VarU;
        ll5 ll5Var4;
        lb0 lb0Var3;
        int i7;
        tr2 tr2Var3;
        i46 i46VarB;
        boolean z6;
        wb4 wb4Var3;
        x46 x46Var3;
        at atVar4;
        boolean z7;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(53695811);
        int i8 = i3 & 1;
        if (i8 != 0) {
            i4 = i2 | 6;
            ll5Var2 = ll5Var;
        } else if ((i2 & 6) == 0) {
            ll5Var2 = ll5Var;
            i4 = (b33Var2.g(ll5Var2) ? 4 : 2) | i2;
        } else {
            ll5Var2 = ll5Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                wb4VarA = wb4Var;
                int i9 = b33Var2.g(wb4VarA) ? 32 : 16;
                i4 |= i9;
            } else {
                wb4VarA = wb4Var;
            }
            i4 |= i9;
        } else {
            wb4VarA = wb4Var;
        }
        int i10 = i3 & 4;
        if (i10 != 0) {
            i4 |= 384;
        } else {
            if ((i2 & 384) == 0) {
                z46Var = x46Var;
                i4 |= b33Var2.g(z46Var) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    z3 = z;
                    i4 |= b33Var2.h(z3) ? 2048 : 1024;
                }
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        atVar2 = atVar;
                        int i11 = b33Var2.g(atVar2) ? 16384 : 8192;
                        i4 |= i11;
                    } else {
                        atVar2 = atVar;
                    }
                    i4 |= i11;
                } else {
                    atVar2 = atVar;
                }
                int i12 = 196608 | i4;
                if ((1572864 & i2) == 0) {
                    i12 = 720896 | i4;
                }
                i6 = 12582912 | i12;
                if ((100663296 & i2) == 0) {
                    i6 = 46137344 | i12;
                }
                if ((805306368 & i2) == 0) {
                    h13Var2 = h13Var;
                    i6 |= b33Var2.i(h13Var2) ? 536870912 : 268435456;
                } else {
                    h13Var2 = h13Var;
                }
                if (b33Var2.S(i6 & 1, (306783379 & i6) != 306783378)) {
                    b33Var2.X();
                    if ((i2 & 1) == 0 || b33Var2.B()) {
                        ll5 ll5Var5 = i8 != 0 ? il5.b : ll5Var2;
                        if ((i3 & 2) != 0) {
                            i6 &= -113;
                            wb4VarA = yb4.a(0, 3, b33Var2);
                        }
                        if (i10 != 0) {
                            z46Var = new z46(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if ((i3 & 16) != 0) {
                            i6 &= -57345;
                            atVar2 = !z3 ? rw.e : rw.f;
                        }
                        lb0 lb0Var4 = t.v0;
                        jt1 jt1VarA = vf8.a(b33Var2);
                        boolean zG = b33Var2.g(jt1VarA);
                        Object objP = b33Var2.P();
                        if (zG || objP == kf1.a) {
                            objP = new cw1(jt1VarA);
                            b33Var2.k0(objP);
                        }
                        cw1 cw1Var = (cw1) objP;
                        ll5Var4 = ll5Var5;
                        lb0Var3 = lb0Var4;
                        i7 = i6 & (-238551041);
                        tr2Var3 = cw1Var;
                        i46VarB = k46.b(b33Var2);
                        z6 = true;
                        wb4Var3 = wb4VarA;
                        x46Var3 = z46Var;
                        atVar4 = atVar2;
                        z7 = z3;
                    } else {
                        b33Var2.V();
                        if ((i3 & 2) != 0) {
                            i6 &= -113;
                        }
                        if ((i3 & 16) != 0) {
                            i6 &= -57345;
                        }
                        i7 = i6 & (-238551041);
                        lb0Var3 = lb0Var;
                        tr2Var3 = tr2Var;
                        z6 = z2;
                        i46VarB = i46Var;
                        ll5Var4 = ll5Var2;
                        wb4Var3 = wb4VarA;
                        x46Var3 = z46Var;
                        z7 = z3;
                        atVar4 = atVar2;
                    }
                    b33Var2.r();
                    b33Var = b33Var2;
                    d6.c(ll5Var4, wb4Var3, x46Var3, z7, true, tr2Var3, z6, i46VarB, lb0Var3, atVar4, null, null, h13Var2, b33Var, (i7 & 14) | 24576 | (i7 & 112) | (i7 & 896) | (i7 & 7168) | ((i7 >> 3) & 3670016) | ((i7 << 12) & 1879048192), ((i7 >> 12) & 14) | ((i7 >> 18) & 7168), 6400);
                    ll5Var3 = ll5Var4;
                    wb4Var2 = wb4Var3;
                    x46Var2 = x46Var3;
                    z4 = z7;
                    tr2Var2 = tr2Var3;
                    z5 = z6;
                    i46Var2 = i46VarB;
                    lb0Var2 = lb0Var3;
                    atVar3 = atVar4;
                } else {
                    b33Var = b33Var2;
                    b33Var.V();
                    tr2Var2 = tr2Var;
                    ll5Var3 = ll5Var2;
                    wb4Var2 = wb4VarA;
                    x46Var2 = z46Var;
                    z4 = z3;
                    atVar3 = atVar2;
                    lb0Var2 = lb0Var;
                    z5 = z2;
                    i46Var2 = i46Var;
                }
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    zb7VarU.d = new v13() { // from class: i84
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            e32.b(ll5Var3, wb4Var2, x46Var2, z4, atVar3, lb0Var2, tr2Var2, z5, i46Var2, h13Var, (lf1) obj, o42.t0(i2 | 1), i3);
                            return dj9.a;
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 3072;
            z3 = z;
            if ((i2 & 24576) == 0) {
            }
            int i122 = 196608 | i4;
            if ((1572864 & i2) == 0) {
            }
            i6 = 12582912 | i122;
            if ((100663296 & i2) == 0) {
            }
            if ((805306368 & i2) == 0) {
            }
            if (b33Var2.S(i6 & 1, (306783379 & i6) != 306783378)) {
            }
            zb7VarU = b33Var.u();
            if (zb7VarU != null) {
            }
        }
        z46Var = x46Var;
        i5 = i3 & 8;
        if (i5 != 0) {
        }
        z3 = z;
        if ((i2 & 24576) == 0) {
        }
        int i1222 = 196608 | i4;
        if ((1572864 & i2) == 0) {
        }
        i6 = 12582912 | i1222;
        if ((100663296 & i2) == 0) {
        }
        if ((805306368 & i2) == 0) {
        }
        if (b33Var2.S(i6 & 1, (306783379 & i6) != 306783378)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(ll5 ll5Var, wb4 wb4Var, x46 x46Var, xs xsVar, mb0 mb0Var, tr2 tr2Var, boolean z, i46 i46Var, h13 h13Var, lf1 lf1Var, int i2, int i3) {
        ll5 ll5Var2;
        int i4;
        wb4 wb4VarA;
        x46 z46Var;
        xs xsVar2;
        tr2 tr2Var2;
        int i5;
        h13 h13Var2;
        b33 b33Var;
        mb0 mb0Var2;
        ll5 ll5Var3;
        wb4 wb4Var2;
        x46 x46Var2;
        xs xsVar3;
        tr2 tr2Var3;
        boolean z2;
        i46 i46Var2;
        zb7 zb7VarU;
        tr2 tr2Var4;
        ll5 ll5Var4;
        mb0 mb0Var3;
        tr2 tr2Var5;
        i46 i46VarB;
        int i6;
        boolean z3;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1884325601);
        int i7 = i3 & 1;
        if (i7 != 0) {
            i4 = i2 | 6;
            ll5Var2 = ll5Var;
        } else if ((i2 & 6) == 0) {
            ll5Var2 = ll5Var;
            i4 = (b33Var2.g(ll5Var2) ? 4 : 2) | i2;
        } else {
            ll5Var2 = ll5Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                wb4VarA = wb4Var;
                int i8 = b33Var2.g(wb4VarA) ? 32 : 16;
                i4 |= i8;
            } else {
                wb4VarA = wb4Var;
            }
            i4 |= i8;
        } else {
            wb4VarA = wb4Var;
        }
        int i9 = i3 & 4;
        if (i9 == 0) {
            if ((i2 & 384) == 0) {
                z46Var = x46Var;
                i4 |= b33Var2.g(z46Var) ? 256 : 128;
            }
            int i10 = i4 | 3072;
            if ((i2 & 24576) != 0) {
                if ((i3 & 16) == 0) {
                    xsVar2 = xsVar;
                    int i11 = b33Var2.g(xsVar2) ? 16384 : 8192;
                    i10 |= i11;
                } else {
                    xsVar2 = xsVar;
                }
                i10 |= i11;
            } else {
                xsVar2 = xsVar;
            }
            int i12 = i10 | 196608;
            if ((1572864 & i2) != 0) {
                if ((i3 & 64) == 0) {
                    tr2Var2 = tr2Var;
                    int i13 = b33Var2.g(tr2Var2) ? 1048576 : 524288;
                    i12 |= i13;
                } else {
                    tr2Var2 = tr2Var;
                }
                i12 |= i13;
            } else {
                tr2Var2 = tr2Var;
            }
            i5 = 12582912 | i12;
            if ((100663296 & i2) == 0) {
                i5 = 46137344 | i12;
            }
            if ((805306368 & i2) != 0) {
                h13Var2 = h13Var;
                i5 |= b33Var2.i(h13Var2) ? 536870912 : 268435456;
            } else {
                h13Var2 = h13Var;
            }
            if (b33Var2.S(i5 & 1, (306783379 & i5) == 306783378)) {
                b33Var = b33Var2;
                b33Var.V();
                mb0Var2 = mb0Var;
                ll5Var3 = ll5Var2;
                wb4Var2 = wb4VarA;
                x46Var2 = z46Var;
                xsVar3 = xsVar2;
                tr2Var3 = tr2Var2;
                z2 = z;
                i46Var2 = i46Var;
            } else {
                b33Var2.X();
                if ((i2 & 1) == 0 || b33Var2.B()) {
                    ll5 ll5Var5 = i7 != 0 ? il5.b : ll5Var2;
                    if ((i3 & 2) != 0) {
                        i5 &= -113;
                        wb4VarA = yb4.a(0, 3, b33Var2);
                    }
                    if (i9 != 0) {
                        z46Var = new z46(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if ((i3 & 16) != 0) {
                        i5 &= -57345;
                        xsVar2 = rw.c;
                    }
                    mb0 mb0Var4 = t.s0;
                    if ((i3 & 64) != 0) {
                        jt1 jt1VarA = vf8.a(b33Var2);
                        boolean zG = b33Var2.g(jt1VarA);
                        Object objP = b33Var2.P();
                        if (zG || objP == kf1.a) {
                            objP = new cw1(jt1VarA);
                            b33Var2.k0(objP);
                        }
                        tr2Var4 = (cw1) objP;
                        i5 &= -3670017;
                    } else {
                        tr2Var4 = tr2Var2;
                    }
                    ll5Var4 = ll5Var5;
                    mb0Var3 = mb0Var4;
                    tr2Var5 = tr2Var4;
                    i46VarB = k46.b(b33Var2);
                    i6 = i5 & (-234881025);
                    z3 = true;
                } else {
                    b33Var2.V();
                    if ((i3 & 2) != 0) {
                        i5 &= -113;
                    }
                    if ((i3 & 16) != 0) {
                        i5 &= -57345;
                    }
                    if ((i3 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    i6 = i5 & (-234881025);
                    mb0Var3 = mb0Var;
                    z3 = z;
                    i46VarB = i46Var;
                    ll5Var4 = ll5Var2;
                    tr2Var5 = tr2Var2;
                }
                wb4 wb4Var3 = wb4VarA;
                x46 x46Var3 = z46Var;
                xs xsVar4 = xsVar2;
                b33Var2.r();
                int i14 = i6 >> 3;
                b33Var = b33Var2;
                d6.c(ll5Var4, wb4Var3, x46Var3, false, false, tr2Var5, z3, i46VarB, null, null, mb0Var3, xsVar4, h13Var2, b33Var, (i6 & 14) | 24576 | (i6 & 112) | (i6 & 896) | (i6 & 7168) | (458752 & i14) | (i14 & 3670016), ((i6 >> 12) & 112) | ((i6 >> 6) & 896) | ((i6 >> 18) & 7168), 1792);
                ll5Var3 = ll5Var4;
                wb4Var2 = wb4Var3;
                x46Var2 = x46Var3;
                tr2Var3 = tr2Var5;
                z2 = z3;
                i46Var2 = i46VarB;
                mb0Var2 = mb0Var3;
                xsVar3 = xsVar4;
            }
            zb7VarU = b33Var.u();
            if (zb7VarU == null) {
                zb7VarU.d = new ho(ll5Var3, wb4Var2, x46Var2, xsVar3, mb0Var2, tr2Var3, z2, i46Var2, h13Var, i2, i3);
                return;
            }
            return;
        }
        i4 |= 384;
        z46Var = x46Var;
        int i102 = i4 | 3072;
        if ((i2 & 24576) != 0) {
        }
        int i122 = i102 | 196608;
        if ((1572864 & i2) != 0) {
        }
        i5 = 12582912 | i122;
        if ((100663296 & i2) == 0) {
        }
        if ((805306368 & i2) != 0) {
        }
        if (b33Var2.S(i5 & 1, (306783379 & i5) == 306783378)) {
        }
        zb7VarU = b33Var.u();
        if (zb7VarU == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(wp7 wp7Var, f13 f13Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        int i3;
        zq5 zq5Var;
        jh5 jh5Var;
        boolean z;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2020309564);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? b33Var.g(wp7Var) : b33Var.i(wp7Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 16;
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(f13Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= b33Var.i(ce1Var) ? 256 : 128;
        }
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (objP == obj) {
                objP = n62.N(null);
                b33Var.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            jh5 jh5Var2 = (jh5) zq5Var2.getValue();
            if (jh5Var2 == null || (jh5Var2 instanceof ch5) || ((jh5Var2 instanceof eh5) && ((eh5) jh5Var2).e)) {
                b33Var.b0(1665921615);
                Object objP2 = b33Var.P();
                if (objP2 == obj) {
                    objP2 = new q8(zq5Var2, (byte) 27);
                    b33Var.k0(objP2);
                }
                ce1Var.d((h13) objP2, b33Var, Integer.valueOf(((i3 >> 3) & 112) | 6));
                if (jh5Var2 instanceof eh5) {
                    eh5 eh5Var = (eh5) jh5Var2;
                    if (eh5Var.e) {
                        b33Var.b0(1666089263);
                        String str = eh5Var.a;
                        String str2 = eh5Var.b;
                        String str3 = eh5Var.c;
                        boolean z2 = eh5Var.d;
                        Object objP3 = b33Var.P();
                        if (objP3 == obj) {
                            objP3 = new ay3(zq5Var2, b2);
                            b33Var.k0(objP3);
                        }
                        f13 f13Var2 = (f13) objP3;
                        boolean zI = ((i3 & 112) == 32) | b33Var.i(jh5Var2);
                        Object objP4 = b33Var.P();
                        if (zI || objP4 == obj) {
                            objP4 = new tz3(eh5Var, f13Var, (byte) 1);
                            b33Var.k0(objP4);
                        }
                        f13 f13Var3 = (f13) objP4;
                        zq5Var = zq5Var2;
                        jh5Var = jh5Var2;
                        v62.d(str, str2, str3, z2, f13Var2, f13Var3, true, b33Var, 1597440);
                        b33Var.q(false);
                    } else {
                        zq5Var = zq5Var2;
                        jh5Var = jh5Var2;
                        b33Var.b0(1666326630);
                        b33Var.q(false);
                    }
                    if (jh5Var instanceof ch5) {
                        b33Var.b0(1666372138);
                        bq bqVar = wp7Var.a;
                        ch5 ch5Var = (ch5) jh5Var;
                        h13 h13Var = ch5Var.a;
                        boolean z3 = ch5Var.b;
                        Object objP5 = b33Var.P();
                        if (objP5 == obj) {
                            objP5 = new ay3(zq5Var, (byte) 17);
                            b33Var.k0(objP5);
                        }
                        f13 f13Var4 = (f13) objP5;
                        Object objP6 = b33Var.P();
                        if (objP6 == obj) {
                            objP6 = new ay3(zq5Var, (byte) 18);
                            b33Var.k0(objP6);
                        }
                        v62.a(bqVar, h13Var, z3, f13Var4, (f13) objP6, b33Var, 27656, 0);
                        b33Var = b33Var;
                        z = false;
                        b33Var.q(false);
                    } else {
                        z = false;
                        b33Var.b0(1666675814);
                        b33Var.q(false);
                    }
                    b33Var.q(z);
                }
            } else {
                b33Var.b0(1665793120);
                boolean z4 = (i3 & 112) == 32;
                Object objP7 = b33Var.P();
                if (z4 || objP7 == obj) {
                    objP7 = new w40(f13Var, zq5Var2, (byte) 3);
                    b33Var.k0(objP7);
                }
                kz7.l(wp7Var, jh5Var2, (f13) objP7, b33Var, (i3 & 14) | 8);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) wp7Var, f13Var, (Object) ce1Var, i2, (byte) 14);
        }
    }

    public static String e(int i2, String str) {
        return i2 == -1 ? str : u06.k(i2, str);
    }

    public static final c32 f(c32 c32Var, c32 c32Var2, lv7 lv7Var, long j2, fu7 fu7Var) {
        if (fu7Var == null) {
            return o32.Y(c32Var, c32Var2);
        }
        int iCompare = lv7Var.g.compare(Long.valueOf(fu7Var.c), Long.valueOf(j2));
        return iCompare < 0 ? c32.X : iCompare > 0 ? c32.Z : c32.Y;
    }

    public static boolean g(float[] fArr) {
        float f2 = fArr[0];
        float f3 = fArr[1];
        return f2 == f3 && f3 == fArr[2];
    }

    public static int h(u17 u17Var, v17 v17Var, int[] iArr) {
        int i2;
        int i3;
        iArr.getClass();
        int iOrdinal = v17Var.ordinal();
        if (iOrdinal == 0) {
            i2 = (-iArr[r(u17Var.a, u17Var.d, u17Var.f)]) + iArr[r(u17Var.a, u17Var.d, u17Var.e)] + iArr[r(u17Var.a, u17Var.c, u17Var.f)];
            i3 = iArr[r(u17Var.a, u17Var.c, u17Var.e)];
        } else if (iOrdinal == 1) {
            i2 = (-iArr[r(u17Var.b, u17Var.c, u17Var.f)]) + iArr[r(u17Var.b, u17Var.c, u17Var.e)] + iArr[r(u17Var.a, u17Var.c, u17Var.f)];
            i3 = iArr[r(u17Var.a, u17Var.c, u17Var.e)];
        } else {
            if (iOrdinal != 2) {
                k91.d();
                return 0;
            }
            i2 = (-iArr[r(u17Var.b, u17Var.d, u17Var.e)]) + iArr[r(u17Var.b, u17Var.c, u17Var.e)] + iArr[r(u17Var.a, u17Var.d, u17Var.e)];
            i3 = iArr[r(u17Var.a, u17Var.c, u17Var.e)];
        }
        return i2 - i3;
    }

    public static final boolean i(qc7 qc7Var, float f2, float f3) {
        float f4 = qc7Var.a;
        if (f2 > qc7Var.c || f4 > f2) {
            return false;
        }
        return f3 <= qc7Var.d && qc7Var.b <= f3;
    }

    public static boolean j(Gainmap gainmap, Gainmap gainmap2) {
        return gainmap.getGamma() == gainmap2.getGamma() && gainmap.getRatioMax() == gainmap2.getRatioMax() && gainmap.getRatioMin() == gainmap2.getRatioMin() && gainmap.getEpsilonHdr() == gainmap2.getEpsilonHdr() && gainmap.getEpsilonSdr() == gainmap2.getEpsilonSdr() && gainmap.getDisplayRatioForFullHdr() == gainmap2.getDisplayRatioForFullHdr() && gainmap.getMinDisplayRatioForHdrTransition() == gainmap2.getMinDisplayRatioForHdrTransition() && gainmap.getGainmapContents() == gainmap2.getGainmapContents() && gainmap.getGainmapContents().getGenerationId() == gainmap2.getGainmapContents().getGenerationId();
    }

    public static boolean k(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static qb5 l(as1 as1Var, String str, byte[] bArr, Map map) throws Throwable {
        Map map2;
        List list;
        byte[] bArrB;
        hs1 hs1Var;
        kk8 kk8Var = new kk8(as1Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri uri = Uri.parse(str);
        w02.F("The uri must be set.", uri);
        hs1 hs1Var2 = new hs1(uri, 0L, 2, bArr, map, 0L, -1L, null, 1);
        hs1 hs1VarA = hs1Var2;
        int i2 = 0;
        while (true) {
            try {
                fs1 fs1Var = new fs1(kk8Var, hs1VarA);
                byte b2 = 5;
                try {
                    try {
                        bArrB = xh0.b(fs1Var);
                        hs1Var = hs1Var2;
                    } catch (vg3 e2) {
                        e = e2;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    qu4 qu4Var = new qu4(hs1Var, kk8Var.Z, kk8Var.h0, SystemClock.elapsedRealtime(), bArrB.length);
                    ka4 ka4Var = new ka4(bArrB, b2);
                    ka4Var.Z = qu4Var;
                    qb5 qb5Var = new qb5(ka4Var);
                    ao9.f(fs1Var);
                    return qb5Var;
                } catch (vg3 e3) {
                    e = e3;
                    hs1Var2 = hs1Var;
                    int i3 = e.Z;
                    String str2 = null;
                    if ((i3 == 307 || i3 == 308) && i2 < 5 && (map2 = e.h0) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                        str2 = (String) list.get(0);
                    }
                    if (str2 == null) {
                        throw e;
                    }
                    i2++;
                    gs1 gs1VarA = hs1VarA.a();
                    gs1VarA.a = Uri.parse(str2);
                    hs1VarA = gs1VarA.a();
                    ao9.f(fs1Var);
                } catch (Throwable th2) {
                    th = th2;
                    ao9.f(fs1Var);
                    throw th;
                }
                ao9.f(fs1Var);
            } catch (Exception e4) {
                throw new rb5(hs1Var2, kk8Var.Z, kk8Var.X.g(), kk8Var.Y, e4);
            }
        }
    }

    public static final String m(int i2, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        if (i2 >= 0) {
            sb.append("Unexpected JSON token at offset " + i2 + ": ");
        }
        sb.append(str);
        if (str2 != null && !rp8.e0(str2)) {
            sb.append(" at path: ");
            sb.append(str2);
        }
        if (str3 != null && !rp8.e0(str3)) {
            sb.append("\n".concat(str3));
        }
        if (str4 != null) {
            sb.append("\nJSON input: ");
            sb.append(str4);
        }
        return sb.toString();
    }

    public static final float[] n(n92 n92Var, r08 r08Var) {
        float fB = f68.b(n92Var.b()) / 2.0f;
        float[] fArr = new float[4];
        for (int i2 = 0; i2 < 4; i2++) {
            fArr[i2] = fB;
        }
        return fArr;
    }

    public static final hl3 o() {
        hl3 hl3Var = a;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.DirectionsCar", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(18.92f, 6.01f);
        w86VarD.d(18.72f, 5.42f, 18.16f, 5.0f, 17.5f, 5.0f);
        w86VarD.g(-11.0f);
        w86VarD.e(-0.66f, 0.0f, -1.21f, 0.42f, -1.42f, 1.01f);
        w86VarD.i(-1.97f, 5.67f);
        w86VarD.e(-0.07f, 0.21f, -0.11f, 0.43f, -0.11f, 0.66f);
        w86VarD.n(7.16f);
        w86VarD.e(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        w86VarD.k(6.0f, 20.33f, 6.0f, 19.5f);
        w86VarD.h(6.0f, 19.0f);
        w86VarD.g(12.0f);
        w86VarD.n(0.5f);
        w86VarD.e(0.0f, 0.82f, 0.67f, 1.5f, 1.5f, 1.5f);
        w86VarD.e(0.82f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        w86VarD.n(-7.16f);
        w86VarD.e(0.0f, -0.22f, -0.04f, -0.45f, -0.11f, -0.66f);
        w86VarD.i(-1.97f, -5.67f);
        w86VarD.c();
        w86VarD.j(6.5f, 16.0f);
        w86VarD.e(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        w86VarD.k(5.67f, 13.0f, 6.5f, 13.0f);
        w86VarD.l(1.5f, 0.67f, 1.5f, 1.5f);
        w86VarD.k(7.33f, 16.0f, 6.5f, 16.0f);
        w86VarD.c();
        w86VarD.j(17.5f, 16.0f);
        w86VarD.e(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        w86VarD.l(0.67f, -1.5f, 1.5f, -1.5f);
        w86VarD.l(1.5f, 0.67f, 1.5f, 1.5f);
        w86VarD.l(-0.67f, 1.5f, -1.5f, 1.5f);
        w86VarD.c();
        w86VarD.j(5.0f, 11.0f);
        w86VarD.i(1.27f, -3.82f);
        w86VarD.e(0.14f, -0.4f, 0.52f, -0.68f, 0.95f, -0.68f);
        w86VarD.g(9.56f);
        w86VarD.e(0.43f, 0.0f, 0.81f, 0.28f, 0.95f, 0.68f);
        w86VarD.h(19.0f, 11.0f);
        w86VarD.h(5.0f, 11.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        a = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 p() {
        hl3 hl3Var = b;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Error", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarD = yf9.d(12.0f, 2.0f);
        w86VarD.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        w86VarD.l(4.48f, 10.0f, 10.0f, 10.0f);
        w86VarD.l(10.0f, -4.48f, 10.0f, -10.0f);
        w86VarD.k(17.52f, 2.0f, 12.0f, 2.0f);
        w86VarD.c();
        w86VarD.j(12.0f, 13.0f);
        w86VarD.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86VarD.h(11.0f, 8.0f);
        w86VarD.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86VarD.l(1.0f, 0.45f, 1.0f, 1.0f);
        w86VarD.n(4.0f);
        w86VarD.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86VarD.c();
        w86VarD.j(13.0f, 17.0f);
        w86VarD.g(-2.0f);
        w86VarD.n(-2.0f);
        w86VarD.g(2.0f);
        w86VarD.n(2.0f);
        w86VarD.c();
        gl3.c(gl3Var, w86VarD.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        b = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 q() {
        hl3 hl3Var = c;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Image", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(21.0f, 19.0f);
        w86Var.m(5.0f);
        w86Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86Var.f(5.0f);
        w86Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86Var.n(14.0f);
        w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var.g(14.0f);
        w86Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86Var.c();
        w86Var.j(8.9f, 13.98f);
        w86Var.i(2.1f, 2.53f);
        w86Var.i(3.1f, -3.99f);
        w86Var.e(0.2f, -0.26f, 0.6f, -0.26f, 0.8f, 0.01f);
        w86Var.i(3.51f, 4.68f);
        w86Var.e(0.25f, 0.33f, 0.01f, 0.8f, -0.4f, 0.8f);
        w86Var.f(6.02f);
        w86Var.e(-0.42f, 0.0f, -0.65f, -0.48f, -0.39f, -0.81f);
        w86Var.h(8.12f, 14.0f);
        w86Var.e(0.19f, -0.26f, 0.57f, -0.27f, 0.78f, -0.02f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        c = hl3VarD;
        return hl3VarD;
    }

    public static int r(int i2, int i3, int i4) {
        return (i2 << 10) + (i2 << 6) + i2 + (i3 << 5) + i3 + i4;
    }

    public static final int s(n66 n66Var) {
        return (int) (n66Var.e == q26.X ? n66Var.i() & 4294967295L : n66Var.i() >> 32);
    }

    public static final int t(long j2, c79 c79Var) {
        int i2 = (int) (4294967295L & j2);
        if (Float.intBitsToFloat(i2) <= 0.0f) {
            return 0;
        }
        float fIntBitsToFloat = Float.intBitsToFloat(i2);
        oo5 oo5Var = c79Var.b;
        return fIntBitsToFloat >= oo5Var.e ? c79Var.a.a.Y.length() : oo5Var.g(j2);
    }

    public static final hl3 u() {
        hl3 hl3Var = f;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("AutoMirrored.Rounded.OpenInNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(18.0f, 19.0f);
        w86Var.f(6.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        w86Var.m(6.0f);
        w86Var.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        w86Var.g(5.0f);
        w86Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.l(-0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.f(5.0f);
        w86Var.e(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86Var.n(14.0f);
        w86Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        w86Var.g(14.0f);
        w86Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86Var.n(-6.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.l(-1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.n(5.0f);
        w86Var.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        w86Var.c();
        w86Var.j(14.0f, 4.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.g(2.59f);
        w86Var.i(-9.13f, 9.13f);
        w86Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        w86Var.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        w86Var.h(19.0f, 6.41f);
        w86Var.m(9.0f);
        w86Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        w86Var.l(1.0f, -0.45f, 1.0f, -1.0f);
        w86Var.m(4.0f);
        w86Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        w86Var.g(-5.0f);
        w86Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        f = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 v() {
        hl3 hl3Var = k;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.SlowMotionVideo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86Var = new w86();
        w86Var.j(10.0f, 8.5f);
        w86Var.n(7.0f);
        w86Var.e(0.0f, 0.41f, 0.47f, 0.65f, 0.8f, 0.4f);
        w86Var.i(4.67f, -3.5f);
        w86Var.e(0.27f, -0.2f, 0.27f, -0.6f, 0.0f, -0.8f);
        w86Var.h(10.8f, 8.1f);
        w86Var.e(-0.33f, -0.25f, -0.8f, -0.01f, -0.8f, 0.4f);
        w86Var.c();
        w86Var.j(11.0f, 3.23f);
        w86Var.e(0.0f, -0.64f, -0.59f, -1.13f, -1.21f, -0.99f);
        w86Var.e(-1.12f, 0.26f, -2.18f, 0.7f, -3.12f, 1.3f);
        w86Var.e(-0.53f, 0.34f, -0.61f, 1.1f, -0.16f, 1.55f);
        w86Var.e(0.32f, 0.32f, 0.83f, 0.4f, 1.21f, 0.16f);
        w86Var.e(0.77f, -0.49f, 1.62f, -0.85f, 2.54f, -1.05f);
        w86Var.e(0.44f, -0.1f, 0.74f, -0.51f, 0.74f, -0.97f);
        w86Var.c();
        w86Var.j(5.1f, 6.51f);
        w86Var.e(-0.46f, -0.45f, -1.21f, -0.38f, -1.55f, 0.16f);
        w86Var.e(-0.6f, 0.94f, -1.04f, 2.0f, -1.3f, 3.12f);
        w86Var.e(-0.14f, 0.62f, 0.34f, 1.21f, 0.98f, 1.21f);
        w86Var.e(0.45f, 0.0f, 0.87f, -0.3f, 0.96f, -0.74f);
        w86Var.e(0.2f, -0.91f, 0.57f, -1.77f, 1.05f, -2.53f);
        w86Var.e(0.26f, -0.39f, 0.18f, -0.9f, -0.14f, -1.22f);
        w86Var.c();
        w86Var.j(3.23f, 13.0f);
        w86Var.e(-0.64f, 0.0f, -1.13f, 0.59f, -0.99f, 1.21f);
        w86Var.e(0.26f, 1.12f, 0.7f, 2.17f, 1.3f, 3.12f);
        w86Var.e(0.34f, 0.54f, 1.1f, 0.61f, 1.55f, 0.16f);
        w86Var.e(0.32f, -0.32f, 0.4f, -0.83f, 0.15f, -1.21f);
        w86Var.e(-0.49f, -0.76f, -0.85f, -1.61f, -1.05f, -2.53f);
        w86Var.e(-0.09f, -0.45f, -0.5f, -0.75f, -0.96f, -0.75f);
        w86Var.c();
        w86Var.j(6.67f, 20.45f);
        w86Var.e(0.95f, 0.6f, 2.0f, 1.04f, 3.12f, 1.3f);
        w86Var.e(0.62f, 0.14f, 1.21f, -0.35f, 1.21f, -0.98f);
        w86Var.e(0.0f, -0.45f, -0.3f, -0.87f, -0.74f, -0.96f);
        w86Var.e(-0.91f, -0.2f, -1.77f, -0.57f, -2.53f, -1.05f);
        w86Var.e(-0.39f, -0.24f, -0.89f, -0.17f, -1.21f, 0.16f);
        w86Var.e(-0.46f, 0.44f, -0.39f, 1.19f, 0.15f, 1.53f);
        w86Var.c();
        w86Var.j(22.0f, 12.0f);
        w86Var.e(0.0f, 4.73f, -3.3f, 8.71f, -7.73f, 9.74f);
        w86Var.e(-0.62f, 0.15f, -1.22f, -0.34f, -1.22f, -0.98f);
        w86Var.e(0.0f, -0.46f, 0.31f, -0.86f, 0.75f, -0.97f);
        w86Var.e(3.55f, -0.82f, 6.2f, -4.0f, 6.2f, -7.79f);
        w86Var.l(-2.65f, -6.97f, -6.2f, -7.79f);
        w86Var.e(-0.44f, -0.1f, -0.75f, -0.51f, -0.75f, -0.97f);
        w86Var.e(0.0f, -0.64f, 0.6f, -1.13f, 1.22f, -0.98f);
        w86Var.d(18.7f, 3.29f, 22.0f, 7.27f, 22.0f, 12.0f);
        w86Var.c();
        gl3.c(gl3Var, w86Var.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        k = hl3VarD;
        return hl3VarD;
    }

    public static final hl3 w() {
        hl3 hl3Var = l;
        if (hl3Var != null) {
            return hl3Var;
        }
        gl3 gl3Var = new gl3("Rounded.Speaker", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        nb8 nb8Var = new nb8(-72057594037927936L);
        w86 w86VarG = u06.g(17.0f, 2.0f, 7.0f, 2.0f);
        w86VarG.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        w86VarG.n(16.0f);
        w86VarG.e(0.0f, 1.1f, 0.9f, 1.99f, 2.0f, 1.99f);
        w86VarG.h(17.0f, 22.0f);
        w86VarG.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        w86VarG.h(19.0f, 4.0f);
        w86VarG.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        w86VarG.c();
        w86VarG.j(12.0f, 4.0f);
        w86VarG.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        w86VarG.l(-0.9f, 2.0f, -2.0f, 2.0f);
        w86VarG.e(-1.11f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        w86VarG.l(0.89f, -2.0f, 2.0f, -2.0f);
        w86VarG.c();
        w86VarG.j(12.0f, 20.0f);
        w86VarG.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        w86VarG.l(2.24f, -5.0f, 5.0f, -5.0f);
        w86VarG.l(5.0f, 2.24f, 5.0f, 5.0f);
        w86VarG.l(-2.24f, 5.0f, -5.0f, 5.0f);
        w86VarG.c();
        w86VarG.j(12.0f, 12.0f);
        w86VarG.e(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        w86VarG.l(1.34f, 3.0f, 3.0f, 3.0f);
        w86VarG.l(3.0f, -1.34f, 3.0f, -3.0f);
        w86VarG.l(-1.34f, -3.0f, -3.0f, -3.0f);
        w86VarG.c();
        gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
        hl3 hl3VarD = gl3Var.d();
        l = hl3VarD;
        return hl3VarD;
    }

    public static final bg7 x(int i2, c79 c79Var) {
        b79 b79Var = c79Var.a;
        oo5 oo5Var = c79Var.b;
        if (b79Var.a.Y.length() != 0) {
            int iD = oo5Var.d(i2);
            if ((i2 != 0 && iD == oo5Var.d(i2 - 1)) || (i2 != b79Var.a.Y.length() && iD == oo5Var.d(i2 + 1))) {
                return c79Var.a(i2);
            }
        }
        return c79Var.j(i2);
    }

    public static final void y(s1 s1Var, String str) {
        s1Var.q("Trailing comma before the end of JSON ".concat(str), s1Var.Y - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static boolean z(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }
}
