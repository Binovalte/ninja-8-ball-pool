.class public final Lcom/ninja/engine/Gq$OooO00o;
.super Landroid/view/ViewGroup$MarginLayoutParams;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Gq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Gq$OooO00o$OooO00o;
    }
.end annotation


# static fields
# The value of this static final field might be set in the static constructor
.field public static final OooO0O0:I = -0x1

.field public static final OooO0OO:Lcom/ninja/engine/Gq$OooO00o$OooO00o;


# instance fields
.field public OooO00o:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/Gq$OooO00o$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/Gq$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/Gq$OooO00o;->OooO0OO:Lcom/ninja/engine/Gq$OooO00o$OooO00o;

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    sput v0, Lcom/ninja/engine/Gq$OooO00o;->OooO0O0:I

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    const-string v0, "c"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    sget-object v0, Lcom/ninja/engine/Gq$OooO00o;->OooO0OO:Lcom/ninja/engine/Gq$OooO00o$OooO00o;

    invoke-virtual {v0}, Lcom/ninja/engine/Gq$OooO00o$OooO00o;->OooO00o()I

    move-result v1

    iput v1, p0, Lcom/ninja/engine/Gq$OooO00o;->OooO00o:I

    sget-object v1, Lcom/ninja/engine/ek$OooOO0o;->o0O000:[I

    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, Lcom/ninja/engine/ek$OooOO0o;->o0O000O:I

    invoke-virtual {v0}, Lcom/ninja/engine/Gq$OooO00o$OooO00o;->OooO00o()I

    move-result v0

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lcom/ninja/engine/Gq$OooO00o;->OooO00o:I

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public constructor <init>(Landroid/view/ViewGroup$LayoutParams;)V
    .locals 1
    .param p1    # Landroid/view/ViewGroup$LayoutParams;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 2
    const-string v0, "source"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOo0(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    sget-object p1, Lcom/ninja/engine/Gq$OooO00o;->OooO0OO:Lcom/ninja/engine/Gq$OooO00o$OooO00o;

    invoke-virtual {p1}, Lcom/ninja/engine/Gq$OooO00o$OooO00o;->OooO00o()I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/Gq$OooO00o;->OooO00o:I

    return-void
.end method

.method public static final synthetic OooO00o()I
    .locals 1

    .line 1
    sget v0, Lcom/ninja/engine/Gq$OooO00o;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method


# virtual methods
.method public final OooO0O0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Gq$OooO00o;->OooO00o:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0OO(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/Gq$OooO00o;->OooO00o:I

    .line 2
    .line 3
    return-void
.end method
