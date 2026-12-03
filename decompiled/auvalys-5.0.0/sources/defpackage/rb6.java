package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rb6 extends vb6 {
    public sb6 k0;

    @Override // defpackage.vb6, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof xz6) {
            return super.containsKey((xz6) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof jo9) {
            return super.containsValue((jo9) obj);
        }
        return false;
    }

    @Override // defpackage.vb6
    /* renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final sb6 b() {
        uf9 uf9Var = this.Z;
        sb6 sb6Var = this.k0;
        if (uf9Var != sb6Var.X) {
            this.Y = new r24((byte) 12);
            sb6Var = new sb6(this.Z, this.j0);
        }
        this.k0 = sb6Var;
        return sb6Var;
    }

    @Override // defpackage.vb6, java.util.AbstractMap, java.util.Map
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

    @Override // defpackage.vb6, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof xz6) {
            return (jo9) super.remove((xz6) obj);
        }
        return null;
    }
}
