.class public Lcom/ninja/engine/jG$OooO0oo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/jG$OooO0oo;->OooOo0(Landroid/view/View;Lcom/ninja/engine/Fb;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/mJ;

.field public final synthetic OooO0O0:Landroid/view/View;

.field public final synthetic OooO0OO:Lcom/ninja/engine/Fb;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/ninja/engine/Fb;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/jG$OooO0oo$OooO00o;->OooO0O0:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/jG$OooO0oo$OooO00o;->OooO0OO:Lcom/ninja/engine/Fb;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/jG$OooO0oo$OooO00o;->OooO00o:Lcom/ninja/engine/mJ;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 4

    .line 1
    invoke-static {p2, p1}, Lcom/ninja/engine/mJ;->Oooo0o0(Landroid/view/WindowInsets;Landroid/view/View;)Lcom/ninja/engine/mJ;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x1e

    .line 8
    .line 9
    if-ge v1, v2, :cond_0

    .line 10
    .line 11
    iget-object v3, p0, Lcom/ninja/engine/jG$OooO0oo$OooO00o;->OooO0O0:Landroid/view/View;

    .line 12
    .line 13
    invoke-static {p2, v3}, Lcom/ninja/engine/jG$OooO0oo;->OooO00o(Landroid/view/WindowInsets;Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lcom/ninja/engine/jG$OooO0oo$OooO00o;->OooO00o:Lcom/ninja/engine/mJ;

    .line 17
    .line 18
    invoke-virtual {v0, p2}, Lcom/ninja/engine/mJ;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    iget-object p2, p0, Lcom/ninja/engine/jG$OooO0oo$OooO00o;->OooO0OO:Lcom/ninja/engine/Fb;

    .line 25
    .line 26
    invoke-interface {p2, p1, v0}, Lcom/ninja/engine/Fb;->OooO00o(Landroid/view/View;Lcom/ninja/engine/mJ;)Lcom/ninja/engine/mJ;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lcom/ninja/engine/mJ;->Oooo0O0()Landroid/view/WindowInsets;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_0
    iput-object v0, p0, Lcom/ninja/engine/jG$OooO0oo$OooO00o;->OooO00o:Lcom/ninja/engine/mJ;

    .line 36
    .line 37
    iget-object p2, p0, Lcom/ninja/engine/jG$OooO0oo$OooO00o;->OooO0OO:Lcom/ninja/engine/Fb;

    .line 38
    .line 39
    invoke-interface {p2, p1, v0}, Lcom/ninja/engine/Fb;->OooO00o(Landroid/view/View;Lcom/ninja/engine/mJ;)Lcom/ninja/engine/mJ;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    if-lt v1, v2, :cond_1

    .line 44
    .line 45
    invoke-virtual {p2}, Lcom/ninja/engine/mJ;->Oooo0O0()Landroid/view/WindowInsets;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :cond_1
    invoke-static {p1}, Lcom/ninja/engine/jG;->o000O0oO(Landroid/view/View;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Lcom/ninja/engine/mJ;->Oooo0O0()Landroid/view/WindowInsets;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1
.end method
