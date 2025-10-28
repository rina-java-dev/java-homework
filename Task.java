package com.endava.md.development.java.internship.functional.domain;

import java.time.Instant;

public record Task (

        Long id,

        String title,

        User assignedTo,

        boolean isCompleted,

        Instant createdAt,

        Instant completedAt

){}
