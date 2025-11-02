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

  select @Value = sequence_value + 1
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
  where contract_condition_car_model_id = @CustomerContractConditionCarModelId and dependent_value_from <= @Discount and dependent_value_to >= @Discount; 
  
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
        dependent_value_from,
        dependent_value_to,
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
  declare @oldCarCountRequired bit;
  declare @oldDefaultBonusShown bit;
  declare @newContractConditionId bigint;

  select @oldContractTypeId = contract_type_id, @oldValidUntil = cc.valid_until, 
         @oldCarCountRequired = cc.is_car_count_required,
         @oldDefaultBonusShown = cc.is_default_bonus_shown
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
    valid_until,
    is_car_count_required,
    is_default_bonus_shown
  )
  values (
    @newContractConditionId,
    @oldContractTypeId,
    dateadd(ms, 1, @SourceValidUntil),
    @oldValidUntil,
    @oldCarCountRequired,
    @oldDefaultBonusShown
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
    declare @carModelName nvarchar(50);
    
    declare cccmb_cursor cursor for 
      select cccmb.dependent_value_from, cccmb.dependent_value_to, cccmb.bonus, cccmb.is_default, cm.car_model_name
      from lcu_contract_condition_car_model_bonus cccmb
           join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = cccmb.contract_condition_car_model_id) 
           join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
      where cccmb.contract_condition_car_model_id = @contractConditionCarModelId
      order by cccmb.dependent_value_from;
    
    open cccmb_cursor;

    fetch next from cccmb_cursor 
    into @discountFrom, @discountTo, @bonus, @isDefault, @carModelName;
    
    while @@FETCH_STATUS = 0
    begin
      
      declare @newContractConditionCarModelBonusId bigint;
  
      execute dbo.generateNextId 'lcu_contract_condition_car_model_bonus', @newContractConditionCarModelBonusId output;	
    
      if (@carModelName = 'iOn') begin
        set @bonus = 0;
      end; 
      
    
      insert into lcu_contract_condition_car_model_bonus (
        contract_condition_car_model_bonus_id,
        contract_condition_car_model_id,
        dependent_value_from,
        dependent_value_to,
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
      into @discountFrom, @discountTo, @bonus, @isDefault, @carModelName;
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
    dependent_value_from,
    dependent_value_to,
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
    dependent_value_from,
    dependent_value_to,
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
    dependent_value_from,
    dependent_value_to,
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

CREATE PROCEDURE dbo.generateMissingCarModels(@aContractPeriodId bigint)
AS
BEGIN

  declare @contractConditionId bigint;
  declare @contractId bigint;
   
  select @contractConditionId = contract_condition_id, @contractId = contract_id
  from dcu_contract_period
  where contract_period_id = @aContractPeriodId;

  declare cccm_cursor cursor for 
	select cccm.contract_condition_car_model_id, cccmb.dependent_value_from, cccmb.bonus 
	from lcu_contract_condition_car_model cccm 
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and cccmb.is_default = 1) 
	where cccm.contract_condition_id = @contractConditionId and cccm.contract_period_id is null and
		  not exists (select 1 from dcu_contract_car_model_bonus ccmb
									join dcu_contract_period cp on (ccmb.contract_period_id = cp.contract_period_id) 
							   where cp.contract_period_id = @aContractPeriodId and cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id);

  declare @contractConditionCarModelId bigint;
  declare @discount numeric(4,2);
  declare @bonus numeric(4,2);
  declare @advertisingSubsidy numeric(10,2);  
    
  select @advertisingSubsidy = co.global_advertising_subsidy
  from dcu_contract co
       join dcu_contract_period cp on (co.contract_id = cp.contract_id)	    
  where cp.contract_period_id = @aContractPeriodId;
    
    
  open cccm_cursor;

  fetch next from cccm_cursor 
  into @contractConditionCarModelId, @discount, @bonus;

  while @@FETCH_STATUS = 0
  begin
  
	declare @newContractCarModelBonusId bigint;
	  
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
	  @aContractPeriodId,
	  @contractConditionCarModelId,
	  null,
	  @discount,
	  @bonus,
	  @advertisingSubsidy,
	  null,
	  null
	);

	
    declare @contractAdvertisingSubsidyId bigint;
  
	declare ccmbas_cursor cursor for 
		select cas.contract_advertising_subsidy_id, cas.advertising_subsidy
		from dcu_contract_advertising_subsidy cas
		where cas.contract_id = @contractId;

	open ccmbas_cursor;

	fetch next from ccmbas_cursor 
	into @contractAdvertisingSubsidyId, @advertisingSubsidy;

  	while @@FETCH_STATUS = 0
	begin  
  
		declare @newContractCarModelBonusAdvertisingSubsidyId bigint;
  
		execute dbo.generateNextId 'dcu_contract_car_model_bonus_advertising_subsidy', @newContractCarModelBonusAdvertisingSubsidyId output;	
		
		insert into dcu_contract_car_model_bonus_advertising_subsidy (
		  contract_car_model_bonus_advertising_subsidy_id,
		  contract_car_model_bonus_id,
		  contract_advertising_subsidy_id,
		  advertising_subsidy
		)
		values (
		  @newContractCarModelBonusAdvertisingSubsidyId,
		  @newContractCarModelBonusId,
		  @contractAdvertisingSubsidyId,
		  @advertisingSubsidy
		);

		fetch next from ccmbas_cursor 
		into @contractAdvertisingSubsidyId, @advertisingSubsidy;
	end;	

    close ccmbas_cursor;
    deallocate ccmbas_cursor;	
	

	fetch next from cccm_cursor 
	into @contractConditionCarModelId, @discount, @bonus;
  
  end 
  close cccm_cursor;
  deallocate cccm_cursor;

  return;
END
go

CREATE PROCEDURE dbo.splitContractPeriod(@SourceContractPeriodId bigint, @SourceValidUntil datetime2(3), @NewContractConditionId bigint, @GenerateDefaultsForNewCarModels bit, @OverrideDiscount bit)
AS
BEGIN
  declare @oldValidUntil datetime2(3);
  declare @oldContractId bigint;
  declare @newContractPeriodId bigint;
  declare @newContractTypeName nvarchar(100);
  
  select @newContractTypeName = ct.contract_type_name
  from lcu_contract_condition cc
       join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
  where cc.contract_condition_id = @NewContractConditionId;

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
  declare @oldContractCarModelBonusId bigint;
  declare @carModelId bigint;
  declare @carModelName nvarchar(200);
  declare @carModelActive bit;
  declare @carModelActionCode varchar(30);
  declare @carModelSortOrder int;
  declare @carModelContractPeriodId bigint;
  declare @carCount int;
  declare @discount numeric(4,2);
  declare @bonus numeric(4,2);
  declare @advertisingSubsidy numeric(10,2);
  declare @carModelComment nvarchar(max);
  declare @bonusComment nvarchar(max);
  declare @carModelContractActionCode varchar(30);
  declare @defaultDiscount numeric(4,2);
  declare @defaultBonus numeric(4,2);
  declare @preselectedOldBonus numeric(4,2);
  declare @defaultOldDiscount numeric(4,2);
  declare @defaultOldBonus numeric(4,2);
  declare @conditionChanged bit;
  declare @newBonus numeric(4,2);
  
  declare ccmb_cursor cursor for 
    select newcccm.contract_condition_car_model_id, ccmb.contract_car_model_bonus_id, cm.car_model_id, cm.car_model_name, cccm.active, cccm.action_code, ccmb.action_code, cccm.sort_order, cccm.contract_period_id, ccmb.car_count, ccmb.discount, ccmb.bonus, ccmb.advertising_subsidy,
     ccmb.car_model_comment, ccmb.bonus_comment, newcccmbd.dependent_value_from, newcccmbd.bonus,
           case 
           when (cccmb.dependent_value_from = newcccmb.dependent_value_from) and (cccmb.bonus = newcccmb.bonus) 
           then 0 
           else 1 
           end as condition_changed, oldcmb.bonus, oldcccmbd.dependent_value_from, oldcccmbd.bonus, newcccmb.bonus
    from dcu_contract_car_model_bonus ccmb
    
         join lcu_contract_condition_car_model cccm 
         on (ccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id)
         
         join lca_car_model cm 
         on (cm.car_model_id = cccm.car_model_id)
         
         left outer join lcu_contract_condition_car_model_bonus cccmb 
         on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id 
         and ccmb.discount between cccmb.dependent_value_from and cccmb.dependent_value_to) 
         
         left outer join lcu_contract_condition_car_model_bonus oldcmb
         on(cccm.contract_condition_car_model_id = oldcmb.contract_condition_car_model_id 
         and ccmb.discount between oldcmb.dependent_value_from and oldcmb.dependent_value_to)
         
         left outer join lcu_contract_condition_car_model newcccm 
         on (newcccm.car_model_id = cccm.car_model_id and newcccm.contract_condition_id = @NewContractConditionId and ((cccm.contract_period_id is null and newcccm.contract_period_id is null) or (cccm.contract_period_id is not null and newcccm.contract_period_id = @newContractPeriodId)))
         
         left outer join lcu_contract_condition_car_model_bonus newcccmbd 
         on (newcccmbd.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and newcccmbd.is_default = 1) 
         
         left outer join lcu_contract_condition_car_model_bonus oldcccmbd 
         on (oldcccmbd.contract_condition_car_model_id = cccm.contract_condition_car_model_id and oldcccmbd.is_default = 1)
         
         left outer join lcu_contract_condition_car_model_bonus newcccmb 
         on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id 
		 and ccmb.discount between newcccmb.dependent_value_from and newcccmb.dependent_value_to) 
		          
    where ccmb.contract_period_id = @SourceContractPeriodId;
    
  open ccmb_cursor;

  fetch next from ccmb_cursor 
  into @newContractConditionCarModelId, @oldContractCarModelBonusId, @carModelId, @carModelName, @carModelActive, @carModelActionCode, @carModelContractActionCode, @carModelSortOrder, @carModelContractPeriodId, @carCount, @discount, @bonus, @advertisingSubsidy, @carModelComment, @bonusComment, @defaultDiscount, @defaultBonus, @conditionChanged, @preselectedOldBonus, @defaultOldDiscount, @defaultOldBonus, @newBonus;

  while @@FETCH_STATUS = 0
  begin

     if (@newContractConditionCarModelId is null) and (@carModelContractPeriodId is not null) begin
  
		execute dbo.generateNextId 'lcu_contract_condition_car_model', @newContractConditionCarModelId output;	
	    
		insert into lcu_contract_condition_car_model (
		  contract_condition_car_model_id,
		  contract_condition_id,
		  contract_period_id,
		  car_model_id,
		  active,
		  action_code,
		  sort_order
		)
		values (
		  @newContractConditionCarModelId,
		  @NewContractConditionId,
		  @newContractPeriodId,
		  @carModelId,
		  @carModelActive,
		  @carModelActionCode,
		  @carModelSortOrder + 1000
		);     
     end;

  
     if (@newContractConditionCarModelId is not null) begin
  
		declare @newContractCarModelBonusId bigint;
	  
		execute dbo.generateNextId 'dcu_contract_car_model_bonus', @newContractCarModelBonusId output;	
		
		/*
		if (@carModelContractPeriodId is null) begin
		
			if (@newContractTypeName in ('Verband TYP1', 'Verband TYP2', 'BK mit Rahmenabkommen TYP1', 'BK mit Rahmenabkommen TYP2') and @carModelName = 'Boxer Kombi') begin
			  if (@discount is not null) begin
				set @bonus = @newBonus;
			  end;		  
			end;

			if (@newContractTypeName in ('Verband TYP3', 'BK mit Rahmenabkommen TYP3') and @carModelName = 'Boxer Kombi') begin
			  if (@discount is not null) begin
				if (@preselectedOldBonus <> @bonus) begin
				  set @bonus = @bonus - 1.8;
				end else
				begin 
				  set @bonus = @newBonus;
				end;  
			  end;		  

			end;
		end;	
		*/

		set @conditionChanged = 0;
/*		if ((@carModelName = 'iOn') and (@discount is not null)) begin
		  set @discount = 0;
		  set @bonus = 0;
		  set @conditionChanged = 1;
		end;
	    
	    if (@conditionChanged = 1) begin
	      SET @carModelComment = null;
	      SET @bonusComment = null;
	    end;
*/	    
	   -- print 'Car model bonus 1' + cast(@newContractCarModelBonusId as nvarchar(100)) + ' New contract period ' + cast(@newContractPeriodId as nvarchar(100));
	    
		insert into dcu_contract_car_model_bonus (
		  contract_car_model_bonus_id,
		  contract_period_id,
		  contract_condition_car_model_id,
		  car_count,
		  discount,
		  bonus,
		  advertising_subsidy,
		  car_model_comment,
		  bonus_comment,
		  action_code
		)
		values (
		  @newContractCarModelBonusId,
		  @newContractPeriodId,
		  @newContractConditionCarModelId,
		  @carCount,
		  @discount,
		  @bonus,
		  @advertisingSubsidy,
		  @carModelComment,
		  @bonusComment,
		  @carModelContractActionCode
		);

		declare @contractAdvertisingSubsidyId bigint;
  
		declare ccmbas_cursor cursor for 
			select ccmbas.contract_advertising_subsidy_id, ccmbas.advertising_subsidy
			from dcu_contract_car_model_bonus_advertising_subsidy ccmbas
			where ccmbas.contract_car_model_bonus_id = @oldContractCarModelBonusId;

		open ccmbas_cursor;

		fetch next from ccmbas_cursor 
		into @contractAdvertisingSubsidyId, @advertisingSubsidy;

  	    while @@FETCH_STATUS = 0
		begin  
  
			declare @newContractCarModelBonusAdvertisingSubsidyId bigint;
	  
   			execute dbo.generateNextId 'dcu_contract_car_model_bonus_advertising_subsidy', @newContractCarModelBonusAdvertisingSubsidyId output;	
   			
   			insert into dcu_contract_car_model_bonus_advertising_subsidy (
   			  contract_car_model_bonus_advertising_subsidy_id,
   			  contract_car_model_bonus_id,
   			  contract_advertising_subsidy_id,
   			  advertising_subsidy
   			)
   			values (
   			  @newContractCarModelBonusAdvertisingSubsidyId,
   			  @newContractCarModelBonusId,
   			  @contractAdvertisingSubsidyId,
   			  @advertisingSubsidy
   			);

    		fetch next from ccmbas_cursor 
			into @contractAdvertisingSubsidyId, @advertisingSubsidy;
		end;	

        close ccmbas_cursor;
        deallocate ccmbas_cursor;

  
    end;
  
    fetch next from ccmb_cursor 
    into @newContractConditionCarModelId, @oldContractCarModelBonusId, @carModelId, @carModelName, @carModelActive, @carModelActionCode, @carModelContractActionCode, @carModelSortOrder, @carModelContractPeriodId, @carCount, @discount, @bonus, @advertisingSubsidy, @carModelComment, @bonusComment, @defaultDiscount, @defaultBonus, @conditionChanged, @preselectedOldBonus, @defaultOldDiscount, @defaultOldBonus, @newBonus;
  
  end 
  close ccmb_cursor;
  deallocate ccmb_cursor;


 /* Copy contract special bonus */	
 
 
	declare @contractConditionSpecialBonusId bigint;
	declare @contractConditionSpecialBonusIsAvailable bit;

	declare csb_cursor cursor for 
		select newccsb.contract_condition_special_bonus_id, csb.is_available
		from dcu_contract_special_bonus csb
			 join lcu_contract_condition_special_bonus ccsb on (csb.contract_condition_special_bonus_id = ccsb.contract_condition_special_bonus_id) 
			 join lcu_contract_condition_special_bonus newccsb on (newccsb.action_code = ccsb.action_code and newccsb.contract_condition_id = @NewContractConditionId) 
		where csb.contract_period_id = @SourceContractPeriodId;

	open csb_cursor;

	fetch next from csb_cursor 
	into @contractConditionSpecialBonusId, @contractConditionSpecialBonusIsAvailable;

	while @@FETCH_STATUS = 0
	begin  

		declare @newContractSpecialBonusId bigint;

		execute dbo.generateNextId 'dcu_contract_special_bonus', @newContractSpecialBonusId output;	
		
		insert into dcu_contract_special_bonus (
		  contract_special_bonus_id,
		  contract_period_id,
		  contract_condition_special_bonus_id,
		  is_available
		)
		values (
		  @newContractSpecialBonusId,
		  @newContractPeriodId,
		  @contractConditionSpecialBonusId,
		  @contractConditionSpecialBonusIsAvailable
		);

		fetch next from csb_cursor 
		into @contractConditionSpecialBonusId, @contractConditionSpecialBonusIsAvailable;
	end;	

	close csb_cursor;
	deallocate csb_cursor;


 /* Add defaults for missing car models */	

  declare @globalAdvertisingSubsidy numeric(10,2);
 
  select @globalAdvertisingSubsidy = co.global_advertising_subsidy
  from dcu_contract co
       join dcu_contract_period cp on (co.contract_id = cp.contract_id)	    
  where cp.contract_period_id = @newContractPeriodId;
 
  
  if (@GenerateDefaultsForNewCarModels = 1) or (@globalAdvertisingSubsidy is not null) begin
      execute dbo.generateMissingCarModels @newContractPeriodId;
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
		   left outer join lcu_contract_condition ncc on (ncc.contract_type_id = ct.contract_type_id and @SourceValidUntil between ncc.valid_since and ncc.valid_until) 
		   join dcu_contract_car_model_bonus ccmb on (ccmb.contract_period_id = cp.contract_period_id)
	  where ctg.mandant_id = @MandantId and cp.valid_since <= @SourceValidUntil and cp.valid_until > @SourceValidUntil and /*cp.contract_id = 1524567 and*/ ccmb.contract_car_model_bonus_id in (
	  2728760,
2728759,
2728762,
2728761,
2730587,
2730588,
2730592,
2730590,
2730591,
2730593,
2730589,
2730594,
2771762,
2730595,
2730597,
2771763,
2730596,
2730598,
2731649,
2731650,
2731648,
2731930,
2732591,
2732590,
2732592,
2732593,
2730763,
2731059,
2728561,
2728563,
2728562,
2731097,
2732262,
2732099,
2732098,
2732267,
2732269,
2732268,
2732266,
2732272,
2730626,
2730622,
2730625,
2730617,
2730620,
2730627,
2730619,
2730629,
2730618,
2730628,
2730623,
2730624,
2730621,
2730631,
2730630,
2730632,
2766899,
2731087,
2731091,
2731086,
2731088,
2731089,
2731092,
2731093,
2732606,
2732607,
2732608,
2728853,
2771527,
2773497,
2773498,
2730840,
2730851,
2730849,
2730847,
2730848,
2730850,
2728986,
2728985,
2728984,
2728987,
2728989,
2728988,
2728990,
2729567,
2729571,
2729568,
2729569,
2729570,
2729572,
2732469,
2758332,
2733262,
2731387,
2733257,
2730397,
2771769,
2774423,
2732809,
2730015,
2732351,
2732360,
2770199,
2732359,
2732364,
2732362,
2732363,
2732361,
2730679,
2730678,
2730683,
2730680,
2730682,
2730583,
2730582,
2732012,
2732011,
2732013,
2729314,
2729319,
2729316,
2729317,
2729324,
2729299,
2730460,
2731133,
2733373,
2730638,
2730636,
2730634,
2730635,
2730637,
2732757,
2758331,
2732755,
2732756,
2733152,
2730759,
2732097,
2733372,
2731205,
2731204,
2731203,
2733394,
2731597,
2731594,
2731595,
2731596,
2731598,
2730743,
2730742,
2731574,
2733269,
2730573,
2728743,
2733403,
2733404,
2729622,
2729623,
2729564,
2731291,
2731293,
2733067,
2729586,
2729587,
2729583,
2729584,
2729585,
2770198,
2729588,
2729836,
2731112,
2731113,
2731111,
2731110,
2732330,
2733150,
2733151,
2731625,
2733188,
2733189,
2729251,
2729249,
2729250,
2729248,
2733348,
2733347,
2733349,
2733354,
2731697,
2731698,
2733406,
2733405,
2733407,
2733325,
2733326,
2733080,
2733082,
2733081,
2730814,
2730813,
2730985,
2731778,
2731777,
2731779,
2729060,
2729057,
2729058,
2729059,
2729056,
2729064,
2729061,
2729063,
2729062,
2732990,
2730218,
2730219,
2730217,
2730223,
2730222,
2730221,
2730220,
2728580,
2729907,
2731270,
2731432,
2731434,
2731433,
2732113,
2732623,
2730713,
2730718,
2730717,
2733154,
2733153,
2728958,
2732689,
2729835,
2729834,
2732332,
2732325,
2732327,
2732326,
2732322,
2732321,
2758382,
2732323,
2732324,
2732331,
2732329,
2732328,
2732181,
2730633,
2731504,
2731506,
2731505,
2730138,
2765327,
2765331,
2730139,
2765332,
2729733,
2729731,
2729732,
2729735,
2729736,
2729737,
2729728,
2729727,
2729734,
2729729,
2729738,
2729739,
2729740,
2729730,
2729745,
2729741,
2729743,
2729742,
2729744,
2731626,
2731627,
2758330,
2731624,
2731507,
2731509,
2731508,
2732091,
2732090,
2732089,
2732092,
2732093,
2768850,
2729607,
2733280,
2733279,
2728852
	  )
	  group by cp.contract_period_id, ncc.contract_condition_id, ct.contract_type_name;
	    
	open cp_cursor;

	fetch next from cp_cursor 
	into @contractPeriodId, @newContractConditionId, @contractTypeName;
	    
	while @@FETCH_STATUS = 0
	begin
	  if (@newContractConditionId is not null) 
	   begin
		execute dbo.splitContractPeriod @contractPeriodId, @SourceValidUntil, @newContractConditionId, 1, 0; 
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


declare @newValidUntil datetime2(3)
set @newValidUntil = '2021-03-22 23:59:59.999'


/* Copy and splitting of previous contract conditions */

/*
declare @contractConditionId bigint;

declare cc_cursor cursor for 
  select cc.contract_condition_id
  from lcu_contract_condition cc
       join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
       join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
  where ctg.mandant_id = 1 and cc.valid_since < @newvalidUntil and cc.valid_until > @newvalidUntil and
        not exists (select 1 from lcu_contract_condition cc2 where cc2.contract_type_id = cc.contract_type_id and cc.valid_since > @newvalidUntil)
    
open cc_cursor;

fetch next from cc_cursor 
into @contractConditionId;
    
while @@FETCH_STATUS = 0
begin
  print @contractConditionId;

  execute dbo.splitContractCondition @contractConditionId, @newValidUntil
  
  print 'test';
 
  fetch next from cc_cursor 
  into @contractConditionId;
end;

close cc_cursor;
deallocate cc_cursor;

*/



/* Copy and splitting of previous contract periods */
execute dbo.splitContractPeriods 1, @newValidUntil; 



/*
select count(*)
from dcu_contract_period cp
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_period_id = cp.contract_period_id) 
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
where cp.contract_condition_id <> cccm.contract_condition_id;
*/
/*
select cc.contract_condition_id, cc.valid_since, cc.valid_until, ct.contract_type_code, ct.contract_type_name, cm.car_model_name, cccm.sort_order, cccmb.dependent_value_from, cccmb.dependent_value_to, cccmb.bonus, cccmb.is_default
from lcu_contract_condition cc
     join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
     join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_id = cc.contract_condition_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
     left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id)
where ctg.mandant_id = 1 and cc.valid_since >= '2014-05-01'    
order by ct.contract_type_code, cccm.sort_order, cccmb.dependent_value_from
*/

/*
select co.contract_id, cp.contract_period_id, ct.contract_type_name, co.valid_since, cp.valid_since, cm.car_model_name, ccmb.discount, ccmb.bonus, ccmb.bonus_comment 
from dcu_contract_car_model_bonus ccmb
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
     join lcu_contract_type ct on (ch.contract_type_id = ct.contract_type_id)
     join dcu_customer c on (c.customer_id = co.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
where cp.valid_since >= '2017-01-27' and d.mandant_id = 2 and 
      ct.contract_type_name in ('Kundengruppe "A"',
		     'Kundengruppe "A+1"', 'Kundengruppe "A+2"', 'Kundengruppe "A+3"', 'Kundengruppe "A+4"', 'Kundengruppe "G"', 'Kundengruppe "G+1"',
			 'Kundengruppe "G+2"', 'Kundengruppe "G+3"', 'Kundengruppe "G+4"')
order by cp.contract_period_id, cccm.sort_order;



declare cp_cursor cursor for 
	select cp.contract_period_id, cc.contract_condition_id as old_contract_condition_id, newcc.contract_condition_id as new_contract_condition_id
	from dcu_contract_period cp
		 join dcu_contract co on (co.contract_id = cp.contract_id)
		 join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
		 join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
		 left outer join lcu_contract_condition newcc on (newcc.contract_type_id = ch.contract_type_id and (cp.valid_since between newcc.valid_since and newcc.valid_until))
		 join dcu_customer c on (c.customer_id = co.customer_id) 
	where (cc.contract_type_id <> ch.contract_type_id) or not (cp.valid_since between cc.valid_since and cc.valid_until) and co.valid_since >= '2014-01-01' and
	      not exists (select 1 from dca_car_bonus_application cba
	                                join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
	                           where ccmb.contract_period_id = cp.contract_period_id )


declare @contractPeriodId bigint;
declare @oldContractConditionId bigint;
declare @newContractConditionId bigint;


open cp_cursor;

fetch next from cp_cursor 
into @contractPeriodId, @oldContractConditionId, @newContractConditionId;
    
while @@FETCH_STATUS = 0
begin
  if (@newContractConditionId is not null) begin

	select 'update' as status, ccmb.contract_period_id, cp.valid_since, cp.valid_until,cp.contract_condition_id, @newContractConditionId, cccm.car_model_id, cccm.contract_condition_car_model_id, newcccm.contract_condition_car_model_id, ccmb.bonus, cccmb.bonus as old_default_bonus, case when ccmb.bonus = cccmb.bonus then newcccmb.bonus else ccmb.bonus end as new_bonus
	from dcu_contract_car_model_bonus ccmb
	     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.dependent_value_from and cccmb.dependent_value_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.dependent_value_from and newcccmb.dependent_value_to)
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is not null;

	update ccmb
	set 
	  ccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id,
	  ccmb.bonus = case when ccmb.bonus = cccmb.bonus then newcccmb.bonus else ccmb.bonus end
	from dcu_contract_car_model_bonus ccmb
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.dependent_value_from and cccmb.dependent_value_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.dependent_value_from and newcccmb.dependent_value_to)
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is not null;

	select 'deleted' as status, ccmb.contract_period_id, ct.contract_type_name, cm.car_model_name, cccm.contract_condition_car_model_id, newcccm.contract_condition_car_model_id, ccmb.bonus
	from dcu_contract_car_model_bonus ccmb
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 join lcu_contract_condition cc on (cccm.contract_condition_id = cc.contract_condition_id)
		 join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
		 join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.dependent_value_from and cccmb.dependent_value_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.dependent_value_from and newcccmb.dependent_value_to)
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is null;
	
	delete from ccmb
	from dcu_contract_car_model_bonus ccmb
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.dependent_value_from and cccmb.dependent_value_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.dependent_value_from and newcccmb.dependent_value_to)
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is null;

	update dcu_contract_period
	set contract_condition_id = @newContractConditionId
	where contract_period_id = @contractPeriodId;

  end else
    print 'Skipped contract period: ' + cast(@contractPeriodId as nvarchar(100));	
 
  fetch next from cp_cursor 
  into @contractPeriodId, @oldContractConditionId, @newContractConditionId;
end;

close cp_cursor;
deallocate cp_cursor;

*/



select 'invalid contract condition in contract period' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date, cp.valid_since, cp.valid_until, cc.valid_since, cc.valid_until
from dcu_contract_period cp
     join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where (cc.contract_type_id <> ch.contract_type_id) or not (cp.valid_since between cc.valid_since and cc.valid_until) and co.valid_since >= '2014-01-01'


select 'invalid car models in contract period' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date, cp.valid_since, cp.valid_until, cc.valid_since, cc.valid_until
from dcu_contract_period cp
     join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where exists (select 1 from dcu_contract_car_model_bonus ccmb 
                            join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)  
              where ccmb.contract_period_id = cp.contract_period_id and cccm.contract_condition_id <> cc.contract_condition_id)


select 'invalid other car models in contract period' as error, c.business_customer_number, co.contract_id, co.valid_since, co.valid_until, ch.contract_history_id, ch.contract_state, co.create_date, co.change_date, cp.valid_since, cp.valid_until, cc.valid_since, cc.valid_until
from dcu_contract_period cp
     join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
     join dcu_customer c on (c.customer_id = co.customer_id) 
where exists (select 1 from dcu_contract_car_model_bonus ccmb 
                            join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)  
              where ccmb.contract_period_id = cp.contract_period_id and cccm.contract_period_id is not null and cccm.contract_period_id <> cp.contract_period_id)

select *
from dcu_contract_car_model_bonus ccmb
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id) 
where cccm.contract_period_id is not null and cccm.contract_period_id <> ccmb.contract_period_id;  

rollback
--commit
go




DROP PROCEDURE dbo.splitContractPeriods
DROP PROCEDURE dbo.splitContractPeriod
DROP PROCEDURE dbo.generateContractConditionCarModelBonus
DROP PROCEDURE generateMissingCarModels
DROP PROCEDURE dbo.splitContractCondition
DROP PROCEDURE dbo.createContractCondition
DROP FUNCTION dbo.findCustomerContractConditionCarModelBonus
DROP FUNCTION dbo.findContractTypeId
DROP FUNCTION dbo.findCarModelId
DROP PROCEDURE dbo.generateNextId
DROP TYPE dbo.ContractConditionTableType
go
