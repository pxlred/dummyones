package defpackage;

import android.database.sqlite.SQLiteProgram;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class hz2 implements cs8 {
    public final SQLiteProgram X;

    public hz2(SQLiteProgram sQLiteProgram) {
        this.X = sQLiteProgram;
    }

    @Override // defpackage.cs8
    public final void P(int i, byte[] bArr) {
        this.X.bindBlob(i, bArr);
    }

    @Override // defpackage.cs8
    public final void a0(double d, int i) {
        this.X.bindDouble(i, d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.X.close();
    }

    @Override // defpackage.cs8
    public final void g(int i, long j) {
        this.X.bindLong(i, j);
    }

    @Override // defpackage.cs8
    public final void h(int i) {
        this.X.bindNull(i);
    }

    @Override // defpackage.cs8
    public final void i() {
        this.X.clearBindings();
    }

    @Override // defpackage.cs8
    public final void n(int i, String str) {
        str.getClass();
        this.X.bindString(i, str);
    }
}
