package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rb2 extends xz6 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rb2(f13 f13Var, byte b) {
        super(f13Var);
        this.b = b;
    }

    @Override // defpackage.xz6
    public final zz6 a(Object obj) {
        switch (this.b) {
            case 0:
                return new zz6(this, obj, obj == null, s57.J0, null, true);
            default:
                return new zz6(this, obj, obj == null, null, null, false);
        }
    }
}
