.class public Lcom/ninja/engine/k9$OooOOo0;
.super Landroid/view/View$BaseSavedState;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/k9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOOo0"
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/ninja/engine/k9$OooOOo0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public OooOOoo:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/k9$OooOOo0$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/k9$OooOOo0$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/k9$OooOOo0;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcel;)V

    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/k9$OooOOo0;->OooOOoo:I

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Parcel;Lcom/ninja/engine/k9$OooO0O0;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/k9$OooOOo0;-><init>(Landroid/os/Parcel;)V

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcelable;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcelable;)V

    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/k9$OooOOo0;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/k9$OooOOo0;->OooOOoo:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/k9$OooOOo0;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/k9$OooOOo0;->OooOOoo:I

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View$BaseSavedState;->writeToParcel(Landroid/os/Parcel;I)V

    .line 2
    .line 3
    .line 4
    iget p2, p0, Lcom/ninja/engine/k9$OooOOo0;->OooOOoo:I

    .line 5
    .line 6
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
