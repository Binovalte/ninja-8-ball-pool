.class public final Lcom/ninja/engine/ra$OooOOO0$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ra$OooOOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation


# instance fields
.field public OooO00o:Landroid/app/PendingIntent;

.field public OooO0O0:Landroidx/core/graphics/drawable/IconCompat;

.field public OooO0OO:I

.field public OooO0Oo:I
    .annotation build Lcom/ninja/engine/oOO0o0oo;
    .end annotation
.end field

.field public OooO0o:Landroid/app/PendingIntent;

.field public OooO0o0:I

.field public OooO0oO:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/app/PendingIntent;Landroidx/core/graphics/drawable/IconCompat;)V
    .locals 0
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/core/graphics/drawable/IconCompat;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_1

    if-eqz p2, :cond_0

    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO00o:Landroid/app/PendingIntent;

    iput-object p2, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0O0:Landroidx/core/graphics/drawable/IconCompat;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Bubbles require non-null icon"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "Bubble requires non-null pending intent"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x1e
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0oO:Ljava/lang/String;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "Bubble requires a non-null shortcut id"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public OooO(Z)Lcom/ninja/engine/ra$OooOOO0$OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0o(IZ)Lcom/ninja/engine/ra$OooOOO0$OooO0OO;

    .line 3
    .line 4
    .line 5
    return-object p0
.end method

.method public OooO00o()Lcom/ninja/engine/ra$OooOOO0;
    .locals 10
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v7, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0oO:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v7, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO00o:Landroid/app/PendingIntent;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/NullPointerException;

    .line 11
    .line 12
    const-string v1, "Must supply pending intent or shortcut to bubble"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    :goto_0
    if-nez v7, :cond_3

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0O0:Landroidx/core/graphics/drawable/IconCompat;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    .line 26
    .line 27
    const-string v1, "Must supply an icon or shortcut for the bubble"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :cond_3
    :goto_1
    new-instance v9, Lcom/ninja/engine/ra$OooOOO0;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO00o:Landroid/app/PendingIntent;

    .line 36
    .line 37
    iget-object v2, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0o:Landroid/app/PendingIntent;

    .line 38
    .line 39
    iget-object v3, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0O0:Landroidx/core/graphics/drawable/IconCompat;

    .line 40
    .line 41
    iget v4, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0OO:I

    .line 42
    .line 43
    iget v5, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0Oo:I

    .line 44
    .line 45
    iget v6, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0o0:I

    .line 46
    .line 47
    const/4 v8, 0x0

    .line 48
    move-object v0, v9

    .line 49
    invoke-direct/range {v0 .. v8}, Lcom/ninja/engine/ra$OooOOO0;-><init>(Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroidx/core/graphics/drawable/IconCompat;IIILjava/lang/String;Lcom/ninja/engine/ra$OooO00o;)V

    .line 50
    .line 51
    .line 52
    iget v0, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0o0:I

    .line 53
    .line 54
    invoke-virtual {v9, v0}, Lcom/ninja/engine/ra$OooOOO0;->OooOO0(I)V

    .line 55
    .line 56
    .line 57
    return-object v9
.end method

.method public OooO0O0(Z)Lcom/ninja/engine/ra$OooOOO0$OooO0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0o(IZ)Lcom/ninja/engine/ra$OooOOO0$OooO0OO;

    .line 3
    .line 4
    .line 5
    return-object p0
.end method

.method public OooO0OO(Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOOO0$OooO0OO;
    .locals 0
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0o:Landroid/app/PendingIntent;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0Oo(I)Lcom/ninja/engine/ra$OooOOO0$OooO0OO;
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0oO00;
            unit = 0x0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0OO:I

    .line 7
    .line 8
    iput v0, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0Oo:I

    .line 9
    .line 10
    return-object p0
.end method

.method public final OooO0o(IZ)Lcom/ninja/engine/ra$OooOOO0$OooO0OO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget p2, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0o0:I

    .line 4
    .line 5
    or-int/2addr p1, p2

    .line 6
    :goto_0
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0o0:I

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget p2, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0o0:I

    .line 10
    .line 11
    not-int p1, p1

    .line 12
    and-int/2addr p1, p2

    .line 13
    goto :goto_0

    .line 14
    :goto_1
    return-object p0
.end method

.method public OooO0o0(I)Lcom/ninja/engine/ra$OooOOO0$OooO0OO;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0Oo:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0OO:I

    .line 5
    .line 6
    return-object p0
.end method

.method public OooO0oO(Landroidx/core/graphics/drawable/IconCompat;)Lcom/ninja/engine/ra$OooOOO0$OooO0OO;
    .locals 1
    .param p1    # Landroidx/core/graphics/drawable/IconCompat;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0oO:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0O0:Landroidx/core/graphics/drawable/IconCompat;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 11
    .line 12
    const-string v0, "Bubbles require non-null icon"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v0, "Created as a shortcut bubble, cannot set an Icon. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead."

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public OooO0oo(Landroid/app/PendingIntent;)Lcom/ninja/engine/ra$OooOOO0$OooO0OO;
    .locals 1
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO0oO:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO0$OooO0OO;->OooO00o:Landroid/app/PendingIntent;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 11
    .line 12
    const-string v0, "Bubble requires non-null pending intent"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v0, "Created as a shortcut bubble, cannot set a PendingIntent. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead."

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method
