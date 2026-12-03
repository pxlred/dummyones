package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kf {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final ie5 b;
    public final Executor c;
    public final jf d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public kf(Context context, ie5 ie5Var) {
        this.a = context.getApplicationContext();
        this.b = ie5Var;
        Executor executorL = l80.L();
        this.c = executorL;
        this.d = new jf(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        executorL.execute(new hf(this, (byte) 1));
    }

    public final void a() {
        AtomicBoolean atomicBoolean = this.e;
        boolean z = atomicBoolean.get();
        boolean z2 = false;
        try {
            Cursor cursorQuery = this.a.getContentResolver().query(g, new String[]{"CarConnectionState"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("CarConnectionState");
                    if (columnIndex != -1 && cursorQuery.moveToNext()) {
                        boolean z3 = cursorQuery.getInt(columnIndex) != 0;
                        cursorQuery.close();
                        z2 = z3;
                    } else {
                        cursorQuery.close();
                    }
                } finally {
                }
            } else if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception unused) {
        }
        atomicBoolean.set(z2);
        if (z == z2 || this.f.get()) {
            return;
        }
        this.b.run();
    }
}
