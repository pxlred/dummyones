package androidx.sqlite.driver;

import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.framework.FrameworkSQLiteDatabase;
import androidx.sqlite.driver.SupportSQLiteStatement;
import io.ktor.util.date.GMTDateParser;
import java.io.IOException;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class SupportSQLiteConnection implements SQLiteConnection {
    public final FrameworkSQLiteDatabase db;

    public SupportSQLiteConnection(FrameworkSQLiteDatabase frameworkSQLiteDatabase) {
        frameworkSQLiteDatabase.getClass();
        this.db = frameworkSQLiteDatabase;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.db.close();
    }

    @Override // androidx.sqlite.SQLiteConnection
    public final boolean inTransaction() {
        return this.db.inTransaction();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ca  */
    @Override // androidx.sqlite.SQLiteConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SQLiteStatement prepare(String str) {
        SupportSQLiteStatement$Companion$TransactionOperation supportSQLiteStatement$Companion$TransactionOperation;
        int i;
        str.getClass();
        FrameworkSQLiteDatabase frameworkSQLiteDatabase = this.db;
        SupportSQLiteStatement$Companion$SpecialOperation$JournalModeOperation supportSQLiteStatement$Companion$SpecialOperation$JournalModeOperation = null;
        if (!frameworkSQLiteDatabase.isOpen()) {
            SQLite.throwSQLiteException(21, "connection is closed");
            throw null;
        }
        String upperCase = StringsKt.trim(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int length = upperCase.length() - 2;
        int i2 = -1;
        if (length >= 0) {
            int iIndexOf$default = 0;
            loop0: while (iIndexOf$default < length) {
                char cCharAt = upperCase.charAt(iIndexOf$default);
                if (Intrinsics.compare((int) cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iIndexOf$default2 = iIndexOf$default + 1;
                            if (upperCase.charAt(iIndexOf$default2) == '*') {
                                do {
                                    iIndexOf$default2 = StringsKt.indexOf$default(upperCase, GMTDateParser.ANY, iIndexOf$default2 + 1, 4);
                                    if (iIndexOf$default2 >= 0) {
                                        i = iIndexOf$default2 + 1;
                                        if (i >= length) {
                                            break;
                                        }
                                    } else {
                                        break loop0;
                                    }
                                } while (upperCase.charAt(i) != '/');
                                iIndexOf$default = iIndexOf$default2 + 2;
                            }
                        }
                        i2 = iIndexOf$default;
                        break;
                    }
                    if (upperCase.charAt(iIndexOf$default + 1) == '-') {
                        iIndexOf$default = StringsKt.indexOf$default(upperCase, '\n', iIndexOf$default + 2, 4);
                        if (iIndexOf$default < 0) {
                            break;
                        }
                    } else {
                        i2 = iIndexOf$default;
                        break;
                    }
                }
                iIndexOf$default++;
            }
        }
        String strSubstring = (i2 < 0 || i2 > upperCase.length()) ? null : upperCase.substring(i2, Math.min(i2 + 3, upperCase.length()));
        if (strSubstring == null) {
            return new SupportSQLiteStatement.OtherSQLiteStatement(frameworkSQLiteDatabase, str);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    supportSQLiteStatement$Companion$TransactionOperation = null;
                    break;
                } else if (!StringsKt.contains(upperCase, "EXCLUSIVE", false)) {
                    if (!StringsKt.contains(upperCase, "IMMEDIATE", false)) {
                        supportSQLiteStatement$Companion$TransactionOperation = SupportSQLiteStatement$Companion$TransactionOperation.BEGIN_DEFERRED;
                        break;
                    } else {
                        supportSQLiteStatement$Companion$TransactionOperation = SupportSQLiteStatement$Companion$TransactionOperation.BEGIN_IMMEDIATE;
                        break;
                    }
                } else {
                    supportSQLiteStatement$Companion$TransactionOperation = SupportSQLiteStatement$Companion$TransactionOperation.BEGIN_EXCLUSIVE;
                    break;
                }
            case 66913:
                if (strSubstring.equals("COM")) {
                    supportSQLiteStatement$Companion$TransactionOperation = SupportSQLiteStatement$Companion$TransactionOperation.END;
                    break;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                }
                break;
            case 81327:
                if (strSubstring.equals("ROL") && !StringsKt.contains(upperCase, " TO ", false)) {
                    supportSQLiteStatement$Companion$TransactionOperation = SupportSQLiteStatement$Companion$TransactionOperation.ROLLBACK;
                    break;
                }
                break;
        }
        if (supportSQLiteStatement$Companion$TransactionOperation != null) {
            return new SupportSQLiteStatement.OtherSQLiteStatement(frameworkSQLiteDatabase, str, supportSQLiteStatement$Companion$TransactionOperation);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (StringsKt.contains(StringsKt.substringAfter(lowerCase, "journal_mode", ""), "=", false)) {
                supportSQLiteStatement$Companion$SpecialOperation$JournalModeOperation = SupportSQLiteStatement$Companion$SpecialOperation$JournalModeOperation.INSTANCE;
            }
        }
        if (supportSQLiteStatement$Companion$SpecialOperation$JournalModeOperation != null) {
            return new SupportSQLiteStatement.OtherSQLiteStatement(frameworkSQLiteDatabase, str, new SupportSQLiteStatement.RowSQLiteStatement(frameworkSQLiteDatabase, str));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new SupportSQLiteStatement.OtherSQLiteStatement(frameworkSQLiteDatabase, str) : new SupportSQLiteStatement.RowSQLiteStatement(frameworkSQLiteDatabase, str);
    }
}
