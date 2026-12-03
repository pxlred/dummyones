package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class th2 implements f13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ oh2 Y;
    public final /* synthetic */ zq5 Z;

    public /* synthetic */ th2(oh2 oh2Var, zq5 zq5Var, byte b) {
        this.X = b;
        this.Y = oh2Var;
        this.Z = zq5Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        Object value;
        yg2 yg2Var;
        ArrayList arrayList;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        zq5 zq5Var = this.Z;
        oh2 oh2Var = this.Y;
        switch (b) {
            case 0:
                p34 p34Var = kh2.a;
                String str = oh2Var.a;
                str.getClass();
                sj8 sj8Var = kh2.c;
                do {
                    value = sj8Var.getValue();
                    yg2Var = (yg2) value;
                    List list = yg2Var.c;
                    arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (!tt3.o0(((oh2) obj).a, str)) {
                            arrayList.add(obj);
                        }
                    }
                } while (!sj8Var.l(value, yg2.a(yg2Var, null, null, arrayList, null, 11)));
                kh2.f(0L);
                zq5Var.setValue(null);
                break;
            default:
                zq5Var.setValue(oh2Var);
                break;
        }
        return dj9Var;
    }
}
