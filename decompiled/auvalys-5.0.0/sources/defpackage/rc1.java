package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rc1 extends AbstractSet {
    public final /* synthetic */ byte X;
    public final /* synthetic */ tc1 Y;

    public /* synthetic */ rc1(tc1 tc1Var, byte b) {
        this.X = b;
        this.Y = tc1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.X;
        tc1 tc1Var = this.Y;
        switch (b) {
            case 0:
                tc1Var.clear();
                break;
            default:
                tc1Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.X;
        tc1 tc1Var = this.Y;
        switch (b) {
            case 0:
                Map mapC = tc1Var.c();
                if (mapC != null) {
                    return mapC.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iE = tc1Var.e(entry.getKey());
                    if (iE != -1 && n62.v(tc1Var.k()[iE], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return tc1Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.X;
        tc1 tc1Var = this.Y;
        switch (b) {
            case 0:
                Map mapC = tc1Var.c();
                return mapC != null ? mapC.entrySet().iterator() : new qc1(tc1Var, (byte) 1);
            default:
                Map mapC2 = tc1Var.c();
                return mapC2 != null ? mapC2.keySet().iterator() : new qc1(tc1Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.X;
        tc1 tc1Var = this.Y;
        switch (b) {
            case 0:
                Map mapC = tc1Var.c();
                if (mapC == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!tc1Var.g()) {
                            int iD = tc1Var.d();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = tc1Var.X;
                            Objects.requireNonNull(obj2);
                            int iW0 = s38.W0(key, value, iD, obj2, tc1Var.i(), tc1Var.j(), tc1Var.k());
                            if (iW0 != -1) {
                                tc1Var.f(iW0, iD);
                                tc1Var.j0--;
                                tc1Var.i0 += 32;
                                break;
                            }
                        }
                    }
                } else {
                    break;
                }
                break;
            default:
                Map mapC2 = tc1Var.c();
                if (mapC2 == null) {
                    if (tc1Var.h(obj) != tc1.n0) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.X;
        tc1 tc1Var = this.Y;
        switch (b) {
        }
        return tc1Var.size();
    }
}
