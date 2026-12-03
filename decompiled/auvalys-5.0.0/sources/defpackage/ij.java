package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ij {
    public final SQLiteDatabase a;

    public ij(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    public final ArrayList a(String str, List list) throws IOException {
        Cursor cursorRawQuery = this.a.rawQuery(str, (String[]) list.toArray(new String[0]));
        try {
            String[] columnNames = cursorRawQuery.getColumnNames();
            int count = cursorRawQuery.getCount();
            if (count < 0) {
                count = 0;
            }
            ArrayList arrayList = new ArrayList(count);
            while (cursorRawQuery.moveToNext()) {
                HashMap map = new HashMap(columnNames.length * 2);
                int length = columnNames.length;
                for (int i = 0; i < length; i++) {
                    String str2 = columnNames[i];
                    int type = cursorRawQuery.getType(i);
                    map.put(str2, type != 1 ? type != 2 ? type != 3 ? null : cursorRawQuery.getString(i) : Double.valueOf(cursorRawQuery.getDouble(i)) : Long.valueOf(cursorRawQuery.getLong(i)));
                }
                arrayList.add(map);
            }
            cursorRawQuery.close();
            return arrayList;
        } finally {
        }
    }
}
