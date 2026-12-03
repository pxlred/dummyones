package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class d65 implements Map.Entry, o44 {
    public final /* synthetic */ byte X;
    public final Object Y;
    public final Object Z;

    public /* synthetic */ d65(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.X) {
            case 0:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && tt3.o0(entry.getKey(), this.Y) && tt3.o0(entry.getValue(), getValue());
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.X) {
        }
        return this.Y;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.X) {
        }
        return this.Z;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        switch (this.X) {
            case 0:
                Object obj = this.Y;
                int iHashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return iHashCode ^ (value != null ? value.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.X) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public String toString() {
        switch (this.X) {
            case 0:
                return this.Y + "=" + getValue();
            default:
                return super.toString();
        }
    }
}
