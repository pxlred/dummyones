package defpackage;

import android.content.Context;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z52 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public long j0;
    public byte k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public final /* synthetic */ Object o0;
    public Object p0;
    public /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z52(it6 it6Var, fp6 fp6Var, File file, tm5 tm5Var, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = it6Var;
        this.o0 = fp6Var;
        this.p0 = file;
        this.q0 = tm5Var;
        this.r0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((z52) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.r0;
        Object obj3 = this.o0;
        switch (b) {
            case 0:
                z52 z52Var = new z52((bq) this.m0, ek1Var, (Context) obj2, (List) obj3);
                z52Var.q0 = obj;
                return z52Var;
            case 1:
                return new z52((it6) this.n0, (fp6) obj3, (File) this.p0, (tm5) this.q0, (String) obj2, ek1Var);
            default:
                z52 z52Var2 = new z52((mk9) this.n0, (r81) obj3, this.j0, (File) this.p0, (gk5) obj2, ek1Var);
                z52Var2.q0 = obj;
                return z52Var2;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:193:0x0377
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v19, types: [ik9] */
    /* JADX WARN: Type inference failed for: r1v2, types: [jk9] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v26, types: [ik9] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v31, types: [ik9] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v34, types: [ik9] */
    /* JADX WARN: Type inference failed for: r1v36, types: [gk9] */
    /* JADX WARN: Type inference failed for: r1v37, types: [ik9] */
    /* JADX WARN: Type inference failed for: r1v4, types: [ik9] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object, yi8] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v4, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v5, types: [t14] */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // defpackage.t90
    public final java.lang.Object q(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 1250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z52.q(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z52(bq bqVar, ek1 ek1Var, Context context, List list) {
        super(2, ek1Var);
        this.r0 = context;
        this.m0 = bqVar;
        this.o0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z52(mk9 mk9Var, r81 r81Var, long j, File file, gk5 gk5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = mk9Var;
        this.o0 = r81Var;
        this.j0 = j;
        this.p0 = file;
        this.r0 = gk5Var;
    }
}
