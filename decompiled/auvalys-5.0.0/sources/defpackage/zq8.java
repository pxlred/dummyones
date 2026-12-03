package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zq8 extends f28 implements qj8 {
    @Override // defpackage.qj8
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.l0;
            objArr.getClass();
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.m0 + ((int) ((r() + this.o0) - this.m0))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void y(int i) {
        synchronized (this) {
            Object[] objArr = this.l0;
            objArr.getClass();
            i(Integer.valueOf(((Number) objArr[((int) ((this.m0 + ((int) ((r() + this.o0) - this.m0))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
