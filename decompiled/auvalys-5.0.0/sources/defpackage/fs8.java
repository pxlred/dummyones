package defpackage;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fs8 extends hs8 {
    public final /* synthetic */ byte h0 = 1;
    public final Object i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs8(bz2 bz2Var, String str) throws SQLException {
        super(bz2Var, str);
        bz2Var.getClass();
        str.getClass();
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = bz2Var.X.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        this.i0 = new iz2(sQLiteStatementCompileStatement);
    }

    @Override // defpackage.rm7
    public final void C(int i, String str) {
        byte b = this.h0;
        Object obj = this.i0;
        switch (b) {
            case 0:
                str.getClass();
                ((gs8) obj).C(i, str);
                return;
            case 1:
                str.getClass();
                d();
                ((iz2) obj).n(i, str);
                return;
            default:
                str.getClass();
                d();
                w02.B0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.rm7
    public boolean F() {
        switch (this.h0) {
            case 0:
                return ((gs8) this.i0).F();
            default:
                return super.F();
        }
    }

    @Override // defpackage.rm7
    public final void I(double d) {
        byte b = this.h0;
        Object obj = this.i0;
        switch (b) {
            case 0:
                ((gs8) obj).I(d);
                return;
            case 1:
                d();
                ((iz2) obj).a0(d, 7);
                return;
            default:
                d();
                w02.B0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.rm7
    public final String X(int i) {
        switch (this.h0) {
            case 0:
                return ((gs8) this.i0).X(i);
            case 1:
                d();
                w02.B0(21, "no row");
                throw null;
            default:
                d();
                w02.B0(21, "no row");
                throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.h0;
        Object obj = this.i0;
        switch (b) {
            case 0:
                ((gs8) obj).close();
                break;
            case 1:
                ((iz2) obj).close();
                this.Z = true;
                break;
            default:
                this.Z = true;
                break;
        }
    }

    @Override // defpackage.rm7
    public final void g(int i, long j) {
        byte b = this.h0;
        Object obj = this.i0;
        switch (b) {
            case 0:
                ((gs8) obj).g(i, j);
                return;
            case 1:
                d();
                ((iz2) obj).g(i, j);
                return;
            default:
                d();
                w02.B0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.rm7
    public final int getColumnCount() {
        switch (this.h0) {
            case 0:
                break;
            case 1:
                d();
                break;
            default:
                d();
                break;
        }
        return 0;
    }

    @Override // defpackage.rm7
    public final String getColumnName(int i) {
        switch (this.h0) {
            case 0:
                return ((gs8) this.i0).getColumnName(i);
            case 1:
                d();
                w02.B0(21, "no row");
                throw null;
            default:
                d();
                w02.B0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.rm7
    public final double getDouble(int i) {
        switch (this.h0) {
            case 0:
                return ((gs8) this.i0).getDouble(i);
            case 1:
                d();
                w02.B0(21, "no row");
                throw null;
            default:
                d();
                w02.B0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.rm7
    public final long getLong(int i) {
        switch (this.h0) {
            case 0:
                return ((gs8) this.i0).getLong(i);
            case 1:
                d();
                w02.B0(21, "no row");
                throw null;
            default:
                d();
                w02.B0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.rm7
    public final void h(int i) {
        byte b = this.h0;
        Object obj = this.i0;
        switch (b) {
            case 0:
                ((gs8) obj).h(i);
                return;
            case 1:
                d();
                ((iz2) obj).h(i);
                return;
            default:
                d();
                w02.B0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.hs8, defpackage.rm7
    public void i() {
        byte b = this.h0;
        Object obj = this.i0;
        switch (b) {
            case 0:
                ((gs8) obj).i();
                break;
            case 1:
                d();
                ((iz2) obj).i();
                break;
            default:
                super.i();
                break;
        }
    }

    @Override // defpackage.rm7
    public final boolean isNull(int i) {
        switch (this.h0) {
            case 0:
                return ((gs8) this.i0).isNull(i);
            case 1:
                d();
                w02.B0(21, "no row");
                throw null;
            default:
                d();
                w02.B0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.hs8, defpackage.rm7
    public void reset() {
        switch (this.h0) {
            case 0:
                ((gs8) this.i0).reset();
                break;
            default:
                super.reset();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    @Override // defpackage.rm7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u0() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        byte b = this.h0;
        bz2 bz2Var = this.X;
        Object obj = this.i0;
        switch (b) {
            case 0:
                gs8 gs8Var = (gs8) obj;
                boolean zU0 = gs8Var.u0();
                if (!gs8Var.X(0).equalsIgnoreCase("wal")) {
                    bz2Var.X.disableWriteAheadLogging();
                    break;
                } else {
                    bz2Var.X.enableWriteAheadLogging();
                    break;
                }
            case 1:
                d();
                ((iz2) obj).Y.execute();
                break;
            default:
                int iOrdinal = ((es8) obj).ordinal();
                if (iOrdinal == 0) {
                    bz2Var.y();
                    bz2Var.l();
                    break;
                } else if (iOrdinal == 1) {
                    bz2Var.l();
                    break;
                } else if (iOrdinal == 2) {
                    bz2Var.d();
                    break;
                } else if (iOrdinal == 3) {
                    bz2Var.j();
                    break;
                } else if (iOrdinal != 4) {
                    k91.d();
                    break;
                } else {
                    SQLiteDatabase sQLiteDatabase = bz2Var.X;
                    g84 g84Var = bz2.h0;
                    if (((Method) g84Var.getValue()) != null) {
                        g84 g84Var2 = bz2.Z;
                        if (((Method) g84Var2.getValue()) == null) {
                            bz2Var.d();
                            break;
                        } else {
                            Method method = (Method) g84Var.getValue();
                            method.getClass();
                            Method method2 = (Method) g84Var2.getValue();
                            method2.getClass();
                            Object objInvoke = method2.invoke(sQLiteDatabase, null);
                            if (objInvoke == null) {
                                qi0.p("Required value was null.");
                                break;
                            } else {
                                method.invoke(objInvoke, 0, null, 0, null);
                                break;
                            }
                        }
                    }
                }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs8(bz2 bz2Var, String str, es8 es8Var) {
        super(bz2Var, str);
        bz2Var.getClass();
        str.getClass();
        this.i0 = es8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs8(bz2 bz2Var, String str, gs8 gs8Var) {
        super(bz2Var, str);
        bz2Var.getClass();
        str.getClass();
        this.i0 = gs8Var;
    }
}
