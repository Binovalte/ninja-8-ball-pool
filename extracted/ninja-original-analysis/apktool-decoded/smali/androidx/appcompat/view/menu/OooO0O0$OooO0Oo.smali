.class public Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/view/menu/OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/h6;

.field public final OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

.field public final OooO0OO:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/h6;Landroidx/appcompat/view/menu/OooO0o0;I)V
    .locals 0
    .param p1    # Lcom/ninja/engine/h6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/appcompat/view/menu/OooO0o0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o:Lcom/ninja/engine/h6;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO0O0:Landroidx/appcompat/view/menu/OooO0o0;

    .line 7
    .line 8
    iput p3, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO0OO:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o()Landroid/widget/ListView;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/view/menu/OooO0O0$OooO0Oo;->OooO00o:Lcom/ninja/engine/h6;

    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->OooOO0O()Landroid/widget/ListView;

    move-result-object v0

    return-object v0
.end method
