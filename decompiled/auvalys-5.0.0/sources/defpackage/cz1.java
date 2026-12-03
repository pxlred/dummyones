package defpackage;

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cz1 implements zq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cz1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.zq9
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                cd9 cd9Var = ((i39) obj).h0;
                cd9Var.getClass();
                cd9Var.E();
                et1.a();
                break;
            case 2:
                ((cd9) obj).j();
                break;
            default:
                ((g89) obj).b();
                break;
        }
    }
}
