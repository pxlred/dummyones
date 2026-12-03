package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class iv4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ Long Z;
    public final /* synthetic */ List h0;

    public /* synthetic */ iv4(String str, Long l, List list, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = l;
        this.h0 = list;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        int i = 2;
        List list = this.h0;
        Long l = this.Z;
        String str = this.Y;
        pm7 pm7Var = (pm7) obj;
        switch (b) {
            case 0:
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0(str);
                try {
                    rm7VarZ0.g(1, l.longValue());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        rm7VarZ0.C(i, (String) it.next());
                        i++;
                    }
                    rm7VarZ0.u0();
                    rm7VarZ0.close();
                    return dj9Var;
                } catch (Throwable th) {
                    rm7VarZ0.close();
                    throw th;
                }
            default:
                pm7Var.getClass();
                rm7 rm7VarZ02 = pm7Var.z0(str);
                try {
                    if (l == null) {
                        rm7VarZ02.h(1);
                    } else {
                        rm7VarZ02.g(1, l.longValue());
                    }
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        rm7VarZ02.C(i, (String) it2.next());
                        i++;
                    }
                    rm7VarZ02.u0();
                    rm7VarZ02.close();
                    return dj9Var;
                } catch (Throwable th2) {
                    rm7VarZ02.close();
                    throw th2;
                }
        }
    }
}
