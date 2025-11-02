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
  DefaultDiscount int);
GO


CREATE PROCEDURE dbo.generateNextId(@TableName varchar(100), @Value bigint output)
AS
BEGIN

  select @Value = sequence_value
  from dsy_table_sequence
  where sequence_name = 's_' + @TableName;
  
  update dsy_table_sequence
  set sequence_value = @Value + 1
  where sequence_name = 's_' + @TableName;

END
go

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

CREATE FUNCTION dbo.findCustomerContractConditionCarModelBonus(@CustomerContractConditionCarModelId bigint, @Discount numeric(4,2)) 
RETURNS numeric(4,2)
AS
BEGIN
  declare @bonus numeric(4,2);
  
  select @bonus = bonus
  from lcu_contract_condition_car_model_bonus
  where contract_condition_car_model_id = @CustomerContractConditionCarModelId and discount_from <= @Discount and discount_to >= @Discount; 
  
  return @bonus;
END
go

CREATE PROCEDURE dbo.createContractCondition(@MandantId bigint, @ContractTypeName nvarchar(50), @ValidSince datetime2(3), @ValidUntil datetime2(3), @ContractConditionTable dbo.ContractConditionTableType readonly)
AS
BEGIN
  declare @newContractConditionId bigint;
  declare @previousContractConditionId bigint;
  declare @contractTypeId bigint;
  
  SET @contractTypeId = dbo.findContractTypeId(@MandantId, @ContractTypeName);
  if (@contractTypeId is null) begin
	  print 'The contract type ' + @ContractTypeName + ' hasn''t been found!';	
  end;
  
  /* Updates end date of previous condition */
  
  select @previousContractConditionId = contract_condition_id
  from lcu_contract_condition
  where contract_type_id = @contractTypeId and valid_until between @ValidSince and @ValidUntil;
  
  if (@previousContractConditionId is not null) begin
    update lcu_contract_condition
    set valid_until = dateadd(ms, -1, @ValidSince)
    where contract_condition_id = @previousContractConditionId;
  end; 
    
  /* Inserts new contract conditions */
  execute dbo.generateNextId 'lcu_contract_condition', @newContractConditionId output;	

  insert into lcu_contract_condition (
    contract_condition_id,
    contract_type_id,
    valid_since,
    valid_until
  )
  values (
    @newContractConditionId,
    @contractTypeId,
    @ValidSince,
    @ValidUntil
  );

  declare @counter int;

  SET @counter = 1;

  WHILE(@counter <= (SELECT MAX(Idx) FROM @ContractConditionTable))
  BEGIN
    DECLARE @carModelName nvarchar(100)
    DECLARE @carModelId bigint
    DECLARE @defaultDiscount int

    SELECT @carModelName = CarModelName, @defaultDiscount = DefaultDiscount FROM @ContractConditionTable WHERE Idx = @counter

	SET @carModelId = dbo.findCarModelId(@MandantId, @carModelName);
	if (@carModelId is null) begin
	  print 'The car model ' + @carModelName + ' hasn''t been found!';	
	
	  execute dbo.generateNextId 'lca_car_model', @carModelId output; 

	  insert into lca_car_model (
	    car_model_id,
		mandant_id,
		car_model_name
	  )
	  values (
	    @carModelId,
		@MandantId,
		@carModelName
	  );
 
	end


    declare @newContractConditionCarModelId bigint;
  
    execute dbo.generateNextId 'lcu_contract_condition_car_model', @newContractConditionCarModelId output;	
    
    insert into lcu_contract_condition_car_model (
      contract_condition_car_model_id,
      contract_condition_id,
      car_model_id,
      active,
      action_code,
      sort_order
    )
    values (
      @newContractConditionCarModelId,
      @newContractConditionId,
      @carModelId,
      1,
      null,
      @counter*10
    );

	DECLARE @discount int;
	DECLARE @bonus numeric(4,2);
	DECLARE @discountTo numeric(4,2);
	SET @discount = 0;
	WHILE (@discount <= 50)
	BEGIN
	  DECLARE @sqlCommand nvarchar(1000)
	  SET @sqlCommand = 'SELECT @bonus = D' + CONVERT(varchar(5),@discount) + ' FROM @ContractConditionTable WHERE Idx = ' + CONVERT(varchar(5), @counter)
	  exec sp_executesql @sqlCommand, N'@ContractConditionTable dbo.ContractConditionTableType READONLY, @bonus numeric(4,2) out', @ContractConditionTable, @bonus out
	
	  	
      declare @newContractConditionCarModelBonusId bigint;
      declare @isDefault bit;
  
      execute dbo.generateNextId 'lcu_contract_condition_car_model_bonus', @newContractConditionCarModelBonusId output;	
    
	  if (@discount = 50) begin
	    SET @discountTo = 99.99
	  end else
	  begin
	    SET @discountTo = @discount + 0.99
	  end;  	
    
	  if (@defaultDiscount = @discount) begin
	    SET @isDefault = 1
	  end else
	  begin
	    SET @isDefault = 0
	  end;  	
    
      insert into lcu_contract_condition_car_model_bonus (
        contract_condition_car_model_bonus_id,
        contract_condition_car_model_id,
        discount_from,
        discount_to,
        bonus,
        is_default
      )
      values (
        @newContractConditionCarModelBonusId,
        @newContractConditionCarModelId,
        @discount,
        @discountTo,
        @bonus,
        @isDefault
      );    	
	
	  SET @discount = @discount + 1
	END

    SET @counter = @counter + 1
  END

  return;
END
go

CREATE PROCEDURE dbo.splitContractCondition(@SourceContractConditionId bigint, @SourceValidUntil datetime2(3))
AS
BEGIN
  declare @oldValidUntil datetime2(3);
  declare @oldContractTypeId bigint;
  declare @newContractConditionId bigint;

  select @oldContractTypeId = contract_type_id, @oldValidUntil = cc.valid_until
  from lcu_contract_condition cc
  where cc.contract_condition_id = @SourceContractConditionId;
  
  update lcu_contract_condition
  set valid_until = @SourceValidUntil
  where contract_condition_id = @SourceContractConditionId;

  execute dbo.generateNextId 'lcu_contract_condition', @newContractConditionId output;	

  insert into lcu_contract_condition (
    contract_condition_id,
    contract_type_id,
    valid_since,
    valid_until
  )
  values (
    @newContractConditionId,
    @oldContractTypeId,
    dateadd(ms, 1, @SourceValidUntil),
    @oldValidUntil
  );

  /* Copy contract condition car models */
  declare @contractConditionCarModelId bigint;
  declare @carModelId bigint;
  declare @active bit;
  declare @actionCode varchar(30);
  declare @sortOrder int;
  
  declare cccm_cursor cursor for 
    select cccm.contract_condition_car_model_id, cccm.car_model_id, cccm.active, cccm.action_code
    from lcu_contract_condition_car_model cccm
    where cccm.contract_condition_id = @SourceContractConditionId
    order by cccm.sort_order;
    
  open cccm_cursor;

  fetch next from cccm_cursor 
  into @contractConditionCarModelId, @carModelId, @active, @actionCode;

  set @sortOrder = 0;	

  while @@FETCH_STATUS = 0
  begin
	declare @newContractConditionCarModelId bigint;
  
    execute dbo.generateNextId 'lcu_contract_condition_car_model', @newContractConditionCarModelId output;	
    
    insert into lcu_contract_condition_car_model (
      contract_condition_car_model_id,
      contract_condition_id,
      car_model_id,
      active,
      action_code,
      sort_order
    )
    values (
      @newContractConditionCarModelId,
      @newContractConditionId,
      @carModelId,
      @active,
      @actionCode,
      @sortOrder
    );
  
    /* Copy contract condition car model bonuses */
    
    declare @discountFrom numeric(4,2);
    declare @discountTo numeric(4,2);
    declare @bonus numeric(4,2);
    declare @isDefault bit;
    
    declare cccmb_cursor cursor for 
      select cccmb.discount_from, cccmb.discount_to, cccmb.bonus, cccmb.is_default
      from lcu_contract_condition_car_model_bonus cccmb
      where cccmb.contract_condition_car_model_id = @contractConditionCarModelId
      order by cccmb.discount_from;
    
    open cccmb_cursor;

    fetch next from cccmb_cursor 
    into @discountFrom, @discountTo, @bonus, @isDefault;
    
    while @@FETCH_STATUS = 0
    begin
      
      declare @newContractConditionCarModelBonusId bigint;
  
      execute dbo.generateNextId 'lcu_contract_condition_car_model_bonus', @newContractConditionCarModelBonusId output;	
    
      insert into lcu_contract_condition_car_model_bonus (
        contract_condition_car_model_bonus_id,
        contract_condition_car_model_id,
        discount_from,
        discount_to,
        bonus,
        is_default
      )
      values (
        @newContractConditionCarModelBonusId,
        @newContractConditionCarModelId,
        @discountFrom,
        @discountTo,
        @bonus,
        @isDefault
      );    
    
      fetch next from cccmb_cursor 
      into @discountFrom, @discountTo, @bonus, @isDefault;
    end;
    
    close cccmb_cursor;
    deallocate cccmb_cursor;

  
    set @sortOrder = @sortOrder + 5;	

    fetch next from cccm_cursor 
    into @contractConditionCarModelId, @carModelId, @active, @actionCode;
  
  end 
  close cccm_cursor;
  deallocate cccm_cursor;

  return;
END
go


CREATE PROCEDURE dbo.generateContractConditionCarModelBonus(@ContractConditionCarModelId bigint, @Discount numeric(4,2), @Bonus numeric(4,2))
AS
BEGIN
  delete from lcu_contract_condition_car_model_bonus
  where contract_condition_car_model_id = @ContractConditionCarModelId;
  
  declare @newContractConditionCarModelBonusId bigint;
  
  execute dbo.generateNextId 'lcu_contract_condition_car_model_bonus', @newContractConditionCarModelBonusId output;	  
  
  insert into lcu_contract_condition_car_model_bonus (
    contract_condition_car_model_bonus_id,
    contract_condition_car_model_id,
    discount_from,
    discount_to,
    bonus,
    is_default
  )
  values (
    @newContractConditionCarModelBonusId,
    @ContractConditionCarModelId,
    0.00,
    @Discount - 0.01,
    0.00,
    0);    

  execute dbo.generateNextId 'lcu_contract_condition_car_model_bonus', @newContractConditionCarModelBonusId output;	  
  
  insert into lcu_contract_condition_car_model_bonus (
    contract_condition_car_model_bonus_id,
    contract_condition_car_model_id,
    discount_from,
    discount_to,
    bonus,
    is_default
  )
  values (
    @newContractConditionCarModelBonusId,
    @ContractConditionCarModelId,
    @Discount,
    @Discount + 0.99,
    @Bonus,
    1);    

  execute dbo.generateNextId 'lcu_contract_condition_car_model_bonus', @newContractConditionCarModelBonusId output;	  
  
  insert into lcu_contract_condition_car_model_bonus (
    contract_condition_car_model_bonus_id,
    contract_condition_car_model_id,
    discount_from,
    discount_to,
    bonus,
    is_default
  )
  values (
    @newContractConditionCarModelBonusId,
    @ContractConditionCarModelId,
    @Discount + 1.00,
    99.99,
    @Bonus,
    0);    

END
go


CREATE PROCEDURE dbo.splitContractPeriod(@SourceContractPeriodId bigint, @SourceValidUntil datetime2(3), @NewContractConditionId bigint, @GenerateDefaultsForNewCarModels bit, @OverrideDiscount bit)
AS
BEGIN
  declare @oldValidUntil datetime2(3);
  declare @oldContractId bigint;
  declare @newContractPeriodId bigint;

  select @oldContractId = contract_id, @oldValidUntil = cp.valid_until
  from dcu_contract_period cp
  where cp.contract_period_id = @SourceContractPeriodId;
  
  update dcu_contract_period
  set valid_until = @SourceValidUntil
  where contract_period_id = @SourceContractPeriodId;

  execute dbo.generateNextId 'dcu_contract_period', @newContractPeriodId output;	

  insert into dcu_contract_period (
    contract_period_id,
    contract_id,
    contract_condition_id,
    valid_since,
    valid_until
  )
  values (
    @newContractPeriodId,
    @oldContractId,
    @NewContractConditionId,
    dateadd(ms, 1, @SourceValidUntil),
    @oldValidUntil
  );

  /* Copy contract condition car models */
  declare @newContractConditionCarModelId bigint;
  declare @carCount int;
  declare @discount numeric(4,2);
  declare @bonus numeric(4,2);
  declare @advertisingSubsidy numeric(10,2);
  declare @defaultDiscount numeric(4,2);
  declare @defaultBonus numeric(4,2);
  
  declare ccmb_cursor cursor for 
    select ncccm.contract_condition_car_model_id, ccmb.car_count, ccmb.discount, ccmb.bonus, ccmb.advertising_subsidy, ncccmb.discount_from, ncccmb.bonus
    from dcu_contract_car_model_bonus ccmb
         join lcu_contract_condition_car_model cccm on (ccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id)
         left outer join lcu_contract_condition_car_model ncccm on (ncccm.car_model_id = cccm.car_model_id and ncccm.contract_condition_id = @NewContractConditionId)
         left outer join lcu_contract_condition_car_model_bonus ncccmb on (ncccmb.contract_condition_car_model_id = ncccm.contract_condition_car_model_id and ncccmb.is_default = 1) 
         
    where ccmb.contract_period_id = @SourceContractPeriodId;
    
  open ccmb_cursor;

  fetch next from ccmb_cursor 
  into @newContractConditionCarModelId, @carCount, @discount, @bonus, @advertisingSubsidy, @defaultDiscount, @defaultBonus;

  while @@FETCH_STATUS = 0
  begin
  
    if (@newContractConditionCarModelId is not null) begin
  
		declare @newContractCarModelBonusId bigint;
	  
		execute dbo.generateNextId 'dcu_contract_car_model_bonus', @newContractCarModelBonusId output;	
	    
	    if (@OverrideDiscount = 1) begin
	      set @discount = @defaultDiscount;
	      set @bonus = @defaultBonus;
	    end else
	    begin
	    
			if (@discount is not null) begin
			  SET @bonus = dbo.findCustomerContractConditionCarModelBonus(@newContractConditionCarModelId, @discount);
			end else
			begin
			  SET @bonus = null;
			end;
		end;
	    
		insert into dcu_contract_car_model_bonus (
		  contract_car_model_bonus_id,
		  contract_period_id,
		  contract_condition_car_model_id,
		  car_count,
		  discount,
		  bonus,
		  advertising_subsidy,
		  car_model_comment,
		  bonus_comment
		)
		values (
		  @newContractCarModelBonusId,
		  @newContractPeriodId,
		  @newContractConditionCarModelId,
		  @carCount,
		  @discount,
		  @bonus,
		  @advertisingSubsidy,
		  null,
		  null
		);
  
    end;
  
    fetch next from ccmb_cursor 
    into @newContractConditionCarModelId, @carCount, @discount, @bonus, @advertisingSubsidy, @defaultDiscount, @defaultBonus;
  
  end 
  close ccmb_cursor;
  deallocate ccmb_cursor;



  /* Add defaults for missing car models */	
  
  if (@GenerateDefaultsForNewCarModels = 1) begin

	  declare cccm_cursor cursor for 
		select cccm.contract_condition_car_model_id, cccmb.discount_from, cccmb.bonus 
		from lcu_contract_condition_car_model cccm 
			 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and cccmb.is_default = 1) 
		where cccm.contract_condition_id = @NewContractConditionId and
			  not exists (select 1 from dcu_contract_car_model_bonus ccmb
										join dcu_contract_period cp on (ccmb.contract_period_id = cp.contract_period_id) 
								   where cp.contract_period_id = @newContractPeriodId and cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id);
	    
	  open cccm_cursor;

	  fetch next from cccm_cursor 
	  into @newContractConditionCarModelId, @discount, @bonus;

	  while @@FETCH_STATUS = 0
	  begin
	  
	--	declare @newContractCarModelBonusId bigint;
		  
		execute dbo.generateNextId 'dcu_contract_car_model_bonus', @newContractCarModelBonusId output;	
	    
		insert into dcu_contract_car_model_bonus (
		  contract_car_model_bonus_id,
		  contract_period_id,
		  contract_condition_car_model_id,
		  car_count,
		  discount,
		  bonus,
		  advertising_subsidy,
		  car_model_comment,
		  bonus_comment
		)
		values (
		  @newContractCarModelBonusId,
		  @newContractPeriodId,
		  @newContractConditionCarModelId,
		  null,
		  @discount,
		  @bonus,
		  null,
		  null,
		  null
		);

		fetch next from cccm_cursor 
		into @newContractConditionCarModelId, @discount, @bonus;
	  
	  end 
	  close cccm_cursor;
	  deallocate cccm_cursor;
  end;		  

  return;
END
go



CREATE PROCEDURE dbo.splitContractPeriods(@MandantId bigint, @SourceValidUntil datetime2(3))
AS
BEGIN

	declare @contractPeriodId bigint;
	declare @newContractConditionId bigint;
	declare @contractTypeName nvarchar(100);

	declare cp_cursor cursor for 
	  select cp.contract_period_id, ncc.contract_condition_id, ct.contract_type_name
	  from dcu_contract_period cp
		   join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id) 
		   join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
		   join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
		   left outer join lcu_contract_condition ncc on (ncc.contract_type_id = ct.contract_type_id and ncc.valid_since > @SourceValidUntil) 
	  where ctg.mandant_id = @MandantId and cp.valid_since <= @SourceValidUntil and cp.valid_until > @SourceValidUntil;     
	    
	open cp_cursor;

	fetch next from cp_cursor 
	into @contractPeriodId, @newContractConditionId, @contractTypeName;
	    
	while @@FETCH_STATUS = 0
	begin
	  if (@newContractConditionId is not null) begin
		declare @overwriteDiscount bit;
		
		if ((@contractTypeName = 'BK mit Rahmenabkommen (BS)') or (@contractTypeName = 'Verband')) begin
		  SET @overwriteDiscount = 1;
		end else
		begin
		  SET @overwriteDiscount = 0;
		end;


		execute dbo.splitContractPeriod @contractPeriodId, @SourceValidUntil, @newContractConditionId, 1, @overwriteDiscount; 
	  end else
		print 'Skipped contract period: ' + @contractTypeName;	
	 
	  fetch next from cp_cursor 
	  into @contractPeriodId, @newContractConditionId, @contractTypeName;
	end;

	close cp_cursor;
	deallocate cp_cursor;

  return;
END
go



begin transaction

declare @BKmitLieferabkommen dbo.ContractConditionTableType;

insert into @BKmitLieferabkommen select 'iOn',3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,null;
insert into @BKmitLieferabkommen select '107 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,null;
insert into @BKmitLieferabkommen select '108 (Basismodell)',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @BKmitLieferabkommen select '108 Access',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @BKmitLieferabkommen select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,null;
insert into @BKmitLieferabkommen select '207 CC Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @BKmitLieferabkommen select '208 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitLieferabkommen select '2008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @BKmitLieferabkommen select '308 ALT Serienmodelle (Lim und SW)',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitLieferabkommen select '308 Lim NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitLieferabkommen select '308 SW NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitLieferabkommen select '308 CC Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitLieferabkommen select 'RCZ Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitLieferabkommen select '3008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @BKmitLieferabkommen select '3008 Hybrid',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,null;
insert into @BKmitLieferabkommen select '4008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @BKmitLieferabkommen select '508 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitLieferabkommen select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,null;
insert into @BKmitLieferabkommen select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @BKmitLieferabkommen select '5008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @BKmitLieferabkommen select '807 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitLieferabkommen select 'Bipper Tepee Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitLieferabkommen select 'Partner Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @BKmitLieferabkommen select 'Bipper NFZ',3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,null;
insert into @BKmitLieferabkommen select 'Partner NFZ (auﬂer Partner Electric)',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @BKmitLieferabkommen select 'Partner Electric',2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,null;
insert into @BKmitLieferabkommen select 'Expert Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @BKmitLieferabkommen select 'Expert NFZ',4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,23,23,23,23,23,23,23,23,23,23,23,23,23,23,null;
insert into @BKmitLieferabkommen select 'Boxer PKW ',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @BKmitLieferabkommen select 'Boxer NFZ nur L1',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @BKmitLieferabkommen select 'Boxer NFZ ab L2 + Triebkopf',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,21,21,null;


execute dbo.createContractCondition 1, 'BK mit Lieferabkommen', '2014-05-01 00:00:00.000', '2014-12-31 23:59:59.999', @BKmitLieferabkommen; 


declare @BKmitRahmenabkommen dbo.ContractConditionTableType;

insert into @BKmitRahmenabkommen select 'iOn',3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,null;
insert into @BKmitRahmenabkommen select '107 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,null;
insert into @BKmitRahmenabkommen select '108 (Basismodell)',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @BKmitRahmenabkommen select '108 Access',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @BKmitRahmenabkommen select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,null;
insert into @BKmitRahmenabkommen select '207 CC Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @BKmitRahmenabkommen select '208 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitRahmenabkommen select '2008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @BKmitRahmenabkommen select '2008 Business Line',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @BKmitRahmenabkommen select '308 ALT Serienmodelle (Lim und SW)',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitRahmenabkommen select '308 SW ALT Business Line',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitRahmenabkommen select '308 Lim NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitRahmenabkommen select '308 SW NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitRahmenabkommen select '308 SW NEU Business Line',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitRahmenabkommen select '308 CC Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitRahmenabkommen select 'RCZ Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitRahmenabkommen select '3008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @BKmitRahmenabkommen select '3008 Business Line',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @BKmitRahmenabkommen select '3008 Hybrid',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,null;
insert into @BKmitRahmenabkommen select '4008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @BKmitRahmenabkommen select '508 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitRahmenabkommen select '508 SW Business Line',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitRahmenabkommen select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,null;
insert into @BKmitRahmenabkommen select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @BKmitRahmenabkommen select '5008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @BKmitRahmenabkommen select '5008 Business Line',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @BKmitRahmenabkommen select '807 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitRahmenabkommen select 'Bipper Tepee Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @BKmitRahmenabkommen select 'Partner Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @BKmitRahmenabkommen select 'Bipper NFZ',3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,null;
insert into @BKmitRahmenabkommen select 'Partner NFZ (auﬂer Partner Electric)',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @BKmitRahmenabkommen select 'Partner Electric',2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,null;
insert into @BKmitRahmenabkommen select 'Expert Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @BKmitRahmenabkommen select 'Expert NFZ',4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,23,23,23,23,23,23,23,23,23,23,23,23,23,23,null;
insert into @BKmitRahmenabkommen select 'Boxer PKW ',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @BKmitRahmenabkommen select 'Boxer NFZ nur L1',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @BKmitRahmenabkommen select 'Boxer NFZ ab L2 + Triebkopf',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,21,21,null;

execute dbo.createContractCondition 1, 'BK mit Rahmenabkommen', '2014-05-01 00:00:00.000', '2014-12-31 23:59:59.999', @BKmitRahmenabkommen; 

declare @BKRahmenabkommenBS dbo.ContractConditionTableType;

insert into @BKRahmenabkommenBS select 'iOn',2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5, 16;
insert into @BKRahmenabkommenBS select '107 Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, 24;
insert into @BKRahmenabkommenBS select '108 (Basismodell)',0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5, 15;
insert into @BKRahmenabkommenBS select '108 Access',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5, 17;
insert into @BKRahmenabkommenBS select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5, 18;
insert into @BKRahmenabkommenBS select '207 CC Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5, 24;
insert into @BKRahmenabkommenBS select '208 Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 23;
insert into @BKRahmenabkommenBS select '2008 Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5, 21;
insert into @BKRahmenabkommenBS select '308 ALT Serienmodelle (Lim und SW)',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @BKRahmenabkommenBS select '308 Lim NEU Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 23;
insert into @BKRahmenabkommenBS select '308 SW NEU Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5, 21;
insert into @BKRahmenabkommenBS select '308 CC Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @BKRahmenabkommenBS select 'RCZ Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
--insert into @BKRahmenabkommenBS select 'RCZ R',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7, 15;
insert into @BKRahmenabkommenBS select '3008 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13, 25;
insert into @BKRahmenabkommenBS select '3008 Hybrid',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9, 21;
insert into @BKRahmenabkommenBS select '4008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10, 21;
insert into @BKRahmenabkommenBS select '508 Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 25;
insert into @BKRahmenabkommenBS select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8, 22;
insert into @BKRahmenabkommenBS select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, 14;
insert into @BKRahmenabkommenBS select '5008 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13, 25;
insert into @BKRahmenabkommenBS select '807 Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 25;
insert into @BKRahmenabkommenBS select 'Bipper Tepee Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @BKRahmenabkommenBS select 'Partner Tepee Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5, 32;
insert into @BKRahmenabkommenBS select 'Bipper NFZ',3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5, 31;
insert into @BKRahmenabkommenBS select 'Partner NFZ (auﬂer Partner Electric)',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5, 32;
insert into @BKRahmenabkommenBS select 'Partner Electric',2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,null;
insert into @BKRahmenabkommenBS select 'Expert Tepee Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5, 32;
insert into @BKRahmenabkommenBS select 'Expert NFZ',4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5, 37;
insert into @BKRahmenabkommenBS select 'Boxer PKW ',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19, 37;
insert into @BKRahmenabkommenBS select 'Boxer NFZ nur L1',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19, 37;
insert into @BKRahmenabkommenBS select 'Boxer NFZ ab L2 + Triebkopf',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,21,21, 39;

execute dbo.createContractCondition 1, 'BK mit Rahmenabkommen (BS)', '2014-05-01 00:00:00.000', '2014-12-31 23:59:59.999', @BKRahmenabkommenBS; 

declare @Verbande dbo.ContractConditionTableType;
insert into @Verbande select 'iOn',2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5, 16;
insert into @Verbande select '107 Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, 24;
insert into @Verbande select '108 (Basismodell)',0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5, 15;
insert into @Verbande select '108 Access',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5, 17;
insert into @Verbande select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5, 18;
insert into @Verbande select '207 CC Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5, 24;
insert into @Verbande select '208 Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 23;
insert into @Verbande select '2008 Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5, 21;
insert into @Verbande select '308 ALT Serienmodelle (Lim und SW)',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @Verbande select '308 Lim NEU Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 23;
insert into @Verbande select '308 SW NEU Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5, 21;
insert into @Verbande select '308 CC Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @Verbande select 'RCZ Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
--insert into @Verbande select 'RCZ R',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7, 15;
insert into @Verbande select '3008 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13, 25;
insert into @Verbande select '3008 Hybrid',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9, 21;
insert into @Verbande select '4008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10, 21;
insert into @Verbande select '508 Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 25;
insert into @Verbande select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8, 22;
insert into @Verbande select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, 14;
insert into @Verbande select '5008 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13, 25;
insert into @Verbande select '807 Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 25;
insert into @Verbande select 'Bipper Tepee Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @Verbande select 'Partner Tepee Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5, 32;
insert into @Verbande select 'Bipper NFZ',3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5, 31;
insert into @Verbande select 'Partner NFZ (auﬂer Partner Electric)',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5, 32;
insert into @Verbande select 'Partner Electric',2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5, null;
insert into @Verbande select 'Expert Tepee Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5, 32;
insert into @Verbande select 'Expert NFZ',4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5, 37;
insert into @Verbande select 'Boxer PKW ',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19, 37;
insert into @Verbande select 'Boxer NFZ nur L1',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19, 37;
insert into @Verbande select 'Boxer NFZ ab L2 + Triebkopf',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,21,21, 39;

execute dbo.createContractCondition 1, 'Verband', '2014-05-01 00:00:00.000', '2014-12-31 23:59:59.999', @Verbande; 

declare @Sonderpramie dbo.ContractConditionTableType;
insert into @Sonderpramie select 'iOn',3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,null;
insert into @Sonderpramie select '107 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,null;
insert into @Sonderpramie select '108 (Basismodell)',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @Sonderpramie select '108 Access',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @Sonderpramie select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,null;
insert into @Sonderpramie select '207 CC Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @Sonderpramie select '208 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select '2008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @Sonderpramie select '2008 Business Line',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @Sonderpramie select '308 ALT Serienmodelle (Lim und SW)',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select '308 SW ALT Business Line',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select '308 Lim NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select '308 SW NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select '308 SW NEU Business Line',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select '308 CC Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select 'RCZ Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select '3008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @Sonderpramie select '3008 Business Line',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @Sonderpramie select '3008 Hybrid',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,null;
insert into @Sonderpramie select '4008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @Sonderpramie select '508 Lim Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select '508 SW Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select '508 SW Business Line',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,null;
insert into @Sonderpramie select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Sonderpramie select '5008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @Sonderpramie select '5008 Business Line',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @Sonderpramie select '807 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select 'Bipper Tepee Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Sonderpramie select 'Partner Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @Sonderpramie select 'Bipper NFZ',3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,null;
insert into @Sonderpramie select 'Partner NFZ (auﬂer Partner Electric)',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @Sonderpramie select 'Partner Electric',2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,null;
insert into @Sonderpramie select 'Expert Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @Sonderpramie select 'Expert NFZ',4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,23,23,23,23,23,23,23,23,23,23,23,23,23,23,null;
insert into @Sonderpramie select 'Boxer PKW ',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @Sonderpramie select 'Boxer NFZ nur L1',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @Sonderpramie select 'Boxer NFZ ab L2 + Triebkopf',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,21,21,null;

execute dbo.createContractCondition 1, 'Sonderpr‰mie', '2014-05-01 00:00:00.000', '2014-12-31 23:59:59.999', @Sonderpramie; 

declare @EUVertrage dbo.ContractConditionTableType;
insert into @EUVertrage select 'iOn',3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,null;
insert into @EUVertrage select '107 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,12.5,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @EUVertrage select '108 (Basismodell)',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @EUVertrage select '108 Access',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @EUVertrage select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,null;
insert into @EUVertrage select '207 CC Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14,14.5,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,15,null;
insert into @EUVertrage select '208 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @EUVertrage select '2008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,null;
insert into @EUVertrage select '2008 Business Line',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,null;
insert into @EUVertrage select '308 ALT Serienmodelle (Lim und SW)',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,13,13.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,null;
insert into @EUVertrage select '308 SW ALT Business Line',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,13,13.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,null;
insert into @EUVertrage select '308 Lim NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @EUVertrage select '308 SW NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @EUVertrage select '308 SW NEU Business Line',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @EUVertrage select '308 CC Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,13,13.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,null;
insert into @EUVertrage select 'RCZ Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,13,13.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,null;
insert into @EUVertrage select '3008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,14.5,15,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,null;
insert into @EUVertrage select '3008 Business Line',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,14.5,15,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,null;
insert into @EUVertrage select '3008 Hybrid',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9,10,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,null;
insert into @EUVertrage select '4008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,null;
insert into @EUVertrage select '508 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @EUVertrage select '508 SW Business Line',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @EUVertrage select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,9,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,null;
insert into @EUVertrage select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @EUVertrage select '5008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,14.5,15,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,null;
insert into @EUVertrage select '5008 Business Line',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,14.5,15,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,15.5,null;
insert into @EUVertrage select '807 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @EUVertrage select 'Bipper Tepee Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,13,13.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,14.5,null;
insert into @EUVertrage select 'Partner Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,19,19.5,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,null;
insert into @EUVertrage select 'Bipper NFZ',3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19.5,20,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,null;
insert into @EUVertrage select 'Partner NFZ (auﬂer Partner Electric)',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,19,19.5,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,null;
insert into @EUVertrage select 'Partner Electric',2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,null;
insert into @EUVertrage select 'Expert Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,19,19.5,20,20,20,20,20,20,20,20,20,20,20,20,20,20,20,null;
insert into @EUVertrage select 'Expert NFZ',4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,23,23,23.5,24,24.5,24.5,24.5,24.5,24.5,24.5,24.5,24.5,24.5,24.5,null;
insert into @EUVertrage select 'Boxer PKW ',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,20.5,null;
insert into @EUVertrage select 'Boxer NFZ nur L1',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,null;
insert into @EUVertrage select 'Boxer NFZ ab L2 + Triebkopf',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21.5,22,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,null;

execute dbo.createContractCondition 1, 'EU-Vertrag', '2014-05-01 00:00:00.000', '2014-12-31 23:59:59.999', @EUVertrage; 

declare @Fahrschulen dbo.ContractConditionTableType;
insert into @Fahrschulen select 'iOn',3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,null;
insert into @Fahrschulen select '107 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,null;
insert into @Fahrschulen select '108 (Basismodell)',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @Fahrschulen select '108 Access',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @Fahrschulen select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,null;
insert into @Fahrschulen select '207 CC Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @Fahrschulen select '208 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Fahrschulen select '2008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @Fahrschulen select '308 ALT Serienmodelle (Lim und SW)',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Fahrschulen select '308 Lim NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Fahrschulen select '308 SW NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Fahrschulen select '308 CC Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Fahrschulen select 'RCZ Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Fahrschulen select '3008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @Fahrschulen select '3008 Hybrid',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,null;
insert into @Fahrschulen select '4008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @Fahrschulen select '508 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Fahrschulen select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,null;
insert into @Fahrschulen select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulen select '5008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @Fahrschulen select '807 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Fahrschulen select 'Bipper Tepee Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Fahrschulen select 'Partner Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @Fahrschulen select 'Bipper NFZ',3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,null;
insert into @Fahrschulen select 'Partner NFZ (auﬂer Partner Electric)',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @Fahrschulen select 'Partner Electric',2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,null;
insert into @Fahrschulen select 'Expert Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @Fahrschulen select 'Expert NFZ',4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,23,23,23,23,23,23,23,23,23,23,23,23,23,23,null;
insert into @Fahrschulen select 'Boxer PKW ',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @Fahrschulen select 'Boxer NFZ nur L1',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @Fahrschulen select 'Boxer NFZ ab L2 + Triebkopf',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,21,21,null;

execute dbo.createContractCondition 1, 'Fahrschulen', '2014-05-01 00:00:00.000', '2014-12-31 23:59:59.999', @Fahrschulen; 

declare @Fahrschulleasing dbo.ContractConditionTableType;
insert into @Fahrschulleasing select 'iOn',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select '107 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select '108 (Basismodell)',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select '108 Access',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select '207 CC Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,null;
insert into @Fahrschulleasing select '208 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @Fahrschulleasing select '2008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @Fahrschulleasing select '308 ALT Serienmodelle (Lim und SW)',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,null;
insert into @Fahrschulleasing select '308 Lim NEU Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @Fahrschulleasing select '308 SW NEU Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @Fahrschulleasing select '308 CC Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,null;
insert into @Fahrschulleasing select 'RCZ Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select '3008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,8.5,null;
insert into @Fahrschulleasing select '3008 Hybrid',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select '4008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select '508 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,null;
insert into @Fahrschulleasing select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select '5008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select '807 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select 'Bipper Tepee Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select 'Partner Tepee Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select 'Bipper NFZ',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select 'Partner NFZ (auﬂer Partner Electric)',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select 'Partner Electric',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select 'Expert Tepee Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select 'Expert NFZ',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select 'Boxer PKW ',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select 'Boxer NFZ nur L1',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Fahrschulleasing select 'Boxer NFZ ab L2 + Triebkopf',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;

execute dbo.createContractCondition 1, 'Fahrschulleasing', '2014-05-01 00:00:00.000', '2014-12-31 23:59:59.999', @Fahrschulleasing; 

declare @Behorden dbo.ContractConditionTableType;
insert into @Behorden select 'iOn',3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,null;
insert into @Behorden select '107 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,null;
insert into @Behorden select '108 (Basismodell)',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @Behorden select '108 Access',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @Behorden select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,null;
insert into @Behorden select '207 CC Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @Behorden select '208 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Behorden select '2008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @Behorden select '308 ALT Serienmodelle (Lim und SW)',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Behorden select '308 Lim NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Behorden select '308 SW NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Behorden select '308 CC Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Behorden select 'RCZ Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Behorden select '3008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @Behorden select '3008 Hybrid',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,null;
insert into @Behorden select '4008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @Behorden select '508 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Behorden select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,null;
insert into @Behorden select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Behorden select '5008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @Behorden select '807 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Behorden select 'Bipper Tepee Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Behorden select 'Partner Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @Behorden select 'Bipper NFZ',3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,null;
insert into @Behorden select 'Partner NFZ (auﬂer Partner Electric)',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @Behorden select 'Partner Electric',2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,null;
insert into @Behorden select 'Expert Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @Behorden select 'Expert NFZ',4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,23,23,23,23,23,23,23,23,23,23,23,23,23,23,null;
insert into @Behorden select 'Boxer PKW ',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @Behorden select 'Boxer NFZ nur L1',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @Behorden select 'Boxer NFZ ab L2 + Triebkopf',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,21,21,null;

execute dbo.createContractCondition 1, 'Behˆrde', '2014-05-01 00:00:00.000', '2014-12-31 23:59:59.999', @Behorden; 

declare @Taxiunternehmen dbo.ContractConditionTableType;
insert into @Taxiunternehmen select 'iOn',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '107 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '108 (Basismodell)',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '108 Access',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '207 CC Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '208 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '2008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '308 ALT Serienmodelle (Lim und SW)',0,0,0,0,0,0,0,0,0,0,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Taxiunternehmen select '308 Lim NEU Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '308 SW NEU Serienmodelle',0,0,0,0,0,0,0,0,0,0,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '308 CC Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select 'RCZ Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '3008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '3008 Hybrid',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '4008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '508 Serienmodelle',0,0,0,0,0,0,0,0,0,0,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Taxiunternehmen select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0,0,0,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,null;
insert into @Taxiunternehmen select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select '5008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @Taxiunternehmen select '807 Serienmodelle',0,0,0,0,0,0,0,0,0,0,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Taxiunternehmen select 'Bipper Tepee Serienmodelle',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select 'Partner Tepee Serienmodelle',0,0,0,0,0,0,0,0,0,0,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @Taxiunternehmen select 'Bipper NFZ',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select 'Partner NFZ (auﬂer Partner Electric)',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select 'Partner Electric',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select 'Expert Tepee Serienmodelle',0,0,0,0,0,0,0,0,0,0,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @Taxiunternehmen select 'Expert NFZ',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select 'Boxer PKW ',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,20,20,20,20,20,20,20,20,20,20,20,20,null;
insert into @Taxiunternehmen select 'Boxer NFZ nur L1',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Taxiunternehmen select 'Boxer NFZ ab L2 + Triebkopf',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;

execute dbo.createContractCondition 1, 'Taxiunternehmen', '2014-05-01 00:00:00.000', '2014-12-31 23:59:59.999', @Taxiunternehmen; 

declare @AutovermieterRegional dbo.ContractConditionTableType;
insert into @AutovermieterRegional select 'iOn',3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,11,null;
insert into @AutovermieterRegional select '107 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,null;
insert into @AutovermieterRegional select '108 (Basismodell)',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @AutovermieterRegional select '108 Access',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @AutovermieterRegional select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,null;
insert into @AutovermieterRegional select '207 CC Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @AutovermieterRegional select '208 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @AutovermieterRegional select '2008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @AutovermieterRegional select '308 ALT Serienmodelle (Lim und SW)',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @AutovermieterRegional select '308 Lim NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @AutovermieterRegional select '308 SW NEU Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @AutovermieterRegional select '308 CC Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @AutovermieterRegional select 'RCZ Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @AutovermieterRegional select '3008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @AutovermieterRegional select '3008 Hybrid',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,null;
insert into @AutovermieterRegional select '4008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @AutovermieterRegional select '508 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @AutovermieterRegional select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,null;
insert into @AutovermieterRegional select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @AutovermieterRegional select '5008 Serienmodelle',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @AutovermieterRegional select '807 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @AutovermieterRegional select 'Bipper Tepee Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @AutovermieterRegional select 'Partner Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @AutovermieterRegional select 'Bipper NFZ',3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,null;
insert into @AutovermieterRegional select 'Partner NFZ (auﬂer Partner Electric)',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @AutovermieterRegional select 'Expert Tepee Serienmodelle',2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,18,null;
insert into @AutovermieterRegional select 'Expert NFZ',4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,23,23,23,23,23,23,23,23,23,23,23,23,23,23,null;
insert into @AutovermieterRegional select 'Boxer PKW ',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @AutovermieterRegional select 'Boxer NFZ nur L1',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @AutovermieterRegional select 'Boxer NFZ ab L2 + Triebkopf',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,21,21,null;

execute dbo.createContractCondition 1, 'Autovermieter - regional', '2014-05-01 00:00:00.000', '2014-12-31 23:59:59.999', @AutovermieterRegional;

declare @Leasinggesellsschaften dbo.ContractConditionTableType;
insert into @Leasinggesellsschaften select 'iOn',0,0,0,0,0,0,0,0,0,0,8,8.5,9,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,null;
insert into @Leasinggesellsschaften select '107 Serienmodelle',0,0,0,0,0,0,0,0,0,0,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Leasinggesellsschaften select '108 (Basismodell)',0,0,0,0,0,0,0,0,0,0,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @Leasinggesellsschaften select '108 Access',0,0,0,0,0,0,0,0,0,0,2.5,3,3.5,4,4.5,5,5.5,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,6,null;
insert into @Leasinggesellsschaften select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0,0,0,0,0,3,3.5,4,4.5,6,5.5,6,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,null;
insert into @Leasinggesellsschaften select '207 CC Serienmodelle',0,0,0,0,0,0,0,0,0,0,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @Leasinggesellsschaften select '208 Serienmodelle',0,0,0,0,0,0,0,0,0,0,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,null;
insert into @Leasinggesellsschaften select '2008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @Leasinggesellsschaften select '2008 Business Line',0,0,0,0,0,0,0,0,0,0,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,null;
insert into @Leasinggesellsschaften select '308 ALT Serienmodelle (Lim und SW)',0,0,0,0,0,0,0,0,0,0,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,null;
insert into @Leasinggesellsschaften select '308 SW ALT Business Line',0,0,0,0,0,0,0,0,0,0,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,null;
insert into @Leasinggesellsschaften select '308 Lim NEU Serienmodelle',0,0,0,0,0,0,0,0,0,0,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,12.5,null;
insert into @Leasinggesellsschaften select '308 SW NEU Serienmodelle',0,0,0,0,0,0,0,0,0,0,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Leasinggesellsschaften select '308 SW NEU Business Line',0,0,0,0,0,0,0,0,0,0,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Leasinggesellsschaften select '308 CC Serienmodelle',0,0,0,0,0,0,0,0,0,0,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Leasinggesellsschaften select 'RCZ Serienmodelle',0,0,0,0,0,0,0,0,0,0,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Leasinggesellsschaften select '3008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @Leasinggesellsschaften select '3008 Business Line',0,0,0,0,0,0,0,0,0,0,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,null;
insert into @Leasinggesellsschaften select '3008 Hybrid',0,0,0,0,0,0,0,0,0,0,3.5,4,4.5,5,5.5,6,6.5,7,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,7.5,null;
insert into @Leasinggesellsschaften select '4008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,null;
insert into @Leasinggesellsschaften select '508 Serienmodelle',0,0,0,0,0,0,0,0,0,0,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,null;
insert into @Leasinggesellsschaften select '508 SW Business Line',0,0,0,0,0,0,0,0,0,0,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,null;
insert into @Leasinggesellsschaften select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0,0,0,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,null;
insert into @Leasinggesellsschaften select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,null;
insert into @Leasinggesellsschaften select '5008 Serienmodelle',0,0,0,0,0,0,0,0,0,0,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @Leasinggesellsschaften select '5008 Business Line',0,0,0,0,0,0,0,0,0,0,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,14,null;
insert into @Leasinggesellsschaften select '807 Serienmodelle',0,0,0,0,0,0,0,0,0,0,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,12.5,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,null;
insert into @Leasinggesellsschaften select 'Bipper Tepee Serienmodelle',0,0,0,0,0,0,0,0,0,0,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,null;
insert into @Leasinggesellsschaften select 'Partner Tepee Serienmodelle',0,0,0,0,0,0,0,0,0,0,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,null;
insert into @Leasinggesellsschaften select 'Bipper NFZ',0,0,0,0,0,0,0,0,0,0,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,null;
insert into @Leasinggesellsschaften select 'Partner NFZ (auﬂer Partner Electric)',0,0,0,0,0,0,0,0,0,0,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,null;
insert into @Leasinggesellsschaften select 'Partner Electric',0,0,0,0,0,0,0,0,0,0,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5, 15;
insert into @Leasinggesellsschaften select 'Expert Tepee Serienmodelle',0,0,0,0,0,0,0,0,0,0,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,19,null;
insert into @Leasinggesellsschaften select 'Expert NFZ',0,0,0,0,0,0,0,0,0,0,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,null;
insert into @Leasinggesellsschaften select 'Boxer PKW ',0,0,0,0,0,0,0,0,0,0,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @Leasinggesellsschaften select 'Boxer NFZ nur L1',0,0,0,0,0,0,0,0,0,0,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,19.5,null;
insert into @Leasinggesellsschaften select 'Boxer NFZ ab L2 + Triebkopf',0,0,0,0,0,0,0,0,0,0,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,21,21,null;

execute dbo.createContractCondition 1, 'Leasinggesellschaften', '2014-05-01 00:00:00.000', '2014-12-31 23:59:59.999', @Leasinggesellsschaften;
 

/* Copy and splitting of previous contract periods */
execute dbo.splitContractPeriods 1, '2014-04-30 23:59:59.999'; 



declare @BKRahmenabkommenBS2 dbo.ContractConditionTableType;

insert into @BKRahmenabkommenBS2 select 'iOn',2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5, 16;
insert into @BKRahmenabkommenBS2 select '107 Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, 24;
insert into @BKRahmenabkommenBS2 select '108 (Basismodell)',0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5, 15;
insert into @BKRahmenabkommenBS2 select '108 Access',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5, 17;
insert into @BKRahmenabkommenBS2 select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5, 18;
insert into @BKRahmenabkommenBS2 select '207 CC Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5, 24;
insert into @BKRahmenabkommenBS2 select '208 Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 23;
insert into @BKRahmenabkommenBS2 select '2008 Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5, 21;
insert into @BKRahmenabkommenBS2 select '308 ALT Serienmodelle (Lim und SW)',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @BKRahmenabkommenBS2 select '308 Lim NEU Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 23;
insert into @BKRahmenabkommenBS2 select '308 SW NEU Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5, 21;
insert into @BKRahmenabkommenBS2 select '308 CC Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @BKRahmenabkommenBS2 select 'RCZ Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @BKRahmenabkommenBS2 select 'RCZ R',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7, 15;
insert into @BKRahmenabkommenBS2 select '3008 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13, 25;
insert into @BKRahmenabkommenBS2 select '3008 Hybrid',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9, 21;
insert into @BKRahmenabkommenBS2 select '4008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10, 21;
insert into @BKRahmenabkommenBS2 select '508 Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 25;
insert into @BKRahmenabkommenBS2 select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8, 22;
insert into @BKRahmenabkommenBS2 select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, 14;
insert into @BKRahmenabkommenBS2 select '5008 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13, 25;
insert into @BKRahmenabkommenBS2 select '807 Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 25;
insert into @BKRahmenabkommenBS2 select 'Bipper Tepee Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @BKRahmenabkommenBS2 select 'Partner Tepee Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5, 32;
insert into @BKRahmenabkommenBS2 select 'Bipper NFZ',3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5, 31;
insert into @BKRahmenabkommenBS2 select 'Partner NFZ (auﬂer Partner Electric)',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5, 32;
insert into @BKRahmenabkommenBS2 select 'Partner Electric',2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,null;
insert into @BKRahmenabkommenBS2 select 'Expert Tepee Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5, 32;
insert into @BKRahmenabkommenBS2 select 'Expert NFZ',4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5, 37;
insert into @BKRahmenabkommenBS2 select 'Boxer PKW ',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19, 37;
insert into @BKRahmenabkommenBS2 select 'Boxer NFZ nur L1',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19, 37;
insert into @BKRahmenabkommenBS2 select 'Boxer NFZ ab L2 + Triebkopf',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,21,21, 39;

execute dbo.createContractCondition 1, 'BK mit Rahmenabkommen (BS)', '2014-07-01 00:00:00.000', '2014-12-31 23:59:59.999', @BKRahmenabkommenBS2; 

declare @Verbande2 dbo.ContractConditionTableType;
insert into @Verbande2 select 'iOn',2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5,10.5, 16;
insert into @Verbande2 select '107 Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, 24;
insert into @Verbande2 select '108 (Basismodell)',0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5, 15;
insert into @Verbande2 select '108 Access',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5,5.5, 17;
insert into @Verbande2 select '108 Active / Allure inkl. TOP!',0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5,6.5, 18;
insert into @Verbande2 select '207 CC Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5, 24;
insert into @Verbande2 select '208 Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 23;
insert into @Verbande2 select '2008 Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5, 21;
insert into @Verbande2 select '308 ALT Serienmodelle (Lim und SW)',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @Verbande2 select '308 Lim NEU Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 23;
insert into @Verbande2 select '308 SW NEU Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5,9.5, 21;
insert into @Verbande2 select '308 CC Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @Verbande2 select 'RCZ Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @Verbande2 select 'RCZ R',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7,7, 15;
insert into @Verbande2 select '3008 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13, 25;
insert into @Verbande2 select '3008 Hybrid',0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9,9, 21;
insert into @Verbande2 select '4008 Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10, 21;
insert into @Verbande2 select '508 Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 25;
insert into @Verbande2 select '508 RXH, 508 Lim Hybrid4',0,0,0,0,0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8,8, 22;
insert into @Verbande2 select '508 RXH Business Line',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0, 14;
insert into @Verbande2 select '5008 Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13,13, 25;
insert into @Verbande2 select '807 Serienmodelle',0,0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 25;
insert into @Verbande2 select 'Bipper Tepee Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5,11.5, 24;
insert into @Verbande2 select 'Partner Tepee Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5, 32;
insert into @Verbande2 select 'Bipper NFZ',3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5,18.5, 31;
insert into @Verbande2 select 'Partner NFZ (auﬂer Partner Electric)',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5, 32;
insert into @Verbande2 select 'Partner Electric',2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5,2.5, null;
insert into @Verbande2 select 'Expert Tepee Serienmodelle',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5,17.5, 32;
insert into @Verbande2 select 'Expert NFZ',4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21.5,22,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5,22.5, 37;
insert into @Verbande2 select 'Boxer PKW ',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19, 37;
insert into @Verbande2 select 'Boxer NFZ nur L1',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19,19,19,19,19,19,19,19,19,19,19,19,19, 37;
insert into @Verbande2 select 'Boxer NFZ ab L2 + Triebkopf',1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,14,14.5,15,15.5,16,16.5,17,17.5,18,18.5,19,19.5,20,20.5,21,21,21,21,21,21,21,21,21,21,21,21, 39;

execute dbo.createContractCondition 1, 'Verband', '2014-07-01 00:00:00.000', '2014-12-31 23:59:59.999', @Verbande2; 


/* Copy and splitting of previous contract periods */
execute dbo.splitContractPeriods 1, '2014-06-30 23:59:59.999'; 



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

rollback
go




DROP PROCEDURE dbo.splitContractPeriods
DROP PROCEDURE dbo.splitContractPeriod
DROP PROCEDURE dbo.generateContractConditionCarModelBonus
DROP PROCEDURE dbo.splitContractCondition
DROP PROCEDURE dbo.createContractCondition
DROP FUNCTION dbo.findCustomerContractConditionCarModelBonus
DROP FUNCTION dbo.findContractTypeId
DROP FUNCTION dbo.findCarModelId
DROP PROCEDURE dbo.generateNextId
DROP TYPE dbo.ContractConditionTableType
go
