package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class k1a implements v13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ k1a(Object obj, byte b) {
        this.X = b;
        this.Y = obj;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        Object obj3 = this.Y;
        switch (b) {
            case 0:
                return new ms3(((mb0) obj3).a(0, (int) (((us3) obj).a & 4294967295L)) & 4294967295L);
            default:
                return new ms3(((nb0) obj3).a(0L, ((us3) obj).a, (y64) obj2));
        }
    }
}
