package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kj3 implements ax {
    public final Context a;
    public final vc2 b;
    public final kc0 c;
    public final zw d;
    public final boolean e;
    public final ScheduledExecutorService f;
    public en7 g;
    public byte h;
    public volatile byte i;

    public kj3(Context context, vc2 vc2Var, zw zwVar, kc0 kc0Var, boolean z) {
        w02.L(vc2Var.d != -9223372036854775807L);
        w02.L(vc2Var.e != -2147483647);
        this.a = context;
        this.b = vc2Var;
        this.d = zwVar;
        this.c = kc0Var;
        this.e = z;
        this.f = Executors.newSingleThreadScheduledExecutor();
        this.h = (byte) 0;
    }

    @Override // defpackage.ax
    public final void a() {
        this.h = (byte) 0;
        this.f.shutdownNow();
    }

    public final void b(final Bitmap bitmap, final jx2 jx2Var) {
        try {
            en7 en7Var = this.g;
            final byte b = 0;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (en7Var == null) {
                this.g = this.d.d(jx2Var);
                this.f.schedule(new Runnable(this) { // from class: jj3
                    public final /* synthetic */ kj3 Y;

                    {
                        this.Y = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        jx2 jx2Var2 = jx2Var;
                        Bitmap bitmap2 = bitmap;
                        kj3 kj3Var = this.Y;
                        switch (b2) {
                            case 0:
                                kj3Var.b(bitmap2, jx2Var2);
                                break;
                            default:
                                kj3Var.b(bitmap2, jx2Var2);
                                break;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            int iD = en7Var.d(bitmap, new mi1(this.b.d, r6.e, 0));
            final byte b2 = 1;
            if (iD == 1) {
                this.i = (byte) 100;
                this.g.e();
            } else if (iD == 2) {
                this.f.schedule(new Runnable(this) { // from class: jj3
                    public final /* synthetic */ kj3 Y;

                    {
                        this.Y = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        jx2 jx2Var2 = jx2Var;
                        Bitmap bitmap2 = bitmap;
                        kj3 kj3Var = this.Y;
                        switch (b22) {
                            case 0:
                                kj3Var.b(bitmap2, jx2Var2);
                                break;
                            default:
                                kj3Var.b(bitmap2, jx2Var2);
                                break;
                        }
                    }
                }, 10L, timeUnit);
            } else {
                if (iD != 3) {
                    throw new IllegalStateException();
                }
                this.i = (byte) 100;
            }
        } catch (gm2 e) {
            this.d.b(e);
        } catch (RuntimeException e2) {
            this.d.b(gm2.a(e2, 1000));
        }
    }

    @Override // defpackage.ax
    public final im3 e() {
        return od7.k0;
    }

    @Override // defpackage.ax
    public final int f(bz bzVar) {
        if (this.h == 2) {
            bzVar.a = this.i;
        }
        return this.h;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void start() {
        tk4 tk4VarV;
        this.h = (byte) 2;
        vc2 vc2Var = this.b;
        long j = vc2Var.d;
        zw zwVar = this.d;
        zwVar.g(j);
        zwVar.c(1);
        fc5 fc5Var = vc2Var.a;
        String strE = jl8.e(this.a, fc5Var);
        if (strE != null) {
            kc0 kc0Var = this.c;
            if (kc0Var.z(strE)) {
                bc5 bc5Var = fc5Var.b;
                bc5Var.getClass();
                tk4VarV = kc0Var.v(bc5Var.a);
            } else {
                m86 m86VarB = m86.b("Attempted to load a Bitmap from unsupported MIME type: " + strE);
                ql3 ql3Var = new ql3();
                ql3Var.l(m86VarB);
                tk4VarV = ql3Var;
            }
        }
        tk4VarV.a(new m23(tk4VarV, new or1(this, (byte) 20), (byte) 0), this.f);
    }
}
