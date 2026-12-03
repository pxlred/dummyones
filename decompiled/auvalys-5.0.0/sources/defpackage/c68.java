package defpackage;

import java.io.Closeable;
import java.io.Flushable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public interface c68 extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    oa9 f();

    @Override // java.io.Flushable
    void flush();

    void m0(tf0 tf0Var, long j);
}
