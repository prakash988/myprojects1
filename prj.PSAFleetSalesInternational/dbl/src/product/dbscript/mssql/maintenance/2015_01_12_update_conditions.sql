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
  --  print 'Updates car model bonus - @carModelName = ' + @carModelName + ' @discount= ' + cast(@discount as nvarchar(max)) + ' @@discountTo= ' + cast(@discountTo as nvarchar(max)) + ' @bonus ' + cast(@bonus as nvarchar(max))+ ' is default ' + cast(@isDefault as nvarchar(max)) + '.';	
    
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


declare @BKmitLieferabkommen dbo.ContractConditionTableType;

insert into @BKmitLieferabkommen select '108 Access',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5, 16;
insert into @BKmitLieferabkommen select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6, 6, 17;
insert into @BKmitLieferabkommen select 'RCZ R',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, 0, null;

execute dbo.updateContractCondition 1, 'BK mit Lieferabkommen', '2015-01-01 00:00:00.000', '2015-12-31 23:59:59.999', @BKmitLieferabkommen; 

declare @BKmitRahmenabkommen dbo.ContractConditionTableType;

insert into @BKmitRahmenabkommen select '108 Access',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5,5, 16;
insert into @BKmitRahmenabkommen select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6, 17;
insert into @BKmitRahmenabkommen select 'RCZ R',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, null;

execute dbo.updateContractCondition 1, 'BK mit Rahmenabkommen', '2015-01-01 00:00:00.000', '2015-12-31 23:59:59.999', @BKmitRahmenabkommen; 

declare @Verbande dbo.ContractConditionTableType;

insert into @Verbande select '108 Access',0,0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5,4.5, 16;
insert into @Verbande select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5, 17;
insert into @Verbande select 'RCZ R',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, null;

execute dbo.updateContractCondition 1, 'Verband', '2015-01-01 00:00:00.000', '2015-12-31 23:59:59.999', @Verbande; 

declare @Fahrschulleasing dbo.ContractConditionTableType;
insert into @Fahrschulleasing select '108 (Basismodell)',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, null;
insert into @Fahrschulleasing select '108 Access',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, null;
insert into @Fahrschulleasing select '3008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, null;

execute dbo.updateContractCondition 1, 'Fahrschulleasing', '2015-01-01 00:00:00.000', '2015-12-31 23:59:59.999', @Fahrschulleasing; 


/*
select count(*)
from dcu_contract_period cp
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_period_id = cp.contract_period_id) 
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
where cp.contract_condition_id <> cccm.contract_condition_id;
*/
/*
select cc.contract_condition_id, cc.valid_since, cc.valid_until, ct.contract_type_code, ct.contract_type_name, cm.car_model_name, cccm.sort_order, cccmb.discount_from, cccmb.discount_to, cccmb.bonus, cccmb.is_default
from lcu_contract_condition cc
     join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
     join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_id = cc.contract_condition_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
     left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id)
where ctg.mandant_id = 1 and cc.valid_since >= '2014-05-01'    
order by ct.contract_type_code, cccm.sort_order, cccmb.discount_from
*/

/*
select cp.contract_period_id, co.valid_since, cp.valid_since, cm.car_model_name, ccmb.discount, ccmb.bonus 
from dcu_contract_car_model_bonus ccmb
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_customer c on (c.customer_id = co.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
where cp.valid_since >= '2014-07-01' and d.mandant_id = 1
order by cp.contract_period_id, cccm.sort_order    
*/


commit
go




DROP PROCEDURE dbo.updateContractCondition
DROP FUNCTION dbo.findContractTypeId
DROP FUNCTION dbo.findCarModelId
DROP TYPE dbo.ContractConditionTableType
go
