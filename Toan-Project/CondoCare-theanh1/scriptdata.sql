-- Vô hiệu hóa kiểm tra khóa ngoại để tránh lỗi thứ tự Insert
SET FOREIGN_KEY_CHECKS = 0;

-- ==========================================
-- 1. Bảng Role (10 quyền)
-- ==========================================
INSERT INTO `Role` (`ID`, `name`, `description`) VALUES
                                                     ('R01', 'Manager', 'Quản lý chung cư'),
                                                     ('R02', 'Admin', 'Quản trị hệ thống'),
                                                     ('R03', 'Accountant', 'Kế toán'),
                                                     ('R04', 'Security', 'Bảo vệ'),
                                                     ('R05', 'Technician', 'Kỹ thuật viên'),
                                                     ('R06', 'Receptionist', 'Lễ tân'),
                                                     ('R07', 'Cleaner', 'Nhân viên vệ sinh'),
                                                     ('R08', 'Sales', 'Nhân viên kinh doanh'),
                                                     ('R09', 'Customer Service', 'Chăm sóc khách hàng'),
                                                     ('R10', 'Director', 'Giám đốc');

-- ==========================================
-- 2. Bảng Staff (Bổ sung NOW() cho create_at)
-- ==========================================
INSERT INTO `Staff` (`ID`, `username`, `password`, `full_name`, `email`, `phone`, `position`, `department`, `gender`, `status`, `role_id`, `create_at`) VALUES
                                                                                                                                                            ('S01', 'manager01', '123456', 'Nguyễn Văn Quản Lý', 'manager01@condo.com', '0901000001', 'Trưởng ban', 'Ban Quản Lý', 'M', 'ACTIVE', 'R01', NOW()),
                                                                                                                                                            ('S02', 'admin01', '123456', 'Trần Thị Hệ Thống', 'admin01@condo.com', '0901000002', 'Chuyên viên IT', 'IT', 'F', 'ACTIVE', 'R02', NOW()),
                                                                                                                                                            ('S03', 'ketoan01', '123456', 'Lê Văn Kế Toán', 'ketoan@condo.com', '0901000003', 'Kế toán trưởng', 'Tài chính', 'M', 'ACTIVE', 'R03', NOW()),
                                                                                                                                                            ('S04', 'baove01', '123456', 'Phạm Văn An Ninh', 'baove@condo.com', '0901000004', 'Đội trưởng', 'Bảo vệ', 'M', 'ACTIVE', 'R04', NOW()),
                                                                                                                                                            ('S05', 'kythuat01', '123456', 'Hoàng Văn Điện', 'kythuat@condo.com', '0901000005', 'Kỹ thuật viên', 'Kỹ thuật', 'M', 'ACTIVE', 'R05', NOW()),
                                                                                                                                                            ('S06', 'letan01', '123456', 'Vũ Thị Lễ Tân', 'letan@condo.com', '0901000006', 'Lễ tân chính', 'Lễ tân', 'F', 'ACTIVE', 'R06', NOW()),
                                                                                                                                                            ('S07', 'vesinh01', '123456', 'Đặng Thị Sạch', 'vesinh@condo.com', '0901000007', 'Tổ trưởng', 'Vệ sinh', 'F', 'ACTIVE', 'R07', NOW()),
                                                                                                                                                            ('S08', 'sale01', '123456', 'Bùi Văn Sale', 'sale@condo.com', '0901000008', 'Chuyên viên', 'Kinh doanh', 'M', 'ACTIVE', 'R08', NOW()),
                                                                                                                                                            ('S09', 'cskh01', '123456', 'Đỗ Thị Chăm Sóc', 'cskh@condo.com', '0901000009', 'Chuyên viên', 'CSKH', 'F', 'ACTIVE', 'R09', NOW()),
                                                                                                                                                            ('S10', 'giamdoc01', '123456', 'Ngô Văn Giám Đốc', 'director@condo.com', '0901000010', 'Giám đốc', 'Ban Giám Đốc', 'M', 'ACTIVE', 'R10', NOW());

-- ==========================================
-- 3. Bảng Building
-- ==========================================
INSERT INTO `Building` (`ID`, `name`, `address`, `total_floors`, `total_apartments`, `manager_id`, `status`) VALUES
                                                                                                                 ('BLD01', 'Sunrise Tower A', '123 Nguyễn Văn Linh', 25, 200, 'S01', 'ACTIVE'),
                                                                                                                 ('BLD02', 'Sunrise Tower B', '125 Nguyễn Văn Linh', 25, 200, 'S01', 'ACTIVE'),
                                                                                                                 ('BLD03', 'Moonlight C1', '45 Khuất Duy Tiến', 30, 300, 'S02', 'ACTIVE'),
                                                                                                                 ('BLD04', 'Moonlight C2', '47 Khuất Duy Tiến', 30, 300, 'S02', 'INACTIVE'),
                                                                                                                 ('BLD05', 'Ocean View 1', '10 Trần Phú', 15, 150, 'S03', 'ACTIVE'),
                                                                                                                 ('BLD06', 'Ocean View 2', '12 Trần Phú', 15, 150, 'S03', 'ACTIVE'),
                                                                                                                 ('BLD07', 'Green Park X', '90 Phạm Văn Đồng', 20, 250, 'S04', 'ACTIVE'),
                                                                                                                 ('BLD08', 'Green Park Y', '92 Phạm Văn Đồng', 20, 250, 'S04', 'ACTIVE'),
                                                                                                                 ('BLD09', 'Sky Center Alpha', '1A Phổ Quang', 18, 180, 'S05', 'INACTIVE'),
                                                                                                                 ('BLD10', 'Sky Center Beta', '1B Phổ Quang', 18, 180, 'S05', 'ACTIVE');

-- ==========================================
-- 4. Bảng Apartment
-- ==========================================
INSERT INTO `Apartment` (`ID`, `number`, `floor`, `area`, `sale_price`, `rent_price`, `building_id`, `status`, `rental_status`) VALUES
                                                                                                                                    ('BLD01-1-A101', 'A101', 1, 65.5, 3000000000, NULL, 'BLD01', 'OCCUPIED', 'OWNER'),
                                                                                                                                    ('BLD02-2-B202', 'B202', 2, 55.0, NULL, 12000000, 'BLD02', 'OCCUPIED', 'RENTED'),
                                                                                                                                    ('BLD03-3-C303', 'C303', 3, 75.0, 4000000000, NULL, 'BLD03', 'OCCUPIED', 'OWNER'),
                                                                                                                                    ('BLD04-4-D404', 'D404', 4, 50.0, NULL, 10000000, 'BLD04', 'EMPTY', 'AVAILABLE'),
                                                                                                                                    ('BLD05-5-E505', 'E505', 5, 90.0, 5000000000, NULL, 'BLD05', 'OCCUPIED', 'OWNER'),
                                                                                                                                    ('BLD06-6-F606', 'F606', 6, 60.5, NULL, 15000000, 'BLD06', 'OCCUPIED', 'RENTED'),
                                                                                                                                    ('BLD07-7-G707', 'G707', 7, 85.0, 4500000000, NULL, 'BLD07', 'OCCUPIED', 'OWNER'),
                                                                                                                                    ('BLD08-8-H808', 'H808', 8, 45.0, NULL, 9000000, 'BLD08', 'MAINTENANCE', 'AVAILABLE'),
                                                                                                                                    ('BLD09-9-I909', 'I909', 9, 120.0, 7000000000, NULL, 'BLD09', 'OCCUPIED', 'OWNER'),
                                                                                                                                    ('BLD10-10-K100', 'K100', 10, 65.0, NULL, 14000000, 'BLD10', 'OCCUPIED', 'RENTED');

-- ==========================================
-- 5. Bảng Residents (Bổ sung NOW() cho create_at)
-- ==========================================
INSERT INTO `Residents` (`ID`, `username`, `password`, `full_name`, `type`, `gender`, `id_number`, `phone`, `status`, `apartment_id`, `create_at`) VALUES
                                                                                                                                                       ('RES01', 'chu_a101', '123', 'Lý Cư Dân 1', 'OWNER', 'M', '012345678901', '0911000001', 'ACTIVE', 'BLD01-1-A101', NOW()),
                                                                                                                                                       ('RES02', 'thue_b202', '123', 'Đào Cư Dân 2', 'TENANT', 'F', '012345678902', '0911000002', 'ACTIVE', 'BLD02-2-B202', NOW()),
                                                                                                                                                       ('RES03', 'chu_c303', '123', 'Trịnh Cư Dân 3', 'OWNER', 'M', '012345678903', '0911000003', 'ACTIVE', 'BLD03-3-C303', NOW()),
                                                                                                                                                       ('RES04', 'chu_d404', '123', 'Mai Cư Dân 4', 'OWNER', 'F', '012345678904', '0911000004', 'INACTIVE', 'BLD04-4-D404', NOW()),
                                                                                                                                                       ('RES05', 'chu_e505', '123', 'Vương Cư Dân 5', 'OWNER', 'M', '012345678905', '0911000005', 'ACTIVE', 'BLD05-5-E505', NOW()),
                                                                                                                                                       ('RES06', 'thue_f606', '123', 'Châu Cư Dân 6', 'TENANT', 'F', '012345678906', '0911000006', 'ACTIVE', 'BLD06-6-F606', NOW()),
                                                                                                                                                       ('RES07', 'chu_g707', '123', 'Dương Cư Dân 7', 'OWNER', 'M', '012345678907', '0911000007', 'ACTIVE', 'BLD07-7-G707', NOW()),
                                                                                                                                                       ('RES08', 'khach_h808', '123', 'Lâm Cư Dân 8', 'GUEST', 'F', '012345678908', '0911000008', 'ACTIVE', 'BLD08-8-H808', NOW()),
                                                                                                                                                       ('RES09', 'chu_i909', '123', 'Phan Cư Dân 9', 'OWNER', 'M', '012345678909', '0911000009', 'ACTIVE', 'BLD09-9-I909', NOW()),
                                                                                                                                                       ('RES10', 'thue_k100', '123', 'Đinh Cư Dân 10', 'TENANT', 'F', '012345678910', '0911000010', 'ACTIVE', 'BLD10-10-K100', NOW());

-- ==========================================
-- 6. Bảng Contract (Bổ sung NOW() cho created_at)
-- ==========================================
INSERT INTO `Contract` (`ID`, `apartment_id`, `resident_id`, `staff_id`, `type`, `total_value`, `start_date`, `end_date`, `status`, `created_at`) VALUES
                                                                                                                                                      ('CON01', 'BLD01-1-A101', 'RES01', 'S08', 'SALE', 3000000000, '2023-01-01', NULL, 'ACTIVE', NOW()),
                                                                                                                                                      ('CON02', 'BLD02-2-B202', 'RES02', 'S08', 'RENT', 12000000, '2023-02-01', '2024-02-01', 'ACTIVE', NOW()),
                                                                                                                                                      ('CON03', 'BLD03-3-C303', 'RES03', 'S08', 'SALE', 4000000000, '2023-03-01', NULL, 'ACTIVE', NOW()),
                                                                                                                                                      ('CON04', 'BLD04-4-D404', 'RES04', 'S08', 'SALE', 2000000000, '2023-04-01', NULL, 'TERMINATED', NOW()),
                                                                                                                                                      ('CON05', 'BLD05-5-E505', 'RES05', 'S08', 'SALE', 5000000000, '2023-05-01', NULL, 'ACTIVE', NOW()),
                                                                                                                                                      ('CON06', 'BLD06-6-F606', 'RES06', 'S08', 'RENT', 15000000, '2023-06-01', '2024-06-01', 'ACTIVE', NOW()),
                                                                                                                                                      ('CON07', 'BLD07-7-G707', 'RES07', 'S08', 'SALE', 4500000000, '2023-07-01', NULL, 'ACTIVE', NOW()),
                                                                                                                                                      ('CON08', 'BLD08-8-H808', 'RES08', 'S08', 'RENT', 9000000, '2022-08-01', '2023-08-01', 'EXPIRED', NOW()),
                                                                                                                                                      ('CON09', 'BLD09-9-I909', 'RES09', 'S08', 'SALE', 7000000000, '2023-09-01', NULL, 'ACTIVE', NOW()),
                                                                                                                                                      ('CON10', 'BLD10-10-K100', 'RES10', 'S08', 'RENT', 14000000, '2023-10-01', '2024-10-01', 'ACTIVE', NOW());

-- ==========================================
-- 7. Bảng access_cards
-- ==========================================
INSERT INTO `access_cards` (`ID`, `card_number`, `issued_by`, `resident_id`, `status`) VALUES
                                                                                           ('CARD01', 'C1000001', 'S04', 'RES01', 'ACTIVE'),
                                                                                           ('CARD02', 'C1000002', 'S04', 'RES02', 'ACTIVE'),
                                                                                           ('CARD03', 'C1000003', 'S04', 'RES03', 'ACTIVE'),
                                                                                           ('CARD04', 'C1000004', 'S04', 'RES04', 'LOST'),
                                                                                           ('CARD05', 'C1000005', 'S04', 'RES05', 'ACTIVE'),
                                                                                           ('CARD06', 'C1000006', 'S04', 'RES06', 'ACTIVE'),
                                                                                           ('CARD07', 'C1000007', 'S04', 'RES07', 'BLOCKED'),
                                                                                           ('CARD08', 'C1000008', 'S04', 'RES08', 'ACTIVE'),
                                                                                           ('CARD09', 'C1000009', 'S04', 'RES09', 'ACTIVE'),
                                                                                           ('CARD10', 'C1000010', 'S04', 'RES10', 'ACTIVE');

-- ==========================================
-- 8. Bảng Vehicle
-- ==========================================
INSERT INTO `Vehicle` (`ID`, `type`, `license_plate`, `resident_id`, `status`) VALUES
                                                                                   ('VEH01', 'Motorbike', '29A1-111.11', 'RES01', 'ACTIVE'),
                                                                                   ('VEH02', 'Car', '30A-222.22', 'RES02', 'ACTIVE'),
                                                                                   ('VEH03', 'Motorbike', '29A1-333.33', 'RES03', 'ACTIVE'),
                                                                                   ('VEH04', 'Car', '30A-444.44', 'RES04', 'INACTIVE'),
                                                                                   ('VEH05', 'Motorbike', '29A1-555.55', 'RES05', 'ACTIVE'),
                                                                                   ('VEH06', 'Car', '30A-666.66', 'RES06', 'ACTIVE'),
                                                                                   ('VEH07', 'Motorbike', '29A1-777.77', 'RES07', 'ACTIVE'),
                                                                                   ('VEH08', 'Car', '30A-888.88', 'RES08', 'ACTIVE'),
                                                                                   ('VEH09', 'Motorbike', '29A1-999.99', 'RES09', 'ACTIVE'),
                                                                                   ('VEH10', 'Car', '30A-000.00', 'RES10', 'ACTIVE');

-- ==========================================
-- 9. Bảng Unit_Price (Bổ sung NOW() cho update_at)
-- ==========================================
INSERT INTO `Unit_Price` (`ID`, `name`, `type`, `amount`, `update_by`, `update_at`) VALUES
                                                                                        ('UP01', 'Điện bậc 1', 'ELECTRIC', 1806, 'S03', NOW()),
                                                                                        ('UP02', 'Điện bậc 2', 'ELECTRIC', 1866, 'S03', NOW()),
                                                                                        ('UP03', 'Nước sinh hoạt', 'WATER', 15000, 'S03', NOW()),
                                                                                        ('UP04', 'Phí dịch vụ cơ bản', 'SERVICE', 12000, 'S03', NOW()),
                                                                                        ('UP05', 'Phí quản lý cao cấp', 'SERVICE', 16000, 'S03', NOW()),
                                                                                        ('UP06', 'Gửi xe máy', 'PARKING', 150000, 'S03', NOW()),
                                                                                        ('UP07', 'Gửi ô tô', 'PARKING', 1500000, 'S03', NOW()),
                                                                                        ('UP08', 'Gửi xe đạp điện', 'PARKING', 80000, 'S03', NOW()),
                                                                                        ('UP09', 'Phạt nộp trễ hạn', 'PENALTY', 50000, 'S03', NOW()),
                                                                                        ('UP10', 'Phạt đỗ sai quy định', 'PENALTY', 200000, 'S03', NOW());

-- ==========================================
-- 10. Bảng Fees
-- ==========================================
INSERT INTO `Fees` (`ID`, `apartment_id`, `name`, `type`, `amount`, `effective_from`, `effective_to`, `create_by`) VALUES
                                                                                                                       ('FEE01', 'BLD01-1-A101', 'Phí quản lý T10', 'MANAGEMENT', 786000, '2023-10-01', '2023-10-31', 'S03'),
                                                                                                                       ('FEE02', 'BLD02-2-B202', 'Phí gửi xe T10', 'PARKING', 1500000, '2023-10-01', '2023-10-31', 'S03'),
                                                                                                                       ('FEE03', 'BLD03-3-C303', 'Phí dịch vụ T10', 'SERVICE', 900000, '2023-10-01', '2023-10-31', 'S03'),
                                                                                                                       ('FEE04', 'BLD04-4-D404', 'Phí bảo trì', 'OTHER', 500000, '2023-10-01', '2023-10-31', 'S03'),
                                                                                                                       ('FEE05', 'BLD05-5-E505', 'Phí quản lý T10', 'MANAGEMENT', 1080000, '2023-10-01', '2023-10-31', 'S03'),
                                                                                                                       ('FEE06', 'BLD06-6-F606', 'Phí gửi xe T10', 'PARKING', 1500000, '2023-10-01', '2023-10-31', 'S03'),
                                                                                                                       ('FEE07', 'BLD07-7-G707', 'Phí dịch vụ T10', 'SERVICE', 1020000, '2023-10-01', '2023-10-31', 'S03'),
                                                                                                                       ('FEE08', 'BLD08-8-H808', 'Phí vệ sinh', 'OTHER', 150000, '2023-10-01', '2023-10-31', 'S03'),
                                                                                                                       ('FEE09', 'BLD09-9-I909', 'Phí quản lý T10', 'MANAGEMENT', 1440000, '2023-10-01', '2023-10-31', 'S03'),
                                                                                                                       ('FEE10', 'BLD10-10-K100', 'Phí quản lý T10', 'MANAGEMENT', 780000, '2023-10-01', '2023-10-31', 'S03');

-- ==========================================
-- 11. Bảng Invoice (Bổ sung NOW() cho issued_at)
-- ==========================================
INSERT INTO `Invoice` (`ID`, `apartment_id`, `fee_id`, `period_from`, `period_to`, `amount`, `due_date`, `status`, `create_by`, `issued_at`) VALUES
                                                                                                                                                 ('INV01', 'BLD01-1-A101', 'FEE01', '2023-10-01', '2023-10-31', 786000, '2023-11-05', 'PAID', 'S03', NOW()),
                                                                                                                                                 ('INV02', 'BLD02-2-B202', 'FEE02', '2023-10-01', '2023-10-31', 1500000, '2023-11-05', 'UNPAID', 'S03', NOW()),
                                                                                                                                                 ('INV03', 'BLD03-3-C303', 'FEE03', '2023-10-01', '2023-10-31', 900000, '2023-11-05', 'PAID', 'S03', NOW()),
                                                                                                                                                 ('INV04', 'BLD04-4-D404', 'FEE04', '2023-10-01', '2023-10-31', 500000, '2023-11-05', 'OVERDUE', 'S03', NOW()),
                                                                                                                                                 ('INV05', 'BLD05-5-E505', 'FEE05', '2023-10-01', '2023-10-31', 1080000, '2023-11-05', 'PAID', 'S03', NOW()),
                                                                                                                                                 ('INV06', 'BLD06-6-F606', 'FEE06', '2023-10-01', '2023-10-31', 1500000, '2023-11-05', 'UNPAID', 'S03', NOW()),
                                                                                                                                                 ('INV07', 'BLD07-7-G707', 'FEE07', '2023-10-01', '2023-10-31', 1020000, '2023-11-05', 'PAID', 'S03', NOW()),
                                                                                                                                                 ('INV08', 'BLD08-8-H808', 'FEE08', '2023-10-01', '2023-10-31', 150000, '2023-11-05', 'OVERDUE', 'S03', NOW()),
                                                                                                                                                 ('INV09', 'BLD09-9-I909', 'FEE09', '2023-10-01', '2023-10-31', 1440000, '2023-11-05', 'UNPAID', 'S03', NOW()),
                                                                                                                                                 ('INV10', 'BLD10-10-K100', 'FEE10', '2023-10-01', '2023-10-31', 780000, '2023-11-05', 'PAID', 'S03', NOW());

-- ==========================================
-- 12. Bảng meter_reading (Bổ sung NOW() cho recorded_at)
-- ==========================================
INSERT INTO `meter_reading` (`ID`, `apartment_id`, `meter_type`, `month`, `year`, `previous_index`, `current_index`, `total_amount`, `recorded_by`, `recorded_at`) VALUES
                                                                                                                                                                       ('MR01', 'BLD01-1-A101', 'ELECTRIC', 10, 2023, 1500, 1650, 270900, 'S05', NOW()),
                                                                                                                                                                       ('MR02', 'BLD02-2-B202', 'WATER', 10, 2023, 120, 135, 225000, 'S05', NOW()),
                                                                                                                                                                       ('MR03', 'BLD03-3-C303', 'ELECTRIC', 10, 2023, 2000, 2200, 361200, 'S05', NOW()),
                                                                                                                                                                       ('MR04', 'BLD04-4-D404', 'WATER', 10, 2023, 100, 105, 75000, 'S05', NOW()),
                                                                                                                                                                       ('MR05', 'BLD05-5-E505', 'ELECTRIC', 10, 2023, 3100, 3400, 541800, 'S05', NOW()),
                                                                                                                                                                       ('MR06', 'BLD06-6-F606', 'WATER', 10, 2023, 250, 270, 300000, 'S05', NOW()),
                                                                                                                                                                       ('MR07', 'BLD07-7-G707', 'ELECTRIC', 10, 2023, 1800, 1950, 270900, 'S05', NOW()),
                                                                                                                                                                       ('MR08', 'BLD08-8-H808', 'WATER', 10, 2023, 80, 88, 120000, 'S05', NOW()),
                                                                                                                                                                       ('MR09', 'BLD09-9-I909', 'ELECTRIC', 10, 2023, 4000, 4500, 903000, 'S05', NOW()),
                                                                                                                                                                       ('MR10', 'BLD10-10-K100', 'WATER', 10, 2023, 190, 210, 300000, 'S05', NOW());

-- Bật lại kiểm tra khóa ngoại
SET FOREIGN_KEY_CHECKS = 1;