-- For JdbcTemplate uncomment table creation
-- For hibernate, table is created automatically, table creation must be commented
-- create table person (
--     id integer not null,
--     name varchar(255) not null,
--     location varchar(255),
--     birth_date timestamp,
--     primary key(id)
-- );
INSERT INTO PERSON (ID,NAME,LOCATION,BIRTH_DATE) VALUES(1001,'Leon','CDMX',current_timestamp());
INSERT INTO PERSON (ID,NAME,LOCATION,BIRTH_DATE) VALUES(1002,'Alfred','Guadalajara',current_timestamp());
INSERT INTO PERSON (ID,NAME,LOCATION,BIRTH_DATE) VALUES(1003,'Roman','Nuevo Leon',current_timestamp());
INSERT INTO PERSON (ID,NAME,LOCATION,BIRTH_DATE) VALUES(1004,'Pepe','Merida',current_timestamp());