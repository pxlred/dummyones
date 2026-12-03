package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xb6 extends v2 {
    public final /* synthetic */ byte X;
    public final vb6 Y;

    public /* synthetic */ xb6(vb6 vb6Var, byte b) {
        this.X = b;
        this.Y = vb6Var;
    }

    @Override // defpackage.v2
    public final int a() {
        byte b = this.X;
        vb6 vb6Var = this.Y;
        switch (b) {
        }
        return vb6Var.j0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.X) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.X;
        vb6 vb6Var = this.Y;
        switch (b) {
            case 0:
                vb6Var.clear();
                break;
            default:
                vb6Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.X) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    vb6 vb6Var = this.Y;
                    Object obj2 = vb6Var.get(key);
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && vb6Var.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.Y.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.X;
        vb6 vb6Var = this.Y;
        switch (b) {
            case 0:
                return new yb6(vb6Var);
            default:
                vf9[] vf9VarArr = new vf9[8];
                for (int i = 0; i < 8; i++) {
                    vf9VarArr[i] = new wf9((byte) 1);
                }
                return new zb6(vb6Var, vf9VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.X) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.Y.remove(entry.getKey(), entry.getValue());
            default:
                vb6 vb6Var = this.Y;
                if (!vb6Var.containsKey(obj)) {
                    return false;
                }
                vb6Var.remove(obj);
                return true;
        }
    }
}
