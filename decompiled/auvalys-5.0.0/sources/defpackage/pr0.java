package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class pr0 implements vi1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pr0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.vi1
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((Surface) obj3).release();
                ((SurfaceTexture) obj2).release();
                break;
            case 1:
                yx1 yx1Var = (yx1) obj3;
                it8 it8Var = (it8) obj2;
                it8Var.close();
                Surface surface = (Surface) yx1Var.l0.remove(it8Var);
                if (surface != null) {
                    x06 x06Var = yx1Var.X;
                    v23.d(x06Var.a, true);
                    v23.c(x06Var.c);
                    x06Var.j(surface, true);
                    break;
                }
                break;
            default:
                pa2 pa2Var = (pa2) obj3;
                it8 it8Var2 = (it8) obj2;
                it8Var2.close();
                Surface surface2 = (Surface) pa2Var.k0.remove(it8Var2);
                if (surface2 != null) {
                    na2 na2Var = pa2Var.X;
                    v23.d(na2Var.a, true);
                    v23.c(na2Var.c);
                    na2Var.j(surface2, true);
                    break;
                }
                break;
        }
    }
}
