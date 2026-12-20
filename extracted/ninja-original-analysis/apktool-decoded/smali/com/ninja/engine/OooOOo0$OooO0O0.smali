.class public Lcom/ninja/engine/OooOOo0$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/UG;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OooOOo0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooO00o:Z

.field public OooO0O0:I

.field public final synthetic OooO0OO:Lcom/ninja/engine/OooOOo0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OooOOo0;)V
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
    iput-object p1, p0, Lcom/ninja/engine/OooOOo0$OooO0O0;->OooO0OO:Lcom/ninja/engine/OooOOo0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/ninja/engine/OooOOo0$OooO0O0;->OooO00o:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/ninja/engine/OooOOo0$OooO0O0;->OooO00o:Z

    .line 3
    .line 4
    return-void
.end method

.method public OooO0O0(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/OooOOo0$OooO0O0;->OooO00o:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/OooOOo0$OooO0O0;->OooO0OO:Lcom/ninja/engine/OooOOo0;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p1, Lcom/ninja/engine/OooOOo0;->OooOo:Lcom/ninja/engine/SG;

    .line 10
    .line 11
    iget v0, p0, Lcom/ninja/engine/OooOOo0$OooO0O0;->OooO0O0:I

    .line 12
    .line 13
    invoke-static {p1, v0}, Lcom/ninja/engine/OooOOo0;->OooO0O0(Lcom/ninja/engine/OooOOo0;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public OooO0OO(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/OooOOo0$OooO0O0;->OooO0OO:Lcom/ninja/engine/OooOOo0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lcom/ninja/engine/OooOOo0;->OooO00o(Lcom/ninja/engine/OooOOo0;I)V

    .line 5
    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/OooOOo0$OooO0O0;->OooO00o:Z

    .line 8
    .line 9
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/SG;I)Lcom/ninja/engine/OooOOo0$OooO0O0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOOo0$OooO0O0;->OooO0OO:Lcom/ninja/engine/OooOOo0;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/ninja/engine/OooOOo0;->OooOo:Lcom/ninja/engine/SG;

    .line 4
    .line 5
    iput p2, p0, Lcom/ninja/engine/OooOOo0$OooO0O0;->OooO0O0:I

    .line 6
    .line 7
    return-object p0
.end method
