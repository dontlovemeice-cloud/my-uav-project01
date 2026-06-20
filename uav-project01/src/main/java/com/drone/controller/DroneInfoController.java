package com.drone.controller;

import com.drone.common.utils.AjaxResult;
import com.drone.common.utils.PageResult;
import com.drone.dao.model.DroneQueryParam;
import com.drone.entity.DroneInfo;
import com.drone.service.DroneInfoService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 无人机信息管理 Controller
 */
@Controller
@RequestMapping("/drone")
public class DroneInfoController {

    private static final Logger log = LoggerFactory.getLogger(DroneInfoController.class);

    private final DroneInfoService droneInfoService;

    public DroneInfoController(DroneInfoService droneInfoService) {
        this.droneInfoService = droneInfoService;
    }

    /**
     * 列表页面
     */
    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("droneTypes", droneInfoService.getDroneTypes());
        model.addAttribute("manufacturers", droneInfoService.getManufacturers());
        return "drone/list";
    }

    /**
     * 分页查询数据（Ajax）
     */
    @GetMapping("/api/list")
    @ResponseBody
    public PageResult<DroneInfo> apiList(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "") String droneType,
            @RequestParam(defaultValue = "") String manufacturer,
            @RequestParam(defaultValue = "") String status,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {

        DroneQueryParam param = new DroneQueryParam();
        param.setKeyword(keyword);
        param.setDroneType(droneType.isEmpty() ? null : droneType);
        param.setManufacturer(manufacturer.isEmpty() ? null : manufacturer);
        param.setStatus(status.isEmpty() ? null : status);
        param.setOrderBy("create_time");
        param.setOrderDirection("DESC");
        param.setOffset((page - 1) * pageSize);
        param.setLimit(pageSize);

        int total = droneInfoService.count(param);
        List<DroneInfo> rows = droneInfoService.list(param);

        return new PageResult<>(rows, total, page, pageSize);
    }

    /**
     * 新增页面
     */
    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("droneInfo", new DroneInfo());
        return "drone/form";
    }

    /**
     * 编辑页面
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        DroneInfo droneInfo = droneInfoService.getById(id);
        if (droneInfo == null) {
            return "redirect:/drone/list";
        }
        model.addAttribute("droneInfo", droneInfo);
        return "drone/form";
    }

    /**
     * 详情页面
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        DroneInfo droneInfo = droneInfoService.getById(id);
        if (droneInfo == null) {
            return "redirect:/drone/list";
        }
        model.addAttribute("droneInfo", droneInfo);
        return "drone/detail";
    }

    /**
     * 保存（新增/修改）
     */
    @PostMapping("/api/save")
    @ResponseBody
    public AjaxResult save(@Valid @RequestBody DroneInfo droneInfo, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            String errors = bindingResult.getFieldErrors().stream()
                    .map(e -> e.getField() + ": " + e.getDefaultMessage())
                    .collect(Collectors.joining(", "));
            return AjaxResult.error(errors);
        }
        try {
            if (droneInfo.getId() != null && droneInfo.getId() > 0) {
                droneInfoService.update(droneInfo);
                return AjaxResult.success("修改成功");
            } else {
                droneInfoService.add(droneInfo);
                return AjaxResult.success("新增成功");
            }
        } catch (Exception e) {
            log.error("保存无人机信息失败", e);
            return AjaxResult.error("保存失败: " + e.getMessage());
        }
    }

    /**
     * 删除
     */
    @DeleteMapping("/api/delete/{id}")
    @ResponseBody
    public AjaxResult delete(@PathVariable Long id) {
        try {
            droneInfoService.deleteById(id);
            return AjaxResult.success("删除成功");
        } catch (Exception e) {
            log.error("删除无人机信息失败", e);
            return AjaxResult.error("删除失败: " + e.getMessage());
        }
    }

    /**
     * 批量删除
     */
    @PostMapping("/api/batch-delete")
    @ResponseBody
    public AjaxResult batchDelete(@RequestBody List<Long> ids) {
        try {
            droneInfoService.deleteByIds(ids);
            return AjaxResult.success("批量删除成功");
        } catch (Exception e) {
            log.error("批量删除无人机信息失败", e);
            return AjaxResult.error("批量删除失败: " + e.getMessage());
        }
    }
}
