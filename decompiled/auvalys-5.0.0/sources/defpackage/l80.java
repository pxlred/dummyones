package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class l80 {
    public static ExecutorService a;
    public static final ce1 f;
    public static final ce1 j;
    public static final ce1 k;
    public static final ce1 m;
    public static final o4 r;
    public static final o4 s;
    public static final int[] t;
    public static final Object u;
    public static final kb0 b = new kb0(-1.0f);
    public static final kb0 c = new kb0(1.0f);
    public static final rx d = new rx();
    public static final ce1 e = new ce1(-22313826, false, new wa1(2));
    public static final ce1 g = new ce1(570930476, false, new wa1(3));
    public static final ce1 h = new ce1(-978326050, false, new je1(10));
    public static final ce1 i = new ce1(-570858027, false, new je1(11));
    public static final ce1 l = new ce1(83008621, false, new ie1(5));
    public static final ce1 n = new ce1(-1000353242, false, new me1(12));
    public static final int[] o = new int[0];
    public static final long[] p = new long[0];
    public static final Object[] q = new Object[0];

    static {
        byte b2 = 9;
        f = new ce1(-138147575, false, new je1(b2));
        byte b3 = 4;
        j = new ce1(1933221273, false, new wa1(b3));
        k = new ce1(-63595601, false, new ie1(b3));
        m = new ce1(-910870273, false, new ke1(b2));
        Boolean bool = Boolean.FALSE;
        r = new o4(bool, (byte) 1);
        s = new o4(bool, (byte) 1);
        t = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};
        u = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [df1, v67] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [w23] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Integer] */
    public static final List A(r78 r78Var, Integer num, int i2, Integer num2) {
        int iD;
        int iR;
        lq5 lq5Var;
        if (r78Var.w || r78Var.o() == 0) {
            return ge2.X;
        }
        ?? v67Var = new v67(r78Var, (byte) 1);
        if (num2 != null) {
            iD = num2.intValue();
        } else {
            iD = r78Var.v;
            if (iD < 0) {
                iD = r78Var.D(i2, r78Var.b);
            }
        }
        if (num == 0) {
            int iM = r78Var.i - r78Var.M(r78Var.q(i2), r78Var.b);
            yp5 yp5Var = r78Var.s;
            num = Integer.valueOf(iM + ((yp5Var == null || (lq5Var = (lq5) yp5Var.b(i2)) == null) ? 0 : lq5Var.b));
        }
        int iQ = r78Var.q(i2) * 5;
        int[] iArr = r78Var.b;
        if (iQ < iArr.length) {
            iR = r78Var.r(i2);
        } else {
            int iD2 = iD >= 0 ? r78Var.D(iD, iArr) : iD;
            iR = r78Var.r(iD);
            int i3 = iD;
            iD = iD2;
            i2 = i3;
        }
        while (i2 >= 0) {
            v67Var.l(iR, (r78Var.b[(r78Var.q(i2) * 5) + 1] & 536870912) != 0 ? r78Var.s(i2) : kf1.a, r78Var.N(i2), num);
            num = r78Var.b(i2);
            if (iD >= 0) {
                int iD3 = r78Var.D(iD, r78Var.b);
                iR = r78Var.r(iD);
                int i4 = iD;
                iD = iD3;
                i2 = i4;
            } else {
                i2 = iD;
            }
        }
        return (ArrayList) v67Var.a;
    }

    public static ll5 B(ll5 ll5Var) {
        return ll5Var.c(new jy0(new qg0((byte) 21)));
    }

    public static final wo E(wo woVar) {
        wo woVarC = woVar.c();
        int iB = woVarC.b();
        for (int i2 = 0; i2 < iB; i2++) {
            woVarC.e(woVar.a(i2), i2);
        }
        return woVarC;
    }

    public static final js2 F(js2 js2Var) {
        return ((js2Var instanceof qj8) || (js2Var instanceof t42)) ? js2Var : new t42(js2Var);
    }

    public static final void G(r74 r74Var, float f2, long j2, float f3, float f4, bq8 bq8Var, long j3) {
        float fMin = Math.min(bq8Var.a, r74Var.D0(f3));
        float f5 = bq8Var.a;
        int i2 = (int) (j2 >> 32);
        float fIntBitsToFloat = (Float.intBitsToFloat(i2) - fMin) - (fMin == f5 ? 0.0f : f5 / 4.0f);
        float fIntBitsToFloat2 = (Float.intBitsToFloat(i2) * f2) + f4;
        if (fIntBitsToFloat <= fIntBitsToFloat2) {
            fMin = Math.max(0.0f, fMin - (fIntBitsToFloat2 - fIntBitsToFloat));
            fIntBitsToFloat = fIntBitsToFloat2;
        }
        if (fMin > 0.0f) {
            if (bq8Var.c == 1) {
                n92.X0(r74Var, j3, fMin / 2.0f, (Float.floatToRawIntBits(fIntBitsToFloat + r1) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) / 2.0f) & 4294967295L), 0.0f, null, 0, 120);
            } else {
                n92.I0(r74Var, j3, (Float.floatToRawIntBits((Float.intBitsToFloat((int) (j2 & 4294967295L)) - fMin) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), (Float.floatToRawIntBits(fMin) << 32) | (Float.floatToRawIntBits(fMin) & 4294967295L), 0.0f, null, 0, 120);
            }
        }
    }

    public static final boolean H(qw7 qw7Var) {
        lw7 lw7VarK = qw7Var.k();
        return !lw7VarK.X.c(tw7.j);
    }

    public static final void I(rc4 rc4Var) {
        t69 t69Var = rc4Var.e;
        if (t69Var != null) {
            rc4Var.v.b(h69.a((h69) rc4Var.d.Y, null, 0L, 3));
            q69 q69Var = t69Var.a;
            AtomicReference atomicReference = q69Var.b;
            while (true) {
                if (atomicReference.compareAndSet(t69Var, null)) {
                    q69Var.a.d();
                    break;
                } else if (atomicReference.get() != t69Var) {
                    break;
                }
            }
        }
        rc4Var.e = null;
    }

    public static final Integer J(n78 n78Var, ag1 ag1Var, int i2, int i3) {
        Integer numJ;
        int[] iArr = n78Var.b;
        while (true) {
            if (i2 >= i3) {
                return null;
            }
            int i4 = iArr[(i2 * 5) + 3] + i2;
            if (n78Var.j(i2) && n78Var.i(i2) == 206 && tt3.o0(n78Var.p(i2, iArr), pf1.e)) {
                Object objH = n78Var.h(i2, 0);
                he7 he7Var = objH instanceof he7 ? (he7) objH : null;
                Object objA = he7Var != null ? he7Var.a() : null;
                y23 y23Var = objA instanceof y23 ? (y23) objA : null;
                if (y23Var != null && y23Var.X == ag1Var) {
                    return Integer.valueOf(i2);
                }
            }
            if (n78Var.d(i2) && (numJ = J(n78Var, ag1Var, i2 + 1, i4)) != null) {
                return Integer.valueOf(numJ.intValue());
            }
            i2 = i4;
        }
    }

    public static hl3 K(hl3 hl3Var, String str) {
        e86 e86Var = di3.a;
        return wl1.f(hl3Var, str);
    }

    public static synchronized Executor L() {
        ExecutorService executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor = a;
        if (executorServiceNewSingleThreadExecutor == null) {
            String str = ao9.a;
            executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new pg1("ExoPlayer:BackgroundExecutor", (byte) 1));
            a = executorServiceNewSingleThreadExecutor;
        }
        return executorServiceNewSingleThreadExecutor;
    }

    public static final boolean M(qw7 qw7Var) {
        Object objG = qw7Var.d.X.g(tw7.M);
        if (objG == null) {
            objG = null;
        }
        tb9 tb9Var = (tb9) objG;
        tq5 tq5Var = qw7Var.d.X;
        Object objG2 = tq5Var.g(tw7.A);
        if (objG2 == null) {
            objG2 = null;
        }
        zi7 zi7Var = (zi7) objG2;
        boolean z = tb9Var != null;
        Object objG3 = tq5Var.g(tw7.L);
        if (((Boolean) (objG3 != null ? objG3 : null)) == null || (zi7Var != null && zi7Var.a == 4)) {
            return z;
        }
        return true;
    }

    public static final String N(qw7 qw7Var, Resources resources) throws Resources.NotFoundException {
        lw7 lw7Var = qw7Var.d;
        lw7 lw7Var2 = qw7Var.d;
        Object objG = lw7Var.X.g(tw7.b);
        String string = null;
        if (objG == null) {
            objG = null;
        }
        tq5 tq5Var = lw7Var2.X;
        Object objG2 = tq5Var.g(tw7.M);
        if (objG2 == null) {
            objG2 = null;
        }
        tb9 tb9Var = (tb9) objG2;
        Object objG3 = tq5Var.g(tw7.A);
        if (objG3 == null) {
            objG3 = null;
        }
        zi7 zi7Var = (zi7) objG3;
        if (tb9Var != null) {
            int iOrdinal = tb9Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        k91.d();
                        return null;
                    }
                    if (objG == null) {
                        objG = resources.getString(R.string.indeterminate);
                    }
                } else if (zi7Var != null && zi7Var.a == 2 && objG == null) {
                    objG = resources.getString(R.string.state_off);
                }
            } else if (zi7Var != null && zi7Var.a == 2 && objG == null) {
                objG = resources.getString(R.string.state_on);
            }
        }
        Object objG4 = tq5Var.g(tw7.L);
        if (objG4 == null) {
            objG4 = null;
        }
        Boolean bool = (Boolean) objG4;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((zi7Var == null || zi7Var.a != 4) && objG == null) {
                objG = zBooleanValue ? resources.getString(R.string.selected) : resources.getString(R.string.not_selected);
            }
        }
        Object objG5 = tq5Var.g(tw7.c);
        if (objG5 == null) {
            objG5 = null;
        }
        ty6 ty6Var = (ty6) objG5;
        if (ty6Var != null) {
            if (ty6Var != ty6.d) {
                if (objG == null) {
                    x31 x31Var = ty6Var.b;
                    float f2 = x31Var.b;
                    float f3 = x31Var.a;
                    float f4 = f2 - f3 == 0.0f ? 0.0f : (ty6Var.a - f3) / (x31Var.b - f3);
                    if (f4 < 0.0f) {
                        f4 = 0.0f;
                    }
                    if (f4 > 1.0f) {
                        f4 = 1.0f;
                    }
                    objG = resources.getString(R.string.template_percent, Integer.valueOf(f4 == 0.0f ? 0 : f4 == 1.0f ? 100 : v62.B(Math.round(f4 * 100.0f), 1, 99)));
                }
            } else if (objG == null) {
                objG = resources.getString(R.string.in_progress);
            }
        }
        vw7 vw7Var = tw7.H;
        if (tq5Var.c(vw7Var)) {
            tq5 tq5Var2 = new qw7(qw7Var.a, true, qw7Var.c, lw7Var2).k().X;
            Object objG6 = tq5Var2.g(tw7.a);
            if (objG6 == null) {
                objG6 = null;
            }
            Collection collection = (Collection) objG6;
            if (collection == null || collection.isEmpty()) {
                Object objG7 = tq5Var2.g(tw7.D);
                if (objG7 == null) {
                    objG7 = null;
                }
                Collection collection2 = (Collection) objG7;
                if (collection2 == null || collection2.isEmpty()) {
                    Object objG8 = tq5Var2.g(vw7Var);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    CharSequence charSequence = (CharSequence) objG8;
                    if (charSequence == null || charSequence.length() == 0) {
                        Object objG9 = tq5Var2.g(tw7.v);
                        if (objG9 == null) {
                            objG9 = null;
                        }
                        CharSequence charSequence2 = (CharSequence) objG9;
                        if (charSequence2 == null || charSequence2.length() == 0) {
                            string = resources.getString(R.string.state_empty);
                        }
                    }
                }
            }
            objG = string;
        }
        return (String) objG;
    }

    public static final cp O(qw7 qw7Var) {
        Object objG = qw7Var.d.X.g(tw7.H);
        if (objG == null) {
            objG = null;
        }
        cp cpVar = (cp) objG;
        Object objG2 = qw7Var.d.X.g(tw7.D);
        if (objG2 == null) {
            objG2 = null;
        }
        List list = (List) objG2;
        return cpVar == null ? list != null ? (cp) i81.L0(list) : null : cpVar;
    }

    public static hl3 P() {
        return K(null, "lock");
    }

    public static hl3 Q() {
        return K(tq1.q, "lyrics");
    }

    public static hl3 R() {
        e86 e86Var = di3.a;
        return di3.b() == gi3.Y ? (hl3) n46.a.getValue() : K(tq1.i, "next");
    }

    public static hl3 S(String str) {
        e86 e86Var = di3.a;
        return wl1.g(str, str);
    }

    public static String T(Context context) {
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList = new ArrayList();
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 0);
        if (resolveInfoResolveActivity != null) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            arrayList = arrayList2;
        }
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str2 = (String) obj;
            intent.setPackage(str2);
            if (packageManager.resolveService(intent, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    public static hl3 U() {
        return K(tq1.g, "play");
    }

    public static hl3 V() {
        e86 e86Var = di3.a;
        return di3.b() == gi3.Y ? (hl3) n46.b.getValue() : K(tq1.j, "previous");
    }

    public static final vj8 W(r98 r98Var) {
        vj8 vj8Var = r98Var.X;
        vj8Var.getClass();
        return (vj8) g98.s(vj8Var, r98Var);
    }

    public static hl3 X() {
        return K(tq1.k, "shuffle");
    }

    public static final int Y(r98 r98Var) {
        vj8 vj8Var = r98Var.X;
        vj8Var.getClass();
        return ((vj8) g98.g(vj8Var, r98Var)).e;
    }

    public static hl3 Z() {
        return K(null, "volume");
    }

    public static final void a(ll5 ll5Var, h13 h13Var, lf1 lf1Var, int i2) {
        int i3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-932836462);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= b33Var.i(h13Var) ? 32 : 16;
        }
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            d6.j(b33Var, y06.K(ll5Var, h13Var));
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new r(ll5Var, h13Var, i2, b2);
        }
    }

    public static final int a0(int[] iArr) {
        int length = iArr.length;
        int i2 = -1;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 > i3) {
                i2 = i4;
                i3 = i5;
            }
        }
        return i2;
    }

    public static final void b(List list, Object obj, h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(319634049);
        int i3 = (b33Var.g(list) ? 4 : 2) | i2 | (b33Var.g(obj) ? 32 : 16) | (b33Var.i(h13Var) ? 256 : 128);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            byte b2 = 6;
            o32.a(l68.f(il5.b, 1.0f), new ys(8.0f, true, new qi0(b2)), new ys(8.0f, true, new qi0(b2)), null, 0, 0, rw.Y(-912580058, new z38((Object) list, obj, (Object) h13Var, (byte) 11), b33Var), b33Var, 1573302, 56);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new fq6(list, obj, h13Var, i2, (byte) 1);
        }
    }

    public static final boolean b0(qw7 qw7Var, Resources resources, boolean z) {
        if (rr5.V(qw7Var) || z) {
            return false;
        }
        lw7 lw7Var = qw7Var.d;
        if (lw7Var.Z) {
            return true;
        }
        Object objG = lw7Var.X.g(tw7.a);
        if (objG == null) {
            objG = null;
        }
        List list = (List) objG;
        return !((list != null ? (String) i81.L0(list) : null) == null && O(qw7Var) == null && N(qw7Var, resources) == null && !M(qw7Var)) && c0(qw7Var);
    }

    public static final void c(v09 v09Var, boolean z, f13 f13Var, f13 f13Var2, lf1 lf1Var, int i2) {
        v09Var.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1385667174);
        int i3 = i2 | (b33Var.g(v09Var) ? 4 : 2) | (b33Var.h(z) ? 32 : 16) | (b33Var.i(f13Var) ? 256 : 128) | (b33Var.i(f13Var2) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            w02.d(f13Var2, false, false, false, 0.0f, 0.0f, false, rw.Y(688614556, new rb1(v09Var, z, f13Var, f13Var2, (byte) 6), b33Var), b33Var, ((i3 >> 9) & 14) | 12582912, 126);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zo1((byte) 10, i2, f13Var, (Object) v09Var, (Object) f13Var2, z);
        }
    }

    public static final boolean c0(qw7 qw7Var) {
        if (!qw7Var.n()) {
            List listI = qw7Var.i((4 & 1) != 0 ? !qw7Var.b : false, (4 & 2) == 0);
            int size = listI.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (q42.D((qw7) listI.get(i2))) {
                }
            }
            p74 p74VarU = qw7Var.c.u();
            while (true) {
                if (p74VarU == null) {
                    p74VarU = null;
                    break;
                }
                lw7 lw7VarW = p74VarU.w();
                if (lw7VarW != null && lw7VarW.Z) {
                    break;
                }
                p74VarU = p74VarU.u();
            }
            return !(p74VarU != null);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:216:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05b5 A[PHI: r13 r20 r25
      0x05b5: PHI (r13v27 ol3) = (r13v20 ol3), (r13v28 ol3) binds: [B:272:0x05b3, B:269:0x05a4] A[DONT_GENERATE, DONT_INLINE]
      0x05b5: PHI (r20v14 boolean) = (r20v5 boolean), (r20v16 boolean) binds: [B:272:0x05b3, B:269:0x05a4] A[DONT_GENERATE, DONT_INLINE]
      0x05b5: PHI (r25v6 q69) = (r25v1 q69), (r25v7 q69) binds: [B:272:0x05b3, B:269:0x05a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x066d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x07e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x07ec  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x082f  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x093f  */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v52, types: [ll5] */
    /* JADX WARN: Type inference failed for: r7v1, types: [b33, lf1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final h69 h69Var, final h13 h13Var, final ll5 ll5Var, final b89 b89Var, final w57 w57Var, final h13 h13Var2, final aq5 aq5Var, final nb8 nb8Var, final boolean z, final int i2, final int i3, final ol3 ol3Var, final i54 i54Var, final boolean z2, final boolean z3, final x13 x13Var, lf1 lf1Var, final int i4, final int i5) {
        int i6;
        int i7;
        b33 b33Var;
        dj djVar;
        q26 q26Var;
        ?? r15;
        Object obj;
        int i8;
        t59 t59Var;
        int i9;
        b89 b89Var2;
        int i10;
        wd9 wd9Var;
        xu2 xu2Var;
        xy9 xy9Var;
        t59 t59Var2;
        cp cpVar;
        b33 b33Var2;
        zv2 zv2Var;
        r02 r02Var;
        int i11;
        gy5 gy5Var;
        zh0 zh0Var;
        Object rc4Var;
        boolean z4;
        t12 t12Var;
        final r02 r02Var2;
        gy5 gy5Var2;
        boolean z5;
        boolean z6;
        b33 b33Var3;
        boolean z7;
        h69 h69VarA;
        Object objP;
        b33 b33Var4;
        final zi9 zi9Var;
        Object objP2;
        Object objP3;
        Object objP4;
        int i12;
        ol3 ol3Var2;
        boolean z8;
        q69 q69Var;
        boolean zI;
        Object obj2;
        kv2 kv2Var;
        int i13;
        xu2 xu2Var2;
        zh0 zh0Var2;
        b33 b33Var5;
        boolean z9;
        b69 b69Var;
        rc4 rc4Var2;
        q69 q69Var2;
        ol3 ol3Var3;
        im1 im1Var;
        bf0 bf0Var;
        h69 h69Var2;
        gy5 gy5Var3;
        q69 q69Var3;
        boolean z10;
        boolean z11;
        Object cjVar;
        b69 b69Var2;
        final rc4 rc4Var3;
        gy5 gy5Var4;
        im1 im1Var2;
        ll5 ll5Var2;
        il5 il5Var;
        kv2 kv2Var2;
        aq5 aq5Var2;
        zq5 zq5Var;
        final b69 b69Var3;
        final gy5 gy5Var5;
        final xy9 xy9Var2;
        boolean zI2;
        Object objP5;
        xy9 xy9Var3;
        q69 q69Var4;
        final rc4 rc4Var4;
        gy5 gy5Var6;
        il5 il5VarN;
        boolean zI3;
        Object objP6;
        boolean zI4;
        Object objP7;
        ol3 ol3Var4;
        boolean z12;
        dj djVar2;
        boolean zH;
        Object objP8;
        Object nb8Var2;
        long j2;
        boolean zI5;
        Object objP9;
        ?? r7 = (b33) lf1Var;
        r7.c0(31062401);
        if ((i4 & 6) == 0) {
            i6 = i4 | (r7.g(h69Var) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= r7.i(h13Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= r7.g(ll5Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= r7.g(b89Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= r7.g(w57Var) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i6 |= r7.i(h13Var2) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= r7.g(aq5Var) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= r7.g(nb8Var) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= r7.h(z) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= r7.e(i2) ? 536870912 : 268435456;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (r7.e(i3) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= r7.g(ol3Var) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= r7.g(i54Var) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= r7.h(z2) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i7 |= r7.h(z3) ? 16384 : 8192;
        }
        if ((i5 & 196608) == 0) {
            i7 |= r7.i(x13Var) ? 131072 : 65536;
        }
        int i14 = i7 | 1572864;
        if (r7.S(i6 & 1, ((i6 & 306783379) == 306783378 && (599187 & i14) == 599186) ? false : true)) {
            r7.X();
            if ((i4 & 1) != 0 && !r7.B()) {
                r7.V();
            }
            r7.r();
            Object objP10 = r7.P();
            zh0 zh0Var3 = kf1.a;
            Object obj3 = objP10;
            if (objP10 == zh0Var3) {
                kv2 kv2Var3 = new kv2();
                r7.k0(kv2Var3);
                obj3 = kv2Var3;
            }
            kv2 kv2Var4 = (kv2) obj3;
            Object objP11 = r7.P();
            Object obj4 = objP11;
            if (objP11 == zh0Var3) {
                nc4 nc4Var = oc4.a;
                dj djVar3 = new dj();
                r7.k0(djVar3);
                obj4 = djVar3;
            }
            dj djVar4 = (dj) obj4;
            Object objP12 = r7.P();
            Object obj5 = objP12;
            if (objP12 == zh0Var3) {
                q69 q69Var5 = new q69(djVar4);
                r7.k0(q69Var5);
                obj5 = q69Var5;
            }
            q69 q69Var6 = (q69) obj5;
            r02 r02Var3 = (r02) r7.k(jg1.i);
            zv2 zv2Var2 = (zv2) r7.k(jg1.l);
            long j3 = ((t79) r7.k(u79.a)).b;
            xu2 xu2Var3 = (xu2) r7.k(jg1.j);
            xy9 xy9Var4 = (xy9) r7.k(jg1.w);
            kb8 kb8Var = (kb8) r7.k(jg1.s);
            boolean z13 = i2 == 1 && !z && ol3Var.a;
            q26 q26Var2 = q26.X;
            q26 q26Var3 = z13 ? q26.Y : q26Var2;
            r7.b0(-213744626);
            Object[] objArr = {q26Var3};
            ya4 ya4Var = t59.g;
            boolean zE = r7.e(q26Var3.ordinal());
            Object objP13 = r7.P();
            if (zE || objP13 == zh0Var3) {
                djVar = djVar4;
                q26Var = q26Var3;
                r15 = 0;
                il1 il1Var = new il1(q26Var, false ? 1 : 0);
                r7.k0(il1Var);
                obj = il1Var;
            } else {
                djVar = djVar4;
                q26Var = q26Var3;
                r15 = 0;
                obj = objP13;
            }
            t59 t59Var3 = (t59) f72.V(objArr, ya4Var, (f13) obj, r7, r15);
            r7.q(r15);
            if (((q26) t59Var3.f.getValue()) != q26Var) {
                throw new IllegalArgumentException("Mismatching scroller orientation; ".concat(q26Var == q26Var2 ? "only single-line, non-wrap text fields can scroll horizontally" : "single-line, non-wrap text fields can only scroll horizontally"));
            }
            int i15 = i6 & 14;
            boolean z14 = ((i6 & 57344) == 16384) | (i15 == 4);
            Object objP14 = r7.P();
            if (z14 || objP14 == zh0Var3) {
                wd9 wd9VarY = y76.y(w57Var, h69Var.a);
                gy5 gy5Var7 = wd9VarY.b;
                i8 = 57344;
                q79 q79Var = h69Var.c;
                if (q79Var != null) {
                    long j4 = q79Var.a;
                    int i16 = q79.c;
                    int iN = gy5Var7.n((int) (j4 >> 32));
                    i9 = i15;
                    int iN2 = gy5Var7.n((int) (j4 & 4294967295L));
                    int iMin = Math.min(iN, iN2);
                    int iMax = Math.max(iN, iN2);
                    ap apVar = new ap(wd9VarY.a);
                    t59Var = t59Var3;
                    apVar.Z.add(new zo(new ke8(0L, 0L, (ax2) null, (ww2) null, (xw2) null, (aw2) null, (String) null, 0L, (la0) null, (m69) null, (vw4) null, 0L, l49.c, (g08) null, 61439), iMin, iMax, 8));
                    objP14 = new wd9(apVar.h(), gy5Var7);
                } else {
                    t59Var = t59Var3;
                    i9 = i15;
                    objP14 = wd9VarY;
                }
                r7.k0(objP14);
            } else {
                t59Var = t59Var3;
                i9 = i15;
                i8 = 57344;
            }
            wd9 wd9Var2 = (wd9) objP14;
            cp cpVar2 = wd9Var2.a;
            gy5 gy5Var8 = wd9Var2.b;
            zb7 zb7VarA = r7.A();
            if (zb7VarA == null) {
                qi0.p("no recompose scope found");
                return;
            }
            zb7VarA.f();
            boolean zG = r7.g(kb8Var);
            Object objP15 = r7.P();
            ge2 ge2Var = ge2.X;
            if (zG || objP15 == zh0Var3) {
                b89Var2 = b89Var;
                i10 = i9;
                wd9Var = wd9Var2;
                xu2Var = xu2Var3;
                xy9Var = xy9Var4;
                t59Var2 = t59Var;
                cpVar = cpVar2;
                b33Var2 = r7;
                zv2Var = zv2Var2;
                r02Var = r02Var3;
                i11 = i14;
                gy5Var = gy5Var8;
                zh0Var = zh0Var3;
                z4 = z;
                rc4Var = new rc4(new t12(cpVar, r02Var, zv2Var, b89Var2, ge2Var, z4), zb7VarA, kb8Var);
                b33Var2.k0(rc4Var);
            } else {
                b89Var2 = b89Var;
                cpVar = cpVar2;
                i10 = i9;
                wd9Var = wd9Var2;
                r02Var = r02Var3;
                xu2Var = xu2Var3;
                xy9Var = xy9Var4;
                t59Var2 = t59Var;
                b33Var2 = r7;
                gy5Var = gy5Var8;
                zv2Var = zv2Var2;
                zh0Var = zh0Var3;
                i11 = i14;
                rc4Var = objP15;
                z4 = z;
            }
            final rc4 rc4Var5 = (rc4) rc4Var;
            cp cpVar3 = h69Var.a;
            zh0 zh0Var4 = zh0Var;
            long j5 = h69Var.b;
            rc4Var5.u = h13Var;
            rc4Var5.z = j3;
            h54 h54Var = rc4Var5.r;
            h54Var.b = i54Var;
            h54Var.c = xu2Var;
            rc4Var5.j = cpVar3;
            t12 t12Var2 = rc4Var5.a;
            if (tt3.o0((cp) t12Var2.b, cpVar) && tt3.o0((b89) t12Var2.c, b89Var2) && t12Var2.a == z4 && tt3.o0((r02) t12Var2.d, r02Var) && tt3.o0((List) t12Var2.f, ge2Var) && ((zv2) t12Var2.e) == zv2Var) {
                gy5 gy5Var9 = gy5Var;
                r02Var2 = r02Var;
                gy5Var2 = gy5Var9;
                t12Var = t12Var2;
            } else {
                t12Var = new t12(cpVar, r02Var, zv2Var, b89Var2, ge2Var, z4);
                gy5 gy5Var10 = gy5Var;
                r02Var2 = r02Var;
                gy5Var2 = gy5Var10;
            }
            b89 b89Var3 = b89Var2;
            if (rc4Var5.a != t12Var) {
                rc4Var5.p = true;
            }
            rc4Var5.a = t12Var;
            xd5 xd5Var = rc4Var5.d;
            t69 t69Var = rc4Var5.e;
            xd5Var.getClass();
            q79 q79Var2 = h69Var.c;
            boolean zO0 = tt3.o0(q79Var2, ((xc2) xd5Var.Z).e());
            String str = ((h69) xd5Var.Y).a.Y;
            cp cpVar4 = h69Var.a;
            xu2 xu2Var4 = xu2Var;
            if (!tt3.o0(str, cpVar4.Y)) {
                xd5Var.Z = new xc2(cpVar4, j5);
                z5 = true;
            } else if (q79.b(((h69) xd5Var.Y).b, j5)) {
                z5 = false;
            } else {
                ((xc2) xd5Var.Z).i(q79.f(j5), q79.e(j5));
                z5 = false;
                z6 = true;
                if (q79Var2 != null) {
                    xc2 xc2Var = (xc2) xd5Var.Z;
                    xc2Var.d = -1;
                    xc2Var.e = -1;
                    z7 = z5;
                    b33Var3 = b33Var2;
                } else {
                    b33Var3 = b33Var2;
                    long j6 = q79Var2.a;
                    if (q79.c(j6)) {
                        z7 = z5;
                    } else {
                        z7 = z5;
                        ((xc2) xd5Var.Z).h(q79.f(j6), q79.e(j6));
                    }
                }
                if (z7 && (z6 || zO0)) {
                    h69VarA = h69Var;
                } else {
                    xc2 xc2Var2 = (xc2) xd5Var.Z;
                    xc2Var2.d = -1;
                    xc2Var2.e = -1;
                    h69VarA = h69.a(h69Var, null, 0L, 3);
                }
                h69 h69Var3 = (h69) xd5Var.Y;
                xd5Var.Y = h69VarA;
                if (t69Var != null) {
                    t69Var.a(h69Var3, h69VarA);
                }
                objP = b33Var3.P();
                if (objP != zh0Var4) {
                    objP = new zi9();
                    b33 b33Var6 = b33Var3;
                    b33Var6.k0(objP);
                    b33Var4 = b33Var6;
                } else {
                    b33Var4 = b33Var3;
                }
                zi9Var = (zi9) objP;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (zi9Var.e) {
                    zi9Var.d = Long.valueOf(jCurrentTimeMillis);
                    zi9Var.a(h69Var);
                    objP2 = b33Var4.P();
                    Object obj6 = objP2;
                    if (objP2 == zh0Var4) {
                        im1 im1VarS0 = mj7.s0(b33Var4);
                        b33Var4.k0(im1VarS0);
                        obj6 = im1VarS0;
                    }
                    final im1 im1Var3 = (im1) obj6;
                    objP3 = b33Var4.P();
                    Object obj7 = objP3;
                    if (objP3 == zh0Var4) {
                        bf0 bf0Var2 = new bf0();
                        b33Var4.k0(bf0Var2);
                        obj7 = bf0Var2;
                    }
                    final bf0 bf0Var3 = (bf0) obj7;
                    objP4 = b33Var4.P();
                    Object obj8 = objP4;
                    if (objP4 == zh0Var4) {
                        b69 b69Var4 = new b69(zi9Var);
                        b33Var4.k0(b69Var4);
                        obj8 = b69Var4;
                    }
                    final b69 b69Var5 = (b69) obj8;
                    b69Var5.b = gy5Var2;
                    b69Var5.c = rc4Var5.v;
                    b69Var5.d = rc4Var5;
                    b69Var5.e.setValue(h69Var);
                    b69Var5.v = new q79(j5);
                    b69Var5.g = (e31) b33Var4.k(jg1.g);
                    b69Var5.h = im1Var3;
                    b69Var5.j = (z83) b33Var4.k(jg1.m);
                    b69Var5.k = kv2Var4;
                    final boolean z15 = !z3;
                    b69Var5.l.setValue(Boolean.valueOf(z15));
                    b69Var5.m.setValue(Boolean.valueOf(z2));
                    b33Var4.b0(1966756105);
                    b69Var5.i = ve6.b(eu7.X, b89Var3.a.k, b33Var4, 6);
                    b33Var4.q(false);
                    rc4Var5.b();
                    int i17 = i11;
                    int i18 = i17 & 7168;
                    int i19 = i10;
                    boolean zI6 = b33Var4.i(rc4Var5) | (i18 != 2048) | ((i17 & i8) != 16384) | b33Var4.i(q69Var6) | (i19 != 4);
                    i12 = (i17 & 112) ^ 48;
                    if (i12 <= 32) {
                        ol3Var2 = ol3Var;
                        if (b33Var4.g(ol3Var2)) {
                            z8 = zI6;
                            q69Var = q69Var6;
                        }
                        zI = z8 | z | b33Var4.i(gy5Var2) | b33Var4.i(im1Var3) | b33Var4.i(bf0Var3) | b33Var4.i(b69Var5);
                        Object objP16 = b33Var4.P();
                        if (zI || objP16 == zh0Var4) {
                            kv2Var = kv2Var4;
                            i13 = i19;
                            xu2Var2 = xu2Var4;
                            zh0Var2 = zh0Var4;
                            final q69 q69Var7 = q69Var;
                            final gy5 gy5Var11 = gy5Var2;
                            final ol3 ol3Var5 = ol3Var2;
                            b33Var5 = b33Var4;
                            obj2 = new h13() { // from class: jl1
                                @Override // defpackage.h13
                                public final Object b(Object obj9) {
                                    d79 d79VarD;
                                    ov2 ov2Var = (ov2) obj9;
                                    rc4 rc4Var6 = rc4Var5;
                                    boolean zB = rc4Var6.b();
                                    boolean zB2 = ov2Var.b();
                                    dj9 dj9Var = dj9.a;
                                    if (zB != zB2) {
                                        rc4Var6.f.setValue(Boolean.valueOf(ov2Var.b()));
                                        boolean zB3 = rc4Var6.b();
                                        h69 h69Var4 = h69Var;
                                        gy5 gy5Var12 = gy5Var11;
                                        if (zB3 && z2 && !z3) {
                                            l80.m0(q69Var7, rc4Var6, h69Var4, ol3Var5, gy5Var12);
                                        } else {
                                            l80.I(rc4Var6);
                                        }
                                        if (ov2Var.b() && (d79VarD = rc4Var6.d()) != null) {
                                            rr5.Y(im1Var3, null, null, new cj((Object) bf0Var3, (Object) h69Var4, (Object) rc4Var6, (Object) d79VarD, (Object) gy5Var12, (ek1) null, (byte) 3), 3);
                                        }
                                        if (!ov2Var.b()) {
                                            b69Var5.d(null);
                                        }
                                    }
                                    return dj9Var;
                                }
                            };
                            z9 = z2;
                            b69Var = b69Var5;
                            rc4Var2 = rc4Var5;
                            q69Var2 = q69Var7;
                            ol3Var3 = ol3Var5;
                            im1Var = im1Var3;
                            bf0Var = bf0Var3;
                            h69Var2 = h69Var;
                            gy5Var3 = gy5Var11;
                            b33Var5.k0(obj2);
                        } else {
                            obj2 = objP16;
                            b69Var = b69Var5;
                            kv2Var = kv2Var4;
                            im1Var = im1Var3;
                            q69Var2 = q69Var;
                            xu2Var2 = xu2Var4;
                            z9 = z2;
                            h69Var2 = h69Var;
                            bf0Var = bf0Var3;
                            rc4Var2 = rc4Var5;
                            gy5Var3 = gy5Var2;
                            i13 = i19;
                            zh0Var2 = zh0Var4;
                            ol3Var3 = ol3Var2;
                            b33Var5 = b33Var4;
                        }
                        il5 il5Var2 = il5.b;
                        ll5 ll5VarU = dt1.U(sd0.U(bi1.o(il5Var2, kv2Var), (h13) obj2), z9, aq5Var);
                        zq5 zq5VarT = n62.T(Boolean.valueOf((z9 || z3) ? false : true), b33Var5);
                        boolean zG2 = b33Var5.g(zq5VarT) | b33Var5.i(rc4Var2) | b33Var5.i(q69Var2) | b33Var5.i(b69Var);
                        if (i12 > 32 || !b33Var5.g(ol3Var3)) {
                            q69Var3 = q69Var2;
                            if ((i17 & 48) != 32) {
                                z10 = false;
                            }
                            z11 = zG2 | z10;
                            Object objP17 = b33Var5.P();
                            if (z11 || objP17 == zh0Var2) {
                                b69Var2 = b69Var;
                                rc4Var3 = rc4Var2;
                                gy5Var4 = gy5Var3;
                                im1Var2 = im1Var;
                                ll5Var2 = ll5VarU;
                                il5Var = il5Var2;
                                kv2Var2 = kv2Var;
                                aq5Var2 = aq5Var;
                                cjVar = new cj((Object) rc4Var3, (Object) zq5VarT, (Object) q69Var3, (Object) b69Var2, (Object) ol3Var, (ek1) null, (byte) 2);
                                zq5Var = zq5VarT;
                                b33Var5.k0(cjVar);
                            } else {
                                cjVar = objP17;
                                b69Var2 = b69Var;
                                rc4Var3 = rc4Var2;
                                gy5Var4 = gy5Var3;
                                im1Var2 = im1Var;
                                ll5Var2 = ll5VarU;
                                il5Var = il5Var2;
                                zq5Var = zq5VarT;
                                kv2Var2 = kv2Var;
                                aq5Var2 = aq5Var;
                            }
                            mj7.W(b33Var5, (v13) cjVar, dj9.a);
                            byte b2 = 4;
                            ll5 ll5VarB = xt8.b(il5Var, 8675309, new zh(new fl1(rc4Var3, b2), b2));
                            b69Var3 = b69Var2;
                            final boolean z16 = z9;
                            final kv2 kv2Var5 = kv2Var2;
                            gy5Var5 = gy5Var4;
                            h13 h13Var3 = new h13() { // from class: o59
                                @Override // defpackage.h13
                                public final Object b(Object obj9) {
                                    kb8 kb8Var2;
                                    dy5 dy5Var = (dy5) obj9;
                                    rc4 rc4Var6 = rc4Var3;
                                    if (!rc4Var6.b()) {
                                        kv2.a(kv2Var5);
                                    } else if (!z3 && (kb8Var2 = rc4Var6.c) != null) {
                                        ((e02) kb8Var2).b();
                                    }
                                    if (rc4Var6.b() && z16) {
                                        if (rc4Var6.a() != o83.Y) {
                                            d79 d79VarD = rc4Var6.d();
                                            if (d79VarD != null) {
                                                long j7 = dy5Var.a;
                                                xd5 xd5Var2 = rc4Var6.d;
                                                fl1 fl1Var = rc4Var6.v;
                                                int i20 = gy5Var5.i(d79VarD.b(j7, true));
                                                fl1Var.b(h69.a((h69) xd5Var2.Y, null, or8.a(i20, i20), 5));
                                                if (((cp) rc4Var6.a.b).Y.length() > 0) {
                                                    rc4Var6.k.setValue(o83.Z);
                                                }
                                            }
                                        } else {
                                            b69Var3.d(dy5Var);
                                        }
                                    }
                                    return dj9.a;
                                }
                            };
                            byte b3 = 9;
                            if (z2) {
                                ll5VarB = bi1.n(ll5VarB, new ds7(h13Var3, aq5Var2, b3));
                            }
                            ll5 ll5VarC = xt8.c(ll5VarB, b69Var3.z, b69Var3.y, new zh(b69Var3, b3));
                            on6.a.getClass();
                            ll5 ll5VarL = w22.L(ll5VarC, st3.o);
                            final ll5 ll5VarK = y06.K(il5Var, new s4((Object) rc4Var3, (Object) h69Var2, (Object) gy5Var5, (byte) 14));
                            xy9Var2 = xy9Var;
                            boolean zI7 = b33Var5.i(rc4Var3) | (i18 != 2048) | b33Var5.g(xy9Var2) | b33Var5.i(b69Var3);
                            int i20 = i13;
                            zI2 = zI7 | (i20 != 4) | b33Var5.i(gy5Var5);
                            objP5 = b33Var5.P();
                            if (!zI2 || objP5 == zh0Var2) {
                                final h69 h69Var4 = h69Var2;
                                h13 h13Var4 = new h13() { // from class: kl1
                                    @Override // defpackage.h13
                                    public final Object b(Object obj9) {
                                        t69 t69Var2;
                                        x64 x64Var;
                                        x64 x64Var2;
                                        rc4 rc4Var6 = rc4Var3;
                                        e86 e86Var = rc4Var6.o;
                                        x64 x64Var3 = (x64) obj9;
                                        rc4Var6.h = x64Var3;
                                        d79 d79VarD = rc4Var6.d();
                                        if (d79VarD != null) {
                                            d79VarD.b = x64Var3;
                                        }
                                        if (z2) {
                                            o83 o83VarA = rc4Var6.a();
                                            o83 o83Var = o83.Y;
                                            b69 b69Var6 = b69Var3;
                                            h69 h69Var5 = h69Var4;
                                            if (o83VarA == o83Var) {
                                                if (((Boolean) rc4Var6.l.getValue()).booleanValue() && ((hc4) xy9Var2).a()) {
                                                    b69Var6.s();
                                                } else {
                                                    b69Var6.m();
                                                }
                                                rc4Var6.m.setValue(Boolean.valueOf(lo8.f(b69Var6, true)));
                                                rc4Var6.n.setValue(Boolean.valueOf(lo8.f(b69Var6, false)));
                                                e86Var.setValue(Boolean.valueOf(q79.c(h69Var5.b)));
                                            } else if (rc4Var6.a() == o83.Z) {
                                                e86Var.setValue(Boolean.valueOf(lo8.f(b69Var6, true)));
                                            }
                                            gy5 gy5Var12 = gy5Var5;
                                            l80.j0(rc4Var6, h69Var5, gy5Var12);
                                            d79 d79VarD2 = rc4Var6.d();
                                            if (d79VarD2 != null && (t69Var2 = rc4Var6.e) != null && rc4Var6.b() && (x64Var = d79VarD2.b) != null && x64Var.N() && (x64Var2 = d79VarD2.c) != null) {
                                                c79 c79Var = d79VarD2.a;
                                                kk kkVar = new kk(x64Var, (byte) 12);
                                                qc7 qc7VarR = yd5.R(x64Var);
                                                qc7 qc7VarK0 = x64Var.k0(x64Var2, false);
                                                if (tt3.o0((t69) t69Var2.a.b.get(), t69Var2)) {
                                                    t69Var2.b.c(h69Var5, gy5Var12, c79Var, kkVar, qc7VarR, qc7VarK0);
                                                }
                                            }
                                        }
                                        return dj9.a;
                                    }
                                };
                                xy9Var3 = xy9Var2;
                                b33Var5.k0(h13Var4);
                                objP5 = h13Var4;
                            } else {
                                xy9Var3 = xy9Var2;
                            }
                            final ll5 ll5VarF0 = dt1.f0(il5Var, (h13) objP5);
                            rc4 rc4Var6 = rc4Var3;
                            q69Var4 = q69Var3;
                            ql1 ql1Var = new ql1(wd9Var, h69Var, rc4Var6, z3, z2, gy5Var5, b69Var3, ol3Var, kv2Var2);
                            rc4Var4 = rc4Var6;
                            if (!z2 && !z3 && ((hc4) xy9Var3).a() && q79.c(((q79) rc4Var4.A.getValue()).a) && q79.c(((q79) rc4Var4.B.getValue()).a)) {
                                gy5Var6 = gy5Var5;
                                il5VarN = il5Var;
                            } else {
                                zk8 zk8Var = new zk8(nb8Var, rc4Var4, h69Var, gy5Var5, (byte) 5);
                                rc4Var4 = rc4Var4;
                                gy5Var6 = gy5Var5;
                                il5VarN = bi1.n(il5Var, zk8Var);
                            }
                            zI3 = b33Var5.i(b69Var3);
                            objP6 = b33Var5.P();
                            if (!zI3 || objP6 == zh0Var2) {
                                objP6 = new ll1(b69Var3, (byte) 0);
                                b33Var5.k0(objP6);
                            }
                            mj7.R(b69Var3, (h13) objP6, b33Var5);
                            zI4 = b33Var5.i(rc4Var4) | b33Var5.i(q69Var4) | (i20 != 4) | ((i12 <= 32 && b33Var5.g(ol3Var)) || (i17 & 48) == 32);
                            objP7 = b33Var5.P();
                            if (zI4 || objP7 == zh0Var2) {
                                kb kbVar = new kb((Object) rc4Var4, (Object) q69Var4, (Object) h69Var, (Object) ol3Var, (byte) 8);
                                ol3Var4 = ol3Var;
                                b33Var5.k0(kbVar);
                                objP7 = kbVar;
                            } else {
                                ol3Var4 = ol3Var;
                            }
                            mj7.R(ol3Var4, (h13) objP7, b33Var5);
                            final fl1 fl1Var = rc4Var4.v;
                            final boolean z17 = i2 != 1;
                            final gy5 gy5Var12 = gy5Var6;
                            final int i21 = ol3Var4.e;
                            ll5 ll5VarN = bi1.n(il5Var, new x13() { // from class: g59
                                @Override // defpackage.x13
                                public final Object d(Object obj9, Object obj10, Object obj11) {
                                    ((Integer) obj11).getClass();
                                    b33 b33Var7 = (b33) ((lf1) obj10);
                                    b33Var7.b0(851809892);
                                    Object objP18 = b33Var7.P();
                                    zh0 zh0Var5 = kf1.a;
                                    if (objP18 == zh0Var5) {
                                        objP18 = new p79();
                                        b33Var7.k0(objP18);
                                    }
                                    p79 p79Var = (p79) objP18;
                                    Object objP19 = b33Var7.P();
                                    if (objP19 == zh0Var5) {
                                        objP19 = new bt1();
                                        b33Var7.k0(objP19);
                                    }
                                    f59 f59Var = new f59(rc4Var4, b69Var3, h69Var, z15, z17, p79Var, gy5Var12, zi9Var, (bt1) objP19, fl1Var, i21);
                                    boolean zI8 = b33Var7.i(f59Var);
                                    Object objP20 = b33Var7.P();
                                    if (zI8 || objP20 == zh0Var5) {
                                        w14 w14Var = new w14(1, f59Var, f59.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 8);
                                        b33Var7.k0(w14Var);
                                        objP20 = w14Var;
                                    }
                                    ll5 ll5VarD0 = tt3.D0(il5.b, (h13) ((h23) objP20));
                                    b33Var7.q(false);
                                    return ll5VarD0;
                                }
                            });
                            int i22 = ol3Var4.d;
                            z12 = (i22 == 7 || i22 == 8) ? false : true;
                            boolean zBooleanValue = ((Boolean) zq5Var.getValue()).booleanValue();
                            djVar2 = djVar;
                            zH = b33Var5.h(z12) | b33Var5.i(djVar2);
                            objP8 = b33Var5.P();
                            if (!zH || objP8 == zh0Var2) {
                                objP8 = new tq(z12, djVar2);
                                b33Var5.k0(objP8);
                            }
                            ll5 ll5VarU2 = y76.U(zBooleanValue, z12, (f13) objP8);
                            nb8Var2 = (nf0) b33Var5.k(j40.a);
                            j2 = ((p81) b33Var5.k(j40.b)).a;
                            if (!di9.a(j2, 5620469498617266176L)) {
                                nb8Var2 = new nb8(j2);
                            }
                            zI5 = b33Var5.i(rc4Var4) | b33Var5.g(nb8Var2);
                            objP9 = b33Var5.P();
                            if (!zI5 || objP9 == zh0Var2) {
                                objP9 = new p70((Object) rc4Var4, nb8Var2, (byte) 17);
                                b33Var5.k0(objP9);
                            }
                            ll5 ll5VarC2 = rw.O(ll5Var.c(y06.M(il5Var, (h13) objP9)), djVar2, rc4Var4, b69Var3).c(ll5VarU2).c(ll5Var2);
                            byte b4 = 29;
                            final t59 t59Var4 = t59Var2;
                            final im1 im1Var4 = im1Var2;
                            ll5 ll5VarE = bi1.e(dt1.f0(tt3.E0(tt3.E0(ll5VarC2, new ls7(xu2Var2, rc4Var4, b4)), new z8(rc4Var4, b69Var3, (byte) 13)).c(ll5VarN).c(new jf1(new ge((Object) t59Var4, z2, (Object) aq5Var, (byte) 5))).c(ll5VarL).c(ql1Var), new fl1(rc4Var4, (byte) 0)), new ah8(b69Var3, im1Var4, (byte) 18));
                            final boolean z18 = !z2 && rc4Var4.b() && ((Boolean) rc4Var4.q.getValue()).booleanValue() && ((hc4) xy9Var3).a();
                            final ll5 ll5VarN2 = (z18 || !n55.a()) ? il5Var : bi1.n(il5Var, new yf0(b69Var3, b4));
                            final il5 il5Var3 = il5VarN;
                            final bf0 bf0Var4 = bf0Var;
                            final boolean z19 = z13;
                            final xy9 xy9Var5 = xy9Var3;
                            final rc4 rc4Var7 = rc4Var4;
                            b33Var = b33Var5;
                            e(ll5VarE, b69Var3, rw.Y(-814563849, new v13() { // from class: gl1
                                @Override // defpackage.v13
                                public final Object l(Object obj9, Object obj10) {
                                    lf1 lf1Var2 = (lf1) obj9;
                                    int iIntValue = ((Integer) obj10).intValue();
                                    b33 b33Var7 = (b33) lf1Var2;
                                    if (b33Var7.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        x13Var.d(rw.Y(-44346382, new v13(rc4Var7, i3, i2, z19, z, t59Var4, h69Var, w57Var, il5Var3, ll5VarK, ll5VarF0, ll5VarN2, bf0Var4, b69Var3, z18, z3, xy9Var5, im1Var4, h13Var2, gy5Var12, r02Var2) { // from class: dl1
                                            public final /* synthetic */ rc4 Y;
                                            public final /* synthetic */ byte Z;
                                            public final /* synthetic */ int h0;
                                            public final /* synthetic */ boolean i0;
                                            public final /* synthetic */ t59 j0;
                                            public final /* synthetic */ h69 k0;
                                            public final /* synthetic */ w57 l0;
                                            public final /* synthetic */ ll5 m0;
                                            public final /* synthetic */ ll5 n0;
                                            public final /* synthetic */ ll5 o0;
                                            public final /* synthetic */ ll5 p0;
                                            public final /* synthetic */ bf0 q0;
                                            public final /* synthetic */ b69 r0;
                                            public final /* synthetic */ boolean s0;
                                            public final /* synthetic */ boolean t0;
                                            public final /* synthetic */ xy9 u0;
                                            public final /* synthetic */ im1 v0;
                                            public final /* synthetic */ h13 w0;
                                            public final /* synthetic */ gy5 x0;
                                            public final /* synthetic */ r02 y0;

                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                this.i0 = z;
                                                this.j0 = t59Var;
                                                this.k0 = h69Var;
                                                this.l0 = w57Var;
                                                this.m0 = ll5Var;
                                                this.n0 = ll5Var;
                                                this.o0 = ll5Var;
                                                this.p0 = ll5Var;
                                                this.q0 = bf0Var;
                                                this.r0 = b69Var;
                                                this.s0 = z;
                                                this.t0 = z;
                                                this.u0 = xy9Var;
                                                this.v0 = im1Var;
                                                this.w0 = h13Var;
                                                this.x0 = gy5Var;
                                                this.y0 = r02Var;
                                            }

                                            @Override // defpackage.v13
                                            public final Object l(Object obj11, Object obj12) {
                                                ll5 up9Var;
                                                lf1 lf1Var3 = (lf1) obj11;
                                                int iIntValue2 = ((Integer) obj12).intValue();
                                                b33 b33Var8 = (b33) lf1Var3;
                                                if (b33Var8.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                    final rc4 rc4Var8 = this.Y;
                                                    float f2 = ((d72) rc4Var8.g.getValue()).X;
                                                    ll5 ll5VarI = l68.i(il5.b, f2, d72.b(f2, 0.0f) ? Float.NaN : f2);
                                                    byte b5 = this.Z;
                                                    final int i23 = this.h0;
                                                    s22.v0(b5, i23);
                                                    b89 b89Var4 = this.X;
                                                    if ((b5 != 1 || i23 != Integer.MAX_VALUE) && this.i0) {
                                                        ll5VarI = ll5VarI.c(new m93(b89Var4, b5, i23));
                                                    }
                                                    boolean zI8 = b33Var8.i(rc4Var8);
                                                    Object objP18 = b33Var8.P();
                                                    if (zI8 || objP18 == kf1.a) {
                                                        objP18 = new x6(rc4Var8, (byte) 29);
                                                        b33Var8.k0(objP18);
                                                    }
                                                    f13 f13Var = (f13) objP18;
                                                    t59 t59Var5 = this.j0;
                                                    q26 q26Var4 = (q26) t59Var5.f.getValue();
                                                    final h69 h69Var5 = this.k0;
                                                    long j7 = h69Var5.b;
                                                    int i24 = q79.c;
                                                    int iF = (int) (j7 >> 32);
                                                    long j8 = t59Var5.e;
                                                    if (iF == ((int) (j8 >> 32)) && (iF = (int) (j7 & 4294967295L)) == ((int) (j8 & 4294967295L))) {
                                                        iF = q79.f(j7);
                                                    }
                                                    t59Var5.e = h69Var5.b;
                                                    wd9 wd9VarY2 = y76.y(this.l0, h69Var5.a);
                                                    int iOrdinal = q26Var4.ordinal();
                                                    if (iOrdinal == 0) {
                                                        up9Var = new up9(t59Var5, iF, wd9VarY2, f13Var);
                                                    } else {
                                                        if (iOrdinal != 1) {
                                                            k91.d();
                                                            return null;
                                                        }
                                                        up9Var = new af3(t59Var5, iF, wd9VarY2, f13Var);
                                                    }
                                                    ll5 ll5VarC3 = rr5.C(k46.a(ll5VarI)).c(up9Var).c(this.m0).c(this.n0).c(new f69(b89Var4)).c(this.o0).c(this.p0);
                                                    final bf0 bf0Var5 = this.q0;
                                                    ll5 ll5VarT = s55.t(ll5VarC3, bf0Var5);
                                                    final b69 b69Var6 = this.r0;
                                                    final boolean z20 = this.s0;
                                                    final boolean z21 = this.t0;
                                                    final xy9 xy9Var6 = this.u0;
                                                    final im1 im1Var5 = this.v0;
                                                    final h13 h13Var5 = this.w0;
                                                    final gy5 gy5Var13 = this.x0;
                                                    final r02 r02Var4 = this.y0;
                                                    f72.u(ll5VarT, rw.Y(1412697320, new v13() { // from class: el1
                                                        /* JADX WARN: Removed duplicated region for block: B:20:0x00a1  */
                                                        /* JADX WARN: Removed duplicated region for block: B:27:0x00c0  */
                                                        @Override // defpackage.v13
                                                        /*
                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                        */
                                                        public final Object l(Object obj13, Object obj14) {
                                                            lf1 lf1Var4 = (lf1) obj13;
                                                            int iIntValue3 = ((Integer) obj14).intValue();
                                                            boolean z22 = true;
                                                            b33 b33Var9 = (b33) lf1Var4;
                                                            if (b33Var9.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                                rc4 rc4Var9 = rc4Var8;
                                                                b69 b69Var7 = b69Var6;
                                                                ml1 ml1Var = new ml1(rc4Var9, b69Var7, xy9Var6, im1Var5, h13Var5, h69Var5, gy5Var13, r02Var4, bf0Var5, i23);
                                                                int iHashCode = Long.hashCode(b33Var9.U);
                                                                sb6 sb6VarM = b33Var9.m();
                                                                ll5 ll5VarB2 = bi1.B(b33Var9, il5.b);
                                                                ff1.l.getClass();
                                                                b33Var9.e0();
                                                                if (b33Var9.T) {
                                                                    b33Var9.l(p74.W0);
                                                                } else {
                                                                    b33Var9.n0();
                                                                }
                                                                nl8.B(b33Var9, t.O0, ml1Var);
                                                                nl8.B(b33Var9, t.N0, sb6VarM);
                                                                nl8.B(b33Var9, t.P0, Integer.valueOf(iHashCode));
                                                                nl8.y(b33Var9);
                                                                nl8.B(b33Var9, t.M0, ll5VarB2);
                                                                b33Var9.q(true);
                                                                o83 o83VarA = rc4Var9.a();
                                                                o83 o83Var = o83.X;
                                                                boolean z23 = z20;
                                                                if (o83VarA == o83Var || rc4Var9.c() == null) {
                                                                    z22 = false;
                                                                    l80.m(b69Var7, z22, b33Var9, 0);
                                                                    if (rc4Var9.a() == o83.Z || z21 || !z23) {
                                                                        b33Var9.b0(-713433638);
                                                                        b33Var9.q(false);
                                                                    } else {
                                                                        b33Var9.b0(-713510518);
                                                                        l80.u(b69Var7, b33Var9, 0);
                                                                        b33Var9.q(false);
                                                                    }
                                                                } else {
                                                                    x64 x64VarC = rc4Var9.c();
                                                                    x64VarC.getClass();
                                                                    if (!x64VarC.N() || !z23) {
                                                                    }
                                                                    l80.m(b69Var7, z22, b33Var9, 0);
                                                                    if (rc4Var9.a() == o83.Z) {
                                                                        b33Var9.b0(-713433638);
                                                                        b33Var9.q(false);
                                                                    }
                                                                }
                                                            } else {
                                                                b33Var9.V();
                                                            }
                                                            return dj9.a;
                                                        }
                                                    }, b33Var8), b33Var8, 48);
                                                } else {
                                                    b33Var8.V();
                                                }
                                                return dj9.a;
                                            }
                                        }, b33Var7), b33Var7, 6);
                                    } else {
                                        b33Var7.V();
                                    }
                                    return dj9.a;
                                }
                            }, b33Var), b33Var, 384);
                        } else {
                            q69Var3 = q69Var2;
                        }
                        z10 = true;
                        z11 = zG2 | z10;
                        Object objP172 = b33Var5.P();
                        if (z11) {
                            b69Var2 = b69Var;
                            rc4Var3 = rc4Var2;
                            gy5Var4 = gy5Var3;
                            im1Var2 = im1Var;
                            ll5Var2 = ll5VarU;
                            il5Var = il5Var2;
                            kv2Var2 = kv2Var;
                            aq5Var2 = aq5Var;
                            cjVar = new cj((Object) rc4Var3, (Object) zq5VarT, (Object) q69Var3, (Object) b69Var2, (Object) ol3Var, (ek1) null, (byte) 2);
                            zq5Var = zq5VarT;
                            b33Var5.k0(cjVar);
                            mj7.W(b33Var5, (v13) cjVar, dj9.a);
                            byte b22 = 4;
                            ll5 ll5VarB2 = xt8.b(il5Var, 8675309, new zh(new fl1(rc4Var3, b22), b22));
                            b69Var3 = b69Var2;
                            final boolean z162 = z9;
                            final kv2 kv2Var52 = kv2Var2;
                            gy5Var5 = gy5Var4;
                            h13 h13Var32 = new h13() { // from class: o59
                                @Override // defpackage.h13
                                public final Object b(Object obj9) {
                                    kb8 kb8Var2;
                                    dy5 dy5Var = (dy5) obj9;
                                    rc4 rc4Var62 = rc4Var3;
                                    if (!rc4Var62.b()) {
                                        kv2.a(kv2Var52);
                                    } else if (!z3 && (kb8Var2 = rc4Var62.c) != null) {
                                        ((e02) kb8Var2).b();
                                    }
                                    if (rc4Var62.b() && z162) {
                                        if (rc4Var62.a() != o83.Y) {
                                            d79 d79VarD = rc4Var62.d();
                                            if (d79VarD != null) {
                                                long j7 = dy5Var.a;
                                                xd5 xd5Var2 = rc4Var62.d;
                                                fl1 fl1Var2 = rc4Var62.v;
                                                int i202 = gy5Var5.i(d79VarD.b(j7, true));
                                                fl1Var2.b(h69.a((h69) xd5Var2.Y, null, or8.a(i202, i202), 5));
                                                if (((cp) rc4Var62.a.b).Y.length() > 0) {
                                                    rc4Var62.k.setValue(o83.Z);
                                                }
                                            }
                                        } else {
                                            b69Var3.d(dy5Var);
                                        }
                                    }
                                    return dj9.a;
                                }
                            };
                            byte b32 = 9;
                            if (z2) {
                            }
                            ll5 ll5VarC3 = xt8.c(ll5VarB2, b69Var3.z, b69Var3.y, new zh(b69Var3, b32));
                            on6.a.getClass();
                            ll5 ll5VarL2 = w22.L(ll5VarC3, st3.o);
                            final ll5 ll5VarK2 = y06.K(il5Var, new s4((Object) rc4Var3, (Object) h69Var2, (Object) gy5Var5, (byte) 14));
                            xy9Var2 = xy9Var;
                            boolean zI72 = b33Var5.i(rc4Var3) | (i18 != 2048) | b33Var5.g(xy9Var2) | b33Var5.i(b69Var3);
                            int i202 = i13;
                            zI2 = zI72 | (i202 != 4) | b33Var5.i(gy5Var5);
                            objP5 = b33Var5.P();
                            if (zI2) {
                                final h69 h69Var42 = h69Var2;
                                h13 h13Var42 = new h13() { // from class: kl1
                                    @Override // defpackage.h13
                                    public final Object b(Object obj9) {
                                        t69 t69Var2;
                                        x64 x64Var;
                                        x64 x64Var2;
                                        rc4 rc4Var62 = rc4Var3;
                                        e86 e86Var = rc4Var62.o;
                                        x64 x64Var3 = (x64) obj9;
                                        rc4Var62.h = x64Var3;
                                        d79 d79VarD = rc4Var62.d();
                                        if (d79VarD != null) {
                                            d79VarD.b = x64Var3;
                                        }
                                        if (z2) {
                                            o83 o83VarA = rc4Var62.a();
                                            o83 o83Var = o83.Y;
                                            b69 b69Var6 = b69Var3;
                                            h69 h69Var5 = h69Var42;
                                            if (o83VarA == o83Var) {
                                                if (((Boolean) rc4Var62.l.getValue()).booleanValue() && ((hc4) xy9Var2).a()) {
                                                    b69Var6.s();
                                                } else {
                                                    b69Var6.m();
                                                }
                                                rc4Var62.m.setValue(Boolean.valueOf(lo8.f(b69Var6, true)));
                                                rc4Var62.n.setValue(Boolean.valueOf(lo8.f(b69Var6, false)));
                                                e86Var.setValue(Boolean.valueOf(q79.c(h69Var5.b)));
                                            } else if (rc4Var62.a() == o83.Z) {
                                                e86Var.setValue(Boolean.valueOf(lo8.f(b69Var6, true)));
                                            }
                                            gy5 gy5Var122 = gy5Var5;
                                            l80.j0(rc4Var62, h69Var5, gy5Var122);
                                            d79 d79VarD2 = rc4Var62.d();
                                            if (d79VarD2 != null && (t69Var2 = rc4Var62.e) != null && rc4Var62.b() && (x64Var = d79VarD2.b) != null && x64Var.N() && (x64Var2 = d79VarD2.c) != null) {
                                                c79 c79Var = d79VarD2.a;
                                                kk kkVar = new kk(x64Var, (byte) 12);
                                                qc7 qc7VarR = yd5.R(x64Var);
                                                qc7 qc7VarK0 = x64Var.k0(x64Var2, false);
                                                if (tt3.o0((t69) t69Var2.a.b.get(), t69Var2)) {
                                                    t69Var2.b.c(h69Var5, gy5Var122, c79Var, kkVar, qc7VarR, qc7VarK0);
                                                }
                                            }
                                        }
                                        return dj9.a;
                                    }
                                };
                                xy9Var3 = xy9Var2;
                                b33Var5.k0(h13Var42);
                                objP5 = h13Var42;
                                final ll5 ll5VarF02 = dt1.f0(il5Var, (h13) objP5);
                                rc4 rc4Var62 = rc4Var3;
                                q69Var4 = q69Var3;
                                ql1 ql1Var2 = new ql1(wd9Var, h69Var, rc4Var62, z3, z2, gy5Var5, b69Var3, ol3Var, kv2Var2);
                                rc4Var4 = rc4Var62;
                                if (z2) {
                                    if (!z2 && !z3 && ((hc4) xy9Var3).a() && q79.c(((q79) rc4Var4.A.getValue()).a) && q79.c(((q79) rc4Var4.B.getValue()).a)) {
                                    }
                                    zI3 = b33Var5.i(b69Var3);
                                    objP6 = b33Var5.P();
                                    if (!zI3) {
                                        objP6 = new ll1(b69Var3, (byte) 0);
                                        b33Var5.k0(objP6);
                                        mj7.R(b69Var3, (h13) objP6, b33Var5);
                                        if (i12 <= 32) {
                                            zI4 = b33Var5.i(rc4Var4) | b33Var5.i(q69Var4) | (i202 != 4) | ((i12 <= 32 && b33Var5.g(ol3Var)) || (i17 & 48) == 32);
                                            objP7 = b33Var5.P();
                                            if (zI4) {
                                                kb kbVar2 = new kb((Object) rc4Var4, (Object) q69Var4, (Object) h69Var, (Object) ol3Var, (byte) 8);
                                                ol3Var4 = ol3Var;
                                                b33Var5.k0(kbVar2);
                                                objP7 = kbVar2;
                                                mj7.R(ol3Var4, (h13) objP7, b33Var5);
                                                final h13 fl1Var2 = rc4Var4.v;
                                                if (i2 != 1) {
                                                }
                                                final gy5 gy5Var122 = gy5Var6;
                                                final int i212 = ol3Var4.e;
                                                ll5 ll5VarN3 = bi1.n(il5Var, new x13() { // from class: g59
                                                    @Override // defpackage.x13
                                                    public final Object d(Object obj9, Object obj10, Object obj11) {
                                                        ((Integer) obj11).getClass();
                                                        b33 b33Var7 = (b33) ((lf1) obj10);
                                                        b33Var7.b0(851809892);
                                                        Object objP18 = b33Var7.P();
                                                        zh0 zh0Var5 = kf1.a;
                                                        if (objP18 == zh0Var5) {
                                                            objP18 = new p79();
                                                            b33Var7.k0(objP18);
                                                        }
                                                        p79 p79Var = (p79) objP18;
                                                        Object objP19 = b33Var7.P();
                                                        if (objP19 == zh0Var5) {
                                                            objP19 = new bt1();
                                                            b33Var7.k0(objP19);
                                                        }
                                                        f59 f59Var = new f59(rc4Var4, b69Var3, h69Var, z15, z17, p79Var, gy5Var122, zi9Var, (bt1) objP19, fl1Var2, i212);
                                                        boolean zI8 = b33Var7.i(f59Var);
                                                        Object objP20 = b33Var7.P();
                                                        if (zI8 || objP20 == zh0Var5) {
                                                            w14 w14Var = new w14(1, f59Var, f59.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, (byte) 8);
                                                            b33Var7.k0(w14Var);
                                                            objP20 = w14Var;
                                                        }
                                                        ll5 ll5VarD0 = tt3.D0(il5.b, (h13) ((h23) objP20));
                                                        b33Var7.q(false);
                                                        return ll5VarD0;
                                                    }
                                                });
                                                int i222 = ol3Var4.d;
                                                if (i222 == 7) {
                                                    boolean zBooleanValue2 = ((Boolean) zq5Var.getValue()).booleanValue();
                                                    djVar2 = djVar;
                                                    zH = b33Var5.h(z12) | b33Var5.i(djVar2);
                                                    objP8 = b33Var5.P();
                                                    if (!zH) {
                                                        objP8 = new tq(z12, djVar2);
                                                        b33Var5.k0(objP8);
                                                        ll5 ll5VarU22 = y76.U(zBooleanValue2, z12, (f13) objP8);
                                                        nb8Var2 = (nf0) b33Var5.k(j40.a);
                                                        j2 = ((p81) b33Var5.k(j40.b)).a;
                                                        if (!di9.a(j2, 5620469498617266176L)) {
                                                        }
                                                        zI5 = b33Var5.i(rc4Var4) | b33Var5.g(nb8Var2);
                                                        objP9 = b33Var5.P();
                                                        if (!zI5) {
                                                            objP9 = new p70((Object) rc4Var4, nb8Var2, (byte) 17);
                                                            b33Var5.k0(objP9);
                                                            ll5 ll5VarC22 = rw.O(ll5Var.c(y06.M(il5Var, (h13) objP9)), djVar2, rc4Var4, b69Var3).c(ll5VarU22).c(ll5Var2);
                                                            byte b42 = 29;
                                                            final t59 t59Var42 = t59Var2;
                                                            final im1 im1Var42 = im1Var2;
                                                            ll5 ll5VarE2 = bi1.e(dt1.f0(tt3.E0(tt3.E0(ll5VarC22, new ls7(xu2Var2, rc4Var4, b42)), new z8(rc4Var4, b69Var3, (byte) 13)).c(ll5VarN3).c(new jf1(new ge((Object) t59Var42, z2, (Object) aq5Var, (byte) 5))).c(ll5VarL2).c(ql1Var2), new fl1(rc4Var4, (byte) 0)), new ah8(b69Var3, im1Var42, (byte) 18));
                                                            if (z2) {
                                                                if (z18) {
                                                                    final ll5 ll5VarN22 = (z18 || !n55.a()) ? il5Var : bi1.n(il5Var, new yf0(b69Var3, b42));
                                                                    final ll5 il5Var32 = il5VarN;
                                                                    final bf0 bf0Var42 = bf0Var;
                                                                    final boolean z192 = z13;
                                                                    final xy9 xy9Var52 = xy9Var3;
                                                                    final rc4 rc4Var72 = rc4Var4;
                                                                    b33Var = b33Var5;
                                                                    e(ll5VarE2, b69Var3, rw.Y(-814563849, new v13() { // from class: gl1
                                                                        @Override // defpackage.v13
                                                                        public final Object l(Object obj9, Object obj10) {
                                                                            lf1 lf1Var2 = (lf1) obj9;
                                                                            int iIntValue = ((Integer) obj10).intValue();
                                                                            b33 b33Var7 = (b33) lf1Var2;
                                                                            if (b33Var7.S(iIntValue & 1, (iIntValue & 3) != 2)) {
                                                                                x13Var.d(rw.Y(-44346382, new v13(rc4Var72, i3, i2, z192, z, t59Var42, h69Var, w57Var, il5Var32, ll5VarK2, ll5VarF02, ll5VarN22, bf0Var42, b69Var3, z18, z3, xy9Var52, im1Var42, h13Var2, gy5Var122, r02Var2) { // from class: dl1
                                                                                    public final /* synthetic */ rc4 Y;
                                                                                    public final /* synthetic */ byte Z;
                                                                                    public final /* synthetic */ int h0;
                                                                                    public final /* synthetic */ boolean i0;
                                                                                    public final /* synthetic */ t59 j0;
                                                                                    public final /* synthetic */ h69 k0;
                                                                                    public final /* synthetic */ w57 l0;
                                                                                    public final /* synthetic */ ll5 m0;
                                                                                    public final /* synthetic */ ll5 n0;
                                                                                    public final /* synthetic */ ll5 o0;
                                                                                    public final /* synthetic */ ll5 p0;
                                                                                    public final /* synthetic */ bf0 q0;
                                                                                    public final /* synthetic */ b69 r0;
                                                                                    public final /* synthetic */ boolean s0;
                                                                                    public final /* synthetic */ boolean t0;
                                                                                    public final /* synthetic */ xy9 u0;
                                                                                    public final /* synthetic */ im1 v0;
                                                                                    public final /* synthetic */ h13 w0;
                                                                                    public final /* synthetic */ gy5 x0;
                                                                                    public final /* synthetic */ r02 y0;

                                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                                    {
                                                                                        this.i0 = z;
                                                                                        this.j0 = t59Var;
                                                                                        this.k0 = h69Var;
                                                                                        this.l0 = w57Var;
                                                                                        this.m0 = ll5Var;
                                                                                        this.n0 = ll5Var;
                                                                                        this.o0 = ll5Var;
                                                                                        this.p0 = ll5Var;
                                                                                        this.q0 = bf0Var;
                                                                                        this.r0 = b69Var;
                                                                                        this.s0 = z;
                                                                                        this.t0 = z;
                                                                                        this.u0 = xy9Var;
                                                                                        this.v0 = im1Var;
                                                                                        this.w0 = h13Var;
                                                                                        this.x0 = gy5Var;
                                                                                        this.y0 = r02Var;
                                                                                    }

                                                                                    @Override // defpackage.v13
                                                                                    public final Object l(Object obj11, Object obj12) {
                                                                                        ll5 up9Var;
                                                                                        lf1 lf1Var3 = (lf1) obj11;
                                                                                        int iIntValue2 = ((Integer) obj12).intValue();
                                                                                        b33 b33Var8 = (b33) lf1Var3;
                                                                                        if (b33Var8.S(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                                                            final rc4 rc4Var8 = this.Y;
                                                                                            float f2 = ((d72) rc4Var8.g.getValue()).X;
                                                                                            ll5 ll5VarI = l68.i(il5.b, f2, d72.b(f2, 0.0f) ? Float.NaN : f2);
                                                                                            byte b5 = this.Z;
                                                                                            final int i23 = this.h0;
                                                                                            s22.v0(b5, i23);
                                                                                            b89 b89Var4 = this.X;
                                                                                            if ((b5 != 1 || i23 != Integer.MAX_VALUE) && this.i0) {
                                                                                                ll5VarI = ll5VarI.c(new m93(b89Var4, b5, i23));
                                                                                            }
                                                                                            boolean zI8 = b33Var8.i(rc4Var8);
                                                                                            Object objP18 = b33Var8.P();
                                                                                            if (zI8 || objP18 == kf1.a) {
                                                                                                objP18 = new x6(rc4Var8, (byte) 29);
                                                                                                b33Var8.k0(objP18);
                                                                                            }
                                                                                            f13 f13Var = (f13) objP18;
                                                                                            t59 t59Var5 = this.j0;
                                                                                            q26 q26Var4 = (q26) t59Var5.f.getValue();
                                                                                            final h69 h69Var5 = this.k0;
                                                                                            long j7 = h69Var5.b;
                                                                                            int i24 = q79.c;
                                                                                            int iF = (int) (j7 >> 32);
                                                                                            long j8 = t59Var5.e;
                                                                                            if (iF == ((int) (j8 >> 32)) && (iF = (int) (j7 & 4294967295L)) == ((int) (j8 & 4294967295L))) {
                                                                                                iF = q79.f(j7);
                                                                                            }
                                                                                            t59Var5.e = h69Var5.b;
                                                                                            wd9 wd9VarY2 = y76.y(this.l0, h69Var5.a);
                                                                                            int iOrdinal = q26Var4.ordinal();
                                                                                            if (iOrdinal == 0) {
                                                                                                up9Var = new up9(t59Var5, iF, wd9VarY2, f13Var);
                                                                                            } else {
                                                                                                if (iOrdinal != 1) {
                                                                                                    k91.d();
                                                                                                    return null;
                                                                                                }
                                                                                                up9Var = new af3(t59Var5, iF, wd9VarY2, f13Var);
                                                                                            }
                                                                                            ll5 ll5VarC32 = rr5.C(k46.a(ll5VarI)).c(up9Var).c(this.m0).c(this.n0).c(new f69(b89Var4)).c(this.o0).c(this.p0);
                                                                                            final bf0 bf0Var5 = this.q0;
                                                                                            ll5 ll5VarT = s55.t(ll5VarC32, bf0Var5);
                                                                                            final b69 b69Var6 = this.r0;
                                                                                            final boolean z20 = this.s0;
                                                                                            final boolean z21 = this.t0;
                                                                                            final xy9 xy9Var6 = this.u0;
                                                                                            final im1 im1Var5 = this.v0;
                                                                                            final h13 h13Var5 = this.w0;
                                                                                            final gy5 gy5Var13 = this.x0;
                                                                                            final r02 r02Var4 = this.y0;
                                                                                            f72.u(ll5VarT, rw.Y(1412697320, new v13() { // from class: el1
                                                                                                /* JADX WARN: Removed duplicated region for block: B:20:0x00a1  */
                                                                                                /* JADX WARN: Removed duplicated region for block: B:27:0x00c0  */
                                                                                                @Override // defpackage.v13
                                                                                                /*
                                                                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                                                                */
                                                                                                public final Object l(Object obj13, Object obj14) {
                                                                                                    lf1 lf1Var4 = (lf1) obj13;
                                                                                                    int iIntValue3 = ((Integer) obj14).intValue();
                                                                                                    boolean z22 = true;
                                                                                                    b33 b33Var9 = (b33) lf1Var4;
                                                                                                    if (b33Var9.S(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                                                                        rc4 rc4Var9 = rc4Var8;
                                                                                                        b69 b69Var7 = b69Var6;
                                                                                                        ml1 ml1Var = new ml1(rc4Var9, b69Var7, xy9Var6, im1Var5, h13Var5, h69Var5, gy5Var13, r02Var4, bf0Var5, i23);
                                                                                                        int iHashCode = Long.hashCode(b33Var9.U);
                                                                                                        sb6 sb6VarM = b33Var9.m();
                                                                                                        ll5 ll5VarB22 = bi1.B(b33Var9, il5.b);
                                                                                                        ff1.l.getClass();
                                                                                                        b33Var9.e0();
                                                                                                        if (b33Var9.T) {
                                                                                                            b33Var9.l(p74.W0);
                                                                                                        } else {
                                                                                                            b33Var9.n0();
                                                                                                        }
                                                                                                        nl8.B(b33Var9, t.O0, ml1Var);
                                                                                                        nl8.B(b33Var9, t.N0, sb6VarM);
                                                                                                        nl8.B(b33Var9, t.P0, Integer.valueOf(iHashCode));
                                                                                                        nl8.y(b33Var9);
                                                                                                        nl8.B(b33Var9, t.M0, ll5VarB22);
                                                                                                        b33Var9.q(true);
                                                                                                        o83 o83VarA = rc4Var9.a();
                                                                                                        o83 o83Var = o83.X;
                                                                                                        boolean z23 = z20;
                                                                                                        if (o83VarA == o83Var || rc4Var9.c() == null) {
                                                                                                            z22 = false;
                                                                                                            l80.m(b69Var7, z22, b33Var9, 0);
                                                                                                            if (rc4Var9.a() == o83.Z || z21 || !z23) {
                                                                                                                b33Var9.b0(-713433638);
                                                                                                                b33Var9.q(false);
                                                                                                            } else {
                                                                                                                b33Var9.b0(-713510518);
                                                                                                                l80.u(b69Var7, b33Var9, 0);
                                                                                                                b33Var9.q(false);
                                                                                                            }
                                                                                                        } else {
                                                                                                            x64 x64VarC = rc4Var9.c();
                                                                                                            x64VarC.getClass();
                                                                                                            if (!x64VarC.N() || !z23) {
                                                                                                            }
                                                                                                            l80.m(b69Var7, z22, b33Var9, 0);
                                                                                                            if (rc4Var9.a() == o83.Z) {
                                                                                                                b33Var9.b0(-713433638);
                                                                                                                b33Var9.q(false);
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        b33Var9.V();
                                                                                                    }
                                                                                                    return dj9.a;
                                                                                                }
                                                                                            }, b33Var8), b33Var8, 48);
                                                                                        } else {
                                                                                            b33Var8.V();
                                                                                        }
                                                                                        return dj9.a;
                                                                                    }
                                                                                }, b33Var7), b33Var7, 6);
                                                                            } else {
                                                                                b33Var7.V();
                                                                            }
                                                                            return dj9.a;
                                                                        }
                                                                    }, b33Var), b33Var, 384);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            zI4 = b33Var5.i(rc4Var4) | b33Var5.i(q69Var4) | (i202 != 4) | ((i12 <= 32 && b33Var5.g(ol3Var)) || (i17 & 48) == 32);
                                            objP7 = b33Var5.P();
                                            if (zI4) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        ol3Var2 = ol3Var;
                    }
                    z8 = zI6;
                    q69Var = q69Var6;
                    boolean z20 = (i17 & 48) != 32;
                    zI = z8 | z20 | b33Var4.i(gy5Var2) | b33Var4.i(im1Var3) | b33Var4.i(bf0Var3) | b33Var4.i(b69Var5);
                    Object objP162 = b33Var4.P();
                    if (zI) {
                        kv2Var = kv2Var4;
                        i13 = i19;
                        xu2Var2 = xu2Var4;
                        zh0Var2 = zh0Var4;
                        final q69 q69Var72 = q69Var;
                        final gy5 gy5Var112 = gy5Var2;
                        final ol3 ol3Var52 = ol3Var2;
                        b33Var5 = b33Var4;
                        obj2 = new h13() { // from class: jl1
                            @Override // defpackage.h13
                            public final Object b(Object obj9) {
                                d79 d79VarD;
                                ov2 ov2Var = (ov2) obj9;
                                rc4 rc4Var63 = rc4Var5;
                                boolean zB = rc4Var63.b();
                                boolean zB2 = ov2Var.b();
                                dj9 dj9Var = dj9.a;
                                if (zB != zB2) {
                                    rc4Var63.f.setValue(Boolean.valueOf(ov2Var.b()));
                                    boolean zB3 = rc4Var63.b();
                                    h69 h69Var43 = h69Var;
                                    gy5 gy5Var123 = gy5Var112;
                                    if (zB3 && z2 && !z3) {
                                        l80.m0(q69Var72, rc4Var63, h69Var43, ol3Var52, gy5Var123);
                                    } else {
                                        l80.I(rc4Var63);
                                    }
                                    if (ov2Var.b() && (d79VarD = rc4Var63.d()) != null) {
                                        rr5.Y(im1Var3, null, null, new cj((Object) bf0Var3, (Object) h69Var43, (Object) rc4Var63, (Object) d79VarD, (Object) gy5Var123, (ek1) null, (byte) 3), 3);
                                    }
                                    if (!ov2Var.b()) {
                                        b69Var5.d(null);
                                    }
                                }
                                return dj9Var;
                            }
                        };
                        z9 = z2;
                        b69Var = b69Var5;
                        rc4Var2 = rc4Var5;
                        q69Var2 = q69Var72;
                        ol3Var3 = ol3Var52;
                        im1Var = im1Var3;
                        bf0Var = bf0Var3;
                        h69Var2 = h69Var;
                        gy5Var3 = gy5Var112;
                        b33Var5.k0(obj2);
                        il5 il5Var22 = il5.b;
                        ll5 ll5VarU3 = dt1.U(sd0.U(bi1.o(il5Var22, kv2Var), (h13) obj2), z9, aq5Var);
                        if (z9) {
                            zq5 zq5VarT2 = n62.T(Boolean.valueOf((z9 || z3) ? false : true), b33Var5);
                            boolean zG22 = b33Var5.g(zq5VarT2) | b33Var5.i(rc4Var2) | b33Var5.i(q69Var2) | b33Var5.i(b69Var);
                            if (i12 > 32) {
                                q69Var3 = q69Var2;
                                if ((i17 & 48) != 32) {
                                    z10 = true;
                                }
                                z11 = zG22 | z10;
                                Object objP1722 = b33Var5.P();
                                if (z11) {
                                }
                            }
                        }
                    }
                } else {
                    Long l2 = zi9Var.d;
                    if (jCurrentTimeMillis > (l2 != null ? l2.longValue() : 0L) + 5000) {
                    }
                    objP2 = b33Var4.P();
                    Object obj62 = objP2;
                    if (objP2 == zh0Var4) {
                    }
                    final im1 im1Var32 = (im1) obj62;
                    objP3 = b33Var4.P();
                    Object obj72 = objP3;
                    if (objP3 == zh0Var4) {
                    }
                    final bf0 bf0Var32 = (bf0) obj72;
                    objP4 = b33Var4.P();
                    Object obj82 = objP4;
                    if (objP4 == zh0Var4) {
                    }
                    final b69 b69Var52 = (b69) obj82;
                    b69Var52.b = gy5Var2;
                    b69Var52.c = rc4Var5.v;
                    b69Var52.d = rc4Var5;
                    b69Var52.e.setValue(h69Var);
                    b69Var52.v = new q79(j5);
                    b69Var52.g = (e31) b33Var4.k(jg1.g);
                    b69Var52.h = im1Var32;
                    b69Var52.j = (z83) b33Var4.k(jg1.m);
                    b69Var52.k = kv2Var4;
                    final boolean z152 = !z3;
                    b69Var52.l.setValue(Boolean.valueOf(z152));
                    b69Var52.m.setValue(Boolean.valueOf(z2));
                    b33Var4.b0(1966756105);
                    b69Var52.i = ve6.b(eu7.X, b89Var3.a.k, b33Var4, 6);
                    b33Var4.q(false);
                    rc4Var5.b();
                    int i172 = i11;
                    int i182 = i172 & 7168;
                    int i192 = i10;
                    boolean zI62 = b33Var4.i(rc4Var5) | (i182 != 2048) | ((i172 & i8) != 16384) | b33Var4.i(q69Var6) | (i192 != 4);
                    i12 = (i172 & 112) ^ 48;
                    if (i12 <= 32) {
                    }
                    z8 = zI62;
                    q69Var = q69Var6;
                    if ((i172 & 48) != 32) {
                    }
                    zI = z8 | z20 | b33Var4.i(gy5Var2) | b33Var4.i(im1Var32) | b33Var4.i(bf0Var32) | b33Var4.i(b69Var52);
                    Object objP1622 = b33Var4.P();
                    if (zI) {
                    }
                }
            }
            z6 = false;
            if (q79Var2 != null) {
            }
            if (z7) {
                xc2 xc2Var22 = (xc2) xd5Var.Z;
                xc2Var22.d = -1;
                xc2Var22.e = -1;
                h69VarA = h69.a(h69Var, null, 0L, 3);
                h69 h69Var32 = (h69) xd5Var.Y;
                xd5Var.Y = h69VarA;
                if (t69Var != null) {
                }
                objP = b33Var3.P();
                if (objP != zh0Var4) {
                }
                zi9Var = (zi9) objP;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (zi9Var.e) {
                }
            }
        } else {
            b33Var = r7;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13() { // from class: hl1
                @Override // defpackage.v13
                public final Object l(Object obj9, Object obj10) {
                    ((Integer) obj10).getClass();
                    int iT0 = o42.t0(i4 | 1);
                    int iT02 = o42.t0(i5);
                    l80.d(h69Var, h13Var, ll5Var, b89Var, w57Var, h13Var2, aq5Var, nb8Var, z, i2, i3, ol3Var, i54Var, z2, z3, x13Var, (lf1) obj9, iT0, iT02);
                    return dj9.a;
                }
            };
        }
    }

    public static final ll5 d0(ll5 ll5Var, f13 f13Var, f13 f13Var2, f13 f13Var3, f13 f13Var4, long j2, long j3, bq8 bq8Var, bq8 bq8Var2, float f2, float f3, float f4, float f5) {
        return ll5Var.c(new qo3(f2, f4, f5, f3, j2, j3, f13Var, f13Var2, f13Var3, f13Var4, bq8Var, bq8Var2));
    }

    public static final void e(ll5 ll5Var, b69 b69Var, ce1 ce1Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(2036174316);
        int i3 = (b33Var.g(ll5Var) ? 4 : 2) | i2 | (b33Var.i(b69Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 147) != 146)) {
            b85 b85VarC = de0.c(t.j0, true);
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
            nl8.B(b33Var, t.O0, b85VarC);
            nl8.B(b33Var, t.N0, sb6VarM);
            nl8.B(b33Var, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var);
            nl8.B(b33Var, t.M0, ll5VarB);
            s38.o(b69Var, ce1Var, b33Var, (i3 >> 3) & 126);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t4((byte) 13, i2, (Object) ll5Var, (Object) b69Var, (Object) ce1Var);
        }
    }

    public static final ll5 e0(ll5 ll5Var, f13 f13Var, h13 h13Var, long j2, long j3, bq8 bq8Var, bq8 bq8Var2, float f2, float f3, float f4, float f5) {
        return ll5Var.c(new m12(f2, f3, f4, f5, j2, j3, f13Var, h13Var, bq8Var, bq8Var2));
    }

    public static final void f(s09 s09Var, f13 f13Var, lf1 lf1Var, int i2) {
        f13 f13Var2;
        String strC;
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1038315908);
        int i3 = (b33Var.i(s09Var) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            k76 k76Var = (k76) b33Var.k(i89.a);
            String str = s09Var.b;
            str.getClass();
            hr7 hr7Var = hr7.a;
            String strF = hr7Var.f();
            String strConcat = null;
            if (strF != null && (strC = hr7Var.c("link.temu")) != null) {
                strConcat = strF.concat(strC);
            }
            if (strConcat == null) {
                strConcat = "auvalys://temu/";
            }
            f13Var2 = f13Var;
            w02.d(f13Var2, false, false, false, 0.0f, 0.0f, false, rw.Y(1076095374, new zk8(k76Var, s09Var, strConcat.concat(str), context, (byte) 4), b33Var), b33Var, 12582918, 126);
        } else {
            f13Var2 = f13Var;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8((Object) s09Var, (Object) f13Var2, i2, (byte) 15);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long[] f0(x34 x34Var, String str) {
        Long lValueOf;
        long jLongValue;
        x34Var.getClass();
        Object obj = x34Var.get(str);
        w24 w24Var = obj instanceof w24 ? (w24) obj : null;
        if (w24Var == null) {
            return null;
        }
        List list = w24Var.X;
        int size = list.size();
        long[] jArr = new long[size];
        for (int i2 = 0; i2 < size; i2++) {
            h34 h34Var = (h34) list.get(i2);
            c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
            if (c44Var != null) {
                try {
                    lValueOf = Long.valueOf(i34.h(c44Var));
                } catch (f34 unused) {
                    lValueOf = null;
                }
                jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
            }
            jArr[i2] = jLongValue;
        }
        return jArr;
    }

    public static final void g(int i2, int i3, lf1 lf1Var) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1196229158);
        int i4 = (b33Var2.e(i2) ? 4 : 2) | i3;
        if (b33Var2.S(i4 & 1, (i4 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(un9.i(i2, b33Var2), null, ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).e, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var, 0, 0, 131066);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new zn3(i2, i3, (byte) 10);
        }
    }

    public static final boolean g0(r98 r98Var, h13 h13Var) {
        int i2;
        x2 x2Var;
        Object objB;
        z88 z88VarH;
        boolean zV;
        do {
            synchronized (u) {
                vj8 vj8Var = r98Var.X;
                vj8Var.getClass();
                vj8 vj8Var2 = (vj8) g98.g(vj8Var, r98Var);
                i2 = vj8Var2.d;
                x2Var = vj8Var2.c;
            }
            x2Var.getClass();
            ec6 ec6VarF = x2Var.f();
            objB = h13Var.b(ec6VarF);
            x2 x2VarC = ec6VarF.c();
            if (tt3.o0(x2VarC, x2Var)) {
                break;
            }
            vj8 vj8Var3 = r98Var.X;
            vj8Var3.getClass();
            synchronized (g98.c) {
                z88VarH = g98.h();
                zV = v((vj8) g98.w(vj8Var3, r98Var, z88VarH), i2, x2VarC, true);
            }
            g98.l(z88VarH, r98Var);
        } while (!zV);
        return ((Boolean) objB).booleanValue();
    }

    public static final void h(bq bqVar, p09 p09Var, String str, f13 f13Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        bqVar.getClass();
        s09 s09Var = p09Var.a;
        f13Var.getClass();
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1353098977);
        int i3 = i2 | (b33Var2.i(bqVar) ? 4 : 2) | (b33Var2.g(p09Var) ? 32 : 16) | (b33Var2.g(str) ? 256 : 128);
        if (b33Var2.S(i3 & 1, (i3 & 1171) != 1170)) {
            k76 k76Var = (k76) b33Var2.k(i89.a);
            boolean zG = b33Var2.g(s09Var);
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                objP = a19.b(s09Var);
                b33Var2.k0(objP);
            }
            Map map = (Map) objP;
            nz8 nz8Var = str != null ? (nz8) p09Var.b.get(str) : null;
            int i4 = i3 & 112;
            boolean zI = (i4 == 32) | b33Var2.i(nz8Var) | ((i3 & 896) == 256);
            Object objP2 = b33Var2.P();
            if (zI || objP2 == zh0Var) {
                objP2 = new u29(nz8Var, p09Var, str, null);
                b33Var2.k0(objP2);
            }
            zq5 zq5VarP = i52.P(he2.X, p09Var, (v13) objP2, b33Var2, 6 | i4);
            Object objP3 = b33Var2.P();
            if (objP3 == zh0Var) {
                objP3 = n62.N(null);
                b33Var2.k0(objP3);
            }
            zq5 zq5Var = (zq5) objP3;
            zt5 zt5Var = (zt5) b33Var2.k(cu5.a);
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var) {
                objP4 = zt5Var != null ? zt5Var.c() : null;
                b33Var2.k0(objP4);
            }
            boolean z = (zt5Var == null || zt5Var.c() == ((zf2) objP4)) ? false : true;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = b33Var2.h(z);
            Object objP5 = b33Var2.P();
            if (zH || objP5 == zh0Var) {
                objP5 = new c07(z, f13Var, (ek1) null);
                b33Var2.k0(objP5);
            }
            mj7.W(b33Var2, (v13) objP5, boolValueOf);
            w02.d(f13Var, false, false, false, 0.0f, 0.0f, false, rw.Y(639108119, new x40(p09Var, str, un9.i(R.string.live_chat_open_profile, b33Var2), zq5VarP, zq5Var, map, k76Var), b33Var2), b33Var2, 12582918, 126);
            b33Var = b33Var2;
            String str2 = (String) zq5Var.getValue();
            if (str2 == null) {
                b33Var.b0(1906455858);
            } else {
                b33Var.b0(1906455859);
                Object objP6 = b33Var.P();
                if (objP6 == zh0Var) {
                    objP6 = new xm8(zq5Var, (byte) 17);
                    b33Var.k0(objP6);
                }
                k07.h(bqVar, str2, (f13) objP6, null, null, b33Var, 392 | (i3 & 14), 24);
            }
            b33Var.q(false);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new kq6((Object) bqVar, (Object) p09Var, str, f13Var, i2, (byte) 18);
        }
    }

    public static final Long h0(x34 x34Var, String str) {
        x34Var.getClass();
        Object obj = x34Var.get(str);
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var != null) {
            if (c44Var.b()) {
                c44Var = null;
            }
            if (c44Var != null) {
                try {
                    return Long.valueOf(i34.h(c44Var));
                } catch (f34 unused) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v72 */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean, int] */
    public static final void i(final ky9 ky9Var, final h13 h13Var, lf1 lf1Var, int i2) {
        int i3;
        ?? r3;
        ?? r32;
        boolean z;
        boolean z2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(529896436);
        int i4 = (b33Var.g(ky9Var) ? 4 : 2) | i2;
        final byte b2 = 0;
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            g(R.string.widget_style, 0, b33Var);
            Integer numValueOf = Integer.valueOf(R.string.widget_style_glass);
            iy9 iy9Var = iy9.X;
            g76 g76Var = new g76(iy9Var, numValueOf);
            Integer numValueOf2 = Integer.valueOf(R.string.widget_style_clear_glass);
            iy9 iy9Var2 = iy9.Y;
            g76 g76Var2 = new g76(iy9Var2, numValueOf2);
            g76 g76Var3 = new g76(iy9.Z, Integer.valueOf(R.string.widget_style_dark));
            g76 g76Var4 = new g76(iy9.h0, Integer.valueOf(R.string.widget_style_light));
            Integer numValueOf3 = Integer.valueOf(R.string.widget_style_cover_color);
            iy9 iy9Var3 = iy9.i0;
            List listZ = r55.Z(g76Var, g76Var2, g76Var3, g76Var4, new g76(iy9Var3, numValueOf3));
            iy9 iy9Var4 = ky9Var.a;
            boolean z3 = ky9Var.l;
            Integer num = ky9Var.b;
            int i5 = i4 & 14;
            boolean z4 = i5 == 4;
            Object objP = b33Var.P();
            Object obj = kf1.a;
            if (z4 || objP == obj) {
                final byte b3 = 9;
                objP = new h13() { // from class: sy9
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b4 = b3;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var2 = h13Var;
                        switch (b4) {
                            case 0:
                                h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                break;
                            case 1:
                                h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                break;
                            case 2:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                break;
                            case 3:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                break;
                            case 4:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                break;
                            case 5:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                break;
                            case 6:
                                gy9 gy9Var = (gy9) obj2;
                                gy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var, null, null, false, false, false, false, false, false, 65407));
                                break;
                            case 7:
                                jy9 jy9Var = (jy9) obj2;
                                jy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var, null, false, false, false, false, false, false, 65279));
                                break;
                            case 8:
                                hy9 hy9Var = (hy9) obj2;
                                hy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var, false, false, false, false, false, false, 65023));
                                break;
                            case 9:
                                iy9 iy9Var5 = (iy9) obj2;
                                iy9Var5.getClass();
                                h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                break;
                            case 13:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                break;
                            case 14:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                break;
                            default:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP);
            }
            b(listZ, iy9Var4, (h13) objP, b33Var, 0);
            if (iy9Var4 == iy9Var || iy9Var4 == iy9Var3) {
                b33Var.b0(2140488585);
                g(R.string.widget_accent, 0, b33Var);
                boolean z5 = i5 == 4;
                Object objP2 = b33Var.P();
                if (z5 || objP2 == obj) {
                    objP2 = new h13() { // from class: sy9
                        @Override // defpackage.h13
                        public final Object b(Object obj2) {
                            byte b4 = b2;
                            dj9 dj9Var = dj9.a;
                            h13 h13Var2 = h13Var;
                            switch (b4) {
                                case 0:
                                    h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                    break;
                                case 1:
                                    h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                    break;
                                case 2:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                    break;
                                case 3:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                    break;
                                case 4:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                    break;
                                case 5:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                    break;
                                case 6:
                                    gy9 gy9Var = (gy9) obj2;
                                    gy9Var.getClass();
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var, null, null, false, false, false, false, false, false, 65407));
                                    break;
                                case 7:
                                    jy9 jy9Var = (jy9) obj2;
                                    jy9Var.getClass();
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var, null, false, false, false, false, false, false, 65279));
                                    break;
                                case 8:
                                    hy9 hy9Var = (hy9) obj2;
                                    hy9Var.getClass();
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var, false, false, false, false, false, false, 65023));
                                    break;
                                case 9:
                                    iy9 iy9Var5 = (iy9) obj2;
                                    iy9Var5.getClass();
                                    h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                    break;
                                case DictionaryEntry.BASE_FORM /* 10 */:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                    break;
                                case DictionaryEntry.READING /* 11 */:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                    break;
                                case DictionaryEntry.PRONUNCIATION /* 12 */:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                    break;
                                case 13:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                    break;
                                case 14:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                    break;
                                default:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP2);
                }
                s(num, (h13) objP2, b33Var, 0);
                b33Var.q(false);
            } else {
                b33Var.b0(2140585646);
                b33Var.q(false);
            }
            if (iy9Var4 != iy9Var) {
                b33Var.b0(-1870610569);
                int i6 = iy9Var4 == iy9Var2 ? R.string.widget_frosting : R.string.widget_opacity;
                int i7 = ky9Var.c;
                int i8 = i6;
                final byte b4 = 1;
                ps3 ps3Var = new ps3(30, 100, 1);
                boolean z6 = i5 == 4;
                Object objP3 = b33Var.P();
                if (z6 || objP3 == obj) {
                    objP3 = new h13() { // from class: sy9
                        @Override // defpackage.h13
                        public final Object b(Object obj2) {
                            byte b42 = b4;
                            dj9 dj9Var = dj9.a;
                            h13 h13Var2 = h13Var;
                            switch (b42) {
                                case 0:
                                    h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                    break;
                                case 1:
                                    h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                    break;
                                case 2:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                    break;
                                case 3:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                    break;
                                case 4:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                    break;
                                case 5:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                    break;
                                case 6:
                                    gy9 gy9Var = (gy9) obj2;
                                    gy9Var.getClass();
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var, null, null, false, false, false, false, false, false, 65407));
                                    break;
                                case 7:
                                    jy9 jy9Var = (jy9) obj2;
                                    jy9Var.getClass();
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var, null, false, false, false, false, false, false, 65279));
                                    break;
                                case 8:
                                    hy9 hy9Var = (hy9) obj2;
                                    hy9Var.getClass();
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var, false, false, false, false, false, false, 65023));
                                    break;
                                case 9:
                                    iy9 iy9Var5 = (iy9) obj2;
                                    iy9Var5.getClass();
                                    h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                    break;
                                case DictionaryEntry.BASE_FORM /* 10 */:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                    break;
                                case DictionaryEntry.READING /* 11 */:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                    break;
                                case DictionaryEntry.PRONUNCIATION /* 12 */:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                    break;
                                case 13:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                    break;
                                case 14:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                    break;
                                default:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP3);
                }
                i3 = i5;
                r(i8, i7, ps3Var, (h13) objP3, b33Var, 0);
                r3 = 0;
            } else {
                i3 = i5;
                r3 = 0;
                b33Var.b0(2140771150);
            }
            b33Var.q(r3);
            int i9 = ky9Var.d;
            ps3 ps3Var2 = new ps3(r3, 100, 1);
            boolean z7 = i3 == 4;
            Object objP4 = b33Var.P();
            if (z7 || objP4 == obj) {
                final byte b5 = 2;
                objP4 = new h13() { // from class: sy9
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b42 = b5;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var2 = h13Var;
                        switch (b42) {
                            case 0:
                                h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                break;
                            case 1:
                                h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                break;
                            case 2:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                break;
                            case 3:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                break;
                            case 4:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                break;
                            case 5:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                break;
                            case 6:
                                gy9 gy9Var = (gy9) obj2;
                                gy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var, null, null, false, false, false, false, false, false, 65407));
                                break;
                            case 7:
                                jy9 jy9Var = (jy9) obj2;
                                jy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var, null, false, false, false, false, false, false, 65279));
                                break;
                            case 8:
                                hy9 hy9Var = (hy9) obj2;
                                hy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var, false, false, false, false, false, false, 65023));
                                break;
                            case 9:
                                iy9 iy9Var5 = (iy9) obj2;
                                iy9Var5.getClass();
                                h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                break;
                            case 13:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                break;
                            case 14:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                break;
                            default:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP4);
            }
            r(R.string.widget_shine, i9, ps3Var2, (h13) objP4, b33Var, 0);
            int i10 = ky9Var.e;
            ps3 ps3Var3 = new ps3(0, 100, 1);
            boolean z8 = i3 == 4;
            Object objP5 = b33Var.P();
            if (z8 || objP5 == obj) {
                final byte b6 = 3;
                objP5 = new h13() { // from class: sy9
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b42 = b6;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var2 = h13Var;
                        switch (b42) {
                            case 0:
                                h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                break;
                            case 1:
                                h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                break;
                            case 2:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                break;
                            case 3:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                break;
                            case 4:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                break;
                            case 5:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                break;
                            case 6:
                                gy9 gy9Var = (gy9) obj2;
                                gy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var, null, null, false, false, false, false, false, false, 65407));
                                break;
                            case 7:
                                jy9 jy9Var = (jy9) obj2;
                                jy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var, null, false, false, false, false, false, false, 65279));
                                break;
                            case 8:
                                hy9 hy9Var = (hy9) obj2;
                                hy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var, false, false, false, false, false, false, 65023));
                                break;
                            case 9:
                                iy9 iy9Var5 = (iy9) obj2;
                                iy9Var5.getClass();
                                h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                break;
                            case 13:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                break;
                            case 14:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                break;
                            default:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP5);
            }
            r(R.string.widget_thickness, i10, ps3Var3, (h13) objP5, b33Var, 0);
            int i11 = ky9Var.f;
            ps3 ps3Var4 = new ps3(0, 100, 1);
            final byte b7 = 4;
            boolean z9 = i3 == 4;
            Object objP6 = b33Var.P();
            if (z9 || objP6 == obj) {
                objP6 = new h13() { // from class: sy9
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b42 = b7;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var2 = h13Var;
                        switch (b42) {
                            case 0:
                                h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                break;
                            case 1:
                                h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                break;
                            case 2:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                break;
                            case 3:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                break;
                            case 4:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                break;
                            case 5:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                break;
                            case 6:
                                gy9 gy9Var = (gy9) obj2;
                                gy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var, null, null, false, false, false, false, false, false, 65407));
                                break;
                            case 7:
                                jy9 jy9Var = (jy9) obj2;
                                jy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var, null, false, false, false, false, false, false, 65279));
                                break;
                            case 8:
                                hy9 hy9Var = (hy9) obj2;
                                hy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var, false, false, false, false, false, false, 65023));
                                break;
                            case 9:
                                iy9 iy9Var5 = (iy9) obj2;
                                iy9Var5.getClass();
                                h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                break;
                            case 13:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                break;
                            case 14:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                break;
                            default:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP6);
            }
            r(R.string.widget_corners, i11, ps3Var4, (h13) objP6, b33Var, 0);
            if (iy9Var4 == iy9Var && num == null) {
                b33Var.b0(-1870596190);
                int i12 = ky9Var.g;
                z = true;
                ps3 ps3Var5 = new ps3(0, 100, 1);
                boolean z10 = i3 == 4;
                Object objP7 = b33Var.P();
                if (z10 || objP7 == obj) {
                    final byte b8 = 5;
                    objP7 = new h13() { // from class: sy9
                        @Override // defpackage.h13
                        public final Object b(Object obj2) {
                            byte b42 = b8;
                            dj9 dj9Var = dj9.a;
                            h13 h13Var2 = h13Var;
                            switch (b42) {
                                case 0:
                                    h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                    break;
                                case 1:
                                    h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                    break;
                                case 2:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                    break;
                                case 3:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                    break;
                                case 4:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                    break;
                                case 5:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                    break;
                                case 6:
                                    gy9 gy9Var = (gy9) obj2;
                                    gy9Var.getClass();
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var, null, null, false, false, false, false, false, false, 65407));
                                    break;
                                case 7:
                                    jy9 jy9Var = (jy9) obj2;
                                    jy9Var.getClass();
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var, null, false, false, false, false, false, false, 65279));
                                    break;
                                case 8:
                                    hy9 hy9Var = (hy9) obj2;
                                    hy9Var.getClass();
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var, false, false, false, false, false, false, 65023));
                                    break;
                                case 9:
                                    iy9 iy9Var5 = (iy9) obj2;
                                    iy9Var5.getClass();
                                    h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                    break;
                                case DictionaryEntry.BASE_FORM /* 10 */:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                    break;
                                case DictionaryEntry.READING /* 11 */:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                    break;
                                case DictionaryEntry.PRONUNCIATION /* 12 */:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                    break;
                                case 13:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                    break;
                                case 14:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                    break;
                                default:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP7);
                }
                r(R.string.widget_frost, i12, ps3Var5, (h13) objP7, b33Var, 0);
                r32 = 0;
            } else {
                r32 = 0;
                z = true;
                b33Var.b0(2141135214);
            }
            b33Var.q(r32);
            g(R.string.widget_cover_shape, r32, b33Var);
            List listZ2 = r55.Z(new g76(gy9.X, Integer.valueOf(R.string.widget_shape_rounded)), new g76(gy9.Y, Integer.valueOf(R.string.widget_shape_circle)), new g76(gy9.Z, Integer.valueOf(R.string.widget_shape_square)));
            gy9 gy9Var = ky9Var.h;
            boolean z11 = i3 != 4 ? false : z;
            Object objP8 = b33Var.P();
            if (z11 || objP8 == obj) {
                final byte b9 = 6;
                objP8 = new h13() { // from class: sy9
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b42 = b9;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var2 = h13Var;
                        switch (b42) {
                            case 0:
                                h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                break;
                            case 1:
                                h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                break;
                            case 2:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                break;
                            case 3:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                break;
                            case 4:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                break;
                            case 5:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                break;
                            case 6:
                                gy9 gy9Var2 = (gy9) obj2;
                                gy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var2, null, null, false, false, false, false, false, false, 65407));
                                break;
                            case 7:
                                jy9 jy9Var = (jy9) obj2;
                                jy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var, null, false, false, false, false, false, false, 65279));
                                break;
                            case 8:
                                hy9 hy9Var = (hy9) obj2;
                                hy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var, false, false, false, false, false, false, 65023));
                                break;
                            case 9:
                                iy9 iy9Var5 = (iy9) obj2;
                                iy9Var5.getClass();
                                h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                break;
                            case 13:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                break;
                            case 14:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                break;
                            default:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP8);
            }
            b(listZ2, gy9Var, (h13) objP8, b33Var, 0);
            g(R.string.widget_text_size, 0, b33Var);
            List listZ3 = r55.Z(new g76(jy9.SMALL, Integer.valueOf(R.string.widget_text_small)), new g76(jy9.MEDIUM, Integer.valueOf(R.string.widget_text_medium)), new g76(jy9.LARGE, Integer.valueOf(R.string.widget_text_large)));
            jy9 jy9Var = ky9Var.i;
            boolean z12 = i3 != 4 ? false : z;
            Object objP9 = b33Var.P();
            if (z12 || objP9 == obj) {
                final byte b10 = 7;
                objP9 = new h13() { // from class: sy9
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b42 = b10;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var2 = h13Var;
                        switch (b42) {
                            case 0:
                                h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                break;
                            case 1:
                                h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                break;
                            case 2:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                break;
                            case 3:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                break;
                            case 4:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                break;
                            case 5:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                break;
                            case 6:
                                gy9 gy9Var2 = (gy9) obj2;
                                gy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var2, null, null, false, false, false, false, false, false, 65407));
                                break;
                            case 7:
                                jy9 jy9Var2 = (jy9) obj2;
                                jy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var2, null, false, false, false, false, false, false, 65279));
                                break;
                            case 8:
                                hy9 hy9Var = (hy9) obj2;
                                hy9Var.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var, false, false, false, false, false, false, 65023));
                                break;
                            case 9:
                                iy9 iy9Var5 = (iy9) obj2;
                                iy9Var5.getClass();
                                h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                break;
                            case 13:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                break;
                            case 14:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                break;
                            default:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP9);
            }
            b(listZ3, jy9Var, (h13) objP9, b33Var, 0);
            g(R.string.widget_play_button, 0, b33Var);
            List listZ4 = r55.Z(new g76(hy9.X, Integer.valueOf(R.string.widget_play_disc)), new g76(hy9.Y, Integer.valueOf(R.string.widget_play_plain)));
            hy9 hy9Var = ky9Var.j;
            boolean z13 = i3 != 4 ? false : z;
            Object objP10 = b33Var.P();
            if (z13 || objP10 == obj) {
                final byte b11 = 8;
                objP10 = new h13() { // from class: sy9
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b42 = b11;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var2 = h13Var;
                        switch (b42) {
                            case 0:
                                h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                break;
                            case 1:
                                h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                break;
                            case 2:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                break;
                            case 3:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                break;
                            case 4:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                break;
                            case 5:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                break;
                            case 6:
                                gy9 gy9Var2 = (gy9) obj2;
                                gy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var2, null, null, false, false, false, false, false, false, 65407));
                                break;
                            case 7:
                                jy9 jy9Var2 = (jy9) obj2;
                                jy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var2, null, false, false, false, false, false, false, 65279));
                                break;
                            case 8:
                                hy9 hy9Var2 = (hy9) obj2;
                                hy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var2, false, false, false, false, false, false, 65023));
                                break;
                            case 9:
                                iy9 iy9Var5 = (iy9) obj2;
                                iy9Var5.getClass();
                                h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                break;
                            case 13:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                break;
                            case 14:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                break;
                            default:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP10);
            }
            b(listZ4, hy9Var, (h13) objP10, b33Var, 0);
            boolean z14 = ky9Var.k;
            boolean z15 = i3 != 4 ? false : z;
            Object objP11 = b33Var.P();
            if (z15 || objP11 == obj) {
                final byte b12 = 10;
                objP11 = new h13() { // from class: sy9
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b42 = b12;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var2 = h13Var;
                        switch (b42) {
                            case 0:
                                h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                break;
                            case 1:
                                h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                break;
                            case 2:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                break;
                            case 3:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                break;
                            case 4:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                break;
                            case 5:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                break;
                            case 6:
                                gy9 gy9Var2 = (gy9) obj2;
                                gy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var2, null, null, false, false, false, false, false, false, 65407));
                                break;
                            case 7:
                                jy9 jy9Var2 = (jy9) obj2;
                                jy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var2, null, false, false, false, false, false, false, 65279));
                                break;
                            case 8:
                                hy9 hy9Var2 = (hy9) obj2;
                                hy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var2, false, false, false, false, false, false, 65023));
                                break;
                            case 9:
                                iy9 iy9Var5 = (iy9) obj2;
                                iy9Var5.getClass();
                                h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                break;
                            case 13:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                break;
                            case 14:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                break;
                            default:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP11);
            }
            t(R.string.widget_show_cover, z14, (h13) objP11, b33Var, 0);
            boolean z16 = i3 != 4 ? false : z;
            Object objP12 = b33Var.P();
            if (z16 || objP12 == obj) {
                final byte b13 = 11;
                objP12 = new h13() { // from class: sy9
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b42 = b13;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var2 = h13Var;
                        switch (b42) {
                            case 0:
                                h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                break;
                            case 1:
                                h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                break;
                            case 2:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                break;
                            case 3:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                break;
                            case 4:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                break;
                            case 5:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                break;
                            case 6:
                                gy9 gy9Var2 = (gy9) obj2;
                                gy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var2, null, null, false, false, false, false, false, false, 65407));
                                break;
                            case 7:
                                jy9 jy9Var2 = (jy9) obj2;
                                jy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var2, null, false, false, false, false, false, false, 65279));
                                break;
                            case 8:
                                hy9 hy9Var2 = (hy9) obj2;
                                hy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var2, false, false, false, false, false, false, 65023));
                                break;
                            case 9:
                                iy9 iy9Var5 = (iy9) obj2;
                                iy9Var5.getClass();
                                h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                break;
                            case 13:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                break;
                            case 14:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                break;
                            default:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP12);
            }
            t(R.string.widget_show_progress, z3, (h13) objP12, b33Var, 0);
            if (z3) {
                b33Var.b0(-1870552668);
                boolean z17 = ky9Var.m;
                boolean z18 = i3 != 4 ? false : z;
                Object objP13 = b33Var.P();
                if (z18 || objP13 == obj) {
                    final byte b14 = 12;
                    objP13 = new h13() { // from class: sy9
                        @Override // defpackage.h13
                        public final Object b(Object obj2) {
                            byte b42 = b14;
                            dj9 dj9Var = dj9.a;
                            h13 h13Var2 = h13Var;
                            switch (b42) {
                                case 0:
                                    h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                    break;
                                case 1:
                                    h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                    break;
                                case 2:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                    break;
                                case 3:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                    break;
                                case 4:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                    break;
                                case 5:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                    break;
                                case 6:
                                    gy9 gy9Var2 = (gy9) obj2;
                                    gy9Var2.getClass();
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var2, null, null, false, false, false, false, false, false, 65407));
                                    break;
                                case 7:
                                    jy9 jy9Var2 = (jy9) obj2;
                                    jy9Var2.getClass();
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var2, null, false, false, false, false, false, false, 65279));
                                    break;
                                case 8:
                                    hy9 hy9Var2 = (hy9) obj2;
                                    hy9Var2.getClass();
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var2, false, false, false, false, false, false, 65023));
                                    break;
                                case 9:
                                    iy9 iy9Var5 = (iy9) obj2;
                                    iy9Var5.getClass();
                                    h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                    break;
                                case DictionaryEntry.BASE_FORM /* 10 */:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                    break;
                                case DictionaryEntry.READING /* 11 */:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                    break;
                                case DictionaryEntry.PRONUNCIATION /* 12 */:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                    break;
                                case 13:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                    break;
                                case 14:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                    break;
                                default:
                                    h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    b33Var.k0(objP13);
                }
                z2 = false;
                t(R.string.widget_show_time, z17, (h13) objP13, b33Var, 0);
            } else {
                z2 = false;
                b33Var.b0(2142486318);
            }
            b33Var.q(z2);
            boolean z19 = ky9Var.n;
            boolean z20 = i3 != 4 ? false : z;
            Object objP14 = b33Var.P();
            if (z20 || objP14 == obj) {
                final byte b15 = 13;
                objP14 = new h13() { // from class: sy9
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b42 = b15;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var2 = h13Var;
                        switch (b42) {
                            case 0:
                                h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                break;
                            case 1:
                                h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                break;
                            case 2:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                break;
                            case 3:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                break;
                            case 4:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                break;
                            case 5:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                break;
                            case 6:
                                gy9 gy9Var2 = (gy9) obj2;
                                gy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var2, null, null, false, false, false, false, false, false, 65407));
                                break;
                            case 7:
                                jy9 jy9Var2 = (jy9) obj2;
                                jy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var2, null, false, false, false, false, false, false, 65279));
                                break;
                            case 8:
                                hy9 hy9Var2 = (hy9) obj2;
                                hy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var2, false, false, false, false, false, false, 65023));
                                break;
                            case 9:
                                iy9 iy9Var5 = (iy9) obj2;
                                iy9Var5.getClass();
                                h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                break;
                            case 13:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                break;
                            case 14:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                break;
                            default:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP14);
            }
            t(R.string.widget_show_like, z19, (h13) objP14, b33Var, 0);
            boolean z21 = ky9Var.o;
            boolean z22 = i3 != 4 ? false : z;
            Object objP15 = b33Var.P();
            if (z22 || objP15 == obj) {
                final byte b16 = 14;
                objP15 = new h13() { // from class: sy9
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b42 = b16;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var2 = h13Var;
                        switch (b42) {
                            case 0:
                                h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                break;
                            case 1:
                                h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                break;
                            case 2:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                break;
                            case 3:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                break;
                            case 4:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                break;
                            case 5:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                break;
                            case 6:
                                gy9 gy9Var2 = (gy9) obj2;
                                gy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var2, null, null, false, false, false, false, false, false, 65407));
                                break;
                            case 7:
                                jy9 jy9Var2 = (jy9) obj2;
                                jy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var2, null, false, false, false, false, false, false, 65279));
                                break;
                            case 8:
                                hy9 hy9Var2 = (hy9) obj2;
                                hy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var2, false, false, false, false, false, false, 65023));
                                break;
                            case 9:
                                iy9 iy9Var5 = (iy9) obj2;
                                iy9Var5.getClass();
                                h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                break;
                            case 13:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                break;
                            case 14:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                break;
                            default:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP15);
            }
            t(R.string.widget_show_prev_next, z21, (h13) objP15, b33Var, 0);
            boolean z23 = ky9Var.p;
            boolean z24 = i3 != 4 ? false : z;
            Object objP16 = b33Var.P();
            if (z24 || objP16 == obj) {
                final byte b17 = 15;
                objP16 = new h13() { // from class: sy9
                    @Override // defpackage.h13
                    public final Object b(Object obj2) {
                        byte b42 = b17;
                        dj9 dj9Var = dj9.a;
                        h13 h13Var2 = h13Var;
                        switch (b42) {
                            case 0:
                                h13Var2.b(ky9.a(ky9Var, null, (Integer) obj2, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65533));
                                break;
                            case 1:
                                h13Var2.b(ky9.a(ky9Var, null, null, ((Integer) obj2).intValue(), 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65531));
                                break;
                            case 2:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, ((Integer) obj2).intValue(), 0, 0, 0, null, null, null, false, false, false, false, false, false, 65527));
                                break;
                            case 3:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, ((Integer) obj2).intValue(), 0, 0, null, null, null, false, false, false, false, false, false, 65519));
                                break;
                            case 4:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, ((Integer) obj2).intValue(), 0, null, null, null, false, false, false, false, false, false, 65503));
                                break;
                            case 5:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, ((Integer) obj2).intValue(), null, null, null, false, false, false, false, false, false, 65471));
                                break;
                            case 6:
                                gy9 gy9Var2 = (gy9) obj2;
                                gy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, gy9Var2, null, null, false, false, false, false, false, false, 65407));
                                break;
                            case 7:
                                jy9 jy9Var2 = (jy9) obj2;
                                jy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, jy9Var2, null, false, false, false, false, false, false, 65279));
                                break;
                            case 8:
                                hy9 hy9Var2 = (hy9) obj2;
                                hy9Var2.getClass();
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, hy9Var2, false, false, false, false, false, false, 65023));
                                break;
                            case 9:
                                iy9 iy9Var5 = (iy9) obj2;
                                iy9Var5.getClass();
                                h13Var2.b(ky9.a(ky9Var, iy9Var5, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, false, 65534));
                                break;
                            case DictionaryEntry.BASE_FORM /* 10 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, ((Boolean) obj2).booleanValue(), false, false, false, false, false, 64511));
                                break;
                            case DictionaryEntry.READING /* 11 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, ((Boolean) obj2).booleanValue(), false, false, false, false, 63487));
                                break;
                            case DictionaryEntry.PRONUNCIATION /* 12 */:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, ((Boolean) obj2).booleanValue(), false, false, false, 61439));
                                break;
                            case 13:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, ((Boolean) obj2).booleanValue(), false, false, 57343));
                                break;
                            case 14:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, ((Boolean) obj2).booleanValue(), false, 49151));
                                break;
                            default:
                                h13Var2.b(ky9.a(ky9Var, null, null, 0, 0, 0, 0, 0, null, null, null, false, false, false, false, false, ((Boolean) obj2).booleanValue(), 32767));
                                break;
                        }
                        return dj9Var;
                    }
                };
                b33Var.k0(objP16);
            }
            t(R.string.widget_show_streak, z23, (h13) objP16, b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8((Object) ky9Var, (Object) h13Var, i2, (byte) 23);
        }
    }

    public static final ll5 i0(ll5 ll5Var, gu5 gu5Var, ju5 ju5Var) {
        return ll5Var.c(new ku5(gu5Var, ju5Var));
    }

    public static final void j(ky9 ky9Var, g76 g76Var, int i2, lf1 lf1Var, int i3) {
        int i4;
        ky9 ky9Var2;
        g76 g76Var2;
        b33 b33Var;
        Object d90Var;
        zq5 zq5Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-1715891482);
        int i5 = (b33Var2.g(ky9Var) ? 4 : 2) | i3 | (b33Var2.g(g76Var) ? 32 : 16) | (b33Var2.e(i2) ? 256 : 128);
        if (b33Var2.S(i5 & 1, (i5 & 147) != 146)) {
            Context context = (Context) b33Var2.k(ch.b);
            Object objP = b33Var2.P();
            ek1 ek1Var = null;
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(null);
                b33Var2.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                objP2 = n62.N(null);
                b33Var2.k0(objP2);
            }
            zq5 zq5Var3 = (zq5) objP2;
            boolean zI = b33Var2.i(context);
            Object objP3 = b33Var2.P();
            byte b2 = 3;
            if (zI || objP3 == zh0Var) {
                objP3 = new e7(context, zq5Var3, ek1Var, b2);
                b33Var2.k0(objP3);
            }
            mj7.W(b33Var2, (v13) objP3, dj9.a);
            ay9 ay9Var = (ay9) zq5Var3.getValue();
            boolean zI2 = ((i5 & 14) == 4) | ((i5 & 896) == 256) | b33Var2.i(context) | ((i5 & 112) == 32);
            Object objP4 = b33Var2.P();
            if (zI2 || objP4 == zh0Var) {
                d90Var = new d90(zq5Var3, context, i2, ky9Var, g76Var, zq5Var2, null);
                i4 = i2;
                g76Var2 = g76Var;
                zq5Var = zq5Var2;
                ky9Var2 = ky9Var;
                b33Var2.k0(d90Var);
            } else {
                d90Var = objP4;
                ky9Var2 = ky9Var;
                g76Var2 = g76Var;
                zq5Var = zq5Var2;
                i4 = i2;
            }
            List list = ky9.q;
            mj7.X(ky9Var2, ay9Var, (v13) d90Var, b33Var2);
            b33Var = b33Var2;
            st3.c(rr5.f0(bi1.g(rr5.B(l68.f(il5.b, 1.0f), hk7.b(24.0f)), new ej4(r55.Z(new p81(-31984681582854144L), new p81(-10796925011886080L), new p81(-2571147812012032L)), null, 0L, 9187343241974906880L)), 16.0f), t.n0, rw.Y(-805635908, new w(g76Var2, zq5Var, (byte) 3), b33Var2), b33Var, 3120, 4);
        } else {
            i4 = i2;
            ky9Var2 = ky9Var;
            g76Var2 = g76Var;
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq8(ky9Var2, g76Var2, i4, i3);
        }
    }

    public static final void j0(rc4 rc4Var, h69 h69Var, gy5 gy5Var) {
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            d79 d79VarD = rc4Var.d();
            if (d79VarD == null) {
                return;
            }
            t69 t69Var = rc4Var.e;
            if (t69Var == null) {
                return;
            }
            x64 x64VarC = rc4Var.c();
            if (x64VarC == null) {
                return;
            }
            jl8.j(h69Var, rc4Var.a, d79VarD.a, x64VarC, t69Var, rc4Var.b(), gy5Var);
        } finally {
            ww6.v(z88VarC, z88VarG, h13VarE);
        }
    }

    public static final void k(String str, ll5 ll5Var, lf1 lf1Var, int i2) {
        ll5Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(976475713);
        int i3 = (b33Var.g(str) ? 4 : 2) | i2;
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            boolean z = (i3 & 14) == 4;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            ek1 ek1Var = null;
            byte b2 = 6;
            if (z || objP == zh0Var) {
                objP = new qo8(str, ek1Var, b2);
                b33Var.k0(objP);
            }
            zq5 zq5VarP = i52.P(null, str, (v13) objP, b33Var, ((i3 << 3) & 112) | 6);
            ll5 ll5VarF0 = rr5.f0(bi1.h(rr5.B(ll5Var, hk7.b(20.0f)), -4294967296L, oz.z), 16.0f);
            b85 b85VarC = de0.c(t.j0, false);
            int iHashCode = Long.hashCode(b33Var.U);
            sb6 sb6VarM = b33Var.m();
            ll5 ll5VarB = bi1.B(b33Var, ll5VarF0);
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
            b33Var.b0(-391059391);
            ac0 ac0Var = (ac0) zq5VarP.getValue();
            if (ac0Var != null) {
                mp2 mp2Var = l68.c;
                boolean zI = b33Var.i(ac0Var);
                Object objP2 = b33Var.P();
                if (zI || objP2 == zh0Var) {
                    objP2 = new gs7((Object) ac0Var, (byte) 16);
                    b33Var.k0(objP2);
                }
                a(mp2Var, (h13) objP2, b33Var, 6);
            }
            b33Var.q(false);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wc0(str, ll5Var, i2, (byte) 5);
        }
    }

    public static final String k0(x34 x34Var, String str) {
        x34Var.getClass();
        Object obj = x34Var.get(str);
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var != null) {
            if (!c44Var.b()) {
                c44Var = null;
            }
            if (c44Var != null) {
                return c44Var.a();
            }
        }
        return null;
    }

    public static final void l(h13 h13Var, f13 f13Var, f13 f13Var2, String str, lf1 lf1Var, int i2) {
        h13Var.getClass();
        f13Var.getClass();
        f13Var2.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1391834486);
        int i3 = (b33Var.i(h13Var) ? 4 : 2) | i2 | (b33Var.i(f13Var) ? 32 : 16) | (b33Var.g(str) ? 2048 : 1024);
        if (b33Var.S(i3 & 1, (i3 & 1171) != 1170)) {
            b33Var.X();
            if ((i2 & 1) != 0 && !b33Var.B()) {
                b33Var.V();
            }
            b33Var.r();
            bi1.a(f13Var2, new h22(false, false, false, false, 4071), rw.Y(388015039, new t29(h13Var, f13Var, str, f13Var2), b33Var), b33Var, 438);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new t29(h13Var, f13Var, f13Var2, str, i2);
        }
    }

    public static void l0(short[] sArr, int i2, int i3) {
        int i4 = i3 - 65536;
        int i5 = 0;
        while (true) {
            int i6 = i2 - 1;
            if (i5 >= i6) {
                sArr[i6] = (short) sd0.d0(i3 * sArr[i6], 16);
                return;
            } else {
                sArr[i5] = (short) sd0.d0(sArr[i5] * i3, 16);
                i3 += sd0.d0(i3 * i4, 16);
                i5++;
            }
        }
    }

    public static final void m(b69 b69Var, boolean z, lf1 lf1Var, int i2) {
        d79 d79VarD;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(626339208);
        int i3 = (b33Var.i(b69Var) ? 4 : 2) | i2 | (b33Var.h(z) ? 32 : 16);
        if (!b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            b33Var.V();
        } else if (z) {
            b33Var.b0(1530097388);
            rc4 rc4Var = b69Var.d;
            c79 c79Var = null;
            if (rc4Var != null && (d79VarD = rc4Var.d()) != null) {
                c79 c79Var2 = d79VarD.a;
                rc4 rc4Var2 = b69Var.d;
                if (!(rc4Var2 != null ? rc4Var2.p : true)) {
                    c79Var = c79Var2;
                }
            }
            if (c79Var == null) {
                b33Var.b0(1530097387);
                b33Var.q(false);
            } else {
                b33Var.b0(1530097388);
                if (q79.c(b69Var.l().b)) {
                    b33Var.b0(2110860558);
                    b33Var.q(false);
                } else {
                    b33Var.b0(2109807302);
                    int iN = b69Var.b.n((int) (b69Var.l().b >> 32));
                    int iN2 = b69Var.b.n((int) (b69Var.l().b & 4294967295L));
                    bg7 bg7VarA = c79Var.a(iN);
                    bg7 bg7VarA2 = c79Var.a(Math.max(iN2 - 1, 0));
                    rc4 rc4Var3 = b69Var.d;
                    if (rc4Var3 == null || !((Boolean) rc4Var3.m.getValue()).booleanValue()) {
                        b33Var.b0(2110490542);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(2110225306);
                        lo8.a(true, bg7VarA, b69Var, b33Var, ((i3 << 6) & 896) | 6);
                        b33Var.q(false);
                    }
                    rc4 rc4Var4 = b69Var.d;
                    if (rc4Var4 == null || !((Boolean) rc4Var4.n.getValue()).booleanValue()) {
                        b33Var.b0(2110838734);
                        b33Var.q(false);
                    } else {
                        b33Var.b0(2110574459);
                        lo8.a(false, bg7VarA2, b69Var, b33Var, ((i3 << 6) & 896) | 6);
                        b33Var.q(false);
                    }
                    b33Var.q(false);
                }
                rc4 rc4Var5 = b69Var.d;
                if (rc4Var5 != null) {
                    e86 e86Var = rc4Var5.l;
                    if (!tt3.o0(b69Var.t.a.Y, b69Var.l().a.Y)) {
                        e86Var.setValue(Boolean.FALSE);
                    }
                    if (rc4Var5.b()) {
                        if (((Boolean) e86Var.getValue()).booleanValue()) {
                            b69Var.s();
                        } else {
                            b69Var.m();
                        }
                    }
                }
                b33Var.q(false);
            }
            b33Var.q(false);
        } else {
            b33Var.b0(1989076778);
            b33Var.q(false);
            b69Var.m();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new lh(b69Var, z, i2, (byte) 3);
        }
    }

    public static final void m0(q69 q69Var, rc4 rc4Var, h69 h69Var, ol3 ol3Var, gy5 gy5Var) {
        xd5 xd5Var = rc4Var.d;
        fl1 fl1Var = rc4Var.v;
        fl1 fl1Var2 = rc4Var.w;
        ad7 ad7Var = new ad7();
        zu7 zu7Var = new zu7((Object) xd5Var, (Object) fl1Var, (Object) ad7Var, (byte) 12);
        af6 af6Var = q69Var.a;
        af6Var.e(h69Var, ol3Var, zu7Var, fl1Var2);
        t69 t69Var = new t69(q69Var, af6Var);
        q69Var.b.set(t69Var);
        ad7Var.X = t69Var;
        rc4Var.e = t69Var;
        j0(rc4Var, h69Var, gy5Var);
    }

    public static final void n(ky9 ky9Var, g76 g76Var, int i2, h13 h13Var, f13 f13Var, lf1 lf1Var, int i3) {
        b33 b33Var;
        zq5 zq5Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(-344135056);
        int i4 = i3 | (b33Var2.g(ky9Var) ? 4 : 2) | (b33Var2.g(g76Var) ? 32 : 16) | (b33Var2.e(i2) ? 256 : 128) | (b33Var2.i(h13Var) ? 2048 : 1024);
        if (b33Var2.S(i4 & 1, (i4 & 1171) != 1170)) {
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = n62.N(ky9Var);
                b33Var2.k0(objP);
            }
            zq5 zq5Var2 = (zq5) objP;
            mp2 mp2Var = l68.c;
            rb2 rb2Var = i89.a;
            long j2 = ((k76) b33Var2.k(rb2Var)).a;
            bf3 bf3Var = oz.z;
            ll5 ll5VarF0 = rr5.f0(st3.N(bi1.O(bi1.O(bi1.h(mp2Var, j2, bf3Var), bi1.m), bi1.o), st3.E(b33Var2), false, 14), 20.0f);
            ka1 ka1VarA = ia1.a(new ys(12.0f, true, new qi0((byte) 6)), t.v0, b33Var2, 6);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarF0);
            ff1.l.getClass();
            b33Var2.e0();
            boolean z = b33Var2.T;
            do3 do3Var = p74.W0;
            if (z) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            ne1 ne1Var = t.O0;
            nl8.B(b33Var2, ne1Var, ka1VarA);
            ne1 ne1Var2 = t.N0;
            nl8.B(b33Var2, ne1Var2, sb6VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            ne1 ne1Var3 = t.P0;
            nl8.B(b33Var2, ne1Var3, numValueOf);
            nl8.y(b33Var2);
            ne1 ne1Var4 = t.M0;
            nl8.B(b33Var2, ne1Var4, ll5VarB);
            String strI = un9.i(R.string.widget_settings_title, b33Var2);
            rb2 rb2Var2 = i89.b;
            z69.b(strI, null, ((k76) b33Var2.k(rb2Var)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(rb2Var2)).b, 0L, hk8.h(20), ax2.l0, null, null, null, 0L, null, 0, 0L, null, 0, 16777209), b33Var2, 0, 0, 131066);
            ky9 ky9Var2 = (ky9) zq5Var2.getValue();
            List list = ky9.q;
            j(ky9Var2, g76Var, i2, b33Var2, i4 & 1008);
            z69.b(un9.i(R.string.widget_size_hint, b33Var2), null, ((k76) b33Var2.k(rb2Var)).f, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(rb2Var2)).j, 0L, 0L, ax2.i0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var2, 0, 0, 131066);
            ky9 ky9Var3 = (ky9) zq5Var2.getValue();
            Object objP2 = b33Var2.P();
            if (objP2 == zh0Var) {
                zq5Var = zq5Var2;
                objP2 = new xq7(zq5Var, (byte) 28);
                b33Var2.k0(objP2);
            } else {
                zq5Var = zq5Var2;
            }
            i(ky9Var3, (h13) objP2, b33Var2, 48);
            ll5 ll5VarH = bi1.h(rr5.B(l68.h(l68.f(il5.b, 1.0f), 52.0f), hk7.a(50)), ((k76) b33Var2.k(rb2Var)).h, bf3Var);
            boolean z2 = (i4 & 7168) == 2048;
            Object objP3 = b33Var2.P();
            if (z2 || objP3 == zh0Var) {
                objP3 = new ub(h13Var, zq5Var, (byte) 9);
                b33Var2.k0(objP3);
            }
            ll5 ll5VarZ = eh9.Z(ll5VarH, false, null, null, (f13) objP3, 15);
            b85 b85VarC = de0.c(t.n0, false);
            int iHashCode2 = Long.hashCode(b33Var2.U);
            sb6 sb6VarM2 = b33Var2.m();
            ll5 ll5VarB2 = bi1.B(b33Var2, ll5VarZ);
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(do3Var);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, ne1Var, b85VarC);
            nl8.B(b33Var2, ne1Var2, sb6VarM2);
            fo0.t(iHashCode2, b33Var2, ne1Var3, b33Var2);
            nl8.B(b33Var2, ne1Var4, ll5VarB2);
            z69.b(un9.i(R.string.widget_done, b33Var2), null, ((k76) b33Var2.k(rb2Var)).j, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var2.k(rb2Var2)).k, b33Var2, 0, 0, 131066);
            b33Var = b33Var2;
            b33Var.q(true);
            b33Var.q(true);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ae1(ky9Var, g76Var, i2, h13Var, f13Var, i3, (byte) 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [df1, v67] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList n0(n78 n78Var, int i2, Integer num) {
        ?? v67Var = new v67(n78Var, (byte) 0);
        int iQ = n78Var.q(i2);
        w23 w23VarA = n78Var.a(i2);
        while (i2 >= 0) {
            v67Var.l(n78Var.i(i2), n78Var.k(i2) ? n78Var.p(i2, n78Var.b) : kf1.a, n78Var.a.h(i2), num);
            if (iQ >= 0) {
                w23 w23Var = w23VarA;
                w23VarA = n78Var.a(iQ);
                i2 = iQ;
                iQ = n78Var.q(iQ);
                num = w23Var;
            } else {
                i2 = iQ;
                num = w23VarA;
            }
        }
        return (ArrayList) v67Var.a;
    }

    public static final void o(final String str, boolean z, boolean z2, final ll5 ll5Var, final f13 f13Var, lf1 lf1Var, final int i2, final int i3) {
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        final boolean z5;
        final boolean z6;
        boolean z7;
        boolean z8;
        k76 k76Var;
        boolean z9;
        str.getClass();
        f13Var.getClass();
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1354325994);
        int i6 = i2 | (b33Var.g(str) ? 4 : 2);
        int i7 = i3 & 2;
        if (i7 != 0) {
            i4 = i6 | 48;
            z3 = z;
        } else {
            z3 = z;
            i4 = i6 | (b33Var.h(z3) ? 32 : 16);
        }
        int i8 = i3 & 4;
        if (i8 != 0) {
            i5 = i4 | 384;
            z4 = z2;
        } else {
            z4 = z2;
            i5 = i4 | (b33Var.h(z4) ? 256 : 128);
        }
        int i9 = i5 | (b33Var.i(f13Var) ? 16384 : 8192);
        if (b33Var.S(i9 & 1, (i9 & 9363) != 9362)) {
            boolean z10 = i7 != 0 ? false : z3;
            boolean z11 = i8 != 0 ? true : z4;
            k76 k76Var2 = (k76) b33Var.k(i89.a);
            Object objP = b33Var.P();
            if (objP == kf1.a) {
                objP = fo0.h(b33Var);
            }
            aq5 aq5Var = (aq5) objP;
            boolean z12 = z11 && !z10;
            ll5 ll5VarH = bi1.h(rr5.B(k02.N(l68.h(l68.f(ll5Var, 1.0f), 52.0f), aq5Var, 0.0f, 0.0f, b33Var, 48, 6), sy.a), z11 ? k76Var2.h : p81.c(k76Var2.h, 0.45f), oz.z);
            ll5 ll5VarY = il5.b;
            if (z12) {
                z8 = true;
                k76Var = k76Var2;
                z7 = false;
                ll5VarY = eh9.Y(ll5VarY, aq5Var, null, false, null, null, f13Var, 28);
            } else {
                z7 = false;
                z8 = true;
                k76Var = k76Var2;
            }
            ll5 ll5VarC = ll5VarH.c(ll5VarY);
            b85 b85VarC = de0.c(t.n0, z7);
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
            if (z10) {
                b33Var.b0(-1101423106);
                r55.b(null, 26.0f, k76Var.j, b33Var, 48, 1);
                b33Var.q(z7);
                z9 = z8;
            } else {
                b33Var.b0(215675404);
                z69.b(str, null, k76Var.j, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((dh9) b33Var.k(i89.b)).k, b33Var, i9 & 14, 24960, 110586);
                b33Var = b33Var;
                b33Var.q(false);
                z9 = true;
            }
            b33Var.q(z9);
            z5 = z10;
            z6 = z11;
        } else {
            b33Var.V();
            z5 = z3;
            z6 = z4;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new v13(str, z5, z6, ll5Var, f13Var, i2, i3) { // from class: s29
                public final /* synthetic */ String X;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ ll5 h0;
                public final /* synthetic */ f13 i0;
                public final /* synthetic */ byte j0;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.j0 = i3;
                }

                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT0 = o42.t0(3073);
                    l80.o(this.X, this.Y, this.Z, this.h0, this.i0, (lf1) obj, iT0, this.j0);
                    return dj9.a;
                }
            };
        }
    }

    public static final void o0(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            ju1.m(wl1.l("index (", i2, ") is out of bound of [0, ", i3, ")"));
        }
    }

    public static final void p(String str, ll5 ll5Var, lf1 lf1Var, int i2) {
        b33 b33Var;
        ll5 ll5Var2;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(1955717162);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2) | 48;
        if (b33Var2.S(i3 & 1, (i3 & 19) != 18)) {
            b89 b89Var = ((dh9) b33Var2.k(i89.b)).e;
            long j2 = ((k76) b33Var2.k(i89.a)).f;
            il5 il5Var = il5.b;
            b33Var = b33Var2;
            z69.b(str, rr5.h0(il5Var, 20.0f, 0.0f, 2), j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89Var, b33Var, i3 & 14, 0, 131064);
            ll5Var2 = il5Var;
        } else {
            b33Var = b33Var2;
            b33Var.V();
            ll5Var2 = ll5Var;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new wc0(str, ll5Var2, i2, (byte) 6);
        }
    }

    public static final void q(String str, lf1 lf1Var, int i2) {
        b33 b33Var;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(14841829);
        int i3 = i2 | (b33Var2.g(str) ? 4 : 2);
        if (b33Var2.S(i3 & 1, (i3 & 3) != 2)) {
            b33Var = b33Var2;
            z69.b(str, rr5.h0(il5.b, 20.0f, 0.0f, 2), ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((dh9) b33Var2.k(i89.b)).b, b33Var, (i3 & 14) | 48, 24960, 110584);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new s01((byte) 26, i2, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void r(int i2, int i3, ps3 ps3Var, h13 h13Var, lf1 lf1Var, int i4) {
        b33 b33Var;
        a86 a86Var;
        boolean z;
        b33 b33Var2 = (b33) lf1Var;
        b33Var2.c0(683301673);
        int i5 = i4 | (b33Var2.e(i2) ? 4 : 2) | (b33Var2.e(i3) ? 32 : 16) | (b33Var2.i(ps3Var) ? 256 : 128) | (b33Var2.i(h13Var) ? 2048 : 1024);
        if (b33Var2.S(i5 & 1, (i5 & 1171) != 1170)) {
            Object objP = b33Var2.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                objP = wl1.i(i3, b33Var2);
            }
            a86 a86Var2 = (a86) objP;
            Integer numValueOf = Integer.valueOf(i3);
            Object[] objArr = (i5 & 112) == 32;
            Object objP2 = b33Var2.P();
            ek1 ek1Var = null;
            if (objArr != false || objP2 == zh0Var) {
                objP2 = new md3(i3, a86Var2, (ek1) null);
                b33Var2.k0(objP2);
            }
            mj7.W(b33Var2, (v13) objP2, numValueOf);
            zq5 zq5VarT = n62.T(h13Var, b33Var2);
            boolean zG = b33Var2.g(zq5VarT);
            Object objP3 = b33Var2.P();
            if (zG || objP3 == zh0Var) {
                objP3 = new xl9(a86Var2, zq5VarT, ek1Var, (byte) 5);
                b33Var2.k0(objP3);
            }
            mj7.W(b33Var2, (v13) objP3, dj9.a);
            ll5 ll5VarF = l68.f(il5.b, 1.0f);
            ka1 ka1VarA = ia1.a(rw.e, t.v0, b33Var2, 0);
            int iHashCode = Long.hashCode(b33Var2.U);
            sb6 sb6VarM = b33Var2.m();
            ll5 ll5VarB = bi1.B(b33Var2, ll5VarF);
            ff1.l.getClass();
            b33Var2.e0();
            if (b33Var2.T) {
                b33Var2.l(p74.W0);
            } else {
                b33Var2.n0();
            }
            nl8.B(b33Var2, t.O0, ka1VarA);
            nl8.B(b33Var2, t.N0, sb6VarM);
            nl8.B(b33Var2, t.P0, Integer.valueOf(iHashCode));
            nl8.y(b33Var2);
            nl8.B(b33Var2, t.M0, ll5VarB);
            z69.b(un9.i(i2, b33Var2) + ": " + k75.m0(a86Var2.h()) + "%", null, ((k76) b33Var2.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, b89.a(((dh9) b33Var2.k(i89.b)).e, 0L, 0L, ax2.k0, null, null, null, 0L, null, 0, 0L, null, 0, 16777211), b33Var2, 0, 0, 131066);
            float fH = a86Var2.h();
            x31 x31Var = new x31((float) ps3Var.X, (float) ps3Var.Y);
            Object objP4 = b33Var2.P();
            if (objP4 == zh0Var) {
                a86Var = a86Var2;
                objP4 = new m22(a86Var, (byte) 15);
                b33Var2.k0(objP4);
            } else {
                a86Var = a86Var2;
            }
            h13 h13Var2 = (h13) objP4;
            boolean z2 = (i5 & 7168) == 2048;
            Object objP5 = b33Var2.P();
            if (z2 || objP5 == zh0Var) {
                z = true;
                objP5 = new k22(h13Var, a86Var, 1 == true ? 1 : 0);
                b33Var2.k0(objP5);
            } else {
                z = true;
            }
            rw.b(fH, h13Var2, null, x31Var, 0, false, (f13) objP5, 0L, 0L, 0L, b33Var2, 48, 4020);
            b33Var = b33Var2;
            b33Var.q(z);
        } else {
            b33Var = b33Var2;
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gy3(i2, i3, ps3Var, h13Var, i4);
        }
    }

    public static final void s(Integer num, h13 h13Var, lf1 lf1Var, int i2) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(487244855);
        int i3 = (b33Var.g(num) ? 4 : 2) | i2 | (b33Var.i(h13Var) ? 32 : 16);
        if (b33Var.S(i3 & 1, (i3 & 19) != 18)) {
            byte b2 = 6;
            o32.a(null, new ys(10.0f, true, new qi0(b2)), new ys(10.0f, true, new qi0(b2)), null, 0, 0, rw.Y(-744969252, new ds7(num, h13Var, (byte) 11), b33Var), b33Var, 1573296, 57);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new ah8((Object) num, (Object) h13Var, i2, (byte) 24);
        }
    }

    public static final void t(int i2, boolean z, h13 h13Var, lf1 lf1Var, int i3) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-843510851);
        int i4 = (b33Var.e(i2) ? 4 : 2) | i3 | (b33Var.h(z) ? 32 : 16) | (b33Var.i(h13Var) ? 256 : 128);
        if (b33Var.S(i4 & 1, (i4 & 147) != 146)) {
            ll5 ll5VarF = l68.f(il5.b, 1.0f);
            boolean z2 = ((i4 & 896) == 256) | ((i4 & 112) == 32);
            Object objP = b33Var.P();
            if (z2 || objP == kf1.a) {
                objP = new z10(h13Var, z, (byte) 6);
                b33Var.k0(objP);
            }
            ll5 ll5VarH0 = rr5.h0(eh9.Z(ll5VarF, false, null, null, (f13) objP, 15), 0.0f, 4.0f, 1);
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
            z69.b(un9.i(i2, b33Var), new e84(1.0f, true), ((k76) b33Var.k(i89.a)).e, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((dh9) b33Var.k(i89.b)).d, b33Var, 0, 0, 131064);
            rw.c(z, h13Var, false, null, b33Var, (i4 >> 3) & 126, 12);
            b33Var.q(true);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new p56(i2, z, h13Var, i3);
        }
    }

    public static final void u(b69 b69Var, lf1 lf1Var, int i2) {
        cp cpVarK;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1436003720);
        int i3 = (b33Var.i(b69Var) ? 4 : 2) | i2;
        byte b2 = 0;
        if (b33Var.S(i3 & 1, (i3 & 3) != 2)) {
            rc4 rc4Var = b69Var.d;
            if (rc4Var == null || !((Boolean) rc4Var.o.getValue()).booleanValue() || (cpVarK = b69Var.k()) == null || cpVarK.Y.length() <= 0) {
                b33Var.b0(-2111042550);
                b33Var.q(false);
            } else {
                b33Var.b0(-2112351432);
                boolean zG = b33Var.g(b69Var);
                Object objP = b33Var.P();
                zh0 zh0Var = kf1.a;
                if (zG || objP == zh0Var) {
                    objP = new w59(b69Var);
                    b33Var.k0(objP);
                }
                o49 o49Var = (o49) objP;
                r02 r02Var = (r02) b33Var.k(jg1.i);
                gy5 gy5Var = b69Var.b;
                long j2 = b69Var.l().b;
                int i4 = q79.c;
                int iN = gy5Var.n((int) (j2 >> 32));
                rc4 rc4Var2 = b69Var.d;
                d79 d79VarD = rc4Var2 != null ? rc4Var2.d() : null;
                d79VarD.getClass();
                c79 c79Var = d79VarD.a;
                qc7 qc7VarC = c79Var.c(v62.B(iN, 0, c79Var.a.a.Y.length()));
                long jFloatToRawIntBits = (Float.floatToRawIntBits((r02Var.D0(2.0f) / 2.0f) + qc7VarC.a) << 32) | (4294967295L & Float.floatToRawIntBits(qc7VarC.d));
                boolean zF = b33Var.f(jFloatToRawIntBits);
                Object objP2 = b33Var.P();
                if (zF || objP2 == zh0Var) {
                    objP2 = new nl1(jFloatToRawIntBits);
                    b33Var.k0(objP2);
                }
                iy5 iy5Var = (iy5) objP2;
                boolean zI = b33Var.i(o49Var) | b33Var.i(b69Var);
                Object objP3 = b33Var.P();
                if (zI || objP3 == zh0Var) {
                    objP3 = new pl1(o49Var, b69Var, b2);
                    b33Var.k0(objP3);
                }
                ll5 ll5VarB = xt8.b(il5.b, o49Var, (PointerInputEventHandler) objP3);
                boolean zF2 = b33Var.f(jFloatToRawIntBits);
                Object objP4 = b33Var.P();
                if (zF2 || objP4 == zh0Var) {
                    objP4 = new y5(jFloatToRawIntBits, (byte) 6);
                    b33Var.k0(objP4);
                }
                sd0.h(iy5Var, nw7.b(ll5VarB, false, (h13) objP4), 0L, b33Var, 0);
                b33Var.q(false);
            }
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new w0(b69Var, i2, (byte) 9);
        }
    }

    public static final boolean v(vj8 vj8Var, int i2, x2 x2Var, boolean z) {
        boolean z2;
        synchronized (u) {
            try {
                int i3 = vj8Var.d;
                if (i3 == i2) {
                    vj8Var.c = x2Var;
                    z2 = true;
                    if (z) {
                        vj8Var.e++;
                    }
                    vj8Var.d = i3 + 1;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static final boolean w(x34 x34Var, String str) {
        Object obj = x34Var.get(str);
        c44 c44Var = obj instanceof c44 ? (c44) obj : null;
        if (c44Var == null) {
            return false;
        }
        c44 c44Var2 = c44Var.b() ? null : c44Var;
        if (c44Var2 != null) {
            return tt3.o0(i34.d(c44Var2), Boolean.TRUE);
        }
        return false;
    }

    public static final int x(int i2, int i3, int[] iArr) {
        iArr.getClass();
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static final int y(long[] jArr, int i2, long j2) {
        jArr.getClass();
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static ll5 z(ll5 ll5Var) {
        if (d72.a(40.0f, 0.0f) > 0) {
            d72.a(40.0f, 0.0f);
        }
        return yd5.C(ll5Var, new hd0(0, true));
    }

    public abstract long C();

    public ig5 D() {
        return wq3.k;
    }

    public abstract void p0(z67 z67Var);
}
