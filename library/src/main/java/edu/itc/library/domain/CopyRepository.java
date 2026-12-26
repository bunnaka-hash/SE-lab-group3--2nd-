package edu.itc.library.domain;

import java.util.Optional;

public interface CopyRepository {
    Copy save(Copy copy);
    Optional<Copy> findById(String id);
}
