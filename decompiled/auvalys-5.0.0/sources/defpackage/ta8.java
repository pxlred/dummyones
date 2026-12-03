package defpackage;

import android.content.Context;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ta8 {
    public static final ta8 a = new ta8();
    public static final ig5 b;
    public static volatile long c;
    public static volatile sy5 d;
    public static final f28 e;
    public static final f28 f;

    static {
        Pattern pattern = ig5.c;
        b = k02.v("application/json");
        f28 f28VarT = eh9.t(1, 1, xf0.Y);
        e = f28VarT;
        f = f28VarT;
    }

    public static Object a(bq bqVar, String str, String str2, String str3, String str4, fk1 fk1Var, int i) {
        String str5 = (i & 8) != 0 ? null : str3;
        boolean z = (i & 16) != 0;
        return a.b(bqVar, z, new qa8(bqVar, str, str2, str5, z, (i & 32) != 0 ? null : str4, null), fk1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
    
        if (r9.d(r6, r0) == r4) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bq bqVar, boolean z, h13 h13Var, fk1 fk1Var) throws va8 {
        ra8 ra8Var;
        va8 va8Var;
        if (fk1Var instanceof ra8) {
            ra8Var = (ra8) fk1Var;
            int i = ra8Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ra8Var.m0 = i - Integer.MIN_VALUE;
            } else {
                ra8Var = new ra8(this, fk1Var);
            }
        }
        Object objB = ra8Var.k0;
        int i2 = ra8Var.m0;
        Object obj = jm1.X;
        try {
        } catch (va8 e2) {
            bq bqVar2 = bqVar;
            va8Var = e2;
            if (z && va8Var.X == gb8.h0 && va8Var.Y == 401) {
                fb8 fb8Var = fb8.a;
                Context context = bqVar2.a;
                ra8Var.h0 = null;
                ra8Var.i0 = va8Var;
                ra8Var.j0 = z;
                ra8Var.m0 = 2;
            }
        }
        if (i2 == 0) {
            x32.R(objB);
            ra8Var.h0 = bqVar;
            ra8Var.j0 = z;
            ra8Var.m0 = 1;
            objB = h13Var.b(ra8Var);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                va8Var = ra8Var.i0;
                x32.R(objB);
                if (va8Var.X != gb8.p0) {
                    throw va8Var;
                }
                e.i(dj9.a);
                throw va8Var;
            }
            z = ra8Var.j0;
            bqVar = ra8Var.h0;
            x32.R(objB);
        }
        return (pa8) objB;
    }

    public final sy5 c(bq bqVar) {
        sy5 sy5Var;
        sy5 sy5Var2 = d;
        if (sy5Var2 != null) {
            return sy5Var2;
        }
        synchronized (this) {
            sy5Var = d;
            if (sy5Var == null) {
                ry5 ry5VarA = bqVar.c.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                ry5VarA.c(15L, timeUnit);
                ry5VarA.d(15L, timeUnit);
                ry5VarA.e(15L, timeUnit);
                sy5Var = new sy5(ry5VarA);
                d = sy5Var;
            }
        }
        return sy5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ed, code lost:
    
        if (r2 == r4) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(bq bqVar, String str, String str2, hf7 hf7Var, boolean z, String str3, fk1 fk1Var) {
        sa8 sa8Var;
        String strF;
        bq bqVar2;
        boolean z2;
        hb8 hb8Var;
        hf7 hf7Var2;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        hf7 hf7Var3;
        bq bqVar3;
        String str12;
        if (fk1Var instanceof sa8) {
            sa8Var = (sa8) fk1Var;
            int i = sa8Var.r0;
            if ((i & Integer.MIN_VALUE) != 0) {
                sa8Var.r0 = i - Integer.MIN_VALUE;
            } else {
                sa8Var = new sa8(this, fk1Var);
            }
        }
        Object objX0 = sa8Var.p0;
        jm1 jm1Var = jm1.X;
        int i2 = sa8Var.r0;
        if (i2 == 0) {
            x32.R(objX0);
            hr7 hr7Var = hr7.a;
            strF = hr7Var.f();
            String strB = hr7Var.b();
            if (strF == null || strB == null) {
                throw new va8(gb8.t0, 0, 14);
            }
            if (z) {
                fb8 fb8Var = fb8.a;
                Context context = bqVar.a;
                sa8Var.h0 = bqVar;
                str9 = str;
                sa8Var.i0 = str9;
                sa8Var.j0 = str2;
                sa8Var.k0 = hf7Var;
                str10 = str3;
                sa8Var.l0 = str10;
                sa8Var.m0 = strF;
                sa8Var.n0 = strB;
                sa8Var.o0 = z;
                sa8Var.r0 = 1;
                Object objB = fb8Var.b(context, sa8Var);
                if (objB != jm1Var) {
                    str11 = str2;
                    hf7Var3 = hf7Var;
                    bqVar3 = bqVar;
                    z2 = z;
                    str12 = strB;
                    objX0 = objB;
                }
                return jm1Var;
            }
            bqVar2 = bqVar;
            z2 = z;
            hb8Var = null;
            hf7Var2 = hf7Var;
            str4 = str;
            str5 = str2;
            str6 = strB;
            str7 = strF;
            str8 = str3;
            if (System.currentTimeMillis() >= c) {
                throw new va8(gb8.r0, 429, 12);
            }
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            i45 i45Var = new i45(str7, str5, str6, str4, hf7Var2, hb8Var, str8, bqVar2, null, (byte) 1);
            sa8Var.h0 = null;
            sa8Var.i0 = null;
            sa8Var.j0 = null;
            sa8Var.k0 = null;
            sa8Var.l0 = null;
            sa8Var.m0 = null;
            sa8Var.n0 = null;
            sa8Var.o0 = z2;
            sa8Var.r0 = 2;
            objX0 = rr5.x0(mw1Var, i45Var, sa8Var);
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    x32.R(objX0);
                    return (pa8) objX0;
                }
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = sa8Var.o0;
            str12 = sa8Var.n0;
            strF = sa8Var.m0;
            String str13 = sa8Var.l0;
            hf7Var3 = sa8Var.k0;
            str11 = sa8Var.j0;
            str9 = sa8Var.i0;
            bqVar3 = sa8Var.h0;
            x32.R(objX0);
            str10 = str13;
        }
        hb8 hb8Var2 = (hb8) objX0;
        if (hb8Var2 == null) {
            throw new va8(gb8.h0, 0, 14);
        }
        hb8Var = hb8Var2;
        hf7Var2 = hf7Var3;
        str4 = str9;
        bqVar2 = bqVar3;
        str6 = str12;
        str5 = str11;
        str8 = str10;
        str7 = strF;
        if (System.currentTimeMillis() >= c) {
        }
    }
}
