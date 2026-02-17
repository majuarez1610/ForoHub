package com.service.ForoHub.domain.topic;

/**
 * Topic lifecycle status.
 * Must match the VARCHAR(30) column "status" in the database.
 */
public enum TopicStatus {
    OPEN,
    CLOSED,
    ARCHIVED
}
