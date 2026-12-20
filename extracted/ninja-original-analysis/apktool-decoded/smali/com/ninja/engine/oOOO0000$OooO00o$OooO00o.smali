.class public Lcom/ninja/engine/oOOO0000$OooO00o$OooO00o;
.super Lcom/ninja/engine/o0O0ooO$OooO00o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOOO0000$OooO00o;->OooO0O0(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lcom/ninja/engine/Nx;Lcom/ninja/engine/oO0oOo;Z)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0O0:Lcom/ninja/engine/pI;

.field public final synthetic OooO0OO:Lcom/ninja/engine/oOOO0000$OooO00o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOO0000$OooO00o;Lcom/ninja/engine/pI;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO00o$OooO00o;->OooO0OO:Lcom/ninja/engine/oOOO0000$OooO00o;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oOOO0000$OooO00o$OooO00o;->OooO0O0:Lcom/ninja/engine/pI;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/ninja/engine/o0O0ooO$OooO00o;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/oOOO0000$OooO00o$OooO00o;Lcom/ninja/engine/pI;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOOO0000$OooO00o$OooO00o;->OooO0o0(Lcom/ninja/engine/pI;)V

    return-void
.end method


# virtual methods
.method public OooO0O0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOOO0000$OooO00o$OooO00o;->OooO0OO:Lcom/ninja/engine/oOOO0000$OooO00o;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/ninja/engine/oOOO0000$OooO00o;->OooOOoo:Landroid/widget/ImageView;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/oOOO0000$OooO00o$OooO00o;->OooO0O0:Lcom/ninja/engine/pI;

    .line 6
    .line 7
    new-instance v1, Lcom/ninja/engine/OOOO000;

    .line 8
    .line 9
    invoke-direct {v1, p0, v0}, Lcom/ninja/engine/OOOO000;-><init>(Lcom/ninja/engine/oOOO0000$OooO00o$OooO00o;Lcom/ninja/engine/pI;)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v2, 0x157c

    .line 13
    .line 14
    invoke-virtual {p1, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final synthetic OooO0o0(Lcom/ninja/engine/pI;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOO0000$OooO00o$OooO00o;->OooO0OO:Lcom/ninja/engine/oOOO0000$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oOOO0000$OooO00o;->OooOo00:Lcom/ninja/engine/oOOO0000;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->o00o0O()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/ninja/engine/pI;->isRunning()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/ninja/engine/pI;->OooOo0o()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method
