/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dca_car_bonus_application ADD deleted Bit NULL
go

begin transaction
go

update dca_car_bonus_application
set deleted = 0
go

commit
go

ALTER TABLE dca_car_bonus_application ALTER COLUMN deleted Bit NOT NULL
go



ALTER FUNCTION resolveCarBonusApplicationState (@aCarBonusApplicationId bigint)
RETURNS Char(1)
BEGIN
  DECLARE @carBonusApplicationExportLogId bigint;     
  DECLARE @amount Numeric(10,2);     
  DECLARE @state char(1);     
  DECLARE @deleted Bit;     
           
  select @carBonusApplicationExportLogId = cba.car_bonus_application_export_log_id, @deleted = cba.deleted 
  from dca_car_bonus_application cba
  where cba.car_bonus_application_id = @aCarBonusApplicationId;
  
  if (@deleted = 1) begin
    SET @state = 'D'
  end else
  begin
  
    select @amount = sum(cbap.amount)
    from dca_car_bonus_application_payment cbap
    where cbap.car_bonus_application_id = @aCarBonusApplicationId;

    if ((@amount is null) or (@amount = 0)) begin

      if (@carBonusApplicationExportLogId is null) 
        SET @state = 'A';
      else     
        SET @state = 'T';  
        
    end else  
      SET @state = 'P';
  end;    

  return @state;
END

go

