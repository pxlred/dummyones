package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fz2 extends SQLiteOpenHelper {
    public static final /* synthetic */ int k0 = 0;
    public final Context X;
    public final or1 Y;
    public final jd1 Z;
    public boolean h0;
    public final bw6 i0;
    public boolean j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz2(Context context, String str, final or1 or1Var, final jd1 jd1Var) {
        String string;
        super(context, str, null, jd1Var.Y, new DatabaseErrorHandler() { // from class: cz2
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = fz2.k0;
                sQLiteDatabase.getClass();
                or1 or1Var2 = or1Var;
                bz2 bz2Var = (bz2) or1Var2.Y;
                if (bz2Var == null || !bz2Var.X.equals(sQLiteDatabase)) {
                    bz2Var = new bz2(sQLiteDatabase);
                    or1Var2.Y = bz2Var;
                }
                SQLiteDatabase sQLiteDatabase2 = bz2Var.X;
                jd1Var.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + bz2Var + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        jd1.j(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                obj.getClass();
                                jd1.j((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                jd1.j(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    bz2Var.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            }
        });
        context.getClass();
        jd1Var.getClass();
        this.X = context;
        this.Y = or1Var;
        this.Z = jd1Var;
        if (str == null) {
            string = UUID.randomUUID().toString();
            string.getClass();
        } else {
            string = str;
        }
        this.i0 = new bw6(string, context.getCacheDir(), false);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() throws IOException {
        bw6 bw6Var = this.i0;
        try {
            bw6Var.a(bw6Var.a);
            super.close();
            this.Y.Y = null;
            this.j0 = false;
        } finally {
            bw6Var.b();
        }
    }

    public final bz2 d(boolean z) throws IOException {
        bw6 bw6Var = this.i0;
        try {
            bw6Var.a((this.j0 || getDatabaseName() == null) ? false : true);
            this.h0 = false;
            SQLiteDatabase sQLiteDatabaseL = l(z);
            if (!this.h0) {
                bz2 bz2VarJ = j(sQLiteDatabaseL);
                bw6Var.b();
                return bz2VarJ;
            }
            close();
            bz2 bz2VarD = d(z);
            bw6Var.b();
            return bz2VarD;
        } catch (Throwable th) {
            bw6Var.b();
            throw th;
        }
    }

    public final bz2 j(SQLiteDatabase sQLiteDatabase) {
        or1 or1Var = this.Y;
        bz2 bz2Var = (bz2) or1Var.Y;
        if (bz2Var != null && bz2Var.X.equals(sQLiteDatabase)) {
            return bz2Var;
        }
        bz2 bz2Var2 = new bz2(sQLiteDatabase);
        or1Var.Y = bz2Var2;
        return bz2Var2;
    }

    public final SQLiteDatabase l(boolean z) throws Throwable {
        SQLiteDatabase readableDatabase;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.j0;
        if (databaseName != null && !z2 && (parentFile = this.X.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase2 = getReadableDatabase();
            readableDatabase2.getClass();
            return readableDatabase2;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z) {
                    readableDatabase = getWritableDatabase();
                    readableDatabase.getClass();
                } else {
                    readableDatabase = getReadableDatabase();
                    readableDatabase.getClass();
                }
                return readableDatabase;
            } catch (Throwable th) {
                th = th;
                if (th instanceof dz2) {
                    dz2 dz2Var = (dz2) th;
                    int iOrdinal = dz2Var.X.ordinal();
                    th = dz2Var.Y;
                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                        throw th;
                    }
                    if (iOrdinal != 4) {
                        k91.d();
                        return null;
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                throw th;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z = this.h0;
        jd1 jd1Var = this.Z;
        if (!z && jd1Var.Y != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            j(sQLiteDatabase);
            jd1Var.getClass();
        } catch (Throwable th) {
            throw new dz2(ez2.X, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            ((ro2) this.Z.Z).p(new as8(j(sQLiteDatabase)));
        } catch (Throwable th) {
            throw new dz2(ez2.Y, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.h0 = true;
        try {
            this.Z.r(j(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new dz2(ez2.h0, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.h0) {
            try {
                jd1 jd1Var = this.Z;
                bz2 bz2VarJ = j(sQLiteDatabase);
                ro2 ro2Var = (ro2) jd1Var.Z;
                ro2Var.r(new as8(bz2VarJ));
                ro2Var.i = bz2VarJ;
            } catch (Throwable th) {
                throw new dz2(ez2.i0, th);
            }
        }
        this.j0 = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.h0 = true;
        try {
            this.Z.r(j(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new dz2(ez2.Z, th);
        }
    }
}
