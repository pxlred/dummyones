package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class bw4 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ wp7 Y;
    public final /* synthetic */ String Z;

    public /* synthetic */ bw4(wp7 wp7Var, String str, byte b) {
        this.X = b;
        this.Y = wp7Var;
        this.Z = str;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        String str = this.Z;
        wp7 wp7Var = this.Y;
        switch (b) {
            case 0:
                wp7Var.e.b(new jk7(str));
                break;
            case 1:
                wp7Var.e.b(new jk7(str));
                break;
            case 2:
                wp7Var.e.b(new pk7(str, 2));
                break;
            default:
                l0 l0Var = wp7Var.e;
                Map mapSingletonMap = Collections.singletonMap("id", str);
                mapSingletonMap.getClass();
                l0Var.b(new kk7("playlist", mapSingletonMap));
                break;
        }
        return dj9Var;
    }
}
