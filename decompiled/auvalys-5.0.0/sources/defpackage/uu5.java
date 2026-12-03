package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class uu5 implements go2 {
    public final sw8 a;
    public final sw8 b;
    public final ya4 c;
    public final sw8 d;

    public uu5(f13 f13Var) {
        ou5 ou5Var = new ou5((byte) 1);
        tu5 tu5Var = tu5.l0;
        ou5 ou5Var2 = new ou5((byte) 2);
        this.a = new sw8(f13Var);
        this.b = new sw8(ou5Var);
        ya4 ya4Var = new ya4();
        ya4Var.X = tu5Var;
        ya4Var.Y = n69.i0;
        this.c = ya4Var;
        this.d = new sw8(ou5Var2);
    }

    @Override // defpackage.go2
    public final ho2 a(Object obj, j26 j26Var, p77 p77Var) {
        el9 el9Var = (el9) obj;
        if (!tt3.o0(el9Var.c, "http") && !tt3.o0(el9Var.c, "https")) {
            return null;
        }
        String str = el9Var.a;
        sw8 sw8Var = this.a;
        sw8 sw8Var2 = new sw8(new il1(p77Var, (byte) 29));
        sw8 sw8Var3 = this.b;
        ya4 ya4Var = this.c;
        Context context = j26Var.a;
        Object obj2 = ya4Var.Y;
        n69 n69Var = n69.i0;
        if (obj2 == n69Var) {
            synchronized (ya4Var) {
                obj2 = ya4Var.Y;
                if (obj2 == n69Var) {
                    h13 h13Var = (h13) ya4Var.X;
                    h13Var.getClass();
                    Object objB = h13Var.b(context);
                    ya4Var.Y = objB;
                    ya4Var.X = null;
                    obj2 = objB;
                }
            }
        }
        return new yu5(str, j26Var, sw8Var, sw8Var2, sw8Var3, new aq3(obj2), this.d);
    }
}
