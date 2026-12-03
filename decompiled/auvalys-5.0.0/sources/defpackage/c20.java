package defpackage;

import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class c20 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Set Y;

    public /* synthetic */ c20(Set set, byte b) {
        this.X = b;
        this.Y = set;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        Set set = this.Y;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                return set.contains(str) ? u06.n("\"", str, "\"") : u06.n("NULL AS \"", str, "\"");
            default:
                gc7 gc7Var = (gc7) obj;
                gc7Var.getClass();
                List<String> listJ1 = i81.j1(set);
                gc7Var.c("r");
                StringBuilder sb = gc7Var.a;
                sb.append('[');
                boolean z = true;
                for (String str2 : listJ1) {
                    if (!z) {
                        sb.append(',');
                    }
                    a52.V(sb, str2);
                    z = false;
                }
                sb.append(']');
                return dj9.a;
        }
    }
}
