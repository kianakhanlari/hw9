CREATE TABLE contacts
(
    id          INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name        VARCHAR(100),
    phoneNumber varchar(100)
);

drop table contacts;

create table undo
(
    name        VARCHAR(100),
    phoneNumber varchar(100)


);
INSERT INTO contacts (name, phoneNumber)
VALUES ('Ali Reza', '567,344,667'),
       ('Sara Mohammadi', '567,699,777'),
       ('Reza Karimi', '677,111,222'),
       ('Niloofar Ahmadi', '344'),
       ('Mohsen Jalali', '567'),
       ('Maryam Hosseini', '321'),
       ('Amir Hossein', '234'),
       ('Fatemeh Rahimi', '455');
DROP table  contacts;

