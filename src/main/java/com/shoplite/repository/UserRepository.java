
package com.shoplite.repository;

import com.shoplite.model.*;
import java.util.*;

public interface UserRepository {
    Optional<User> findByUsername(String username);
    List<User> findAll();
}

