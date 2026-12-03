package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c75 extends x1 {
    public final /* synthetic */ byte X = 0;
    public final Object Y;

    public c75(List list) {
        list.getClass();
        this.Y = list;
    }

    @Override // defpackage.u0
    public final int a() {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                return ((e75) obj).a.groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // defpackage.u0, java.util.Collection, java.util.Set
    public /* bridge */ boolean contains(Object obj) {
        switch (this.X) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                String strGroup = ((e75) obj).a.group(i);
                return strGroup == null ? "" : strGroup;
            default:
                return ((List) obj).get(i81.d1(i, this));
        }
    }

    @Override // defpackage.x1, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.X) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // defpackage.x1, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.X) {
            case 1:
                return new xh7(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.x1, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.X) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // defpackage.x1, java.util.List
    public ListIterator listIterator() {
        switch (this.X) {
            case 1:
                return new xh7(this, 0);
            default:
                return super.listIterator();
        }
    }

    public c75(e75 e75Var) {
        this.Y = e75Var;
    }

    @Override // defpackage.x1, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.X) {
            case 1:
                return new xh7(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
