package defpackage;

import android.util.Size;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h30 {
    public ul3 a;
    public ul3 b;
    public final ul3 c = null;
    public final Size d;
    public final int e;
    public final ArrayList f;
    public final boolean g;
    public final ic2 h;
    public final ic2 i;

    public h30(Size size, int i, ArrayList arrayList, boolean z, ic2 ic2Var, ic2 ic2Var2) {
        if (size == null) {
            w57.e("Null size");
            throw null;
        }
        this.d = size;
        this.e = i;
        this.f = arrayList;
        this.g = z;
        this.h = ic2Var;
        this.i = ic2Var2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h30) {
            h30 h30Var = (h30) obj;
            return this.d.equals(h30Var.d) && this.e == h30Var.e && this.f.equals(h30Var.f) && this.g == h30Var.g && this.h == h30Var.h && this.i == h30Var.i;
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode() ^ ((((((((((this.d.hashCode() ^ 1000003) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode()) * 1000003) ^ (this.g ? 1231 : 1237)) * 583896283) ^ this.h.hashCode()) * 1000003);
    }

    public final String toString() {
        return "In{size=" + this.d + ", inputFormat=" + this.e + ", outputFormats=" + this.f + ", virtualCamera=" + this.g + ", imageReaderProxyProvider=null, postviewSettings=null, requestEdge=" + this.h + ", errorEdge=" + this.i + "}";
    }
}
