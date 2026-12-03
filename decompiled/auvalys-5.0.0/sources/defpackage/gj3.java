package defpackage;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gj3 implements px2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ gj3(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.px2
    public final void d(qx2 qx2Var) {
        yx8 yx8Var;
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                ij3 ij3Var = (ij3) ((WeakReference) ((hj3) obj).i0).get();
                if (ij3Var != null) {
                    ij3Var.z0.execute(new zm2((Object) ij3Var, (byte) 3));
                    return;
                }
                return;
            default:
                r77 r77Var = (r77) obj;
                synchronized (r77Var.Z) {
                    try {
                        int i = r77Var.X - 1;
                        r77Var.X = i;
                        if (r77Var.Y && i == 0) {
                            r77Var.close();
                        }
                        yx8Var = (yx8) r77Var.j0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (yx8Var != null) {
                    yx8Var.d(qx2Var);
                    return;
                }
                return;
        }
    }
}
