package defpackage;

import java.io.File;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fp2 extends r1 {
    public final ArrayDeque Z;
    public final /* synthetic */ v42 h0;

    public fp2(v42 v42Var) {
        this.h0 = v42Var;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.Z = arrayDeque;
        File file = (File) v42Var.b;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (!file.isFile()) {
            this.X = (byte) 2;
        } else {
            file.getClass();
            arrayDeque.push(new dp2(file));
        }
    }

    @Override // defpackage.r1
    public final void a() {
        File file;
        File fileA;
        while (true) {
            ArrayDeque arrayDeque = this.Z;
            gp2 gp2Var = (gp2) arrayDeque.peek();
            if (gp2Var == null) {
                file = null;
                break;
            }
            fileA = gp2Var.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else if (fileA.equals(gp2Var.a) || !fileA.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                break;
            } else {
                arrayDeque.push(b(fileA));
            }
        }
        file = fileA;
        if (file == null) {
            this.X = (byte) 2;
        } else {
            this.Y = file;
            this.X = (byte) 1;
        }
    }

    public final bp2 b(File file) {
        int iOrdinal = ((hp2) this.h0.c).ordinal();
        if (iOrdinal == 0) {
            file.getClass();
            return new ep2(file);
        }
        if (iOrdinal == 1) {
            file.getClass();
            return new cp2(file);
        }
        k91.d();
        return null;
    }
}
