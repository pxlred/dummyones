package defpackage;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mx5 implements w44 {
    public final Object a;
    public final List b;
    public final g84 c;

    public mx5(String str, Object obj) {
        this.a = obj;
        this.b = ge2.X;
        this.c = q42.I(fc4.X, new ra4(str, this, (byte) 24));
    }

    @Override // defpackage.w44
    public final Object a(pt1 pt1Var) {
        tx7 tx7VarD = d();
        rf1 rf1VarS = pt1Var.s(tx7VarD);
        int iF = rf1VarS.f(d());
        if (iF != -1) {
            throw new yx7(u06.k(iF, "Unexpected index "));
        }
        rf1VarS.m(tx7VarD);
        return this.a;
    }

    @Override // defpackage.w44
    public final void b(ep8 ep8Var, Object obj) {
        obj.getClass();
        ep8Var.a(d()).x(d());
    }

    @Override // defpackage.w44
    public final tx7 d() {
        return (tx7) this.c.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mx5(ng2 ng2Var, Annotation[] annotationArr) {
        this("com.auvalys.music.feature.sound.eq.EqActive.Slider", ng2Var);
        ng2Var.getClass();
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.b = listAsList;
    }
}
