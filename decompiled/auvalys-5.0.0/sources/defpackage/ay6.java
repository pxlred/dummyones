package defpackage;

import android.content.Context;
import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ay6 {
    public static final ay6 a = new ay6();
    public static final or5 b = new or5();
    public static volatile long c;
    public static volatile boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v10, types: [mr5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bq bqVar, ek1 ek1Var, boolean z) {
        ux6 ux6Var;
        or5 or5Var;
        mr5 mr5Var;
        Throwable th;
        if (ek1Var instanceof ux6) {
            ux6Var = (ux6) ek1Var;
            int i = ux6Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ux6Var.m0 = i - Integer.MIN_VALUE;
            } else {
                ux6Var = new ux6(this, ek1Var);
            }
        }
        Object obj = ux6Var.k0;
        int i2 = ux6Var.m0;
        jm1 jm1Var = jm1.X;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("AuvalysProfile", "stats not sent: ".concat(e2.getClass().getSimpleName()));
        }
        try {
            if (i2 == 0) {
                x32.R(obj);
                or5Var = b;
                ux6Var.h0 = bqVar;
                ux6Var.i0 = or5Var;
                ux6Var.j0 = z;
                ux6Var.m0 = 1;
                if (or5Var.d(ux6Var) != jm1Var) {
                }
                return jm1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr5Var = ux6Var.i0;
                try {
                    x32.R(obj);
                    mr5Var.j(null);
                    return dj9.a;
                } catch (Throwable th2) {
                    th = th2;
                    mr5Var.j(null);
                    throw th;
                }
            }
            z = ux6Var.j0;
            ?? r7 = ux6Var.i0;
            bq bqVar2 = ux6Var.h0;
            x32.R(obj);
            or5Var = r7;
            bqVar = bqVar2;
            ay6 ay6Var = a;
            ux6Var.h0 = null;
            ux6Var.i0 = or5Var;
            ux6Var.j0 = z;
            ux6Var.m0 = 2;
            if (ay6Var.b(bqVar, z, ux6Var) != jm1Var) {
                mr5Var = or5Var;
                mr5Var.j(null);
                return dj9.a;
            }
            return jm1Var;
        } catch (Throwable th3) {
            mr5Var = or5Var;
            th = th3;
            mr5Var.j(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00df, code lost:
    
        if (r6 < 21600000) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, boolean z, fk1 fk1Var) throws NoSuchAlgorithmException {
        wx6 wx6Var;
        boolean z2;
        q7 q7Var;
        boolean zBooleanValue;
        gy6 gy6Var;
        boolean z3;
        long j;
        bq bqVar2;
        int i;
        String strR0;
        long j2;
        sw6 sw6Var;
        String strA;
        String str;
        boolean z4;
        q7 q7Var2;
        long j3;
        bq bqVar3;
        long j4;
        long jC;
        bq bqVar4 = bqVar;
        dj9 dj9Var = dj9.a;
        if (fk1Var instanceof wx6) {
            wx6Var = (wx6) fk1Var;
            int i2 = wx6Var.q0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wx6Var.q0 = i2 - Integer.MIN_VALUE;
            } else {
                wx6Var = new wx6(this, fk1Var);
            }
        }
        Object objC = wx6Var.o0;
        jm1 jm1Var = jm1.X;
        int i3 = wx6Var.q0;
        if (i3 == 0) {
            x32.R(objC);
            b8 b8Var = b8.a;
            Context context = bqVar4.a;
            wx6Var.h0 = bqVar4;
            z2 = z;
            wx6Var.k0 = z2;
            wx6Var.q0 = 1;
            objC = b8Var.c(context, wx6Var);
            if (objC != jm1Var) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    x32.R(objC);
                    return dj9Var;
                }
                if (i3 == 4) {
                    i = wx6Var.n0;
                    zBooleanValue = wx6Var.l0;
                    long j5 = wx6Var.m0;
                    boolean z5 = wx6Var.k0;
                    String str2 = wx6Var.j0;
                    q7 q7Var3 = wx6Var.i0;
                    bqVar3 = wx6Var.h0;
                    try {
                        x32.R(objC);
                        z4 = z5;
                        str = str2;
                        j3 = j5;
                        q7Var2 = q7Var3;
                        boolean z6 = zBooleanValue;
                        try {
                            b8 b8Var2 = b8.a;
                            Context context2 = bqVar3.a;
                            tx6 tx6Var = new tx6(q7Var2, j3, str, z6);
                            wx6Var.h0 = null;
                            wx6Var.i0 = null;
                            wx6Var.j0 = null;
                            wx6Var.k0 = z4;
                            wx6Var.m0 = j3;
                            wx6Var.l0 = z6;
                            wx6Var.n0 = i;
                            wx6Var.q0 = 5;
                            return b8Var2.g(context2, tx6Var, wx6Var) != jm1Var ? jm1Var : dj9Var;
                        } catch (va8 e) {
                            e = e;
                            j2 = j3;
                        }
                    } catch (va8 e2) {
                        e = e2;
                        j2 = j5;
                    }
                } else {
                    if (i3 != 5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j2 = wx6Var.m0;
                    try {
                        x32.R(objC);
                        return dj9Var;
                    } catch (va8 e3) {
                        e = e3;
                    }
                }
                int iOrdinal = e.X.ordinal();
                if (iOrdinal == 5 || iOrdinal == 11) {
                    j4 = 86400000;
                } else {
                    if (iOrdinal == 13) {
                        Long l = e.Z;
                        jC = j2 + (v62.C(l != null ? l.longValue() : 3600L, 60L, 86400L) * 1000);
                        c = jC;
                        return dj9Var;
                    }
                    j4 = 900000;
                }
                jC = j2 + j4;
                c = jC;
                return dj9Var;
            }
            i = wx6Var.n0;
            zBooleanValue = wx6Var.l0;
            j = wx6Var.m0;
            z3 = wx6Var.k0;
            q7Var = wx6Var.i0;
            bqVar2 = wx6Var.h0;
            x32.R(objC);
            gy6Var = (gy6) objC;
            dy6 dy6Var = dy6.a;
            gy6Var.getClass();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = dy6.a(dy6.c(gy6Var, zBooleanValue), zBooleanValue, null).getBytes(cx0.a);
            bytes.getClass();
            byte[] bArrDigest = messageDigest.digest(bytes);
            bArrDigest.getClass();
            strR0 = rt.R0(bArrDigest, "", new vq6((byte) 21), 30);
            if (i == 0 || !strR0.equals(q7Var.p)) {
                try {
                    sw6Var = sw6.a;
                    strA = dy6.a(dy6.c(gy6Var, zBooleanValue), zBooleanValue, Long.valueOf(j));
                    wx6Var.h0 = bqVar2;
                    wx6Var.i0 = q7Var;
                    wx6Var.j0 = strR0;
                    wx6Var.k0 = z3;
                    wx6Var.m0 = j;
                    wx6Var.l0 = zBooleanValue;
                    wx6Var.n0 = i;
                    wx6Var.q0 = 4;
                    if (sw6Var.d(bqVar2, strA, wx6Var) != jm1Var) {
                        str = strR0;
                        z4 = z3;
                        q7Var2 = q7Var;
                        j3 = j;
                        bqVar3 = bqVar2;
                        boolean z62 = zBooleanValue;
                        b8 b8Var22 = b8.a;
                        Context context22 = bqVar3.a;
                        tx6 tx6Var2 = new tx6(q7Var2, j3, str, z62);
                        wx6Var.h0 = null;
                        wx6Var.i0 = null;
                        wx6Var.j0 = null;
                        wx6Var.k0 = z4;
                        wx6Var.m0 = j3;
                        wx6Var.l0 = z62;
                        wx6Var.n0 = i;
                        wx6Var.q0 = 5;
                        if (b8Var22.g(context22, tx6Var2, wx6Var) != jm1Var) {
                        }
                    }
                } catch (va8 e4) {
                    e = e4;
                    j2 = j;
                }
            } else {
                b8 b8Var3 = b8.a;
                Context context3 = bqVar2.a;
                y5 y5Var = new y5(j, (byte) 17);
                wx6Var.h0 = null;
                wx6Var.i0 = null;
                wx6Var.j0 = null;
                wx6Var.k0 = z3;
                wx6Var.m0 = j;
                wx6Var.l0 = zBooleanValue;
                wx6Var.n0 = i;
                wx6Var.q0 = 3;
                if (b8Var3.g(context3, y5Var, wx6Var) == jm1Var) {
                }
            }
        }
        boolean z7 = wx6Var.k0;
        bq bqVar5 = wx6Var.h0;
        x32.R(objC);
        z2 = z7;
        bqVar4 = bqVar5;
        q7Var = (q7) objC;
        if (q7Var != null) {
            b8 b8Var4 = b8.a;
            if (b8.f()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis >= c) {
                    Boolean bool = (Boolean) bqVar4.e.T0(px6.a);
                    zBooleanValue = bool.booleanValue();
                    boolean zO0 = tt3.o0(q7Var.q, bool);
                    int i4 = !zO0 ? 1 : 0;
                    if (!z2 && zO0) {
                        long j6 = jCurrentTimeMillis - q7Var.o;
                        if (0 <= j6) {
                        }
                    }
                    if (!zBooleanValue) {
                        gy6Var = dy6.c;
                        z3 = z2;
                        j = jCurrentTimeMillis;
                        bqVar2 = bqVar4;
                        i = i4;
                        dy6 dy6Var2 = dy6.a;
                        gy6Var.getClass();
                        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                        byte[] bytes2 = dy6.a(dy6.c(gy6Var, zBooleanValue), zBooleanValue, null).getBytes(cx0.a);
                        bytes2.getClass();
                        byte[] bArrDigest2 = messageDigest2.digest(bytes2);
                        bArrDigest2.getClass();
                        strR0 = rt.R0(bArrDigest2, "", new vq6((byte) 21), 30);
                        if (i == 0) {
                        }
                        sw6Var = sw6.a;
                        strA = dy6.a(dy6.c(gy6Var, zBooleanValue), zBooleanValue, Long.valueOf(j));
                        wx6Var.h0 = bqVar2;
                        wx6Var.i0 = q7Var;
                        wx6Var.j0 = strR0;
                        wx6Var.k0 = z3;
                        wx6Var.m0 = j;
                        wx6Var.l0 = zBooleanValue;
                        wx6Var.n0 = i;
                        wx6Var.q0 = 4;
                        if (sw6Var.d(bqVar2, strA, wx6Var) != jm1Var) {
                        }
                    }
                    wx6Var.h0 = bqVar4;
                    wx6Var.i0 = q7Var;
                    wx6Var.k0 = z2;
                    wx6Var.m0 = jCurrentTimeMillis;
                    wx6Var.l0 = zBooleanValue;
                    wx6Var.n0 = i4;
                    wx6Var.q0 = 2;
                    px1 px1Var = w32.a;
                    objC = rr5.x0(mw1.Z, new vx6(bqVar4, jCurrentTimeMillis, null), wx6Var);
                    if (objC != jm1Var) {
                        z3 = z2;
                        j = jCurrentTimeMillis;
                        bqVar2 = bqVar4;
                        i = i4;
                        gy6Var = (gy6) objC;
                        dy6 dy6Var22 = dy6.a;
                        gy6Var.getClass();
                        MessageDigest messageDigest22 = MessageDigest.getInstance("SHA-256");
                        byte[] bytes22 = dy6.a(dy6.c(gy6Var, zBooleanValue), zBooleanValue, null).getBytes(cx0.a);
                        bytes22.getClass();
                        byte[] bArrDigest22 = messageDigest22.digest(bytes22);
                        bArrDigest22.getClass();
                        strR0 = rt.R0(bArrDigest22, "", new vq6((byte) 21), 30);
                        if (i == 0) {
                        }
                        sw6Var = sw6.a;
                        strA = dy6.a(dy6.c(gy6Var, zBooleanValue), zBooleanValue, Long.valueOf(j));
                        wx6Var.h0 = bqVar2;
                        wx6Var.i0 = q7Var;
                        wx6Var.j0 = strR0;
                        wx6Var.k0 = z3;
                        wx6Var.m0 = j;
                        wx6Var.l0 = zBooleanValue;
                        wx6Var.n0 = i;
                        wx6Var.q0 = 4;
                        if (sw6Var.d(bqVar2, strA, wx6Var) != jm1Var) {
                        }
                    }
                }
            }
        }
    }
}
