.class public Landroidx/recyclerview/widget/OooOoO0$OooO00o;
.super Landroidx/recyclerview/widget/RecyclerView$OooOo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooOoO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public OooO00o:Z

.field public final synthetic OooO0O0:Landroidx/recyclerview/widget/OooOoO0;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooOoO0;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOoO0$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooOoO0;

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOo0;-><init>()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/recyclerview/widget/OooOoO0$OooO00o;->OooO00o:Z

    return-void
.end method


# virtual methods
.method public OooO00o(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OooOo0;->OooO00o(Landroidx/recyclerview/widget/RecyclerView;I)V

    if-nez p2, :cond_0

    iget-boolean p1, p0, Landroidx/recyclerview/widget/OooOoO0$OooO00o;->OooO00o:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/recyclerview/widget/OooOoO0$OooO00o;->OooO00o:Z

    iget-object p1, p0, Landroidx/recyclerview/widget/OooOoO0$OooO00o;->OooO0O0:Landroidx/recyclerview/widget/OooOoO0;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooOoO0;->OooOO0o()V

    :cond_0
    return-void
.end method

.method public OooO0O0(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    if-eqz p3, :cond_1

    :cond_0
    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/recyclerview/widget/OooOoO0$OooO00o;->OooO00o:Z

    :cond_1
    return-void
.end method
