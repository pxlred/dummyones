package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ws9 {
    public final fu2 a;
    public final cv2 b;
    public final /* synthetic */ ys9 c;

    public ws9(ys9 ys9Var) {
        ct9 ct9Var = ys9Var.a;
        this.c = ys9Var;
        fu2 fu2VarH = x32.H(ys9Var.b, ys9Var.c, ys9Var.f.a == x08.Y);
        this.a = fu2VarH;
        ii iiVar = ys9Var.e;
        ArrayList arrayListB1 = i81.b1(i81.b1(ct9Var.k, ct9Var.g), ct9Var.l);
        ps3 ps3VarN0 = v62.n0(ct9Var.k.size(), ct9Var.g.size() + ct9Var.k.size());
        ae0 ae0Var = fu2VarH.n;
        this.b = new cv2(iiVar, arrayListB1, ps3VarN0, new RectF(ae0Var.a, ae0Var.b, ae0Var.c, ae0Var.d), ys9Var.f, ys9Var.k, fu2VarH.a, fu2VarH.o, fu2VarH.p);
    }
}
