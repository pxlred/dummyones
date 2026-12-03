package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import java.io.File;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class v10 {
    public static final e86 a = n62.N(p10.a);
    public static eq b;
    public static yi8 c;

    public static void a() {
        t10 t10VarC = c();
        if (tt3.o0(t10VarC, q10.a) || (t10VarC instanceof s10)) {
            yi8 yi8Var = c;
            if (yi8Var != null) {
                yi8Var.j(null);
                return;
            }
            return;
        }
        boolean z = t10VarC instanceof r10;
        p10 p10Var = p10.a;
        if (z) {
            eq eqVar = b;
            if (eqVar != null) {
                eqVar.n();
            }
            b = null;
            e(p10Var);
            return;
        }
        if (t10VarC instanceof o10) {
            e(p10Var);
        } else {
            if (tt3.o0(t10VarC, p10Var) || tt3.o0(t10VarC, n10.a)) {
                return;
            }
            k91.d();
        }
    }

    public static void b(Context context, int i, File file, ij ijVar) {
        if (ijVar != null) {
            try {
                ijVar.a.close();
            } catch (Throwable unused) {
            }
        }
        if (file != null) {
            kp2.w0(file);
        }
        Handler handler = io5.a;
        io5.a(context, i, new Object[0], true);
        e(p10.a);
    }

    public static t10 c() {
        return (t10) a.getValue();
    }

    public static void d(Context context, bq bqVar, Uri uri) {
        context.getClass();
        bqVar.getClass();
        if (tt3.o0(c(), p10.a)) {
            e(q10.a);
            ck1 ck1Var = bqVar.b;
            px1 px1Var = w32.a;
            c = rr5.Y(ck1Var, mw1.Z, null, new u10(context, uri, null, (byte) 0), 2);
        }
    }

    public static void e(t10 t10Var) {
        a.setValue(t10Var);
    }
}
