package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bs0 implements Runnable {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ cs0 Y;
    public final /* synthetic */ Executor Z;
    public final /* synthetic */ long h0;
    public final /* synthetic */ int i0;
    public final /* synthetic */ Context j0;
    public final /* synthetic */ qj0 k0;

    public /* synthetic */ bs0(cs0 cs0Var, Context context, Executor executor, int i, qj0 qj0Var, long j) {
        this.Y = cs0Var;
        this.j0 = context;
        this.Z = executor;
        this.i0 = i;
        this.k0 = qj0Var;
        this.h0 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e3 A[Catch: all -> 0x0245, TryCatch #4 {all -> 0x0245, blocks: (B:7:0x0035, B:9:0x003d, B:11:0x0062, B:13:0x0090, B:15:0x00bd, B:22:0x00ce, B:23:0x00f7, B:25:0x00fd, B:26:0x010d, B:28:0x0140, B:29:0x0143, B:30:0x0145, B:34:0x014a, B:51:0x0185, B:55:0x019c, B:57:0x01d5, B:82:0x023a, B:58:0x01d9, B:59:0x01e3, B:60:0x01e6, B:64:0x01eb, B:66:0x01ef, B:67:0x01f1, B:70:0x01f5, B:74:0x01fc, B:75:0x01fd, B:77:0x0201, B:78:0x022a, B:80:0x022e, B:81:0x0232, B:87:0x0244, B:44:0x015a, B:45:0x015b, B:46:0x0168, B:47:0x0169, B:48:0x0176, B:49:0x0177, B:50:0x0184, B:62:0x01e8, B:63:0x01ea, B:68:0x01f2, B:69:0x01f4), top: B:93:0x0035, inners: #2, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        oh7 oh7VarB;
        ho0 ho0VarV;
        switch (this.X) {
            case 0:
                cs0 cs0Var = this.Y;
                Context context = this.j0;
                Executor executor = this.Z;
                int i = this.i0;
                qj0 qj0Var = this.k0;
                long j = this.h0;
                Trace.beginSection(or8.o("CX:initAndRetryRecursively"));
                try {
                    try {
                        ho0VarV = cs0Var.c.v();
                        try {
                        } catch (RuntimeException e) {
                            e = e;
                            iq0 iq0Var = new iq0(j, e);
                            oh7VarB = cs0Var.l.b(iq0Var);
                            cs0.b(iq0Var);
                            if (oh7VarB.b || i >= Integer.MAX_VALUE) {
                                synchronized (cs0Var.b) {
                                    cs0Var.p = 3;
                                }
                                if (oh7VarB.c) {
                                    synchronized (cs0Var.b) {
                                        cs0Var.p = 4;
                                    }
                                    qj0Var.a(null);
                                    return;
                                }
                                if (e instanceof yr0) {
                                    String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((yr0) e).X;
                                    o32.E("CameraX", str, e);
                                    qj0Var.c(new zp3(new nr0(str)));
                                } else if (e instanceof zp3) {
                                    qj0Var.c(e);
                                } else {
                                    qj0Var.c(new zp3(e));
                                }
                            } else {
                                o32.f0("CameraX", "Retry init. Start time " + j + " current time " + SystemClock.elapsedRealtime(), e);
                                Handler handler = cs0Var.e;
                                bs0 bs0Var = new bs0(cs0Var, executor, j, i, context, qj0Var);
                                long j2 = (long) oh7VarB.a;
                                if (Build.VERSION.SDK_INT >= 28) {
                                    tj1.n(handler, bs0Var, j2);
                                } else {
                                    Message messageObtain = Message.obtain(handler, bs0Var);
                                    messageObtain.obj = "retry_token";
                                    handler.sendMessageDelayed(messageObtain, j2);
                                }
                            }
                            cs0Var.n.f();
                            return;
                        } catch (yr0 e2) {
                            e = e2;
                            iq0 iq0Var2 = new iq0(j, e);
                            oh7VarB = cs0Var.l.b(iq0Var2);
                            cs0.b(iq0Var2);
                            if (oh7VarB.b) {
                                synchronized (cs0Var.b) {
                                }
                            }
                            return;
                        } catch (zp3 e3) {
                            e = e3;
                            iq0 iq0Var22 = new iq0(j, e);
                            oh7VarB = cs0Var.l.b(iq0Var22);
                            cs0.b(iq0Var22);
                            if (oh7VarB.b) {
                            }
                            return;
                        }
                    } finally {
                        Trace.endSection();
                    }
                } catch (RuntimeException e4) {
                    e = e4;
                    iq0 iq0Var222 = new iq0(j, e);
                    oh7VarB = cs0Var.l.b(iq0Var222);
                    cs0.b(iq0Var222);
                    if (oh7VarB.b) {
                    }
                    return;
                } catch (yr0 e5) {
                    e = e5;
                    iq0 iq0Var2222 = new iq0(j, e);
                    oh7VarB = cs0Var.l.b(iq0Var2222);
                    cs0.b(iq0Var2222);
                    if (oh7VarB.b) {
                    }
                    return;
                } catch (zp3 e6) {
                    e = e6;
                    iq0 iq0Var22222 = new iq0(j, e);
                    oh7VarB = cs0Var.l.b(iq0Var22222);
                    cs0.b(iq0Var22222);
                    if (oh7VarB.b) {
                    }
                    return;
                }
                if (ho0VarV == null) {
                    throw new zp3(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                }
                g30 g30Var = new g30(cs0Var.d, cs0Var.e);
                oq0 oq0VarM = cs0Var.c.m();
                context.getClass();
                as0 as0Var = new as0(context, oq0VarM);
                long jW = cs0Var.c.w();
                if (cs0Var.c.y() == null) {
                    throw new zp3(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                xr0 xr0Var = new xr0(context, cs0Var.c.z());
                cs0Var.i = xr0Var;
                ya4 ya4Var = new ya4();
                ya4Var.X = xr0Var;
                ya4Var.Y = null;
                cs0Var.j = ya4Var;
                cs0Var.g = ho0VarV.a(context, g30Var, oq0VarM, jW, cs0Var.c, ya4Var);
                if (cs0Var.c.x() == null) {
                    throw new zp3(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                }
                kr0 kr0Var = new kr0(context, (ir1) ((sw8) cs0Var.g.c).getValue(), cs0Var.g.d(), (String) cs0Var.c.X.a(es0.r0, null));
                cs0Var.h = kr0Var;
                cs0Var.j.Y = kr0Var;
                if (executor instanceof eo0) {
                    ((eo0) executor).d(cs0Var.g);
                }
                cs0Var.a.d(cs0Var.g);
                wn0 wn0Var = (wn0) cs0Var.g.g;
                wn0Var.b(cs0Var.a);
                cs0Var.k = new aj0(cs0Var.a, wn0Var, cs0Var.i, cs0Var.j);
                Iterator it = cs0Var.a.c().iterator();
                while (it.hasNext()) {
                    ((ep0) it.next()).r().q(cs0Var.k);
                }
                cs0Var.n.g(as0Var, cs0Var.g, cs0Var.a);
                hq0 hq0Var = cs0Var.n;
                kr0 kr0Var2 = cs0Var.h;
                hq0Var.getClass();
                kr0Var2.getClass();
                hq0Var.m.add(kr0Var2);
                hq0 hq0Var2 = cs0Var.n;
                wn0 wn0Var2 = (wn0) cs0Var.g.g;
                hq0Var2.getClass();
                wn0Var2.getClass();
                hq0Var2.m.add(wn0Var2);
                as0Var.u(cs0Var.a);
                if (i > 1) {
                    cs0.b(null);
                }
                synchronized (cs0Var.b) {
                    cs0Var.p = 4;
                }
                qj0Var.a(null);
                return;
            default:
                cs0 cs0Var2 = this.Y;
                Executor executor2 = this.Z;
                executor2.execute(new bs0(cs0Var2, this.j0, executor2, this.i0 + 1, this.k0, this.h0));
                return;
        }
    }

    public /* synthetic */ bs0(cs0 cs0Var, Executor executor, long j, int i, Context context, qj0 qj0Var) {
        this.Y = cs0Var;
        this.Z = executor;
        this.h0 = j;
        this.i0 = i;
        this.j0 = context;
        this.k0 = qj0Var;
    }
}
