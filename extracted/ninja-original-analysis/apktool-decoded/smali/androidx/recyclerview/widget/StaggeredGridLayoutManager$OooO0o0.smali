.class public Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "BanParcelableUsage"
    }
.end annotation

.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/StaggeredGridLayoutManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public OooOOoo:I

.field public OooOo:[I

.field public OooOo0:I

.field public OooOo00:I

.field public OooOo0O:[I

.field public OooOo0o:I

.field public OooOoO:Z

.field public OooOoO0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;",
            ">;"
        }
    .end annotation
.end field

.field public OooOoOO:Z

.field public OooOoo0:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0$OooO00o;

    invoke-direct {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0$OooO00o;-><init>()V

    sput-object v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOOoo:I

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo00:I

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0:I

    if-lez v0, :cond_0

    new-array v0, v0, [I

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0O:[I

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readIntArray([I)V

    :cond_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0o:I

    if-lez v0, :cond_1

    new-array v0, v0, [I

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo:[I

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readIntArray([I)V

    :cond_1
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_2

    const/4 v0, 0x1

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO:Z

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    if-ne v0, v2, :cond_3

    const/4 v0, 0x1

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    :goto_1
    iput-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoOO:Z

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    if-ne v0, v2, :cond_4

    const/4 v1, 0x1

    :cond_4
    iput-boolean v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoo0:Z

    const-class v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0Oo$OooO00o;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO0:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0:I

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0:I

    iget v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOOoo:I

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOOoo:I

    iget v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo00:I

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo00:I

    iget-object v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0O:[I

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0O:[I

    iget v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0o:I

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0o:I

    iget-object v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo:[I

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo:[I

    iget-boolean v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO:Z

    iput-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO:Z

    iget-boolean v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoOO:Z

    iput-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoOO:Z

    iget-boolean v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoo0:Z

    iput-boolean v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoo0:Z

    iget-object p1, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO0:Ljava/util/List;

    iput-object p1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO0:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0O:[I

    const/4 v0, 0x0

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0:I

    const/4 v0, -0x1

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOOoo:I

    iput v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo00:I

    return-void
.end method

.method public OooO0O0()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0O:[I

    const/4 v1, 0x0

    iput v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0:I

    iput v1, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0o:I

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo:[I

    iput-object v0, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO0:Ljava/util/List;

    return-void
.end method

.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    iget p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOOoo:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo00:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0:I

    if-lez p2, :cond_0

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0O:[I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeIntArray([I)V

    :cond_0
    iget p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0o:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo0o:I

    if-lez p2, :cond_1

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOo:[I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeIntArray([I)V

    :cond_1
    iget-boolean p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO:Z

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget-boolean p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoOO:Z

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget-boolean p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoo0:Z

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget-object p2, p0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager$OooO0o0;->OooOoO0:Ljava/util/List;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeList(Ljava/util/List;)V

    return-void
.end method
