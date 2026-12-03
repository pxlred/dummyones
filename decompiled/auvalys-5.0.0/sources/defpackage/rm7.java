package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface rm7 extends AutoCloseable {
    void C(int i, String str);

    default boolean F() {
        return getLong(0) != 0;
    }

    void I(double d);

    String X(int i);

    void g(int i, long j);

    int getColumnCount();

    String getColumnName(int i);

    double getDouble(int i);

    long getLong(int i);

    void h(int i);

    void i();

    boolean isNull(int i);

    void reset();

    boolean u0();
}
