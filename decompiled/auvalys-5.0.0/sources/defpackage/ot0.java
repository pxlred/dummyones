package defpackage;

import android.content.Context;
import com.auvalys.music.AuvalysApp;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ot0 implements qn2 {
    public static final ot0 a = new ot0();
    public static volatile ao b;
    public static final sj8 c;
    public static final y67 d;

    static {
        sj8 sj8VarK = k75.k(Boolean.FALSE);
        c = sj8VarK;
        d = s22.k(sj8VarK);
    }

    @Override // defpackage.qn2
    public final qi6 a() {
        return new nt0();
    }

    @Override // defpackage.qn2
    public final void b(AuvalysApp auvalysApp, bq bqVar) {
        Context applicationContext = auvalysApp.getApplicationContext();
        applicationContext.getClass();
        b = new ao(bqVar, applicationContext);
        ig8 ig8Var = k.e;
        if (ig8Var == null) {
            qi0.p("Spotify not started");
            return;
        }
        ig8Var.B.add(new gs0((byte) 1));
        i52.d = mj7.b;
        sj8 sj8Var = rt0.a;
        rt0.c = new t40(bqVar, (byte) 1);
    }

    @Override // defpackage.qn2
    public final String getId() {
        return "canvas";
    }
}
