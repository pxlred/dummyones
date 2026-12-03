package defpackage;

import java.io.File;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v42 implements gx7 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public v42(File file) {
        this.a = (byte) 1;
        file.getClass();
        this.b = file;
        this.c = hp2.X;
    }

    @Override // defpackage.gx7
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new u42(((gx7) this.b).iterator(), (h13) this.c);
            case 1:
                return new fp2(this);
            default:
                return new n33(this);
        }
    }

    public /* synthetic */ v42(byte b, h13 h13Var, Object obj) {
        this.a = b;
        this.b = obj;
        this.c = h13Var;
    }
}
