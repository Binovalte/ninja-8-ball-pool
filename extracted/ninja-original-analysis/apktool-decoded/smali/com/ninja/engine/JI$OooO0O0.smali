.class public Lcom/ninja/engine/JI$OooO0O0;
.super Lcom/ninja/engine/VG;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/JI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/JI;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/JI;)V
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
    iput-object p1, p0, Lcom/ninja/engine/JI$OooO0O0;->OooO00o:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/VG;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0O0(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/JI$OooO0O0;->OooO00o:Lcom/ninja/engine/JI;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p1, Lcom/ninja/engine/JI;->Oooo00o:Lcom/ninja/engine/TG;

    .line 5
    .line 6
    iget-object p1, p1, Lcom/ninja/engine/JI;->OooOOO0:Landroidx/appcompat/widget/ActionBarContainer;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
