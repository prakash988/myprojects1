/*
Created: 28.4.2009
Modified: 28.4.2009
Model: SEAT Sales Competition
Database: Oracle 10g
*/

-- Create sequences section -------------------------------------------------

CREATE SEQUENCE "S_DSC_USER"
 INCREMENT BY 20
 START WITH 1000000
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

-- Create tables section -------------------------------------------------

-- Table DSC_USER

CREATE TABLE "DSC_USER"(
  "ID_USER" Number(38,0) NOT NULL,
  "LOGIN_NAME" NVarchar2(50) NOT NULL,
  "FIRST_NAME" NVarchar2(50),
  "LAST_NAME" NVarchar2(50),
  "DEALER_NUMBER" NVarchar2(10) NOT NULL,
  "IS_REGISTERED" Number(1,0) NOT NULL,
  "REGISTRATION_DATE" Date,
  "SEAT_NUMBER" Number(38,0),
  "SEAT_BANK_NUMBER" Number(38,0),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_LOGIN" NVarchar2(50),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_LOGIN" NVarchar2(50)
)
/

-- Create indexes for table DSC_USER

CREATE UNIQUE INDEX "XPK_DSC_USER" ON "DSC_USER" ("ID_USER")
/

CREATE UNIQUE INDEX "XIA_DCS_USER" ON "DSC_USER" ("LOGIN_NAME")
/

-- Add keys for table DSC_USER

ALTER TABLE "DSC_USER" ADD CONSTRAINT "XPK_DSC_USER" PRIMARY KEY ("ID_USER")
/

ALTER TABLE "DSC_USER" ADD CONSTRAINT "XAK1_DSC_USER" UNIQUE ("SEAT_NUMBER")
/

ALTER TABLE "DSC_USER" ADD CONSTRAINT "XAK2_DCS_USER" UNIQUE ("LOGIN_NAME")
/


COMMIT;

