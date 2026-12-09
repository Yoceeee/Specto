package com.example.tvandmovies.auth;

public final class Session {
    public static final String GUEST_KEY = "guest";
    private final String uid;

    Session(String uid) { this.uid = uid; }

    /** Felhőszinkronhoz: be van-e jelentkezve. */
    public boolean isSignedIn() { return uid != null; }

    /** Room-kulcshoz: a UID, vagy vendégnél a "guest". */
    public String localKey() { return uid != null ? uid : GUEST_KEY; }
}
