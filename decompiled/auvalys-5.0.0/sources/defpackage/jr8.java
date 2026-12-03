package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface jr8 {
    void E(byte[] bArr, int i, int i2, ir8 ir8Var, ui1 ui1Var);

    default ar8 m(byte[] bArr, int i, int i2) {
        cm3 cm3VarJ = fm3.j();
        E(bArr, 0, i2, ir8.c, new dp5(cm3VarJ, (byte) 7));
        return new oq1(cm3VarJ.f());
    }

    default void reset() {
    }
}
