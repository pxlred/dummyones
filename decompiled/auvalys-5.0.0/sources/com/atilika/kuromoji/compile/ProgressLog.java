package com.atilika.kuromoji.compile;

import defpackage.u06;
import java.io.PrintStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class ProgressLog {
    private static boolean atEOL = false;
    private static int indent;
    private static DateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
    private static Map<Integer, Long> startTimes = new HashMap();

    public static void begin(String str) {
        newLine();
        System.out.print(leader() + str + "... ");
        System.out.flush();
        atEOL = true;
        int i = indent + 1;
        indent = i;
        startTimes.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
    }

    public static void end() {
        newLine();
        Long l = startTimes.get(Integer.valueOf(indent));
        indent = Math.max(0, indent - 1);
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder();
        sb.append(leader());
        sb.append("done");
        sb.append(l != null ? u06.q(new StringBuilder(" ["), (System.currentTimeMillis() - l.longValue()) / 1000, "s]") : "");
        printStream.println(sb.toString());
        System.out.flush();
    }

    private static String leader() {
        return "[KUROMOJI] " + dateFormat.format(new Date()) + ": " + new String(new char[indent * 4]).replace("\u0000", " ");
    }

    private static void newLine() {
        if (atEOL) {
            System.out.println();
        }
        atEOL = false;
    }

    public static void println(String str) {
        newLine();
        System.out.println(leader() + str);
        System.out.flush();
    }
}
