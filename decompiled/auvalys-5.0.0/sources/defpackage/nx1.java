package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class nx1 implements se7 {
    public final Context a;
    public final ii b;
    public boolean c;
    public j95 d = j95.E;

    public nx1(Context context) {
        this.a = context;
        this.b = new ii(context, (short) 0);
    }

    @Override // defpackage.se7
    public final void a(ha0 ha0Var) {
        byte b = ha0Var.Y;
    }

    @Override // defpackage.se7
    public final ha0[] b(Handler handler, yk2 yk2Var, yk2 yk2Var2, yk2 yk2Var3, yk2 yk2Var4) {
        ArrayList arrayList = new ArrayList();
        h(this.a, this.d, this.c, handler, yk2Var, arrayList);
        Context context = this.a;
        o00 o00VarD = d(context);
        c(this.a, this.d, this.c, o00VarD, handler, yk2Var2, arrayList);
        g(context, yk2Var3, handler.getLooper(), arrayList);
        f(context, yk2Var4, handler.getLooper(), arrayList);
        e(context, arrayList);
        arrayList.add(new uk3(new ii(context, (byte) 1)));
        return (ha0[]) arrayList.toArray(new ha0[0]);
    }

    public void c(Context context, j95 j95Var, boolean z, o00 o00Var, Handler handler, yk2 yk2Var, ArrayList arrayList) {
        arrayList.add(new c95(context, this.b, j95Var, z, handler, yk2Var, o00Var));
    }

    public o00 d(Context context) {
        ru1 ru1Var = new ru1(context);
        ru1Var.d = false;
        ru1Var.e = false;
        return ru1Var.a();
    }

    public void e(Context context, ArrayList arrayList) {
        arrayList.add(new mp0());
    }

    public void f(Context context, yk2 yk2Var, Looper looper, ArrayList arrayList) {
        for (int i = 0; i < 4; i++) {
            arrayList.add(new ri5(yk2Var, looper));
        }
    }

    public void g(Context context, yk2 yk2Var, Looper looper, ArrayList arrayList) {
        arrayList.add(new s79(yk2Var, looper));
    }

    public void h(Context context, j95 j95Var, boolean z, Handler handler, yk2 yk2Var, ArrayList arrayList) {
        s95 s95Var = new s95(context);
        s95Var.d = this.b;
        s95Var.c = j95Var;
        s95Var.e = (short) 5000;
        s95Var.f = z;
        s95Var.g = handler;
        s95Var.h = yk2Var;
        s95Var.i = (byte) 50;
        w02.L(!s95Var.b);
        Handler handler2 = s95Var.g;
        w02.L((handler2 == null && s95Var.h == null) || !(handler2 == null || s95Var.h == null));
        s95Var.b = true;
        arrayList.add(new u95(s95Var));
    }
}
