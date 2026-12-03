package defpackage;

import androidx.media3.session.MediaSessionService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ad5 implements Runnable {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ ad5(ed5 ed5Var, jc5 jc5Var, cj4 cj4Var, boolean z, qj0 qj0Var) {
        this.Z = ed5Var;
        this.h0 = jc5Var;
        this.i0 = cj4Var;
        this.Y = z;
        this.j0 = qj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        Object obj = this.j0;
        Object obj2 = this.i0;
        Object obj3 = this.h0;
        Object obj4 = this.Z;
        switch (b) {
            case 0:
                qj0 qj0Var = (qj0) obj;
                try {
                    ((ed5) obj4).e((jc5) obj3, (cj4) obj2, this.Y);
                    qj0Var.a(null);
                    return;
                } catch (IllegalStateException e) {
                    qj0Var.c(e);
                    return;
                }
            default:
                ye5 ye5Var = (ye5) obj4;
                jh3 jh3Var = (jh3) obj3;
                te5 te5Var = (te5) obj2;
                mh1 mh1Var = (mh1) obj;
                boolean z = this.Y;
                ye5Var.i.remove(jh3Var);
                try {
                    try {
                        MediaSessionService mediaSessionService = (MediaSessionService) ye5Var.g.get();
                        if (mediaSessionService != null) {
                            int i = mh1Var.a;
                            int i2 = mh1Var.b;
                            md5 md5Var = new md5(te5Var, i, i2, z, new mf5(jh3Var, i2), mh1Var.e);
                            jc5 jc5VarL = mediaSessionService.l(md5Var);
                            if (jc5VarL != null) {
                                mediaSessionService.a(jc5VarL);
                                jc5VarL.a.g.H0(jh3Var, md5Var);
                                return;
                            }
                        }
                    } catch (Exception e2) {
                        r55.q0("MSessionService", "Failed to add a session to session service", e2);
                    }
                    return;
                } finally {
                    k02.q(jh3Var);
                }
        }
    }

    public /* synthetic */ ad5(ye5 ye5Var, jh3 jh3Var, te5 te5Var, mh1 mh1Var, boolean z) {
        this.Z = ye5Var;
        this.h0 = jh3Var;
        this.i0 = te5Var;
        this.j0 = mh1Var;
        this.Y = z;
    }
}
