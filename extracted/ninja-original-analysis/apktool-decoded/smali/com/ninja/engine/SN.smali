.class public interface abstract Lcom/ninja/engine/SN;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/ninja/engine/o0O0Oooo;
    value = "android.content.pm.ParceledListSlice"
.end annotation


# virtual methods
.method public abstract CREATOR()Landroid/os/Parcelable$Creator;
    .annotation runtime Lcom/ninja/engine/o0O0oO0O;
    .end annotation
.end method

.method public abstract _new()Ljava/lang/Object;
    .annotation runtime Lcom/ninja/engine/oo0OOoo;
    .end annotation
.end method

.method public abstract _new(Ljava/util/List;)Ljava/lang/Object;
    .annotation runtime Lcom/ninja/engine/oo0OOoo;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract append(Ljava/lang/Object;)Ljava/lang/Boolean;
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract getList()Ljava/util/List;
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "*>;"
        }
    .end annotation
.end method

.method public abstract isLastSlice()Ljava/lang/Boolean;
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract populateList()Landroid/os/Parcelable;
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract setLastSlice(Z)V
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method
