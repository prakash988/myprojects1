/*
Created: 28.4.2009
Modified: 9.6.2009
Model: SEAT Budget Planner (1.0.1.0)
Database: Oracle 10g
*/

-- Create sequences section -------------------------------------------------

CREATE SEQUENCE "S_DSY_USER"
 INCREMENT BY 20
 START WITH 1
 NOMAXVALUE
 NOMINVALUE
 CACHE 20
/

-- Create tables section -------------------------------------------------

-- Table DSY_USER

CREATE TABLE "DSY_USER"(
  "USER_ID" Number(38,0) NOT NULL,
  "PORTAL_USER_ID" Number(38,0) NOT NULL,
  "LOGIN_NAME" NVarchar2(50) NOT NULL,
  "FIRST_NAME" NVarchar2(50),
  "LAST_NAME" NVarchar2(50),
  "CREATE_DATE" Timestamp(3),
  "CREATE_USER_ID" Number(38,0),
  "CHANGE_DATE" Timestamp(3),
  "CHANGE_USER_ID" Number(38,0)
)
/

-- Create indexes for table DSY_USER

CREATE UNIQUE INDEX "UIDX_DSY_USER_1" ON "DSY_USER" ("USER_ID")
/

CREATE UNIQUE INDEX "UIDX_DSY_USER_2" ON "DSY_USER" ("PORTAL_USER_ID")
/

-- Add keys for table DSY_USER

ALTER TABLE "DSY_USER" ADD CONSTRAINT "PK_DSY_USER" PRIMARY KEY ("USER_ID")
/

ALTER TABLE "DSY_USER" ADD CONSTRAINT "AK_DSY_USER_1" UNIQUE ("PORTAL_USER_ID")
/



