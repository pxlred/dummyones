package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mt implements Iterator, Map.Entry {
    public int X;
    public int Y = -1;
    public boolean Z;
    public final /* synthetic */ ot h0;

    public mt(ot otVar) {
        this.h0 = otVar;
        this.X = otVar.Z - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.Z) {
            qi0.p("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.Y;
            ot otVar = this.h0;
            if (tt3.o0(key, otVar.e(i)) && tt3.o0(entry.getValue(), otVar.h(this.Y))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.Z) {
            return this.h0.e(this.Y);
        }
        qi0.p("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.Z) {
            return this.h0.h(this.Y);
        }
        qi0.p("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Y < this.X;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.Z) {
            qi0.p("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.Y;
        ot otVar = this.h0;
        Object objE = otVar.e(i);
        Object objH = otVar.h(this.Y);
        return (objE == null ? 0 : objE.hashCode()) ^ (objH != null ? objH.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ju1.p();
            return null;
        }
        this.Y++;
        this.Z = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.Z) {
            w57.m();
            return;
        }
        this.h0.f(this.Y);
        this.Y--;
        this.X--;
        this.Z = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.Z) {
            return this.h0.g(this.Y, obj);
        }
        qi0.p("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
