.class public final Lcom/ninja/engine/o0o00Oo;
.super Lcom/ninja/engine/ry;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0o00Oo$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO00o:Landroid/graphics/Typeface;

.field public final OooO0O0:Lcom/ninja/engine/o0o00Oo$OooO00o;

.field public OooO0OO:Z


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0o00Oo$OooO00o;Landroid/graphics/Typeface;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/ry;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/ninja/engine/o0o00Oo;->OooO00o:Landroid/graphics/Typeface;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/ninja/engine/o0o00Oo;->OooO0O0:Lcom/ninja/engine/o0o00Oo$OooO00o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0o00Oo;->OooO00o:Landroid/graphics/Typeface;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o00Oo;->OooO0Oo(Landroid/graphics/Typeface;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0(Landroid/graphics/Typeface;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o00Oo;->OooO0Oo(Landroid/graphics/Typeface;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OooO0OO()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/o0o00Oo;->OooO0OO:Z

    .line 3
    .line 4
    return-void
.end method

.method public final OooO0Oo(Landroid/graphics/Typeface;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0o00Oo;->OooO0OO:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/o0o00Oo;->OooO0O0:Lcom/ninja/engine/o0o00Oo$OooO00o;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lcom/ninja/engine/o0o00Oo$OooO00o;->OooO00o(Landroid/graphics/Typeface;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
