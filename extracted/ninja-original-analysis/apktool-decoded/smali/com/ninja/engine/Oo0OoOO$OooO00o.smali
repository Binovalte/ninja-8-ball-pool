.class public Lcom/ninja/engine/Oo0OoOO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Oo0OoOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# static fields
.field public static OooO00o:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public static OooO0O0:Ljava/lang/reflect/Method;

.field public static OooO0OO:Ljava/lang/reflect/Method;

.field public static OooO0Oo:Ljava/lang/reflect/Method;

.field public static OooO0o:Ljava/lang/reflect/Method;

.field public static OooO0o0:Ljava/lang/reflect/Method;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(Lcom/ninja/engine/Oo0OoOO;Ljava/lang/String;)Ljava/lang/Object;
    .locals 10
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "BanUncheckedReflection"
        }
    .end annotation

    const/4 v0, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x4

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    .line 1
    :try_start_0
    sget-object v6, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO00o:Ljava/lang/Class;

    if-nez v6, :cond_0

    const-string v6, "android.location.LocationRequest"

    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    sput-object v6, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO00o:Ljava/lang/Class;

    :cond_0
    sget-object v6, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0O0:Ljava/lang/reflect/Method;

    if-nez v6, :cond_1

    sget-object v6, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO00o:Ljava/lang/Class;

    const-string v7, "createFromDeprecatedProvider"

    new-array v8, v2, [Ljava/lang/Class;

    const-class v9, Ljava/lang/String;

    aput-object v9, v8, v3

    sget-object v9, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    aput-object v9, v8, v4

    sget-object v9, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    aput-object v9, v8, v1

    sget-object v9, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v9, v8, v0

    invoke-virtual {v6, v7, v8}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    sput-object v6, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0O0:Ljava/lang/reflect/Method;

    invoke-virtual {v6, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :cond_1
    sget-object v6, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0O0:Ljava/lang/reflect/Method;

    invoke-virtual {p0}, Lcom/ninja/engine/Oo0OoOO;->OooO0O0()J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    invoke-virtual {p0}, Lcom/ninja/engine/Oo0OoOO;->OooO0o0()F

    move-result v8

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v8

    new-array v2, v2, [Ljava/lang/Object;

    aput-object p1, v2, v3

    aput-object v7, v2, v4

    aput-object v8, v2, v1

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    aput-object p1, v2, v0

    invoke-virtual {v6, v5, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_2

    return-object v5

    :cond_2
    sget-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0OO:Ljava/lang/reflect/Method;

    if-nez v0, :cond_3

    sget-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO00o:Ljava/lang/Class;

    const-string v1, "setQuality"

    new-array v2, v4, [Ljava/lang/Class;

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v6, v2, v3

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    sput-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0OO:Ljava/lang/reflect/Method;

    invoke-virtual {v0, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :cond_3
    sget-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0OO:Ljava/lang/reflect/Method;

    invoke-virtual {p0}, Lcom/ninja/engine/Oo0OoOO;->OooO0oO()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-array v2, v4, [Ljava/lang/Object;

    aput-object v1, v2, v3

    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0Oo:Ljava/lang/reflect/Method;

    if-nez v0, :cond_4

    sget-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO00o:Ljava/lang/Class;

    const-string v1, "setFastestInterval"

    new-array v2, v4, [Ljava/lang/Class;

    sget-object v6, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    aput-object v6, v2, v3

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    sput-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0Oo:Ljava/lang/reflect/Method;

    invoke-virtual {v0, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :cond_4
    sget-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0Oo:Ljava/lang/reflect/Method;

    invoke-virtual {p0}, Lcom/ninja/engine/Oo0OoOO;->OooO0o()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    new-array v2, v4, [Ljava/lang/Object;

    aput-object v1, v2, v3

    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lcom/ninja/engine/Oo0OoOO;->OooO0Oo()I

    move-result v0

    const v1, 0x7fffffff

    if-ge v0, v1, :cond_6

    sget-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0o0:Ljava/lang/reflect/Method;

    if-nez v0, :cond_5

    sget-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO00o:Ljava/lang/Class;

    const-string v1, "setNumUpdates"

    new-array v2, v4, [Ljava/lang/Class;

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v6, v2, v3

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    sput-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0o0:Ljava/lang/reflect/Method;

    invoke-virtual {v0, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :cond_5
    sget-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0o0:Ljava/lang/reflect/Method;

    invoke-virtual {p0}, Lcom/ninja/engine/Oo0OoOO;->OooO0Oo()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-array v2, v4, [Ljava/lang/Object;

    aput-object v1, v2, v3

    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    invoke-virtual {p0}, Lcom/ninja/engine/Oo0OoOO;->OooO00o()J

    move-result-wide v0

    const-wide v6, 0x7fffffffffffffffL

    cmp-long v2, v0, v6

    if-gez v2, :cond_8

    sget-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0o:Ljava/lang/reflect/Method;

    if-nez v0, :cond_7

    sget-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO00o:Ljava/lang/Class;

    const-string v1, "setExpireIn"

    new-array v2, v4, [Ljava/lang/Class;

    sget-object v6, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    aput-object v6, v2, v3

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    sput-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0o:Ljava/lang/reflect/Method;

    invoke-virtual {v0, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :cond_7
    sget-object v0, Lcom/ninja/engine/Oo0OoOO$OooO00o;->OooO0o:Ljava/lang/reflect/Method;

    invoke-virtual {p0}, Lcom/ninja/engine/Oo0OoOO;->OooO00o()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    new-array v1, v4, [Ljava/lang/Object;

    aput-object p0, v1, v3

    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_8
    return-object p1

    :catch_0
    return-object v5
.end method
