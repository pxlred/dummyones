package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ax1 implements vr8 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ ax1(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.vr8
    public final Object get() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                try {
                    return (sf5) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            case 1:
                return (pu4) obj;
            case 2:
                return (ty1) obj;
            case 3:
                return (sf5) obj;
            default:
                return (se7) obj;
        }
    }
}
