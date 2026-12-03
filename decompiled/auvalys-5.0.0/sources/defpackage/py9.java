package defpackage;

import android.util.LruCache;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class py9 extends LruCache {
    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        my9 my9Var = (my9) obj2;
        ((String) obj).getClass();
        my9Var.getClass();
        return my9Var.a.getByteCount();
    }
}
