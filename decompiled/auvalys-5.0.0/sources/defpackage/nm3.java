package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nm3 extends qm3 {
    public final /* synthetic */ byte h0;
    public final /* synthetic */ om3 i0;

    public /* synthetic */ nm3(om3 om3Var, byte b) {
        this.h0 = b;
        this.i0 = om3Var;
    }

    @Override // defpackage.zl3
    public final int b(int i, Object[] objArr) {
        return a().b(i, objArr);
    }

    @Override // defpackage.zl3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.h0;
        om3 om3Var = this.i0;
        switch (b) {
            case 0:
                if (obj instanceof hx5) {
                    hx5 hx5Var = (hx5) obj;
                    if (hx5Var.a() > 0) {
                        if (((pd7) om3Var).i0.b(hx5Var.a) == hx5Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((pd7) om3Var).contains(obj);
        }
    }

    @Override // defpackage.zl3
    public final boolean g() {
        switch (this.h0) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: h */
    public final jj9 iterator() {
        return a().listIterator(0);
    }

    @Override // defpackage.qm3, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.h0) {
            case 0:
                return this.i0.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // defpackage.qm3
    public final fm3 l() {
        return new wo3(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.h0;
        om3 om3Var = this.i0;
        switch (b) {
            case 0:
                return om3Var.i().size();
            default:
                return ((pd7) om3Var).i0.c;
        }
    }
}
