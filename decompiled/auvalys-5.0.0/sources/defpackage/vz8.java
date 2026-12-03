package defpackage;

import android.content.Context;
import android.util.Log;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vz8 {
    public static final vz8 a = new vz8();
    public static final or5 b = new or5();

    /* JADX WARN: Removed duplicated region for block: B:32:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, long j, fk1 fk1Var) {
        rz8 rz8Var;
        f2a f2aVarG;
        jz8 jz8Var;
        long j2;
        List list;
        if (fk1Var instanceof rz8) {
            rz8Var = (rz8) fk1Var;
            int i = rz8Var.n0;
            if ((i & Integer.MIN_VALUE) != 0) {
                rz8Var.n0 = i - Integer.MIN_VALUE;
            } else {
                rz8Var = new rz8(this, fk1Var);
            }
        }
        rz8 rz8Var2 = rz8Var;
        Object obj = rz8Var2.l0;
        int i2 = rz8Var2.n0;
        byte b2 = 1;
        ek1 ek1Var = null;
        jm1 jm1Var = jm1.X;
        if (i2 == 0) {
            x32.R(obj);
            jz8 jz8Var2 = new jz8(j - 2592000000L, j - 15552000000L, j);
            f2aVarG = bqVar.a().G();
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            sz8 sz8Var = new sz8(f2aVarG, jz8Var2, ek1Var, b2);
            rz8Var2.h0 = jz8Var2;
            rz8Var2.i0 = f2aVarG;
            rz8Var2.k0 = j;
            rz8Var2.n0 = 1;
            Object objX0 = rr5.x0(mw1Var, sz8Var, rz8Var2);
            if (objX0 != jm1Var) {
                jz8Var = jz8Var2;
                obj = objX0;
                j2 = j;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    x32.R(obj);
                    return obj;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = rz8Var2.k0;
            List list2 = rz8Var2.j0;
            x32.R(obj);
            list = list2;
            long j3 = j2;
            List list3 = (List) obj;
            px1 px1Var2 = w32.a;
            jm7 jm7Var = new jm7((byte) 2, j3, null, list, list3);
            rz8Var2.h0 = null;
            rz8Var2.i0 = null;
            rz8Var2.j0 = null;
            rz8Var2.k0 = j3;
            rz8Var2.n0 = 3;
            Object objX02 = rr5.x0(px1Var2, jm7Var, rz8Var2);
            return objX02 != jm1Var ? jm1Var : objX02;
        }
        j2 = rz8Var2.k0;
        f2aVarG = rz8Var2.i0;
        jz8Var = rz8Var2.h0;
        x32.R(obj);
        List list4 = (List) obj;
        px1 px1Var3 = w32.a;
        mw1 mw1Var2 = mw1.Z;
        sz8 sz8Var2 = new sz8(f2aVarG, jz8Var, ek1Var, (byte) 0);
        rz8Var2.h0 = null;
        rz8Var2.i0 = null;
        rz8Var2.j0 = list4;
        rz8Var2.k0 = j2;
        rz8Var2.n0 = 2;
        Object objX03 = rr5.x0(mw1Var2, sz8Var2, rz8Var2);
        if (objX03 != jm1Var) {
            list = list4;
            obj = objX03;
            long j32 = j2;
            List list32 = (List) obj;
            px1 px1Var22 = w32.a;
            jm7 jm7Var2 = new jm7((byte) 2, j32, null, list, list32);
            rz8Var2.h0 = null;
            rz8Var2.i0 = null;
            rz8Var2.j0 = null;
            rz8Var2.k0 = j32;
            rz8Var2.n0 = 3;
            Object objX022 = rr5.x0(px1Var22, jm7Var2, rz8Var2);
            if (objX022 != jm1Var) {
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:58|59|(2:63|(1:65)(4:66|43|67|(9:69|(1:71)|72|73|(5:78|(1:80)|(4:84|(1:90)(1:89)|91|(2:93|(2:95|(2:97|(4:99|106|107|(5:110|31|165|111|(2:127|(7:129|130|62|159|144|145|146)(3:157|131|(1:133)(4:134|135|136|(6:139|140|159|144|145|146))))(8:(1:121)(1:118)|122|(3:124|(1:126)|130)(0)|62|159|144|145|146))))(2:100|101))(1:(3:105|107|(0))))(3:106|107|(0)))(0)|149|150)(1:82)|81|(0)(0)|149|150)(7:76|73|(0)(0)|81|(0)(0)|149|150)))|61|62|159|144|145|146) */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x036a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02a8 A[Catch: all -> 0x026e, TryCatch #10 {all -> 0x026e, blocks: (B:135:0x0319, B:136:0x031b, B:142:0x034e, B:111:0x021b, B:114:0x0263, B:116:0x0267, B:122:0x0273, B:124:0x0279, B:127:0x02a8, B:129:0x02c3, B:131:0x02e0), top: B:165:0x021b }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0132 A[Catch: all -> 0x018b, TryCatch #7 {all -> 0x018b, blocks: (B:72:0x0180, B:78:0x0193, B:84:0x01ae, B:86:0x01b3, B:89:0x01c1, B:91:0x01cd, B:100:0x01e3, B:101:0x01e8, B:107:0x01f4, B:67:0x015e, B:69:0x0165, B:59:0x0126, B:63:0x0132, B:55:0x0104), top: B:161:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0165 A[Catch: all -> 0x018b, TryCatch #7 {all -> 0x018b, blocks: (B:72:0x0180, B:78:0x0193, B:84:0x01ae, B:86:0x01b3, B:89:0x01c1, B:91:0x01cd, B:100:0x01e3, B:101:0x01e8, B:107:0x01f4, B:67:0x015e, B:69:0x0165, B:59:0x0126, B:63:0x0132, B:55:0x0104), top: B:161:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0193 A[Catch: all -> 0x018b, TryCatch #7 {all -> 0x018b, blocks: (B:72:0x0180, B:78:0x0193, B:84:0x01ae, B:86:0x01b3, B:89:0x01c1, B:91:0x01cd, B:100:0x01e3, B:101:0x01e8, B:107:0x01f4, B:67:0x015e, B:69:0x0165, B:59:0x0126, B:63:0x0132, B:55:0x0104), top: B:161:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ae A[Catch: all -> 0x018b, TryCatch #7 {all -> 0x018b, blocks: (B:72:0x0180, B:78:0x0193, B:84:0x01ae, B:86:0x01b3, B:89:0x01c1, B:91:0x01cd, B:100:0x01e3, B:101:0x01e8, B:107:0x01f4, B:67:0x015e, B:69:0x0165, B:59:0x0126, B:63:0x0132, B:55:0x0104), top: B:161:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r13v23, types: [mr5] */
    /* JADX WARN: Type inference failed for: r1v2, types: [mr5] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r8v15, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, cl9 cl9Var, boolean z, fk1 fk1Var) throws Throwable {
        tz8 tz8Var;
        Object obj;
        ?? r1;
        bq bqVar2;
        cl9 cl9Var2;
        mr5 mr5Var;
        boolean z2;
        mr5 mr5Var2;
        Context context;
        Object objE;
        bq bqVar3;
        cl9 cl9Var3;
        boolean z3;
        long jCurrentTimeMillis;
        cl9 cl9Var4;
        boolean z4;
        bq bqVar4;
        Context context2;
        y29 y29Var;
        int iIntValue;
        mr5 mr5Var3;
        y29 y29Var2;
        boolean z5;
        long j;
        cl9 cl9Var5;
        Long l;
        Object objA;
        bq bqVar5;
        mr5 mr5Var4;
        Context context3;
        int i;
        boolean z6;
        int i2;
        boolean z7;
        String str;
        long j2;
        Context context4;
        String str2;
        boolean z8;
        va8 e;
        mw1 mw1Var;
        uz8 uz8Var;
        mr5 mr5Var5;
        String str3 = "taste upload failed: ";
        if (fk1Var instanceof tz8) {
            tz8Var = (tz8) fk1Var;
            int i3 = tz8Var.s0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tz8Var.s0 = i3 - Integer.MIN_VALUE;
            } else {
                tz8Var = new tz8(this, fk1Var);
            }
        }
        tz8 tz8Var2 = tz8Var;
        Object objX0 = tz8Var2.q0;
        int i4 = tz8Var2.s0;
        jm1 jm1Var = jm1.X;
        try {
        } catch (Throwable th) {
            th = th;
        }
        switch (i4) {
            case 0:
                x32.R(objX0);
                bqVar2 = bqVar;
                tz8Var2.h0 = bqVar2;
                cl9Var2 = cl9Var;
                tz8Var2.i0 = cl9Var2;
                mr5Var = b;
                tz8Var2.j0 = mr5Var;
                z2 = z;
                tz8Var2.n0 = z2;
                tz8Var2.s0 = 1;
                if (mr5Var.d(tz8Var2) != jm1Var) {
                    try {
                        context = bqVar2.a;
                        u6 u6Var = u6.a;
                        tz8Var2.h0 = bqVar2;
                        tz8Var2.i0 = cl9Var2;
                        tz8Var2.j0 = mr5Var;
                        tz8Var2.k0 = context;
                        tz8Var2.n0 = z2;
                        tz8Var2.s0 = 2;
                        objE = u6Var.e(context, tz8Var2);
                    } catch (Throwable th2) {
                        th = th2;
                        mr5Var2 = mr5Var;
                        obj = null;
                        r1 = mr5Var2;
                        r1.j(obj);
                        throw th;
                    }
                    if (objE == jm1Var) {
                        bqVar3 = bqVar2;
                        objX0 = objE;
                        boolean z9 = z2;
                        cl9Var3 = cl9Var2;
                        z3 = z9;
                        if (((Boolean) objX0).booleanValue()) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                            px1 px1Var = w32.a;
                            mw1 mw1Var2 = mw1.Z;
                            v7 v7Var = new v7(context, null, (byte) 14);
                            tz8Var2.h0 = bqVar3;
                            tz8Var2.i0 = cl9Var3;
                            tz8Var2.j0 = mr5Var;
                            tz8Var2.k0 = context;
                            tz8Var2.n0 = z3;
                            tz8Var2.o0 = jCurrentTimeMillis;
                            tz8Var2.s0 = 3;
                            objX0 = rr5.x0(mw1Var2, v7Var, tz8Var2);
                            if (objX0 != jm1Var) {
                                cl9Var4 = cl9Var3;
                                z4 = z3;
                                bqVar4 = bqVar3;
                                context2 = context;
                                y29Var = (y29) objX0;
                                if (cl9Var4 == cl9.Y) {
                                    iIntValue = 1;
                                    Context context5 = context2;
                                    y29Var2 = y29Var;
                                    z5 = z4;
                                    j = jCurrentTimeMillis;
                                    if (y29Var2 != null) {
                                    }
                                    l = null;
                                    if (z5) {
                                    }
                                    r1.j(obj);
                                    throw th;
                                }
                                n29 n29Var = n29.a;
                                tz8Var2.h0 = bqVar4;
                                tz8Var2.i0 = cl9Var4;
                                tz8Var2.j0 = mr5Var;
                                tz8Var2.k0 = context2;
                                tz8Var2.l0 = y29Var;
                                tz8Var2.n0 = z4;
                                tz8Var2.o0 = jCurrentTimeMillis;
                                tz8Var2.s0 = 4;
                                objX0 = n29Var.f(context2, tz8Var2);
                                if (objX0 == jm1Var) {
                                }
                                iIntValue = ((Number) objX0).intValue();
                                Context context52 = context2;
                                y29Var2 = y29Var;
                                z5 = z4;
                                j = jCurrentTimeMillis;
                                if (y29Var2 != null) {
                                    cl9Var5 = cl9Var4;
                                    l = new Long(y29Var2.a);
                                    if (l.longValue() > 0) {
                                    }
                                    if (z5) {
                                        cl9Var5.getClass();
                                        long jLongValue = (l == null || l.longValue() > j + 3600000) ? Long.MAX_VALUE : j - l.longValue();
                                        int iOrdinal = cl9Var5.ordinal();
                                        if (iOrdinal != 0) {
                                            long j3 = jLongValue;
                                            if (iOrdinal != 1) {
                                                if (iOrdinal != 2) {
                                                    throw new id1();
                                                }
                                                if (j3 > 21600000) {
                                                    vz8 vz8Var = a;
                                                    tz8Var2.h0 = bqVar4;
                                                    tz8Var2.i0 = null;
                                                    tz8Var2.j0 = mr5Var;
                                                    tz8Var2.k0 = context52;
                                                    tz8Var2.l0 = y29Var2;
                                                    tz8Var2.n0 = z5;
                                                    tz8Var2.o0 = j;
                                                    tz8Var2.p0 = iIntValue;
                                                    tz8Var2.s0 = 5;
                                                    objA = vz8Var.a(bqVar4, j, tz8Var2);
                                                    if (objA != jm1Var) {
                                                        mr5 mr5Var6 = mr5Var;
                                                        bqVar5 = bqVar4;
                                                        mr5Var4 = mr5Var6;
                                                        context3 = context52;
                                                        i = iIntValue;
                                                        objX0 = objA;
                                                        long j4 = j;
                                                        z6 = z5;
                                                        try {
                                                            nz8 nz8Var = (nz8) objX0;
                                                            nz8Var.getClass();
                                                            p34 p34Var = ez8.a;
                                                            nz8 nz8VarA = nz8.a(nz8Var, null, null, 29);
                                                            p34 p34Var2 = ez8.a;
                                                            mz8 mz8Var = nz8.Companion;
                                                            String strC = p34Var2.c(mz8Var.serializer(), nz8VarA);
                                                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                            Charset charset = cx0.a;
                                                            byte[] bytes = strC.getBytes(charset);
                                                            bytes.getClass();
                                                            byte[] bArrDigest = messageDigest.digest(bytes);
                                                            bArrDigest.getClass();
                                                            bq bqVar6 = bqVar5;
                                                            String strR0 = rt.R0(bArrDigest, "", new nk9((byte) 3), 30);
                                                            if (!z6) {
                                                                if (y29Var2 == null || (str2 = y29Var2.b) == null || str2.length() <= 0) {
                                                                    str2 = null;
                                                                }
                                                                if (strR0.equals(str2)) {
                                                                    px1 px1Var2 = w32.a;
                                                                    mw1 mw1Var3 = mw1.Z;
                                                                    uz8 uz8Var2 = new uz8(context3, j4, strR0, null, (byte) 0);
                                                                    tz8Var2.h0 = null;
                                                                    tz8Var2.i0 = null;
                                                                    tz8Var2.j0 = mr5Var4;
                                                                    tz8Var2.k0 = null;
                                                                    tz8Var2.l0 = null;
                                                                    tz8Var2.n0 = z6;
                                                                    tz8Var2.o0 = j4;
                                                                    tz8Var2.p0 = i;
                                                                    tz8Var2.s0 = 6;
                                                                    if (rr5.x0(mw1Var3, uz8Var2, tz8Var2) == jm1Var) {
                                                                    }
                                                                    mr5Var3 = mr5Var4;
                                                                }
                                                                z8 = false;
                                                                mr5Var2 = mr5Var3;
                                                                Boolean boolValueOf = Boolean.valueOf(z8);
                                                                mr5Var2.j(null);
                                                                return boolValueOf;
                                                            }
                                                            Context context6 = context3;
                                                            String strC2 = p34Var2.c(mz8Var.serializer(), nz8Var);
                                                            byte[] bytes2 = strC2.getBytes(charset);
                                                            bytes2.getClass();
                                                            if (bytes2.length > 131072) {
                                                                Log.w("AuvalysTemu", "taste snapshot too large (" + nz8Var.c.size() + " songs), not sent");
                                                                mr5Var3 = mr5Var4;
                                                                z8 = false;
                                                                mr5Var2 = mr5Var3;
                                                                Boolean boolValueOf2 = Boolean.valueOf(z8);
                                                                mr5Var2.j(null);
                                                                return boolValueOf2;
                                                            }
                                                            try {
                                                                ta8 ta8Var = ta8.a;
                                                                tz8Var2.h0 = null;
                                                                tz8Var2.i0 = null;
                                                                tz8Var2.j0 = mr5Var4;
                                                                tz8Var2.k0 = context6;
                                                                tz8Var2.l0 = null;
                                                                tz8Var2.m0 = strR0;
                                                                tz8Var2.n0 = z6;
                                                                tz8Var2.o0 = j4;
                                                                tz8Var2.p0 = i;
                                                                tz8Var2.s0 = 7;
                                                                objX0 = ta8.a(bqVar6, "PUT", "/v1/users/me/taste", strC2, null, tz8Var2, 48);
                                                            } catch (va8 e2) {
                                                                e = e2;
                                                                Log.w("AuvalysTemu", "taste upload failed: " + e.X);
                                                                mr5Var3 = mr5Var4;
                                                                z8 = false;
                                                                mr5Var2 = mr5Var3;
                                                                Boolean boolValueOf22 = Boolean.valueOf(z8);
                                                                mr5Var2.j(null);
                                                                return boolValueOf22;
                                                            }
                                                            if (objX0 != jm1Var) {
                                                                i2 = i;
                                                                z7 = z6;
                                                                str = strR0;
                                                                j2 = j4;
                                                                context4 = context6;
                                                                px1 px1Var3 = w32.a;
                                                                mw1Var = mw1.Z;
                                                                uz8Var = new uz8(context4, j2, str, null, (byte) 1);
                                                                tz8Var2.h0 = null;
                                                                tz8Var2.i0 = null;
                                                                tz8Var2.j0 = mr5Var4;
                                                                tz8Var2.k0 = null;
                                                                tz8Var2.l0 = null;
                                                                tz8Var2.m0 = null;
                                                                tz8Var2.n0 = z7;
                                                                tz8Var2.o0 = j2;
                                                                tz8Var2.p0 = i2;
                                                                tz8Var2.s0 = 8;
                                                                if (rr5.x0(mw1Var, uz8Var, tz8Var2) != jm1Var) {
                                                                    mr5Var5 = mr5Var4;
                                                                    z8 = true;
                                                                    mr5Var2 = mr5Var5;
                                                                    Boolean boolValueOf222 = Boolean.valueOf(z8);
                                                                    mr5Var2.j(null);
                                                                    return boolValueOf222;
                                                                }
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            mr5Var2 = mr5Var4;
                                                            obj = null;
                                                            r1 = mr5Var2;
                                                            r1.j(obj);
                                                            throw th;
                                                        }
                                                    }
                                                }
                                            } else if (iIntValue >= 1 && j3 > 72000000) {
                                                vz8 vz8Var2 = a;
                                                tz8Var2.h0 = bqVar4;
                                                tz8Var2.i0 = null;
                                                tz8Var2.j0 = mr5Var;
                                                tz8Var2.k0 = context52;
                                                tz8Var2.l0 = y29Var2;
                                                tz8Var2.n0 = z5;
                                                tz8Var2.o0 = j;
                                                tz8Var2.p0 = iIntValue;
                                                tz8Var2.s0 = 5;
                                                objA = vz8Var2.a(bqVar4, j, tz8Var2);
                                                if (objA != jm1Var) {
                                                }
                                            }
                                        } else {
                                            vz8 vz8Var22 = a;
                                            tz8Var2.h0 = bqVar4;
                                            tz8Var2.i0 = null;
                                            tz8Var2.j0 = mr5Var;
                                            tz8Var2.k0 = context52;
                                            tz8Var2.l0 = y29Var2;
                                            tz8Var2.n0 = z5;
                                            tz8Var2.o0 = j;
                                            tz8Var2.p0 = iIntValue;
                                            tz8Var2.s0 = 5;
                                            objA = vz8Var22.a(bqVar4, j, tz8Var2);
                                            if (objA != jm1Var) {
                                            }
                                        }
                                    }
                                    r1.j(obj);
                                    throw th;
                                }
                                cl9Var5 = cl9Var4;
                                l = null;
                                if (z5) {
                                }
                                r1.j(obj);
                                throw th;
                            }
                        }
                        mr5Var3 = mr5Var;
                        z8 = false;
                        mr5Var2 = mr5Var3;
                        Boolean boolValueOf2222 = Boolean.valueOf(z8);
                        mr5Var2.j(null);
                        return boolValueOf2222;
                    }
                }
                return jm1Var;
            case 1:
                boolean z10 = tz8Var2.n0;
                mr5Var = tz8Var2.j0;
                cl9 cl9Var6 = tz8Var2.i0;
                bq bqVar7 = tz8Var2.h0;
                x32.R(objX0);
                z2 = z10;
                cl9Var2 = cl9Var6;
                bqVar2 = bqVar7;
                context = bqVar2.a;
                u6 u6Var2 = u6.a;
                tz8Var2.h0 = bqVar2;
                tz8Var2.i0 = cl9Var2;
                tz8Var2.j0 = mr5Var;
                tz8Var2.k0 = context;
                tz8Var2.n0 = z2;
                tz8Var2.s0 = 2;
                objE = u6Var2.e(context, tz8Var2);
                if (objE == jm1Var) {
                }
                break;
            case 2:
                z3 = tz8Var2.n0;
                Context context7 = tz8Var2.k0;
                mr5 mr5Var7 = tz8Var2.j0;
                cl9 cl9Var7 = tz8Var2.i0;
                bqVar3 = tz8Var2.h0;
                try {
                    x32.R(objX0);
                    context = context7;
                    mr5Var = mr5Var7;
                    cl9Var3 = cl9Var7;
                    if (((Boolean) objX0).booleanValue()) {
                    }
                    mr5Var3 = mr5Var;
                    z8 = false;
                    mr5Var2 = mr5Var3;
                    Boolean boolValueOf22222 = Boolean.valueOf(z8);
                    mr5Var2.j(null);
                    return boolValueOf22222;
                } catch (Throwable th4) {
                    th = th4;
                    mr5Var2 = mr5Var7;
                    obj = null;
                    r1 = mr5Var2;
                    r1.j(obj);
                    throw th;
                }
            case 3:
                long j5 = tz8Var2.o0;
                z4 = tz8Var2.n0;
                context = tz8Var2.k0;
                mr5 mr5Var8 = tz8Var2.j0;
                cl9Var4 = tz8Var2.i0;
                bq bqVar8 = tz8Var2.h0;
                try {
                    x32.R(objX0);
                    bqVar4 = bqVar8;
                    jCurrentTimeMillis = j5;
                    mr5Var = mr5Var8;
                    context2 = context;
                    y29Var = (y29) objX0;
                    if (cl9Var4 == cl9.Y) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    mr5Var2 = mr5Var8;
                    obj = null;
                    r1 = mr5Var2;
                    r1.j(obj);
                    throw th;
                }
                break;
            case 4:
                long j6 = tz8Var2.o0;
                z4 = tz8Var2.n0;
                y29Var = tz8Var2.l0;
                context2 = tz8Var2.k0;
                mr5 mr5Var9 = tz8Var2.j0;
                cl9 cl9Var8 = tz8Var2.i0;
                bq bqVar9 = tz8Var2.h0;
                try {
                    x32.R(objX0);
                    mr5Var = mr5Var9;
                    cl9Var4 = cl9Var8;
                    bqVar4 = bqVar9;
                    jCurrentTimeMillis = j6;
                    iIntValue = ((Number) objX0).intValue();
                    Context context522 = context2;
                    y29Var2 = y29Var;
                    z5 = z4;
                    j = jCurrentTimeMillis;
                    if (y29Var2 != null) {
                    }
                    l = null;
                    if (z5) {
                    }
                } catch (Throwable th6) {
                    th = th6;
                    mr5Var2 = mr5Var9;
                    obj = null;
                    r1 = mr5Var2;
                    r1.j(obj);
                    throw th;
                }
                r1.j(obj);
                throw th;
            case 5:
                int i5 = tz8Var2.p0;
                j = tz8Var2.o0;
                z5 = tz8Var2.n0;
                y29Var2 = tz8Var2.l0;
                Context context8 = tz8Var2.k0;
                ?? r13 = tz8Var2.j0;
                bqVar5 = tz8Var2.h0;
                try {
                    x32.R(objX0);
                    i = i5;
                    mr5Var4 = r13;
                    context3 = context8;
                    long j42 = j;
                    z6 = z5;
                    nz8 nz8Var2 = (nz8) objX0;
                    nz8Var2.getClass();
                    p34 p34Var3 = ez8.a;
                    nz8 nz8VarA2 = nz8.a(nz8Var2, null, null, 29);
                    p34 p34Var22 = ez8.a;
                    mz8 mz8Var2 = nz8.Companion;
                    String strC3 = p34Var22.c(mz8Var2.serializer(), nz8VarA2);
                    MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                    Charset charset2 = cx0.a;
                    byte[] bytes3 = strC3.getBytes(charset2);
                    bytes3.getClass();
                    byte[] bArrDigest2 = messageDigest2.digest(bytes3);
                    bArrDigest2.getClass();
                    bq bqVar62 = bqVar5;
                    String strR02 = rt.R0(bArrDigest2, "", new nk9((byte) 3), 30);
                    if (!z6) {
                    }
                } catch (Throwable th7) {
                    th = th7;
                    str3 = r13;
                    obj = null;
                    r1 = str3;
                    r1.j(obj);
                    throw th;
                }
                r1.j(obj);
                throw th;
            case 6:
                mr5 mr5Var10 = tz8Var2.j0;
                x32.R(objX0);
                mr5Var3 = mr5Var10;
                z8 = false;
                mr5Var2 = mr5Var3;
                Boolean boolValueOf222222 = Boolean.valueOf(z8);
                mr5Var2.j(null);
                return boolValueOf222222;
            case 7:
                i2 = tz8Var2.p0;
                long j7 = tz8Var2.o0;
                z7 = tz8Var2.n0;
                String str4 = tz8Var2.m0;
                Context context9 = tz8Var2.k0;
                ?? r8 = tz8Var2.j0;
                try {
                    x32.R(objX0);
                    j2 = j7;
                    str = str4;
                    context4 = context9;
                    mr5Var4 = r8;
                    px1 px1Var32 = w32.a;
                    mw1Var = mw1.Z;
                    uz8Var = new uz8(context4, j2, str, null, (byte) 1);
                    tz8Var2.h0 = null;
                    tz8Var2.i0 = null;
                    tz8Var2.j0 = mr5Var4;
                    tz8Var2.k0 = null;
                    tz8Var2.l0 = null;
                    tz8Var2.m0 = null;
                    tz8Var2.n0 = z7;
                    tz8Var2.o0 = j2;
                    tz8Var2.p0 = i2;
                    tz8Var2.s0 = 8;
                    if (rr5.x0(mw1Var, uz8Var, tz8Var2) != jm1Var) {
                    }
                    return jm1Var;
                } catch (va8 e3) {
                    e = e3;
                    mr5Var4 = r8;
                    Log.w("AuvalysTemu", "taste upload failed: " + e.X);
                    mr5Var3 = mr5Var4;
                    z8 = false;
                    mr5Var2 = mr5Var3;
                    Boolean boolValueOf2222222 = Boolean.valueOf(z8);
                    mr5Var2.j(null);
                    return boolValueOf2222222;
                } catch (Throwable th8) {
                    th = th8;
                    str3 = r8;
                    obj = null;
                    r1 = str3;
                    r1.j(obj);
                    throw th;
                }
            case 8:
                mr5 mr5Var11 = tz8Var2.j0;
                x32.R(objX0);
                mr5Var5 = mr5Var11;
                z8 = true;
                mr5Var2 = mr5Var5;
                Boolean boolValueOf22222222 = Boolean.valueOf(z8);
                mr5Var2.j(null);
                return boolValueOf22222222;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
