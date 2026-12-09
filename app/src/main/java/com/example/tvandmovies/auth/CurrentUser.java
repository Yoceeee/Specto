package com.example.tvandmovies.auth;

public final class CurrentUser {
    private final AuthSource auth;

    public CurrentUser(AuthSource auth) { this.auth = auth; }

    /** Egyszer, a hívás elején kell meghívni, és a kapott Session-t kell továbbadni. */
    public Session snapshot() {
        return new Session(auth.currentUid());
    }
}