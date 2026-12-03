package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class w2a implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;

    public /* synthetic */ w2a(String str, byte b) {
        this.X = b;
        this.Y = str;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.Y;
        y34 y34Var = (y34) obj;
        switch (b) {
            case 0:
                y34Var.getClass();
                y34 y34Var2 = new y34();
                s22.b0(y34Var2, "videoId", str);
                y34Var.b(y34Var2.a(), "target");
                break;
            case 1:
                y34Var.getClass();
                s22.b0(y34Var, "videoId", str);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                xu9 xu9Var = new xu9((byte) 25);
                y34 y34Var3 = new y34();
                xu9Var.b(y34Var3);
                y34Var.b(new x34(linkedHashMap), "playbackContext");
                break;
            default:
                y34Var.getClass();
                s22.b0(y34Var, "videoId", str);
                break;
        }
        return dj9Var;
    }
}
