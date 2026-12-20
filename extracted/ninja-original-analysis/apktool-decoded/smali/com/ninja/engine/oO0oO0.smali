.class public abstract Lcom/ninja/engine/oO0oO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Nx;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oO0oO0$OooO0O0;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroid/view/View;",
        "Z:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Nx<",
        "TZ;>;"
    }
.end annotation


# static fields
.field public static final OooOo:Ljava/lang/String; = "CustomViewTarget"

.field public static final OooOoO0:I
    .annotation build Lcom/ninja/engine/ooOOOoO;
    .end annotation
.end field


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oO0oO0$OooO0O0;

.field public OooOo0:Landroid/view/View$OnAttachStateChangeListener;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooOo00:Landroid/view/View;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public OooOo0O:Z

.field public OooOo0o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/Tj$OooO0oo;->o0ooOO0:I

    .line 2
    .line 3
    sput v0, Lcom/ninja/engine/oO0oO0;->OooOoO0:I

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/view/View;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOo00:Landroid/view/View;

    .line 11
    .line 12
    new-instance v0, Lcom/ninja/engine/oO0oO0$OooO0O0;

    .line 13
    .line 14
    invoke-direct {v0, p1}, Lcom/ninja/engine/oO0oO0$OooO0O0;-><init>(Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOOoo:Lcom/ninja/engine/oO0oO0$OooO0O0;

    .line 18
    .line 19
    return-void
.end method

.method private OooO0OO()Ljava/lang/Object;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOo00:Landroid/view/View;

    .line 2
    .line 3
    sget v1, Lcom/ninja/engine/oO0oO0;->OooOoO0:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private OooO0o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOo0:Landroid/view/View$OnAttachStateChangeListener;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/ninja/engine/oO0oO0;->OooOo0o:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/oO0oO0;->OooOo00:Landroid/view/View;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lcom/ninja/engine/oO0oO0;->OooOo0o:Z

    .line 17
    .line 18
    :cond_1
    :goto_0
    return-void
.end method

.method private OooO0o0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOo0:Landroid/view/View$OnAttachStateChangeListener;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/ninja/engine/oO0oO0;->OooOo0o:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/ninja/engine/oO0oO0;->OooOo00:Landroid/view/View;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lcom/ninja/engine/oO0oO0;->OooOo0o:Z

    .line 17
    .line 18
    :cond_1
    :goto_0
    return-void
.end method

.method private OooOo0(Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOo00:Landroid/view/View;

    .line 2
    .line 3
    sget v1, Lcom/ninja/engine/oO0oO0;->OooOoO0:I

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public final OooO00o()Lcom/ninja/engine/oO0oO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oO0oO0<",
            "TT;TZ;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOo0:Landroid/view/View$OnAttachStateChangeListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Lcom/ninja/engine/oO0oO0$OooO00o;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/oO0oO0$OooO00o;-><init>(Lcom/ninja/engine/oO0oO0;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOo0:Landroid/view/View$OnAttachStateChangeListener;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/ninja/engine/oO0oO0;->OooO0o0()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public OooO0O0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final OooO0Oo()Landroid/view/View;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOo00:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract OooO0oO(Landroid/graphics/drawable/Drawable;)V
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
.end method

.method public final OooO0oo(Lcom/ninja/engine/Dt;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Dt;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOOoo:Lcom/ninja/engine/oO0oO0$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO0oO0$OooO0O0;->OooOO0O(Lcom/ninja/engine/Dt;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final OooOOO()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oO0;->OooOOoo()Lcom/ninja/engine/Ll;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Lcom/ninja/engine/oO0oO0;->OooOo0O:Z

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/ninja/engine/Ll;->clear()V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lcom/ninja/engine/oO0oO0;->OooOo0O:Z

    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public OooOOO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final OooOOOO(Lcom/ninja/engine/Ll;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Ll;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oO0oO0;->OooOo0(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final OooOOOo()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0oO0;->OooOOoo()Lcom/ninja/engine/Ll;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/ninja/engine/Ll;->OooOO0()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/ninja/engine/Ll;->OooOO0O()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final OooOOo(Lcom/ninja/engine/Dt;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Dt;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOOoo:Lcom/ninja/engine/oO0oO0$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oO0oO0$OooO0O0;->OooO0Oo(Lcom/ninja/engine/Dt;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final OooOOo0(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oO0oO0;->OooO0o0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0oO0;->OooO(Landroid/graphics/drawable/Drawable;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final OooOOoo()Lcom/ninja/engine/Ll;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oO0oO0;->OooO0OO()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    instance-of v1, v0, Lcom/ninja/engine/Ll;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Lcom/ninja/engine/Ll;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string v1, "You must not pass non-R.id ids to setTag(id)"

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    return-object v0
.end method

.method public final OooOo00(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOOoo:Lcom/ninja/engine/oO0oO0$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oO0oO0$OooO0O0;->OooO0O0()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oO0oO0;->OooO0oO(Landroid/graphics/drawable/Drawable;)V

    .line 7
    .line 8
    .line 9
    iget-boolean p1, p0, Lcom/ninja/engine/oO0oO0;->OooOo0O:Z

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/ninja/engine/oO0oO0;->OooO0o()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final OooOo0O(I)Lcom/ninja/engine/oO0oO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOOOoO;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/ninja/engine/oO0oO0<",
            "TT;TZ;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    return-object p0
.end method

.method public final OooOo0o()Lcom/ninja/engine/oO0oO0;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oO0oO0<",
            "TT;TZ;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0oO0;->OooOOoo:Lcom/ninja/engine/oO0oO0$OooO0O0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lcom/ninja/engine/oO0oO0$OooO0O0;->OooO0OO:Z

    .line 5
    .line 6
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Target for: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/oO0oO0;->OooOo00:Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method
