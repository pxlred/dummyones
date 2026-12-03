package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qj6 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ List h0;

    public /* synthetic */ qj6(String str, String str2, List list, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = str2;
        this.h0 = list;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        byte b = this.X;
        List list = this.h0;
        String str = this.Z;
        String str2 = this.Y;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0(str2);
                try {
                    rm7VarZ0.C(1, str);
                    Iterator it = list.iterator();
                    int i = 2;
                    while (it.hasNext()) {
                        rm7VarZ0.C(i, (String) it.next());
                        i++;
                    }
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(rm7VarZ0.X(0));
                    }
                    rm7VarZ0.close();
                    return arrayList;
                } catch (Throwable th) {
                    rm7VarZ0.close();
                    throw th;
                }
            default:
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                s22.b0(y34Var, "title", str2);
                s22.b0(y34Var, "privacyStatus", str);
                if (!list.isEmpty()) {
                    s22.c0(y34Var, "videoIds", new kc(list, (byte) 8));
                }
                return dj9.a;
        }
    }
}
