package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ta0 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ hw7 Y;

    public /* synthetic */ ta0(hw7 hw7Var, byte b) {
        this.X = b;
        this.Y = hw7Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        hw7 hw7Var = this.Y;
        switch (b) {
            case 0:
                AtomicLong atomicLong = hw7Var.d;
                long andIncrement = atomicLong.getAndIncrement();
                while (andIncrement == 0) {
                    andIncrement = atomicLong.getAndIncrement();
                }
                return Long.valueOf(andIncrement);
            default:
                AtomicLong atomicLong2 = hw7Var.d;
                long andIncrement2 = atomicLong2.getAndIncrement();
                while (andIncrement2 == 0) {
                    andIncrement2 = atomicLong2.getAndIncrement();
                }
                return Long.valueOf(andIncrement2);
        }
    }
}
