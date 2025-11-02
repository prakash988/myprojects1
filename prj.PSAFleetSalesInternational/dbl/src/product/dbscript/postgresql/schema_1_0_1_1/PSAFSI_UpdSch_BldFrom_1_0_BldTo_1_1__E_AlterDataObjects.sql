/*
Created: 15.06.2020
Modified: 16.06.2020
Model: PSA Fleet Sales International (1.0.1.1)
Database: PostgreSQL 10
*/

-- Create triggers for table lsy_user_role_def

CREATE TRIGGER ti_lsy_user_role_def
  BEFORE INSERT
  ON lsy_user_role_def
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_user_role_def
  BEFORE UPDATE
  ON lsy_user_role_def
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Create triggers for table lsy_mandant

CREATE TRIGGER ti_lsy_mandant
  BEFORE INSERT
  ON lsy_mandant
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_mandant
  BEFORE UPDATE
  ON lsy_mandant
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Create triggers for table dsy_user_role

CREATE TRIGGER ti_dsy_user_role
  BEFORE INSERT
  ON dsy_user_role
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_user_role
  BEFORE UPDATE
  ON dsy_user_role
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


-- Create triggers for table dsy_dealer

CREATE TRIGGER ti_dsy_dealer
  BEFORE INSERT
  ON dsy_dealer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_dealer
  BEFORE UPDATE
  ON dsy_dealer
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


-- Create triggers for table lsy_sales_area

CREATE TRIGGER ti_lsy_sales_area
  BEFORE INSERT
  ON lsy_sales_area
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_sales_area
  BEFORE UPDATE
  ON lsy_sales_area
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


-- Create triggers for table dsy_user_sales_area

CREATE TRIGGER ti_dsy_user_sales_area
  BEFORE INSERT
  ON dsy_user_sales_area
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_user_sales_area
  BEFORE UPDATE
  ON dsy_user_sales_area
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


-- Create triggers for table dsy_dealer_person

CREATE TRIGGER ti_dsy_dealer_person
  BEFORE INSERT
  ON dsy_dealer_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_dealer_person
  BEFORE UPDATE
  ON dsy_dealer_person
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Create triggers for table dre_resource_data

CREATE TRIGGER ti_dre_resource_data
  BEFORE INSERT
  ON dre_resource_data
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dre_resource_data
  BEFORE UPDATE
  ON dre_resource_data
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Create triggers for table dre_document

CREATE TRIGGER ti_dre_document
  BEFORE INSERT
  ON dre_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dre_document
  BEFORE UPDATE
  ON dre_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Create triggers for table dco_contact

CREATE TRIGGER ti_dco_contact
  BEFORE INSERT
  ON dco_contact
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dco_contact
  BEFORE UPDATE
  ON dco_contact
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Create triggers for table dco_contact_participant

CREATE TRIGGER ti_dco_contact_participant
  BEFORE INSERT
  ON dco_contact_participant
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dco_contact_participant
  BEFORE UPDATE
  ON dco_contact_participant
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Create triggers for table dsy_news

CREATE TRIGGER ti_dsy_news
  BEFORE INSERT
  ON dsy_news
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_news
  BEFORE UPDATE
  ON dsy_news
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Create triggers for table dsy_news_document

CREATE TRIGGER ti_dsy_news_document
  BEFORE INSERT
  ON dsy_news_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_news_document
  BEFORE UPDATE
  ON dsy_news_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

-- Create triggers for table dsy_news_user_role

CREATE TRIGGER ti_dsy_news_user_role
  BEFORE INSERT
  ON dsy_news_user_role
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_news_user_role
  BEFORE UPDATE
  ON dsy_news_user_role
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

