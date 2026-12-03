package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cp9 implements wo9 {
    public final byte X;

    /* JADX WARN: Multi-variable type inference failed */
    public cp9(int i) {
        this.X = i;
    }

    @Override // defpackage.uo9
    public final wo A(long j, wo woVar, wo woVar2, wo woVar3) {
        return j < ((long) this.X) * 1000000 ? woVar : woVar2;
    }

    @Override // defpackage.wo9
    public final int x() {
        return this.X;
    }

    @Override // defpackage.wo9
    public final int z() {
        return 0;
    }

    @Override // defpackage.uo9
    public final wo k(long j, wo woVar, wo woVar2, wo woVar3) {
        return woVar3;
    }
}
