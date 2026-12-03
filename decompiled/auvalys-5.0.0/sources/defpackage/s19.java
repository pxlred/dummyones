package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s19 implements f13 {
    public final /* synthetic */ boolean X;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ List h0;
    public final /* synthetic */ String i0;

    public s19(boolean z, wp7 wp7Var, int i, List list, String str) {
        this.X = z;
        this.Y = wp7Var;
        this.Z = i;
        this.h0 = list;
        this.i0 = str;
    }

    @Override // defpackage.f13
    public final Object a() {
        boolean z = this.X;
        wp7 wp7Var = this.Y;
        if (z) {
            wp7Var.b.u();
        } else {
            rw.o(this.h0, wp7Var, this.i0, this.Z, null);
        }
        return dj9.a;
    }
}
