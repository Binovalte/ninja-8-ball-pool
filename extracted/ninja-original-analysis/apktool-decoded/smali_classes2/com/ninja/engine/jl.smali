.class public Lcom/ninja/engine/jl;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/kl;

.field public static final OooO0O0:Ljava/lang/String; = " (Kotlin reflection is not available)"

.field public static final OooO0OO:[Lcom/ninja/engine/oooo0Oo0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "kotlin.reflect.jvm.internal.ReflectionFactoryImpl"

    .line 3
    .line 4
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lcom/ninja/engine/kl;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    move-object v0, v1

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    nop

    .line 17
    :goto_0
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/kl;

    .line 21
    .line 22
    invoke-direct {v0}, Lcom/ninja/engine/kl;-><init>()V

    .line 23
    .line 24
    .line 25
    :goto_1
    sput-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    new-array v0, v0, [Lcom/ninja/engine/oooo0Oo0;

    .line 29
    .line 30
    sput-object v0, Lcom/ninja/engine/jl;->OooO0OO:[Lcom/ninja/engine/oooo0Oo0;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO(Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.6"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooO0oO(Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooO0Oo;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooO00o(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooO00o(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooO0O0(Ljava/lang/Class;Ljava/lang/String;)Lcom/ninja/engine/oooo0Oo0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/kl;->OooO0O0(Ljava/lang/Class;Ljava/lang/String;)Lcom/ninja/engine/oooo0Oo0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooO0OO(Lcom/ninja/engine/oo0OOoo0;)Lcom/ninja/engine/oooo0o0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooO0OO(Lcom/ninja/engine/oo0OOoo0;)Lcom/ninja/engine/oooo0o0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooO0o([Ljava/lang/Class;)[Lcom/ninja/engine/oooo0Oo0;
    .locals 4

    .line 1
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    sget-object p0, Lcom/ninja/engine/jl;->OooO0OO:[Lcom/ninja/engine/oooo0Oo0;

    .line 5
    .line 6
    return-object p0

    .line 7
    :cond_0
    new-array v1, v0, [Lcom/ninja/engine/oooo0Oo0;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_0
    if-ge v2, v0, :cond_1

    .line 11
    .line 12
    aget-object v3, p0, v2

    .line 13
    .line 14
    invoke-static {v3}, Lcom/ninja/engine/jl;->OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    aput-object v3, v1, v2

    .line 19
    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return-object v1
.end method

.method public static OooO0o0(Ljava/lang/Class;Ljava/lang/String;)Lcom/ninja/engine/oooo0Oo0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/kl;->OooO0o0(Ljava/lang/Class;Ljava/lang/String;)Lcom/ninja/engine/oooo0Oo0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooO0oO(Ljava/lang/Class;)Lcom/ninja/engine/oooo0o00;
    .locals 2
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-virtual {v0, p0, v1}, Lcom/ninja/engine/kl;->OooO0o(Ljava/lang/Class;Ljava/lang/String;)Lcom/ninja/engine/oooo0o00;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static OooO0oo(Ljava/lang/Class;Ljava/lang/String;)Lcom/ninja/engine/oooo0o00;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/kl;->OooO0o(Ljava/lang/Class;Ljava/lang/String;)Lcom/ninja/engine/oooo0o00;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooOO0(Lcom/ninja/engine/s8;)Lcom/ninja/engine/oooo0ooO;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooO0oo(Lcom/ninja/engine/s8;)Lcom/ninja/engine/oooo0ooO;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooOO0O(Lcom/ninja/engine/u8;)Lcom/ninja/engine/oooo;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooO(Lcom/ninja/engine/u8;)Lcom/ninja/engine/oooo;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooOO0o(Lcom/ninja/engine/w8;)Lcom/ninja/engine/ooooO00;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooOO0(Lcom/ninja/engine/w8;)Lcom/ninja/engine/ooooO00;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooOOO(Lcom/ninja/engine/oooo0Ooo;)Lcom/ninja/engine/ooooO0Oo;
    .locals 3
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v0, p0, v1, v2}, Lcom/ninja/engine/kl;->OooOOoo(Lcom/ninja/engine/oooo0Ooo;Ljava/util/List;Z)Lcom/ninja/engine/ooooO0Oo;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static OooOOO0(Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.6"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooOO0O(Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooO0Oo;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooOOOO(Ljava/lang/Class;)Lcom/ninja/engine/ooooO0Oo;
    .locals 3
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/jl;->OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-virtual {v0, p0, v1, v2}, Lcom/ninja/engine/kl;->OooOOoo(Lcom/ninja/engine/oooo0Ooo;Ljava/util/List;Z)Lcom/ninja/engine/ooooO0Oo;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static OooOOOo(Ljava/lang/Class;Lcom/ninja/engine/ooooOO0;)Lcom/ninja/engine/ooooO0Oo;
    .locals 2
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/jl;->OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, p0, p1, v1}, Lcom/ninja/engine/kl;->OooOOoo(Lcom/ninja/engine/oooo0Ooo;Ljava/util/List;Z)Lcom/ninja/engine/ooooO0Oo;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static varargs OooOOo(Ljava/lang/Class;[Lcom/ninja/engine/ooooOO0;)Lcom/ninja/engine/ooooO0Oo;
    .locals 2
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/jl;->OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p1}, Lcom/ninja/engine/o0OoOoOo;->oo0o0oO([Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, p0, p1, v1}, Lcom/ninja/engine/kl;->OooOOoo(Lcom/ninja/engine/oooo0Ooo;Ljava/util/List;Z)Lcom/ninja/engine/ooooO0Oo;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static OooOOo0(Ljava/lang/Class;Lcom/ninja/engine/ooooOO0;Lcom/ninja/engine/ooooOO0;)Lcom/ninja/engine/ooooO0Oo;
    .locals 3
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/jl;->OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v1, 0x2

    .line 8
    new-array v1, v1, [Lcom/ninja/engine/ooooOO0;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aput-object p1, v1, v2

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    aput-object p2, v1, p1

    .line 15
    .line 16
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {v0, p0, p2, p1}, Lcom/ninja/engine/kl;->OooOOoo(Lcom/ninja/engine/oooo0Ooo;Ljava/util/List;Z)Lcom/ninja/engine/ooooO0Oo;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static OooOOoo(Lcom/ninja/engine/ooooO0Oo;Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.6"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/kl;->OooOO0o(Lcom/ninja/engine/ooooO0Oo;Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooO0Oo;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooOo(Lcom/ninja/engine/O000OO0O;)Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.1"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooOOo0(Lcom/ninja/engine/O000OO0O;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooOo0(Lcom/ninja/engine/ki;)Lcom/ninja/engine/ooooO0O;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooOOO(Lcom/ninja/engine/ki;)Lcom/ninja/engine/ooooO0O;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooOo00(Lcom/ninja/engine/ii;)Lcom/ninja/engine/ooooO0;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooOOO0(Lcom/ninja/engine/ii;)Lcom/ninja/engine/ooooO0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooOo0O(Lcom/ninja/engine/mi;)Lcom/ninja/engine/ooooO0OO;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooOOOO(Lcom/ninja/engine/mi;)Lcom/ninja/engine/ooooO0OO;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooOo0o(Lcom/ninja/engine/oo0OOo;)Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.3"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/kl;->OooOOOo(Lcom/ninja/engine/oo0OOo;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static varargs OooOoO(Lcom/ninja/engine/ooooO0oO;[Lcom/ninja/engine/ooooO0Oo;)V
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/o0OoOoOo;->oo0o0oO([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/kl;->OooOOo(Lcom/ninja/engine/ooooO0oO;Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static OooOoO0(Lcom/ninja/engine/ooooO0oO;Lcom/ninja/engine/ooooO0Oo;)V
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/kl;->OooOOo(Lcom/ninja/engine/ooooO0oO;Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static OooOoOO(Lcom/ninja/engine/oooo0Ooo;)Lcom/ninja/engine/ooooO0Oo;
    .locals 3
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, p0, v1, v2}, Lcom/ninja/engine/kl;->OooOOoo(Lcom/ninja/engine/oooo0Ooo;Ljava/util/List;Z)Lcom/ninja/engine/ooooO0Oo;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static OooOoo(Ljava/lang/Class;Lcom/ninja/engine/ooooOO0;)Lcom/ninja/engine/ooooO0Oo;
    .locals 2
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/jl;->OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, p0, p1, v1}, Lcom/ninja/engine/kl;->OooOOoo(Lcom/ninja/engine/oooo0Ooo;Ljava/util/List;Z)Lcom/ninja/engine/ooooO0Oo;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static OooOoo0(Ljava/lang/Class;)Lcom/ninja/engine/ooooO0Oo;
    .locals 3
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/jl;->OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, p0, v1, v2}, Lcom/ninja/engine/kl;->OooOOoo(Lcom/ninja/engine/oooo0Ooo;Ljava/util/List;Z)Lcom/ninja/engine/ooooO0Oo;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static OooOooO(Ljava/lang/Class;Lcom/ninja/engine/ooooOO0;Lcom/ninja/engine/ooooOO0;)Lcom/ninja/engine/ooooO0Oo;
    .locals 3
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/jl;->OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v1, 0x2

    .line 8
    new-array v1, v1, [Lcom/ninja/engine/ooooOO0;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aput-object p1, v1, v2

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    aput-object p2, v1, p1

    .line 15
    .line 16
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p0, p1, v2}, Lcom/ninja/engine/kl;->OooOOoo(Lcom/ninja/engine/oooo0Ooo;Ljava/util/List;Z)Lcom/ninja/engine/ooooO0Oo;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static varargs OooOooo(Ljava/lang/Class;[Lcom/ninja/engine/ooooOO0;)Lcom/ninja/engine/ooooO0Oo;
    .locals 2
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/jl;->OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p1}, Lcom/ninja/engine/o0OoOoOo;->oo0o0oO([Ljava/lang/Object;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, p0, p1, v1}, Lcom/ninja/engine/kl;->OooOOoo(Lcom/ninja/engine/oooo0Ooo;Ljava/util/List;Z)Lcom/ninja/engine/ooooO0Oo;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static Oooo000(Ljava/lang/Object;Ljava/lang/String;Lcom/ninja/engine/ooooOO0o;Z)Lcom/ninja/engine/ooooO0oO;
    .locals 1
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/jl;->OooO00o:Lcom/ninja/engine/kl;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/ninja/engine/kl;->OooOo00(Ljava/lang/Object;Ljava/lang/String;Lcom/ninja/engine/ooooOO0o;Z)Lcom/ninja/engine/ooooO0oO;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
