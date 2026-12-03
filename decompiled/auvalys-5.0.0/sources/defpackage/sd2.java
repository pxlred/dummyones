package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sd2 extends v62 {
    public final /* synthetic */ v62 i;
    public final /* synthetic */ ThreadPoolExecutor j;

    public sd2(v62 v62Var, ThreadPoolExecutor threadPoolExecutor) {
        super((byte) 1);
        this.i = v62Var;
        this.j = threadPoolExecutor;
    }

    @Override // defpackage.v62
    public final void a0(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.j;
        try {
            this.i.a0(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.v62
    public final void b0(aj0 aj0Var) {
        ThreadPoolExecutor threadPoolExecutor = this.j;
        try {
            this.i.b0(aj0Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
