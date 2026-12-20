.class public Landroidx/recyclerview/widget/OooO$OooO0oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0oo"
.end annotation


# instance fields
.field public OooO00o:I

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(IIII)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o:I

    iput p2, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0:I

    iput p3, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0OO:I

    iput p4, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0Oo:I

    return-void
.end method


# virtual methods
.method public OooO00o()I
    .locals 2

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0Oo:I

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0OO:I

    sub-int/2addr v0, v1

    return v0
.end method

.method public OooO0O0()I
    .locals 2

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO0O0:I

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO0oo;->OooO00o:I

    sub-int/2addr v0, v1

    return v0
.end method
