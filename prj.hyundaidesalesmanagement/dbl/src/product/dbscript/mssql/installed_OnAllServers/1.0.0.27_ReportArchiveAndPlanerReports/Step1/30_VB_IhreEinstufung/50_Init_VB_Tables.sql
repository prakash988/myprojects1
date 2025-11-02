-- select * from VB_JAHR

--drop procedure up_insert_VB_BONUS_DEFINITION;
-- go

create procedure up_insert_VB_BONUS_DEFINITION 
  @ID_VB_JAHR int,
  @VB_JVZ_STUFE_SORTIERUNG_INDEX int, 
  @VB_ERREICHUNG_STUFE_SORTIERUNG_INDEX int,
  @BONUS_PROZENT Numeric(9,2)
as
begin
  insert into VB_BONUS_DEFINITION  (ID_VB_JVZ_STUFE, ID_VB_ERREICHUNG_STUFE, BONUS_PROZENT)
  select js.ID_VB_JVZ_STUFE, es.ID_VB_ERREICHUNG_STUFE, @BONUS_PROZENT
  from VB_JVZ_STUFE js, VB_ERREICHUNG_STUFE es
  where js.SORTIERUNG_INDEX = @VB_JVZ_STUFE_SORTIERUNG_INDEX
        and js.ID_VB_JAHR = @ID_VB_JAHR
        and es.SORTIERUNG_INDEX = @VB_ERREICHUNG_STUFE_SORTIERUNG_INDEX
		and es.ID_VB_JAHR = @ID_VB_JAHR
end
go

begin tran

insert into VB_JAHR (JAHR)
values (2019);

declare @ID_VB_JAHR int;
select @ID_VB_JAHR = ID_VB_JAHR from VB_JAHR where JAHR = 2019;

insert into VB_JVZ_STUFE (ID_VB_JAHR, NAME, JVZ_VON, JVZ_BIS, SORTIERUNG_INDEX)
values (@ID_VB_JAHR, 'Stufe 0', 0, 69, 0),
       (@ID_VB_JAHR, 'Stufe 1', 70, 149, 1),
       (@ID_VB_JAHR, 'Stufe 2', 150, 199, 2),
       (@ID_VB_JAHR, 'Stufe 3', 200, 299, 3),
       (@ID_VB_JAHR, 'Stufe 4', 300, 399, 4),
       (@ID_VB_JAHR, 'Stufe 5', 400, 499, 5),
       (@ID_VB_JAHR, 'Stufe 6', 500, 699, 6),
       (@ID_VB_JAHR, 'Stufe 7', 700, 999, 7),
       (@ID_VB_JAHR, 'Stufe 8', 1000, 1499, 8),
       (@ID_VB_JAHR, 'Stufe 9', 1500, 2499, 9),
       (@ID_VB_JAHR, 'Stufe 10', 2500, 9999, 10);

insert into VB_ERREICHUNG_STUFE (ID_VB_JAHR, NAME, PROZENT_VON_INKLUSIVE, PROZENT_BIS_EXKLUSIVE, TYP, SORTIERUNG_INDEX)
values (@ID_VB_JAHR, '<80%', NULL, 80, 'W', 1),
       (@ID_VB_JAHR, '>=80%', 80, 100, 'S', 2),
       (@ID_VB_JAHR, '>=100%', 100, 110, 'N', 3),
       (@ID_VB_JAHR, '>=110%', 110, 120, 'N', 4),
       (@ID_VB_JAHR, '>=120%', 120, 130, 'N', 5),
       (@ID_VB_JAHR, '>=130%', 130, NULL, 'V', 6);

exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 0, 1, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 1, 1, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 2, 1, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 3, 1, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 4, 1, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 5, 1, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 6, 1, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 7, 1, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 8, 1, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 9, 1, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 10, 1, 0;

exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 0, 2, 0.00;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 1, 2, 1.55;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 2, 2, 1.80;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 3, 2, 2.05;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 4, 2, 2.30;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 5, 2, 2.55;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 6, 2, 2.80;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 7, 2, 3.05;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 8, 2, 3.30;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 9, 2, 3.55;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 10, 2, 3.80;

exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 0, 3, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 1, 3, 1.65;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 2, 3, 1.90;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 3, 3, 2.15;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 4, 3, 2.40;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 5, 3, 2.65;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 6, 3, 2.90;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 7, 3, 3.15;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 8, 3, 3.40;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 9, 3, 3.65;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 10, 3, 3.90;

exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 0, 4, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 1, 4, 1.70;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 2, 4, 1.95;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 3, 4, 2.20;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 4, 4, 2.45;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 5, 4, 2.70;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 6, 4, 2.95;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 7, 4, 3.20;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 8, 4, 3.45;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 9, 4, 3.70;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 10, 4, 3.95;

exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 0, 5, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 1, 5, 1.75;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 2, 5, 2.00;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 3, 5, 2.25;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 4, 5, 2.50;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 5, 5, 2.75;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 6, 5, 3.00;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 7, 5, 3.25;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 8, 5, 3.50;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 9, 5, 3.75;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 10, 5, 4.00;

exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 0, 6, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 1, 6, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 2, 6, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 3, 6, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 4, 6, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 5, 6, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 6, 6, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 7, 6, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 8, 6, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 9, 6, 0;
exec up_insert_VB_BONUS_DEFINITION @ID_VB_JAHR, 10, 6, 0;


insert into VB_PERIODE (ID_VB_JAHR, NAME, KURZNAME, MONAT_VON, MONAT_BIS, SORTIERUNG_INDEX)
values (@ID_VB_JAHR, 'Q1 (Abschlag)', 'Q1', 1, 3, 1),
       (@ID_VB_JAHR, 'Q2 (Abschlag)', 'Q2', 4, 6, 2),
       (@ID_VB_JAHR, 'Q3 (Abschlag)', 'Q3', 7, 9, 3),
       (@ID_VB_JAHR, 'Q4 (Abschlag)', 'Q4', 10, 12, 4),
       (@ID_VB_JAHR, '2019 gesamt', '2019', 1, 12, 5);

-- rollback
commit

-- select * from VB_BONUS_DEFINITION order by ID_VB_ERREICHUNG_STUFE, ID_VB_JVZ_STUFE
