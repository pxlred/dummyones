package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qc3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public long j0;
    public byte k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ bq m0;
    public Object n0;
    public Object o0;
    public Object p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc3(bq bqVar, r81 r81Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = bqVar;
        this.p0 = r81Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((qc3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.m0;
        switch (b) {
            case 0:
                qc3 qc3Var = new qc3(bqVar, (r81) this.p0, ek1Var);
                qc3Var.l0 = obj;
                return qc3Var;
            default:
                qc3 qc3Var2 = new qc3(bqVar, ek1Var);
                qc3Var2.l0 = obj;
                return qc3Var2;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:176:0x0034
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x007c: MOVE (r15 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]) (LINE:125), block:B:24:0x007b */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0082: MOVE (r15 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]) (LINE:131), block:B:26:0x0081 */
    /* JADX WARN: Removed duplicated region for block: B:151:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x035e A[LOOP:1: B:153:0x0358->B:155:0x035e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0389 A[LOOP:2: B:157:0x0383->B:159:0x0389, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03b6 A[LOOP:3: B:161:0x03b0->B:163:0x03b6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0174  */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0174 -> B:190:0x0175). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x019f -> B:10:0x0034). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x01c2 -> B:10:0x0034). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object q(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc3.q(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc3(bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = bqVar;
    }
}
