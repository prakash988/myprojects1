/*
This script alters USER database objects

(c) 2009 Baader Computer, Roman Kunovsky
*/


alter table "DSC_USER" add "ID_DEALER" Number(38,0) NULL;
/

update DSC_USER
set ID_DEALER = (select d.ID_DEALER from DSC_DEALER d where d.DEALER_NUMBER = DSC_USER.DEALER_NUMBER);
/

alter table "DSC_USER" modify "ID_DEALER" Number(38,0) NOT NULL;
/
alter table "DSC_USER" drop column "DEALER_NUMBER";
/

ALTER TABLE "DSC_USER" ADD CONSTRAINT "FK1_DSC_USER" FOREIGN KEY ("ID_DEALER") REFERENCES "DSC_DEALER" ("ID_DEALER")
/

ALTER SEQUENCE "S_DSC_USER"
 INCREMENT BY 1
/

commit;