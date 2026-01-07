package com.gymsystem.dao;

import com.gymsystem.dao.base.BaseDAO;
import com.gymsystem.models.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface UtilisateurDAO extends BaseDAO<User, Integer> {

    User findByEmail(String email) throws SQLException;

    void updateMotDePasse(String email, String nouveauMotDePasse) throws SQLException;


}