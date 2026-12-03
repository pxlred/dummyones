package defpackage;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ez9 extends WindowInsetsAnimation$Callback {
    public final d71 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public ez9(d71 d71Var) {
        super(d71Var.X);
        this.d = new HashMap();
        this.a = d71Var;
    }

    public final hz9 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.d;
        hz9 hz9Var = (hz9) map.get(windowInsetsAnimation);
        if (hz9Var != null) {
            return hz9Var;
        }
        hz9 hz9Var2 = new hz9(0, null, 0L);
        hz9Var2.a = new fz9(windowInsetsAnimation);
        map.put(windowInsetsAnimation, hz9Var2);
        return hz9Var2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.e(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.f(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationK = hr9.k(list.get(size));
            hz9 hz9VarA = a(windowInsetsAnimationK);
            hz9VarA.a.e(windowInsetsAnimationK.getFraction());
            this.c.add(hz9VarA);
        }
        return this.a.g(b0a.c(windowInsets, null), this.b).b();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        ka4 ka4VarH = this.a.h(a(windowInsetsAnimation), new ka4(bounds));
        ka4VarH.getClass();
        hr9.m();
        return hr9.i(((lr3) ka4VarH.Y).e(), ((lr3) ka4VarH.Z).e());
    }
}
