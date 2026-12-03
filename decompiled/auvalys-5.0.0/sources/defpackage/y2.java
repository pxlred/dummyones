package defpackage;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class y2 extends y57 {
    @Override // defpackage.y57
    public final int a(int i) {
        return (g().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.y57
    public final double b() {
        return g().nextDouble();
    }

    @Override // defpackage.y57
    public final float c() {
        return g().nextFloat();
    }

    @Override // defpackage.y57
    public final int d() {
        return g().nextInt();
    }

    @Override // defpackage.y57
    public final int e(int i) {
        return g().nextInt(i);
    }

    public Random g() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        threadLocalRandomCurrent.getClass();
        return threadLocalRandomCurrent;
    }
}
