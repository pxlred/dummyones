package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import java.io.Closeable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bz2 implements Closeable {
    public static final String[] Y = new String[0];
    public static final g84 Z;
    public static final g84 h0;
    public final SQLiteDatabase X;

    static {
        dh2 dh2Var = new dh2((byte) 11);
        fc4 fc4Var = fc4.X;
        Z = q42.I(fc4Var, dh2Var);
        h0 = q42.I(fc4Var, new dh2((byte) 12));
    }

    public bz2(SQLiteDatabase sQLiteDatabase) {
        this.X = sQLiteDatabase;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.X.close();
    }

    public final void d() {
        this.X.beginTransaction();
    }

    public final boolean i0() {
        return this.X.inTransaction();
    }

    public final boolean isOpen() {
        return this.X.isOpen();
    }

    public final void j() {
        this.X.beginTransactionNonExclusive();
    }

    public final void l() {
        this.X.endTransaction();
    }

    public final int p() {
        return this.X.getVersion();
    }

    public final Cursor s(ds8 ds8Var) {
        final qj qjVar = new qj((Object) ds8Var, (byte) 2);
        Cursor cursorRawQueryWithFactory = this.X.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: az2
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return (Cursor) qjVar.j(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, ds8Var.B(), Y, null);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    public final Cursor w(String str) {
        return s(new ka4(str, null, (byte) 17));
    }

    public final void y() {
        this.X.setTransactionSuccessful();
    }
}
