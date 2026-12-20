.class public Lcom/ninja/engine/VT$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/yworks/util/annotation/Obfuscation;
    applyToMembers = false
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/VT;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/VT;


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

.method public static bridge synthetic OooO00o(Lcom/ninja/engine/VT$OooO0OO;Lcom/ninja/engine/VT;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/VT$OooO0OO;->OooO0oo(Lcom/ninja/engine/VT;)V

    return-void
.end method


# virtual methods
.method public OooO0O0(Lcom/ninja/engine/UT;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/UT;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/VT$OooO0OO;->OooO00o:Lcom/ninja/engine/VT;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/VT$OooO0OO;->OooO00o:Lcom/ninja/engine/VT;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lcom/ninja/engine/UT;->OooO0O0(Lcom/ninja/engine/VT;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooO0OO(Ljava/util/List;)V
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ninja/engine/UT;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/ninja/engine/UT;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/ninja/engine/VT$OooO0OO;->OooO00o:Lcom/ninja/engine/VT;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lcom/ninja/engine/VT$OooO0OO;->OooO00o:Lcom/ninja/engine/VT;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/ninja/engine/UT;->OooO0O0(Lcom/ninja/engine/VT;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public OooO0Oo(I)Lcom/ninja/engine/UT;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/VT$OooO0OO;->OooO00o:Lcom/ninja/engine/VT;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    instance-of v0, p1, Lcom/ninja/engine/UT;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast p1, Lcom/ninja/engine/UT;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method

.method public OooO0o(Lcom/ninja/engine/VT$OooO00o;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/VT$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/VT$OooO0OO;->OooO00o:Lcom/ninja/engine/VT;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/ninja/engine/VT;->OooOo00:Lcom/ninja/engine/VT$OooO00o;

    .line 4
    .line 5
    return-void
.end method

.method public OooO0o0(I)Lcom/ninja/engine/UT;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/VT$OooO0OO;->OooO00o:Lcom/ninja/engine/VT;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/ninja/engine/UT;

    .line 20
    .line 21
    return-object p1
.end method

.method public OooO0oO(Lcom/ninja/engine/VT$OooO0O0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/VT$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/VT$OooO0OO;->OooO00o:Lcom/ninja/engine/VT;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/ninja/engine/VT;->OooOo0:Lcom/ninja/engine/VT$OooO0O0;

    .line 4
    .line 5
    return-void
.end method

.method public final OooO0oo(Lcom/ninja/engine/VT;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/VT$OooO0OO;->OooO00o:Lcom/ninja/engine/VT;

    .line 2
    .line 3
    return-void
.end method
