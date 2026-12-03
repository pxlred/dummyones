package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ui3 implements jy7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl9 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ui3(jl9 jl9Var, Object obj, byte b) {
        this.a = b;
        this.b = jl9Var;
        this.c = obj;
    }

    @Override // defpackage.jy7
    public final void a(ly7 ly7Var) {
        byte b = this.a;
        Object obj = this.c;
        jl9 jl9Var = this.b;
        switch (b) {
            case 0:
                aj3 aj3Var = (aj3) jl9Var;
                dj3 dj3Var = (dj3) obj;
                if (aj3Var.d() != null) {
                    kl8.h();
                    iy7 iy7Var = aj3Var.C;
                    if (iy7Var != null) {
                        iy7Var.b();
                        aj3Var.C = null;
                    }
                    ul3 ul3Var = aj3Var.B;
                    if (ul3Var != null) {
                        ul3Var.a();
                        aj3Var.B = null;
                    }
                    dj3Var.c();
                    aj3Var.f();
                    fj3 fj3Var = (fj3) aj3Var.h;
                    z30 z30Var = aj3Var.i;
                    z30Var.getClass();
                    hy7 hy7VarG = aj3Var.G(fj3Var, z30Var);
                    aj3Var.A = hy7VarG;
                    Object[] objArr = {hy7VarG.c()};
                    ArrayList arrayList = new ArrayList(1);
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2);
                    arrayList.add(obj2);
                    aj3Var.E(Collections.unmodifiableList(arrayList));
                    aj3Var.p();
                    break;
                }
                break;
            default:
                wi5 wi5Var = (wi5) jl9Var;
                ly7Var.getClass();
                wi5Var.E(r55.Y(wi5Var.H((Size) obj).c()));
                wi5Var.p();
                break;
        }
    }
}
