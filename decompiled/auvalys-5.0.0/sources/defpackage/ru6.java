package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ru6 {
    public final List a;
    public final List[] b;
    public int c;
    public int d;
    public boolean e;
    public final /* synthetic */ su6 f;

    public ru6(su6 su6Var, List list) {
        this.f = su6Var;
        this.a = list;
        this.b = new List[list.size()];
        if (list.isEmpty()) {
            jq3.a("NestedPrefetchController shouldn't be created with no states");
        }
    }
}
