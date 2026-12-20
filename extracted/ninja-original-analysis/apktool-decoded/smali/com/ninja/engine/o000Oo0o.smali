.class public Lcom/ninja/engine/o000Oo0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o000Oo0o$OooO00o;,
        Lcom/ninja/engine/o000Oo0o$OooO0OO;,
        Lcom/ninja/engine/o000Oo0o$OooO0O0;,
        Lcom/ninja/engine/o000Oo0o$OooO0o;,
        Lcom/ninja/engine/o000Oo0o$OooO0o0;,
        Lcom/ninja/engine/o000Oo0o$OooO0Oo;,
        Lcom/ninja/engine/o000Oo0o$OooO0oO;
    }
.end annotation


# static fields
.field public static final OooO00o:Ljava/lang/String; = "android.activity.usage_time"

.field public static final OooO0O0:Ljava/lang/String; = "android.usage_time_packages"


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

.method public static OooO(Landroid/view/View;Landroid/graphics/Bitmap;II)Lcom/ninja/engine/o000Oo0o;
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o000Oo0o$OooO00o;

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3}, Landroid/app/ActivityOptions;->makeThumbnailScaleUpAnimation(Landroid/view/View;Landroid/graphics/Bitmap;II)Landroid/app/ActivityOptions;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lcom/ninja/engine/o000Oo0o$OooO00o;-><init>(Landroid/app/ActivityOptions;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static OooO0O0()Lcom/ninja/engine/o000Oo0o;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/o000Oo0o$OooO00o;

    .line 8
    .line 9
    invoke-static {}, Lcom/ninja/engine/o000Oo0o$OooO0OO;->OooO00o()Landroid/app/ActivityOptions;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, Lcom/ninja/engine/o000Oo0o$OooO00o;-><init>(Landroid/app/ActivityOptions;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance v0, Lcom/ninja/engine/o000Oo0o;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/ninja/engine/o000Oo0o;-><init>()V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public static OooO0OO(Landroid/view/View;IIII)Lcom/ninja/engine/o000Oo0o;
    .locals 2
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/o000Oo0o$OooO00o;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3, p4}, Lcom/ninja/engine/o000Oo0o$OooO0OO;->OooO0O0(Landroid/view/View;IIII)Landroid/app/ActivityOptions;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-direct {v0, p0}, Lcom/ninja/engine/o000Oo0o$OooO00o;-><init>(Landroid/app/ActivityOptions;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance p0, Lcom/ninja/engine/o000Oo0o;

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/ninja/engine/o000Oo0o;-><init>()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public static OooO0Oo(Landroid/content/Context;II)Lcom/ninja/engine/o000Oo0o;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o000Oo0o$OooO00o;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Landroid/app/ActivityOptions;->makeCustomAnimation(Landroid/content/Context;II)Landroid/app/ActivityOptions;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lcom/ninja/engine/o000Oo0o$OooO00o;-><init>(Landroid/app/ActivityOptions;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static OooO0o(Landroid/app/Activity;Landroid/view/View;Ljava/lang/String;)Lcom/ninja/engine/o000Oo0o;
    .locals 1
    .param p0    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o000Oo0o$OooO00o;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/o000Oo0o$OooO0O0;->OooO00o(Landroid/app/Activity;Landroid/view/View;Ljava/lang/String;)Landroid/app/ActivityOptions;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lcom/ninja/engine/o000Oo0o$OooO00o;-><init>(Landroid/app/ActivityOptions;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static OooO0o0(Landroid/view/View;IIII)Lcom/ninja/engine/o000Oo0o;
    .locals 1
    .param p0    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o000Oo0o$OooO00o;

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3, p4}, Landroid/app/ActivityOptions;->makeScaleUpAnimation(Landroid/view/View;IIII)Landroid/app/ActivityOptions;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lcom/ninja/engine/o000Oo0o$OooO00o;-><init>(Landroid/app/ActivityOptions;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static varargs OooO0oO(Landroid/app/Activity;[Lcom/ninja/engine/ld;)Lcom/ninja/engine/o000Oo0o;
    .locals 4
    .param p0    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # [Lcom/ninja/engine/ld;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "[",
            "Lcom/ninja/engine/ld<",
            "Landroid/view/View;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/ninja/engine/o000Oo0o;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    new-array v0, v0, [Landroid/util/Pair;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    array-length v2, p1

    .line 8
    if-ge v1, v2, :cond_1

    .line 9
    .line 10
    aget-object v2, p1, v1

    .line 11
    .line 12
    iget-object v3, v2, Lcom/ninja/engine/ld;->OooO00o:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v3, Landroid/view/View;

    .line 15
    .line 16
    iget-object v2, v2, Lcom/ninja/engine/ld;->OooO0O0:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v2, Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v3, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    aput-object v2, v0, v1

    .line 25
    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    :cond_1
    new-instance p1, Lcom/ninja/engine/o000Oo0o$OooO00o;

    .line 31
    .line 32
    invoke-static {p0, v0}, Lcom/ninja/engine/o000Oo0o$OooO0O0;->OooO0O0(Landroid/app/Activity;[Landroid/util/Pair;)Landroid/app/ActivityOptions;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-direct {p1, p0}, Lcom/ninja/engine/o000Oo0o$OooO00o;-><init>(Landroid/app/ActivityOptions;)V

    .line 37
    .line 38
    .line 39
    return-object p1
.end method

.method public static OooO0oo()Lcom/ninja/engine/o000Oo0o;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o000Oo0o$OooO00o;

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/o000Oo0o$OooO0O0;->OooO0OO()Landroid/app/ActivityOptions;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/ninja/engine/o000Oo0o$OooO00o;-><init>(Landroid/app/ActivityOptions;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public OooO00o()Landroid/graphics/Rect;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public OooOO0(Landroid/app/PendingIntent;)V
    .locals 0
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOO0O(Landroid/graphics/Rect;)Lcom/ninja/engine/o000Oo0o;
    .locals 0
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    return-object p0
.end method

.method public OooOO0o(I)Lcom/ninja/engine/o000Oo0o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    return-object p0
.end method

.method public OooOOO()Landroid/os/Bundle;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public OooOOO0(Z)Lcom/ninja/engine/o000Oo0o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    return-object p0
.end method

.method public OooOOOO(Lcom/ninja/engine/o000Oo0o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o000Oo0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method
