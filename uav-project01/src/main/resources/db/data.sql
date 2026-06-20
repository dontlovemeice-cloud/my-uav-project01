-- 无人机信息初始化数据
INSERT IGNORE INTO drone_info (drone_name, drone_model, drone_type, max_flight_time, max_range, max_altitude, max_speed, max_payload, weight, wingspan, camera_type, camera_resolution, battery_capacity, control_distance, gps_support, obstacle_avoidance, waterproof_level, manufacturer, production_date, price, description, status) VALUES
('大疆Mavic 3 Pro', 'Mavic 3 Pro', '多旋翼', 46, 30, 6000, 75, 1.0, 0.92, 0.35, '哈苏4/3 CMOS', '5280×3956', 5000, 15, 1, 1, 'IPX4', '大疆创新(DJI)', '2023-05-01', 13888.00, '旗舰级消费无人机，搭载哈苏相机，支持全向避障，46分钟超长续航', 'ACTIVE'),
('大疆Air 3', 'Air 3', '多旋翼', 46, 32, 6000, 75, 0.8, 0.72, 0.30, '双摄广角+中长焦', '4800万像素', 4241, 20, 1, 1, 'IPX4', '大疆创新(DJI)', '2023-07-25', 8488.00, '双摄旗舰，中长焦拍摄，O4图传系统，全向避障', 'ACTIVE'),
('大疆Mini 4 Pro', 'Mini 4 Pro', '多旋翼', 34, 20, 4000, 57.6, 0.3, 0.249, 0.21, '1/1.3英寸CMOS', '4800万像素', 2590, 20, 1, 1, 'IPX3', '大疆创新(DJI)', '2023-09-25', 5488.00, '轻巧便携，249g免注册，全向避障，4K/100fps视频', 'ACTIVE'),
('大疆Matrice 350 RTK', 'Matrice 350 RTK', '多旋翼', 55, 20, 7000, 82.8, 2.7, 6.5, 0.67, '可更换多种载荷', '取决于载荷', 5880, 20, 1, 1, 'IP55', '大疆创新(DJI)', '2023-05-18', 79800.00, '行业级旗舰平台，IP55防护等级，六向避障，RTK厘米级定位', 'ACTIVE'),
('大疆Agras T40', 'Agras T40', '多旋翼', 15, 5, 30, 36, 40, 38, 2.15, 'FPV+雷达', '高清FPV', 30000, 5, 1, 1, 'IPX6K', '大疆创新(DJI)', '2022-11-01', 54999.00, '农业植保无人机，40公斤喷洒载荷，高效作业', 'ACTIVE'),
('Autel EVO II Pro V3', 'EVO II Pro V3', '多旋翼', 40, 25, 6000, 72, 0.9, 1.19, 0.40, '1英寸CMOS', '6K视频', 7100, 15, 1, 1, 'IPX4', '道通智能(Autel)', '2023-03-15', 9999.00, '专业级航拍无人机，1英寸传感器，6K视频录制', 'ACTIVE'),
('Parrot Anafi Ai', 'Anafi Ai', '多旋翼', 32, 18, 5000, 55, 0.5, 0.90, 0.32, '4800万像素', '4K HDR', 6800, 10, 1, 0, 'IPX3', 'Parrot', '2022-06-01', 7999.00, '4G联网无人机，支持远程操控，专业测绘应用', 'ACTIVE'),
('WingtraOne Gen II', 'WingtraOne Gen II', '垂直起降', 59, 55, 5000, 60, 1.2, 3.7, 1.25, '42MP全画幅', '4200万像素', 10000, 10, 1, 0, 'IP4X', 'Wingtra', '2023-01-01', 159800.00, '垂直起降固定翼，专业测绘无人机，厘米级精度', 'ACTIVE'),
('大疆Mavic 2 Enterprise', 'Mavic 2 Enterprise', '多旋翼', 31, 18, 6000, 72, 1.1, 1.10, 0.35, '12MP+热成像', '4K视频', 3950, 10, 1, 1, 'IPX4', '大疆创新(DJI)', '2021-09-01', 12999.00, '行业应用无人机，支持热成像、喊话器、探照灯等配件', 'MAINTENANCE'),
('极飞P100 Pro', 'P100 Pro', '多旋翼', 18, 5, 30, 36, 50, 42, 2.30, '高清FPV', '1080P', 32000, 5, 1, 1, 'IPX6K', '极飞科技(XAG)', '2023-03-01', 49999.00, '农业植保旗舰，50公斤载荷，智能喷洒系统', 'ACTIVE');
