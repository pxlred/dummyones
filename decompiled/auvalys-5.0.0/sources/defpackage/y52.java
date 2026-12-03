package defpackage;

import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class y52 extends vt8 implements h13 {
    public Map i0;
    public l52 j0;
    public Iterator k0;
    public long l0;
    public int m0;
    public boolean n0;
    public final /* synthetic */ List o0;
    public final /* synthetic */ LinkedHashMap p0;
    public final /* synthetic */ l52 q0;
    public final /* synthetic */ long r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y52(List list, LinkedHashMap linkedHashMap, l52 l52Var, long j, ek1 ek1Var) {
        super(1, ek1Var);
        this.o0 = list;
        this.p0 = linkedHashMap;
        this.q0 = l52Var;
        this.r0 = j;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        l52 l52Var = this.q0;
        long j = this.r0;
        return new y52(this.o0, this.p0, l52Var, j, (ek1) obj).q(dj9.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008e, code lost:
    
        if (r11.length() == r9.d) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009c, code lost:
    
        if (r11.equals("QUEUED") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a7, code lost:
    
        if (r11.equals("RUNNING") != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a9, code lost:
    
        r4 = r10;
        r3 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:30:0x0077, B:35:0x0091], limit reached: 52 */
    /* JADX WARN: Path cross not found for [B:35:0x0091, B:18:0x0056], limit reached: 52 */
    /* JADX WARN: Path cross not found for [B:36:0x0094, B:22:0x0064], limit reached: 52 */
    /* JADX WARN: Path cross not found for [B:39:0x009f, B:20:0x005f], limit reached: 52 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00a9 -> B:51:0x010c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00fe -> B:50:0x0105). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        int i;
        Map map;
        long j;
        Iterator it;
        l52 l52Var;
        Object objF;
        jm1 jm1Var;
        boolean z = this.n0;
        Throwable th = null;
        if (!z) {
            x32.R(obj);
            Iterator it2 = this.o0.iterator();
            i = 0;
            map = this.p0;
            l52 l52Var2 = this.q0;
            j = this.r0;
            it = it2;
            l52Var = l52Var2;
            if (it.hasNext()) {
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i2 = this.m0;
            long j2 = this.l0;
            it = this.k0;
            l52 l52Var3 = this.j0;
            Map map2 = this.i0;
            x32.R(obj);
            Throwable th2 = null;
            boolean z2 = true;
            long j3 = j2;
            i = i2;
            l52Var = l52Var3;
            map = map2;
            j = j3;
            th = th2;
            if (it.hasNext()) {
                Object next = it.next();
                int i3 = i + 1;
                if (i < 0) {
                    Throwable th3 = th;
                    r55.l0();
                    throw th3;
                }
                String str = (String) next;
                m62 m62Var = (m62) map.get(str);
                String str2 = m62Var != null ? m62Var.b : th;
                if (str2 != 0) {
                    int iHashCode = str2.hashCode();
                    if (iHashCode == -2026200673) {
                        th2 = th;
                    } else if (iHashCode == -1895367309) {
                        th2 = th;
                    } else if (iHashCode == 2104194 && str2.equals("DONE") && m62Var.i != null) {
                        File file = new File(m62Var.i);
                        if (file.exists()) {
                            th2 = th;
                        }
                        l62.c.remove(str);
                        m62 m62VarA = m62.a(m62Var != null ? new m62(str, "QUEUED", 0L, 0L, null, 0L, null, null, null, null) : m62Var, "QUEUED", 0L, 0L, null, j + i, null, null, null, null, 797);
                        this.i0 = map;
                        this.j0 = l52Var;
                        this.k0 = it;
                        this.l0 = j;
                        this.m0 = i3;
                        z2 = true;
                        this.n0 = true;
                        objF = l52Var.f(m62VarA, this);
                        jm1Var = jm1.X;
                        if (objF != jm1Var) {
                            return jm1Var;
                        }
                        map2 = map;
                        j2 = j;
                        l52Var3 = l52Var;
                        i2 = i3;
                        long j32 = j2;
                        i = i2;
                        l52Var = l52Var3;
                        map = map2;
                        j = j32;
                        th = th2;
                        if (it.hasNext()) {
                            return dj9.a;
                        }
                    }
                }
                th2 = th;
                l62.c.remove(str);
                m62 m62VarA2 = m62.a(m62Var != null ? new m62(str, "QUEUED", 0L, 0L, null, 0L, null, null, null, null) : m62Var, "QUEUED", 0L, 0L, null, j + i, null, null, null, null, 797);
                this.i0 = map;
                this.j0 = l52Var;
                this.k0 = it;
                this.l0 = j;
                this.m0 = i3;
                z2 = true;
                this.n0 = true;
                objF = l52Var.f(m62VarA2, this);
                jm1Var = jm1.X;
                if (objF != jm1Var) {
                }
            }
        }
    }
}
