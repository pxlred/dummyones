package defpackage;

import android.util.SparseBooleanArray;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bd5 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ bd5(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.X = b;
        this.Z = obj;
        this.Y = i;
        this.h0 = obj2;
        this.i0 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.X;
        Object obj = this.i0;
        Object obj2 = this.h0;
        int i = this.Y;
        Object obj3 = this.Z;
        switch (b) {
            case 0:
                ed5 ed5Var = (ed5) obj3;
                jc5 jc5Var = (jc5) obj2;
                cj4 cj4Var = (cj4) obj;
                if (i == ed5Var.n0) {
                    ed5Var.e(jc5Var, cj4Var, ed5Var.c(false));
                    break;
                }
                break;
            default:
                List list = (List) obj2;
                md5 md5Var = (md5) obj;
                tc5 tc5Var = ((se5) ((yy2) obj3).h0).g;
                if (i == -1) {
                    tc5Var.t.u0(list);
                } else {
                    tc5Var.t.Z(i, list);
                }
                new SparseBooleanArray().append(20, true);
                tc5Var.u(md5Var);
                break;
        }
    }
}
