package com.drone.service.impl;

import com.drone.dao.DroneInfoDao;
import com.drone.dao.model.DroneQueryParam;
import com.drone.entity.DroneInfo;
import com.drone.service.DroneInfoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 无人机信息 Service 实现类
 */
@Service
public class DroneInfoServiceImpl implements DroneInfoService {

    private static final Logger log = LoggerFactory.getLogger(DroneInfoServiceImpl.class);

    private final DroneInfoDao droneInfoDao;

    public DroneInfoServiceImpl(DroneInfoDao droneInfoDao) {
        this.droneInfoDao = droneInfoDao;
    }

    @Override
    public DroneInfo getById(Long id) {
        log.debug("查询无人机信息, id={}", id);
        return droneInfoDao.selectById(id);
    }

    @Override
    public List<DroneInfo> list(DroneQueryParam param) {
        log.debug("分页查询无人机列表, param={}", param);
        return droneInfoDao.selectList(param);
    }

    @Override
    public int count(DroneQueryParam param) {
        return droneInfoDao.countList(param);
    }

    @Override
    public List<DroneInfo> listAll() {
        log.debug("查询所有无人机信息");
        return droneInfoDao.selectAll();
    }

    @Override
    @Transactional
    public int add(DroneInfo droneInfo) {
        log.info("新增无人机信息: name={}, model={}", droneInfo.getDroneName(), droneInfo.getDroneModel());
        // 默认状态为ACTIVE
        if (droneInfo.getStatus() == null || droneInfo.getStatus().isEmpty()) {
            droneInfo.setStatus("ACTIVE");
        }
        return droneInfoDao.insert(droneInfo);
    }

    @Override
    @Transactional
    public int update(DroneInfo droneInfo) {
        log.info("更新无人机信息: id={}, name={}", droneInfo.getId(), droneInfo.getDroneName());
        return droneInfoDao.update(droneInfo);
    }

    @Override
    @Transactional
    public int deleteById(Long id) {
        log.info("删除无人机信息, id={}", id);
        return droneInfoDao.deleteById(id);
    }

    @Override
    @Transactional
    public int deleteByIds(List<Long> ids) {
        log.info("批量删除无人机信息, ids={}", ids);
        return droneInfoDao.deleteByIds(ids);
    }

    @Override
    public List<String> getDroneTypes() {
        List<DroneInfo> all = droneInfoDao.selectAll();
        return all.stream()
                .map(DroneInfo::getDroneType)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getManufacturers() {
        List<DroneInfo> all = droneInfoDao.selectAll();
        return all.stream()
                .map(DroneInfo::getManufacturer)
                .filter(m -> m != null && !m.isEmpty())
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}
