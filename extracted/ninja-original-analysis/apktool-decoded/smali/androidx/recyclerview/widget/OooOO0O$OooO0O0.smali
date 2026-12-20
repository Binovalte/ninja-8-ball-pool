.class public Landroidx/recyclerview/widget/OooOO0O$OooO0O0;
.super Landroidx/recyclerview/widget/RecyclerView$OooOo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooOO0O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/recyclerview/widget/OooOO0O;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooOO0O;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOO0O$OooO0O0;->OooO00o:Landroidx/recyclerview/widget/OooOO0O;

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OooOo0;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO0O0(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    .line 1
    iget-object p2, p0, Landroidx/recyclerview/widget/OooOO0O$OooO0O0;->OooO00o:Landroidx/recyclerview/widget/OooOO0O;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->computeHorizontalScrollOffset()I

    move-result p3

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollOffset()I

    move-result p1

    invoke-virtual {p2, p3, p1}, Landroidx/recyclerview/widget/OooOO0O;->Oooo0O0(II)V

    return-void
.end method
