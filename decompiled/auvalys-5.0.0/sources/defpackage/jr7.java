package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class jr7 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ kr7 Y;

    public /* synthetic */ jr7(kr7 kr7Var, byte b) {
        this.X = b;
        this.Y = kr7Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        kr7 kr7Var = this.Y;
        l21 l21Var = (l21) obj;
        switch (b) {
            case 0:
                l21Var.getClass();
                l21.a(l21Var, "type", np8.b);
                l21.a(l21Var, "value", n62.q("kotlinx.serialization.Sealed<" + kr7Var.a.c() + '>', wx7.i, new tx7[0], new jr7(kr7Var, (byte) 1)));
                List list = kr7Var.b;
                list.getClass();
                l21Var.b = list;
                break;
            default:
                l21Var.getClass();
                for (Map.Entry entry : kr7Var.e.entrySet()) {
                    l21.a(l21Var, (String) entry.getKey(), ((w44) entry.getValue()).d());
                }
                break;
        }
        return dj9Var;
    }
}
