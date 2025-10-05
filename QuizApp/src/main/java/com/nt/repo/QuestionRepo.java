package com.nt.repo;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.model.*;
@Repository
public interface QuestionRepo extends JpaRepository<Question,Integer>{
	List<Question>findByQuizId(Integer quizId);
}
