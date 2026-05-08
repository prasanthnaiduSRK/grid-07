package com.internship.grid07assigm.Repository;

import com.internship.grid07assigm.Model.Bot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

    @Repository
    public interface botRepository extends JpaRepository<Bot,Long>
    {

    }

