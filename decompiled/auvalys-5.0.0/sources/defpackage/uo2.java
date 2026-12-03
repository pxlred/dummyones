package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class uo2 implements v31 {
    public final File a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    public uo2(File file) {
        this.a = file;
    }

    @Override // defpackage.v31
    public final void close() {
        this.b.set(true);
    }
}
