.class public final Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooO0o$OooO00o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# instance fields
.field public OooO00o:Z

.field public OooO0O0:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Landroidx/recyclerview/widget/OooO0o$OooO00o;->OooO0OO:Landroidx/recyclerview/widget/OooO0o$OooO00o;

    iget-boolean v1, v0, Landroidx/recyclerview/widget/OooO0o$OooO00o;->OooO00o:Z

    iput-boolean v1, p0, Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO00o;->OooO00o:Z

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0o$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    iput-object v0, p0, Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    return-void
.end method


# virtual methods
.method public OooO00o()Landroidx/recyclerview/widget/OooO0o$OooO00o;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/OooO0o$OooO00o;

    iget-boolean v1, p0, Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO00o;->OooO00o:Z

    iget-object v2, p0, Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/OooO0o$OooO00o;-><init>(ZLandroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;)V

    return-object v0
.end method

.method public OooO0O0(Z)Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO00o;->OooO00o:Z

    return-object p0
.end method

.method public OooO0OO(Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;)Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO00o;
    .locals 0
    .param p1    # Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooO0o$OooO00o$OooO0O0;

    return-object p0
.end method
