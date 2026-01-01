package com.company.oms.user.specification;

import com.company.oms.user.entity.UserEntity;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

/**
 * UserSpecification builds dynamic filters for user search.
 *
 * IMPORTANT:
 * - Always filters active users by default
 * - Supports optional query parameters
 */
public class UserSpecification {

    public static Specification<UserEntity> filterUsers(
            String name,
            String email,
            Boolean active) {

        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            // ✅ ALWAYS enforce active = true by default
            if (active == null) {
                predicates.add(cb.isTrue(root.get("active")));
            } else {
                predicates.add(cb.equal(root.get("active"), active));
            }

            if (name != null && !name.isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("name")),
                                "%" + name.toLowerCase() + "%"));
            }

            if (email != null && !email.isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("email")),
                                "%" + email.toLowerCase() + "%"));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
