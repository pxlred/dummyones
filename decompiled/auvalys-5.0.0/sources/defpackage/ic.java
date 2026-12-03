package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ic implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ mu7 Y;
    public final /* synthetic */ List Z;

    public /* synthetic */ ic(mu7 mu7Var, List list, byte b) {
        this.X = b;
        this.Y = mu7Var;
        this.Z = list;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        List list = this.Z;
        mu7 mu7Var = this.Y;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (b) {
            case 0:
                mu7Var.d(list, zBooleanValue);
                break;
            default:
                mu7Var.d(list, zBooleanValue);
                break;
        }
        return dj9Var;
    }
}
