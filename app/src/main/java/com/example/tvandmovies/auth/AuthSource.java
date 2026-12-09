package com.example.tvandmovies.auth;

public interface AuthSource {
    /** A bejelentkezett felhasználó UID-ja, vagy null, ha nincs bejelentkezve. */

    String currentUid();
}
