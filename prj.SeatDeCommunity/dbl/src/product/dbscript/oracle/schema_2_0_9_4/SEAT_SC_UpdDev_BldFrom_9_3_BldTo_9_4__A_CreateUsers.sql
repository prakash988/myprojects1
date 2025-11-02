/*
  This script generates new database objects

  (c) 2011 Baader Computer, Jiri Pergl
*/

insert into "DSY_USER" 
(USER_ID, PORTAL_USER_ID, LOGIN_NAME, FIRST_NAME, LAST_NAME)
values ('208', '208', 'NewDealerInRegisteredGroup', 'Libor', 'Šiška');

insert into "DSY_USER" 
(USER_ID, PORTAL_USER_ID, LOGIN_NAME, FIRST_NAME, LAST_NAME)
values ('209', '209', 'NewSalesmanRetail', 'Petr', 'Troník');

insert into "DSY_USER" 
(USER_ID, PORTAL_USER_ID, LOGIN_NAME, FIRST_NAME, LAST_NAME)
values ('210', '210', 'NewSalesmanWholesale', 'Josef', 'Krupka');

insert into "DSY_USER" 
(USER_ID, PORTAL_USER_ID, LOGIN_NAME, FIRST_NAME, LAST_NAME)
values ('211', '211', 'NewSalesmanUsedcar', 'Jan', 'Plašil');


commit;
