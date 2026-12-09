package com.example.tvandmovies.auth;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class CurrentUserTest {

    /** Test double: the UID can be changed during the test. */
    private static final class FakeAuthSource implements AuthSource {
        private String uid;

        FakeAuthSource(String uid) {
            this.uid = uid;
        }
        void setUid(String uid) {
            this.uid = uid;
        }
        @Override
        public String currentUid() {
            return uid;
        }
    }

    @Test
    public void snapshot_whenSignedIn_isSignedIn() {
        CurrentUser currentUser = new CurrentUser(new FakeAuthSource("abc123"));
        Session session = currentUser.snapshot();
        assertTrue(session.isSignedIn());
    }

    @Test
    public void snapshot_whenSignedIn_localKeyIsUid() {
        CurrentUser currentUser = new CurrentUser(new FakeAuthSource("abc123"));
        Session session = currentUser.snapshot();
        assertEquals("abc123", session.localKey());
    }

    @Test
    public void snapshot_whenSignedOut_isNotSignedIn() {
        CurrentUser currentUser = new CurrentUser(new FakeAuthSource(null));
        Session session = currentUser.snapshot();
        assertFalse(session.isSignedIn());
    }

    @Test
    public void snapshot_whenSignedOut_localKeyIsGuest() {
        CurrentUser currentUser = new CurrentUser(new FakeAuthSource(null));
        Session session = currentUser.snapshot();
        assertEquals("guest", session.localKey());
    }

    @Test
    public void guestKey_matchesStoredRoomValue() {
        // Guest data is stored under this key in Room; changing it would orphan existing rows.
        assertEquals("guest", Session.GUEST_KEY);
    }

    @Test
    public void snapshot_whenAuthChangesLater_keepsOriginalState() {
        FakeAuthSource auth = new FakeAuthSource("abc123");
        CurrentUser currentUser = new CurrentUser(auth);

        Session before = currentUser.snapshot();
        auth.setUid(null);

        assertEquals("abc123", before.localKey());
        assertTrue(before.isSignedIn());
    }

    @Test
    public void snapshot_calledAgain_readsCurrentState() {
        FakeAuthSource auth = new FakeAuthSource(null);
        CurrentUser currentUser = new CurrentUser(auth);

        auth.setUid("xyz789");
        Session after = currentUser.snapshot();

        assertTrue(after.isSignedIn());
        assertEquals("xyz789", after.localKey());
    }
}