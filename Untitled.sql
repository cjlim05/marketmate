create schema marketmate;
use marketmate;
drop table users;
select *from users;
CREATE TABLE users (
    user_Id VARCHAR(50) NOT NULL PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(255) NULL,
    email VARCHAR(100) NOT NULL,
    mobile VARCHAR(20) NOT NULL,
    gender CHAR(1),
    age VARCHAR(20)
);


	CREATE TABLE stores (
		store_Id VARCHAR(100) NOT NULL PRIMARY KEY,
		business_number VARCHAR(50) NULL,
		storeName VARCHAR(100) NULL,
		zipcode VARCHAR(10) NULL,
		address VARCHAR(255) NULL,
		sido VARCHAR(50) NULL,
		bname VARCHAR(50) NULL,
		addressDetail VARCHAR(255) NULL,
		storeImage VARCHAR(255) NULL,
		field VARCHAR(255),
		user_Id VARCHAR(255) NOT NULL
	);
	select * from stores;

	CREATE TABLE menus (
		menu_Id VARCHAR(100) NOT NULL PRIMARY KEY, 
		menuName VARCHAR(100) NOT NULL,
		price INT NOT NULL,
		menuImage VARCHAR(255) NOT NULL,
		menuDescription TEXT NOT NULL,
		store_Id VARCHAR(100) NOT NULL,
		description VARCHAR(255),
        category VARCHAR(255)
	);


INSERT INTO menus (menu_Id, menuName, price, menuImage, menuDescription, store_Id, category) VALUES
(UUID(), '아메리카노', 4500, 'americano.jpg', '신선한 원두로 내린 깔끔한 맛의 에스프레소 커피', 'a32aa803-1522-4d8f-b178-45611ee24032', '커피'),
(UUID(), '카페 라떼', 5000, 'cafe_latte.jpg', '부드러운 우유 거품이 올라간 클래식 라떼', 'a32aa803-1522-4d8f-b178-45611ee24032', '커피'),
(UUID(), '자몽 에이드', 6500, 'grapefruit_ade.jpg', '쌉싸름하고 상큼한 자몽 맛이 일품인 수제 에이드', 'a32aa803-1522-4d8f-b178-45611ee24032', '주스/에이드'),
(UUID(), '딸기 주스', 6000, 'strawberry_juice.jpg', '제철 딸기를 갈아 만든 신선한 생과일 주스', 'a32aa803-1522-4d8f-b178-45611ee24032', '주스/에이드'),
(UUID(), '크로와상', 4000, 'croissant.jpg', '바삭하고 고소한 프랑스식 버터 크로와상', 'a32aa803-1522-4d8f-b178-45611ee24032', '베이커리'),
(UUID(), '초콜릿 케이크', 7000, 'chocolate_cake.jpg', '진한 초콜릿 풍미가 가득한 달콤한 케이크', 'a32aa803-1522-4d8f-b178-45611ee24032', '베이커리');
