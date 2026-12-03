package defpackage;

import android.os.SystemClock;
import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zr9 implements yd9 {
    public final /* synthetic */ as9 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public zr9(as9 as9Var, int i, int i2, int i3) {
        this.a = as9Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override // defpackage.yd9
    public final void a(yf1 yf1Var, td9 td9Var, td9 td9Var2) {
        yf1Var.getClass();
        td9Var.getClass();
        Log.w("AuvalysVideo", "encoder fallback: asked " + td9Var + ", got " + td9Var2);
    }

    @Override // defpackage.yd9
    public final void b(yf1 yf1Var, lm2 lm2Var) {
        yf1Var.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        as9 as9Var = this.a;
        long j = jElapsedRealtime - as9Var.h;
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        gs9 gs9Var = as9Var.c;
        long j2 = gs9Var.c;
        fs9 fs9Var = gs9Var.e;
        int i4 = as9Var.j;
        long j3 = this.a.k / 1000000;
        long length = this.a.d.length();
        String str = lm2Var.f;
        String str2 = lm2Var.m;
        int i5 = lm2Var.k;
        int i6 = lm2Var.j;
        int i7 = lm2Var.l;
        int i8 = this.a.c.g / 1000;
        int i9 = lm2Var.h / 1000;
        StringBuilder sbU = u06.u("video ", i, "x", i2, " ");
        sbU.append(i3);
        sbU.append(" fps ");
        sbU.append(j2);
        sbU.append(" ms (");
        sbU.append(fs9Var);
        sbU.append(") made in ");
        sbU.append(j);
        sbU.append(" ms, ");
        sbU.append(i4);
        u06.B(sbU, " frames drawn in ", j3, " ms, ");
        sbU.append(length);
        sbU.append(" bytes, audio ");
        sbU.append(str);
        sbU.append(", video ");
        sbU.append(str2);
        sbU.append(" ");
        sbU.append(i5);
        wl1.s(i6, i7, "x", " ", sbU);
        wl1.s(i8, i9, " frames, asked ", " kbit/s, got ", sbU);
        sbU.append(" kbit/s");
        Log.i("AuvalysVideo", sbU.toString());
        as9 as9Var2 = this.a;
        as9Var2.g = null;
        try {
            as9Var2.c.d.a();
        } catch (Throwable unused) {
        }
        as9 as9Var3 = this.a;
        as9Var3.e.l(as9Var3.d, Long.valueOf(j));
    }

    @Override // defpackage.yd9
    public final void c(yf1 yf1Var, lm2 lm2Var, gm2 gm2Var) {
        yf1Var.getClass();
        Log.w("AuvalysVideo", "video failed", gm2Var);
        as9 as9Var = this.a;
        as9Var.g = null;
        try {
            as9Var.c.d.a();
        } catch (Throwable unused) {
        }
        as9Var.d.delete();
        as9Var.f.b(gm2Var);
    }
}
