.class public Landroidx/versionedparcelable/ParcelImpl;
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


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Landroidx/versionedparcelable/ParcelImpl;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/WF;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/versionedparcelable/ParcelImpl$OooO00o;

    invoke-direct {v0}, Landroidx/versionedparcelable/ParcelImpl$OooO00o;-><init>()V

    sput-object v0, Landroidx/versionedparcelable/ParcelImpl;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/UF;

    invoke-direct {v0, p1}, Lcom/ninja/engine/UF;-><init>(Landroid/os/Parcel;)V

    invoke-virtual {v0}, Lcom/ninja/engine/TF;->Oooooo0()Lcom/ninja/engine/WF;

    move-result-object p1

    iput-object p1, p0, Landroidx/versionedparcelable/ParcelImpl;->OooOOoo:Lcom/ninja/engine/WF;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/WF;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/versionedparcelable/ParcelImpl;->OooOOoo:Lcom/ninja/engine/WF;

    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/WF;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/ninja/engine/WF;",
            ">()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/versionedparcelable/ParcelImpl;->OooOOoo:Lcom/ninja/engine/WF;

    .line 2
    .line 3
    return-object v0
.end method

.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    new-instance p2, Lcom/ninja/engine/UF;

    invoke-direct {p2, p1}, Lcom/ninja/engine/UF;-><init>(Landroid/os/Parcel;)V

    iget-object p1, p0, Landroidx/versionedparcelable/ParcelImpl;->OooOOoo:Lcom/ninja/engine/WF;

    invoke-virtual {p2, p1}, Lcom/ninja/engine/TF;->o0000oo0(Lcom/ninja/engine/WF;)V

    return-void
.end method
