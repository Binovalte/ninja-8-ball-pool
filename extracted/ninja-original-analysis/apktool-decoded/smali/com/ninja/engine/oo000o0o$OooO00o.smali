.class public Lcom/ninja/engine/oo000o0o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo000o0o;->remove()Lcom/ninja/engine/oo000o0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oo000o0o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo000o0o;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo000o0o$OooO00o;->OooOOoo:Lcom/ninja/engine/oo000o0o;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o$OooO00o;->OooOOoo:Lcom/ninja/engine/oo000o0o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo000o0o;->OooOO0o(Lcom/ninja/engine/oo000o0o;)Lcom/ninja/engine/oo000o0O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o$OooO00o;->OooOOoo:Lcom/ninja/engine/oo000o0o;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/ninja/engine/oo000o0o;->OooOO0o(Lcom/ninja/engine/oo000o0o;)Lcom/ninja/engine/oo000o0O;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Lcom/ninja/engine/jG;->o0000oo(Landroid/view/View;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o$OooO00o;->OooOOoo:Lcom/ninja/engine/oo000o0o;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/ninja/engine/oo000o0o;->OooOOO(Lcom/ninja/engine/oo000o0o;)Landroid/widget/FrameLayout;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o$OooO00o;->OooOOoo:Lcom/ninja/engine/oo000o0o;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/ninja/engine/oo000o0o;->OooOOO(Lcom/ninja/engine/oo000o0o;)Landroid/widget/FrameLayout;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, Lcom/ninja/engine/oo000o0o$OooO00o;->OooOOoo:Lcom/ninja/engine/oo000o0o;

    .line 37
    .line 38
    invoke-static {v1}, Lcom/ninja/engine/oo000o0o;->OooOO0o(Lcom/ninja/engine/oo000o0o;)Lcom/ninja/engine/oo000o0O;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/oo000o0o$OooO00o;->OooOOoo:Lcom/ninja/engine/oo000o0o;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-static {v0, v1}, Lcom/ninja/engine/oo000o0o;->OooOOO0(Lcom/ninja/engine/oo000o0o;Lcom/ninja/engine/oo000o0O;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
