package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r35 implements PointerInputEventHandler {
    public final /* synthetic */ r98 a;
    public final /* synthetic */ fe8 b;
    public final /* synthetic */ z83 c;
    public final /* synthetic */ b86 d;
    public final /* synthetic */ a86 e;
    public final /* synthetic */ List f;
    public final /* synthetic */ aj0 g;
    public final /* synthetic */ float h;

    public r35(r98 r98Var, fe8 fe8Var, z83 z83Var, b86 b86Var, a86 a86Var, List list, aj0 aj0Var, float f) {
        this.a = r98Var;
        this.b = fe8Var;
        this.c = z83Var;
        this.d = b86Var;
        this.e = a86Var;
        this.f = list;
        this.g = aj0Var;
        this.h = f;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        final r98 r98Var = this.a;
        fe8 fe8Var = this.b;
        z83 z83Var = this.c;
        final b86 b86Var = this.d;
        final a86 a86Var = this.e;
        aa aaVar = new aa(r98Var, fe8Var, z83Var, b86Var, a86Var, (byte) 11);
        final byte b = 0;
        final List list = this.f;
        final aj0 aj0Var = this.g;
        f13 f13Var = new f13() { // from class: p35
            @Override // defpackage.f13
            public final Object a() {
                byte b2 = b;
                dj9 dj9Var = dj9.a;
                r98 r98Var2 = r98Var;
                aj0 aj0Var2 = aj0Var;
                List list2 = list;
                a86 a86Var2 = a86Var;
                b86 b86Var2 = b86Var;
                switch (b2) {
                    case 0:
                        s35 s35Var = s35.a;
                        b86Var2.i(-1);
                        a86Var2.i(0.0f);
                        s35.d(list2, aj0Var2, r98Var2);
                        break;
                    default:
                        s35 s35Var2 = s35.a;
                        b86Var2.i(-1);
                        a86Var2.i(0.0f);
                        s35.d(list2, aj0Var2, r98Var2);
                        break;
                }
                return dj9Var;
            }
        };
        final byte b2 = 1;
        Object objS = kz7.S(vn6Var, aaVar, f13Var, new f13() { // from class: p35
            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b2;
                dj9 dj9Var = dj9.a;
                r98 r98Var2 = r98Var;
                aj0 aj0Var2 = aj0Var;
                List list2 = list;
                a86 a86Var2 = a86Var;
                b86 b86Var2 = b86Var;
                switch (b22) {
                    case 0:
                        s35 s35Var = s35.a;
                        b86Var2.i(-1);
                        a86Var2.i(0.0f);
                        s35.d(list2, aj0Var2, r98Var2);
                        break;
                    default:
                        s35 s35Var2 = s35.a;
                        b86Var2.i(-1);
                        a86Var2.i(0.0f);
                        s35.d(list2, aj0Var2, r98Var2);
                        break;
                }
                return dj9Var;
            }
        }, new q35(this.h, r98Var, z83Var, a86Var, b86Var), ek1Var);
        return objS == jm1.X ? objS : dj9.a;
    }
}
