CREATE DATABASE psafsi_unit_test
  WITH OWNER = psafsi_user
       ENCODING = 'UTF8'
       TABLESPACE = ldsc
       LC_COLLATE = 'Czech, Czech Republic'
       LC_CTYPE = 'Czech, Czech Republic'
       CONNECTION LIMIT = -1;

GRANT CONNECT, TEMPORARY ON DATABASE psafsi_unit_test TO public;
GRANT ALL ON DATABASE psafsi_unit_test TO psafsi_user;
