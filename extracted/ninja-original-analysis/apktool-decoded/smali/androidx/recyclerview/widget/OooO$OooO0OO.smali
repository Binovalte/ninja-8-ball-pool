.class public Landroidx/recyclerview/widget/OooO$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO00o:[I

.field public final OooO0O0:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-array p1, p1, [I

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO00o:[I

    array-length p1, p1

    div-int/lit8 p1, p1, 0x2

    iput p1, p0, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0O0:I

    return-void
.end method


# virtual methods
.method public OooO00o()[I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO00o:[I

    return-object v0
.end method

.method public OooO0O0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO00o:[I

    invoke-static {v0, p1}, Ljava/util/Arrays;->fill([II)V

    return-void
.end method

.method public OooO0OO(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO00o:[I

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0O0:I

    add-int/2addr p1, v1

    aget p1, v0, p1

    return p1
.end method

.method public OooO0Oo(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO00o:[I

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO0OO;->OooO0O0:I

    add-int/2addr p1, v1

    aput p2, v0, p1

    return-void
.end method
