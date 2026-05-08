package com.internship.grid07assigm.Repository;

import com.internship.grid07assigm.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post,Long>
{

}
