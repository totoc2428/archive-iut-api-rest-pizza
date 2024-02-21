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
    CONSTRAINT fk_pizzas FOREIGN KEY (p_id) REFERENCES pizzas(p_id),
    CONSTRAINT fk_ingredients FOREIGN KEY (i_id) REFERENCES ingredients(i_id)
);

CREATE TABLE tokens(
    id TEXT PRIMARY KEY,
    acessLevel TEXT
);