package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class r1a implements hi4, f23 {
    public final /* synthetic */ ag1 a;

    public r1a(ag1 ag1Var) {
        this.a = ag1Var;
    }

    @Override // defpackage.f23
    public final w13 b() {
        return new h23(1, this.a, ag1.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof hi4) && (obj instanceof f23)) {
            return b().equals(((f23) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return b().hashCode();
    }
}
