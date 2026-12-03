package defpackage;

import android.opengl.EGLSurface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v30 {
    public final EGLSurface a;
    public final int b;
    public final int c;

    public v30(EGLSurface eGLSurface, int i, int i2) {
        if (eGLSurface == null) {
            w57.e("Null eglSurface");
            throw null;
        }
        this.a = eGLSurface;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v30) {
            v30 v30Var = (v30) obj;
            if (this.a.equals(v30Var.a) && this.b == v30Var.b && this.c == v30Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputSurface{eglSurface=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return u06.p(sb, this.c, "}");
    }
}
