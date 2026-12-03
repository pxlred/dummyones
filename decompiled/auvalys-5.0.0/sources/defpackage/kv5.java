package defpackage;

import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kv5 extends bq5 {
    public final /* synthetic */ lv5 l;
    public final /* synthetic */ gb1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv5(lv5 lv5Var, gb1 gb1Var) {
        super(0);
        this.l = lv5Var;
        this.m = gb1Var;
    }

    @Override // defpackage.bq5
    public final void e() {
        lv5 lv5Var = this.l;
        if (lv5Var.Y) {
            ScheduledExecutorService scheduledExecutorServiceB = s55.B();
            scheduledExecutorServiceB.getClass();
            this.m.a(lv5Var, scheduledExecutorServiceB);
        }
    }

    @Override // defpackage.bq5
    public final void f() {
        lv5 lv5Var = this.l;
        if (lv5Var.Y) {
            this.m.b(lv5Var);
        }
    }
}
