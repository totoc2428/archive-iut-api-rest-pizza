DROP TABLE IF EXISTS ingredients;

CREATE TABLE ingredients(
    id int primary key, 
    name text,
    price int
);


INSERT INTO ingredients VALUES (1,'pomme de terre',45);
INSERT INTO ingredients VALUES (2,'poivrons',3);
INSERT INTO ingredients VALUES (3,'chorizo',6);
INSERT INTO ingredients VALUES (4,'lardons',25);
INSERT INTO ingredients VALUES (5,'aubergines',10);
INSERT INTO ingredients VALUES (6,'champignons',4);