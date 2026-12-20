.class public Landroidx/recyclerview/widget/OooO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Landroidx/recyclerview/widget/OooO$OooO0Oo;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/recyclerview/widget/OooO$OooO0Oo;Landroidx/recyclerview/widget/OooO$OooO0Oo;)I
    .locals 0

    .line 1
    iget p1, p1, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO00o:I

    iget p2, p2, Landroidx/recyclerview/widget/OooO$OooO0Oo;->OooO00o:I

    sub-int/2addr p1, p2

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    check-cast p2, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/OooO$OooO00o;->OooO00o(Landroidx/recyclerview/widget/OooO$OooO0Oo;Landroidx/recyclerview/widget/OooO$OooO0Oo;)I

    move-result p1

    return p1
.end method
