package com.endava.md.development.java.internship.functional.service;


import com.endava.md.development.java.internship.functional.domain.Task;

import com.endava.md.development.java.internship.functional.domain.User;

import java.time.Duration;

import java.time.Instant;

import java.util.List;

import java.util.Map;

import java.util.Optional;

public interface TaskService {

    /**

     * Should return list of tasks sorted by creation date descending and then by title ascending.

     *

     * @param tasks list of tasks

     * @return sorted list

     */

    List<Task> sortByCreatedAtDescAndTitleAsc(List<Task> tasks);

    /**

     * Should return list of distinct task titles preserving natural alphabetical order.

     *

     * @param tasks list of tasks

     * @return distinct sorted titles

     */

    List<String> getDistinctTitles(List<Task> tasks);

    /**

     * Should group tasks by assigned user.

     *

     * @param tasks list of tasks

     * @return map of user -> tasks

     */

    Map<User, List<Task>> groupByAssignee(List<Task> tasks);

    /**

     * Should partition tasks by completion flag (true = completed, false = not completed).

     *

     * @param tasks list of tasks

     * @return partitioned map

     */

    Map<Boolean, List<Task>> partitionByCompletion(List<Task> tasks);

    /**

     * Should find task with the longest title (by length). If several tasks share same max length return any.

     *

     * @param tasks list of tasks

     * @return optional of task with longest title

     */

    Optional<Task> findTaskWithLongestTitle(List<Task> tasks);

    /**

     * Should compute average completion time (in days) for completed tasks or -1 if no completed tasks.

     * Completion time = days between createdAt and completedAt.

     *

     * @param tasks list of tasks

     * @return average completion days or -1

     */

    double averageCompletionTimeDays(List<Task> tasks);

    /**

     * Should compute average completion duration for completed tasks.

     *

     * @param tasks list of tasks

     * @return optional of average duration or empty if no completed tasks

     */

    Optional<Duration> averageCompletionDuration(List<Task> tasks);

    /**

     * Should count completed tasks per user (ignore tasks without assignee).

     *

     * @param tasks list of tasks

     * @return map user -> number of completed tasks

     */

    Map<User, Long> countCompletedTasksPerUser(List<Task> tasks);

    /**

     * Should return list of tasks completed strictly between start (inclusive) and end (exclusive) instants.

     *

     * @param tasks list of tasks

     * @param start start instant inclusive

     * @param end   end instant exclusive

     * @return list of tasks completed in interval

     */

    List<Task> getTasksCompletedBetween(List<Task> tasks, Instant start, Instant end);

    /**

     * Should find most recently completed task (max completedAt) among completed ones.

     *

     * @param tasks list of tasks

     * @return optional of most recently completed task

     */

    Optional<Task> getMostRecentlyCompletedTask(List<Task> tasks);

    /**

     * Should find slowest completed task (largest difference completedAt - createdAt).

     *

     * @param tasks list of tasks

     * @return optional of slowest task

     */

    Optional<Task> getSlowestCompletedTask(List<Task> tasks);

    /**

     * Should find fastest completed task (smallest positive difference completedAt - createdAt).

     *

     * @param tasks list of tasks

     * @return optional of fastest task

     */

    Optional<Task> getFastestCompletedTask(List<Task> tasks);

    /**

     * Should return top N longest running incomplete tasks ordered by (now - createdAt) desc.

     * If n <= 0 returns empty list.

     *

     * @param tasks list of tasks

     * @param n     number of tasks to return

     * @return list of top N stale incomplete tasks

     */

    List<Task> getTopNLongestIncompleteTasks(List<Task> tasks, int n);


    /**

     * Should return map of user -> average completion time in days (only counting completed tasks for that user).

     * Users with zero completed tasks should be absent from result.

     *

     * @param tasks list of tasks

     * @return map user -> average completion days

     */

    Map<User, Double> averageCompletionTimePerUser(List<Task> tasks);

    /**

     * Should return list of assignees sorted by number of completed tasks descending and then by last name ascending.

     * Users with zero completed tasks should be excluded.

     *

     * @param tasks list of tasks

     * @return sorted list of users

     */

    List<User> getAssigneesSortedByCompletedTasksDesc(List<Task> tasks);

    /**

     * Should count created tasks per year.

     *

     * @param tasks list of tasks

     * @return map date string -> count

     */

    Map<String, Long> countTasksPerYear(List<Task> tasks);

    /**

     * Should calculate ratio of completed tasks to total tasks as double in range [0,1].

     * Returns 0 if list is empty.

     *

     * @param tasks list of tasks

     * @return completion ratio

     */

    double getCompletionRatio(List<Task> tasks);


    /**

     * Should return list of tasks whose title contains given case-insensitive token.

     * If token is null or blank returns empty list.

     *

     * @param tasks list of tasks

     * @param token search token

     * @return filtered list

     */

    List<Task> searchByTitleContainingIgnoreCase(List<Task> tasks, String token);

}

