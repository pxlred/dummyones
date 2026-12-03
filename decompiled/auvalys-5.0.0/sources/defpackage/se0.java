package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class se0 {
    public static final sw8 a = new sw8(new v40((byte) 8));
    public static final sw8 b = new sw8(new v40((byte) 9));

    public static hl3 a(String str, String str2) {
        gl3 gl3Var = new gl3(str, 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        ka4 ka4Var = new ka4((byte) 10);
        ArrayList arrayList = (ArrayList) ka4Var.Y;
        if (arrayList == null) {
            arrayList = new ArrayList();
            ka4Var.Y = arrayList;
        } else {
            arrayList.clear();
        }
        ka4Var.a0(str2, arrayList);
        List list = (ArrayList) ka4Var.Y;
        if (list == null) {
            list = ge2.X;
        }
        gl3.c(gl3Var, list, 1, new nb8(-72057594037927936L), null, 0.0f, 0, 0, 0.0f, 16372);
        return gl3Var.d();
    }
}
