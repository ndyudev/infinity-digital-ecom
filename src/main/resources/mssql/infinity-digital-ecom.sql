DROP DATABASE infinity_digital_ecom;
CREATE DATABASE infinity_digital_ecom;
GO
USE infinity_digital_ecom;
GO
-- Thêm cột isActive vào bảng
ALTER TABLE Products ADD isActive BIT DEFAULT 1;

-- Update nhanh tất cả sản phẩm cũ thành "Đang hiển thị" (1)
UPDATE Products
SET isActive = 1
WHERE id > 0;


select * from products

-- Bảng 1: Categories (Loại hàng)
CREATE TABLE Categories (
    Id          CHAR(4) PRIMARY KEY, -- Mã loại (VD: 1000, 1001 hoặc MAC, SAM)
    Name        NVARCHAR(50) NOT NULL
);
GO

-- Bảng 2: Products (Hàng hóa)
CREATE TABLE Products (
    Id          INT IDENTITY(1,1) PRIMARY KEY, -- ID tự tăng
    Name        NVARCHAR(100) NOT NULL,
    Image       NVARCHAR(255) DEFAULT 'default.jpg',
    Price       FLOAT NOT NULL,
    CreateDate  DATE DEFAULT GETDATE(),
    Available   BIT DEFAULT 1, -- 1: Còn hàng, 0: Hết hàng
    CategoryId  CHAR(4) NOT NULL,
    FOREIGN KEY (CategoryId) REFERENCES Categories(Id)
);
GO

-- Bảng 3: Accounts (Tài khoản)
CREATE TABLE Accounts (
    Username    VARCHAR(50) PRIMARY KEY,
    Password    VARCHAR(100) NOT NULL, -- Lưu ý: Sau này nhớ mã hóa mật khẩu
    Fullname    NVARCHAR(50) NOT NULL,
    Email       VARCHAR(100) NOT NULL,
    Photo       NVARCHAR(255) DEFAULT 'user.png',
    Activated   BIT DEFAULT 1, -- 1: Đã kích hoạt
    Admin       BIT DEFAULT 0  -- 1: Admin, 0: User thường
);
GO

-- Bảng 4: Orders (Đơn hàng)
CREATE TABLE Orders (
    Id          BIGINT IDENTITY(1,1) PRIMARY KEY,
    Username    VARCHAR(50) NOT NULL,
    CreateDate  DATETIME DEFAULT GETDATE(),
    Address     NVARCHAR(255) NOT NULL,
    FOREIGN KEY (Username) REFERENCES Accounts(Username)
);
GO

-- Bảng 5: OrderDetails (Chi tiết đơn hàng)
CREATE TABLE OrderDetails (
    Id          BIGINT IDENTITY(1,1) PRIMARY KEY,
    OrderId     BIGINT NOT NULL,
    ProductId   INT NOT NULL,
    Price       FLOAT NOT NULL,
    Quantity    INT NOT NULL,
    FOREIGN KEY (OrderId) REFERENCES Orders(Id),
    FOREIGN KEY (ProductId) REFERENCES Products(Id)
);
GO

INSERT INTO Categories (Id, Name) VALUES
('1000', N'Điện thoại'),
('1001', N'Laptop'),
('1002', N'Đồng hồ thông minh'),
('1003', N'Phụ kiện'),
('1004', N'Máy tính bảng'),
('1005', N'PC - Máy tính bộ'),
('1006', N'Màn hình máy tính'),
('1007', N'Thiết bị âm thanh'),  -- Loa, tai nghe xịn
('1008', N'Camera & Flycam'),
('1009', N'Thiết bị mạng'),      -- Wifi, Router
('1010', N'Gaming Gear');        -- Phím cơ, chuột gaming
GO

INSERT INTO Accounts (Username, Password, Fullname, Email, Photo, Activated, Admin) VALUES
('tuanna', '123', N'Nguyễn Anh Tuấn', 'tuan.na@gmail.com', 'user.png', 1, 0),
('lanpt', '123', N'Phạm Thị Lan', 'lan.pt@fpt.edu.vn', 'user.png', 1, 0),
('hungtv', '123', N'Trần Văn Hùng', 'hung.tv@gmail.com', 'user.png', 1, 0),
('ngocdm', '123', N'Đỗ Minh Ngọc', 'ngoc.dm@yahoo.com', 'user.png', 1, 0),
('thanhhv', '123', N'Hoàng Văn Thanh', 'thanh.hv@outlook.com', 'user.png', 1, 0),
('maidt', '123', N'Đặng Thị Mai', 'mai.dt@gmail.com', 'user.png', 1, 0),
('khanhqn', '123', N'Quách Ngọc Khánh', 'khanh.qn@gmail.com', 'user.png', 1, 0),
('duypl', '123', N'Phan Long Duy', 'duy.pl@fpt.edu.vn', 'user.png', 1, 0),
('trinhvk', '123', N'Vũ Khắc Trịnh', 'trinh.vk@gmail.com', 'user.png', 1, 0),
('hienlt', '123', N'Lê Thu Hiền', 'hien.lt@gmail.com', 'user.png', 1, 0),
('sonnt', '123', N'Nguyễn Thái Sơn', 'son.nt@abc.com', 'user.png', 1, 0),
('phuongvm', '123', N'Võ Minh Phương', 'phuong.vm@gmail.com', 'user.png', 1, 0),
('tamck', '123', N'Cao Khắc Tâm', 'tam.ck@gmail.com', 'user.png', 1, 0),
('lynh', '123', N'Ngô Hoàng Ly', 'ly.nh@gmail.com', 'user.png', 1, 0),
('cuongbv', '123', N'Bùi Văn Cường', 'cuong.bv@gmail.com', 'user.png', 1, 0),
('yenth', '123', N'Trần Hải Yến', 'yen.th@fpt.edu.vn', 'user.png', 1, 0),
('datmq', '123', N'Mai Quốc Đạt', 'dat.mq@gmail.com', 'user.png', 1, 0),
('nhungvt', '123', N'Vũ Thị Nhung', 'nhung.vt@gmail.com', 'user.png', 1, 0);
GO

INSERT INTO Orders (Username, CreateDate, Address) VALUES
('tuanna', '2025-01-01', N'Số 1 Đại Cồ Việt, HN'),
('lanpt', '2025-01-02', N'Tòa nhà FPT, Cầu Giấy, HN'),
('hungtv', '2025-01-03', N'Quận 1, TP.HCM'),
('ngocdm', '2025-01-04', N'Ngõ 123 Xuân Thủy, HN'),
('thanhhv', '2025-01-05', N'Đà Nẵng City'),
('maidt', '2025-01-06', N'Ký túc xá Mỹ Đình'),
('khanhqn', '2025-01-07', N'Royal City, HN'),
('duypl', '2025-01-08', N'Landmark 81, TP.HCM'),
('trinhvk', '2025-01-09', N'Thanh Xuân, HN'),
('hienlt', '2025-01-10', N'Hà Đông, HN'),
('sonnt', '2025-01-11', N'Cần Thơ'),
('phuongvm', '2025-01-12', N'Hải Phòng'),
('tamck', '2025-01-13', N'Bắc Ninh'),
('lynh', '2025-01-14', N'Hưng Yên'),
('cuongbv', '2025-01-15', N'Times City, HN'),
('yenth', '2025-01-16', N'Long Biên, HN'),
('datmq', '2025-01-17', N'Quận 3, TP.HCM'),
('nhungvt', '2025-01-18', N'Vinhomes Ocean Park'),
('admin', '2025-01-19', N'Phòng Admin, Công ty ABC'),
('user', '2025-01-20', N'Khách vãng lai');
GO


INSERT INTO OrderDetails (OrderId, ProductId, Price, Quantity) VALUES
-- Order 1 mua 2 món
(1, 1, 5100000, 1),
(1, 22, 15100000, 1),
-- Order 2
(2, 5, 5500000, 2),
-- Order 3 đến 20
(3, 45, 2000000, 1),
(4, 10, 6000000, 1),
(5, 66, 500000, 3),
(6, 88, 8000000, 1),
(7, 105, 20000000, 1),
(8, 25, 15500000, 1),
(9, 130, 4000000, 2),
(10, 150, 1000000, 5),
(11, 170, 800000, 1),
(12, 190, 1500000, 1),
(13, 2, 5200000, 1),
(14, 4, 5400000, 2),
(15, 6, 5600000, 1),
(16, 8, 5800000, 1),
(17, 44, 2200000, 1),
(18, 55, 20000000, 1),
(19, 12, 15000000, 10); -- Ông admin mua sỉ
GO

INSERT INTO Products (Name, Image, Price, CreateDate, Available, CategoryId) VALUES
(N'iPhone 15 Pro Max 256GB Titanium', 'phone1.jpg', 34990000, '2025-11-20', 1, '1000'),
(N'Samsung Galaxy S24 Ultra 5G 12GB', 'phone2.jpg', 33990000, '2026-01-10', 1, '1000'),
(N'iPhone 14 Pro Max 128GB Gold', 'phone3.jpg', 27490000, '2025-08-15', 1, '1000'),
(N'Xiaomi 14 12GB/256GB Black', 'phone4.jpg', 19990000, '2026-01-05', 1, '1000'),
(N'Samsung Galaxy Z Fold5 5G 512GB', 'phone5.jpg', 40990000, '2025-09-10', 1, '1000'),
(N'OPPO Find N3 Flip 5G Hồng', 'phone6.jpg', 22990000, '2025-12-01', 1, '1000'),
(N'iPhone 13 128GB Starlight', 'phone7.jpg', 15490000, '2025-05-20', 1, '1000'),
(N'Samsung Galaxy S23 FE 5G', 'phone8.jpg', 12990000, '2025-10-30', 1, '1000'),
(N'Xiaomi Redmi Note 13 Pro Plus', 'phone9.jpg', 9490000, '2026-01-18', 1, '1000'),
(N'Vivo V29e 5G 12GB Xanh', 'phone10.jpg', 8990000, '2025-11-11', 1, '1000'),
(N'iPhone 11 128GB White (VN/A)', 'phone11.jpg', 10490000, '2025-02-14', 1, '1000'),
(N'Samsung Galaxy A54 5G 256GB', 'phone12.jpg', 8490000, '2025-07-22', 1, '1000'),
(N'Realme 11 Pro Plus 5G', 'phone13.jpg', 11490000, '2025-09-09', 1, '1000'),
(N'ASUS ROG Phone 7 Ultimate', 'phone14.jpg', 29990000, '2025-06-01', 1, '1000'),
(N'Sony Xperia 1 V 256GB', 'phone15.jpg', 27990000, '2025-08-08', 1, '1000'),
(N'Google Pixel 8 Pro 128GB', 'phone16.jpg', 20500000, '2025-10-15', 1, '1000'),
(N'OPPO Reno10 5G 256GB Xanh', 'phone17.jpg', 9990000, '2025-11-05', 1, '1000'),
(N'Samsung Galaxy M54 5G', 'phone18.jpg', 7990000, '2025-12-25', 1, '1000'),
(N'Tecno Pova 5 Pro 8GB/256GB', 'phone19.jpg', 4590000, '2026-01-02', 1, '1000'),
(N'Nokia G22 4GB/128GB Grey', 'phone20.jpg', 3590000, '2025-03-10', 1, '1000'),
(N'MacBook Air M2 2023 13.6 inch 8GB/256GB', 'laptop1.jpg', 24990000, '2025-09-15', 1, '1001'),
(N'MacBook Pro 14 inch M3 Pro 18GB/512GB', 'laptop2.jpg', 49990000, '2026-01-05', 1, '1001'),
(N'Dell XPS 13 Plus 9320 i7-1360P OLED', 'laptop3.jpg', 45990000, '2025-11-20', 1, '1001'),
(N'ASUS ROG Strix G16 G614JV i7-13650HX', 'laptop4.jpg', 32990000, '2025-12-10', 1, '1001'),
(N'HP Spectre x360 14 ef2030TU i7-1355U', 'laptop5.jpg', 39990000, '2025-10-05', 1, '1001'),
(N'Lenovo Legion Pro 5 16IRX9 i9-14900HX', 'laptop6.jpg', 42990000, '2026-01-15', 1, '1001'),
(N'Acer Predator Helios Neo 16 i7-13700HX', 'laptop7.jpg', 29990000, '2025-08-20', 1, '1001'),
(N'MSI Cyborg 15 A12VE i5-12450H RTX 4050', 'laptop8.jpg', 19990000, '2025-07-12', 1, '1001'),
(N'MacBook Air M1 2020 8GB/256GB Gold', 'laptop9.jpg', 16990000, '2025-05-10', 1, '1001'),
(N'LG Gram 2023 14Z90R i7-1360P 16GB', 'laptop10.jpg', 35990000, '2025-09-30', 1, '1001'),
(N'Dell Inspiron 14 7430 2-in-1 i5-1335U', 'laptop11.jpg', 17490000, '2025-06-25', 1, '1001'),
(N'ASUS Zenbook S 13 OLED UX5304 i7', 'laptop12.jpg', 33990000, '2025-11-01', 1, '1001'),
(N'HP Pavilion 15 eg3093TU i5-1335U', 'laptop13.jpg', 14990000, '2025-08-15', 1, '1001'),
(N'Lenovo ThinkPad X1 Carbon Gen 11', 'laptop14.jpg', 52990000, '2025-12-20', 1, '1001'),
(N'Acer Swift Go 14 SFG14 OLED i5-13500H', 'laptop15.jpg', 18990000, '2025-10-18', 1, '1001'),
(N'MSI Modern 14 C13M i5-1335U Silver', 'laptop16.jpg', 12490000, '2025-04-30', 1, '1001'),
(N'Gigabyte G5 MF F2VN333SH i5-12450H', 'laptop17.jpg', 21490000, '2025-09-05', 1, '1001'),
(N'Surface Laptop 5 13.5 inch i5/8GB/256', 'laptop18.jpg', 25990000, '2025-11-15', 1, '1001'),
(N'ASUS TUF Gaming F15 FX507ZC4 i5', 'laptop19.jpg', 19490000, '2025-07-08', 1, '1001'),
(N'HP Victus 16 r0129TX i5-13500H RTX 4050', 'laptop20.jpg', 23990000, '2025-12-05', 1, '1001'),
(N'Apple Watch Ultra 2 49mm Titanium', 'watch1.jpg', 21990000, '2025-09-20', 1, '1002'),
(N'Apple Watch Series 9 45mm GPS', 'watch2.jpg', 10990000, '2025-10-10', 1, '1002'),
(N'Samsung Galaxy Watch6 Classic 47mm', 'watch3.jpg', 8990000, '2025-08-15', 1, '1002'),
(N'Garmin Fenix 7 Pro Solar', 'watch4.jpg', 23990000, '2025-07-20', 1, '1002'),
(N'Huawei Watch GT 4 46mm Dây da', 'watch5.jpg', 5990000, '2025-11-05', 1, '1002'),
(N'Xiaomi Watch 2 Pro LTE', 'watch6.jpg', 6290000, '2025-12-01', 1, '1002'),
(N'Apple Watch SE 2023 44mm GPS', 'watch7.jpg', 6990000, '2025-09-25', 1, '1002'),
(N'Samsung Galaxy Watch5 Pro 45mm', 'watch8.jpg', 7490000, '2025-06-15', 1, '1002'),
(N'Garmin Forerunner 965 GPS', 'watch9.jpg', 16490000, '2025-05-30', 1, '1002'),
(N'Amazfit GTR 4 Racetrack Grey', 'watch10.jpg', 4290000, '2025-10-20', 1, '1002'),
(N'Coros Pace 3 GPS Sport', 'watch11.jpg', 5990000, '2025-11-12', 1, '1002'),
(N'Suunto Race Titanium Charcoal', 'watch12.jpg', 14500000, '2026-01-08', 1, '1002'),
(N'Google Pixel Watch 2 Wifi', 'watch13.jpg', 8990000, '2025-10-15', 1, '1002'),
(N'Garmin Venu 3S Soft Gold', 'watch14.jpg', 10990000, '2025-09-05', 1, '1002'),
(N'Samsung Galaxy Watch6 44mm BT', 'watch15.jpg', 6490000, '2025-08-20', 1, '1002'),
(N'Huawei Watch Ultimate Expedition', 'watch16.jpg', 19990000, '2025-04-10', 1, '1002'),
(N'Xiaomi Smart Band 8 Pro', 'watch17.jpg', 1690000, '2026-01-02', 1, '1002'),
(N'Fitbit Charge 6 Black', 'watch18.jpg', 3990000, '2025-11-25', 1, '1002'),
(N'Amazfit T-Rex Ultra Abyss', 'watch19.jpg', 9990000, '2025-07-05', 1, '1002'),
(N'Garmin Epix Gen 2 Sapphire', 'watch20.jpg', 20990000, '2025-06-20', 1, '1002'),
(N'AirPods Pro 2023 USB-C', 'accessory1.jpg', 5990000, '2025-10-01', 1, '1003'),
(N'Samsung Galaxy Buds2 Pro', 'accessory2.jpg', 2990000, '2025-09-15', 1, '1003'),
(N'Sạc dự phòng Anker 335 20000mAh', 'accessory3.jpg', 1200000, '2025-11-20', 1, '1003'),
(N'Chuột Logitech MX Master 3S', 'accessory4.jpg', 2490000, '2025-08-05', 1, '1003'),
(N'Bàn phím cơ Keychron K2 Pro', 'accessory5.jpg', 2190000, '2025-12-10', 1, '1003'),
(N'Củ sạc Apple 20W chính hãng', 'accessory6.jpg', 550000, '2025-07-25', 1, '1003'),
(N'Sony WF-1000XM5 Noise Canceling', 'accessory7.jpg', 6490000, '2025-09-30', 1, '1003'),
(N'Loa Bluetooth JBL Flip 6', 'accessory8.jpg', 2390000, '2025-06-15', 1, '1003'),
(N'Sạc dự phòng Samsung 10000mAh 25W', 'accessory9.jpg', 790000, '2025-10-20', 1, '1003'),
(N'Chuột Gaming Razer DeathAdder V3', 'accessory10.jpg', 1690000, '2025-11-05', 1, '1003'),
(N'Tai nghe Marshall Major IV', 'accessory11.jpg', 3290000, '2025-05-12', 1, '1003'),
(N'Apple Pencil 2', 'accessory12.jpg', 2890000, '2025-12-01', 1, '1003'),
(N'Cáp sạc Baseus 100W Type-C', 'accessory13.jpg', 150000, '2026-01-05', 1, '1003'),
(N'Balo Laptop Tomtoc A77', 'accessory14.jpg', 1090000, '2025-08-20', 1, '1003'),
(N'Thẻ nhớ SanDisk Extreme Pro 128GB', 'accessory15.jpg', 450000, '2025-09-09', 1, '1003'),
(N'Ổ cứng SSD di động Samsung T7 1TB', 'accessory16.jpg', 2450000, '2025-11-15', 1, '1003'),
(N'Webcam Logitech C920s Pro', 'accessory17.jpg', 1890000, '2025-04-30', 1, '1003'),
(N'Tay cầm chơi game PS5 DualSense', 'accessory18.jpg', 1690000, '2025-10-10', 1, '1003'),
(N'Kính thực tế ảo Meta Quest 3', 'accessory19.jpg', 14990000, '2025-12-25', 1, '1003'),
(N'Đế sạc không dây MagSafe Apple', 'accessory20.jpg', 990000, '2025-07-08', 1, '1003'),
(N'iPad Pro M4 13 inch Wifi 256GB', 'tablet1.jpg', 37990000, '2026-01-10', 1, '1004'),
(N'Samsung Galaxy Tab S9 Ultra 5G', 'tablet2.jpg', 29990000, '2025-08-20', 1, '1004'),
(N'iPad Air 6 M2 11 inch Wifi 128GB', 'tablet3.jpg', 16990000, '2025-11-15', 1, '1004'),
(N'Xiaomi Pad 6 8GB/256GB Gold', 'tablet4.jpg', 8490000, '2025-09-05', 1, '1004'),
(N'iPad Gen 10 Wifi 64GB Silver', 'tablet5.jpg', 9490000, '2025-10-12', 1, '1004'),
(N'Samsung Galaxy Tab S9 FE+ Wifi', 'tablet6.jpg', 11990000, '2025-12-01', 1, '1004'),
(N'OPPO Pad 2 8GB/256GB Gray', 'tablet7.jpg', 12490000, '2025-07-25', 1, '1004'),
(N'Lenovo Tab P12 Pro 12.6 inch', 'tablet8.jpg', 14990000, '2025-06-30', 1, '1004'),
(N'iPad mini 6 Wifi 64GB Starlight', 'tablet9.jpg', 11990000, '2025-11-20', 1, '1004'),
(N'Surface Pro 9 i5/8GB/256GB', 'tablet10.jpg', 24500000, '2025-09-10', 1, '1004'),
(N'Samsung Galaxy Tab A9+ Wifi', 'tablet11.jpg', 5490000, '2026-01-05', 1, '1004'),
(N'Redmi Pad SE 6GB/128GB', 'tablet12.jpg', 4490000, '2025-10-15', 1, '1004'),
(N'Huawei MatePad 11.5 inch', 'tablet13.jpg', 6990000, '2025-08-08', 1, '1004'),
(N'iPad Pro M2 11 inch 5G 128GB', 'tablet14.jpg', 23990000, '2025-05-20', 1, '1004'),
(N'Samsung Galaxy Tab S6 Lite 2024', 'tablet15.jpg', 6990000, '2025-12-25', 1, '1004'),
(N'Lenovo Tab M10 Gen 3 4GB', 'tablet16.jpg', 3990000, '2025-09-18', 1, '1004'),
(N'Xiaomi Pad 5 6GB/128GB', 'tablet17.jpg', 7490000, '2025-04-30', 1, '1004'),
(N'Samsung Galaxy Tab Active4 Pro', 'tablet18.jpg', 15990000, '2025-11-05', 1, '1004'),
(N'iPad Gen 9 Wifi 64GB Space Gray', 'tablet19.jpg', 6990000, '2025-06-10', 1, '1004'),
(N'Surface Go 3 Pentium 6500Y', 'tablet20.jpg', 9990000, '2025-10-30', 1, '1004'),
(N'PC Gaming ASUS ROG Strix G16CH i7', 'pc1.jpg', 45990000, '2025-11-10', 1, '1005'),
(N'iMac 24 inch M3 2023 8CPU/10GPU', 'pc2.jpg', 36990000, '2026-01-15', 1, '1005'),
(N'PC Dell Inspiron 3020 i5-13400', 'pc3.jpg', 14590000, '2025-09-20', 1, '1005'),
(N'PC HP Pavilion TP01 i7-13700', 'pc4.jpg', 19990000, '2025-10-05', 1, '1005'),
(N'Mac Mini M2 2023 8GB/256GB', 'pc5.jpg', 14990000, '2025-08-12', 1, '1005'),
(N'PC Gaming MSI MAG Infinite S3', 'pc6.jpg', 28490000, '2025-12-01', 1, '1005'),
(N'PC Lenovo IdeaCentre 3 07IAB7', 'pc7.jpg', 9990000, '2025-07-25', 1, '1005'),
(N'PC Gaming Acer Predator Orion 5000', 'pc8.jpg', 55990000, '2025-11-30', 1, '1005'),
(N'Mac Studio M2 Max 32GB/512GB', 'pc9.jpg', 54990000, '2026-01-08', 1, '1005'),
(N'PC HP All-in-One 24-cr0005d', 'pc10.jpg', 17490000, '2025-09-15', 1, '1005'),
(N'PC Dell Alienware Aurora R16', 'pc11.jpg', 79990000, '2025-12-20', 1, '1005'),
(N'PC Asus ExpertCenter D5 Tower', 'pc12.jpg', 11490000, '2025-06-10', 1, '1005'),
(N'PC HP OMEN 45L GT22 RTX 4090', 'pc13.jpg', 99990000, '2025-10-22', 1, '1005'),
(N'Intel NUC 13 Pro Kit i5-1340P', 'pc14.jpg', 12500000, '2025-05-18', 1, '1005'),
(N'PC Lenovo Legion Tower 5i Gen 8', 'pc15.jpg', 32990000, '2025-08-05', 1, '1005'),
(N'PC Workstation Dell Precision 3660', 'pc16.jpg', 42500000, '2025-11-02', 1, '1005'),
(N'PC Gaming Corsair One i300', 'pc17.jpg', 85000000, '2025-04-30', 1, '1005'),
(N'PC HP Z2 Tower G9 Workstation', 'pc18.jpg', 38990000, '2025-09-08', 1, '1005'),
(N'PC Apple Mac Pro M2 Ultra', 'pc19.jpg', 199990000, '2026-01-01', 1, '1005'),
(N'PC Gaming Custom Gigabyte Aorus', 'pc20.jpg', 25990000, '2025-07-14', 1, '1005'),
(N'Màn hình Apple Studio Display 27 inch 5K', 'screen1.jpg', 39990000, '2025-10-10', 1, '1006'),
(N'Màn hình Dell UltraSharp U2723QE 4K', 'screen2.jpg', 13990000, '2025-09-15', 1, '1006'),
(N'Màn hình LG UltraGear 27GR95QE OLED 240Hz', 'screen3.jpg', 23990000, '2025-11-20', 1, '1006'),
(N'Samsung Odyssey OLED G9 49 inch 240Hz', 'screen4.jpg', 39990000, '2025-12-05', 1, '1006'),
(N'ASUS ROG Swift OLED PG27AQDM 27 inch', 'screen5.jpg', 25990000, '2025-08-01', 1, '1006'),
(N'Màn hình ViewSonic VX2728J 165Hz', 'screen6.jpg', 3590000, '2026-01-02', 1, '1006'),
(N'Màn hình MSI G274F 27 inch 180Hz', 'screen7.jpg', 4290000, '2025-10-25', 1, '1006'),
(N'Màn hình ASUS ProArt PA279CRV 4K', 'screen8.jpg', 11990000, '2025-07-14', 1, '1006'),
(N'Màn hình Dell P2422H 24 inch IPS', 'screen9.jpg', 4590000, '2025-06-30', 1, '1006'),
(N'Màn hình Cong Samsung ViewFinity S6 34 inch', 'screen10.jpg', 10990000, '2025-12-12', 1, '1006'),
(N'Màn hình LG 29WQ600-W UltraWide', 'screen11.jpg', 5490000, '2025-09-08', 1, '1006'),
(N'Màn hình Gigabyte G24F 2 180Hz', 'screen12.jpg', 3450000, '2025-11-18', 1, '1006'),
(N'Màn hình Acer Nitro VG270 E 100Hz', 'screen13.jpg', 2990000, '2025-05-22', 1, '1006'),
(N'Màn hình Dell Alienware AW3423DWF QD-OLED', 'screen14.jpg', 28990000, '2025-10-01', 1, '1006'),
(N'Màn hình BenQ Zowie XL2546K 240Hz', 'screen15.jpg', 10890000, '2025-08-11', 1, '1006'),
(N'Màn hình HP V24i G5 24 inch FHD', 'screen16.jpg', 2590000, '2026-01-08', 1, '1006'),
(N'Màn hình ASUS TUF Gaming VG27AQ 2K', 'screen17.jpg', 7990000, '2025-07-05', 1, '1006'),
(N'Màn hình ViewSonic ColorPro VP2756-2K', 'screen18.jpg', 8990000, '2025-11-02', 1, '1006'),
(N'Màn hình Samsung Smart Monitor M5 27 inch', 'screen19.jpg', 4990000, '2025-12-20', 1, '1006'),
(N'Màn hình MSI Pro MP243X 100Hz', 'screen20.jpg', 2390000, '2025-09-30', 1, '1006'),
(N'Loa Bluetooth Marshall Stanmore III', 'audio1.jpg', 9990000, '2025-10-15', 1, '1007'),
(N'Loa JBL PartyBox 310', 'audio2.jpg', 14900000, '2025-12-20', 1, '1007'),
(N'Tai nghe Sony WH-1000XM5 Chống ồn', 'audio3.jpg', 7990000, '2025-09-10', 1, '1007'),
(N'Loa Harman Kardon Aura Studio 4', 'audio4.jpg', 6990000, '2025-11-05', 1, '1007'),
(N'Tai nghe Bose QuietComfort Ultra', 'audio5.jpg', 9490000, '2026-01-05', 1, '1007'),
(N'Loa Thanh Samsung HW-Q990C 11.1.4ch', 'audio6.jpg', 21900000, '2025-08-25', 1, '1007'),
(N'Loa Marshall Acton III', 'audio7.jpg', 7490000, '2025-12-10', 1, '1007'),
(N'Tai nghe Apple AirPods Max', 'audio8.jpg', 12990000, '2025-07-15', 1, '1007'),
(N'Loa JBL Charge 5', 'audio9.jpg', 3490000, '2025-11-20', 1, '1007'),
(N'Loa Sony SRS-XV800 Karaoke', 'audio10.jpg', 11990000, '2025-09-30', 1, '1007'),
(N'Tai nghe Sennheiser Momentum 4', 'audio11.jpg', 8490000, '2025-10-25', 1, '1007'),
(N'Loa B&O Beosound A1 2nd Gen', 'audio12.jpg', 6890000, '2025-06-18', 1, '1007'),
(N'Loa Harman Kardon Go + Play 3', 'audio13.jpg', 7990000, '2025-12-05', 1, '1007'),
(N'Loa Marshall Woburn III', 'audio14.jpg', 14990000, '2025-11-15', 1, '1007'),
(N'Loa thanh Sony HT-S2000 3.1ch', 'audio15.jpg', 6490000, '2025-08-08', 1, '1007'),
(N'Tai nghe Audio-Technica ATH-M50x', 'audio16.jpg', 3690000, '2025-07-30', 1, '1007'),
(N'Loa Devialet Phantom II 98dB', 'audio17.jpg', 39990000, '2025-10-01', 1, '1007'),
(N'Loa JBL Pulse 5 LED', 'audio18.jpg', 5990000, '2025-09-20', 1, '1007'),
(N'Tai nghe Gaming Logitech G Pro X 2', 'audio19.jpg', 4690000, '2025-12-25', 1, '1007'),
(N'Loa Fender Monterey Bluetooth', 'audio20.jpg', 9900000, '2025-11-12', 1, '1007'),
(N'Sony Alpha A7 IV Body', 'cam1.jpg', 59990000, '2025-09-15', 1, '1008'),
(N'Flycam DJI Mavic 3 Pro Cine', 'cam2.jpg', 112990000, '2025-11-20', 1, '1008'),
(N'Canon EOS R6 Mark II Body', 'cam3.jpg', 58900000, '2025-10-05', 1, '1008'),
(N'Fujifilm X-T5 Kit 18-55mm', 'cam4.jpg', 46990000, '2025-12-10', 1, '1008'),
(N'GoPro Hero 12 Black', 'cam5.jpg', 9990000, '2025-08-25', 1, '1008'),
(N'Flycam DJI Mini 4 Pro Combo', 'cam6.jpg', 25990000, '2026-01-05', 1, '1008'),
(N'Sony ZV-E10 Kit 16-50mm', 'cam7.jpg', 16990000, '2025-07-30', 1, '1008'),
(N'Flycam DJI Air 3 Fly More Combo', 'cam8.jpg', 36990000, '2025-11-15', 1, '1008'),
(N'Nikon Z f Body Retro', 'cam9.jpg', 48900000, '2025-12-25', 1, '1008'),
(N'Insta360 X3 Quay 360 độ', 'cam10.jpg', 10500000, '2025-09-01', 1, '1008'),
(N'Canon EOS R50 Kit 18-45mm', 'cam11.jpg', 18900000, '2025-10-20', 1, '1008'),
(N'Flycam DJI Avata 2 Explorer', 'cam12.jpg', 29990000, '2025-06-15', 1, '1008'),
(N'Sony Alpha A6700 Body', 'cam13.jpg', 32990000, '2025-11-08', 1, '1008'),
(N'Gimbal DJI RS 3 Pro', 'cam14.jpg', 19990000, '2025-08-10', 1, '1008'),
(N'Fujifilm X100VI Limited', 'cam15.jpg', 42990000, '2026-01-12', 1, '1008'),
(N'Camera hành trình DJI Osmo Action 4', 'cam16.jpg', 8490000, '2025-09-22', 1, '1008'),
(N'Panasonic Lumix S5 II Body', 'cam17.jpg', 49990000, '2025-05-18', 1, '1008'),
(N'Flycam Autel Evo Nano+ Premium', 'cam18.jpg', 21990000, '2025-12-01', 1, '1008'),
(N'Ricoh GR IIIx Street Edition', 'cam19.jpg', 26990000, '2025-10-30', 1, '1008'),
(N'Sony Cinema Line FX30', 'cam20.jpg', 44990000, '2025-07-20', 1, '1008'),
(N'ASUS ROG Rapture GT-AX11000 Pro', 'net1.jpg', 12990000, '2025-11-15', 1, '1009'),
(N'TP-Link Deco X50 Mesh Wifi 6 (3-Pack)', 'net2.jpg', 5490000, '2025-10-05', 1, '1009'),
(N'Synology DiskStation DS923+ (NAS)', 'net3.jpg', 14500000, '2025-12-20', 1, '1009'),
(N'Linksys Velop Pro 6E (3-Pack)', 'net4.jpg', 9990000, '2025-08-10', 1, '1009'),
(N'Ubiquiti UniFi 6 Pro (U6-Pro)', 'net5.jpg', 4290000, '2025-09-30', 1, '1009'),
(N'Router Wifi 6 Asus RT-AX86U Pro', 'net6.jpg', 6490000, '2025-07-25', 1, '1009'),
(N'Google Nest Wifi Pro 6E', 'net7.jpg', 5990000, '2025-11-05', 1, '1009'),
(N'Thiết bị cân bằng tải DrayTek Vigor2927', 'net8.jpg', 4200000, '2025-06-18', 1, '1009'),
(N'TP-Link Archer AX73 AX5400', 'net9.jpg', 2390000, '2025-12-10', 1, '1009'),
(N'Netgear Nighthawk RAXE500 Wifi 6E', 'net10.jpg', 10990000, '2025-05-20', 1, '1009'),
(N'Switch Cisco CBS110-24T 24 Port', 'net11.jpg', 3890000, '2025-09-08', 1, '1009'),
(N'Router Gaming MSI RadiX AX6600', 'net12.jpg', 5490000, '2025-10-22', 1, '1009'),
(N'Ubiquiti Dream Machine SE', 'net13.jpg', 12900000, '2026-01-08', 1, '1009'),
(N'Bộ phát Wifi 4G TP-Link Archer MR600', 'net14.jpg', 2890000, '2025-07-15', 1, '1009'),
(N'Xiaomi Router AX3000 Mesh', 'net15.jpg', 1190000, '2025-08-30', 1, '1009'),
(N'NAS QNAP TS-464-8G', 'net16.jpg', 15990000, '2025-11-25', 1, '1009'),
(N'Router Wifi 6 Tenda TX12 Pro', 'net17.jpg', 890000, '2025-06-05', 1, '1009'),
(N'Aruba Instant On AP11D', 'net18.jpg', 3290000, '2025-12-15', 1, '1009'),
(N'Switch TP-Link TL-SG108PE PoE', 'net19.jpg', 1590000, '2025-09-12', 1, '1009'),
(N'Starlink Standard Kit Gen 3', 'net20.jpg', 13500000, '2026-01-02', 1, '1009'),
(N'Bàn phím cơ Razer BlackWidow V4 Pro', 'gear1.jpg', 5690000, '2025-11-10', 1, '1010'),
(N'Chuột Logitech G Pro X Superlight 2', 'gear2.jpg', 3490000, '2025-12-05', 1, '1010'),
(N'Ghế Gaming Secretlab TITAN Evo 2024', 'gear3.jpg', 13990000, '2025-10-20', 1, '1010'),
(N'Tai nghe SteelSeries Arctis Nova Pro Wireless', 'gear4.jpg', 8490000, '2026-01-15', 1, '1010'),
(N'Bàn phím Corsair K100 RGB Optical', 'gear5.jpg', 4990000, '2025-09-15', 1, '1010'),
(N'Tay cầm Xbox Elite Wireless Series 2', 'gear6.jpg', 4190000, '2025-08-30', 1, '1010'),
(N'Volăng đua xe Logitech G29 Driving Force', 'gear7.jpg', 7990000, '2025-12-25', 1, '1010'),
(N'Elgato Stream Deck MK.2', 'gear8.jpg', 3690000, '2025-11-01', 1, '1010'),
(N'Microphone Blue Yeti X Professional', 'gear9.jpg', 3490000, '2025-07-20', 1, '1010'),
(N'Chuột Razer DeathAdder V3 Pro', 'gear10.jpg', 2990000, '2025-10-10', 1, '1010'),
(N'Bàn phím ASUS ROG Azoth Custom', 'gear11.jpg', 6490000, '2025-12-12', 1, '1010'),
(N'Ghế Gaming AndaSeat Kaiser 3 Premium', 'gear12.jpg', 9900000, '2026-01-05', 1, '1010'),
(N'Máy chơi game cầm tay ASUS ROG Ally', 'gear13.jpg', 15990000, '2025-09-05', 1, '1010'),
(N'Tai nghe HyperX Cloud Alpha Wireless', 'gear14.jpg', 3990000, '2025-08-15', 1, '1010'),
(N'Tay cầm Sony DualSense Edge PS5', 'gear15.jpg', 5490000, '2025-11-25', 1, '1010'),
(N'Lót chuột Razer Strider Chroma', 'gear16.jpg', 1490000, '2025-06-30', 1, '1010'),
(N'Bàn phím cơ Akko 5075B Plus Naruto', 'gear17.jpg', 2290000, '2025-10-25', 1, '1010'),
(N'Chuột Gaming SteelSeries Aerox 5 Wireless', 'gear18.jpg', 2690000, '2025-07-10', 1, '1010'),
(N'Webcam Razer Kiyo Pro Streaming', 'gear19.jpg', 2990000, '2025-09-20', 1, '1010'),
(N'Đèn treo màn hình Yeelight Bar Pro', 'gear20.jpg', 1890000, '2025-12-01', 1, '1010');

select * from products

ALTER TABLE Products ADD Quantity INT DEFAULT 0;


select * from Categories

UPDATE Products
SET Quantity = ABS(CHECKSUM(NEWID())) % 200 + 1
WHERE Quantity IS NULL;
