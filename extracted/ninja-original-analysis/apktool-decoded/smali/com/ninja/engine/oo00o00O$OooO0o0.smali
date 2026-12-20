.class public final Lcom/ninja/engine/oo00o00O$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oo00o00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0o0"
.end annotation


# instance fields
.field public final OooO00o:Landroid/graphics/Typeface;

.field public final OooO0O0:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ninja/engine/oo00o00O$OooO0o0;->OooO00o:Landroid/graphics/Typeface;

    iput p1, p0, Lcom/ninja/engine/oo00o00O$OooO0o0;->OooO0O0:I

    return-void
.end method

.method public constructor <init>(Landroid/graphics/Typeface;)V
    .locals 0
    .param p1    # Landroid/graphics/Typeface;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oo00o00O$OooO0o0;->OooO00o:Landroid/graphics/Typeface;

    const/4 p1, 0x0

    iput p1, p0, Lcom/ninja/engine/oo00o00O$OooO0o0;->OooO0O0:I

    return-void
.end method


# virtual methods
.method public OooO00o()Z
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo00o00O$OooO0o0;->OooO0O0:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method
