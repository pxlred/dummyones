package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pq9 {
    public static volatile long d;
    public static final pq9 a = new pq9();
    public static final vn b = new vn(64, 0.75f, true, (byte) 11);
    public static final HashMap c = new HashMap();
    public static final t98 e = new t98();
    public static final HashMap f = new HashMap();

    public static boolean a(fc5 fc5Var) {
        return (fc5Var == null || n72.H(fc5Var) || n72.G(fc5Var)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(bq bqVar, Context context) {
        Object tg7Var;
        aj0 aj0Var = bqVar.e;
        boolean z = false;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
            tg7Var = Boolean.valueOf(activityManager != null && activityManager.isLowRamDevice());
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Object obj = Boolean.FALSE;
        if (tg7Var instanceof tg7) {
            tg7Var = obj;
        }
        boolean zBooleanValue = ((Boolean) tg7Var).booleanValue();
        if (((Boolean) aj0Var.T0(dg6.e)).booleanValue()) {
            if (((Boolean) aj0Var.T0(dg6.f)).booleanValue()) {
                fv5 fv5Var = fv5.a;
                if (fv5.b()) {
                    z = true;
                }
            }
        }
        fv5 fv5Var2 = fv5.a;
        return (fv5.b() || z || zBooleanValue) ? 360 : 720;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, fc5 fc5Var, fk1 fk1Var) {
        nq9 nq9Var;
        Object rt9Var;
        pz1 pz1VarV;
        if (fk1Var instanceof nq9) {
            nq9Var = (nq9) fk1Var;
            int i = nq9Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                nq9Var.k0 = i - Integer.MIN_VALUE;
            } else {
                nq9Var = new nq9(this, fk1Var);
            }
        }
        Object objH0 = nq9Var.i0;
        jm1 jm1Var = jm1.X;
        int i2 = nq9Var.k0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(objH0);
            if (a(fc5Var)) {
                fc5Var.getClass();
                if (n72.J(fc5Var)) {
                    String str = fc5Var.a;
                    str.getClass();
                    rt9Var = new rt9(str, new r46((byte) 16));
                } else {
                    synchronized (this) {
                        rt9Var = (rt9) b.get(fc5Var.a);
                        if (rt9Var == null) {
                            Long l = (Long) c.get(fc5Var.a);
                            if (l == null || l.longValue() <= System.currentTimeMillis()) {
                                rt9Var = null;
                            } else {
                                rt9Var = Boolean.FALSE;
                            }
                        }
                    }
                }
                if (rt9Var instanceof rt9) {
                    e.put(fc5Var.a, vr9.Y);
                    return rt9Var;
                }
                if (tt3.o0(rt9Var, Boolean.FALSE)) {
                    e.put(fc5Var.a, vr9.Z);
                    return null;
                }
                if (System.currentTimeMillis() >= d) {
                    e.put(fc5Var.a, vr9.X);
                    synchronized (this) {
                        HashMap map = f;
                        pz1VarV = (pz1) map.get(fc5Var.a);
                        if (pz1VarV == null) {
                            ck1 ck1Var = bqVar.b;
                            px1 px1Var = w32.a;
                            pz1VarV = rr5.v(ck1Var, mw1.Z, new qo8((Object) bqVar, (Object) fc5Var, ek1Var, (byte) 8), 2);
                            map.put(fc5Var.a, pz1VarV);
                        }
                    }
                    nq9Var.h0 = fc5Var;
                    nq9Var.k0 = 1;
                    objH0 = pz1VarV.h0(nq9Var);
                    if (objH0 == jm1Var) {
                        return jm1Var;
                    }
                }
            }
            return null;
        }
        if (i2 != 1) {
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fc5Var = nq9Var.h0;
        x32.R(objH0);
        rt9 rt9Var2 = (rt9) objH0;
        e.put(fc5Var.a, rt9Var2 != null ? vr9.Y : vr9.Z);
        return rt9Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x030a, code lost:
    
        if (defpackage.s38.z0(r6, r2) == r3) goto L139;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:55:0x011e, B:48:0x010b], limit reached: 163 */
    /* JADX WARN: Path cross not found for [B:55:0x011e, B:50:0x0111], limit reached: 163 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02c3 A[Catch: Exception -> 0x02bb, CancellationException -> 0x0314, TryCatch #2 {Exception -> 0x02bb, blocks: (B:115:0x0280, B:121:0x02c3, B:122:0x02cc), top: B:148:0x0259 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v15, types: [vc7] */
    /* JADX WARN: Type inference failed for: r31v1 */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:138:0x030a -> B:14:0x0047). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bq bqVar, fc5 fc5Var, fk1 fk1Var) throws IOException {
        oq9 oq9Var;
        aj0 aj0Var;
        Throwable th;
        Object tg7Var;
        CharSequence charSequence;
        ?? r31;
        oc9 oc9Var;
        long[] jArr;
        fc5 fc5Var2;
        aj0 aj0Var2;
        int i;
        oc9 oc9Var2;
        String string;
        String str;
        ?? arrayList;
        String string2;
        ?? r16;
        boolean z;
        String string3;
        String string4;
        om1 om1Var;
        ek1 ek1Var;
        long[] jArr2;
        ek1 ek1Var2;
        oc9 oc9Var3;
        aj0 aj0Var3;
        fc5 fc5Var3;
        int i2;
        vc7 vc7Var;
        fc5 fc5Var4 = fc5Var;
        if (fk1Var instanceof oq9) {
            oq9Var = (oq9) fk1Var;
            int i3 = oq9Var.p0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                oq9Var.p0 = i3 - Integer.MIN_VALUE;
            } else {
                oq9Var = new oq9(this, fk1Var);
            }
        }
        Object objX = oq9Var.n0;
        jm1 jm1Var = jm1.X;
        int i4 = oq9Var.p0;
        byte b2 = 2;
        boolean z2 = true;
        ek1 ek1Var3 = null;
        if (i4 == 0) {
            x32.R(objX);
            aj0Var = bqVar.f;
            if (((wq3) aj0Var.X).c()) {
                try {
                    xl9 xl9Var = new xl9(aj0Var, fc5Var4, ek1Var3, b2);
                    oq9Var.h0 = fc5Var4;
                    oq9Var.i0 = aj0Var;
                    oq9Var.j0 = null;
                    oq9Var.p0 = 1;
                    objX = c0a.x(5000L, xl9Var, oq9Var);
                } catch (Throwable th2) {
                    th = th2;
                    tg7Var = new tg7(th);
                    if (tg7Var instanceof tg7) {
                    }
                    om1Var = (om1) tg7Var;
                    if (om1Var != null) {
                    }
                    ge2 ge2Var = ge2.X;
                    fc5Var4.getClass();
                    wc5 wc5Var = fc5Var4.d;
                    wc5Var.getClass();
                    Bundle bundle = wc5Var.J;
                    charSequence = wc5Var.a;
                    if (charSequence != null) {
                    }
                    r31 = 1;
                    oc9Var = null;
                    if (oc9Var != null) {
                    }
                    return ek1Var3;
                }
                if (objX == jm1Var) {
                    return jm1Var;
                }
            }
            ge2 ge2Var2 = ge2.X;
            fc5Var4.getClass();
            wc5 wc5Var2 = fc5Var4.d;
            wc5Var2.getClass();
            Bundle bundle2 = wc5Var2.J;
            charSequence = wc5Var2.a;
            if (charSequence != null && (string = charSequence.toString()) != null) {
                str = rp8.e0(string) ? string : null;
                if (str == null) {
                    if (bundle2 == null || (string4 = bundle2.getString("artist_names")) == null) {
                        CharSequence charSequence2 = wc5Var2.b;
                        if (charSequence2 == null || (string2 = charSequence2.toString()) == null) {
                            arrayList = 0;
                        } else {
                            List listS0 = rp8.s0(string2, new String[]{", "}, 6);
                            arrayList = new ArrayList();
                            for (Object obj : listS0) {
                                if (!rp8.e0((String) obj)) {
                                    arrayList.add(obj);
                                }
                            }
                        }
                        if (arrayList == 0) {
                            arrayList = ge2Var2;
                        }
                    } else {
                        List listR0 = rp8.r0(string4, new char[]{31});
                        arrayList = new ArrayList();
                        for (Object obj2 : listR0) {
                            if (!rp8.e0((String) obj2)) {
                                arrayList.add(obj2);
                            }
                        }
                    }
                    ge2 ge2VarR0 = (bundle2 == null || (string3 = bundle2.getString("artist_ids")) == null) ? null : rp8.r0(string3, new char[]{','});
                    if (ge2VarR0 != null) {
                        ge2Var2 = ge2VarR0;
                    }
                    String str2 = fc5Var4.a;
                    str2.getClass();
                    ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
                    int i5 = 0;
                    for (Object obj3 : arrayList) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            r55.l0();
                            throw null;
                        }
                        String str3 = (String) obj3;
                        String str4 = (String) i81.M0(i5, ge2Var2);
                        if (str4 == null || rp8.e0(str4)) {
                            z = z2;
                            str4 = null;
                        } else {
                            z = z2;
                        }
                        arrayList2.add(new fv(str3, str4));
                        z2 = z;
                        i5 = i6;
                    }
                    r31 = z2;
                    r16 = str2;
                    oc9Var = new oc9(r16, str, arrayList2, null, n72.A(fc5Var4), null, false, n72.J(fc5Var4), null, null, false, null, null, 130920);
                }
                if (oc9Var != null) {
                    long[] jArr3 = new long[3];
                    jArr3[0] = 3000;
                    jArr3[r31] = 8000;
                    jArr3[2] = 20000;
                    jArr = jArr3;
                    fc5Var2 = fc5Var4;
                    aj0Var2 = aj0Var;
                    i = 0;
                    oc9Var2 = oc9Var;
                    ek1Var = r16;
                    vc7Var = new vc7();
                    qo8 qo8Var = new qo8(aj0Var2, oc9Var2, vc7Var, ek1Var3);
                    oq9Var.h0 = fc5Var2;
                    oq9Var.i0 = aj0Var2;
                    oq9Var.j0 = oc9Var2;
                    oq9Var.k0 = jArr;
                    oq9Var.l0 = vc7Var;
                    oq9Var.m0 = i;
                    oq9Var.p0 = b2;
                    objX = c0a.x(6000L, qo8Var, oq9Var);
                    if (objX == jm1Var) {
                    }
                    hs9 hs9Var = (hs9) objX;
                    if (!vc7Var.X) {
                    }
                }
                return ek1Var3;
            }
            r31 = 1;
            oc9Var = null;
            if (oc9Var != null) {
            }
            return ek1Var3;
        }
        if (i4 == 1) {
            aj0 aj0Var4 = oq9Var.i0;
            fc5 fc5Var5 = oq9Var.h0;
            try {
                x32.R(objX);
                aj0Var = aj0Var4;
                fc5Var4 = fc5Var5;
            } catch (Throwable th3) {
                th = th3;
                aj0Var = aj0Var4;
                fc5Var4 = fc5Var5;
                tg7Var = new tg7(th);
                if (tg7Var instanceof tg7) {
                }
                om1Var = (om1) tg7Var;
                if (om1Var != null) {
                }
                ge2 ge2Var22 = ge2.X;
                fc5Var4.getClass();
                wc5 wc5Var22 = fc5Var4.d;
                wc5Var22.getClass();
                Bundle bundle22 = wc5Var22.J;
                charSequence = wc5Var22.a;
                if (charSequence != null) {
                }
                r31 = 1;
                oc9Var = null;
                if (oc9Var != null) {
                }
                return ek1Var3;
            }
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i7 = oq9Var.m0;
                jArr2 = oq9Var.k0;
                oc9Var3 = oq9Var.j0;
                aj0Var3 = oq9Var.i0;
                fc5Var3 = oq9Var.h0;
                x32.R(objX);
                int i8 = i7;
                ek1 ek1Var4 = null;
                char c2 = 3;
                fc5Var2 = fc5Var3;
                aj0Var2 = aj0Var3;
                oc9Var2 = oc9Var3;
                jArr = jArr2;
                b2 = 2;
                ek1Var3 = ek1Var4;
                i = i8;
                ek1Var = ek1Var2;
                try {
                } catch (Exception e2) {
                    e = e2;
                    ek1Var = ek1Var3;
                    jArr2 = jArr;
                    ek1Var2 = ek1Var;
                    oc9Var3 = oc9Var2;
                    aj0Var3 = aj0Var2;
                    fc5Var3 = fc5Var2;
                    if ((e instanceof IOException) || ((e instanceof v4a) && (i2 = ((v4a) e).X) != 0 && i2 < 500)) {
                        return ek1Var2;
                    }
                    if (i >= jArr2.length) {
                        d = System.currentTimeMillis() + 120000;
                        return ek1Var2;
                    }
                    i8 = i + 1;
                    long j = jArr2[i];
                    oq9Var.h0 = fc5Var3;
                    oq9Var.i0 = aj0Var3;
                    oq9Var.j0 = oc9Var3;
                    oq9Var.k0 = jArr2;
                    ?? r1 = ek1Var2;
                    oq9Var.l0 = r1;
                    oq9Var.m0 = i8;
                    c2 = 3;
                    oq9Var.p0 = 3;
                    ek1Var4 = r1;
                }
                vc7Var = new vc7();
                qo8 qo8Var2 = new qo8(aj0Var2, oc9Var2, vc7Var, ek1Var3);
                oq9Var.h0 = fc5Var2;
                oq9Var.i0 = aj0Var2;
                oq9Var.j0 = oc9Var2;
                oq9Var.k0 = jArr;
                oq9Var.l0 = vc7Var;
                oq9Var.m0 = i;
                oq9Var.p0 = b2;
                objX = c0a.x(6000L, qo8Var2, oq9Var);
                if (objX == jm1Var) {
                    return jm1Var;
                }
                hs9 hs9Var2 = (hs9) objX;
                try {
                } catch (Exception e3) {
                    e = e3;
                    jArr2 = jArr;
                    ek1Var2 = ek1Var;
                    oc9Var3 = oc9Var2;
                    aj0Var3 = aj0Var2;
                    fc5Var3 = fc5Var2;
                    if (e instanceof IOException) {
                    }
                    return ek1Var2;
                }
                if (!vc7Var.X) {
                    throw new IOException("video search timed out");
                }
                if (hs9Var2 == null) {
                    Log.i("AuvalysVideo", fc5Var2.a + ": no music video found");
                    return ek1Var3;
                }
                Log.i("AuvalysVideo", fc5Var2.a + ": music video " + hs9Var2.a.a + " (score " + hs9Var2.b + ", lead " + hs9Var2.c + " ms)");
                return new rt9(hs9Var2.a.a, new mq9(hs9Var2, (byte) 0));
            }
            i = oq9Var.m0;
            vc7Var = oq9Var.l0;
            jArr = oq9Var.k0;
            oc9Var2 = oq9Var.j0;
            aj0Var2 = oq9Var.i0;
            fc5Var2 = oq9Var.h0;
            try {
                try {
                    x32.R(objX);
                } catch (Exception e4) {
                    e = e4;
                    jArr2 = jArr;
                    ek1Var2 = ek1Var3;
                    oc9Var3 = oc9Var2;
                    aj0Var3 = aj0Var2;
                    fc5Var3 = fc5Var2;
                    if (e instanceof IOException) {
                    }
                    return ek1Var2;
                }
                hs9 hs9Var22 = (hs9) objX;
                if (!vc7Var.X) {
                }
            } catch (CancellationException e5) {
                throw e5;
            }
        }
        tg7Var = (om1) objX;
        if (tg7Var instanceof tg7) {
            tg7Var = null;
        }
        om1Var = (om1) tg7Var;
        if (om1Var != null) {
            oc9 oc9Var4 = om1Var.a;
            if (oc9Var4.h) {
                Log.i("AuvalysVideo", fc5Var4.a + ": YouTube Music pairs it with " + oc9Var4.a);
                String str5 = om1Var.a.a;
                return new rt9(str5, new gs7((Object) om1Var, (byte) 29));
            }
        }
        ge2 ge2Var222 = ge2.X;
        fc5Var4.getClass();
        wc5 wc5Var222 = fc5Var4.d;
        wc5Var222.getClass();
        Bundle bundle222 = wc5Var222.J;
        charSequence = wc5Var222.a;
        if (charSequence != null) {
            if (rp8.e0(string)) {
            }
            if (str == null) {
            }
            if (oc9Var != null) {
            }
            return ek1Var3;
        }
        r31 = 1;
        oc9Var = null;
        if (oc9Var != null) {
        }
        return ek1Var3;
    }
}
