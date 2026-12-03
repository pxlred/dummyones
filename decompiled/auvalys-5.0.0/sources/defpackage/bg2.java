package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bg2 extends tm6 {
    public final xx7 l;
    public final sw8 m;

    public bg2(String str, int i) {
        super(str, null, i);
        this.l = xx7.i;
        this.m = new sw8(new nc(i, (Object) str, (Object) this, (byte) 2));
    }

    @Override // defpackage.tm6, defpackage.tx7
    public final v62 e() {
        return this.l;
    }

    @Override // defpackage.tm6
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof tx7)) {
            return false;
        }
        tx7 tx7Var = (tx7) obj;
        return tx7Var.e() == xx7.i && this.a.equals(tx7Var.a()) && tt3.o0(oz.a0(this), oz.a0(tx7Var));
    }

    @Override // defpackage.tm6
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        u1 u1Var = new u1(this);
        int iHashCode2 = 1;
        while (u1Var.hasNext()) {
            int i = iHashCode2 * 31;
            String str = (String) u1Var.next();
            iHashCode2 = i + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // defpackage.tm6, defpackage.tx7
    public final tx7 j(int i) {
        return ((tx7[]) this.m.getValue())[i];
    }

    @Override // defpackage.tm6
    public final String toString() {
        return i81.Q0(new yo3(this, (byte) 2), ", ", this.a.concat("("), ")", null, 56);
    }
}
