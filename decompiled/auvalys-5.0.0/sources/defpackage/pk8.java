package defpackage;

import ai.onnxruntime.R;
import android.util.Log;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pk8 extends vt8 implements v13 {
    public bq i0;
    public ZonedDateTime j0;
    public boolean k0;
    public long l0;
    public long m0;
    public int n0;
    public byte o0;
    public /* synthetic */ Object p0;
    public final /* synthetic */ bq q0;
    public final /* synthetic */ boolean r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk8(bq bqVar, ek1 ek1Var, boolean z) {
        super(2, ek1Var);
        this.q0 = bqVar;
        this.r0 = z;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((pk8) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        pk8 pk8Var = new pk8(this.q0, ek1Var, this.r0);
        pk8Var.p0 = obj;
        return pk8Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0105, code lost:
    
        if (r13 >= r1.atStartOfDay(r2).toInstant().toEpochMilli()) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0194, code lost:
    
        if (r5.q1(r6, r7, r18) != r12) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014c A[Catch: all -> 0x019a, PHI: r1 r6 r9 r13 r15
      0x014c: PHI (r1v18 bq) = (r1v9 bq), (r1v21 bq) binds: [B:45:0x0149, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x014c: PHI (r6v11 long) = (r6v10 long), (r6v15 long) binds: [B:45:0x0149, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x014c: PHI (r9v8 int) = (r9v6 int), (r9v10 int) binds: [B:45:0x0149, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x014c: PHI (r13v3 long) = (r13v2 long), (r13v5 long) binds: [B:45:0x0149, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x014c: PHI (r15v2 java.time.ZonedDateTime) = (r15v1 java.time.ZonedDateTime), (r15v3 java.time.ZonedDateTime) binds: [B:45:0x0149, B:19:0x0048] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x019a, blocks: (B:10:0x0023, B:54:0x0197, B:15:0x0036, B:51:0x0178, B:18:0x0045, B:47:0x014c, B:21:0x0058, B:36:0x00c8, B:42:0x00d7, B:44:0x0107, B:25:0x0067, B:28:0x0079, B:30:0x0089, B:33:0x0097), top: B:66:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0174  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object tg7Var;
        bq bqVar;
        boolean z;
        long jLongValue;
        Object objV;
        long j;
        int i;
        ZonedDateTime zonedDateTimeNow;
        long epochMilli;
        bq bqVar2;
        long j2;
        long epochMilli2;
        bq bqVar3;
        long j3;
        int i2;
        long j4;
        s57 s57Var = s57.E0;
        byte b = this.o0;
        jm1 jm1Var = jm1.X;
        try {
            if (b == 0) {
                x32.R(obj);
                bqVar = this.q0;
                z = this.r0;
                if (((Boolean) bqVar.e.T0(ij1.k)).booleanValue()) {
                    jLongValue = ((Number) bqVar.e.T0(i2a.f)).longValue();
                    f2a f2aVarG = bqVar.a().G();
                    this.p0 = null;
                    this.i0 = bqVar;
                    this.k0 = z;
                    this.l0 = jLongValue;
                    this.o0 = (byte) 2;
                    objV = sd0.V(this, new xu9((byte) 14), f2aVarG.a, true, false);
                    if (objV != jm1Var) {
                        long j5 = jLongValue;
                        bq bqVar4 = bqVar;
                        j = j5;
                        if (((Number) objV).intValue() >= 2) {
                        }
                        if (!z) {
                            LocalDate localDateOfEpochDay = LocalDate.ofEpochDay(Math.floorDiv(System.currentTimeMillis() + TimeZone.getDefault().getOffset(r1), 86400000L));
                            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                            zoneIdSystemDefault.getClass();
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ZoneId zoneIdSystemDefault2 = ZoneId.systemDefault();
                        zoneIdSystemDefault2.getClass();
                        zonedDateTimeNow = ZonedDateTime.now(zoneIdSystemDefault2);
                        zonedDateTimeNow.getClass();
                        epochMilli = zonedDateTimeNow.minusDays(7L).toInstant().toEpochMilli();
                        this.p0 = null;
                        this.i0 = bqVar4;
                        this.j0 = zonedDateTimeNow;
                        this.l0 = j;
                        this.n0 = i;
                        this.m0 = jCurrentTimeMillis;
                        this.o0 = (byte) 3;
                        bqVar2 = bqVar4;
                        j2 = jCurrentTimeMillis;
                        if (s57Var.s(bqVar2, "auto:weekly_most", R.string.you_weekly_most, epochMilli, j2, this) == jm1Var) {
                        }
                    }
                } else {
                    this.p0 = null;
                    this.i0 = null;
                    this.o0 = (byte) 1;
                    if (s57Var.w(bqVar, this) == jm1Var) {
                    }
                    tg7Var = dj9.a;
                }
                return jm1Var;
            }
            if (b == 1) {
                x32.R(obj);
                Object obj2 = ((ug7) obj).X;
            } else {
                if (b == 2) {
                    jLongValue = this.l0;
                    z = this.k0;
                    bqVar = this.i0;
                    x32.R(obj);
                    objV = obj;
                    long j52 = jLongValue;
                    bq bqVar42 = bqVar;
                    j = j52;
                    i = ((Number) objV).intValue() >= 2 ? 1 : 0;
                    if (!z && i == 0) {
                        LocalDate localDateOfEpochDay2 = LocalDate.ofEpochDay(Math.floorDiv(System.currentTimeMillis() + TimeZone.getDefault().getOffset(r1), 86400000L));
                        ZoneId zoneIdSystemDefault3 = ZoneId.systemDefault();
                        zoneIdSystemDefault3.getClass();
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    ZoneId zoneIdSystemDefault22 = ZoneId.systemDefault();
                    zoneIdSystemDefault22.getClass();
                    zonedDateTimeNow = ZonedDateTime.now(zoneIdSystemDefault22);
                    zonedDateTimeNow.getClass();
                    epochMilli = zonedDateTimeNow.minusDays(7L).toInstant().toEpochMilli();
                    this.p0 = null;
                    this.i0 = bqVar42;
                    this.j0 = zonedDateTimeNow;
                    this.l0 = j;
                    this.n0 = i;
                    this.m0 = jCurrentTimeMillis2;
                    this.o0 = (byte) 3;
                    bqVar2 = bqVar42;
                    j2 = jCurrentTimeMillis2;
                    if (s57Var.s(bqVar2, "auto:weekly_most", R.string.you_weekly_most, epochMilli, j2, this) == jm1Var) {
                        epochMilli2 = zonedDateTimeNow.minusMonths(1L).toInstant().toEpochMilli();
                        this.p0 = null;
                        this.i0 = bqVar2;
                        this.j0 = null;
                        this.l0 = j;
                        this.n0 = i;
                        this.m0 = j2;
                        this.o0 = (byte) 4;
                        if (s57Var.s(bqVar2, "auto:monthly_most", R.string.you_monthly_most, epochMilli2, j2, this) != jm1Var) {
                        }
                    }
                    return jm1Var;
                }
                if (b == 3) {
                    long j6 = this.m0;
                    int i3 = this.n0;
                    long j7 = this.l0;
                    ZonedDateTime zonedDateTime = this.j0;
                    bq bqVar5 = this.i0;
                    x32.R(obj);
                    i = i3;
                    j = j7;
                    zonedDateTimeNow = zonedDateTime;
                    bqVar2 = bqVar5;
                    j2 = j6;
                    epochMilli2 = zonedDateTimeNow.minusMonths(1L).toInstant().toEpochMilli();
                    this.p0 = null;
                    this.i0 = bqVar2;
                    this.j0 = null;
                    this.l0 = j;
                    this.n0 = i;
                    this.m0 = j2;
                    this.o0 = (byte) 4;
                    if (s57Var.s(bqVar2, "auto:monthly_most", R.string.you_monthly_most, epochMilli2, j2, this) != jm1Var) {
                        return jm1Var;
                    }
                    bqVar3 = bqVar2;
                    j3 = j2;
                    i2 = i;
                    j4 = j;
                    aj0 aj0Var = bqVar3.e;
                    du6 du6Var = i2a.f;
                    Long l = new Long(j3);
                    this.p0 = null;
                    this.i0 = null;
                    this.j0 = null;
                    this.l0 = j4;
                    this.n0 = i2;
                    this.m0 = j3;
                    this.o0 = (byte) 5;
                } else if (b == 4) {
                    j3 = this.m0;
                    i2 = this.n0;
                    j4 = this.l0;
                    bqVar3 = this.i0;
                    x32.R(obj);
                    aj0 aj0Var2 = bqVar3.e;
                    du6 du6Var2 = i2a.f;
                    Long l2 = new Long(j3);
                    this.p0 = null;
                    this.i0 = null;
                    this.j0 = null;
                    this.l0 = j4;
                    this.n0 = i2;
                    this.m0 = j3;
                    this.o0 = (byte) 5;
                } else {
                    if (b != 5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
            }
            tg7Var = dj9.a;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        Throwable thA = ug7.a(tg7Var);
        if (thA != null) {
            if (thA instanceof CancellationException) {
                throw thA;
            }
            Log.w("Auvalys", "stats playlists failed", thA);
        }
        return new ug7(tg7Var);
    }
}
