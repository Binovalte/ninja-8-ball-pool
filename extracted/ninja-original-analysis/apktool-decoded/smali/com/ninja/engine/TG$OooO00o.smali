.class public Lcom/ninja/engine/TG$OooO00o;
.super Lcom/ninja/engine/VG;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/TG;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public OooO00o:Z

.field public OooO0O0:I

.field public final synthetic OooO0OO:Lcom/ninja/engine/TG;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/TG;)V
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
    iput-object p1, p0, Lcom/ninja/engine/TG$OooO00o;->OooO0OO:Lcom/ninja/engine/TG;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/VG;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/ninja/engine/TG$OooO00o;->OooO00o:Z

    .line 8
    .line 9
    iput p1, p0, Lcom/ninja/engine/TG$OooO00o;->OooO0O0:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public OooO0O0(Landroid/view/View;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/ninja/engine/TG$OooO00o;->OooO0O0:I

    .line 2
    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    iput p1, p0, Lcom/ninja/engine/TG$OooO00o;->OooO0O0:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/TG$OooO00o;->OooO0OO:Lcom/ninja/engine/TG;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/ninja/engine/TG;->OooO00o:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lcom/ninja/engine/TG$OooO00o;->OooO0OO:Lcom/ninja/engine/TG;

    .line 18
    .line 19
    iget-object p1, p1, Lcom/ninja/engine/TG;->OooO0Oo:Lcom/ninja/engine/UG;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-interface {p1, v0}, Lcom/ninja/engine/UG;->OooO0O0(Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/TG$OooO00o;->OooO0Oo()V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public OooO0OO(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/TG$OooO00o;->OooO00o:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/ninja/engine/TG$OooO00o;->OooO00o:Z

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/TG$OooO00o;->OooO0OO:Lcom/ninja/engine/TG;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/ninja/engine/TG;->OooO0Oo:Lcom/ninja/engine/UG;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-interface {p1, v0}, Lcom/ninja/engine/UG;->OooO0OO(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public OooO0Oo()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/ninja/engine/TG$OooO00o;->OooO0O0:I

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/ninja/engine/TG$OooO00o;->OooO00o:Z

    .line 5
    .line 6
    iget-object v0, p0, Lcom/ninja/engine/TG$OooO00o;->OooO0OO:Lcom/ninja/engine/TG;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/TG;->OooO0O0()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
