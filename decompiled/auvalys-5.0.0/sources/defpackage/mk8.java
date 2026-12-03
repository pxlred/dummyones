package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mk8 extends vt8 implements h13 {
    public byte i0;
    public final /* synthetic */ List j0;
    public final /* synthetic */ AuvalysDatabase k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ bq m0;
    public final /* synthetic */ int n0;
    public final /* synthetic */ long o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk8(List list, AuvalysDatabase auvalysDatabase, String str, bq bqVar, int i, long j, ek1 ek1Var) {
        super(1, ek1Var);
        this.j0 = list;
        this.k0 = auvalysDatabase;
        this.l0 = str;
        this.m0 = bqVar;
        this.n0 = i;
        this.o0 = j;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        int i = this.n0;
        long j = this.o0;
        return new mk8(this.j0, this.k0, this.l0, this.m0, i, j, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7 A[PHI: r25
      0x00c7: PHI (r25v1 java.lang.Throwable) = (r25v0 java.lang.Throwable), (r25v2 java.lang.Throwable) binds: [B:38:0x00c4, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5 A[PHI: r25
      0x00d5: PHI (r25v3 java.lang.Throwable) = (r25v1 java.lang.Throwable), (r25v4 java.lang.Throwable) binds: [B:41:0x00d2, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011a A[RETURN] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object objF;
        tj6 tj6VarW;
        tj6 tj6VarW2;
        fk6 fk6Var;
        Throwable th;
        tj6 tj6VarW3;
        tj6 tj6VarW4;
        ArrayList arrayList;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        List list = this.j0;
        String str = this.l0;
        AuvalysDatabase auvalysDatabase = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                x32.R(obj);
                if (list.isEmpty()) {
                    tj6 tj6VarW5 = auvalysDatabase.w();
                    this.i0 = (byte) 1;
                    if (tj6VarW5.b(str, this) != jm1Var) {
                        tj6VarW = auvalysDatabase.w();
                        this.i0 = (byte) 2;
                        if (tj6VarW.d(str, this) != jm1Var) {
                            return dj9Var;
                        }
                    }
                } else {
                    tj6 tj6VarW6 = auvalysDatabase.w();
                    this.i0 = (byte) 3;
                    objF = tj6VarW6.f(str, this);
                    if (objF != jm1Var) {
                        fk6 fk6Var2 = (fk6) objF;
                        tj6VarW2 = auvalysDatabase.w();
                        String string = this.m0.a.getString(this.n0);
                        string.getClass();
                        String str2 = ((kd8) i81.J0(list)).a.h;
                        boolean z = fk6Var2 == null ? fk6Var2.g : false;
                        th = null;
                        long j = this.o0;
                        fk6Var = new fk6(this.l0, string, null, str2, null, false, z, fk6Var2 == null ? fk6Var2.h : j, fk6Var2 == null ? fk6Var2.i : j, null, null, 1556);
                        this.i0 = (byte) 4;
                        if (tj6VarW2.l(fk6Var, this) != jm1Var) {
                            tj6VarW3 = auvalysDatabase.w();
                            this.i0 = (byte) 5;
                            if (tj6VarW3.b(str, this) != jm1Var) {
                                tj6VarW4 = auvalysDatabase.w();
                                arrayList = new ArrayList(j81.r0(list, 10));
                                int i = 0;
                                for (Object obj2 : list) {
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        r55.l0();
                                        throw th;
                                    }
                                    arrayList.add(new jm6(i, this.o0, this.l0, ((kd8) obj2).a.a, null));
                                    i = i2;
                                }
                                this.i0 = (byte) 6;
                                if (tj6VarW4.g(arrayList, this) != jm1Var) {
                                }
                            }
                        }
                    }
                }
                return jm1Var;
            case 1:
                x32.R(obj);
                tj6VarW = auvalysDatabase.w();
                this.i0 = (byte) 2;
                if (tj6VarW.d(str, this) != jm1Var) {
                    return jm1Var;
                }
                break;
            case 2:
                x32.R(obj);
                return dj9Var;
            case 3:
                x32.R(obj);
                objF = obj;
                fk6 fk6Var22 = (fk6) objF;
                tj6VarW2 = auvalysDatabase.w();
                String string2 = this.m0.a.getString(this.n0);
                string2.getClass();
                String str22 = ((kd8) i81.J0(list)).a.h;
                if (fk6Var22 == null) {
                }
                th = null;
                long j2 = this.o0;
                fk6Var = new fk6(this.l0, string2, null, str22, null, false, z, fk6Var22 == null ? fk6Var22.h : j2, fk6Var22 == null ? fk6Var22.i : j2, null, null, 1556);
                this.i0 = (byte) 4;
                if (tj6VarW2.l(fk6Var, this) != jm1Var) {
                }
                return jm1Var;
            case 4:
                x32.R(obj);
                th = null;
                tj6VarW3 = auvalysDatabase.w();
                this.i0 = (byte) 5;
                if (tj6VarW3.b(str, this) != jm1Var) {
                }
                return jm1Var;
            case 5:
                x32.R(obj);
                th = null;
                tj6VarW4 = auvalysDatabase.w();
                arrayList = new ArrayList(j81.r0(list, 10));
                int i3 = 0;
                while (r3.hasNext()) {
                }
                this.i0 = (byte) 6;
                if (tj6VarW4.g(arrayList, this) != jm1Var) {
                }
                break;
            case 6:
                x32.R(obj);
                return dj9Var;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
