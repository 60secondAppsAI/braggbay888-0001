package com.braggbay888.dao;

import java.util.List;
import java.util.Date;

import com.braggbay888.dao.GenericDAO;
import com.braggbay888.domain.Feedback;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface FeedbackDAO extends GenericDAO<Feedback, Integer> {
  
	List<Feedback> findAll();
	


}

