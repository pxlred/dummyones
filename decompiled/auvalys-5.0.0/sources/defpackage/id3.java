package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class id3 {
    public final lj7 a;
    public final e6 b = new e6((byte) 17);
    public final e6 c = new e6((byte) 18);

    public id3(lj7 lj7Var) {
        this.a = lj7Var;
    }

    public final Object a(ArrayList arrayList, fk1 fk1Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM artist WHERE id IN (");
        op8.c(arrayList.size(), sb);
        sb.append(")");
        return sd0.V(fk1Var, new ed3(sb.toString(), arrayList, (byte) 0), this.a, true, false);
    }

    public final Object b(int i, fk1 fk1Var) {
        return sd0.V(fk1Var, new hd3(i, (byte) 0), this.a, true, false);
    }

    public final Object c(final long j, final int i, fk1 fk1Var) {
        return sd0.V(fk1Var, new h13() { // from class: dd3
            @Override // defpackage.h13
            public final Object b(Object obj) throws Exception {
                long j2 = j;
                short s = i;
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0("SELECT songId, SUM(playedMs) AS ms FROM play_event WHERE startedAt >= ? GROUP BY songId ORDER BY ms DESC LIMIT ?");
                try {
                    rm7VarZ0.g(1, j2);
                    rm7VarZ0.g(2, s);
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList.add(new ld8(rm7VarZ0.X(0), rm7VarZ0.getLong(1)));
                    }
                    return arrayList;
                } finally {
                    rm7VarZ0.close();
                }
            }
        }, this.a, true, false);
    }

    public final Object d(List list, fk1 fk1Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM song WHERE id IN (");
        return sd0.V(fk1Var, new z5(fo0.q(list, sb, ")"), list, (byte) 7), this.a, true, false);
    }
}
