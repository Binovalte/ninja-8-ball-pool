.class public abstract Lcom/ninja/engine/LI$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/LI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/LI$OooO0O0$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0OO:I = 0x0

.field public static final OooO0Oo:I = 0x1


# instance fields
.field public OooO00o:Landroid/view/WindowInsets;

.field public final OooO0O0:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/ninja/engine/LI$OooO0O0;->OooO0O0:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final OooO00o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/LI$OooO0O0;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0O0(Lcom/ninja/engine/LI;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/LI;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/LI;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/LI;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public abstract OooO0Oo(Lcom/ninja/engine/mJ;Ljava/util/List;)Lcom/ninja/engine/mJ;
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/mJ;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/LI;",
            ">;)",
            "Lcom/ninja/engine/mJ;"
        }
    .end annotation
.end method

.method public OooO0o0(Lcom/ninja/engine/LI;Lcom/ninja/engine/LI$OooO00o;)Lcom/ninja/engine/LI$OooO00o;
    .locals 0
    .param p1    # Lcom/ninja/engine/LI;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/LI$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    return-object p2
.end method
