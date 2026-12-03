package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class cq4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ Boolean Z;
    public final /* synthetic */ Boolean h0;
    public final /* synthetic */ Boolean i0;

    public /* synthetic */ cq4(String str, Boolean bool, Boolean bool2, Boolean bool3, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = bool;
        this.h0 = bool2;
        this.i0 = bool3;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        String string;
        byte b = this.X;
        String str = this.Y;
        switch (b) {
            case 0:
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                if (str != null) {
                    s22.b0(y34Var, "name", str);
                }
                Boolean bool = this.Z;
                if (bool != null) {
                    s22.Z(y34Var, "public", bool);
                }
                Boolean bool2 = this.h0;
                if (bool2 != null) {
                    s22.b0(y34Var, "control", bool2.booleanValue() ? "all" : "host");
                }
                Boolean bool3 = this.i0;
                if (bool3 != null) {
                    s22.Z(y34Var, "suggest", bool3);
                }
                return dj9.a;
            default:
                String str2 = (String) obj;
                str2.getClass();
                gd7 gd7Var = fq4.a;
                return fq4.a("room.settings", str2, new cq4((str == null || (string = rp8.D0(str).toString()) == null) ? null : rp8.A0(40, string), this.Z, this.h0, this.i0, (byte) 0));
        }
    }
}
