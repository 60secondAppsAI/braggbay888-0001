package com.braggbay888.dao;

import java.util.List;
import java.util.Date;

import com.braggbay888.dao.GenericDAO;
import com.braggbay888.domain.ShoppingCart;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface ShoppingCartDAO extends GenericDAO<ShoppingCart, Integer> {
  
	List<ShoppingCart> findAll();
	


}

