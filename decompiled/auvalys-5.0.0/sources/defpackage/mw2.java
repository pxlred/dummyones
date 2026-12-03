package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mw2 implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ArrayList c;

    public mw2(String str, Context context, ArrayList arrayList) {
        this.a = str;
        this.b = context;
        this.c = arrayList;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        try {
            return ow2.a(this.a, this.b, this.c);
        } catch (Throwable unused) {
            return new nw2(-3);
        }
    }
}
