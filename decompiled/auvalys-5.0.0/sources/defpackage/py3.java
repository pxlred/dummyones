package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class py3 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ArrayList Y;
    public final /* synthetic */ f13 Z;
    public final /* synthetic */ wp7 h0;
    public final /* synthetic */ h13 i0;

    public /* synthetic */ py3(ArrayList arrayList, f13 f13Var, wp7 wp7Var, h13 h13Var, byte b) {
        this.X = b;
        this.Y = arrayList;
        this.Z = f13Var;
        this.h0 = wp7Var;
        this.i0 = h13Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        Object jk7Var;
        Object jk7Var2;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        h13 h13Var = this.i0;
        wp7 wp7Var = this.h0;
        f13 f13Var = this.Z;
        ArrayList arrayList = this.Y;
        switch (b) {
            case 0:
                if (arrayList.size() != 1) {
                    h13Var.b(new dh5(arrayList));
                    break;
                } else {
                    f13Var.a();
                    l0 l0Var = wp7Var.e;
                    String str = ((fv) arrayList.get(0)).b;
                    str.getClass();
                    if (zp8.N(str, "local:", false)) {
                        Map mapSingletonMap = Collections.singletonMap("id", str);
                        mapSingletonMap.getClass();
                        jk7Var = new kk7("local_artist", mapSingletonMap);
                    } else {
                        jk7Var = new jk7(str);
                    }
                    l0Var.b(jk7Var);
                    break;
                }
            default:
                if (arrayList.size() != 1) {
                    h13Var.b(new dh5(arrayList));
                    break;
                } else {
                    f13Var.a();
                    l0 l0Var2 = wp7Var.e;
                    String str2 = ((fv) arrayList.get(0)).b;
                    str2.getClass();
                    if (zp8.N(str2, "local:", false)) {
                        Map mapSingletonMap2 = Collections.singletonMap("id", str2);
                        mapSingletonMap2.getClass();
                        jk7Var2 = new kk7("local_artist", mapSingletonMap2);
                    } else {
                        jk7Var2 = new jk7(str2);
                    }
                    l0Var2.b(jk7Var2);
                    break;
                }
        }
        return dj9Var;
    }
}
