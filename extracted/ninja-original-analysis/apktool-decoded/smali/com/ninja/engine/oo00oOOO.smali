.class public Lcom/ninja/engine/oo00oOOO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oo00oOOO$OooO0OO;,
        Lcom/ninja/engine/oo00oOOO$OooO0O0;,
        Lcom/ninja/engine/oo00oOOO$OooO0Oo;,
        Lcom/ninja/engine/oo00oOOO$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO00o:Ljava/lang/String; = "font_results"
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooO0O0:I = -0x1
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooO0OO:I = -0x2
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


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

.method public static OooO(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;Lcom/ninja/engine/oo00oOOO$OooO0Oo;Landroid/os/Handler;)V
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo00Ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo00oOOO$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/os/Handler;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0o000oO;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/ninja/engine/o0o000oO;-><init>(Lcom/ninja/engine/oo00oOOO$OooO0Oo;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p3}, Lcom/ninja/engine/Pl;->OooO0O0(Landroid/os/Handler;)Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p1}, Lcom/ninja/engine/oo00oO0o;->OooO00o(Ljava/lang/Object;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 p3, 0x0

    .line 19
    invoke-static {p0, p1, p3, p2, v0}, Lcom/ninja/engine/oo00o00O;->OooO0Oo(Landroid/content/Context;Ljava/util/List;ILjava/util/concurrent/Executor;Lcom/ninja/engine/o0o000oO;)Landroid/graphics/Typeface;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static OooO00o(Landroid/content/Context;Landroid/os/CancellationSignal;[Lcom/ninja/engine/oo00oOOO$OooO0OO;)Landroid/graphics/Typeface;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/os/CancellationSignal;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # [Lcom/ninja/engine/oo00oOOO$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, v0}, Lcom/ninja/engine/vC;->OooO0Oo(Landroid/content/Context;Landroid/os/CancellationSignal;[Lcom/ninja/engine/oo00oOOO$OooO0OO;I)Landroid/graphics/Typeface;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static OooO0O0(Landroid/content/Context;Landroid/os/CancellationSignal;Lcom/ninja/engine/oo00Ooo;)Lcom/ninja/engine/oo00oOOO$OooO0O0;
    .locals 0
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/os/CancellationSignal;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo00Ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/pm/PackageManager$NameNotFoundException;
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/ninja/engine/oo00oOo;->OooO00o(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p0, p2, p1}, Lcom/ninja/engine/oo00Ooo0;->OooO0o(Landroid/content/Context;Ljava/util/List;Landroid/os/CancellationSignal;)Lcom/ninja/engine/oo00oOOO$OooO0O0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static OooO0OO(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;Lcom/ninja/engine/Lm$OooO0o;Landroid/os/Handler;ZII)Landroid/graphics/Typeface;
    .locals 7
    .param p2    # Lcom/ninja/engine/Lm$OooO0o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/os/Handler;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/vC$OooO00o;

    .line 2
    .line 3
    invoke-direct {v6, p2}, Lcom/ninja/engine/vC$OooO00o;-><init>(Lcom/ninja/engine/Lm$OooO0o;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p3}, Lcom/ninja/engine/Lm$OooO0o;->OooO0o0(Landroid/os/Handler;)Landroid/os/Handler;

    .line 7
    .line 8
    .line 9
    move-result-object v5

    .line 10
    invoke-static {p1}, Lcom/ninja/engine/oo00oOO0;->OooO00o(Ljava/lang/Object;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    move-object v0, p0

    .line 15
    move v2, p6

    .line 16
    move v3, p4

    .line 17
    move v4, p5

    .line 18
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/oo00oOOO;->OooO0oO(Landroid/content/Context;Ljava/util/List;IZILandroid/os/Handler;Lcom/ninja/engine/oo00oOOO$OooO0Oo;)Landroid/graphics/Typeface;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static OooO0Oo(Landroid/content/pm/PackageManager;Lcom/ninja/engine/oo00Ooo;Landroid/content/res/Resources;)Landroid/content/pm/ProviderInfo;
    .locals 0
    .param p0    # Landroid/content/pm/PackageManager;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo00Ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/Resources;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/pm/PackageManager$NameNotFoundException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/oo00Ooo0;->OooO0oO(Landroid/content/pm/PackageManager;Lcom/ninja/engine/oo00Ooo;Landroid/content/res/Resources;)Landroid/content/pm/ProviderInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static OooO0o(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;IZILandroid/os/Handler;Lcom/ninja/engine/oo00oOOO$OooO0Oo;)Landroid/graphics/Typeface;
    .locals 7
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo00Ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p5    # Landroid/os/Handler;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p6    # Lcom/ninja/engine/oo00oOOO$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/oo00oOoO;->OooO00o(Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    move-object v0, p0

    .line 6
    move v2, p2

    .line 7
    move v3, p3

    .line 8
    move v4, p4

    .line 9
    move-object v5, p5

    .line 10
    move-object v6, p6

    .line 11
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/oo00oOOO;->OooO0oO(Landroid/content/Context;Ljava/util/List;IZILandroid/os/Handler;Lcom/ninja/engine/oo00oOOO$OooO0Oo;)Landroid/graphics/Typeface;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static OooO0o0(Landroid/content/Context;[Lcom/ninja/engine/oo00oOOO$OooO0OO;Landroid/os/CancellationSignal;)Ljava/util/Map;
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "[",
            "Lcom/ninja/engine/oo00oOOO$OooO0OO;",
            "Landroid/os/CancellationSignal;",
            ")",
            "Ljava/util/Map<",
            "Landroid/net/Uri;",
            "Ljava/nio/ByteBuffer;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/CC;->OooO0oo(Landroid/content/Context;[Lcom/ninja/engine/oo00oOOO$OooO0OO;Landroid/os/CancellationSignal;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static OooO0oO(Landroid/content/Context;Ljava/util/List;IZILandroid/os/Handler;Lcom/ninja/engine/oo00oOOO$OooO0Oo;)Landroid/graphics/Typeface;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .param p5    # Landroid/os/Handler;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p6    # Lcom/ninja/engine/oo00oOOO$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oo00Ooo;",
            ">;IZI",
            "Landroid/os/Handler;",
            "Lcom/ninja/engine/oo00oOOO$OooO0Oo;",
            ")",
            "Landroid/graphics/Typeface;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0o000oO;

    .line 2
    .line 3
    invoke-static {p5}, Lcom/ninja/engine/Pl;->OooO0O0(Landroid/os/Handler;)Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    .line 6
    move-result-object p5

    .line 7
    invoke-direct {v0, p6, p5}, Lcom/ninja/engine/o0o000oO;-><init>(Lcom/ninja/engine/oo00oOOO$OooO0Oo;Ljava/util/concurrent/Executor;)V

    .line 8
    .line 9
    .line 10
    if-eqz p3, :cond_1

    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    const/4 p5, 0x1

    .line 17
    if-gt p3, p5, :cond_0

    .line 18
    .line 19
    const/4 p3, 0x0

    .line 20
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lcom/ninja/engine/oo00Ooo;

    .line 25
    .line 26
    invoke-static {p0, p1, v0, p2, p4}, Lcom/ninja/engine/oo00o00O;->OooO0o0(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;Lcom/ninja/engine/o0o000oO;II)Landroid/graphics/Typeface;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    const-string p1, "Fallbacks with blocking fetches are not supported for performance reasons"

    .line 34
    .line 35
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0

    .line 39
    :cond_1
    const/4 p3, 0x0

    .line 40
    invoke-static {p0, p1, p2, p3, v0}, Lcom/ninja/engine/oo00o00O;->OooO0Oo(Landroid/content/Context;Ljava/util/List;ILjava/util/concurrent/Executor;Lcom/ninja/engine/o0o000oO;)Landroid/graphics/Typeface;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static OooO0oo(Landroid/content/Context;Lcom/ninja/engine/oo00Ooo;ILjava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lcom/ninja/engine/oo00oOOO$OooO0Oo;)V
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo00Ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/oo00oOOO$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/o0o000oO;

    .line 2
    .line 3
    invoke-direct {v0, p5, p4}, Lcom/ninja/engine/o0o000oO;-><init>(Lcom/ninja/engine/oo00oOOO$OooO0Oo;Ljava/util/concurrent/Executor;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p1}, Lcom/ninja/engine/oo00oOO;->OooO00o(Ljava/lang/Object;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p0, p1, p2, p3, v0}, Lcom/ninja/engine/oo00o00O;->OooO0Oo(Landroid/content/Context;Ljava/util/List;ILjava/util/concurrent/Executor;Lcom/ninja/engine/o0o000oO;)Landroid/graphics/Typeface;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static OooOO0(Landroid/content/Context;Ljava/util/List;ILjava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lcom/ninja/engine/oo00oOOO$OooO0Oo;)V
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/oo00oOOO$OooO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oo00Ooo;",
            ">;I",
            "Ljava/util/concurrent/Executor;",
            "Ljava/util/concurrent/Executor;",
            "Lcom/ninja/engine/oo00oOOO$OooO0Oo;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0o000oO;

    .line 2
    .line 3
    invoke-direct {v0, p5, p4}, Lcom/ninja/engine/o0o000oO;-><init>(Lcom/ninja/engine/oo00oOOO$OooO0Oo;Ljava/util/concurrent/Executor;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0, p1, p2, p3, v0}, Lcom/ninja/engine/oo00o00O;->OooO0Oo(Landroid/content/Context;Ljava/util/List;ILjava/util/concurrent/Executor;Lcom/ninja/engine/o0o000oO;)Landroid/graphics/Typeface;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static OooOO0O()V
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oo00o00O;->OooO0o()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooOO0o()V
    .locals 0
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oo00o00O;->OooO0o()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
