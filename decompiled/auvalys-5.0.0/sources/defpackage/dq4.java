package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dq4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ boolean i0;

    public /* synthetic */ dq4(String str, boolean z, boolean z2, boolean z3, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = z;
        this.h0 = z2;
        this.i0 = z3;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        String str = this.Y;
        switch (b) {
            case 0:
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                s22.b0(y34Var, "name", str);
                s22.Z(y34Var, "public", Boolean.valueOf(this.Z));
                s22.b0(y34Var, "control", this.h0 ? "all" : "host");
                s22.Z(y34Var, "suggest", Boolean.valueOf(this.i0));
                return dj9.a;
            default:
                String str2 = (String) obj;
                str2.getClass();
                gd7 gd7Var = fq4.a;
                return fq4.a("room.create", str2, new dq4(rp8.A0(40, rp8.D0(str).toString()), this.Z, this.h0, this.i0, (byte) 0));
        }
    }
}
