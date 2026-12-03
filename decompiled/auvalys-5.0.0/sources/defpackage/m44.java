package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class m44 extends ap2 {
    @Override // defpackage.ap2
    public final void l(v86 v86Var) throws IOException {
        v86Var.getClass();
        if (v86Var.toFile().mkdir()) {
            return;
        }
        ro2 ro2VarE = E(v86Var);
        if (ro2VarE == null || !ro2VarE.c) {
            w57.q("failed to create directory: ", v86Var);
        }
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
