package com.endava.md.development.java.internship.functional.service;

import com.endava.md.development.java.internship.functional.domain.Privilege;
import com.endava.md.development.java.internship.functional.domain.User;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;

public class UserServiceImplementation implements  UserService {
    /**
     * Should return a list of first names sorted in descending order
     *
     * @param users list of users to extract names from
     * @return reverse ordered list of first names
     */
    @Override
    public List<String> getFirstNamesReverseSorted(List<User> users) {
        return null;
    }

    /**
     * Should sort given list of user by age descending
     * and first name ascending
     *
     * @param users list of users to sort
     * @return sorted list of users
     */
    @Override
    public List<User> sortByAgeDescAndNameAsc(List<User> users) {
        return null;
    }

    /**
     * Should return all distinct privileges for given users
     *
     * @param users list of users
     * @return distinct privileges
     */
    @Override
    public List<Privilege> getAllDistinctPrivileges(List<User> users) {
        return null;
    }

    /**
     * Should return optional of user that has UPDATE privilege
     * and age higher that given age
     *
     * @param users list of users
     * @param age   conditional age
     * @return optional of found user or optional empty if user wasn't found
     */
    @Override
    public Optional<User> getUpdateUserWithAgeHigherThan(List<User> users, int age) {
        return Optional.empty();
    }

    /**
     * Should return grouped map by number of user's privileges
     *
     * @param users list of users
     * @return grouped map
     */
    @Override
    public Map<Integer, List<User>> groupByCountOfPrivileges(List<User> users) {
        return null;
    }

    /**
     * Calculates average age for given users
     *
     * @param users list of user
     * @return return average age for users or -1 if empty list is passed
     */
    @Override
    public double getAverageAgeForUsers(List<User> users) {
        return 0;
    }

    /**
     * Should calculate the most frequent last name from list of given users
     *
     * @param users list of users
     * @return optional of most frequent last name (if it encountered at least two times)
     * or optional empty if number of last names is the same or list of users is empty
     */
    @Override
    public Optional<String> getMostFrequentLastName(List<User> users) {
        return Optional.empty();
    }

    /**
     * Filters list of given users by given criteria.
     *
     * @param users      list of users to filter
     * @param predicates predicates for filtering
     * @return filtered list or the same list of users if not predicates were passed
     */
    @Override
    public List<User> filterBy(List<User> users, Predicate<User>... predicates) {
        return null;
    }

    /**
     * Should convert list of users to comma separated values string separated by given delimiter,
     * values are calculated from given map function.
     *
     * @param users     list of users to convert
     * @param delimiter csv delimiter
     * @param mapFun    csv value extractor
     * @return csv string
     */
    @Override
    public String convertTo(List<User> users, String delimiter, Function<User, String> mapFun) {
        return null;
    }

    /**
     * Should return grouped map by user privileges.
     *
     * @param users list of users to group
     * @return map of privileges and users that has that privilege
     */
    @Override
    public Map<Privilege, List<User>> groupByPrivileges(List<User> users) {
        return null;
    }

    /**
     * Should return map of last names and encountered number
     *
     * @param users list of users
     * @return map of last names and encountered number
     */
    @Override
    public Map<String, Long> getNumberOfLastNames(List<User> users) {
        return null;
    }
}
