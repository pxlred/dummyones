package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sb6 extends tb6 implements ig1 {
    public static final sb6 h0 = new sb6(uf9.e, 0);

    @Override // defpackage.tb6, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof xz6) {
            return super.containsKey((xz6) obj);
        }
        return false;
    }

    @Override // defpackage.tb6, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof jo9) {
            return super.containsValue((jo9) obj);
        }
        return false;
    }

    @Override // defpackage.tb6
    /* renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final rb6 b() {
        rb6 rb6Var = new rb6(this);
        rb6Var.k0 = this;
        return rb6Var;
    }

    public final sb6 e(xz6 xz6Var, jo9 jo9Var) {
        as0 as0VarU = this.X.u(xz6Var.hashCode(), 0, xz6Var, jo9Var);
        return as0VarU == null ? this : new sb6((uf9) as0VarU.Y, this.Y + (as0VarU.X ? 1 : 0));
    }

    @Override // defpackage.tb6, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof xz6) {
            return (jo9) super.get((xz6) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof xz6) ? obj2 : (jo9) super.getOrDefault((xz6) obj, (jo9) obj2);
    }
}
