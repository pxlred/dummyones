package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hj4 implements Iterator, o44 {
    public String X;
    public boolean Y;
    public final /* synthetic */ tt Z;

    public hj4(tt ttVar) {
        this.Z = ttVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        String line = this.X;
        if (line == null && !this.Y) {
            line = ((BufferedReader) this.Z.b).readLine();
            this.X = line;
            if (line == null) {
                this.Y = true;
            }
        }
        return line != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ju1.p();
            return null;
        }
        String str = this.X;
        this.X = null;
        str.getClass();
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
