package com.minibayninehundredninetynine.service;

import com.minibayninehundredninetynine.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}