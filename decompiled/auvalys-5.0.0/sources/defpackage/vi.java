package defpackage;

import android.graphics.Matrix;
import android.media.Image;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vi implements nk3 {
    public final ri X;
    public final ui[] Y;
    public final s30 Z;

    public vi(Image image) {
        ri riVar = new ri(image);
        this.X = riVar;
        List listW0 = riVar.w0();
        this.Y = new ui[listW0.size()];
        for (int i = 0; i < listW0.size(); i++) {
            this.Y[i] = new ui((ik3) listW0.get(i));
        }
        this.Z = new s30(rx8.b, this.X.d(), 0, new Matrix(), 0);
    }

    @Override // defpackage.nk3
    public final ak3 Y() {
        return this.Z;
    }

    @Override // defpackage.nk3
    public final int a() {
        return this.X.k0;
    }

    @Override // defpackage.nk3
    public final int b() {
        return this.X.j0;
    }

    @Override // defpackage.ll3, java.lang.AutoCloseable
    public final void close() {
        this.X.close();
    }

    @Override // defpackage.nk3, defpackage.tj9
    public final Object e(Class cls) {
        return this.X.e(cls);
    }

    @Override // defpackage.nk3
    public final int getFormat() {
        return this.X.i0;
    }

    @Override // defpackage.nk3
    public final mk3[] k() {
        return this.Y;
    }

    @Override // defpackage.nk3
    public final List w0() {
        return this.X.w0();
    }
}
