package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class mj0 implements n44, Serializable {
    public transient n44 X;
    public final Object Y;
    public final Class Z;
    public final String h0;
    public final String i0;
    public final boolean j0;

    public mj0(Object obj, Class cls, String str, String str2, boolean z) {
        this.Y = obj;
        this.Z = cls;
        this.h0 = str;
        this.i0 = str2;
        this.j0 = z;
    }

    public n44 e() {
        dd7.a.getClass();
        return this;
    }

    public final i21 g() {
        Class cls = this.Z;
        if (cls == null) {
            return null;
        }
        if (!this.j0) {
            return dd7.a(cls);
        }
        dd7.a.getClass();
        return new u46(cls);
    }
}
