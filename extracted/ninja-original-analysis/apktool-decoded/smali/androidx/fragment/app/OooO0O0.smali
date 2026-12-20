.class public final Landroidx/fragment/app/OooO0O0;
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


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Landroidx/fragment/app/OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public static final Oooo00O:Ljava/lang/String; = "FragmentManager"


# instance fields
.field public final OooOOoo:[I

.field public final OooOo:Ljava/lang/String;

.field public final OooOo0:[I

.field public final OooOo00:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOo0O:[I

.field public final OooOo0o:I

.field public final OooOoO:I

.field public final OooOoO0:I

.field public final OooOoOO:Ljava/lang/CharSequence;

.field public final OooOoo:Ljava/lang/CharSequence;

.field public final OooOoo0:I

.field public final OooOooO:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final OooOooo:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final Oooo000:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/fragment/app/OooO0O0$OooO00o;

    invoke-direct {v0}, Landroidx/fragment/app/OooO0O0$OooO00o;-><init>()V

    sput-object v0, Landroidx/fragment/app/OooO0O0;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/os/Parcel;->createIntArray()[I

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOOoo:[I

    invoke-virtual {p1}, Landroid/os/Parcel;->createStringArrayList()Ljava/util/ArrayList;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {p1}, Landroid/os/Parcel;->createIntArray()[I

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOo0:[I

    invoke-virtual {p1}, Landroid/os/Parcel;->createIntArray()[I

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOo0O:[I

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Landroidx/fragment/app/OooO0O0;->OooOo0o:I

    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOo:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Landroidx/fragment/app/OooO0O0;->OooOoO0:I

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    iput v0, p0, Landroidx/fragment/app/OooO0O0;->OooOoO:I

    sget-object v0, Landroid/text/TextUtils;->CHAR_SEQUENCE_CREATOR:Landroid/os/Parcelable$Creator;

    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    iput-object v1, p0, Landroidx/fragment/app/OooO0O0;->OooOoOO:Ljava/lang/CharSequence;

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    iput v1, p0, Landroidx/fragment/app/OooO0O0;->OooOoo0:I

    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOoo:Ljava/lang/CharSequence;

    invoke-virtual {p1}, Landroid/os/Parcel;->createStringArrayList()Ljava/util/ArrayList;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOooO:Ljava/util/ArrayList;

    invoke-virtual {p1}, Landroid/os/Parcel;->createStringArrayList()Ljava/util/ArrayList;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOooo:Ljava/util/ArrayList;

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, Landroidx/fragment/app/OooO0O0;->Oooo000:Z

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/OooO00o;)V
    .locals 8

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, Landroidx/fragment/app/OooOO0;->OooO0OO:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    mul-int/lit8 v1, v0, 0x6

    new-array v1, v1, [I

    iput-object v1, p0, Landroidx/fragment/app/OooO0O0;->OooOOoo:[I

    iget-boolean v1, p1, Landroidx/fragment/app/OooOO0;->OooO:Z

    if-eqz v1, :cond_2

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v1, p0, Landroidx/fragment/app/OooO0O0;->OooOo00:Ljava/util/ArrayList;

    new-array v1, v0, [I

    iput-object v1, p0, Landroidx/fragment/app/OooO0O0;->OooOo0:[I

    new-array v1, v0, [I

    iput-object v1, p0, Landroidx/fragment/app/OooO0O0;->OooOo0O:[I

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    iget-object v3, p1, Landroidx/fragment/app/OooOO0;->OooO0OO:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/OooOO0$OooO00o;

    iget-object v4, p0, Landroidx/fragment/app/OooO0O0;->OooOOoo:[I

    add-int/lit8 v5, v2, 0x1

    iget v6, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO00o:I

    aput v6, v4, v2

    iget-object v4, p0, Landroidx/fragment/app/OooO0O0;->OooOo00:Ljava/util/ArrayList;

    iget-object v6, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0O0:Landroidx/fragment/app/Fragment;

    if-eqz v6, :cond_0

    iget-object v6, v6, Landroidx/fragment/app/Fragment;->OooOo:Ljava/lang/String;

    goto :goto_1

    :cond_0
    const/4 v6, 0x0

    :goto_1
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, p0, Landroidx/fragment/app/OooO0O0;->OooOOoo:[I

    add-int/lit8 v6, v2, 0x2

    iget-boolean v7, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0OO:Z

    aput v7, v4, v5

    add-int/lit8 v5, v2, 0x3

    iget v7, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0Oo:I

    aput v7, v4, v6

    add-int/lit8 v6, v2, 0x4

    iget v7, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0o0:I

    aput v7, v4, v5

    add-int/lit8 v5, v2, 0x5

    iget v7, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0o:I

    aput v7, v4, v6

    add-int/lit8 v2, v2, 0x6

    iget v6, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0oO:I

    aput v6, v4, v5

    iget-object v4, p0, Landroidx/fragment/app/OooO0O0;->OooOo0:[I

    iget-object v5, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aput v5, v4, v1

    iget-object v4, p0, Landroidx/fragment/app/OooO0O0;->OooOo0O:[I

    iget-object v3, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO:Landroidx/lifecycle/OooO0oo$OooO0O0;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aput v3, v4, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iget v0, p1, Landroidx/fragment/app/OooOO0;->OooO0oo:I

    iput v0, p0, Landroidx/fragment/app/OooO0O0;->OooOo0o:I

    iget-object v0, p1, Landroidx/fragment/app/OooOO0;->OooOO0O:Ljava/lang/String;

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOo:Ljava/lang/String;

    iget v0, p1, Landroidx/fragment/app/OooO00o;->Oooo:I

    iput v0, p0, Landroidx/fragment/app/OooO0O0;->OooOoO0:I

    iget v0, p1, Landroidx/fragment/app/OooOO0;->OooOO0o:I

    iput v0, p0, Landroidx/fragment/app/OooO0O0;->OooOoO:I

    iget-object v0, p1, Landroidx/fragment/app/OooOO0;->OooOOO0:Ljava/lang/CharSequence;

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOoOO:Ljava/lang/CharSequence;

    iget v0, p1, Landroidx/fragment/app/OooOO0;->OooOOO:I

    iput v0, p0, Landroidx/fragment/app/OooO0O0;->OooOoo0:I

    iget-object v0, p1, Landroidx/fragment/app/OooOO0;->OooOOOO:Ljava/lang/CharSequence;

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOoo:Ljava/lang/CharSequence;

    iget-object v0, p1, Landroidx/fragment/app/OooOO0;->OooOOOo:Ljava/util/ArrayList;

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOooO:Ljava/util/ArrayList;

    iget-object v0, p1, Landroidx/fragment/app/OooOO0;->OooOOo0:Ljava/util/ArrayList;

    iput-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOooo:Ljava/util/ArrayList;

    iget-boolean p1, p1, Landroidx/fragment/app/OooOO0;->OooOOo:Z

    iput-boolean p1, p0, Landroidx/fragment/app/OooO0O0;->Oooo000:Z

    return-void

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Not on back stack"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final OooO00o(Landroidx/fragment/app/OooO00o;)V
    .locals 9
    .param p1    # Landroidx/fragment/app/OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    iget-object v3, p0, Landroidx/fragment/app/OooO0O0;->OooOOoo:[I

    array-length v3, v3

    const/4 v4, 0x1

    if-ge v1, v3, :cond_2

    new-instance v3, Landroidx/fragment/app/OooOO0$OooO00o;

    invoke-direct {v3}, Landroidx/fragment/app/OooOO0$OooO00o;-><init>()V

    iget-object v5, p0, Landroidx/fragment/app/OooO0O0;->OooOOoo:[I

    add-int/lit8 v6, v1, 0x1

    aget v5, v5, v1

    iput v5, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO00o:I

    const/4 v5, 0x2

    invoke-static {v5}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v5

    if-eqz v5, :cond_0

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Instantiate "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v7, " op #"

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, " base fragment #"

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, p0, Landroidx/fragment/app/OooO0O0;->OooOOoo:[I

    aget v7, v7, v6

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    :cond_0
    invoke-static {}, Landroidx/lifecycle/OooO0oo$OooO0O0;->values()[Landroidx/lifecycle/OooO0oo$OooO0O0;

    move-result-object v5

    iget-object v7, p0, Landroidx/fragment/app/OooO0O0;->OooOo0:[I

    aget v7, v7, v2

    aget-object v5, v5, v7

    iput-object v5, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0oo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    invoke-static {}, Landroidx/lifecycle/OooO0oo$OooO0O0;->values()[Landroidx/lifecycle/OooO0oo$OooO0O0;

    move-result-object v5

    iget-object v7, p0, Landroidx/fragment/app/OooO0O0;->OooOo0O:[I

    aget v7, v7, v2

    aget-object v5, v5, v7

    iput-object v5, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO:Landroidx/lifecycle/OooO0oo$OooO0O0;

    iget-object v5, p0, Landroidx/fragment/app/OooO0O0;->OooOOoo:[I

    add-int/lit8 v7, v1, 0x2

    aget v6, v5, v6

    if-eqz v6, :cond_1

    goto :goto_1

    :cond_1
    const/4 v4, 0x0

    :goto_1
    iput-boolean v4, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0OO:Z

    add-int/lit8 v4, v1, 0x3

    aget v6, v5, v7

    iput v6, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0Oo:I

    add-int/lit8 v7, v1, 0x4

    aget v4, v5, v4

    iput v4, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0o0:I

    add-int/lit8 v8, v1, 0x5

    aget v7, v5, v7

    iput v7, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0o:I

    add-int/lit8 v1, v1, 0x6

    aget v5, v5, v8

    iput v5, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0oO:I

    iput v6, p1, Landroidx/fragment/app/OooOO0;->OooO0Oo:I

    iput v4, p1, Landroidx/fragment/app/OooOO0;->OooO0o0:I

    iput v7, p1, Landroidx/fragment/app/OooOO0;->OooO0o:I

    iput v5, p1, Landroidx/fragment/app/OooOO0;->OooO0oO:I

    invoke-virtual {p1, v3}, Landroidx/fragment/app/OooOO0;->OooOOO0(Landroidx/fragment/app/OooOO0$OooO00o;)V

    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_2
    iget v0, p0, Landroidx/fragment/app/OooO0O0;->OooOo0o:I

    iput v0, p1, Landroidx/fragment/app/OooOO0;->OooO0oo:I

    iget-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOo:Ljava/lang/String;

    iput-object v0, p1, Landroidx/fragment/app/OooOO0;->OooOO0O:Ljava/lang/String;

    iput-boolean v4, p1, Landroidx/fragment/app/OooOO0;->OooO:Z

    iget v0, p0, Landroidx/fragment/app/OooO0O0;->OooOoO:I

    iput v0, p1, Landroidx/fragment/app/OooOO0;->OooOO0o:I

    iget-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOoOO:Ljava/lang/CharSequence;

    iput-object v0, p1, Landroidx/fragment/app/OooOO0;->OooOOO0:Ljava/lang/CharSequence;

    iget v0, p0, Landroidx/fragment/app/OooO0O0;->OooOoo0:I

    iput v0, p1, Landroidx/fragment/app/OooOO0;->OooOOO:I

    iget-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOoo:Ljava/lang/CharSequence;

    iput-object v0, p1, Landroidx/fragment/app/OooOO0;->OooOOOO:Ljava/lang/CharSequence;

    iget-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOooO:Ljava/util/ArrayList;

    iput-object v0, p1, Landroidx/fragment/app/OooOO0;->OooOOOo:Ljava/util/ArrayList;

    iget-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOooo:Ljava/util/ArrayList;

    iput-object v0, p1, Landroidx/fragment/app/OooOO0;->OooOOo0:Ljava/util/ArrayList;

    iget-boolean v0, p0, Landroidx/fragment/app/OooO0O0;->Oooo000:Z

    iput-boolean v0, p1, Landroidx/fragment/app/OooOO0;->OooOOo:Z

    return-void
.end method

.method public OooO0O0(Landroidx/fragment/app/FragmentManager;)Landroidx/fragment/app/OooO00o;
    .locals 4
    .param p1    # Landroidx/fragment/app/FragmentManager;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroidx/fragment/app/OooO00o;

    invoke-direct {v0, p1}, Landroidx/fragment/app/OooO00o;-><init>(Landroidx/fragment/app/FragmentManager;)V

    invoke-virtual {p0, v0}, Landroidx/fragment/app/OooO0O0;->OooO00o(Landroidx/fragment/app/OooO00o;)V

    iget v1, p0, Landroidx/fragment/app/OooO0O0;->OooOoO0:I

    iput v1, v0, Landroidx/fragment/app/OooO00o;->Oooo:I

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Landroidx/fragment/app/OooO0O0;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    iget-object v2, p0, Landroidx/fragment/app/OooO0O0;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_0

    iget-object v3, v0, Landroidx/fragment/app/OooOO0;->OooO0OO:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/fragment/app/OooOO0$OooO00o;

    invoke-virtual {p1, v2}, Landroidx/fragment/app/FragmentManager;->o00Ooo(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v2

    iput-object v2, v3, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0O0:Landroidx/fragment/app/Fragment;

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Landroidx/fragment/app/OooO00o;->OoooOO0(I)V

    return-object v0
.end method

.method public OooO0oO(Landroidx/fragment/app/FragmentManager;Ljava/util/Map;)Landroidx/fragment/app/OooO00o;
    .locals 3
    .param p1    # Landroidx/fragment/app/FragmentManager;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/FragmentManager;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/fragment/app/Fragment;",
            ">;)",
            "Landroidx/fragment/app/OooO00o;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroidx/fragment/app/OooO00o;

    invoke-direct {v0, p1}, Landroidx/fragment/app/OooO00o;-><init>(Landroidx/fragment/app/FragmentManager;)V

    invoke-virtual {p0, v0}, Landroidx/fragment/app/OooO0O0;->OooO00o(Landroidx/fragment/app/OooO00o;)V

    const/4 p1, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/fragment/app/OooO0O0;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge p1, v1, :cond_2

    iget-object v1, p0, Landroidx/fragment/app/OooO0O0;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_1

    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/Fragment;

    if-eqz v2, :cond_0

    iget-object v1, v0, Landroidx/fragment/app/OooOO0;->OooO0OO:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/OooOO0$OooO00o;

    iput-object v2, v1, Landroidx/fragment/app/OooOO0$OooO00o;->OooO0O0:Landroidx/fragment/app/Fragment;

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Restoring FragmentTransaction "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Landroidx/fragment/app/OooO0O0;->OooOo:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " failed due to missing saved state for Fragment ("

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_1
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_2
    return-object v0
.end method

.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 1

    iget-object p2, p0, Landroidx/fragment/app/OooO0O0;->OooOOoo:[I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeIntArray([I)V

    iget-object p2, p0, Landroidx/fragment/app/OooO0O0;->OooOo00:Ljava/util/ArrayList;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeStringList(Ljava/util/List;)V

    iget-object p2, p0, Landroidx/fragment/app/OooO0O0;->OooOo0:[I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeIntArray([I)V

    iget-object p2, p0, Landroidx/fragment/app/OooO0O0;->OooOo0O:[I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeIntArray([I)V

    iget p2, p0, Landroidx/fragment/app/OooO0O0;->OooOo0o:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget-object p2, p0, Landroidx/fragment/app/OooO0O0;->OooOo:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    iget p2, p0, Landroidx/fragment/app/OooO0O0;->OooOoO0:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Landroidx/fragment/app/OooO0O0;->OooOoO:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget-object p2, p0, Landroidx/fragment/app/OooO0O0;->OooOoOO:Ljava/lang/CharSequence;

    const/4 v0, 0x0

    invoke-static {p2, p1, v0}, Landroid/text/TextUtils;->writeToParcel(Ljava/lang/CharSequence;Landroid/os/Parcel;I)V

    iget p2, p0, Landroidx/fragment/app/OooO0O0;->OooOoo0:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget-object p2, p0, Landroidx/fragment/app/OooO0O0;->OooOoo:Ljava/lang/CharSequence;

    invoke-static {p2, p1, v0}, Landroid/text/TextUtils;->writeToParcel(Ljava/lang/CharSequence;Landroid/os/Parcel;I)V

    iget-object p2, p0, Landroidx/fragment/app/OooO0O0;->OooOooO:Ljava/util/ArrayList;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeStringList(Ljava/util/List;)V

    iget-object p2, p0, Landroidx/fragment/app/OooO0O0;->OooOooo:Ljava/util/ArrayList;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeStringList(Ljava/util/List;)V

    iget-boolean p2, p0, Landroidx/fragment/app/OooO0O0;->Oooo000:Z

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    return-void
.end method
