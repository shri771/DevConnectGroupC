package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.model.Developer;

import java.util.List;
import java.util.Map;

public interface DeveloperService {

    /*
    Retrieves all the developer profiles
     */
    List<Developer> getAllDevelopers();

    /*
    Retrieves a developer profile by ID
     */
    Developer getDeveloperById(Long id);

    /*
    Search developers by skill(Case-Sensitive)
     */
    List<Developer> getDeveloperBySkill(String skill);

    /**
     * Creates a new developer profile.
     */
    Developer createDeveloper(Developer developer);

    /**
     * Replaces an existing developer profile.
     */
    Developer updateDeveloper(Long id, Developer developer);

    /**
     * Deletes a developer profile by ID.
     */
    void deleteDeveloper(Long id);

    /*
    Partially update a developer profile
     */
    Developer updateDeveloper(Long id, Map<String, Object> updates);



}
