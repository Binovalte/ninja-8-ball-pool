package com.app.framework.utils;

import com.app.framework.utils.StackTraceFilter;
import java.util.Arrays;
import java.util.function.IntFunction;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public class StackTraceFilter {
    static {
        install();
    }

    private static StackTraceElement[] filterStackTrace(StackTraceElement[] stackTraceElementArr) {
        return (StackTraceElement[]) Arrays.stream(stackTraceElementArr).filter(new Predicate() { // from class: com.ninja.engine.Mu
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return StackTraceFilter.lambda$filterStackTrace$1((StackTraceElement) obj);
            }
        }).toArray(new IntFunction() { // from class: com.ninja.engine.Nu
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return StackTraceFilter.lambda$filterStackTrace$2(i);
            }
        });
    }

    public static void install() {
        try {
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.ninja.engine.Ou
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    StackTraceFilter.lambda$install$0(thread, th);
                }
            });
        } catch (Throwable unused) {
        }
    }

    private static boolean isSuspicious(String str) {
        return str.toLowerCase().contains("xposed") || str.toLowerCase().contains("epic") || str.toLowerCase().contains("virtual") || str.toLowerCase().contains("blackbox") || str.toLowerCase().contains("hook");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$filterStackTrace$1(StackTraceElement stackTraceElement) {
        return !isSuspicious(stackTraceElement.getClassName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ StackTraceElement[] lambda$filterStackTrace$2(int i) {
        return new StackTraceElement[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$install$0(Thread thread, Throwable th) {
        th.setStackTrace(filterStackTrace(th.getStackTrace()));
    }
}
