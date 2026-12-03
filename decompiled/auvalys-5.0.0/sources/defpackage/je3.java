package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class je3 implements f13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;

    public /* synthetic */ je3(fs6 fs6Var, int i, int i2, np7 np7Var) {
        this.h0 = fs6Var;
        this.Y = i;
        this.Z = i2;
        this.i0 = np7Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        Object obj = this.i0;
        Object obj2 = this.h0;
        switch (b) {
            case 0:
                th6.j(((wp7) obj2).b, (List) obj, (this.Y * 2) + this.Z, 4);
                return dj9.a;
            default:
                fs6 fs6Var = (fs6) obj2;
                return new fr6(fs6Var.l, fs6Var.c, fs6Var.d, this.Y, this.Z, true, false, (np7) obj);
        }
    }

    public /* synthetic */ je3(wp7 wp7Var, List list, int i, int i2) {
        this.h0 = wp7Var;
        this.i0 = list;
        this.Y = i;
        this.Z = i2;
    }
}
