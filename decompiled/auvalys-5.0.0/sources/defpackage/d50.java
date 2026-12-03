package defpackage;

import com.auvalys.music.core.db.AuvalysDatabase_Impl;
import java.util.ListIterator;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d50 extends vj7 {
    public final /* synthetic */ AuvalysDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d50(AuvalysDatabase_Impl auvalysDatabase_Impl) {
        super("06f0388a91c2b8e3da043103087404c2", 1, "7bb5a4f8ce441c46ac90ee8904c268b9");
        this.d = auvalysDatabase_Impl;
    }

    @Override // defpackage.vj7
    public final void d(pm7 pm7Var) {
        pm7Var.getClass();
        gu3 gu3VarE = this.d.e();
        ao aoVar = gu3VarE.b;
        aoVar.getClass();
        rm7 rm7VarZ0 = pm7Var.z0("PRAGMA query_only");
        try {
            rm7VarZ0.u0();
            boolean zF = rm7VarZ0.F();
            r55.D(rm7VarZ0, null);
            if (!zF) {
                w02.Q(pm7Var, "PRAGMA temp_store = MEMORY");
                w02.Q(pm7Var, "PRAGMA recursive_triggers = 1");
                w02.Q(pm7Var, "DROP TABLE IF EXISTS room_table_modification_log");
                if (aoVar.a) {
                    w02.Q(pm7Var, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    w02.Q(pm7Var, zp8.L("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                }
                px5 px5Var = (px5) aoVar.h;
                ReentrantLock reentrantLock = px5Var.a;
                reentrantLock.lock();
                try {
                    px5Var.d = true;
                } finally {
                    reentrantLock.unlock();
                }
            }
            synchronized (gu3VarE.h) {
            }
        } finally {
        }
    }

    @Override // defpackage.vj7
    public final void f(pm7 pm7Var) {
        pm7Var.getClass();
        jk4 jk4VarI = r55.I();
        rm7 rm7VarZ0 = pm7Var.z0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (rm7VarZ0.u0()) {
            try {
                jk4VarI.add(rm7VarZ0.X(0));
            } finally {
            }
        }
        r55.D(rm7VarZ0, null);
        ListIterator listIterator = r55.A(jk4VarI).listIterator(0);
        while (true) {
            pb3 pb3Var = (pb3) listIterator;
            if (!pb3Var.hasNext()) {
                return;
            }
            String str = (String) pb3Var.next();
            if (zp8.N(str, "room_fts_content_sync_", false)) {
                w02.Q(pm7Var, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }
}
