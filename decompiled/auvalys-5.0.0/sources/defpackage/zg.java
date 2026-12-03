package defpackage;

import ai.onnxruntime.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zg extends x3 implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final xp5 P0 = is3.a(R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31);
    public wg A0;
    public yp5 B0;
    public final zp5 C0;
    public final wp5 D0;
    public final wp5 E0;
    public final String F0;
    public final String G0;
    public final z44 H0;
    public final yp5 I0;
    public rw7 J0;
    public boolean K0;
    public final wp5 L0;
    public final x0 M0;
    public final ArrayList N0;
    public final sg O0;
    public final rg h0;
    public int i0 = Integer.MIN_VALUE;
    public final sg j0 = new sg(this, 0);
    public long k0 = 100;
    public final vg l0;
    public int m0;
    public int n0;
    public p4 o0;
    public p4 p0;
    public boolean q0;
    public final yp5 r0;
    public final yp5 s0;
    public final me8 t0;
    public final me8 u0;
    public int v0;
    public Integer w0;
    public final qt x0;
    public final hg0 y0;
    public boolean z0;

    public zg(rg rgVar) {
        this.h0 = rgVar;
        new Handler(Looper.getMainLooper());
        this.l0 = new vg(this);
        this.m0 = Integer.MIN_VALUE;
        this.n0 = Integer.MIN_VALUE;
        this.r0 = new yp5();
        this.s0 = new yp5();
        this.t0 = new me8();
        this.u0 = new me8();
        this.v0 = -1;
        this.x0 = new qt(0);
        byte b = 1;
        this.y0 = rr5.c(1, null, null, 6);
        this.z0 = true;
        yp5 yp5Var = ls3.a;
        yp5Var.getClass();
        this.B0 = yp5Var;
        this.C0 = new zp5();
        this.D0 = new wp5();
        this.E0 = new wp5();
        this.F0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.G0 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.H0 = new z44((byte) 24);
        this.I0 = new yp5();
        this.J0 = new rw7(rgVar.getSemanticsOwner().a(), yp5Var);
        int i = fs3.a;
        this.L0 = new wp5();
        rgVar.addOnAttachStateChangeListener(this);
        this.M0 = new x0(this, b);
        this.N0 = new ArrayList();
        this.O0 = new sg(this, b);
    }

    public static Rect E(m52 m52Var, float f, float f2) {
        if (!(m52Var instanceof u26) && !(m52Var instanceof v26)) {
            return null;
        }
        qc7 qc7VarS = m52Var.s();
        return new Rect((int) (qc7VarS.a + f), (int) (qc7VarS.b + f2), (int) (qc7VarS.c + f), (int) (qc7VarS.d + f2));
    }

    public static float[] G(m52 m52Var) {
        if (!(m52Var instanceof v26)) {
            return null;
        }
        dk7 dk7Var = ((v26) m52Var).f;
        long j = dk7Var.h;
        long j2 = dk7Var.g;
        long j3 = dk7Var.f;
        long j4 = dk7Var.e;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static Region H(m52 m52Var, float f, float f2) {
        if (m52Var instanceof t26) {
            t26 t26Var = (t26) m52Var;
            qc7 qc7VarI = t26Var.s().i(f, f2);
            Region region = new Region(new Rect((int) (qc7VarI.a + 0.0f), (int) (qc7VarI.b + 0.0f), (int) (qc7VarI.c + 0.0f), (int) (qc7VarI.d + 0.0f)));
            Region region2 = new Region();
            sj sjVar = t26Var.f;
            if (sjVar instanceof sj) {
                Path path = sjVar.a;
                path.offset(f, f2);
                region2.setPath(path, region);
                return region2;
            }
            w57.p("Unable to obtain android.graphics.Path");
        }
        return null;
    }

    public static CharSequence I(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                charSequenceSubSequence.getClass();
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static String n(qw7 qw7Var) {
        cp cpVar;
        if (qw7Var != null) {
            lw7 lw7Var = qw7Var.d;
            tq5 tq5Var = lw7Var.X;
            vw7 vw7Var = tw7.a;
            if (tq5Var.c(vw7Var)) {
                return sk4.a((List) lw7Var.b(vw7Var), ",", null, 62);
            }
            vw7 vw7Var2 = tw7.H;
            if (tq5Var.c(vw7Var2)) {
                Object objG = tq5Var.g(vw7Var2);
                if (objG == null) {
                    objG = null;
                }
                cp cpVar2 = (cp) objG;
                if (cpVar2 != null) {
                    return cpVar2.Y;
                }
            } else {
                Object objG2 = tq5Var.g(tw7.D);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                if (list != null && (cpVar = (cp) i81.L0(list)) != null) {
                    return cpVar.Y;
                }
            }
        }
        return null;
    }

    public static final boolean s(yp7 yp7Var, float f) {
        f13 f13Var = yp7Var.a;
        if (f >= 0.0f || ((Number) f13Var.a()).floatValue() <= 0.0f) {
            return f > 0.0f && ((Number) f13Var.a()).floatValue() < ((Number) yp7Var.b.a()).floatValue();
        }
        return true;
    }

    public static final boolean t(yp7 yp7Var) {
        f13 f13Var = yp7Var.a;
        boolean z = yp7Var.c;
        if (((Number) f13Var.a()).floatValue() <= 0.0f || z) {
            return ((Number) f13Var.a()).floatValue() < ((Number) yp7Var.b.a()).floatValue() && z;
        }
        return true;
    }

    public static final boolean u(yp7 yp7Var) {
        f13 f13Var = yp7Var.a;
        boolean z = yp7Var.c;
        if (((Number) f13Var.a()).floatValue() >= ((Number) yp7Var.b.a()).floatValue() || z) {
            return ((Number) f13Var.a()).floatValue() > 0.0f && z;
        }
        return true;
    }

    public static /* synthetic */ void z(zg zgVar, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        zgVar.y(i, i2, num, null);
    }

    public final void A(int i, int i2, String str) {
        AccessibilityEvent accessibilityEventI = i(v(i), 32);
        accessibilityEventI.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventI.getText().add(str);
        }
        x(accessibilityEventI);
    }

    public final void B(int i) {
        wg wgVar = this.A0;
        if (wgVar != null) {
            qw7 qw7Var = wgVar.a;
            if (i != qw7Var.f) {
                return;
            }
            if (SystemClock.uptimeMillis() - wgVar.f <= 1000) {
                AccessibilityEvent accessibilityEventI = i(v(qw7Var.f), 131072);
                accessibilityEventI.setFromIndex(wgVar.d);
                accessibilityEventI.setToIndex(wgVar.e);
                accessibilityEventI.setAction(wgVar.b);
                accessibilityEventI.setMovementGranularity(wgVar.c);
                accessibilityEventI.getText().add(n(qw7Var));
                x(accessibilityEventI);
            }
        }
        this.A0 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(ks3 ks3Var) {
        Integer num;
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        Integer num2;
        int i;
        int i2;
        Integer num3;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i3;
        int i4;
        int i5;
        byte b;
        Integer num4;
        qw7 qw7Var;
        int i6;
        lw7 lw7Var;
        boolean z;
        boolean z2;
        boolean z3;
        int i7;
        int i8;
        lw7 lw7Var2;
        p74 p74Var;
        int i9;
        int i10;
        Integer num5;
        ArrayList arrayList3;
        int i11;
        byte b2;
        lw7 lw7Var3;
        p74 p74Var2;
        qw7 qw7Var2;
        Integer num6;
        int i12;
        jq7 jq7Var;
        boolean z4;
        jq7 jq7Var2;
        w13 w13Var;
        boolean z5;
        int i13;
        String str;
        lw7 lw7Var4;
        int i14;
        int i15;
        boolean z6;
        qw7 qw7Var3;
        AccessibilityEvent accessibilityEventJ;
        lw7 lw7Var5;
        Object obj;
        String strA;
        zg zgVar = this;
        ks3 ks3Var2 = ks3Var;
        Integer num7 = 64;
        ArrayList arrayList4 = zgVar.N0;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr3 = ks3Var2.b;
        long[] jArr3 = ks3Var2.a;
        int i16 = 2;
        int length = jArr3.length - 2;
        int i17 = 0;
        Integer num8 = 0;
        if (length < 0) {
            return;
        }
        int i18 = 0;
        while (true) {
            long j = jArr3[i18];
            int i19 = i16;
            int i20 = length;
            byte b3 = 7;
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i21 = 8;
                int i22 = 8 - ((~(i18 - i20)) >>> 31);
                long j2 = j;
                int i23 = i17;
                while (i23 < i22) {
                    if ((j2 & 255) < 128) {
                        int i24 = iArr3[(i18 << 3) + i23];
                        rw7 rw7Var = (rw7) zgVar.I0.b(i24);
                        if (rw7Var == null) {
                            i2 = i23;
                            num3 = num7;
                            arrayList2 = arrayList5;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i3 = i21;
                            i4 = i22;
                            i5 = i18;
                            b = b3;
                            num4 = num8;
                        } else {
                            lw7 lw7Var6 = rw7Var.a;
                            tq5 tq5Var = lw7Var6.X;
                            byte b4 = b3;
                            sa saVar = (sa) ks3Var2.b(i24);
                            int i25 = i21;
                            qw7 qw7Var4 = saVar != null ? saVar.a : null;
                            if (qw7Var4 == null) {
                                throw wl1.e("no value for specified key");
                            }
                            p74 p74Var3 = qw7Var4.c;
                            lw7 lw7Var7 = qw7Var4.d;
                            iArr2 = iArr3;
                            int i26 = qw7Var4.f;
                            jArr2 = jArr3;
                            tq5 tq5Var2 = lw7Var7.X;
                            i5 = i18;
                            Object[] objArr = tq5Var2.b;
                            Object[] objArr2 = tq5Var2.c;
                            long[] jArr4 = tq5Var2.a;
                            i2 = i23;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                lw7Var = lw7Var6;
                                lw7 lw7Var8 = lw7Var7;
                                int i27 = 0;
                                z2 = false;
                                while (true) {
                                    long j3 = jArr4[i27];
                                    p74 p74Var4 = p74Var3;
                                    i4 = i22;
                                    if ((((~j3) << b4) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i28 = 8 - ((~(i27 - length2)) >>> 31);
                                        long j4 = j3;
                                        int i29 = 0;
                                        while (i29 < i28) {
                                            if ((j4 & 255) < 128) {
                                                int i30 = (i27 << 3) + i29;
                                                Object obj2 = objArr[i30];
                                                Object obj3 = objArr2[i30];
                                                vw7 vw7Var = (vw7) obj2;
                                                i9 = length2;
                                                vw7 vw7Var2 = tw7.w;
                                                if (tt3.o0(vw7Var, vw7Var2)) {
                                                    i10 = i29;
                                                } else {
                                                    i10 = i29;
                                                    if (!tt3.o0(vw7Var, tw7.x)) {
                                                        i11 = i27;
                                                        z4 = false;
                                                    }
                                                    if (z4) {
                                                        vw7 vw7Var3 = tw7.d;
                                                        if (tt3.o0(vw7Var, vw7Var3)) {
                                                            obj3.getClass();
                                                            String str2 = (String) obj3;
                                                            boolean zC = tq5Var.c(vw7Var3);
                                                            int i31 = i25;
                                                            if (zC) {
                                                                zgVar.A(i24, i31, str2);
                                                            }
                                                        } else {
                                                            int i32 = i25;
                                                            if (tt3.o0(vw7Var, tw7.b)) {
                                                                z(zgVar, zgVar.v(i24), 2048, num7, i32);
                                                                z(zgVar, zgVar.v(i24), 2048, num8, i32);
                                                            } else if (tt3.o0(vw7Var, tw7.M)) {
                                                                z(zgVar, zgVar.v(i24), 2048, 8192, 8);
                                                                z(zgVar, zgVar.v(i24), 2048, num8, 8);
                                                            } else if (tt3.o0(vw7Var, tw7.P)) {
                                                                z(zgVar, zgVar.v(i24), 2048, 3072, 8);
                                                            } else if (tt3.o0(vw7Var, tw7.c)) {
                                                                z(zgVar, zgVar.v(i24), 2048, num7, 8);
                                                                z(zgVar, zgVar.v(i24), 2048, num8, 8);
                                                            } else {
                                                                vw7 vw7Var4 = tw7.L;
                                                                arrayList3 = arrayList5;
                                                                if (tt3.o0(vw7Var, vw7Var4)) {
                                                                    Object objG = tq5Var2.g(tw7.A);
                                                                    if (objG == null) {
                                                                        objG = null;
                                                                    }
                                                                    zi7 zi7Var = (zi7) objG;
                                                                    if (zi7Var != null && zi7Var.a == 4) {
                                                                        Object objG2 = tq5Var2.g(vw7Var4);
                                                                        if (objG2 == null) {
                                                                            objG2 = null;
                                                                        }
                                                                        if (tt3.o0(objG2, Boolean.TRUE)) {
                                                                            AccessibilityEvent accessibilityEventI = zgVar.i(zgVar.v(i24), 4);
                                                                            lw7 lw7Var9 = lw7Var8;
                                                                            p74Var2 = p74Var4;
                                                                            qw7 qw7Var5 = new qw7(qw7Var4.a, true, p74Var2, lw7Var9);
                                                                            Object objG3 = qw7Var5.k().X.g(tw7.a);
                                                                            if (objG3 == null) {
                                                                                objG3 = null;
                                                                            }
                                                                            List list = (List) objG3;
                                                                            qw7Var2 = qw7Var4;
                                                                            String strA2 = list != null ? sk4.a(list, ",", null, 62) : null;
                                                                            Object objG4 = qw7Var5.k().X.g(tw7.D);
                                                                            if (objG4 == null) {
                                                                                objG4 = null;
                                                                            }
                                                                            List list2 = (List) objG4;
                                                                            lw7Var5 = lw7Var9;
                                                                            if (list2 != null) {
                                                                                obj = null;
                                                                                strA = sk4.a(list2, ",", null, 62);
                                                                            } else {
                                                                                obj = null;
                                                                                strA = null;
                                                                            }
                                                                            if (strA2 != null) {
                                                                                accessibilityEventI.setContentDescription(strA2);
                                                                            }
                                                                            if (strA != null) {
                                                                                accessibilityEventI.getText().add(strA);
                                                                            }
                                                                            zgVar.x(accessibilityEventI);
                                                                        } else {
                                                                            lw7Var5 = lw7Var8;
                                                                            p74Var2 = p74Var4;
                                                                            obj = null;
                                                                            qw7Var2 = qw7Var4;
                                                                            z(zgVar, zgVar.v(i24), 2048, num8, 8);
                                                                        }
                                                                    } else {
                                                                        lw7Var5 = lw7Var8;
                                                                        p74Var2 = p74Var4;
                                                                        obj = null;
                                                                        qw7Var2 = qw7Var4;
                                                                        z(zgVar, zgVar.v(i24), 2048, num7, 8);
                                                                        z(zgVar, zgVar.v(i24), 2048, num8, 8);
                                                                    }
                                                                    i12 = i24;
                                                                    num5 = num7;
                                                                    b2 = b4;
                                                                    lw7Var3 = lw7Var5;
                                                                } else {
                                                                    lw7 lw7Var10 = lw7Var8;
                                                                    p74Var2 = p74Var4;
                                                                    qw7Var2 = qw7Var4;
                                                                    if (tt3.o0(vw7Var, tw7.a)) {
                                                                        int iV = zgVar.v(i24);
                                                                        obj3.getClass();
                                                                        zgVar.y(iV, 2048, 4, (List) obj3);
                                                                        i12 = i24;
                                                                        num5 = num7;
                                                                        b2 = b4;
                                                                        lw7Var3 = lw7Var10;
                                                                    } else {
                                                                        vw7 vw7Var5 = tw7.H;
                                                                        String str3 = "";
                                                                        if (tt3.o0(vw7Var, vw7Var5)) {
                                                                            if (tq5Var2.c(kw7.k)) {
                                                                                Object objG5 = tq5Var.g(vw7Var5);
                                                                                if (objG5 == null) {
                                                                                    objG5 = null;
                                                                                }
                                                                                cp cpVar = (cp) objG5;
                                                                                if (cpVar == null) {
                                                                                    cpVar = "";
                                                                                }
                                                                                Object objG6 = tq5Var2.g(vw7Var5);
                                                                                if (objG6 == null) {
                                                                                    objG6 = null;
                                                                                }
                                                                                CharSequence charSequence = (cp) objG6;
                                                                                if (charSequence == null) {
                                                                                    charSequence = "";
                                                                                }
                                                                                CharSequence charSequenceI = I(charSequence);
                                                                                int length3 = cpVar.length();
                                                                                int length4 = charSequence.length();
                                                                                int i33 = length3 > length4 ? length4 : length3;
                                                                                Integer num9 = num8;
                                                                                int i34 = 0;
                                                                                while (true) {
                                                                                    i14 = length3;
                                                                                    if (i34 >= i33) {
                                                                                        num5 = num7;
                                                                                        break;
                                                                                    }
                                                                                    num5 = num7;
                                                                                    if (cpVar.charAt(i34) != charSequence.charAt(i34)) {
                                                                                        break;
                                                                                    }
                                                                                    i34++;
                                                                                    length3 = i14;
                                                                                    num7 = num5;
                                                                                }
                                                                                int i35 = 0;
                                                                                while (true) {
                                                                                    if (i35 >= i33 - i34) {
                                                                                        i15 = i35;
                                                                                        break;
                                                                                    }
                                                                                    i15 = i35;
                                                                                    if (cpVar.charAt((i14 - 1) - i35) != charSequence.charAt((length4 - 1) - i15)) {
                                                                                        break;
                                                                                    } else {
                                                                                        i35 = i15 + 1;
                                                                                    }
                                                                                }
                                                                                int i36 = (i14 - i15) - i34;
                                                                                int i37 = (length4 - i15) - i34;
                                                                                vw7 vw7Var6 = tw7.O;
                                                                                boolean zC2 = tq5Var.c(vw7Var6);
                                                                                boolean zC3 = tq5Var2.c(vw7Var6);
                                                                                boolean zC4 = tq5Var.c(tw7.H);
                                                                                boolean z7 = zC4 && !zC2 && zC3;
                                                                                boolean z8 = zC4 && zC2 && !zC3;
                                                                                if (z7 || z8) {
                                                                                    int iV2 = zgVar.v(i24);
                                                                                    Integer numValueOf = Integer.valueOf(length4);
                                                                                    z6 = z8;
                                                                                    i12 = i24;
                                                                                    lw7Var4 = lw7Var10;
                                                                                    qw7Var3 = qw7Var2;
                                                                                    num8 = num9;
                                                                                    accessibilityEventJ = zgVar.j(iV2, num8, num9, numValueOf, charSequenceI);
                                                                                } else {
                                                                                    AccessibilityEvent accessibilityEventI2 = zgVar.i(zgVar.v(i24), 16);
                                                                                    accessibilityEventI2.setFromIndex(i34);
                                                                                    accessibilityEventI2.setRemovedCount(i36);
                                                                                    accessibilityEventI2.setAddedCount(i37);
                                                                                    accessibilityEventI2.setBeforeText(cpVar);
                                                                                    accessibilityEventI2.getText().add(charSequenceI);
                                                                                    z6 = z8;
                                                                                    i12 = i24;
                                                                                    accessibilityEventJ = accessibilityEventI2;
                                                                                    lw7Var4 = lw7Var10;
                                                                                    qw7Var3 = qw7Var2;
                                                                                    num8 = num9;
                                                                                }
                                                                                accessibilityEventJ.setClassName("android.widget.EditText");
                                                                                if (Build.VERSION.SDK_INT >= 37) {
                                                                                    ug.b(qw7Var3, accessibilityEventJ);
                                                                                }
                                                                                zgVar.x(accessibilityEventJ);
                                                                                if (z7 || z6) {
                                                                                    long j5 = ((q79) lw7Var4.b(tw7.I)).a;
                                                                                    qw7Var2 = qw7Var3;
                                                                                    accessibilityEventJ.setFromIndex((int) (j5 >> 32));
                                                                                    accessibilityEventJ.setToIndex((int) (j5 & 4294967295L));
                                                                                    zgVar.x(accessibilityEventJ);
                                                                                } else {
                                                                                    qw7Var2 = qw7Var3;
                                                                                }
                                                                            } else {
                                                                                i12 = i24;
                                                                                num5 = num7;
                                                                                lw7Var4 = lw7Var10;
                                                                                z(zgVar, zgVar.v(i12), 2048, Integer.valueOf(i19), 8);
                                                                            }
                                                                            num6 = num8;
                                                                            lw7Var3 = lw7Var4;
                                                                        } else {
                                                                            i12 = i24;
                                                                            num5 = num7;
                                                                            lw7Var3 = lw7Var10;
                                                                            vw7 vw7Var7 = tw7.I;
                                                                            if (tt3.o0(vw7Var, vw7Var7)) {
                                                                                Object objG7 = tq5Var2.g(vw7Var5);
                                                                                if (objG7 == null) {
                                                                                    objG7 = null;
                                                                                }
                                                                                cp cpVar2 = (cp) objG7;
                                                                                if (cpVar2 != null && (str = cpVar2.Y) != null) {
                                                                                    str3 = str;
                                                                                }
                                                                                long j6 = ((q79) lw7Var3.b(vw7Var7)).a;
                                                                                num6 = num8;
                                                                                zgVar = this;
                                                                                zgVar.x(zgVar.j(zgVar.v(i12), Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str3.length()), I(str3)));
                                                                                zgVar.B(i26);
                                                                            } else {
                                                                                num6 = num8;
                                                                                if (tt3.o0(vw7Var, vw7Var2) || tt3.o0(vw7Var, tw7.x)) {
                                                                                    zgVar.r(p74Var2);
                                                                                    int size = arrayList4.size();
                                                                                    int i38 = 0;
                                                                                    while (true) {
                                                                                        if (i38 >= size) {
                                                                                            jq7Var2 = null;
                                                                                            break;
                                                                                        } else {
                                                                                            if (((jq7) arrayList4.get(i38)).X == i12) {
                                                                                                jq7Var2 = (jq7) arrayList4.get(i38);
                                                                                                break;
                                                                                            }
                                                                                            i38++;
                                                                                        }
                                                                                    }
                                                                                    jq7Var2.getClass();
                                                                                    Object objG8 = tq5Var2.g(vw7Var2);
                                                                                    if (objG8 == null) {
                                                                                        objG8 = null;
                                                                                    }
                                                                                    jq7Var2.i0 = (yp7) objG8;
                                                                                    Object objG9 = tq5Var2.g(tw7.x);
                                                                                    if (objG9 == null) {
                                                                                        objG9 = null;
                                                                                    }
                                                                                    jq7Var2.j0 = (yp7) objG9;
                                                                                    if (jq7Var2.Y.contains(jq7Var2)) {
                                                                                        b2 = 7;
                                                                                        zgVar.h0.getSnapshotObserver().a.c(jq7Var2, zgVar.O0, new r4(jq7Var2, zgVar, b2));
                                                                                    }
                                                                                } else if (tt3.o0(vw7Var, tw7.l)) {
                                                                                    obj3.getClass();
                                                                                    if (((Boolean) obj3).booleanValue()) {
                                                                                        i13 = 8;
                                                                                        zgVar.x(zgVar.i(zgVar.v(i26), 8));
                                                                                    } else {
                                                                                        i13 = 8;
                                                                                    }
                                                                                    z(zgVar, zgVar.v(i26), 2048, num6, i13);
                                                                                } else {
                                                                                    vw7 vw7Var8 = kw7.x;
                                                                                    if (tt3.o0(vw7Var, vw7Var8)) {
                                                                                        List list3 = (List) lw7Var3.b(vw7Var8);
                                                                                        Object objG10 = tq5Var.g(vw7Var8);
                                                                                        if (objG10 == null) {
                                                                                            objG10 = null;
                                                                                        }
                                                                                        List list4 = (List) objG10;
                                                                                        if (list4 != null) {
                                                                                            uq5 uq5Var = lp7.a;
                                                                                            uq5 uq5Var2 = new uq5();
                                                                                            int size2 = list3.size();
                                                                                            for (int i39 = 0; i39 < size2; i39++) {
                                                                                                uq5Var2.a(((rq1) list3.get(i39)).a);
                                                                                            }
                                                                                            uq5 uq5Var3 = new uq5();
                                                                                            int size3 = list4.size();
                                                                                            for (int i40 = 0; i40 < size3; i40++) {
                                                                                                uq5Var3.a(((rq1) list4.get(i40)).a);
                                                                                            }
                                                                                            z5 = z2 || !uq5Var2.equals(uq5Var3);
                                                                                        } else if (z2 || !list3.isEmpty()) {
                                                                                        }
                                                                                        z2 = z5;
                                                                                    } else if (z2 || !(obj3 instanceof u3)) {
                                                                                        z2 = true;
                                                                                    } else {
                                                                                        u3 u3Var = (u3) obj3;
                                                                                        Object objG11 = tq5Var.g(vw7Var);
                                                                                        if (objG11 == null) {
                                                                                            objG11 = null;
                                                                                        }
                                                                                        if (u3Var != objG11) {
                                                                                            if (objG11 instanceof u3) {
                                                                                                String str4 = u3Var.a;
                                                                                                u3 u3Var2 = (u3) objG11;
                                                                                                w13 w13Var2 = u3Var2.b;
                                                                                                if (tt3.o0(str4, u3Var2.a) && (((w13Var = u3Var.b) != null || w13Var2 == null) && (w13Var == null || w13Var2 != null))) {
                                                                                                }
                                                                                            }
                                                                                            z2 = true;
                                                                                        }
                                                                                        z2 = false;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        b2 = 7;
                                                                    }
                                                                }
                                                                num6 = num8;
                                                            }
                                                        }
                                                        i12 = i24;
                                                        num5 = num7;
                                                        arrayList3 = arrayList5;
                                                        b2 = b4;
                                                        lw7Var3 = lw7Var8;
                                                        p74Var2 = p74Var4;
                                                        qw7Var2 = qw7Var4;
                                                        num6 = num8;
                                                    } else {
                                                        Object objG12 = tq5Var.g(vw7Var);
                                                        if (objG12 == null) {
                                                            objG12 = null;
                                                        }
                                                        if (tt3.o0(obj3, objG12)) {
                                                            i12 = i24;
                                                            num5 = num7;
                                                            arrayList3 = arrayList5;
                                                            b2 = b4;
                                                            lw7Var3 = lw7Var8;
                                                            p74Var2 = p74Var4;
                                                            qw7Var2 = qw7Var4;
                                                            num6 = num8;
                                                        }
                                                    }
                                                }
                                                int size4 = arrayList5.size();
                                                i11 = i27;
                                                int i41 = 0;
                                                while (true) {
                                                    if (i41 >= size4) {
                                                        jq7Var = null;
                                                        break;
                                                    }
                                                    int i42 = size4;
                                                    if (((jq7) arrayList5.get(i41)).X == i24) {
                                                        jq7Var = (jq7) arrayList5.get(i41);
                                                        break;
                                                    } else {
                                                        i41++;
                                                        size4 = i42;
                                                    }
                                                }
                                                if (jq7Var != null) {
                                                    z4 = false;
                                                } else {
                                                    jq7Var = new jq7(i24, arrayList4);
                                                    z4 = true;
                                                }
                                                arrayList4.add(jq7Var);
                                                if (z4) {
                                                }
                                            } else {
                                                i9 = length2;
                                                i10 = i29;
                                                num5 = num7;
                                                arrayList3 = arrayList5;
                                                i11 = i27;
                                                b2 = b4;
                                                lw7Var3 = lw7Var8;
                                                p74Var2 = p74Var4;
                                                qw7Var2 = qw7Var4;
                                                num6 = num8;
                                                i12 = i24;
                                            }
                                            j4 >>= 8;
                                            b4 = b2;
                                            i25 = 8;
                                            i24 = i12;
                                            num8 = num6;
                                            p74Var4 = p74Var2;
                                            length2 = i9;
                                            i27 = i11;
                                            num7 = num5;
                                            i29 = i10 + 1;
                                            qw7Var4 = qw7Var2;
                                            lw7Var8 = lw7Var3;
                                            arrayList5 = arrayList3;
                                        }
                                        i7 = length2;
                                        i6 = i24;
                                        num3 = num7;
                                        arrayList2 = arrayList5;
                                        i8 = i27;
                                        b = b4;
                                        lw7Var2 = lw7Var8;
                                        p74Var = p74Var4;
                                        z = true;
                                        qw7Var = qw7Var4;
                                        num4 = num8;
                                        if (i28 != i25) {
                                            break;
                                        }
                                    } else {
                                        i7 = length2;
                                        i6 = i24;
                                        num3 = num7;
                                        arrayList2 = arrayList5;
                                        i8 = i27;
                                        b = b4;
                                        lw7Var2 = lw7Var8;
                                        p74Var = p74Var4;
                                        z = true;
                                        qw7Var = qw7Var4;
                                        num4 = num8;
                                    }
                                    int i43 = i7;
                                    int i44 = i8;
                                    if (i44 == i43) {
                                        break;
                                    }
                                    b4 = b;
                                    i24 = i6;
                                    p74Var3 = p74Var;
                                    i22 = i4;
                                    i25 = 8;
                                    length2 = i43;
                                    i27 = i44 + 1;
                                    num8 = num4;
                                    qw7Var4 = qw7Var;
                                    num7 = num3;
                                    lw7Var8 = lw7Var2;
                                    arrayList5 = arrayList2;
                                }
                            } else {
                                qw7Var = qw7Var4;
                                i6 = i24;
                                lw7Var = lw7Var6;
                                num3 = num7;
                                arrayList2 = arrayList5;
                                i4 = i22;
                                b = b4;
                                z = true;
                                num4 = num8;
                                z2 = false;
                            }
                            if (!z2) {
                                Iterator it = lw7Var.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!qw7Var.k().X.c((vw7) ((Map.Entry) it.next()).getKey())) {
                                            z3 = z;
                                            break;
                                        }
                                    } else {
                                        z3 = false;
                                        break;
                                    }
                                }
                                z2 = z3;
                            }
                            if (z2) {
                                int iV3 = zgVar.v(i6);
                                i3 = 8;
                                z(zgVar, iV3, 2048, num4, 8);
                            } else {
                                i3 = 8;
                            }
                        }
                    }
                    j2 >>= i3;
                    byte b5 = b;
                    i23 = i2 + 1;
                    b3 = b5;
                    i21 = i3;
                    num8 = num4;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    i18 = i5;
                    i22 = i4;
                    arrayList5 = arrayList2;
                    num7 = num3;
                    ks3Var2 = ks3Var;
                }
                num = num7;
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                int i45 = i18;
                num2 = num8;
                if (i22 != i21) {
                    return;
                } else {
                    i = i45;
                }
            } else {
                num = num7;
                arrayList = arrayList5;
                iArr = iArr3;
                jArr = jArr3;
                num2 = num8;
                i = i18;
            }
            if (i == i20) {
                return;
            }
            i18 = i + 1;
            ks3Var2 = ks3Var;
            length = i20;
            num8 = num2;
            i16 = i19;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList5 = arrayList;
            num7 = num;
            i17 = 0;
        }
    }

    public final boolean D(qw7 qw7Var, int i, int i2, boolean z) {
        String strN;
        lw7 lw7Var = qw7Var.d;
        int i3 = qw7Var.f;
        vw7 vw7Var = kw7.j;
        if (lw7Var.X.c(vw7Var) && l80.H(qw7Var)) {
            x13 x13Var = (x13) ((u3) qw7Var.d.b(vw7Var)).b;
            if (x13Var != null) {
                return ((Boolean) x13Var.d(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.v0) && (strN = n(qw7Var)) != null) {
            if (i < 0 || i != i2 || i2 > strN.length()) {
                i = -1;
            }
            this.v0 = i;
            boolean z2 = strN.length() > 0;
            x(j(v(i3), z2 ? Integer.valueOf(this.v0) : null, z2 ? Integer.valueOf(this.v0) : null, z2 ? Integer.valueOf(strN.length()) : null, strN));
            B(i3);
            return true;
        }
        return false;
    }

    public final Rect F(float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = Float.floatToRawIntBits(f);
        rg rgVar = this.h0;
        long jQ = rgVar.q((Float.floatToRawIntBits(f2) & 4294967295L) | (jFloatToRawIntBits << 32));
        long jQ2 = rgVar.q((Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
        int i = (int) (jQ >> 32);
        int i2 = (int) (jQ2 >> 32);
        int i3 = (int) (jQ & 4294967295L);
        int i4 = (int) (jQ2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    public final void J(zp5 zp5Var) {
        pm androidViewsHandler$ui;
        HashMap<p74, km> layoutNodeToHolder;
        pm androidViewsHandler$ui2;
        p74 p74VarU;
        lw7 lw7VarW;
        HashMap<p74, km> layoutNodeToHolder2;
        qt qtVar = this.x0;
        int i = qtVar.Z;
        for (int i2 = 0; i2 < i; i2++) {
            p74 p74Var = (p74) qtVar.Y[i2];
            boolean zH = p74Var.H();
            rg rgVar = this.h0;
            if (zH && ((androidViewsHandler$ui2 = rgVar.getAndroidViewsHandler$ui()) == null || (layoutNodeToHolder2 = androidViewsHandler$ui2.getLayoutNodeToHolder()) == null || !layoutNodeToHolder2.containsKey(p74Var))) {
                p74 p74Var2 = null;
                if (!p74Var.J0.g(8)) {
                    p74VarU = p74Var.u();
                    while (true) {
                        if (p74VarU == null) {
                            p74VarU = null;
                            break;
                        } else if (p74VarU.J0.g(8)) {
                            break;
                        } else {
                            p74VarU = p74VarU.u();
                        }
                    }
                } else {
                    p74VarU = p74Var;
                }
                if (p74VarU != null && (lw7VarW = p74VarU.w()) != null) {
                    if (!lw7VarW.Z) {
                        p74 p74VarU2 = p74VarU.u();
                        while (true) {
                            if (p74VarU2 == null) {
                                break;
                            }
                            lw7 lw7VarW2 = p74VarU2.w();
                            if (lw7VarW2 != null && lw7VarW2.Z) {
                                p74Var2 = p74VarU2;
                                break;
                            }
                            p74VarU2 = p74VarU2.u();
                        }
                        if (p74Var2 != null) {
                            p74VarU = p74Var2;
                        }
                    }
                    int i3 = p74VarU.Y;
                    if (zp5Var.a(i3)) {
                        z(this, v(i3), 2048, 1, 8);
                    }
                }
            }
            if (p74Var.H() && ((androidViewsHandler$ui = rgVar.getAndroidViewsHandler$ui()) == null || (layoutNodeToHolder = androidViewsHandler$ui.getLayoutNodeToHolder()) == null || !layoutNodeToHolder.containsKey(p74Var))) {
                int i4 = p74Var.Y;
                yp7 yp7Var = (yp7) this.r0.b(i4);
                yp7 yp7Var2 = (yp7) this.s0.b(i4);
                if (yp7Var != null || yp7Var2 != null) {
                    AccessibilityEvent accessibilityEventI = i(i4, 4096);
                    if (yp7Var != null) {
                        accessibilityEventI.setScrollX((int) ((Number) yp7Var.a.a()).floatValue());
                        accessibilityEventI.setMaxScrollX((int) ((Number) yp7Var.b.a()).floatValue());
                    }
                    if (yp7Var2 != null) {
                        accessibilityEventI.setScrollY((int) ((Number) yp7Var2.a.a()).floatValue());
                        accessibilityEventI.setMaxScrollY((int) ((Number) yp7Var2.b.a()).floatValue());
                    }
                    x(accessibilityEventI);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x013f, code lost:
    
        r28 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0149, code lost:
    
        if (((r7 & ((~r7) << 6)) & r20) == 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014b, code lost:
    
        r25 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K() {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        int i2;
        int iNumberOfTrailingZeros;
        char c2;
        zp5 zp5Var = new zp5();
        zp5 zp5Var2 = this.C0;
        int[] iArr = zp5Var2.b;
        long[] jArr3 = zp5Var2.a;
        int length = jArr3.length - 2;
        yp5 yp5Var = this.I0;
        int i3 = 8;
        if (length >= 0) {
            int i4 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j5 = jArr3[i4];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j5 & 255) < 128) {
                            int i7 = iArr[(i4 << 3) + i6];
                            c2 = c3;
                            sa saVar = (sa) m().b(i7);
                            qw7 qw7Var = saVar != null ? saVar.a : null;
                            if (qw7Var != null) {
                                if (!qw7Var.d.X.c(tw7.d)) {
                                    zp5Var.a(i7);
                                    rw7 rw7Var = (rw7) yp5Var.b(i7);
                                    if (rw7Var != null) {
                                        Object objG = rw7Var.a.X.g(tw7.d);
                                        str = objG != 0 ? objG : null;
                                    }
                                    A(i7, 32, str);
                                }
                            }
                        } else {
                            c2 = c3;
                        }
                        j5 >>= 8;
                        i6++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i5 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i4 == length) {
                    break;
                } else {
                    i4++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        int[] iArr2 = zp5Var.b;
        long[] jArr4 = zp5Var.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i8 = 0;
            while (true) {
                long j6 = jArr4[i8];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i9 = 8 - ((~(i8 - length2)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j6 & j2) < j) {
                            int i11 = iArr2[(i8 << 3) + i10];
                            int iHashCode = Integer.hashCode(i11) * (-862048943);
                            int i12 = iHashCode ^ (iHashCode << 16);
                            int i13 = i12 & 127;
                            int i14 = zp5Var2.c;
                            int i15 = (i12 >>> 7) & i14;
                            i = i3;
                            int i16 = 0;
                            while (true) {
                                long[] jArr5 = zp5Var2.a;
                                int i17 = i15 >> 3;
                                jArr2 = jArr4;
                                int i18 = (i15 & 7) << 3;
                                j4 = j6;
                                long j7 = (jArr5[i17] >>> i18) | ((jArr5[i17 + 1] << (64 - i18)) & ((-i18) >> 63));
                                int i19 = i14;
                                long j8 = (i13 * 72340172838076673L) ^ j7;
                                long j9 = (j8 - 72340172838076673L) & (~j8) & j3;
                                while (true) {
                                    if (j9 == 0) {
                                        break;
                                    }
                                    iNumberOfTrailingZeros = (i15 + (Long.numberOfTrailingZeros(j9) >> 3)) & i19;
                                    int i20 = i19;
                                    if (zp5Var2.b[iNumberOfTrailingZeros] == i11) {
                                        break;
                                    }
                                    j9 &= j9 - 1;
                                    i19 = i20;
                                }
                                i16 += 8;
                                i15 = (i15 + i16) & i2;
                                jArr4 = jArr2;
                                i14 = i2;
                                j6 = j4;
                            }
                            int i21 = iNumberOfTrailingZeros;
                            if (i21 >= 0) {
                                zp5Var2.g(i21);
                            }
                        } else {
                            jArr2 = jArr4;
                            j4 = j6;
                            i = i3;
                        }
                        j6 = j4 >> i;
                        i10++;
                        i3 = i;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i9 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i8 == length2) {
                    break;
                }
                i8++;
                jArr4 = jArr;
                i3 = 8;
            }
        }
        yp5Var.c();
        ks3 ks3VarM = m();
        int[] iArr3 = ks3VarM.b;
        Object[] objArr = ks3VarM.c;
        long[] jArr6 = ks3VarM.a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i22 = 0;
            while (true) {
                long j10 = jArr6[i22];
                if ((((~j10) << c) & j10 & j3) != j3) {
                    int i23 = 8 - ((~(i22 - length3)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j10 & j2) < j) {
                            int i25 = (i22 << 3) + i24;
                            int i26 = iArr3[i25];
                            qw7 qw7Var2 = ((sa) objArr[i25]).a;
                            lw7 lw7Var = qw7Var2.d;
                            vw7 vw7Var = tw7.d;
                            if (lw7Var.X.c(vw7Var) && zp5Var2.a(i26)) {
                                A(i26, 16, (String) qw7Var2.d.b(vw7Var));
                            }
                            yp5Var.i(i26, new rw7(qw7Var2, m()));
                        }
                        j10 >>= 8;
                    }
                    if (i23 != 8) {
                        break;
                    }
                }
                if (i22 == length3) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        this.J0 = new rw7(this.h0.getSemanticsOwner().a(), m());
    }

    @Override // defpackage.x3
    public final n85 a(View view) {
        return this.l0;
    }

    public final void c(sa saVar, p4 p4Var, boolean z, int i) {
        AccessibilityNodeInfo accessibilityNodeInfo = p4Var.a;
        qw7 qw7Var = saVar.a;
        rg rgVar = this.h0;
        pm androidViewsHandler$ui = rgVar.getAndroidViewsHandler$ui();
        km kmVar = androidViewsHandler$ui != null ? androidViewsHandler$ui.getLayoutNodeToHolder().get(qw7Var.c) : null;
        if (kmVar != null) {
            accessibilityNodeInfo.addChild(kmVar);
        } else {
            Object objG = qw7Var.k().X.g(tw7.o);
            boolean zO0 = tt3.o0(objG != null ? objG : null, Boolean.TRUE);
            if (z || !zO0) {
                accessibilityNodeInfo.addChild(rgVar, qw7Var.f);
            }
        }
        this.L0.f(qw7Var.f, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, p4 p4Var, String str, Bundle bundle) {
        qw7 qw7Var;
        RectF[] rectFArr;
        int i2;
        int i3;
        int i4;
        c79 c79Var;
        qc7 qc7Var;
        AccessibilityNodeInfo accessibilityNodeInfo = p4Var.a;
        sa saVar = (sa) m().b(i);
        if (saVar == null || (qw7Var = saVar.a) == null) {
            return;
        }
        p74 p74Var = qw7Var.c;
        lw7 lw7Var = qw7Var.d;
        tq5 tq5Var = lw7Var.X;
        String strN = n(qw7Var);
        if (tt3.o0(str, this.F0)) {
            int iD = this.D0.d(i, -1);
            if (iD != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD);
                return;
            }
            return;
        }
        if (tt3.o0(str, this.G0)) {
            int iD2 = this.E0.d(i, -1);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        boolean zC = tq5Var.c(kw7.a);
        rg rgVar = this.h0;
        int i5 = 0;
        if (zC && bundle != null && tt3.o0(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i6 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i7 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i7 > 0 && i6 >= 0) {
                if (i6 < (strN != null ? strN.length() : Integer.MAX_VALUE)) {
                    c79 c79VarJ = a52.J(lw7Var);
                    if (c79VarJ == null) {
                        rectFArr = null;
                    } else {
                        lq3 lq3Var = (lq3) p74Var.J0.d;
                        if (!lq3Var.g1.r0) {
                            lq3Var = null;
                        }
                        if (lq3Var != null) {
                            long jM0 = lq3Var.m0(0L);
                            qc7 qc7VarG = qw7Var.g();
                            RectF[] rectFArr2 = new RectF[i7];
                            while (i5 < i7) {
                                int i8 = i6 + i5;
                                if (i8 >= c79VarJ.a.a.Y.length()) {
                                    i3 = i6;
                                    i4 = i7;
                                    c79Var = c79VarJ;
                                    qc7Var = qc7VarG;
                                    i2 = i5;
                                } else {
                                    qc7 qc7VarJ = c79VarJ.b(i8).j(jM0);
                                    if ((qc7VarJ.h(qc7VarG) ? qc7VarJ.f(qc7VarG) : null) != null) {
                                        i2 = i5;
                                        long jQ = rgVar.q((Float.floatToRawIntBits(r9.a) << 32) | (Float.floatToRawIntBits(r9.b) & 4294967295L));
                                        long jQ2 = rgVar.q((Float.floatToRawIntBits(r9.d) & 4294967295L) | (Float.floatToRawIntBits(r9.c) << 32));
                                        int i9 = (int) (jQ >> 32);
                                        i3 = i6;
                                        i4 = i7;
                                        int i10 = (int) (jQ2 >> 32);
                                        c79Var = c79VarJ;
                                        qc7Var = qc7VarG;
                                        int i11 = (int) (jQ & 4294967295L);
                                        int i12 = (int) (jQ2 & 4294967295L);
                                        rectFArr2[i2] = new RectF(Math.min(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)), Math.min(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12)), Math.max(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)), Math.max(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12)));
                                    }
                                }
                                i5 = i2 + 1;
                                c79VarJ = c79Var;
                                i7 = i4;
                                qc7VarG = qc7Var;
                                i6 = i3;
                            }
                            rectFArr = rectFArr2;
                        }
                    }
                    if (rectFArr == null) {
                        return;
                    }
                    accessibilityNodeInfo.getExtras().putParcelableArray(str, rectFArr);
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        vw7 vw7Var = tw7.B;
        if (tq5Var.c(vw7Var) && bundle != null && tt3.o0(str, "androidx.compose.ui.semantics.testTag")) {
            Object objG = tq5Var.g(vw7Var);
            String str2 = (String) (objG == null ? null : objG);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (tt3.o0(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, qw7Var.f);
            return;
        }
        if (tt3.o0(str, "androidx.compose.ui.semantics.shapeType")) {
            Object objG2 = tq5Var.g(tw7.T);
            p08 p08Var = (p08) (objG2 == null ? null : objG2);
            if (p08Var != null) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                qc7 qc7VarO = o(qw7Var, rect, p08Var);
                float f = qc7VarO.b;
                float f2 = qc7VarO.a;
                m52 m52VarA = p08Var.a(qc7VarO.d(), p74Var.D0, rgVar.getDensity());
                if (m52VarA instanceof u26) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", E(m52VarA, f2, f));
                    return;
                } else if (m52VarA instanceof v26) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", E(m52VarA, f2, f));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", G(m52VarA));
                    return;
                } else if (!(m52VarA instanceof t26)) {
                    k91.d();
                    return;
                } else {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", H(m52VarA, f2, f));
                    return;
                }
            }
            return;
        }
        if (tt3.o0(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object objG3 = tq5Var.g(tw7.T);
            p08 p08Var2 = (p08) (objG3 == null ? null : objG3);
            if (p08Var2 != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                qc7 qc7VarO2 = o(qw7Var, rect2, p08Var2);
                Rect rectE = E(p08Var2.a(qc7VarO2.d(), p74Var.D0, rgVar.getDensity()), qc7VarO2.a, qc7VarO2.b);
                if (rectE != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectE);
                    return;
                }
                return;
            }
            return;
        }
        if (tt3.o0(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object objG4 = tq5Var.g(tw7.T);
            p08 p08Var3 = (p08) (objG4 == null ? null : objG4);
            if (p08Var3 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                float[] fArrG = G(p08Var3.a(o(qw7Var, rect3, p08Var3).d(), p74Var.D0, rgVar.getDensity()));
                if (fArrG != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrG);
                    return;
                }
                return;
            }
            return;
        }
        if (!tt3.o0(str, "androidx.compose.ui.semantics.shapeRegion")) {
            if (Build.VERSION.SDK_INT < 37 || !tt3.o0(str, "android.view.accessibility.extra.DATA_RENDERING_INFO_KEY")) {
                return;
            }
            ug.a(qw7Var, accessibilityNodeInfo);
            return;
        }
        Object objG5 = tq5Var.g(tw7.T);
        p08 p08Var4 = (p08) (objG5 == null ? null : objG5);
        if (p08Var4 != null) {
            Rect rect4 = new Rect();
            accessibilityNodeInfo.getBoundsInScreen(rect4);
            qc7 qc7VarO3 = o(qw7Var, rect4, p08Var4);
            Region regionH = H(p08Var4.a(qc7VarO3.d(), p74Var.D0, rgVar.getDensity()), qc7VarO3.a, qc7VarO3.b);
            if (regionH != null) {
                accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionH);
            }
        }
    }

    public final Rect e(sa saVar) {
        qs3 qs3Var = saVar.b;
        return F(qs3Var.a, qs3Var.b, qs3Var.c, qs3Var.d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b8, code lost:
    
        if (defpackage.s38.z0(r7, r0) == r5) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006f A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x0083, B:37:0x0092, B:39:0x009b, B:40:0x009e, B:41:0x009f, B:20:0x0040, B:23:0x0047, B:33:0x007d), top: B:48:0x0022, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00b8 -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fk1 fk1Var) {
        xg xgVar;
        zp5 zp5Var;
        zf0 zf0Var;
        zp5 zp5Var2;
        zf0 zf0Var2;
        Object objB;
        if (fk1Var instanceof xg) {
            xgVar = (xg) fk1Var;
            int i = xgVar.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xgVar.l0 = i - Integer.MIN_VALUE;
            } else {
                xgVar = new xg(this, fk1Var);
            }
        }
        Object obj = xgVar.j0;
        int i2 = xgVar.l0;
        qt qtVar = this.x0;
        jm1 jm1Var = jm1.X;
        try {
            if (i2 == 0) {
                x32.R(obj);
                zp5Var = new zp5();
                hg0 hg0Var = this.y0;
                hg0Var.getClass();
                zf0Var = new zf0(hg0Var);
                xgVar.h0 = zp5Var;
                xgVar.i0 = zf0Var;
                xgVar.l0 = 1;
                objB = zf0Var.b(xgVar);
                if (objB != jm1Var) {
                }
            } else if (i2 == 1) {
                zf0Var2 = xgVar.i0;
                zp5Var2 = xgVar.h0;
                x32.R(obj);
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zf0Var2 = xgVar.i0;
                zp5Var2 = xgVar.h0;
                x32.R(obj);
                zp5Var = zp5Var2;
                zf0Var = zf0Var2;
                xgVar.h0 = zp5Var;
                xgVar.i0 = zf0Var;
                xgVar.l0 = 1;
                objB = zf0Var.b(xgVar);
                if (objB != jm1Var) {
                    return jm1Var;
                }
                zf0 zf0Var3 = zf0Var;
                zp5Var2 = zp5Var;
                obj = objB;
                zf0Var2 = zf0Var3;
                if (((Boolean) obj).booleanValue()) {
                    qtVar.clear();
                    return dj9.a;
                }
                zf0Var2.c();
                if (q()) {
                    Trace.beginSection("Compose:semantics:boundUpdates");
                    try {
                        J(zp5Var2);
                        zp5Var2.b();
                        Trace.endSection();
                        Handler handler = this.h0.getHandler();
                        if (!this.K0 && handler != null) {
                            this.K0 = true;
                            handler.post(this.M0);
                        }
                    } finally {
                    }
                }
                qtVar.clear();
                this.r0.c();
                this.s0.c();
                long j = this.k0;
                xgVar.h0 = zp5Var2;
                xgVar.i0 = zf0Var2;
                xgVar.l0 = 2;
            }
        } catch (Throwable th) {
            qtVar.clear();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(int i, long j, boolean z) {
        vw7 vw7Var;
        int i2;
        if (tt3.o0(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            ks3 ks3VarM = m();
            if (!dy5.c(j, 9205357640488583168L) && (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                if (z) {
                    vw7Var = tw7.x;
                } else {
                    if (z) {
                        k91.d();
                        return false;
                    }
                    vw7Var = tw7.w;
                }
                Object[] objArr = ks3VarM.c;
                long[] jArr = ks3VarM.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((j2 & 255) < 128) {
                                    sa saVar = (sa) objArr[(i3 << 3) + i6];
                                    qs3 qs3Var = saVar.b;
                                    i2 = i4;
                                    float f = qs3Var.a;
                                    float f2 = qs3Var.b;
                                    float f3 = qs3Var.c;
                                    float f4 = qs3Var.d;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                                    if ((fIntBitsToFloat2 < f4) & (fIntBitsToFloat >= f) & (fIntBitsToFloat < f3) & (fIntBitsToFloat2 >= f2)) {
                                        Object objG = saVar.a.d.X.g(vw7Var);
                                        if (objG == null) {
                                            objG = null;
                                        }
                                        yp7 yp7Var = (yp7) objG;
                                        if (yp7Var != null) {
                                            boolean z3 = yp7Var.c;
                                            int i7 = z3 ? -i : i;
                                            if (i == 0 && z3) {
                                                i7 = -1;
                                            }
                                            f13 f13Var = yp7Var.a;
                                            if (i7 < 0) {
                                                if (((Number) f13Var.a()).floatValue() > 0.0f) {
                                                    z2 = true;
                                                }
                                            } else if (((Number) f13Var.a()).floatValue() < ((Number) yp7Var.b.a()).floatValue()) {
                                            }
                                        }
                                    }
                                } else {
                                    i2 = i4;
                                }
                                j2 >>= i2;
                                i6++;
                                i4 = i2;
                            }
                            if (i5 != i4) {
                                return z2;
                            }
                        }
                        if (i3 == length) {
                            return z2;
                        }
                        i3++;
                    }
                }
            }
        }
        return false;
    }

    public final void h() {
        Trace.beginSection("Compose:semantics:sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (q()) {
                w(this.h0.getSemanticsOwner().a(), this.J0);
            }
            Trace.endSection();
            Trace.beginSection("Compose:semantics:sendSemanticsPropertyChangeEvents");
            try {
                C(m());
                Trace.endSection();
                Trace.beginSection("Compose:semantics:updateSemanticsNodesCopyAndPanes");
                try {
                    K();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final AccessibilityEvent i(int i, int i2) {
        sa saVar;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        rg rgVar = this.h0;
        accessibilityEventObtain.setPackageName(rgVar.getContext().getPackageName());
        accessibilityEventObtain.setSource(rgVar, i);
        if (q() && (saVar = (sa) m().b(i)) != null) {
            qw7 qw7Var = saVar.a;
            accessibilityEventObtain.setPassword(qw7Var.d.X.c(tw7.O));
            Object objG = qw7Var.d.X.g(tw7.o);
            if (objG == null) {
                objG = null;
            }
            boolean zO0 = tt3.o0(objG, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                y3.i(accessibilityEventObtain, zO0);
            }
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent j(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventI = i(i, 8192);
        if (num != null) {
            accessibilityEventI.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventI.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventI.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventI.getText().add(charSequence);
        }
        return accessibilityEventI;
    }

    public final int k(qw7 qw7Var) {
        lw7 lw7Var = qw7Var.d;
        if (!lw7Var.X.c(tw7.a)) {
            vw7 vw7Var = tw7.I;
            if (lw7Var.X.c(vw7Var)) {
                return (int) (((q79) lw7Var.b(vw7Var)).a & 4294967295L);
            }
        }
        return this.v0;
    }

    public final int l(qw7 qw7Var) {
        lw7 lw7Var = qw7Var.d;
        if (!lw7Var.X.c(tw7.a)) {
            vw7 vw7Var = tw7.I;
            if (lw7Var.X.c(vw7Var)) {
                return (int) (((q79) lw7Var.b(vw7Var)).a >> 32);
            }
        }
        return this.v0;
    }

    public final ks3 m() {
        if (this.z0) {
            this.z0 = false;
            rg rgVar = this.h0;
            this.B0 = rr5.K(rgVar.getSemanticsOwner(), new a6((byte) 24));
            if (q()) {
                yp5 yp5Var = this.B0;
                Resources resources = rgVar.getContext().getResources();
                wp5 wp5Var = this.D0;
                wp5Var.a();
                wp5 wp5Var2 = this.E0;
                wp5Var2.a();
                sa saVar = (sa) yp5Var.b(-1);
                qw7 qw7Var = saVar != null ? saVar.a : null;
                qw7Var.getClass();
                ArrayList arrayListB = xw7.b(qw7Var, new t0(yp5Var, (byte) 7), new y(resources, yp5Var, (byte) 14), r55.Y(qw7Var));
                int i = 1;
                int size = arrayListB.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((qw7) arrayListB.get(i - 1)).f;
                        int i3 = ((qw7) arrayListB.get(i)).f;
                        wp5Var.f(i2, i3);
                        wp5Var2.f(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.B0;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0075 A[LOOP:0: B:4:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0078 A[EDGE_INSN: B:47:0x0078->B:37:0x0078 BREAK  A[LOOP:0: B:4:0x0016->B:36:0x0075], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qc7 o(qw7 qw7Var, Rect rect, p08 p08Var) {
        yg ygVar = new yg(p08Var);
        p74 p74Var = qw7Var.c;
        kl5 kl5Var = (kl5) p74Var.J0.g;
        b02 b02Var = null;
        if ((kl5Var.h0 & 8) != 0) {
            loop0: while (true) {
                if (kl5Var == null) {
                    break;
                }
                if ((kl5Var.Z & 8) != 0) {
                    kl5 kl5VarT0 = kl5Var;
                    dr5 dr5Var = null;
                    while (kl5VarT0 != null) {
                        if (kl5VarT0 instanceof ow7) {
                            ((ow7) kl5VarT0).Z0(ygVar);
                            if (ygVar.X) {
                                b02Var = kl5VarT0;
                                break loop0;
                            }
                        } else if ((kl5VarT0.Z & 8) != 0 && (kl5VarT0 instanceof c02)) {
                            int i = 0;
                            for (kl5 kl5Var2 = ((c02) kl5VarT0).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                if ((kl5Var2.Z & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        kl5VarT0 = kl5Var2;
                                    } else {
                                        if (dr5Var == null) {
                                            dr5Var = new dr5(new kl5[16]);
                                        }
                                        if (kl5VarT0 != null) {
                                            dr5Var.b(kl5VarT0);
                                            kl5VarT0 = null;
                                        }
                                        dr5Var.b(kl5Var2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        kl5VarT0 = eh9.t0(dr5Var);
                    }
                    if ((kl5Var.h0 & 8) != 0) {
                        break;
                    }
                    kl5Var = kl5Var.j0;
                } else if ((kl5Var.h0 & 8) != 0) {
                }
            }
        }
        b02 b02Var2 = (ow7) b02Var;
        if (b02Var2 == null || !((kl5) b02Var2).X.r0) {
            return w02.v((yv5) p74Var.J0.e, false);
        }
        yv5 yv5VarZ0 = eh9.z0(b02Var2);
        qc7 qc7VarK0 = w02.T(yv5VarZ0).k0(yv5VarZ0, false);
        Rect rectF = F(qc7VarK0.a, qc7VarK0.b, qc7VarK0.c, qc7VarK0.d);
        float f = rectF.left - rect.left;
        float f2 = rectF.top - rect.top;
        return new qc7(f, f2, rectF.width() + f, rectF.height() + f2);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.h0.getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.M0);
        }
    }

    public final boolean p() {
        if1 composeViewContext = this.h0.getComposeViewContext();
        return composeViewContext.l && composeViewContext.k.a.isEnabled();
    }

    public final boolean q() {
        if (!p()) {
            return false;
        }
        if1 composeViewContext = this.h0.getComposeViewContext();
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = composeViewContext.n;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = composeViewContext.k.a.getEnabledAccessibilityServiceList(-1);
            composeViewContext.n = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    public final void r(p74 p74Var) {
        if (this.x0.add(p74Var)) {
            this.y0.b(dj9.a);
        }
    }

    public final int v(int i) {
        if (i == this.h0.getSemanticsOwner().a().f) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(qw7 qw7Var, rw7 rw7Var) {
        int[] iArr = ts3.a;
        zp5 zp5Var = new zp5();
        List listI = qw7Var.i((4 & 1) != 0 ? !qw7Var.b : false, (4 & 2) == 0);
        p74 p74Var = qw7Var.c;
        int size = listI.size();
        for (int i = 0; i < size; i++) {
            qw7 qw7Var2 = (qw7) listI.get(i);
            ks3 ks3VarM = m();
            int i2 = qw7Var2.f;
            if (ks3VarM.a(i2)) {
                if (!rw7Var.b.c(i2)) {
                    r(p74Var);
                    return;
                }
                zp5Var.a(i2);
            }
        }
        zp5 zp5Var2 = rw7Var.b;
        int[] iArr2 = zp5Var2.b;
        long[] jArr = zp5Var2.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !zp5Var.c(iArr2[(i3 << 3) + i5])) {
                            r(p74Var);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 == length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List listI2 = qw7Var.i((4 & 1) != 0 ? !qw7Var.b : false, (4 & 2) == 0);
        int size2 = listI2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            qw7 qw7Var3 = (qw7) listI2.get(i6);
            rw7 rw7Var2 = (rw7) this.I0.b(qw7Var3.f);
            if (rw7Var2 != null && m().a(qw7Var3.f)) {
                w(qw7Var3, rw7Var2);
            }
        }
    }

    public final boolean x(AccessibilityEvent accessibilityEvent) {
        if (!q()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.q0 = true;
        }
        try {
            return ((Boolean) this.j0.b(accessibilityEvent)).booleanValue();
        } finally {
            this.q0 = false;
        }
    }

    public final boolean y(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !q()) {
            return false;
        }
        AccessibilityEvent accessibilityEventI = i(i, i2);
        if (num != null) {
            accessibilityEventI.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventI.setContentDescription(sk4.a(list, ",", null, 62));
        }
        return x(accessibilityEventI);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
