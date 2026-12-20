.class public Lcom/ninja/engine/py$OooO00o;
.super Lcom/ninja/engine/Lm$OooO0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/py;->OooO0oo(Landroid/content/Context;Lcom/ninja/engine/ry;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/ry;

.field public final synthetic OooO0O0:Lcom/ninja/engine/py;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/py;Lcom/ninja/engine/ry;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/py$OooO00o;->OooO0O0:Lcom/ninja/engine/py;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/py$OooO00o;->OooO00o:Lcom/ninja/engine/ry;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/ninja/engine/Lm$OooO0o;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO(Landroid/graphics/Typeface;)V
    .locals 2
    .param p1    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/py$OooO00o;->OooO0O0:Lcom/ninja/engine/py;

    .line 2
    .line 3
    iget v1, v0, Lcom/ninja/engine/py;->OooO0o0:I

    .line 4
    .line 5
    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/py;->OooO0O0(Lcom/ninja/engine/py;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/ninja/engine/py$OooO00o;->OooO0O0:Lcom/ninja/engine/py;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-static {p1, v0}, Lcom/ninja/engine/py;->OooO0OO(Lcom/ninja/engine/py;Z)Z

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/ninja/engine/py$OooO00o;->OooO00o:Lcom/ninja/engine/ry;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/py$OooO00o;->OooO0O0:Lcom/ninja/engine/py;

    .line 21
    .line 22
    invoke-static {v0}, Lcom/ninja/engine/py;->OooO00o(Lcom/ninja/engine/py;)Landroid/graphics/Typeface;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/ry;->OooO0O0(Landroid/graphics/Typeface;Z)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public OooO0oo(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/py$OooO00o;->OooO0O0:Lcom/ninja/engine/py;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/ninja/engine/py;->OooO0OO(Lcom/ninja/engine/py;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/py$OooO00o;->OooO00o:Lcom/ninja/engine/ry;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/ninja/engine/ry;->OooO00o(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
