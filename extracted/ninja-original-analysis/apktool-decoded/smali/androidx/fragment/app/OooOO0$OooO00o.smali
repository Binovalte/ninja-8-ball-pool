.class public final Landroidx/fragment/app/OooOO0$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/OooOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# instance fields
.field public OooO:Landroidx/lifecycle/OooO0oo$OooO0O0;

.field public OooO00o:I

.field public OooO0O0:Landroidx/fragment/app/Fragment;

.field public OooO0OO:Z

.field public OooO0Oo:I

.field public OooO0o:I

.field public OooO0o0:I

.field public OooO0oO:I

.field public OooO0oo:Landroidx/lifecycle/OooO0oo$OooO0O0;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ILandroidx/fragment/app/Fragment;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO00o:I

    iput-object p2, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0O0:Landroidx/fragment/app/Fragment;

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0OO:Z

    sget-object p1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iput-object p1, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iput-object p1, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO:Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-void
.end method

.method public constructor <init>(ILandroidx/fragment/app/Fragment;Landroidx/lifecycle/OooO0oo$OooO0O0;)V
    .locals 0
    .param p2    # Landroidx/fragment/app/Fragment;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO00o:I

    iput-object p2, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0O0:Landroidx/fragment/app/Fragment;

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0OO:Z

    iget-object p1, p2, Landroidx/fragment/app/Fragment;->Ooooooo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iput-object p1, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iput-object p3, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO:Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-void
.end method

.method public constructor <init>(ILandroidx/fragment/app/Fragment;Z)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO00o:I

    iput-object p2, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0O0:Landroidx/fragment/app/Fragment;

    iput-boolean p3, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0OO:Z

    sget-object p1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0o:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iput-object p1, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iput-object p1, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO:Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/OooOO0$OooO00o;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget v0, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO00o:I

    iput v0, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO00o:I

    iget-object v0, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0O0:Landroidx/fragment/app/Fragment;

    iput-object v0, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0O0:Landroidx/fragment/app/Fragment;

    iget-boolean v0, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0OO:Z

    iput-boolean v0, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0OO:Z

    iget v0, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0Oo:I

    iput v0, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0Oo:I

    iget v0, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0o0:I

    iput v0, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0o0:I

    iget v0, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0o:I

    iput v0, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0o:I

    iget v0, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0oO:I

    iput v0, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0oO:I

    iget-object v0, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iput-object v0, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iget-object p1, p1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iput-object p1, p0, Landroidx/fragment/app/OooOO0$OooO00o;->OooO:Landroidx/lifecycle/OooO0oo$OooO0O0;

    return-void
.end method
