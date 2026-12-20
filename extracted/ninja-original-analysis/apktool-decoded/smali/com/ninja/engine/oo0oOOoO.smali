.class public Lcom/ninja/engine/oo0oOOoO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oo0oOOoO$OooO00o;,
        Lcom/ninja/engine/oo0oOOoO$OooO0O0;,
        Lcom/ninja/engine/oo0oOOoO$OooO0OO;
    }
.end annotation


# static fields
.field public static final OooO:I = 0x7

.field public static final OooO0O0:I = 0x0

.field public static final OooO0OO:I = 0x1

.field public static final OooO0Oo:I = 0x2

.field public static final OooO0o:I = 0x4

.field public static final OooO0o0:I = 0x3

.field public static final OooO0oO:I = 0x5

.field public static final OooO0oo:I = 0x6

.field public static final OooOO0:I = 0x8

.field public static final OooOO0O:I = 0x8

.field public static final OooOO0o:I = 0x1

.field public static final OooOOO:I = 0x4

.field public static final OooOOO0:I = 0x2

.field public static final OooOOOO:I = 0x8

.field public static final OooOOOo:I = 0x10

.field public static final OooOOo:I = 0x40

.field public static final OooOOo0:I = 0x20

.field public static final OooOOoo:I = 0x80

.field public static final OooOo0:I = 0x1ff

.field public static final OooOo00:I = 0x100


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oo0oOOoO$OooO0O0;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, v0}, Lcom/ninja/engine/oo0oOOoO;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x18

    if-lt v0, v1, :cond_0

    new-instance v0, Lcom/ninja/engine/oo0oOOoO$OooO00o;

    invoke-direct {v0, p1}, Lcom/ninja/engine/oo0oOOoO$OooO00o;-><init>(I)V

    iput-object v0, p0, Lcom/ninja/engine/oo0oOOoO;->OooO00o:Lcom/ninja/engine/oo0oOOoO$OooO0O0;

    goto :goto_0

    :cond_0
    new-instance p1, Lcom/ninja/engine/oo0oOOoO$OooO0O0;

    invoke-direct {p1}, Lcom/ninja/engine/oo0oOOoO$OooO0O0;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oo0oOOoO;->OooO00o:Lcom/ninja/engine/oo0oOOoO$OooO0O0;

    :goto_0
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/app/Activity;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOoO;->OooO00o:Lcom/ninja/engine/oo0oOOoO$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOoO$OooO0O0;->OooO00o(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0()[Landroid/util/SparseIntArray;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOoO;->OooO00o:Lcom/ninja/engine/oo0oOOoO$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOoO$OooO0O0;->OooO0O0()[Landroid/util/SparseIntArray;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0OO(Landroid/app/Activity;)[Landroid/util/SparseIntArray;
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOoO;->OooO00o:Lcom/ninja/engine/oo0oOOoO$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo0oOOoO$OooO0O0;->OooO0OO(Landroid/app/Activity;)[Landroid/util/SparseIntArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0Oo()[Landroid/util/SparseIntArray;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOoO;->OooO00o:Lcom/ninja/engine/oo0oOOoO$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOoO$OooO0O0;->OooO0Oo()[Landroid/util/SparseIntArray;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0o0()[Landroid/util/SparseIntArray;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOOoO;->OooO00o:Lcom/ninja/engine/oo0oOOoO$OooO0O0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oo0oOOoO$OooO0O0;->OooO0o0()[Landroid/util/SparseIntArray;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
