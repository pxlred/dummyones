package defpackage;

import android.content.Context;
import com.auvalys.music.AuvalysApp;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class po1 implements qn2 {
    public static final po1 a = new po1();
    public static final ig5 b;

    static {
        Pattern pattern = ig5.c;
        b = k02.v("application/json");
    }

    public static void f(bq bqVar, Context context) {
        mo1 mo1VarH;
        File file;
        context.getClass();
        bqVar.getClass();
        try {
            File filesDir = context.getFilesDir();
            long jCurrentTimeMillis = System.currentTimeMillis();
            filesDir.getClass();
            try {
                file = new File(new File(filesDir, "crash"), "consent.txt");
            } catch (Exception unused) {
            }
            if (!file.isFile() || file.length() > 64) {
                mo1VarH = null;
            } else {
                zh0 zh0Var = mo1.X;
                String strA0 = kp2.A0(file, cx0.a);
                zh0Var.getClass();
                mo1VarH = zh0.h(strA0);
            }
            if (mo1VarH == null) {
                mo1VarH = mo1.Y;
            }
            int iOrdinal = mo1VarH.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    mj7.N0(filesDir, jCurrentTimeMillis);
                    return;
                } else {
                    if (iOrdinal != 2) {
                        throw new id1();
                    }
                    mj7.v0(filesDir);
                    return;
                }
            }
            oo1 oo1VarG = g(bqVar);
            if (oo1VarG == null) {
                mj7.N0(filesDir, jCurrentTimeMillis);
                return;
            }
            mj7.N0(filesDir, jCurrentTimeMillis);
            Iterator it = i81.m1(mj7.S0(filesDir, jCurrentTimeMillis), 5).iterator();
            while (it.hasNext()) {
                int iOrdinal2 = y76.T((File) it.next(), jCurrentTimeMillis, oo1VarG).ordinal();
                if (iOrdinal2 != 0 && iOrdinal2 == 2) {
                    return;
                }
            }
        } catch (Exception unused2) {
        }
    }

    public static oo1 g(bq bqVar) {
        String strC;
        hr7 hr7Var = hr7.a;
        String strF = hr7Var.f();
        if (strF != null) {
            String strC2 = hr7Var.c("server.crash");
            String strConcat = strC2 != null ? strF.concat(strC2) : null;
            if (strConcat != null && (strC = hr7Var.c("ua.plain")) != null) {
                ry5 ry5VarA = bqVar.c.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                ry5VarA.c(8L, timeUnit);
                ry5VarA.d(10L, timeUnit);
                ry5VarA.a(25L, timeUnit);
                ry5VarA.h = false;
                return new oo1(strConcat, strC, new sy5(ry5VarA), (byte) 0);
            }
        }
        return null;
    }

    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) {
        ck1 ck1Var = bqVar.b;
        px1 px1Var = w32.a;
        rr5.Y(ck1Var, mw1.Z, null, new kh1(auvalysApp, bqVar, null, (byte) 4), 2);
    }

    @Override // defpackage.qn2
    public final Map c() {
        return q65.i0(new g76("crash.admin", j.j), new g76("crash.detail", j.k));
    }

    @Override // defpackage.qn2
    public final String getId() {
        return "crash";
    }
}
