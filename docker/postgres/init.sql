CREATE TABLE IF NOT EXISTS utentiregistrati(
    nome VARCHAR(30) NOT NULL,
    cognome VARCHAR(30) NOT NULL,
    codfisc VARCHAR(30),
    via VARCHAR(50),
    civico VARCHAR(5),
    cap VARCHAR(6),
    comune VARCHAR(30),
    provincia VARCHAR(30),
    email VARCHAR(30) NOT NULL UNIQUE,
    username VARCHAR(30) PRIMARY KEY,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS playlist(
    id SERIAL PRIMARY KEY,
    nome VARCHAR(30) NOT NULL,
    username VARCHAR(30),
    FOREIGN KEY (username) REFERENCES utentiregistrati(username) ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE IF NOT EXISTS canzoni(
    id VARCHAR(255) PRIMARY KEY,
    titolo VARCHAR(900) NOT NULL,
    data DATE,
    durata INT CHECK (durata >= 0)
);

CREATE TABLE IF NOT EXISTS appartiene(
    idplaylist SERIAL,
    idcanzone VARCHAR(255),
    PRIMARY KEY (idplaylist, idcanzone),
    FOREIGN KEY (idplaylist) REFERENCES playlist(id) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (idcanzone) REFERENCES canzoni(id)
);

CREATE TABLE IF NOT EXISTS autori(
    id VARCHAR(255) PRIMARY KEY,
    nome VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS realizza(
    idcanzone VARCHAR(255),
    idautore VARCHAR(255),
    PRIMARY KEY (idcanzone, idautore),
    FOREIGN KEY (idcanzone) REFERENCES canzoni(id),
    FOREIGN KEY (idautore) REFERENCES autori(id) ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE IF NOT EXISTS emozioni(
    nome VARCHAR(30) PRIMARY KEY
);

CREATE TABLE IF NOT EXISTS valutazioni(
    username VARCHAR(30) NOT NULL,
    idcanzone VARCHAR(255) NOT NULL,
    emozione VARCHAR(30) NOT NULL,
    commento VARCHAR(256),
    voto INT NOT NULL CHECK (voto >= 1 AND voto <= 5),
    PRIMARY KEY (username, idcanzone, emozione),
    FOREIGN KEY (username) REFERENCES utentiregistrati(username) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (idcanzone) REFERENCES canzoni(id),
    FOREIGN KEY (emozione) REFERENCES emozioni(nome) ON DELETE CASCADE ON UPDATE CASCADE
);

INSERT INTO emozioni (nome) VALUES
    ('Amazement'),
    ('Solemnity'),
    ('Tenderness'),
    ('Nostalgia'),
    ('Calmness'),
    ('Power'),
    ('Joy'),
    ('Tension'),
    ('Sadness')
ON CONFLICT (nome) DO NOTHING;