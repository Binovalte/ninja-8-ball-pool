.class public final Lcom/ninja/engine/ra$OooOOO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ra;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooOOO0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ra$OooOOO0$OooO0O0;,
        Lcom/ninja/engine/ra$OooOOO0$OooO00o;,
        Lcom/ninja/engine/ra$OooOOO0$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooO:I = 0x2

.field public static final OooO0oo:I = 0x1


# instance fields
.field public OooO00o:Landroid/app/PendingIntent;

.field public OooO0O0:Landroid/app/PendingIntent;

.field public OooO0OO:Landroidx/core/graphics/drawable/IconCompat;

.field public OooO0Oo:I

.field public OooO0o:I

.field public OooO0o0:I
    .annotation build Lcom/ninja/engine/oOO0o0oo;
    .end annotation
.end field

.field public OooO0oO:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroidx/core/graphics/drawable/IconCompat;IIILjava/lang/String;)V
    .locals 0
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroidx/core/graphics/drawable/IconCompat;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Lcom/ninja/engine/oOO0o0oo;
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO00o:Landroid/app/PendingIntent;

    iput-object p3, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0OO:Landroidx/core/graphics/drawable/IconCompat;

    iput p4, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0Oo:I

    iput p5, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0o0:I

    iput-object p2, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0O0:Landroid/app/PendingIntent;

    iput p6, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0o:I

    iput-object p7, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0oO:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroidx/core/graphics/drawable/IconCompat;IIILjava/lang/String;Lcom/ninja/engine/ra$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct/range {p0 .. p7}, Lcom/ninja/engine/ra$OooOOO0;-><init>(Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroidx/core/graphics/drawable/IconCompat;IIILjava/lang/String;)V

    return-void
.end method

.method public static OooO00o(Landroid/app/Notification$BubbleMetadata;)Lcom/ninja/engine/ra$OooOOO0;
    .locals 3
    .param p0    # Landroid/app/Notification$BubbleMetadata;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x1e

    .line 8
    .line 9
    if-lt v1, v2, :cond_1

    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/ra$OooOOO0$OooO0O0;->OooO00o(Landroid/app/Notification$BubbleMetadata;)Lcom/ninja/engine/ra$OooOOO0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_1
    const/16 v2, 0x1d

    .line 17
    .line 18
    if-ne v1, v2, :cond_2

    .line 19
    .line 20
    invoke-static {p0}, Lcom/ninja/engine/ra$OooOOO0$OooO00o;->OooO00o(Landroid/app/Notification$BubbleMetadata;)Lcom/ninja/engine/ra$OooOOO0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_2
    return-object v0
.end method

.method public static OooOO0O(Lcom/ninja/engine/ra$OooOOO0;)Landroid/app/Notification$BubbleMetadata;
    .locals 3
    .param p0    # Lcom/ninja/engine/ra$OooOOO0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x1e

    .line 8
    .line 9
    if-lt v1, v2, :cond_1

    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/ra$OooOOO0$OooO0O0;->OooO0O0(Lcom/ninja/engine/ra$OooOOO0;)Landroid/app/Notification$BubbleMetadata;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_1
    const/16 v2, 0x1d

    .line 17
    .line 18
    if-ne v1, v2, :cond_2

    .line 19
    .line 20
    invoke-static {p0}, Lcom/ninja/engine/ra$OooOOO0$OooO00o;->OooO0O0(Lcom/ninja/engine/ra$OooOOO0;)Landroid/app/Notification$BubbleMetadata;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_2
    return-object v0
.end method


# virtual methods
.method public OooO()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0o:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooO0O0()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0o:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    return v1
.end method

.method public OooO0OO()Landroid/app/PendingIntent;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0O0:Landroid/app/PendingIntent;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0oO00;
        unit = 0x0
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0Oo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o()Landroidx/core/graphics/drawable/IconCompat;
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InvalidNullConversion"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0OO:Landroidx/core/graphics/drawable/IconCompat;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()I
    .locals 1
    .annotation build Lcom/ninja/engine/oOO0o0oo;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0o0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oO()Landroid/app/PendingIntent;
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InvalidNullConversion"
        }
    .end annotation

    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO00o:Landroid/app/PendingIntent;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oo()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0oO:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0(I)V
    .locals 0
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo0:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/ra$OooOOO0;->OooO0o:I

    .line 2
    .line 3
    return-void
.end method
