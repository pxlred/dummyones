package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ke0 {
    public int a;
    public boolean b;
    public final Object c;
    public Object d;

    public ke0(Context context, cg cgVar) {
        this.c = cgVar;
        this.a = 0;
        this.d = new GestureDetector(context, new sp3(this));
    }

    public ke0(int i) {
        this.c = new qc9[i];
        this.b = false;
    }

    public ke0(boolean z, int i, String str, Bundle bundle) {
        this.b = z;
        this.a = i;
        this.c = str;
        this.d = bundle == null ? Bundle.EMPTY : bundle;
    }
}
