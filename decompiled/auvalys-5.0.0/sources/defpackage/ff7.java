package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ff7 extends l80 {
    public final /* synthetic */ ig5 v;
    public final /* synthetic */ File w;

    public ff7(ig5 ig5Var, File file) {
        this.v = ig5Var;
        this.w = file;
    }

    @Override // defpackage.l80
    public final long C() {
        return this.w.length();
    }

    @Override // defpackage.l80
    public final ig5 D() {
        return this.v;
    }

    @Override // defpackage.l80
    public final void p0(z67 z67Var) throws IOException {
        File file = this.w;
        file.getClass();
        xx xxVar = new xx(new FileInputStream(file), oa9.d);
        while (xxVar.M(z67Var.Y, 8192L) != -1) {
            try {
                z67Var.d();
            } finally {
            }
        }
        xxVar.close();
    }
}
