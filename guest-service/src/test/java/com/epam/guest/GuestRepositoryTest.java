package com.epam.guest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.epam.guest.entity.User;
import com.epam.guest.repository.GuestRepository;

@DataJpaTest   // ✅ JPA-ONLY TEST — NO FULL SPRING BOOT
class GuestRepositoryTest {

    @Autowired
    private GuestRepository guestRepository;

    @Test
    void testSaveUser() {

        User user = new User();
        user.setUserName("repoTest");
        user.setStatus(true);
        user.setPassword("test");

        User saved = guestRepository.save(user);

        assertNotNull(saved.getId());
    }

    @Test
    void testFindByUserName() {

        User user = new User();
        user.setUserName("repoTest");
        user.setStatus(true);
        user.setPassword("test");

        guestRepository.save(user);

        Optional<User> found = guestRepository.findByUserName("repoTest");

        assertTrue(found.isPresent());
    }
}
