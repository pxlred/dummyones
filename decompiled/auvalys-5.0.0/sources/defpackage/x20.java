package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class x20 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ a30 Y;

    public /* synthetic */ x20(a30 a30Var, byte b) {
        this.X = b;
        this.Y = a30Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        a30 a30Var = this.Y;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                l.getClass();
                sj8 sj8Var = a30Var.f;
                sj8Var.getClass();
                sj8Var.n(null, l);
                break;
            default:
                String str = (String) obj;
                str.getClass();
                a30Var.g.setValue(str);
                break;
        }
        return dj9Var;
    }
}
