package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class zl2 implements h13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ zl2(z0a z0aVar, boolean z, h78 h78Var, zq5 zq5Var, zq5 zq5Var2) {
        this.Z = z0aVar;
        this.Y = z;
        this.h0 = h78Var;
        this.i0 = zq5Var;
        this.j0 = zq5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, java.util.Map] */
    @Override // defpackage.h13
    public final Object b(Object obj) {
        h78 h78Var;
        LinkedHashMap linkedHashMap;
        u68 u68VarA;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.j0;
        Object obj3 = this.i0;
        Object obj4 = this.h0;
        Object obj5 = this.Z;
        switch (b) {
            case 0:
                List list = (List) obj5;
                p84 p84Var = (p84) obj;
                p84Var.getClass();
                ne1 ne1Var = new ne1((byte) 21);
                p84Var.b0(list.size(), new z8(ne1Var, list, (byte) 20), null, new b9(list, (byte) 14), new ce1(-1942245546, true, new fm2(list, (wp7) obj3, (List) obj4, this.Y, (Context) obj2)));
                return dj9Var;
            default:
                z0a z0aVar = (z0a) obj5;
                h78 h78Var2 = (h78) obj4;
                zq5 zq5Var = (zq5) obj3;
                zq5 zq5Var2 = (zq5) obj2;
                int iIntValue = ((Integer) obj).intValue();
                if (this.Y) {
                    int i = h78Var2.b;
                    h78Var2.getClass();
                    h78Var = new h78(iIntValue, i);
                } else {
                    int i2 = h78Var2.a;
                    h78Var2.getClass();
                    h78Var = new h78(i2, iIntValue);
                }
                h78 h78Var3 = h78Var;
                if (tt3.o0(z0aVar, w0a.a)) {
                    u68VarA = u68.a((u68) zq5Var.getValue(), null, h78Var3, null, null, null, null, false, false, 253);
                } else if (tt3.o0(z0aVar, x0a.a)) {
                    u68VarA = u68.a((u68) zq5Var.getValue(), null, null, h78Var3, null, null, null, false, false, 251);
                } else if (tt3.o0(z0aVar, y0a.a)) {
                    u68VarA = u68.a((u68) zq5Var.getValue(), null, null, null, h78Var3, null, null, false, false, 247);
                } else {
                    if (!(z0aVar instanceof v0a)) {
                        k91.d();
                        return null;
                    }
                    u68 u68Var = (u68) zq5Var.getValue();
                    Map map = ((u68) zq5Var.getValue()).f;
                    Integer numValueOf = Integer.valueOf(((v0a) z0aVar).a);
                    map.getClass();
                    if (map.isEmpty()) {
                        ?? SingletonMap = Collections.singletonMap(numValueOf, h78Var3);
                        SingletonMap.getClass();
                        linkedHashMap = SingletonMap;
                    } else {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                        linkedHashMap2.put(numValueOf, h78Var3);
                        linkedHashMap = linkedHashMap2;
                    }
                    u68VarA = u68.a(u68Var, null, null, null, null, null, linkedHashMap, false, false, 223);
                }
                zq5Var.setValue(u68VarA);
                zq5Var2.setValue(null);
                return dj9Var;
        }
    }

    public /* synthetic */ zl2(List list, wp7 wp7Var, List list2, boolean z, Context context) {
        this.Z = list;
        this.i0 = wp7Var;
        this.h0 = list2;
        this.Y = z;
        this.j0 = context;
    }
}
