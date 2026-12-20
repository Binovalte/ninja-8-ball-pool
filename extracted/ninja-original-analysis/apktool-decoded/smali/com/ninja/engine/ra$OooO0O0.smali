.class public Lcom/ninja/engine/ra$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/ra;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ra$OooO0O0$OooO0OO;,
        Lcom/ninja/engine/ra$OooO0O0$OooO0Oo;,
        Lcom/ninja/engine/ra$OooO0O0$OooO0O0;,
        Lcom/ninja/engine/ra$OooO0O0$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOOO:I = 0x1

.field public static final OooOOO0:I = 0x0

.field public static final OooOOOO:I = 0x2

.field public static final OooOOOo:I = 0x3

.field public static final OooOOo:I = 0x5

.field public static final OooOOo0:I = 0x4

.field public static final OooOOoo:I = 0x6

.field public static final OooOo:Ljava/lang/String; = "android.support.action.showsUserInterface"

.field public static final OooOo0:I = 0x8

.field public static final OooOo00:I = 0x7

.field public static final OooOo0O:I = 0x9

.field public static final OooOo0o:I = 0xa

.field public static final OooOoO0:Ljava/lang/String; = "android.support.action.semanticAction"


# instance fields
.field public OooO:I
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public final OooO00o:Landroid/os/Bundle;

.field public OooO0O0:Landroidx/core/graphics/drawable/IconCompat;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0OO:[Lcom/ninja/engine/yl;

.field public final OooO0Oo:[Lcom/ninja/engine/yl;

.field public OooO0o:Z

.field public OooO0o0:Z

.field public final OooO0oO:I

.field public final OooO0oo:Z

.field public OooOO0:Ljava/lang/CharSequence;

.field public OooOO0O:Landroid/app/PendingIntent;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooOO0o:Z


# direct methods
.method public constructor <init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V
    .locals 2
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    const/4 v0, 0x0

    if-nez p1, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    const-string v1, ""

    invoke-static {v0, v1, p1}, Landroidx/core/graphics/drawable/IconCompat;->OooOOo(Landroid/content/res/Resources;Ljava/lang/String;I)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v0

    :goto_0
    invoke-direct {p0, v0, p2, p3}, Lcom/ninja/engine/ra$OooO0O0;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    return-void
.end method

.method public constructor <init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lcom/ninja/engine/yl;[Lcom/ninja/engine/yl;ZIZZZ)V
    .locals 14
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p5    # [Lcom/ninja/engine/yl;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p6    # [Lcom/ninja/engine/yl;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    move v0, p1

    const/4 v1, 0x0

    if-nez v0, :cond_0

    :goto_0
    move-object v3, v1

    goto :goto_1

    .line 2
    :cond_0
    const-string v2, ""

    invoke-static {v1, v2, p1}, Landroidx/core/graphics/drawable/IconCompat;->OooOOo(Landroid/content/res/Resources;Ljava/lang/String;I)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v1

    goto :goto_0

    :goto_1
    move-object v2, p0

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move/from16 v9, p7

    move/from16 v10, p8

    move/from16 v11, p9

    move/from16 v12, p10

    move/from16 v13, p11

    invoke-direct/range {v2 .. v13}, Lcom/ninja/engine/ra$OooO0O0;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lcom/ninja/engine/yl;[Lcom/ninja/engine/yl;ZIZZZ)V

    return-void
.end method

.method public constructor <init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V
    .locals 12
    .param p1    # Landroidx/core/graphics/drawable/IconCompat;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 3
    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-direct/range {v0 .. v11}, Lcom/ninja/engine/ra$OooO0O0;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lcom/ninja/engine/yl;[Lcom/ninja/engine/yl;ZIZZZ)V

    return-void
.end method

.method public constructor <init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Lcom/ninja/engine/yl;[Lcom/ninja/engine/yl;ZIZZZ)V
    .locals 2
    .param p1    # Landroidx/core/graphics/drawable/IconCompat;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p4    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p5    # [Lcom/ninja/engine/yl;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p6    # [Lcom/ninja/engine/yl;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0o:Z

    iput-object p1, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0O0:Landroidx/core/graphics/drawable/IconCompat;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroidx/core/graphics/drawable/IconCompat;->OooOo0o()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Landroidx/core/graphics/drawable/IconCompat;->OooOo00()I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO:I

    :cond_0
    invoke-static {p2}, Lcom/ninja/engine/ra$OooOOO;->OooOoOO(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/ra$OooO0O0;->OooOO0:Ljava/lang/CharSequence;

    iput-object p3, p0, Lcom/ninja/engine/ra$OooO0O0;->OooOO0O:Landroid/app/PendingIntent;

    if-eqz p4, :cond_1

    goto :goto_0

    :cond_1
    new-instance p4, Landroid/os/Bundle;

    invoke-direct {p4}, Landroid/os/Bundle;-><init>()V

    :goto_0
    iput-object p4, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO00o:Landroid/os/Bundle;

    iput-object p5, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0OO:[Lcom/ninja/engine/yl;

    iput-object p6, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0Oo:[Lcom/ninja/engine/yl;

    iput-boolean p7, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0o0:Z

    iput p8, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0oO:I

    iput-boolean p9, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0o:Z

    iput-boolean p10, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0oo:Z

    iput-boolean p11, p0, Lcom/ninja/engine/ra$OooO0O0;->OooOO0o:Z

    return-void
.end method


# virtual methods
.method public OooO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO00o()Landroid/app/PendingIntent;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooOO0O:Landroid/app/PendingIntent;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0o0:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO0OO()[Lcom/ninja/engine/yl;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0Oo:[Lcom/ninja/engine/yl;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()Landroid/os/Bundle;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO00o:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o()Landroidx/core/graphics/drawable/IconCompat;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0O0:Landroidx/core/graphics/drawable/IconCompat;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO:I

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const-string v2, ""

    .line 11
    .line 12
    invoke-static {v1, v2, v0}, Landroidx/core/graphics/drawable/IconCompat;->OooOOo(Landroid/content/res/Resources;Ljava/lang/String;I)Landroidx/core/graphics/drawable/IconCompat;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0O0:Landroidx/core/graphics/drawable/IconCompat;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0O0:Landroidx/core/graphics/drawable/IconCompat;

    .line 19
    .line 20
    return-object v0
.end method

.method public OooO0o0()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oO()[Lcom/ninja/engine/yl;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0OO:[Lcom/ninja/engine/yl;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0oO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0()Ljava/lang/CharSequence;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooOO0:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0O()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooOO0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/ra$OooO0O0;->OooO0oo:Z

    .line 2
    .line 3
    return v0
.end method
