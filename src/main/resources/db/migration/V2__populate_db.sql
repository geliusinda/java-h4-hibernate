INSERT INTO client (name) VALUES
('Alice Johnson'),
('Bob Smith'),
('Charlie Brown'),
('Diana Prince'),
('Ethan Hunt'),
('Fiona Green'),
('George Martin'),
('Hanna White'),
('Ivan Petrov'),
('Julia Stone');

INSERT INTO planet (id, name) VALUES
('MERCURY', 'Mercury'),
('VEN', 'Venus'),
('EARTH', 'Earth'),
('MARS', 'Mars'),
('JUPITER', 'Jupiter');

INSERT INTO ticket (client_id, from_planet_id, to_planet_id) VALUES
(1, 'EARTH', 'MARS'),
(2, 'MARS', 'EARTH'),
(3, 'VEN', 'EARTH'),
(4, 'EARTH', 'JUPITER'),
(5, 'JUPITER', 'MARS'),
(6, 'MERCURY', 'VEN'),
(7, 'VEN', 'MARS'),
(8, 'MARS', 'JUPITER'),
(9, 'EARTH', 'MERCURY'),
(10, 'JUPITER', 'EARTH');
