package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dq0 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ hq0 Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ int h0;

    public /* synthetic */ dq0(hq0 hq0Var, List list, int i, byte b) {
        this.X = b;
        this.Y = hq0Var;
        this.Z = list;
        this.h0 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.X) {
            case 0:
                hq0 hq0Var = this.Y;
                hq0Var.a.execute(new dq0(hq0Var, this.Z, this.h0, b));
                break;
            default:
                hq0 hq0Var2 = this.Y;
                List list = this.Z;
                int i = this.h0;
                if (hq0Var2.l.get() && hq0Var2.k.equals(list)) {
                    o32.z("CameraPresencePrvdr", "Triggering refresh. Attempts left: " + i);
                    hb2 hb2Var = hq0Var2.h;
                    if (hb2Var != null) {
                        hb2Var.c();
                    }
                    hq0Var2.d(i - 1, list);
                    break;
                }
                break;
        }
    }
}
