.class public Lcom/ninja/engine/o000Oo0o$OooO00o;
.super Lcom/ninja/engine/o000Oo0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o000Oo0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO0OO:Landroid/app/ActivityOptions;


# direct methods
.method public constructor <init>(Landroid/app/ActivityOptions;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o000Oo0o;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o000Oo0o$OooO00o;->OooO0OO:Landroid/app/ActivityOptions;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o()Landroid/graphics/Rect;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o000Oo0o$OooO00o;->OooO0OO:Landroid/app/ActivityOptions;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/ninja/engine/o000Oo0o$OooO0Oo;->OooO00o(Landroid/app/ActivityOptions;)Landroid/graphics/Rect;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public OooOO0(Landroid/app/PendingIntent;)V
    .locals 2
    .param p1    # Landroid/app/PendingIntent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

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
    iget-object v0, p0, Lcom/ninja/engine/o000Oo0o$OooO00o;->OooO0OO:Landroid/app/ActivityOptions;

    .line 8
    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/o000Oo0o$OooO0OO;->OooO0OO(Landroid/app/ActivityOptions;Landroid/app/PendingIntent;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public OooOO0O(Landroid/graphics/Rect;)Lcom/ninja/engine/o000Oo0o;
    .locals 2
    .param p1    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Lcom/ninja/engine/o000Oo0o$OooO00o;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/o000Oo0o$OooO00o;->OooO0OO:Landroid/app/ActivityOptions;

    .line 11
    .line 12
    invoke-static {v1, p1}, Lcom/ninja/engine/o000Oo0o$OooO0Oo;->OooO0O0(Landroid/app/ActivityOptions;Landroid/graphics/Rect;)Landroid/app/ActivityOptions;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {v0, p1}, Lcom/ninja/engine/o000Oo0o$OooO00o;-><init>(Landroid/app/ActivityOptions;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public OooOO0o(I)Lcom/ninja/engine/o000Oo0o;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o000Oo0o$OooO00o;->OooO0OO:Landroid/app/ActivityOptions;

    .line 8
    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/o000Oo0o$OooO0o;->OooO00o(Landroid/app/ActivityOptions;I)Landroid/app/ActivityOptions;

    .line 10
    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    const/16 v1, 0x21

    .line 14
    .line 15
    if-lt v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v0, 0x2

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/o000Oo0o$OooO00o;->OooO0OO:Landroid/app/ActivityOptions;

    .line 24
    .line 25
    invoke-static {v0, p1}, Lcom/ninja/engine/o000Oo0o$OooO0o0;->OooO00o(Landroid/app/ActivityOptions;Z)V

    .line 26
    .line 27
    .line 28
    :cond_2
    :goto_1
    return-object p0
.end method

.method public OooOOO()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000Oo0o$OooO00o;->OooO0OO:Landroid/app/ActivityOptions;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/ActivityOptions;->toBundle()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooOOO0(Z)Lcom/ninja/engine/o000Oo0o;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Lcom/ninja/engine/o000Oo0o$OooO00o;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/ninja/engine/o000Oo0o$OooO00o;->OooO0OO:Landroid/app/ActivityOptions;

    .line 11
    .line 12
    invoke-static {v1, p1}, Lcom/ninja/engine/o000Oo0o$OooO0o;->OooO0O0(Landroid/app/ActivityOptions;Z)Landroid/app/ActivityOptions;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {v0, p1}, Lcom/ninja/engine/o000Oo0o$OooO00o;-><init>(Landroid/app/ActivityOptions;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public OooOOOO(Lcom/ninja/engine/o000Oo0o;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o000Oo0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o000Oo0o$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/o000Oo0o$OooO00o;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o000Oo0o$OooO00o;->OooO0OO:Landroid/app/ActivityOptions;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/ninja/engine/o000Oo0o$OooO00o;->OooO0OO:Landroid/app/ActivityOptions;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroid/app/ActivityOptions;->update(Landroid/app/ActivityOptions;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
