package defpackage;

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class gv8 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ vv8 Y;

    public /* synthetic */ gv8(vv8 vv8Var, byte b) {
        this.X = b;
        this.Y = vv8Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        vv8 vv8Var = this.Y;
        switch (b) {
            case 0:
                p34 p34Var = av8.a;
                String str = Build.MANUFACTURER;
                if (str == null) {
                    str = "";
                }
                String string = rp8.D0(str).toString();
                if (string.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    String strValueOf = String.valueOf(string.charAt(0));
                    strValueOf.getClass();
                    String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    sb.append((Object) upperCase);
                    sb.append(string.substring(1));
                    string = sb.toString();
                }
                String str2 = Build.MODEL;
                String string2 = rp8.D0(str2 != null ? str2 : "").toString();
                if (string.length() != 0 && !zp8.N(string2, string, true)) {
                    string2 = u06.n(string, " ", string2);
                }
                if (rp8.e0(string2)) {
                    string2 = "Android";
                }
                String strA0 = rp8.A0(60, string2);
                y34 y34Var = new y34();
                s22.b0(y34Var, "type", "hello");
                s22.a0(y34Var, "version", 1);
                s22.b0(y34Var, "device", rp8.A0(60, strA0));
                s22.b0(y34Var, "app", "Auralys");
                s22.b0(y34Var, "appVersion", "5.0.0");
                s22.b0(y34Var, "platform", "android");
                vv8Var.b(y34Var.a().toString());
                break;
            case 1:
                p34 p34Var2 = av8.a;
                break;
            case 2:
                vv8Var.b(av8.a("phone could not read its data"));
                break;
            case 3:
                p34 p34Var3 = av8.a;
                byte[] bArr = vv8.g;
                break;
            case 4:
                vv8Var.b(av8.a("phone could not create its safety backup"));
                break;
            default:
                vv8Var.b(av8.a("phone could not merge"));
                break;
        }
        return dj9Var;
    }
}
