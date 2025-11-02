-- This script initializes a BENUTZER Job.
-- 22.1.2019 Ladislav Nagy according to a previous script from Roman Kunovsky


begin transaction;

 insert into REGION (NAME, LEITER_NAME) values ('Nord', 'Kai Schröder');
 insert into REGION (NAME, LEITER_NAME) values ('Süd', 'Dirk Bohlinger');
 insert into REGION (NAME, LEITER_NAME) values ('Ost', 'Oliver Rittierodt');

 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '10', 'Sven Neumann' from REGION where NAME = 'Nord';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '11', 'Volker Kartte' from REGION where NAME = 'Nord';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '12', 'Felix Böhrer' from REGION where NAME = 'Nord';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '13', 'Thorsten Fabig' from REGION where NAME = 'Nord';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '14', 'Christian Simon' from REGION where NAME = 'Nord';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '15', 'Frank Weiser' from REGION where NAME = 'Nord';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '16', 'N. N.' from REGION where NAME = 'Nord';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '17', 'Oliver Rittierodt' from REGION where NAME = 'Nord';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '18', 'N. N.' from REGION where NAME = 'Nord';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '20', 'Jan Lake' from REGION where NAME = 'Süd';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '21', 'Wolfgang Schulte' from REGION where NAME = 'Süd';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '22', 'Marco Collet' from REGION where NAME = 'Süd';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '23', 'Florian Steiger' from REGION where NAME = 'Süd';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '24', 'Dirk Ohlendorf' from REGION where NAME = 'Süd';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '25', 'Thomas Wegfahrt' from REGION where NAME = 'Süd';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '26', 'Simone Botz' from REGION where NAME = 'Süd';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '27', 'Simone Botz' from REGION where NAME = 'Süd';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '28', 'Ralf Hähnel' from REGION where NAME = 'Süd';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '30', 'André Bergmann' from REGION where NAME = 'Ost';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '31', 'Asmund Hohmann' from REGION where NAME = 'Ost';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '32', 'Christian Wardein' from REGION where NAME = 'Ost';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '33', 'Marko Schmidt' from REGION where NAME = 'Ost';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '34', 'Sebastian Braun' from REGION where NAME = 'Ost';
 insert into DISTRIKT (ID_REGION, CODE, LEITER_NAME) select ID_REGION, '35', 'Christian Wirsing' from REGION where NAME = 'Ost';

  
commit;

-- select * from REGION
-- select * from DISTRIKT
