package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zv7 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ bq Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ ArrayList h0;
    public final /* synthetic */ f13 i0;
    public final /* synthetic */ f13 j0;

    public /* synthetic */ zv7(bq bqVar, boolean z, ArrayList arrayList, f13 f13Var, f13 f13Var2) {
        this.X = (byte) 1;
        this.Y = bqVar;
        this.Z = z;
        this.h0 = arrayList;
        this.i0 = f13Var;
        this.j0 = f13Var2;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        ArrayList arrayList = this.h0;
        boolean z = this.Z;
        bq bqVar = this.Y;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.j0;
        f13 f13Var2 = this.i0;
        switch (b) {
            case 0:
                rr5.Y(bqVar.b, null, null, new bw7(bqVar, arrayList, z, (ek1) null), 3);
                s57.n(f13Var2, f13Var);
                break;
            case 1:
                rr5.Y(bqVar.b, null, null, new bw7(bqVar, z, arrayList, (ek1) null), 3);
                s57.n(f13Var2, f13Var);
                break;
            default:
                bq bqVar2 = this.Y;
                rr5.Y(bqVar2.b, null, null, new ld(bqVar2, this.h0, this.Z, (ek1) null, (byte) 5), 3);
                s57.l(f13Var2, f13Var);
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ zv7(bq bqVar, ArrayList arrayList, boolean z, f13 f13Var, f13 f13Var2, byte b) {
        this.X = b;
        this.Y = bqVar;
        this.h0 = arrayList;
        this.Z = z;
        this.i0 = f13Var;
        this.j0 = f13Var2;
    }
}
