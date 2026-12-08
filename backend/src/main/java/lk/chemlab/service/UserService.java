package lk.chemlab.service;

import lk.chemlab.domain.AppUser;
import lk.chemlab.domain.Repositories;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {
    private final Repositories.Users users;

    public UserService(Repositories.Users users) { this.users = users; }

    /** Find the user for this install, creating one on first contact. */
    @Transactional
    public AppUser forDevice(String deviceId) {
        if (deviceId == null || !deviceId.matches("[A-Za-z0-9-]{8,64}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing or invalid X-Device-Id");
        }
        return users.findByDeviceId(deviceId).orElseGet(() -> users.save(new AppUser(deviceId)));
    }
}
