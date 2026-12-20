.class public Lcom/ninja/engine/o00o0oo$OooO00o;
.super Lcom/ninja/engine/Lm$OooO0o;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o00o0oo;->OooOoo(Landroid/content/Context;Lcom/ninja/engine/Sz;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:I

.field public final synthetic OooO0O0:I

.field public final synthetic OooO0OO:Ljava/lang/ref/WeakReference;

.field public final synthetic OooO0Oo:Lcom/ninja/engine/o00o0oo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00o0oo;IILjava/lang/ref/WeakReference;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o00o0oo$OooO00o;->OooO0Oo:Lcom/ninja/engine/o00o0oo;

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/o00o0oo$OooO00o;->OooO00o:I

    .line 4
    .line 5
    iput p3, p0, Lcom/ninja/engine/o00o0oo$OooO00o;->OooO0O0:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/o00o0oo$OooO00o;->OooO0OO:Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/ninja/engine/Lm$OooO0o;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO(Landroid/graphics/Typeface;)V
    .locals 2
    .param p1    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    iget v0, p0, Lcom/ninja/engine/o00o0oo$OooO00o;->OooO00o:I

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    iget v1, p0, Lcom/ninja/engine/o00o0oo$OooO00o;->OooO0O0:I

    .line 13
    .line 14
    and-int/lit8 v1, v1, 0x2

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    :goto_0
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00o0oo$OooO0o;->OooO00o(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/o00o0oo$OooO00o;->OooO0Oo:Lcom/ninja/engine/o00o0oo;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/ninja/engine/o00o0oo$OooO00o;->OooO0OO:Ljava/lang/ref/WeakReference;

    .line 28
    .line 29
    invoke-virtual {v0, v1, p1}, Lcom/ninja/engine/o00o0oo;->OooOOO(Ljava/lang/ref/WeakReference;Landroid/graphics/Typeface;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public OooO0oo(I)V
    .locals 0

    .line 1
    return-void
.end method
