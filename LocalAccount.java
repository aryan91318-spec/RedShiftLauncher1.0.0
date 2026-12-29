
package net.kdt.pojavlaunch.authenticator.accounts;

import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.regex.Pattern;

public final class LocalAccount {

    private static final Pattern VALID_USERNAME =
        Pattern.compile("[A-Za-z0-9_]{3,16}");

    private final String username;
    private final UUID uuid;

    public LocalAccount(String username) {
        if (username == null ||
            !VALID_USERNAME.matcher(username).matches()) {
            throw new IllegalArgumentException(
                "Username must be 3-16 characters"
            );
        }

        this.username = username;

        this.uuid = UUID.nameUUIDFromBytes(
            ("OfflinePlayer:" + username)
                .getBytes(StandardCharsets.UTF_8)
        );
    }

    public String getUsername() {
        return username;
    }

    public UUID getUUID() {
        return uuid;
    }

    public boolean isOffline() {
        return true;
    }
}
