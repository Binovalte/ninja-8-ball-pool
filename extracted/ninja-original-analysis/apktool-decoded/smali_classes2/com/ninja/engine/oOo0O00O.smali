.class public final Lcom/ninja/engine/oOo0O00O;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nEnumEntries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnumEntries.kt\nkotlin/enums/EnumEntriesKt\n+ 2 EnumEntriesJVM.kt\nkotlin/enums/EnumEntriesJVMKt\n*L\n1#1,91:1\n16#2:92\n*S KotlinDebug\n*F\n+ 1 EnumEntries.kt\nkotlin/enums/EnumEntriesKt\n*L\n31#1:92\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEnumEntries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnumEntries.kt\nkotlin/enums/EnumEntriesKt\n+ 2 EnumEntriesJVM.kt\nkotlin/enums/EnumEntriesJVMKt\n*L\n1#1,91:1\n16#2:92\n*S KotlinDebug\n*F\n+ 1 EnumEntries.kt\nkotlin/enums/EnumEntriesKt\n*L\n31#1:92\n*E\n"
.end annotation


# direct methods
.method public static final synthetic OooO00o()Lcom/ninja/engine/oOo0O000;
    .locals 2
    .annotation build Lcom/ninja/engine/ooOOOooo;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Enum<",
            "TT;>;>()",
            "Lcom/ninja/engine/oOo0O000<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x5

    .line 2
    const-string v1, "T"

    .line 3
    .line 4
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOoO0(ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    new-array v0, v0, [Ljava/lang/Enum;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/ninja/engine/oOo0O00O;->OooO0OO([Ljava/lang/Enum;)Lcom/ninja/engine/oOo0O000;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public static final OooO0O0(Lcom/ninja/engine/oo0OO00o;)Lcom/ninja/engine/oOo0O000;
    .locals 1
    .param p0    # Lcom/ninja/engine/oo0OO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.8"
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Enum<",
            "TE;>;>(",
            "Lcom/ninja/engine/oo0OO00o<",
            "[TE;>;)",
            "Lcom/ninja/engine/oOo0O000<",
            "TE;>;"
        }
    .end annotation

    .line 1
    const-string v0, "entriesProvider"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/oOo0oO0o;

    .line 7
    .line 8
    invoke-interface {p0}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, [Ljava/lang/Enum;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOo0oO0o;-><init>([Ljava/lang/Enum;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public static final OooO0OO([Ljava/lang/Enum;)Lcom/ninja/engine/oOo0O000;
    .locals 1
    .param p0    # [Ljava/lang/Enum;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.8"
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Enum<",
            "TE;>;>([TE;)",
            "Lcom/ninja/engine/oOo0O000<",
            "TE;>;"
        }
    .end annotation

    .line 1
    const-string v0, "entries"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/oOo0oO0o;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOo0oO0o;-><init>([Ljava/lang/Enum;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
