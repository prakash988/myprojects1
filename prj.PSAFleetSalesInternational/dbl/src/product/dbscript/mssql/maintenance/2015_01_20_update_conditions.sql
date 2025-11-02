CREATE TYPE dbo.ContractConditionTableType AS TABLE 
 (Idx int identity(1,1),
  CarModelName NVARCHAR(100),
  D0 numeric(4,2),
  D1 numeric(4,2),
  D2 numeric(4,2),
  D3 numeric(4,2),
  D4 numeric(4,2),
  D5 numeric(4,2),
  D6 numeric(4,2),
  D7 numeric(4,2),
  D8 numeric(4,2),
  D9 numeric(4,2),
  D10 numeric(4,2),
  D11 numeric(4,2),
  D12 numeric(4,2),
  D13 numeric(4,2),
  D14 numeric(4,2),
  D15 numeric(4,2),
  D16 numeric(4,2),
  D17 numeric(4,2),
  D18 numeric(4,2),
  D19 numeric(4,2),
  D20 numeric(4,2),
  D21 numeric(4,2),
  D22 numeric(4,2),
  D23 numeric(4,2),
  D24 numeric(4,2),
  D25 numeric(4,2),
  D26 numeric(4,2),
  D27 numeric(4,2),
  D28 numeric(4,2),
  D29 numeric(4,2),
  D30 numeric(4,2),
  D31 numeric(4,2),
  D32 numeric(4,2),
  D33 numeric(4,2),
  D34 numeric(4,2),
  D35 numeric(4,2),
  D36 numeric(4,2),
  D37 numeric(4,2),
  D38 numeric(4,2),
  D39 numeric(4,2),
  D40 numeric(4,2),
  D41 numeric(4,2),
  D42 numeric(4,2),
  D43 numeric(4,2),
  D44 numeric(4,2),
  D45 numeric(4,2),
  D46 numeric(4,2),
  D47 numeric(4,2),
  D48 numeric(4,2),
  D49 numeric(4,2),
  D50 numeric(4,2),
  D51 numeric(4,2),
  DefaultDiscount int);
GO

CREATE FUNCTION dbo.findCarModelId(@MandantId bigint, @CarModelName nvarchar(100))
RETURNS bigint
AS
BEGIN
  declare @carModelId bigint;
  
  select @carModelId = cm.car_model_id
  from lca_car_model cm
  where cm.mandant_id = @MandantId and cm.car_model_name = @CarModelName     
     
  return @carModelId;
END
go

CREATE FUNCTION dbo.findContractTypeId(@MandantId bigint, @ContractTypeName nvarchar(50))
RETURNS bigint
AS
BEGIN
  declare @contractTypeId bigint;
  
  select @contractTypeId = ct.contract_type_id
  from lcu_contract_type ct
        join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
  where ctg.mandant_id = @MandantId and ct.contract_type_name = @ContractTypeName     
     
  return @contractTypeId;
END
go

CREATE PROCEDURE dbo.updateContractCondition(@MandantId bigint, @ContractTypeName nvarchar(50), @ValidSince datetime2(3), @ValidUntil datetime2(3), @ContractConditionTable dbo.ContractConditionTableType readonly)
AS
BEGIN
  declare @contractTypeId bigint;
  
  SET @contractTypeId = dbo.findContractTypeId(@MandantId, @ContractTypeName);
  if (@contractTypeId is null) begin
	  print 'The contract type ' + @ContractTypeName + ' hasn''t been found!';	
  end;
  
  declare @counter int;

  SET @counter = 1;

  WHILE(@counter <= (SELECT MAX(Idx) FROM @ContractConditionTable))
  BEGIN
    DECLARE @carModelName nvarchar(100)
    DECLARE @carModelId bigint
    DECLARE @contractConditionId bigint
    DECLARE @contractConditionCarModelId bigint
    DECLARE @defaultDiscount int
    DECLARE @defaultDiscountDefined bit;

    SELECT @carModelName = CarModelName, @defaultDiscount = DefaultDiscount FROM @ContractConditionTable WHERE Idx = @counter

	SET @carModelId = dbo.findCarModelId(@MandantId, @carModelName);
	if (@carModelId is null) begin
	  print 'The car model ' + @carModelName + ' hasn''t been found!';	
	  return;
 	end

	/* Select specific contract condition */
	select @contractConditionId = contract_condition_id 
	from lcu_contract_condition
	where valid_since = @ValidSince and contract_type_id = @contractTypeId;
	
	if (@contractConditionId is null) begin
	  print 'The contact condition ' + cast(@contractConditionId as nvarchar(max)) + ' hasn''t been found!';	
	  return;
 	end
 	
 	/* Select contract condition car model*/
 	select @contractConditionCarModelId = contract_condition_car_model_id 
	from lcu_contract_condition_car_model
	where contract_condition_id = @contractConditionId and car_model_id = @carModelId;
 	
	if (@contractConditionCarModelId is null) begin
	  print 'The contact condition car model ' + cast(@contractConditionCarModelId as nvarchar(max)) + ' hasn''t been found!';	
	  return;
 	end

   
	DECLARE @discount int;
	DECLARE @bonus numeric(4,2);
	DECLARE @discountTo numeric(4,2);
	--DECLARE @testCount int;
	
	SET @discount = 0;
	
	WHILE (@discount <= 51)
	BEGIN
	  DECLARE @sqlCommand nvarchar(1000)
	  SET @sqlCommand = 'SELECT @bonus = D' + CONVERT(varchar(5),@discount) + ' FROM @ContractConditionTable WHERE Idx = ' + CONVERT(varchar(5), @counter)
	  exec sp_executesql @sqlCommand, N'@ContractConditionTable dbo.ContractConditionTableType READONLY, @bonus numeric(4,2) out', @ContractConditionTable, @bonus out
	
	  declare @isDefault bit;
  
      if (@discount = 51) begin
	    SET @discountTo = 99.99
	  end else
	  begin
	    SET @discountTo = @discount + 0.99
	  end;  	
    
	  if (@defaultDiscount = @discount) begin
	  -- print '@carModelName = ' + @carModelName + ' @discount= ' + cast(@discount as nvarchar(max)) + ' @bonus= ' + cast(@bonus as nvarchar(max))
	    SET @isDefault = 1;
	  end else
	  begin
	    SET @isDefault = 0;
	  end;  	
    
    /* Updates car model bonus */
    print 'Updates car model bonus - @carModelName = ' + @carModelName + ' @discount= ' + cast(@discount as nvarchar(max)) + ' @@discountTo= ' + cast(@discountTo as nvarchar(max)) + ' @bonus ' + cast(@bonus as nvarchar(max))+ ' is default ' + cast(@isDefault as nvarchar(max)) + '.';	
    
    /*SET @testCount = (select COUNT(*) from lcu_contract_condition_car_model_bonus
     where contract_condition_car_model_id = @contractConditionCarModelId and discount_from = @discount and discount_to = @discountTo);*/
     
    -- print 'Count car model bonus ' + cast(@testCount as nvarchar(max));
     
     update lcu_contract_condition_car_model_bonus
	 set bonus = @bonus, is_default = @isDefault
	 where contract_condition_car_model_id = @contractConditionCarModelId and discount_from = @discount and discount_to = @discountTo;
	 
	 
	  SET @discount = @discount + 1
	END
	
    SET @counter = @counter + 1
  END

  return;
END
go

begin transaction


declare @Taxiunternehmen dbo.ContractConditionTableType;

insert into @Taxiunternehmen select 'iOn',7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,25;
insert into @Taxiunternehmen select '108 (Basismodell)',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,4,14;
insert into @Taxiunternehmen select '108 Access',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,16;
insert into @Taxiunternehmen select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,17;
insert into @Taxiunternehmen select '207 CC Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,24;
insert into @Taxiunternehmen select '208 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,23;
insert into @Taxiunternehmen select '2008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,21;
insert into @Taxiunternehmen select '2008 Business Line',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,21;
insert into @Taxiunternehmen select '308 Lim NEU Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,22;
insert into @Taxiunternehmen select '308 SW NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,23;
insert into @Taxiunternehmen select '308 SW NEU Business Line',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,23;
insert into @Taxiunternehmen select '308 CC Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,22;
insert into @Taxiunternehmen select 'RCZ Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,24;
insert into @Taxiunternehmen select 'RCZ R',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '3008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,25;
insert into @Taxiunternehmen select '3008 Business Line',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,25;
insert into @Taxiunternehmen select '3008 Hybrid',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,21;
insert into @Taxiunternehmen select '4008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,21;
insert into @Taxiunternehmen select '508 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,25;
insert into @Taxiunternehmen select '508 SW Business Line',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,25;
insert into @Taxiunternehmen select '508 RXH',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,22;
insert into @Taxiunternehmen select '5008 Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,27;
insert into @Taxiunternehmen select '5008 Business Line',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,27;
insert into @Taxiunternehmen select 'Bipper Tepee Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,24;
insert into @Taxiunternehmen select 'Partner Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,32;
insert into @Taxiunternehmen select 'Bipper NFZ',3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,30;
insert into @Taxiunternehmen select 'Partner NFZ (außer Partner Electric)',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,32;
insert into @Taxiunternehmen select 'Partner Electric',2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,null;
insert into @Taxiunternehmen select 'Expert Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,32;
insert into @Taxiunternehmen select 'Expert NFZ',4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,23,23,23,23,23,23,23,23,23,23,23,23,23,23,23,37;
insert into @Taxiunternehmen select 'Boxer PKW ',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,37;
insert into @Taxiunternehmen select 'Boxer NFZ nur L1',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,37;
insert into @Taxiunternehmen select 'Boxer NFZ ab L2 + Triebkopf',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,21,21,21,39;

execute dbo.updateContractCondition 1, 'Taxiunternehmen', '2015-01-01 00:00:00.000', '2015-12-31 23:59:59.999', @Taxiunternehmen;

rollback
go




DROP PROCEDURE dbo.updateContractCondition
DROP FUNCTION dbo.findContractTypeId
DROP FUNCTION dbo.findCarModelId
DROP TYPE dbo.ContractConditionTableType
go
