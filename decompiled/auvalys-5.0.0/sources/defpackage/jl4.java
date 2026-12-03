package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jl4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String h0;

    public /* synthetic */ jl4(String str, String str2, String str3, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = str2;
        this.h0 = str3;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        String str = this.h0;
        String str2 = this.Z;
        String str3 = this.Y;
        switch (b) {
            case 0:
                String str4 = (String) obj;
                str4.getClass();
                gd7 gd7Var = fq4.a;
                str3.getClass();
                str2.getClass();
                y34 y34Var = new y34();
                s22.b0(y34Var, "t", "chat.send");
                s22.b0(y34Var, "ch", str3);
                s22.b0(y34Var, "text", str2);
                if (str != null) {
                    s22.b0(y34Var, "reply", str);
                }
                s22.b0(y34Var, "n", rp8.A0(32, str4));
                return y34Var.a().toString();
            case 1:
                String str5 = (String) obj;
                str5.getClass();
                gd7 gd7Var2 = fq4.a;
                str3.getClass();
                str2.getClass();
                str.getClass();
                y34 y34Var2 = new y34();
                s22.b0(y34Var2, "t", "chat.edit");
                s22.b0(y34Var2, "ch", str3);
                s22.b0(y34Var2, "id", str2);
                s22.b0(y34Var2, "text", str);
                s22.b0(y34Var2, "n", rp8.A0(32, str5));
                return y34Var2.a().toString();
            default:
                y34 y34Var3 = (y34) obj;
                y34Var3.getClass();
                if (str3 != null) {
                    s22.b0(y34Var3, "videoId", str3);
                }
                if (str2 != null) {
                    s22.b0(y34Var3, "playlistId", str2);
                }
                if (str != null) {
                    s22.b0(y34Var3, "params", str);
                }
                Boolean bool = Boolean.TRUE;
                s22.Z(y34Var3, "isAudioOnly", bool);
                s22.Z(y34Var3, "enablePersistentPlaylistPanel", bool);
                return dj9.a;
        }
    }
}
