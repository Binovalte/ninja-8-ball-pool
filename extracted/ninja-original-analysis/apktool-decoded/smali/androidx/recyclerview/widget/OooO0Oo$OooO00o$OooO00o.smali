.class public Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;
.super Landroidx/recyclerview/widget/OooO$OooO0O0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooO0Oo$OooO00o;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    invoke-direct {p0}, Landroidx/recyclerview/widget/OooO$OooO0O0;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(II)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOOoo:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo00:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo0o:Landroidx/recyclerview/widget/OooO0Oo;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo;->OooO0O0:Landroidx/recyclerview/widget/OooO0OO;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooO0OO;->OooO0O0()Landroidx/recyclerview/widget/OooO$OooO0o;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/OooO$OooO0o;->OooO00o(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    if-nez p1, :cond_1

    if-nez p2, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
.end method

.method public OooO0O0(II)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOOoo:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo00:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo0o:Landroidx/recyclerview/widget/OooO0Oo;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo;->OooO0O0:Landroidx/recyclerview/widget/OooO0OO;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooO0OO;->OooO0O0()Landroidx/recyclerview/widget/OooO$OooO0o;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/OooO$OooO0o;->OooO0O0(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    if-nez p1, :cond_1

    if-nez p2, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public OooO0OO(II)Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOOoo:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo00:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo0o:Landroidx/recyclerview/widget/OooO0Oo;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo;->OooO0O0:Landroidx/recyclerview/widget/OooO0OO;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/OooO0OO;->OooO0O0()Landroidx/recyclerview/widget/OooO$OooO0o;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Landroidx/recyclerview/widget/OooO$OooO0o;->OooO0OO(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
.end method

.method public OooO0Oo()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOo00:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public OooO0o0()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooO0Oo$OooO00o;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0Oo$OooO00o;->OooOOoo:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method
