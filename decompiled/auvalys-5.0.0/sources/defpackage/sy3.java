package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sy3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ h13 Y;
    public final /* synthetic */ fk6 Z;
    public final /* synthetic */ ArrayList h0;

    public /* synthetic */ sy3(h13 h13Var, fk6 fk6Var, ArrayList arrayList, byte b) {
        this.X = b;
        this.Y = h13Var;
        this.Z = fk6Var;
        this.h0 = arrayList;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        ArrayList arrayList = this.h0;
        fk6 fk6Var = this.Z;
        h13 h13Var = this.Y;
        switch (b) {
            case 0:
                h13Var.b(new hh5(fk6Var.b, arrayList, false));
                break;
            default:
                h13Var.b(new hh5(fk6Var.b, arrayList, false));
                break;
        }
        return dj9Var;
    }
}
