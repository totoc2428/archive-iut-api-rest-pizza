DROP TABLE IF EXISTS compositions;
DROP TABLE IF EXISTS pizzas;
DROP TABLE IF EXISTS ingredients;
DROP TABLE IF EXISTS tokens;

CREATE TABLE ingredients(
    i_id int primary key, 
    name text,
    price int
);


INSERT INTO ingredients VALUES (1,'pomme de terre',45);
INSERT INTO ingredients VALUES (2,'poivrons',3);
INSERT INTO ingredients VALUES (3,'chorizo',6);
INSERT INTO ingredients VALUES (4,'lardons',25);
INSERT INTO ingredients VALUES (5,'aubergines',10);
INSERT INTO ingredients VALUES (6,'champignons',4);
INSERT INTO ingredients VALUES (7, 'fromage', 2);


CREATE TABLE pizzas(
    p_id int primary key,
    p_name text,
    pate text,
    basePrice int
);

CREATE TABLE compositions(
    p_id int,
    i_id int,
    CONSTRAINT pk_compo PRIMARY KEY (p_id, i_id),
    CONSTRAINT fk_pizzas FOREIGN KEY (p_id) REFERENCES pizzas(p_id) ON DELETE CASCADE,
    CONSTRAINT fk_ingredients FOREIGN KEY (i_id) REFERENCES ingredients(i_id) ON DELETE CASCADE
);

CREATE TABLE tokens(
    id TEXT PRIMARY KEY,
    acessLevel TEXT
);


INSERT INTO tokens VALUES ('933845da78cf4fbba37365cf0f48d4e4','LEVEL_1');
INSERT INTO tokens VALUES ('f2962d355fb8d610bdd224b7ae5d490a','LEVEL_2');
INSERT INTO tokens VALUES ('f50e7aaeffb75d2576e15184163929f8','LEVEL_3');
INSERT INTO tokens VALUES ('d1049e08363631e11367c606488b40df','LEVEL_4');

INSERT INTO pizzas VALUES (1,'margarita','classique',9);
INSERT INTO pizzas VALUES (2,'reine', 'classique', 8);
INSERT INTO pizzas VALUES (3,'veggie','sans gluten', 10);
INSERT INTO pizzas VALUES (4,'carnivore','fourée',12);

INSERT INTO compositions VALUES (1, 4);
INSERT INTO compositions VALUES (1, 7);
INSERT INTO compositions VALUES (1, 3);
INSERT INTO compositions VALUES (4, 3);
INSERT INTO compositions VALUES (4, 1);
INSERT INTO compositions VALUES (4, 7);
