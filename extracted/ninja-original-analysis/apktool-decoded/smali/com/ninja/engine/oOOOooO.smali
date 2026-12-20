.class public abstract Lcom/ninja/engine/oOOOooO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oOOOooO$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lcom/ninja/engine/o0OO0OoO;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/o0OO0OoO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TS;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0OO0OoO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oOOOooO;->OooO00o:Lcom/ninja/engine/o0OO0OoO;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public abstract OooO00o(Landroid/graphics/Canvas;Landroid/graphics/Rect;FZZ)V
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = -1.0
            to = 1.0
        .end annotation
    .end param
.end method

.method public abstract OooO0O0(Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param
.end method

.method public abstract OooO0OO(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/ninja/engine/oOOOooO$OooO00o;I)V
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oOOOooO$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param
.end method

.method public abstract OooO0Oo(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Paint;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p4    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p5    # I
        .annotation build Lcom/ninja/engine/oO0000O;
        .end annotation
    .end param
    .param p6    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param
    .param p7    # I
        .annotation build Lcom/ninja/engine/yi;
        .end annotation
    .end param
.end method

.method public abstract OooO0o()I
.end method

.method public abstract OooO0o0()I
.end method

.method public OooO0oO(Landroid/graphics/Canvas;Landroid/graphics/Rect;FZZ)V
    .locals 1
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Rect;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOooO;->OooO00o:Lcom/ninja/engine/o0OO0OoO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o0OO0OoO;->OooO0o0()V

    .line 4
    .line 5
    .line 6
    invoke-virtual/range {p0 .. p5}, Lcom/ninja/engine/oOOOooO;->OooO00o(Landroid/graphics/Canvas;Landroid/graphics/Rect;FZZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
