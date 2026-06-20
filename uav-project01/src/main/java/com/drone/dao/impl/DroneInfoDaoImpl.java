package com.drone.dao.impl;

import com.drone.dao.DroneInfoDao;
import com.drone.dao.model.DroneQueryParam;
import com.drone.entity.DroneInfo;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 无人机信息 DAO 实现类
 * 使用 MyBatis SqlSession 直接操作数据库
 */
@Repository
public class DroneInfoDaoImpl implements DroneInfoDao {

    private static final String NAMESPACE = "com.drone.dao.DroneInfoDao";

    private final SqlSessionFactory sqlSessionFactory;

    public DroneInfoDaoImpl(SqlSessionFactory sqlSessionFactory) {
        this.sqlSessionFactory = sqlSessionFactory;
    }

    private SqlSession getSession() {
        return sqlSessionFactory.openSession();
    }

    @Override
    public DroneInfo selectById(Long id) {
        try (SqlSession session = getSession()) {
            return session.selectOne(NAMESPACE + ".selectById", id);
        }
    }

    @Override
    public List<DroneInfo> selectList(DroneQueryParam param) {
        try (SqlSession session = getSession()) {
            return session.selectList(NAMESPACE + ".selectList", param);
        }
    }

    @Override
    public int countList(DroneQueryParam param) {
        try (SqlSession session = getSession()) {
            Integer count = session.selectOne(NAMESPACE + ".countList", param);
            return count != null ? count : 0;
        }
    }

    @Override
    public List<DroneInfo> selectAll() {
        try (SqlSession session = getSession()) {
            return session.selectList(NAMESPACE + ".selectAll");
        }
    }

    @Override
    public int insert(DroneInfo droneInfo) {
        try (SqlSession session = getSession()) {
            int rows = session.insert(NAMESPACE + ".insert", droneInfo);
            session.commit();
            return rows;
        }
    }

    @Override
    public int update(DroneInfo droneInfo) {
        try (SqlSession session = getSession()) {
            int rows = session.update(NAMESPACE + ".update", droneInfo);
            session.commit();
            return rows;
        }
    }

    @Override
    public int deleteById(Long id) {
        try (SqlSession session = getSession()) {
            int rows = session.delete(NAMESPACE + ".deleteById", id);
            session.commit();
            return rows;
        }
    }

    @Override
    public int deleteByIds(List<Long> ids) {
        try (SqlSession session = getSession()) {
            int rows = session.delete(NAMESPACE + ".deleteByIds", ids);
            session.commit();
            return rows;
        }
    }

    @Override
    public List<DroneInfo> selectByName(String droneName) {
        try (SqlSession session = getSession()) {
            Map<String, Object> param = new HashMap<>();
            param.put("droneName", "%" + droneName + "%");
            return session.selectList(NAMESPACE + ".selectByName", param);
        }
    }

    @Override
    public List<DroneInfo> selectByType(String droneType) {
        try (SqlSession session = getSession()) {
            return session.selectList(NAMESPACE + ".selectByType", droneType);
        }
    }

    @Override
    public List<DroneInfo> selectByManufacturer(String manufacturer) {
        try (SqlSession session = getSession()) {
            return session.selectList(NAMESPACE + ".selectByManufacturer", manufacturer);
        }
    }
}
