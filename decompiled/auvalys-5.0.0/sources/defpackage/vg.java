package defpackage;

import android.R;
import android.content.ClipDescription;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vg extends n85 {
    public final /* synthetic */ zg l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg(zg zgVar) {
        super((byte) 5);
        this.l0 = zgVar;
    }

    @Override // defpackage.n85
    public final p4 C(int i) {
        zg zgVar = this.l0;
        if (i != 1) {
            if (i == 2) {
                return z(zgVar.m0);
            }
            qi0.n(u06.k(i, "Unknown focus type: "));
            return null;
        }
        int i2 = zgVar.n0;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return z(i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:638:0x01c9, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:161:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0155  */
    @Override // defpackage.n85
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G(int i, int i2, Bundle bundle) {
        qw7 qw7Var;
        int i3;
        int i4;
        Integer num;
        z3 z3Var;
        int iL;
        int i5;
        a4 a4Var;
        c79 c79VarJ;
        f13 f13Var;
        f13 f13Var2;
        f13 f13Var3;
        f13 f13Var4;
        f13 f13Var5;
        f13 f13Var6;
        f13 f13Var7;
        f13 f13Var8;
        f13 f13Var9;
        h13 h13Var;
        u3 u3Var;
        qw7 qw7Var2;
        long jM0;
        float f;
        float f2;
        float f3;
        float f4;
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        h13 h13Var2;
        f13 f13Var10;
        float f5;
        float f6;
        Float f7;
        boolean z;
        u3 u3Var2;
        f13 f13Var11;
        float fIntBitsToFloat;
        u3 u3Var3;
        f13 f13Var12;
        h13 h13Var3;
        f13 f13Var13;
        f13 f13Var14;
        f13 f13Var15;
        f13 f13Var16;
        CharSequence charSequence;
        Float fValueOf = Float.valueOf(0.0f);
        zg zgVar = this.l0;
        rg rgVar = zgVar.h0;
        sa saVar = (sa) zgVar.m().b(i);
        if (saVar != null && (qw7Var = saVar.a) != null) {
            p74 p74Var = qw7Var.c;
            int i6 = qw7Var.f;
            lw7 lw7Var = qw7Var.d;
            tq5 tq5Var = lw7Var.X;
            Object objG = tq5Var.g(tw7.o);
            if (objG == null) {
                objG = null;
            }
            Boolean bool = Boolean.TRUE;
            if (tt3.o0(objG, bool)) {
                if (Build.VERSION.SDK_INT >= 34 ? y3.h(rgVar.getComposeViewContext().k.a) : true) {
                    if (i2 == 64) {
                        if (!zgVar.p() || !rgVar.getComposeViewContext().m || (i3 = zgVar.m0) == i) {
                            return false;
                        }
                        if (i3 != Integer.MIN_VALUE) {
                            i4 = 12;
                            num = null;
                            zg.z(zgVar, i3, 65536, null, 12);
                        } else {
                            i4 = 12;
                            num = null;
                        }
                        zgVar.m0 = i;
                        rgVar.invalidate();
                        zg.z(zgVar, i, 32768, num, i4);
                        return true;
                    }
                    if (i2 == 128) {
                        if (zgVar.m0 != i) {
                            return false;
                        }
                        zgVar.m0 = Integer.MIN_VALUE;
                        zgVar.o0 = null;
                        rgVar.invalidate();
                        zg.z(zgVar, i, 65536, null, 12);
                        return true;
                    }
                    if (i2 == 256 || i2 == 512) {
                        if (bundle != null) {
                            int i7 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                            boolean z2 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                            boolean z3 = i2 == 256;
                            Integer num2 = zgVar.w0;
                            if (num2 == null || i6 != num2.intValue()) {
                                zgVar.v0 = -1;
                                zgVar.w0 = Integer.valueOf(i6);
                            }
                            String strN = zg.n(qw7Var);
                            if (strN != null && strN.length() != 0) {
                                String strN2 = zg.n(qw7Var);
                                if (strN2 == null || strN2.length() == 0) {
                                    z3Var = null;
                                    if (z3Var != null) {
                                        int iK = zgVar.k(qw7Var);
                                        if (iK == -1) {
                                            iK = z3 ? 0 : strN.length();
                                        }
                                        int[] iArrB = z3 ? z3Var.b(iK) : z3Var.k(iK);
                                        if (iArrB != null) {
                                            int i8 = iArrB[0];
                                            int i9 = iArrB[1];
                                            if (z2 && !tq5Var.c(tw7.a) && tq5Var.c(tw7.H)) {
                                                iL = zgVar.l(qw7Var);
                                                if (iL == -1) {
                                                    iL = z3 ? i8 : i9;
                                                }
                                                i5 = z3 ? i9 : i8;
                                            } else {
                                                iL = z3 ? i9 : i8;
                                                i5 = iL;
                                            }
                                            zgVar.A0 = new wg(qw7Var, z3 ? 256 : 512, i7, i8, i9, SystemClock.uptimeMillis());
                                            zgVar.D(qw7Var, iL, i5, true);
                                            return true;
                                        }
                                    }
                                } else {
                                    if (i7 == 1) {
                                        Locale locale = rgVar.getContext().getResources().getConfiguration().locale;
                                        a4Var = a4.e;
                                        if (a4Var == null) {
                                            a4Var = new a4((byte) 0);
                                            a4Var.d = BreakIterator.getCharacterInstance(locale);
                                            a4.e = a4Var;
                                        }
                                        a4Var.n(strN2);
                                    } else if (i7 == 2) {
                                        Locale locale2 = rgVar.getContext().getResources().getConfiguration().locale;
                                        a4Var = a4.f;
                                        if (a4Var == null) {
                                            a4Var = new a4((byte) 1);
                                            a4Var.d = BreakIterator.getWordInstance(locale2);
                                            a4.f = a4Var;
                                        }
                                        a4Var.n(strN2);
                                    } else if (i7 == 4) {
                                        if (tq5Var.c(kw7.a) && (c79VarJ = a52.J(lw7Var)) != null) {
                                            if (i7 == 4) {
                                                a4 a4Var2 = a4.g;
                                                a4 a4Var3 = a4Var2;
                                                if (a4Var2 == null) {
                                                    a4 a4Var4 = new a4((byte) 2);
                                                    a4.g = a4Var4;
                                                    a4Var3 = a4Var4;
                                                }
                                                a4Var3.a = strN2;
                                                a4Var3.d = c79VarJ;
                                                z3Var = a4Var3;
                                            } else {
                                                b4 b4Var = b4.e;
                                                b4 b4Var2 = b4Var;
                                                if (b4Var == null) {
                                                    b4 b4Var3 = new b4((byte) 0);
                                                    new Rect();
                                                    b4.e = b4Var3;
                                                    b4Var2 = b4Var3;
                                                }
                                                b4Var2.a = strN2;
                                                b4Var2.c = c79VarJ;
                                                b4Var2.d = qw7Var;
                                                z3Var = b4Var2;
                                            }
                                        }
                                        if (z3Var != null) {
                                        }
                                    } else if (i7 == 8) {
                                        c4 c4Var = c4.c;
                                        c4 c4Var2 = c4Var;
                                        if (c4Var == null) {
                                            c4 c4Var3 = new c4((byte) 0);
                                            c4.c = c4Var3;
                                            c4Var2 = c4Var3;
                                        }
                                        c4Var2.a = strN2;
                                        z3Var = c4Var2;
                                        if (z3Var != null) {
                                        }
                                    } else if (i7 != 16) {
                                    }
                                    z3Var = a4Var;
                                    if (z3Var != null) {
                                    }
                                }
                            }
                        }
                    } else if (i2 == 16384) {
                        Object objG2 = tq5Var.g(kw7.q);
                        u3 u3Var4 = (u3) (objG2 == null ? null : objG2);
                        if (u3Var4 != null && (f13Var = (f13) u3Var4.b) != null) {
                            return ((Boolean) f13Var.a()).booleanValue();
                        }
                    } else {
                        if (i2 == 131072) {
                            boolean zD = zgVar.D(qw7Var, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1) : -1, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", -1) : -1, false);
                            if (zD) {
                                zg.z(zgVar, zgVar.v(i6), 0, null, 12);
                            }
                            return zD;
                        }
                        if (l80.H(qw7Var)) {
                            if (i2 == 1) {
                                if (rgVar.isInTouchMode()) {
                                    rgVar.requestFocusFromTouch();
                                }
                                Object objG3 = tq5Var.g(kw7.w);
                                u3 u3Var5 = (u3) (objG3 == null ? null : objG3);
                                if (u3Var5 != null && (f13Var2 = (f13) u3Var5.b) != null) {
                                    return ((Boolean) f13Var2.a()).booleanValue();
                                }
                            } else if (i2 != 2) {
                                y64 y64Var = y64.Y;
                                switch (i2) {
                                    case 16:
                                        Object objG4 = tq5Var.g(kw7.b);
                                        if (objG4 == null) {
                                            objG4 = null;
                                        }
                                        u3 u3Var6 = (u3) objG4;
                                        Boolean bool2 = (u3Var6 == null || (f13Var3 = (f13) u3Var6.b) == null) ? null : (Boolean) f13Var3.a();
                                        zg.z(zgVar, i, 1, null, 12);
                                        if (bool2 != null) {
                                            return bool2.booleanValue();
                                        }
                                        break;
                                    case 32:
                                        Object objG5 = tq5Var.g(kw7.c);
                                        u3 u3Var7 = (u3) (objG5 == null ? null : objG5);
                                        if (u3Var7 != null && (f13Var4 = (f13) u3Var7.b) != null) {
                                            return ((Boolean) f13Var4.a()).booleanValue();
                                        }
                                        break;
                                    case 4096:
                                    case 8192:
                                        boolean z4 = i2 == 4096;
                                        boolean z5 = i2 == 8192;
                                        boolean z6 = i2 == 16908345;
                                        boolean z7 = i2 == 16908347;
                                        boolean z8 = i2 == 16908344;
                                        boolean z9 = i2 == 16908346;
                                        boolean z10 = z6 || z7 || z4 || z5;
                                        boolean z11 = z8 || z9 || z4 || z5;
                                        if (z4 || z5) {
                                            Object objG6 = tq5Var.g(tw7.c);
                                            if (objG6 == null) {
                                                objG6 = null;
                                            }
                                            ty6 ty6Var = (ty6) objG6;
                                            Object objG7 = tq5Var.g(kw7.i);
                                            if (objG7 == null) {
                                                objG7 = null;
                                            }
                                            u3 u3Var8 = (u3) objG7;
                                            if (ty6Var != null) {
                                                x31 x31Var = ty6Var.b;
                                                if (u3Var8 != null) {
                                                    float f8 = x31Var.b;
                                                    float f9 = x31Var.a;
                                                    float f10 = f8 < f9 ? f9 : f8;
                                                    if (f9 <= f8) {
                                                        f8 = f9;
                                                    }
                                                    int i10 = ty6Var.c;
                                                    if (i10 > 0) {
                                                        f5 = f10 - f8;
                                                        f6 = i10 + 1;
                                                    } else {
                                                        f5 = f10 - f8;
                                                        f6 = 20.0f;
                                                    }
                                                    float f11 = f5 / f6;
                                                    if (z5) {
                                                        f11 = -f11;
                                                    }
                                                    h13 h13Var4 = (h13) u3Var8.b;
                                                    if (h13Var4 != null) {
                                                        return ((Boolean) h13Var4.b(Float.valueOf(ty6Var.a + f11))).booleanValue();
                                                    }
                                                } else {
                                                    long jD = w02.u((lq3) p74Var.J0.d).d();
                                                    ArrayList arrayList = new ArrayList();
                                                    Object objG8 = tq5Var.g(kw7.C);
                                                    if (objG8 == null) {
                                                        objG8 = null;
                                                    }
                                                    u3 u3Var9 = (u3) objG8;
                                                    Float f12 = (u3Var9 == null || (h13Var3 = (h13) u3Var9.b) == null || !((Boolean) h13Var3.b(arrayList)).booleanValue()) ? null : (Float) i81.L0(arrayList);
                                                    Object objG9 = tq5Var.g(kw7.d);
                                                    if (objG9 == null) {
                                                        objG9 = null;
                                                    }
                                                    u3 u3Var10 = (u3) objG9;
                                                    if (u3Var10 != null) {
                                                        w13 w13Var = u3Var10.b;
                                                        Object objG10 = tq5Var.g(tw7.w);
                                                        if (objG10 == null) {
                                                            objG10 = null;
                                                        }
                                                        yp7 yp7Var = (yp7) objG10;
                                                        if (yp7Var == null || !z10) {
                                                            f7 = f12;
                                                            z = z11;
                                                        } else {
                                                            if (f12 != null) {
                                                                fIntBitsToFloat = f12.floatValue();
                                                                f7 = f12;
                                                                z = z11;
                                                            } else {
                                                                f7 = f12;
                                                                z = z11;
                                                                fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
                                                            }
                                                            if (z6 || z5) {
                                                                fIntBitsToFloat = -fIntBitsToFloat;
                                                            }
                                                            if (yp7Var.c) {
                                                                fIntBitsToFloat = -fIntBitsToFloat;
                                                            }
                                                            if (p74Var.D0 == y64Var && (z6 || z7)) {
                                                                fIntBitsToFloat = -fIntBitsToFloat;
                                                            }
                                                            if (zg.s(yp7Var, fIntBitsToFloat)) {
                                                                vw7 vw7Var = kw7.z;
                                                                if (tq5Var.c(vw7Var) || tq5Var.c(kw7.B)) {
                                                                    if (fIntBitsToFloat > 0.0f) {
                                                                        Object objG11 = tq5Var.g(kw7.B);
                                                                        u3Var3 = (u3) (objG11 == null ? null : objG11);
                                                                    } else {
                                                                        Object objG12 = tq5Var.g(vw7Var);
                                                                        u3Var3 = (u3) (objG12 == null ? null : objG12);
                                                                    }
                                                                    if (u3Var3 != null && (f13Var12 = (f13) u3Var3.b) != null) {
                                                                        return ((Boolean) f13Var12.a()).booleanValue();
                                                                    }
                                                                } else {
                                                                    v13 v13Var = (v13) w13Var;
                                                                    if (v13Var != null) {
                                                                        return ((Boolean) v13Var.l(Float.valueOf(fIntBitsToFloat), fValueOf)).booleanValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        Object objG13 = tq5Var.g(tw7.x);
                                                        if (objG13 == null) {
                                                            objG13 = null;
                                                        }
                                                        yp7 yp7Var2 = (yp7) objG13;
                                                        if (yp7Var2 != null && z) {
                                                            float fFloatValue = f7 != null ? f7.floatValue() : Float.intBitsToFloat((int) (jD & 4294967295L));
                                                            if (z8 || z5) {
                                                                fFloatValue = -fFloatValue;
                                                            }
                                                            if (yp7Var2.c) {
                                                                fFloatValue = -fFloatValue;
                                                            }
                                                            if (zg.s(yp7Var2, fFloatValue)) {
                                                                vw7 vw7Var2 = kw7.y;
                                                                if (tq5Var.c(vw7Var2) || tq5Var.c(kw7.A)) {
                                                                    if (fFloatValue > 0.0f) {
                                                                        Object objG14 = tq5Var.g(kw7.A);
                                                                        u3Var2 = (u3) (objG14 == null ? null : objG14);
                                                                    } else {
                                                                        Object objG15 = tq5Var.g(vw7Var2);
                                                                        u3Var2 = (u3) (objG15 == null ? null : objG15);
                                                                    }
                                                                    if (u3Var2 != null && (f13Var11 = (f13) u3Var2.b) != null) {
                                                                        return ((Boolean) f13Var11.a()).booleanValue();
                                                                    }
                                                                } else {
                                                                    v13 v13Var2 = (v13) w13Var;
                                                                    if (v13Var2 != null) {
                                                                        return ((Boolean) v13Var2.l(fValueOf, Float.valueOf(fFloatValue))).booleanValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case 32768:
                                        Object objG16 = tq5Var.g(kw7.s);
                                        u3 u3Var11 = (u3) (objG16 == null ? null : objG16);
                                        if (u3Var11 != null && (f13Var5 = (f13) u3Var11.b) != null) {
                                            return ((Boolean) f13Var5.a()).booleanValue();
                                        }
                                        break;
                                    case 65536:
                                        Object objG17 = tq5Var.g(kw7.r);
                                        u3 u3Var12 = (u3) (objG17 == null ? null : objG17);
                                        if (u3Var12 != null && (f13Var6 = (f13) u3Var12.b) != null) {
                                            return ((Boolean) f13Var6.a()).booleanValue();
                                        }
                                        break;
                                    case 262144:
                                        Object objG18 = tq5Var.g(kw7.t);
                                        u3 u3Var13 = (u3) (objG18 == null ? null : objG18);
                                        if (u3Var13 != null && (f13Var7 = (f13) u3Var13.b) != null) {
                                            return ((Boolean) f13Var7.a()).booleanValue();
                                        }
                                        break;
                                    case 524288:
                                        Object objG19 = tq5Var.g(kw7.u);
                                        u3 u3Var14 = (u3) (objG19 == null ? null : objG19);
                                        if (u3Var14 != null && (f13Var8 = (f13) u3Var14.b) != null) {
                                            return ((Boolean) f13Var8.a()).booleanValue();
                                        }
                                        break;
                                    case 1048576:
                                        Object objG20 = tq5Var.g(kw7.v);
                                        u3 u3Var15 = (u3) (objG20 == null ? null : objG20);
                                        if (u3Var15 != null && (f13Var9 = (f13) u3Var15.b) != null) {
                                            return ((Boolean) f13Var9.a()).booleanValue();
                                        }
                                        break;
                                    case 2097152:
                                        String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                                        Object objG21 = tq5Var.g(kw7.k);
                                        u3 u3Var16 = (u3) (objG21 == null ? null : objG21);
                                        if (u3Var16 != null && (h13Var = (h13) u3Var16.b) != null) {
                                            if (string == null) {
                                                string = "";
                                            }
                                            return ((Boolean) h13Var.b(new cp(string))).booleanValue();
                                        }
                                        break;
                                    case R.id.accessibilityActionShowOnScreen:
                                        qw7 qw7VarL = qw7Var.l();
                                        if (qw7VarL != null) {
                                            Object objG22 = qw7VarL.d.X.g(kw7.d);
                                            if (objG22 == null) {
                                                objG22 = null;
                                            }
                                            u3Var = (u3) objG22;
                                            while (u3Var == null && qw7VarL != null) {
                                                qw7VarL = qw7VarL.l();
                                                if (qw7VarL != null) {
                                                    Object objG23 = qw7VarL.d.X.g(kw7.d);
                                                    if (objG23 == null) {
                                                        objG23 = null;
                                                    }
                                                    u3Var = (u3) objG23;
                                                }
                                            }
                                            if (qw7VarL == null) {
                                                qc7 qc7VarG = qw7Var.g();
                                                return rgVar.requestRectangleOnScreen(new Rect((int) Math.floor(qc7VarG.a), (int) Math.floor(qc7VarG.b), k75.m0((float) Math.ceil(qc7VarG.c)), k75.m0((float) Math.ceil(qc7VarG.d))));
                                            }
                                            long j = 0;
                                            qw7 qw7VarL2 = qw7VarL;
                                            long jE = 0;
                                            boolean z12 = false;
                                            while (qw7VarL2 != null) {
                                                p74 p74Var2 = qw7VarL2.c;
                                                tq5 tq5Var2 = qw7VarL2.d.X;
                                                Object objG24 = tq5Var2.g(kw7.d);
                                                if (objG24 == null) {
                                                    objG24 = null;
                                                }
                                                u3 u3Var17 = (u3) objG24;
                                                if (u3Var17 != null) {
                                                    qc7 qc7VarU = w02.u((lq3) p74Var2.J0.d);
                                                    x64 x64VarA0 = ((lq3) p74Var2.J0.d).a0();
                                                    qc7 qc7VarJ = qc7VarU.j(x64VarA0 != null ? ((yv5) x64VarA0).m0(j) : j);
                                                    yv5 yv5VarD = qw7Var.d();
                                                    if (yv5VarD == null) {
                                                        jM0 = j;
                                                        long jF = dy5.f(jM0, jE);
                                                        yv5 yv5VarD2 = qw7Var.d();
                                                        qw7Var2 = qw7VarL2;
                                                        qc7 qc7VarK = n62.k(jF, y32.e0(yv5VarD2 == null ? yv5VarD2.Z : j));
                                                        f = qc7VarK.a - qc7VarJ.a;
                                                        f2 = qc7VarK.c - qc7VarJ.c;
                                                        if (Math.signum(f) == Math.signum(f2)) {
                                                            f = 0.0f;
                                                        } else if (Math.abs(f) >= Math.abs(f2)) {
                                                            f = f2;
                                                        }
                                                        f3 = qc7VarK.b - qc7VarJ.b;
                                                        f4 = qc7VarK.d - qc7VarJ.d;
                                                        if (Math.signum(f3) == Math.signum(f4)) {
                                                            f3 = 0.0f;
                                                        } else if (Math.abs(f3) >= Math.abs(f4)) {
                                                            f3 = f4;
                                                        }
                                                        jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L);
                                                        if (dy5.c(jFloatToRawIntBits, j)) {
                                                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                                                            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                                                            Object objG25 = tq5Var2.g(tw7.w);
                                                            if (objG25 == null) {
                                                                objG25 = null;
                                                            }
                                                            yp7 yp7Var3 = (yp7) objG25;
                                                            if (yp7Var3 != null && yp7Var3.c) {
                                                                fIntBitsToFloat2 = -fIntBitsToFloat2;
                                                            }
                                                            if (p74Var.D0 == y64Var) {
                                                                fIntBitsToFloat2 = -fIntBitsToFloat2;
                                                            }
                                                            Object objG26 = tq5Var2.g(tw7.x);
                                                            if (objG26 == null) {
                                                                objG26 = null;
                                                            }
                                                            yp7 yp7Var4 = (yp7) objG26;
                                                            if (yp7Var4 != null && yp7Var4.c) {
                                                                fIntBitsToFloat3 = -fIntBitsToFloat3;
                                                            }
                                                            jFloatToRawIntBits2 = (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32);
                                                        } else {
                                                            jFloatToRawIntBits2 = jFloatToRawIntBits;
                                                        }
                                                        v13 v13Var3 = (v13) u3Var17.b;
                                                        jE = v13Var3 == null ? dy5.e(jE, jFloatToRawIntBits) : dy5.e(jE, jFloatToRawIntBits);
                                                    } else {
                                                        if (!yv5VarD.A1().r0) {
                                                            yv5VarD = null;
                                                        }
                                                        if (yv5VarD != null) {
                                                            jM0 = yv5VarD.m0(j);
                                                        }
                                                        long jF2 = dy5.f(jM0, jE);
                                                        yv5 yv5VarD22 = qw7Var.d();
                                                        qw7Var2 = qw7VarL2;
                                                        qc7 qc7VarK2 = n62.k(jF2, y32.e0(yv5VarD22 == null ? yv5VarD22.Z : j));
                                                        f = qc7VarK2.a - qc7VarJ.a;
                                                        f2 = qc7VarK2.c - qc7VarJ.c;
                                                        if (Math.signum(f) == Math.signum(f2)) {
                                                        }
                                                        f3 = qc7VarK2.b - qc7VarJ.b;
                                                        f4 = qc7VarK2.d - qc7VarJ.d;
                                                        if (Math.signum(f3) == Math.signum(f4)) {
                                                        }
                                                        jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L);
                                                        if (dy5.c(jFloatToRawIntBits, j)) {
                                                        }
                                                        v13 v13Var32 = (v13) u3Var17.b;
                                                        jE = v13Var32 == null ? dy5.e(jE, jFloatToRawIntBits) : dy5.e(jE, jFloatToRawIntBits);
                                                    }
                                                } else {
                                                    qw7Var2 = qw7VarL2;
                                                }
                                                qw7VarL2 = qw7Var2.l();
                                                j = 0;
                                            }
                                            return z12;
                                        }
                                        u3Var = null;
                                        break;
                                    case R.id.accessibilityActionSetProgress:
                                        if (bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                                            Object objG27 = tq5Var.g(kw7.i);
                                            u3 u3Var18 = (u3) (objG27 == null ? null : objG27);
                                            if (u3Var18 != null && (h13Var2 = (h13) u3Var18.b) != null) {
                                                return ((Boolean) h13Var2.b(Float.valueOf(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
                                            }
                                        }
                                        break;
                                    case R.id.accessibilityActionImeEnter:
                                        Object objG28 = tq5Var.g(kw7.p);
                                        u3 u3Var19 = (u3) (objG28 == null ? null : objG28);
                                        if (u3Var19 != null && (f13Var10 = (f13) u3Var19.b) != null) {
                                            return ((Boolean) f13Var10.a()).booleanValue();
                                        }
                                        break;
                                    default:
                                        switch (i2) {
                                            case R.id.accessibilityActionScrollUp:
                                            case R.id.accessibilityActionScrollLeft:
                                            case R.id.accessibilityActionScrollDown:
                                            case R.id.accessibilityActionScrollRight:
                                                break;
                                            default:
                                                switch (i2) {
                                                    case R.id.accessibilityActionPageUp:
                                                        Object objG29 = tq5Var.g(kw7.y);
                                                        u3 u3Var20 = (u3) (objG29 == null ? null : objG29);
                                                        if (u3Var20 != null && (f13Var13 = (f13) u3Var20.b) != null) {
                                                            return ((Boolean) f13Var13.a()).booleanValue();
                                                        }
                                                        break;
                                                    case R.id.accessibilityActionPageDown:
                                                        Object objG30 = tq5Var.g(kw7.A);
                                                        u3 u3Var21 = (u3) (objG30 == null ? null : objG30);
                                                        if (u3Var21 != null && (f13Var14 = (f13) u3Var21.b) != null) {
                                                            return ((Boolean) f13Var14.a()).booleanValue();
                                                        }
                                                        break;
                                                    case R.id.accessibilityActionPageLeft:
                                                        Object objG31 = tq5Var.g(kw7.z);
                                                        u3 u3Var22 = (u3) (objG31 == null ? null : objG31);
                                                        if (u3Var22 != null && (f13Var15 = (f13) u3Var22.b) != null) {
                                                            return ((Boolean) f13Var15.a()).booleanValue();
                                                        }
                                                        break;
                                                    case R.id.accessibilityActionPageRight:
                                                        Object objG32 = tq5Var.g(kw7.B);
                                                        u3 u3Var23 = (u3) (objG32 == null ? null : objG32);
                                                        if (u3Var23 != null && (f13Var16 = (f13) u3Var23.b) != null) {
                                                            return ((Boolean) f13Var16.a()).booleanValue();
                                                        }
                                                        break;
                                                    default:
                                                        me8 me8Var = zgVar.t0;
                                                        me8Var.getClass();
                                                        me8 me8Var2 = (me8) st3.n(me8Var, i);
                                                        if (me8Var2 != null && (charSequence = (CharSequence) st3.n(me8Var2, i2)) != null) {
                                                            Object objG33 = tq5Var.g(kw7.x);
                                                            List list = (List) (objG33 == null ? null : objG33);
                                                            if (list != null) {
                                                                int size = list.size();
                                                                for (int i11 = 0; i11 < size; i11++) {
                                                                    rq1 rq1Var = (rq1) list.get(i11);
                                                                    if (tt3.o0(rq1Var.a, charSequence)) {
                                                                        return ((Boolean) rq1Var.b.a()).booleanValue();
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                }
                                        }
                                }
                            } else {
                                Object objG34 = tq5Var.g(tw7.l);
                                if (tt3.o0(objG34 == null ? null : objG34, bool)) {
                                    ((zu2) rgVar.getFocusOwner()).c(8, false, true);
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.n85
    public final void v(int i, p4 p4Var, String str, Bundle bundle) {
        this.l0.d(i, p4Var, str, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /* JADX WARN: Type inference failed for: r13v66, types: [java.lang.Object[], qw7[]] */
    /* JADX WARN: Type inference failed for: r2v36, types: [ge2] */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.util.ArrayList] */
    @Override // defpackage.n85
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final p4 z(int i) throws Resources.NotFoundException {
        p4 p4Var;
        rg rgVar;
        boolean z;
        xp5 xp5Var;
        me8 me8Var;
        zg zgVar;
        qw7 qw7Var;
        tq5 tq5Var;
        lw7 lw7Var;
        p74 p74Var;
        zi7 zi7Var;
        AccessibilityNodeInfo accessibilityNodeInfo;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        zi7 zi7Var2;
        int i2;
        int i3;
        zg zgVar2;
        int i4;
        qw7 qw7VarL;
        int i5;
        rg rgVar2;
        hq5 hq5Var;
        p74 p74Var2;
        CharSequence charSequenceE;
        boolean z2;
        boolean zO0;
        boolean zBooleanValue;
        ArrayList arrayList;
        int i6;
        byte b;
        p4 p4Var2;
        zg zgVar3 = this.l0;
        rg rgVar3 = zgVar3.h0;
        if (rgVar3.getComposeViewContext().d().g().i == oh4.X) {
            p4Var2 = !zgVar3.p() ? new p4(AccessibilityNodeInfo.obtain()) : null;
            zgVar2 = zgVar3;
            p4Var = p4Var2;
            i3 = i;
        } else {
            sa saVar = (sa) zgVar3.m().b(i);
            if (saVar == null) {
                if (!zgVar3.p()) {
                    p4Var2 = new p4(AccessibilityNodeInfo.obtain());
                }
                zgVar2 = zgVar3;
                p4Var = p4Var2;
                i3 = i;
            } else {
                qw7 qw7Var2 = saVar.a;
                lw7 lw7VarK = qw7Var2.k();
                p74 p74Var3 = qw7Var2.c;
                Object objG = lw7VarK.X.g(tw7.o);
                if (objG == null) {
                    objG = null;
                }
                boolean zO02 = tt3.o0(objG, Boolean.TRUE);
                if (zO02) {
                    if (Build.VERSION.SDK_INT >= 34 ? y3.h(rgVar3.getComposeViewContext().k.a) : true) {
                        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                        p4Var = new p4(accessibilityNodeInfoObtain);
                        int i7 = Build.VERSION.SDK_INT;
                        if (i7 >= 34) {
                            y3.j(accessibilityNodeInfoObtain, zO02);
                        } else {
                            p4Var.f(64, zO02);
                        }
                        if (i == -1) {
                            Object parentForAccessibility = rgVar3.getParentForAccessibility();
                            View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                            p4Var.b = -1;
                            accessibilityNodeInfoObtain.setParent(view);
                        } else {
                            qw7 qw7VarL2 = qw7Var2.l();
                            Integer numValueOf = qw7VarL2 != null ? Integer.valueOf(qw7VarL2.f) : null;
                            if (numValueOf == null) {
                                gq3.c("semanticsNode " + i + " has null parent");
                                ju1.j();
                                return null;
                            }
                            int iIntValue = numValueOf.intValue();
                            if (iIntValue == rgVar3.getSemanticsOwner().a().f) {
                                iIntValue = -1;
                            }
                            p4Var.b = iIntValue;
                            accessibilityNodeInfoObtain.setParent(rgVar3, iIntValue);
                        }
                        p4Var.c = i;
                        accessibilityNodeInfoObtain.setSource(rgVar3, i);
                        accessibilityNodeInfoObtain.setBoundsInScreen(zgVar3.e(saVar));
                        xp5 xp5Var2 = zg.P0;
                        me8 me8Var2 = zgVar3.u0;
                        Resources resources = rgVar3.getContext().getResources();
                        sa saVar2 = (sa) zgVar3.m().b(i);
                        boolean z3 = saVar2 != null && saVar2.c;
                        p4Var.g("android.view.View");
                        lw7 lw7Var2 = qw7Var2.d;
                        tq5 tq5Var2 = lw7Var2.X;
                        if (tq5Var2.c(tw7.H)) {
                            p4Var.g("android.widget.EditText");
                        }
                        if (tq5Var2.c(tw7.D)) {
                            p4Var.g("android.widget.TextView");
                        }
                        Object objG2 = tq5Var2.g(tw7.A);
                        if (objG2 == null) {
                            objG2 = null;
                        }
                        zi7 zi7Var3 = (zi7) objG2;
                        if (zi7Var3 != null) {
                            byte b2 = zi7Var3.a;
                            if (qw7Var2.n()) {
                                rgVar = rgVar3;
                                b = 4;
                                z = z3;
                            } else {
                                rgVar = rgVar3;
                                b = 4;
                                z = z3;
                                if (qw7Var2.i((4 & 1) != 0 ? !qw7Var2.b : false, (4 & 2) == 0).isEmpty()) {
                                }
                            }
                            if (b2 == b) {
                                accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(ai.onnxruntime.R.string.tab));
                            } else if (b2 == 2) {
                                accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(ai.onnxruntime.R.string.switch_role));
                            } else {
                                String strG0 = a52.g0(b2);
                                if (b2 != 5 || l80.c0(qw7Var2) || lw7Var2.Z) {
                                    p4Var.g(strG0);
                                }
                            }
                        } else {
                            rgVar = rgVar3;
                            z = z3;
                        }
                        accessibilityNodeInfoObtain.setPackageName(rgVar.getContext().getPackageName());
                        accessibilityNodeInfoObtain.setImportantForAccessibility(rr5.W(qw7Var2));
                        boolean zH = i7 >= 34 ? y3.h(rgVar.getComposeViewContext().k.a) : true;
                        Object objG3 = tq5Var2.g(tw7.n);
                        if (objG3 == null) {
                            objG3 = Boolean.FALSE;
                        }
                        boolean zBooleanValue2 = ((Boolean) objG3).booleanValue();
                        boolean z4 = lw7Var2.Z;
                        List listI = qw7Var2.i((4 & 1) != 0 ? !qw7Var2.b : false, (4 & 2) == 0);
                        int size = listI.size();
                        if (zBooleanValue2 && z4 && size > 1) {
                            int size2 = listI.size();
                            me8Var = me8Var2;
                            ?? r13 = new qw7[size2];
                            xp5Var = xp5Var2;
                            for (int i8 = 0; i8 < size2; i8++) {
                                r13[i8] = listI.get(i8);
                            }
                            Comparator[] comparatorArr = xw7.a;
                            rt.X0(r13, new tg((byte) 0));
                            int i9 = 0;
                            int i10 = 0;
                            qw7[] qw7VarArr = r13;
                            while (i9 < size) {
                                qw7 qw7Var3 = qw7VarArr[i9];
                                int i11 = i9;
                                qw7[] qw7VarArr2 = qw7VarArr;
                                sa saVar3 = (sa) zgVar3.m().b(qw7Var3.f);
                                if (saVar3 != null && qw7Var3.f != -1) {
                                    zgVar3.c(saVar3, p4Var, zH, i10);
                                    i10++;
                                }
                                i9 = i11 + 1;
                                qw7VarArr = qw7VarArr2;
                            }
                        } else {
                            xp5Var = xp5Var2;
                            me8Var = me8Var2;
                            int size3 = listI.size();
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < size3) {
                                qw7 qw7Var4 = (qw7) listI.get(i12);
                                int i14 = size3;
                                List list = listI;
                                sa saVar4 = (sa) zgVar3.m().b(qw7Var4.f);
                                if (saVar4 != null && qw7Var4.f != -1) {
                                    zgVar3.c(saVar4, p4Var, zH, i13);
                                    i13++;
                                }
                                i12++;
                                size3 = i14;
                                listI = list;
                            }
                        }
                        int i15 = zgVar3.m0;
                        AccessibilityNodeInfo accessibilityNodeInfo4 = p4Var.a;
                        if (i == i15) {
                            accessibilityNodeInfo4.setAccessibilityFocused(true);
                            p4Var.a(j4.d);
                        } else {
                            accessibilityNodeInfo4.setAccessibilityFocused(false);
                            p4Var.a(j4.c);
                        }
                        cp cpVarO = l80.O(qw7Var2);
                        if (cpVarO != null) {
                            rgVar.getFontFamilyResolver();
                            r02 density = rgVar.getDensity();
                            z44 z44Var = zgVar3.H0;
                            String str = cpVarO.Y;
                            List list2 = cpVarO.X;
                            SpannableString spannableString2 = new SpannableString(str);
                            ArrayList arrayList2 = cpVarO.Z;
                            p74Var = p74Var3;
                            if (arrayList2 != null) {
                                int size4 = arrayList2.size();
                                zgVar = zgVar3;
                                int i16 = 0;
                                while (i16 < size4) {
                                    int i17 = i16;
                                    bp bpVar = (bp) arrayList2.get(i16);
                                    int i18 = size4;
                                    ke8 ke8Var = (ke8) bpVar.a;
                                    ArrayList arrayList3 = arrayList2;
                                    int i19 = bpVar.b;
                                    int i20 = bpVar.c;
                                    zi7 zi7Var4 = zi7Var3;
                                    AccessibilityNodeInfo accessibilityNodeInfo5 = accessibilityNodeInfoObtain;
                                    long jA = ke8Var.a.a();
                                    qw7 qw7Var5 = qw7Var2;
                                    tq5 tq5Var3 = tq5Var2;
                                    long j = ke8Var.b;
                                    ax2 ax2Var = ke8Var.c;
                                    ww2 ww2Var = ke8Var.d;
                                    m69 m69Var = ke8Var.j;
                                    vw4 vw4Var = ke8Var.k;
                                    cp cpVar = cpVarO;
                                    AccessibilityNodeInfo accessibilityNodeInfo6 = accessibilityNodeInfo4;
                                    long j2 = ke8Var.l;
                                    l49 l49Var = ke8Var.m;
                                    l69 da1Var = ke8Var.a;
                                    lw7 lw7Var3 = lw7Var2;
                                    if (!di9.a(jA, da1Var.a())) {
                                        da1Var = jA != 16 ? new da1(jA) : k69.a;
                                    }
                                    s22.i0(spannableString2, da1Var.a(), i19, i20);
                                    SpannableString spannableString3 = spannableString2;
                                    s22.j0(spannableString3, j, density, i19, i20);
                                    if (ax2Var == null && ww2Var == null) {
                                        i6 = 33;
                                    } else {
                                        StyleSpan styleSpan = new StyleSpan(st3.p(ww2Var != null ? ww2Var.a : 0, ax2Var == null ? ax2.i0 : ax2Var));
                                        i6 = 33;
                                        spannableString3.setSpan(styleSpan, i19, i20, 33);
                                    }
                                    if (l49Var != null) {
                                        int i21 = l49Var.a;
                                        if ((i21 | 1) == i21) {
                                            spannableString3.setSpan(new UnderlineSpan(), i19, i20, i6);
                                        }
                                        if ((i21 | 2) == i21) {
                                            spannableString3.setSpan(new StrikethroughSpan(), i19, i20, i6);
                                        }
                                    }
                                    if (m69Var != null) {
                                        spannableString3.setSpan(new ScaleXSpan(m69Var.a), i19, i20, i6);
                                    }
                                    s22.l0(spannableString3, vw4Var, i19, i20);
                                    if (j2 != 16) {
                                        spannableString3.setSpan(new BackgroundColorSpan(k75.v0(j2)), i19, i20, i6);
                                    }
                                    spannableString2 = spannableString3;
                                    i16 = i17 + 1;
                                    size4 = i18;
                                    arrayList2 = arrayList3;
                                    accessibilityNodeInfoObtain = accessibilityNodeInfo5;
                                    zi7Var3 = zi7Var4;
                                    tq5Var2 = tq5Var3;
                                    qw7Var2 = qw7Var5;
                                    accessibilityNodeInfo4 = accessibilityNodeInfo6;
                                    cpVarO = cpVar;
                                    lw7Var2 = lw7Var3;
                                }
                            } else {
                                zgVar = zgVar3;
                            }
                            cp cpVar2 = cpVarO;
                            AccessibilityNodeInfo accessibilityNodeInfo7 = accessibilityNodeInfo4;
                            qw7Var = qw7Var2;
                            tq5Var = tq5Var2;
                            lw7Var = lw7Var2;
                            zi7Var = zi7Var3;
                            accessibilityNodeInfo = accessibilityNodeInfoObtain;
                            SpannableString spannableString4 = spannableString2;
                            int length = str.length();
                            ?? arrayList4 = ge2.X;
                            if (list2 != null) {
                                arrayList = new ArrayList(list2.size());
                                int size5 = list2.size();
                                for (int i22 = 0; i22 < size5; i22++) {
                                    Object obj = list2.get(i22);
                                    bp bpVar2 = (bp) obj;
                                    if ((bpVar2.a instanceof kp9) && dp.b(0, length, bpVar2.b, bpVar2.c)) {
                                        arrayList.add(obj);
                                    }
                                }
                            } else {
                                arrayList = arrayList4;
                            }
                            int size6 = arrayList.size();
                            for (int i23 = 0; i23 < size6; i23++) {
                                bp bpVar3 = (bp) arrayList.get(i23);
                                kp9 kp9Var = (kp9) bpVar3.a;
                                int i24 = bpVar3.b;
                                int i25 = bpVar3.c;
                                if (!(kp9Var instanceof kp9)) {
                                    k91.d();
                                    return null;
                                }
                                spannableString4.setSpan(new TtsSpan.VerbatimBuilder(kp9Var.a).build(), i24, i25, 33);
                            }
                            int length2 = str.length();
                            if (list2 != null) {
                                arrayList4 = new ArrayList(list2.size());
                                int size7 = list2.size();
                                for (int i26 = 0; i26 < size7; i26++) {
                                    Object obj2 = list2.get(i26);
                                    bp bpVar4 = (bp) obj2;
                                    if ((bpVar4.a instanceof gl9) && dp.b(0, length2, bpVar4.b, bpVar4.c)) {
                                        arrayList4.add(obj2);
                                    }
                                }
                            }
                            int size8 = arrayList4.size();
                            for (int i27 = 0; i27 < size8; i27++) {
                                bp bpVar5 = (bp) arrayList4.get(i27);
                                gl9 gl9Var = (gl9) bpVar5.a;
                                int i28 = bpVar5.b;
                                int i29 = bpVar5.c;
                                WeakHashMap weakHashMap = (WeakHashMap) z44Var.Y;
                                Object uRLSpan = weakHashMap.get(gl9Var);
                                if (uRLSpan == null) {
                                    uRLSpan = new URLSpan(gl9Var.a);
                                    weakHashMap.put(gl9Var, uRLSpan);
                                }
                                spannableString4.setSpan((URLSpan) uRLSpan, i28, i29, 33);
                            }
                            List listA = cpVar2.a(str.length());
                            int size9 = listA.size();
                            for (int i30 = 0; i30 < size9; i30++) {
                                bp bpVar6 = (bp) listA.get(i30);
                                int i31 = bpVar6.b;
                                Object obj3 = bpVar6.a;
                                int i32 = bpVar6.c;
                                if (i31 != i32) {
                                    nj4 nj4Var = (nj4) obj3;
                                    if ((nj4Var instanceof mj4) && ((mj4) nj4Var).c == null) {
                                        obj3.getClass();
                                        mj4 mj4Var = (mj4) obj3;
                                        bp bpVar7 = new bp(i31, i32, mj4Var);
                                        WeakHashMap weakHashMap2 = (WeakHashMap) z44Var.Z;
                                        Object uRLSpan2 = weakHashMap2.get(bpVar7);
                                        if (uRLSpan2 == null) {
                                            uRLSpan2 = new URLSpan(mj4Var.a);
                                            weakHashMap2.put(bpVar7, uRLSpan2);
                                        }
                                        spannableString4.setSpan((URLSpan) uRLSpan2, i31, i32, 33);
                                    } else {
                                        WeakHashMap weakHashMap3 = (WeakHashMap) z44Var.h0;
                                        Object qe1Var = weakHashMap3.get(bpVar6);
                                        if (qe1Var == null) {
                                            qe1Var = new qe1(nj4Var);
                                            weakHashMap3.put(bpVar6, qe1Var);
                                        }
                                        spannableString4.setSpan((ClickableSpan) qe1Var, i31, i32, 33);
                                    }
                                }
                            }
                            spannableString = (SpannableString) zg.I(spannableString4);
                            accessibilityNodeInfo2 = accessibilityNodeInfo7;
                        } else {
                            zgVar = zgVar3;
                            qw7Var = qw7Var2;
                            tq5Var = tq5Var2;
                            lw7Var = lw7Var2;
                            p74Var = p74Var3;
                            zi7Var = zi7Var3;
                            accessibilityNodeInfo = accessibilityNodeInfoObtain;
                            spannableString = null;
                            accessibilityNodeInfo2 = accessibilityNodeInfo4;
                        }
                        accessibilityNodeInfo2.setText(spannableString);
                        vw7 vw7Var = tw7.P;
                        tq5 tq5Var4 = tq5Var;
                        if (tq5Var4.c(vw7Var)) {
                            accessibilityNodeInfo3 = accessibilityNodeInfo;
                            accessibilityNodeInfo3.setContentInvalid(true);
                            Object objG4 = tq5Var4.g(vw7Var);
                            if (objG4 == null) {
                                objG4 = null;
                            }
                            accessibilityNodeInfo3.setError((CharSequence) objG4);
                        } else {
                            accessibilityNodeInfo3 = accessibilityNodeInfo;
                        }
                        qw7 qw7Var6 = qw7Var;
                        String strN = l80.N(qw7Var6, resources);
                        if (Build.VERSION.SDK_INT >= 30) {
                            k4.k(accessibilityNodeInfo2, strN);
                        } else {
                            accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strN);
                        }
                        accessibilityNodeInfo3.setCheckable(l80.M(qw7Var6));
                        Object objG5 = tq5Var4.g(tw7.M);
                        if (objG5 == null) {
                            objG5 = null;
                        }
                        tb9 tb9Var = (tb9) objG5;
                        if (tb9Var != null) {
                            if (tb9Var == tb9.X) {
                                accessibilityNodeInfo2.setChecked(true);
                            } else if (tb9Var == tb9.Y) {
                                accessibilityNodeInfo2.setChecked(false);
                            }
                        }
                        Object objG6 = tq5Var4.g(tw7.L);
                        if (objG6 == null) {
                            objG6 = null;
                        }
                        Boolean bool = (Boolean) objG6;
                        if (bool != null) {
                            boolean zBooleanValue3 = bool.booleanValue();
                            if (zi7Var == null) {
                                zi7Var2 = zi7Var;
                                i2 = 4;
                            } else {
                                zi7Var2 = zi7Var;
                                i2 = 4;
                                if (zi7Var2.a == 4) {
                                    accessibilityNodeInfo3.setSelected(zBooleanValue3);
                                }
                            }
                            accessibilityNodeInfo2.setChecked(zBooleanValue3);
                        } else {
                            zi7Var2 = zi7Var;
                            i2 = 4;
                        }
                        lw7 lw7Var4 = lw7Var;
                        if (!lw7Var4.Z || qw7Var6.i((4 & 1) != 0 ? !qw7Var6.b : false, (4 & 2) == 0).isEmpty()) {
                            Object objG7 = tq5Var4.g(tw7.a);
                            if (objG7 == null) {
                                objG7 = null;
                            }
                            List list3 = (List) objG7;
                            accessibilityNodeInfo3.setContentDescription(list3 != null ? (String) i81.L0(list3) : null);
                        }
                        Object objG8 = tq5Var4.g(tw7.B);
                        if (objG8 == null) {
                            objG8 = null;
                        }
                        String str2 = (String) objG8;
                        if (str2 != null) {
                            qw7 qw7VarL3 = qw7Var6;
                            while (true) {
                                if (qw7VarL3 == null) {
                                    zBooleanValue = false;
                                    break;
                                }
                                lw7 lw7Var5 = qw7VarL3.d;
                                vw7 vw7Var2 = y06.v;
                                if (lw7Var5.X.c(vw7Var2)) {
                                    zBooleanValue = ((Boolean) lw7Var5.b(vw7Var2)).booleanValue();
                                    break;
                                }
                                qw7VarL3 = qw7VarL3.l();
                            }
                            if (zBooleanValue) {
                                accessibilityNodeInfo3.setViewIdResourceName(str2);
                            }
                        }
                        Object objG9 = tq5Var4.g(tw7.v);
                        if (objG9 == null) {
                            objG9 = null;
                        }
                        String str3 = (String) objG9;
                        if (str3 != null) {
                            accessibilityNodeInfo3.setHintText(str3);
                        }
                        Object objG10 = tq5Var4.g(tw7.h);
                        if (objG10 == null) {
                            objG10 = null;
                        }
                        if (((dj9) objG10) != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                accessibilityNodeInfo2.setHeading(true);
                            } else {
                                p4Var.f(2, true);
                            }
                        }
                        Object objG11 = tq5Var4.g(tw7.i);
                        if (objG11 == null) {
                            objG11 = null;
                        }
                        if (((dj9) objG11) != null) {
                            if (Build.VERSION.SDK_INT >= 29) {
                                accessibilityNodeInfo3.setTextEntryKey(true);
                            } else {
                                p4Var.f(8, true);
                            }
                        }
                        i3 = i;
                        zgVar2 = zgVar;
                        if (i3 != -1) {
                            int iD = zgVar2.L0.d(qw7Var6.f, -1);
                            if (iD != -1) {
                                accessibilityNodeInfo3.setDrawingOrder(iD);
                            } else {
                                Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                            }
                        }
                        accessibilityNodeInfo3.setPassword(tq5Var4.c(tw7.O));
                        Object objG12 = tq5Var4.g(tw7.R);
                        if (objG12 == null) {
                            objG12 = null;
                        }
                        Boolean bool2 = Boolean.TRUE;
                        accessibilityNodeInfo3.setEditable(tt3.o0(objG12, bool2));
                        Integer num = (Integer) x32.t(lw7Var4, tw7.S);
                        accessibilityNodeInfo3.setMaxTextLength(num != null ? num.intValue() : -1);
                        accessibilityNodeInfo3.setEnabled(l80.H(qw7Var6));
                        vw7 vw7Var3 = tw7.l;
                        accessibilityNodeInfo3.setFocusable(tq5Var4.c(vw7Var3));
                        if (accessibilityNodeInfo3.isFocusable()) {
                            accessibilityNodeInfo3.setFocused(((Boolean) lw7Var4.b(vw7Var3)).booleanValue());
                            if (accessibilityNodeInfo3.isFocused()) {
                                i4 = 2;
                                accessibilityNodeInfo2.addAction(2);
                                zgVar2.n0 = i3;
                            } else {
                                i4 = 2;
                                accessibilityNodeInfo2.addAction(1);
                            }
                        } else {
                            i4 = 2;
                        }
                        accessibilityNodeInfo2.setVisibleToUser((rr5.V(qw7Var6) || z) ? false : true);
                        if (qw7Var6.n()) {
                            qw7VarL = qw7Var6.l();
                            qw7VarL.getClass();
                        } else {
                            qw7VarL = qw7Var6;
                        }
                        if (qw7VarL.m().g()) {
                            accessibilityNodeInfo2.setVisibleToUser(false);
                        }
                        jr4 jr4Var = (jr4) x32.t(lw7Var4, tw7.k);
                        if (jr4Var != null) {
                            boolean z5 = jr4Var.a;
                            if (!z5 || !z5) {
                                i4 = 1;
                            }
                            accessibilityNodeInfo3.setLiveRegion(i4);
                        }
                        accessibilityNodeInfo2.setClickable(false);
                        u3 u3Var = (u3) x32.t(lw7Var4, kw7.b);
                        if (u3Var != null) {
                            boolean zO03 = tt3.o0(x32.t(lw7Var4, tw7.L), bool2);
                            boolean z6 = (zi7Var2 != null && zi7Var2.a == 4) || (zi7Var2 != null && zi7Var2.a == 3);
                            accessibilityNodeInfo2.setClickable(!z6 || (z6 && !zO03));
                            if (l80.H(qw7Var6) && accessibilityNodeInfo3.isClickable()) {
                                p4Var.a(new j4(16, u3Var.a));
                            }
                        }
                        accessibilityNodeInfo2.setLongClickable(false);
                        u3 u3Var2 = (u3) x32.t(lw7Var4, kw7.c);
                        if (u3Var2 != null) {
                            accessibilityNodeInfo2.setLongClickable(true);
                            if (l80.H(qw7Var6)) {
                                p4Var.a(new j4(32, u3Var2.a));
                            }
                        }
                        u3 u3Var3 = (u3) x32.t(lw7Var4, kw7.q);
                        if (u3Var3 != null) {
                            p4Var.a(new j4(16384, u3Var3.a));
                        }
                        if (l80.H(qw7Var6)) {
                            u3 u3Var4 = (u3) x32.t(lw7Var4, kw7.k);
                            if (u3Var4 != null) {
                                p4Var.a(new j4(2097152, u3Var4.a));
                            }
                            u3 u3Var5 = (u3) x32.t(lw7Var4, kw7.p);
                            if (u3Var5 != null) {
                                p4Var.a(new j4(R.id.accessibilityActionImeEnter, u3Var5.a));
                            }
                            u3 u3Var6 = (u3) x32.t(lw7Var4, kw7.r);
                            if (u3Var6 != null) {
                                p4Var.a(new j4(65536, u3Var6.a));
                            }
                            u3 u3Var7 = (u3) x32.t(lw7Var4, kw7.s);
                            if (u3Var7 != null && accessibilityNodeInfo3.isFocused()) {
                                ClipDescription primaryClipDescription = ((xd5) rgVar.getClipboardManager()).n().getPrimaryClipDescription();
                                if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                                    p4Var.a(new j4(32768, u3Var7.a));
                                }
                            }
                        }
                        String strN2 = zg.n(qw7Var6);
                        if (strN2 != null && strN2.length() != 0) {
                            accessibilityNodeInfo3.setTextSelection(zgVar2.l(qw7Var6), zgVar2.k(qw7Var6));
                            u3 u3Var8 = (u3) x32.t(lw7Var4, kw7.j);
                            p4Var.a(new j4(131072, u3Var8 != null ? u3Var8.a : null));
                            accessibilityNodeInfo2.addAction(256);
                            accessibilityNodeInfo2.addAction(512);
                            accessibilityNodeInfo2.setMovementGranularities(11);
                            List list4 = (List) x32.t(lw7Var4, tw7.a);
                            if ((list4 == null || list4.isEmpty()) && tq5Var4.c(kw7.a)) {
                                if (qw7Var6.d.X.c(tw7.H)) {
                                    Object objG13 = qw7Var6.d.X.g(tw7.l);
                                    if (objG13 == null) {
                                        objG13 = null;
                                    }
                                    if (tt3.o0(objG13, Boolean.TRUE)) {
                                        p74 p74VarU = qw7Var6.c.u();
                                        while (true) {
                                            if (p74VarU == null) {
                                                p74VarU = null;
                                                break;
                                            }
                                            lw7 lw7VarW = p74VarU.w();
                                            if (lw7VarW != null && lw7VarW.Z) {
                                                if (lw7VarW.X.c(tw7.H)) {
                                                    break;
                                                }
                                            }
                                            p74VarU = p74VarU.u();
                                        }
                                        if (p74VarU != null) {
                                            lw7 lw7VarW2 = p74VarU.w();
                                            if (lw7VarW2 != null) {
                                                Object objG14 = lw7VarW2.X.g(tw7.l);
                                                if (objG14 == null) {
                                                    objG14 = null;
                                                }
                                                zO0 = tt3.o0(objG14, Boolean.TRUE);
                                            } else {
                                                zO0 = false;
                                            }
                                            if (!zO0) {
                                            }
                                            if (!z2) {
                                            }
                                        }
                                        z2 = false;
                                        if (!z2) {
                                        }
                                    } else {
                                        z2 = true;
                                        if (!z2) {
                                            accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo3.getMovementGranularities() | 20);
                                        }
                                    }
                                }
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add("androidx.compose.ui.semantics.id");
                        CharSequence charSequenceE2 = p4Var.e();
                        if (charSequenceE2 != null && charSequenceE2.length() != 0 && tq5Var4.c(kw7.a)) {
                            arrayList5.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (Build.VERSION.SDK_INT >= 37 && (((charSequenceE = p4Var.e()) != null && charSequenceE.length() != 0) || tq5Var4.c(tw7.H) || tq5Var4.c(kw7.a))) {
                            arrayList5.add("android.view.accessibility.extra.DATA_RENDERING_INFO_KEY");
                        }
                        if (tq5Var4.c(tw7.B)) {
                            arrayList5.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (tq5Var4.c(tw7.T)) {
                            arrayList5.add("androidx.compose.ui.semantics.shapeType");
                            arrayList5.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList5.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList5.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        accessibilityNodeInfo3.setAvailableExtraData(arrayList5);
                        ty6 ty6Var = (ty6) x32.t(lw7Var4, tw7.c);
                        if (ty6Var != null) {
                            float f = ty6Var.a;
                            x31 x31Var = ty6Var.b;
                            vw7 vw7Var4 = kw7.i;
                            if (tq5Var4.c(vw7Var4)) {
                                p4Var.g("android.widget.SeekBar");
                            } else {
                                p4Var.g("android.widget.ProgressBar");
                            }
                            if (ty6Var != ty6.d) {
                                i5 = 0;
                                accessibilityNodeInfo2.setRangeInfo((AccessibilityNodeInfo.RangeInfo) new o4(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) x31Var.b()).floatValue(), ((Number) x31Var.a()).floatValue(), f), (byte) 0).b);
                            } else {
                                i5 = 0;
                            }
                            if (tq5Var4.c(vw7Var4) && l80.H(qw7Var6)) {
                                float fFloatValue = ((Number) x31Var.a()).floatValue();
                                float fFloatValue2 = ((Number) x31Var.b()).floatValue();
                                if (fFloatValue < fFloatValue2) {
                                    fFloatValue = fFloatValue2;
                                }
                                if (f < fFloatValue) {
                                    p4Var.a(j4.e);
                                }
                                float fFloatValue3 = ((Number) x31Var.b()).floatValue();
                                float fFloatValue4 = ((Number) x31Var.a()).floatValue();
                                if (fFloatValue3 > fFloatValue4) {
                                    fFloatValue3 = fFloatValue4;
                                }
                                if (f > fFloatValue3) {
                                    p4Var.a(j4.f);
                                }
                            }
                        } else {
                            i5 = 0;
                        }
                        rw.q(p4Var, qw7Var6);
                        st3.H(p4Var, qw7Var6);
                        st3.I(p4Var, qw7Var6);
                        yp7 yp7Var = (yp7) x32.t(lw7Var4, tw7.w);
                        u3 u3Var9 = (u3) x32.t(lw7Var4, kw7.d);
                        if (yp7Var != null && u3Var9 != null) {
                            Object objG15 = qw7Var6.k().X.g(tw7.f);
                            if (objG15 == null) {
                                objG15 = null;
                            }
                            if (objG15 == null) {
                                Object objG16 = qw7Var6.k().X.g(tw7.e);
                                if (objG16 == null) {
                                    objG16 = null;
                                }
                                if (objG16 == null) {
                                    p4Var.g("android.widget.HorizontalScrollView");
                                }
                            }
                            if (((Number) yp7Var.b.a()).floatValue() > 0.0f) {
                                accessibilityNodeInfo2.setScrollable(true);
                            }
                            if (l80.H(qw7Var6)) {
                                boolean zU = zg.u(yp7Var);
                                y64 y64Var = y64.Y;
                                if (zU) {
                                    p4Var.a(j4.e);
                                    p74Var2 = p74Var;
                                    p4Var.a(p74Var2.D0 == y64Var ? j4.h : j4.j);
                                } else {
                                    p74Var2 = p74Var;
                                }
                                if (zg.t(yp7Var)) {
                                    p4Var.a(j4.f);
                                    p4Var.a(p74Var2.D0 == y64Var ? j4.j : j4.h);
                                }
                            }
                        }
                        yp7 yp7Var2 = (yp7) x32.t(lw7Var4, tw7.x);
                        if (yp7Var2 != null && u3Var9 != null) {
                            Object objG17 = qw7Var6.k().X.g(tw7.f);
                            if (objG17 == null) {
                                objG17 = null;
                            }
                            if (objG17 == null) {
                                Object objG18 = qw7Var6.k().X.g(tw7.e);
                                if (objG18 == null) {
                                    objG18 = null;
                                }
                                if (objG18 == null) {
                                    p4Var.g("android.widget.ScrollView");
                                }
                            }
                            if (((Number) yp7Var2.b.a()).floatValue() > 0.0f) {
                                accessibilityNodeInfo2.setScrollable(true);
                            }
                            if (l80.H(qw7Var6)) {
                                if (zg.u(yp7Var2)) {
                                    p4Var.a(j4.e);
                                    p4Var.a(j4.i);
                                }
                                if (zg.t(yp7Var2)) {
                                    p4Var.a(j4.f);
                                    p4Var.a(j4.g);
                                }
                            }
                        }
                        int i33 = Build.VERSION.SDK_INT;
                        if (i33 >= 29) {
                            oz.U(p4Var, qw7Var6);
                        }
                        CharSequence charSequence = (CharSequence) x32.t(lw7Var4, tw7.d);
                        if (i33 >= 28) {
                            accessibilityNodeInfo2.setPaneTitle(charSequence);
                        } else {
                            accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                        }
                        if (l80.H(qw7Var6)) {
                            u3 u3Var10 = (u3) x32.t(lw7Var4, kw7.t);
                            if (u3Var10 != null) {
                                p4Var.a(new j4(262144, u3Var10.a));
                            }
                            u3 u3Var11 = (u3) x32.t(lw7Var4, kw7.u);
                            if (u3Var11 != null) {
                                p4Var.a(new j4(524288, u3Var11.a));
                            }
                            u3 u3Var12 = (u3) x32.t(lw7Var4, kw7.v);
                            if (u3Var12 != null) {
                                p4Var.a(new j4(1048576, u3Var12.a));
                            }
                            vw7 vw7Var5 = kw7.x;
                            if (tq5Var4.c(vw7Var5)) {
                                List list5 = (List) lw7Var4.b(vw7Var5);
                                int size10 = list5.size();
                                xp5 xp5Var3 = xp5Var;
                                int i34 = xp5Var3.b;
                                if (size10 >= i34) {
                                    qi0.p(u06.l("Can't have more than ", i34, " custom actions for one widget"));
                                    return null;
                                }
                                me8 me8Var3 = new me8();
                                hq5 hq5VarA = jx5.a();
                                me8 me8Var4 = me8Var;
                                if ((l80.x(me8Var4.Z, i3, me8Var4.X) >= 0 ? 1 : i5) != 0) {
                                    hq5 hq5Var2 = (hq5) st3.n(me8Var4, i3);
                                    xp5 xp5Var4 = new xp5();
                                    int[] iArr = xp5Var3.a;
                                    for (int i35 = xp5Var3.b; i5 < i35; i35 = i35) {
                                        xp5Var4.a(iArr[i5]);
                                        i5++;
                                    }
                                    ArrayList arrayList6 = new ArrayList();
                                    int size11 = list5.size();
                                    int i36 = 0;
                                    while (i36 < size11) {
                                        int i37 = size11;
                                        rq1 rq1Var = (rq1) list5.get(i36);
                                        hq5Var2.getClass();
                                        int i38 = i36;
                                        String str4 = rq1Var.a;
                                        if (hq5Var2.d(str4) >= 0) {
                                            int iD2 = hq5Var2.d(str4);
                                            if (iD2 < 0) {
                                                throw new NoSuchElementException("There is no key " + ((Object) str4) + " in the map");
                                            }
                                            int i39 = hq5Var2.c[iD2];
                                            me8Var3.b(i39, str4);
                                            hq5VarA.g(i39, str4);
                                            xp5Var4.e(i39);
                                            hq5Var = hq5Var2;
                                            p4Var.a(new j4(i39, str4));
                                        } else {
                                            hq5Var = hq5Var2;
                                            arrayList6.add(rq1Var);
                                        }
                                        i36 = i38 + 1;
                                        size11 = i37;
                                        hq5Var2 = hq5Var;
                                    }
                                    int i40 = 0;
                                    for (int size12 = arrayList6.size(); i40 < size12; size12 = size12) {
                                        rq1 rq1Var2 = (rq1) arrayList6.get(i40);
                                        int iC = xp5Var4.c(i40);
                                        String str5 = rq1Var2.a;
                                        me8Var3.b(iC, str5);
                                        hq5VarA.g(iC, str5);
                                        p4Var.a(new j4(iC, str5));
                                        i40++;
                                    }
                                } else {
                                    int size13 = list5.size();
                                    int i41 = 0;
                                    while (i41 < size13) {
                                        rq1 rq1Var3 = (rq1) list5.get(i41);
                                        int iC2 = xp5Var3.c(i41);
                                        String str6 = rq1Var3.a;
                                        me8Var3.b(iC2, str6);
                                        hq5VarA.g(iC2, str6);
                                        p4Var.a(new j4(iC2, str6));
                                        i41++;
                                        list5 = list5;
                                    }
                                }
                                zgVar2.t0.b(i3, me8Var3);
                                me8Var4.b(i3, hq5VarA);
                            }
                        }
                        boolean zB0 = l80.b0(qw7Var6, resources, z);
                        if (Build.VERSION.SDK_INT >= 28) {
                            accessibilityNodeInfo2.setScreenReaderFocusable(zB0);
                        } else {
                            p4Var.f(1, zB0);
                        }
                        int iD3 = zgVar2.D0.d(i3, -1);
                        if (iD3 != -1) {
                            pm androidViewsHandler$ui = rgVar.getAndroidViewsHandler$ui();
                            km kmVarA0 = androidViewsHandler$ui != null ? a52.a0(androidViewsHandler$ui, iD3) : null;
                            if (kmVarA0 != null) {
                                accessibilityNodeInfo2.setTraversalBefore(kmVarA0);
                                rgVar2 = rgVar;
                            } else {
                                rgVar2 = rgVar;
                                accessibilityNodeInfo2.setTraversalBefore(rgVar2, iD3);
                            }
                            zgVar2.d(i3, p4Var, zgVar2.F0, null);
                        } else {
                            rgVar2 = rgVar;
                        }
                        int iD4 = zgVar2.E0.d(i3, -1);
                        if (iD4 != -1) {
                            pm androidViewsHandler$ui2 = rgVar2.getAndroidViewsHandler$ui();
                            km kmVarA02 = androidViewsHandler$ui2 != null ? a52.a0(androidViewsHandler$ui2, iD4) : null;
                            if (kmVarA02 != null) {
                                accessibilityNodeInfo2.setTraversalAfter(kmVarA02);
                                zgVar2.d(i3, p4Var, zgVar2.G0, null);
                            }
                        }
                        String str7 = (String) x32.t(lw7Var4, y06.w);
                        if (str7 != null) {
                            p4Var.g(str7);
                        }
                    } else {
                        zgVar2 = zgVar3;
                        i3 = i;
                        p4Var = null;
                    }
                }
            }
        }
        if (zgVar2.q0) {
            if (i3 == zgVar2.m0) {
                zgVar2.o0 = p4Var;
            }
            if (i3 == zgVar2.n0) {
                zgVar2.p0 = p4Var;
            }
        }
        return p4Var;
    }
}
