package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x04 extends vt8 implements v13 {
    public yc7 i0;
    public v13 j0;
    public List k0;
    public v2a l0;
    public bq m0;
    public Iterator n0;
    public xb8 o0;
    public int p0;
    public int q0;
    public byte r0;
    public /* synthetic */ Object s0;
    public final /* synthetic */ List t0;
    public final /* synthetic */ Context u0;
    public final /* synthetic */ h13 v0;
    public final /* synthetic */ v13 w0;
    public final /* synthetic */ v2a x0;
    public final /* synthetic */ bq y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x04(List list, Context context, h13 h13Var, v13 v13Var, v2a v2aVar, bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.t0 = list;
        this.u0 = context;
        this.v0 = h13Var;
        this.w0 = v13Var;
        this.x0 = v2aVar;
        this.y0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((x04) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        x04 x04Var = new x04(this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, ek1Var);
        x04Var.s0 = obj;
        return x04Var;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:72:0x0149
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0160  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0146 -> B:53:0x0149). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object q(java.lang.Object r37) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x04.q(java.lang.Object):java.lang.Object");
    }
}
