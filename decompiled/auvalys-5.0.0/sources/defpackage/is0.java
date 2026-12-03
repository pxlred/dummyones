package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class is0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 2;
    public byte j0;
    public Object k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public /* synthetic */ Object o0;
    public Object p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is0(bq bqVar, pj8 pj8Var, String str, String str2, pk6 pk6Var, j06 j06Var, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = bqVar;
        this.l0 = pj8Var;
        this.n0 = str;
        this.o0 = str2;
        this.p0 = pk6Var;
        this.q0 = j06Var;
        this.r0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((is0) o((ek1) obj2, (ev9) obj)).q(dj9Var);
            case 1:
                return ((is0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((is0) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                ((is0) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1.X;
            default:
                return ((is0) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.r0;
        Object obj3 = this.q0;
        switch (b) {
            case 0:
                is0 is0Var = new is0((ot8) this.o0, (zq5) obj3, (zq5) obj2, ek1Var);
                is0Var.k0 = obj;
                return is0Var;
            case 1:
                is0 is0Var2 = new is0((nt8) this.n0, (cp0) this.o0, (sm3) this.p0, (ev9) obj3, (AtomicBoolean) obj2, (pj8) this.l0, ek1Var);
                is0Var2.k0 = obj;
                return is0Var2;
            case 2:
                bq bqVar = (bq) obj2;
                is0 is0Var3 = new is0(bqVar, ek1Var, (Context) obj3, (List) this.p0);
                is0Var3.o0 = obj;
                return is0Var3;
            case 3:
                return new is0((th6) this.n0, (zq5) obj3, (u45) this.o0, (zq5) obj2, (zq5) this.p0, (zq5) this.k0, ek1Var);
            default:
                is0 is0Var4 = new is0((bq) this.m0, (pj8) this.l0, (String) this.n0, (String) this.o0, (pk6) this.p0, (j06) obj3, (Context) obj2, ek1Var);
                is0Var4.k0 = obj;
                return is0Var4;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:99:0x025c, B:102:0x0270], limit reached: 220 */
    /* JADX WARN: Removed duplicated region for block: B:106:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f9 A[Catch: all -> 0x023b, TRY_LEAVE, TryCatch #5 {all -> 0x023b, blocks: (B:122:0x02f3, B:124:0x02f9, B:95:0x0246, B:97:0x024c, B:99:0x025c, B:121:0x02ec, B:89:0x0237, B:94:0x0241), top: B:218:0x01e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03ca A[Catch: all -> 0x0396, CancellationException -> 0x0399, TRY_ENTER, TryCatch #3 {CancellationException -> 0x0399, blocks: (B:154:0x03ca, B:157:0x03d7, B:159:0x03df, B:162:0x03ee, B:165:0x0405, B:137:0x0371, B:145:0x039c, B:146:0x03a0, B:147:0x03a4), top: B:213:0x035b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03df A[Catch: all -> 0x0396, CancellationException -> 0x0399, TryCatch #3 {CancellationException -> 0x0399, blocks: (B:154:0x03ca, B:157:0x03d7, B:159:0x03df, B:162:0x03ee, B:165:0x0405, B:137:0x0371, B:145:0x039c, B:146:0x03a0, B:147:0x03a4), top: B:213:0x035b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03ee A[Catch: all -> 0x0396, CancellationException -> 0x0399, TryCatch #3 {CancellationException -> 0x0399, blocks: (B:154:0x03ca, B:157:0x03d7, B:159:0x03df, B:162:0x03ee, B:165:0x0405, B:137:0x0371, B:145:0x039c, B:146:0x03a0, B:147:0x03a4), top: B:213:0x035b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0405 A[Catch: all -> 0x0396, CancellationException -> 0x0399, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0399, blocks: (B:154:0x03ca, B:157:0x03d7, B:159:0x03df, B:162:0x03ee, B:165:0x0405, B:137:0x0371, B:145:0x039c, B:146:0x03a0, B:147:0x03a4), top: B:213:0x035b, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:236:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024c A[Catch: all -> 0x023b, TryCatch #5 {all -> 0x023b, blocks: (B:122:0x02f3, B:124:0x02f9, B:95:0x0246, B:97:0x024c, B:99:0x025c, B:121:0x02ec, B:89:0x0237, B:94:0x0241), top: B:218:0x01e0 }] */
    /* JADX WARN: Type inference failed for: r6v12, types: [pj8] */
    /* JADX WARN: Type inference failed for: r6v14, types: [pj8] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0296 -> B:120:0x02e9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x029f -> B:120:0x02e9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x02bd -> B:116:0x02c0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x02ec -> B:122:0x02f3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:172:0x0436 -> B:152:0x03c4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:207:0x0559 -> B:208:0x055e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x019b -> B:52:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01ad -> B:52:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01bf -> B:52:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x01cd -> B:52:0x0128). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object q(java.lang.Object r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is0.q(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is0(bq bqVar, ek1 ek1Var, Context context, List list) {
        super(2, ek1Var);
        this.p0 = list;
        this.q0 = context;
        this.r0 = bqVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is0(th6 th6Var, zq5 zq5Var, u45 u45Var, zq5 zq5Var2, zq5 zq5Var3, zq5 zq5Var4, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = th6Var;
        this.q0 = zq5Var;
        this.o0 = u45Var;
        this.r0 = zq5Var2;
        this.p0 = zq5Var3;
        this.k0 = zq5Var4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is0(nt8 nt8Var, cp0 cp0Var, sm3 sm3Var, ev9 ev9Var, AtomicBoolean atomicBoolean, pj8 pj8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = nt8Var;
        this.o0 = cp0Var;
        this.p0 = sm3Var;
        this.q0 = ev9Var;
        this.r0 = atomicBoolean;
        this.l0 = pj8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is0(ot8 ot8Var, zq5 zq5Var, zq5 zq5Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.o0 = ot8Var;
        this.q0 = zq5Var;
        this.r0 = zq5Var2;
    }
}
