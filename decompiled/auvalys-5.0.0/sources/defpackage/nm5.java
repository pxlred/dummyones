package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nm5 implements mm5 {
    public final Context X;
    public ck1 Y;
    public final a86 Z = new a86(1.0f);
    public yi8 h0;

    public nm5(Context context) {
        this.X = context;
    }

    @Override // defpackage.zl1
    public final Object E(v13 v13Var, Object obj) {
        return v13Var.l(obj, this);
    }

    @Override // defpackage.zl1
    public final zl1 K(yl1 yl1Var) {
        return bi1.C(this, yl1Var);
    }

    @Override // defpackage.mm5
    public final float N() {
        byte b;
        ek1 ek1Var;
        qj8 qj8Var;
        if (this.h0 == null) {
            Context context = this.X;
            tq5 tq5Var = u0a.a;
            synchronized (tq5Var) {
                try {
                    Object objG = tq5Var.g(context);
                    b = 8;
                    ek1Var = null;
                    if (objG == null) {
                        ContentResolver contentResolver = context.getContentResolver();
                        Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                        hg0 hg0VarC = rr5.c(-1, null, null, 6);
                        m6 m6Var = new m6(new pv(contentResolver, uriFor, new ix8(hg0VarC, f72.z(Looper.getMainLooper()), (byte) 1), hg0VarC, context, (ek1) null), (byte) 8);
                        tr8 tr8VarA = ur8.a();
                        px1 px1Var = w32.a;
                        objG = s22.p0(m6Var, new ck1(bi1.I(tr8VarA, q55.a)), new kj8(0L, Long.MAX_VALUE), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                        tq5Var.m(context, objG);
                    }
                    qj8Var = (qj8) objG;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.Z.i(((Number) qj8Var.getValue()).floatValue());
            ck1 ck1Var = this.Y;
            if (ck1Var == null) {
                qi0.p("MotionDurationScale scale factor requested before recomposer loop start");
                return 0.0f;
            }
            this.h0 = rr5.Y(ck1Var, null, null, new vs4(qj8Var, this, ek1Var, b), 3);
        }
        return this.Z.h();
    }

    @Override // defpackage.zl1
    public final zl1 f0(zl1 zl1Var) {
        return bi1.I(this, zl1Var);
    }

    @Override // defpackage.zl1
    public final xl1 k0(yl1 yl1Var) {
        return bi1.r(this, yl1Var);
    }
}
