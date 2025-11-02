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

CREATE PROCEDURE dbo.generateMissingCarModels(@aContractPeriodId bigint)
AS
BEGIN

  declare @contractConditionId bigint;
   
  select @contractConditionId = contract_condition_id
  from dcu_contract_period
  where contract_period_id = @aContractPeriodId;

  declare cccm_cursor cursor for 
	select cccm.contract_condition_car_model_id, cccmb.discount_from, cccmb.bonus 
	from lcu_contract_condition_car_model cccm 
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and cccmb.is_default = 1) 
	where cccm.contract_condition_id = @contractConditionId and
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
  declare @carModelComment nvarchar(max);
  declare @bonusComment nvarchar(max);
  declare @defaultDiscount numeric(4,2);
  declare @defaultBonus numeric(4,2);
  declare @conditionChanged bit;
  
  declare ccmb_cursor cursor for 
    select newcccm.contract_condition_car_model_id, ccmb.car_count, ccmb.discount, ccmb.bonus, ccmb.advertising_subsidy, ccmb.car_model_comment, ccmb.bonus_comment, newcccmbd.discount_from, newcccmbd.bonus,
           case when (cccmb.discount_from = newcccmb.discount_from) and (cccmb.bonus = newcccmb.bonus) then 0 else 1 end as condition_changed
    from dcu_contract_car_model_bonus ccmb
         join lcu_contract_condition_car_model cccm on (ccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id)
         left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.discount_from and cccmb.discount_to) 
         
         left outer join lcu_contract_condition_car_model newcccm on (newcccm.car_model_id = cccm.car_model_id and newcccm.contract_condition_id = @NewContractConditionId)
         left outer join lcu_contract_condition_car_model_bonus newcccmbd on (newcccmbd.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and newcccmbd.is_default = 1) 
         left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.discount_from and newcccmb.discount_to) 
         
    where ccmb.contract_period_id = @SourceContractPeriodId;
    
  open ccmb_cursor;

  fetch next from ccmb_cursor 
  into @newContractConditionCarModelId, @carCount, @discount, @bonus, @advertisingSubsidy, @carModelComment, @bonusComment, @defaultDiscount, @defaultBonus, @conditionChanged;

  while @@FETCH_STATUS = 0
  begin
  
    if (@newContractConditionCarModelId is not null) begin
  
		declare @newContractCarModelBonusId bigint;
	  
		execute dbo.generateNextId 'dcu_contract_car_model_bonus', @newContractCarModelBonusId output;	
	    
	    if (@OverrideDiscount = 1) begin
	      if ((@discount = @defaultDiscount) and (@bonus = @defaultBonus)) begin
	        SET @conditionChanged = 0;
	      end else
	      begin
	        SET @conditionChanged = 1;
	      end;
	    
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
	    
	    if (@conditionChanged = 1) begin
	      SET @carModelComment = null;
	      SET @bonusComment = null;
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
		  @carModelComment,
		  @bonusComment
		);
  
    end;
  
    fetch next from ccmb_cursor 
    into @newContractConditionCarModelId, @carCount, @discount, @bonus, @advertisingSubsidy, @carModelComment, @bonusComment, @defaultDiscount, @defaultBonus, @conditionChanged;
  
  end 
  close ccmb_cursor;
  deallocate ccmb_cursor;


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

declare @SonderpramieASS dbo.ContractConditionTableType;

insert into @SonderpramieASS select '208 Benzin Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, null;
insert into @SonderpramieASS select '208 Diesel Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, null;
insert into @SonderpramieASS select '2008 Benzin Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10, null;
insert into @SonderpramieASS select '2008 Diesel Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10, null;
insert into @SonderpramieASS select '308 Lim Diesel Serienmodelle',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, null;
insert into @SonderpramieASS select '308 SW ALLURE 120 BlueHDi',0.5,1.0,1.5,2.0,2.5,3.0,3.5,4.0,4.5,5.0,5.5,6.0,6.5,7.0,7.5,8.0,8.5,9.0,9.5,10.0,10.5,11.0,11.5,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0,12.0, null;
insert into @SonderpramieASS select '308 SW NEU Business Line',0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, null;
insert into @SonderpramieASS select '308 CC Diesel Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, null;
insert into @SonderpramieASS select 'RCZ Benzin Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, null;
insert into @SonderpramieASS select 'RCZ Diesel Serienmodelle',0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, null;
insert into @SonderpramieASS select '3008 Business Line',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5, null;
insert into @SonderpramieASS select '508 Lim ALT Diesel Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, null;
insert into @SonderpramieASS select '508 SW ALT Diesel Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, null;
insert into @SonderpramieASS select '508 Lim Facelift Diesel Serienmodelle ',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, null;
insert into @SonderpramieASS select '508 SW Facelift Diesel Serienmodelle',0,0,0.5,1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12,12, null;
insert into @SonderpramieASS select '5008 Business Line',1,1.5,2,2.5,3,3.5,4,4.5,5,5.5,6,6.5,7,7.5,8,8.5,9,9.5,10,10.5,11,11.5,12,12.5,13,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5,13.5, null;


execute dbo.createContractCondition 1, 'Sonderprämie ASS', '2014-11-01 00:00:00.000', '2014-12-31 23:59:59.999', @SonderpramieASS; 



/* Copy and splitting of previous contract periods */
execute dbo.splitContractPeriods 1, '2014-10-31 23:59:59.999'; 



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


select cp.contract_period_id, ct.contract_type_name, co.valid_since, cp.valid_since, cm.car_model_name, ccmb.discount, ccmb.bonus, ccmb.bonus_comment 
from dcu_contract_car_model_bonus ccmb
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
     join lcu_contract_type ct on (ch.contract_type_id = ct.contract_type_id)
     join dcu_customer c on (c.customer_id = co.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
where cp.valid_since >= '2014-11-01' and d.mandant_id = 1 and ct.contract_type_name = 'Sonderprämie ASS'
order by cp.contract_period_id, cccm.sort_order;






declare cp_cursor cursor for 
	select cp.contract_period_id, cc.contract_condition_id as old_contract_condition_id, newcc.contract_condition_id as new_contract_condition_id
	from dcu_contract_period cp
		 join dcu_contract co on (co.contract_id = cp.contract_id)
		 join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id) 
		 join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id)
		 left outer join lcu_contract_condition newcc on (newcc.contract_type_id = ch.contract_type_id and (cp.valid_since between newcc.valid_since and newcc.valid_until))
		 join dcu_customer c on (c.customer_id = co.customer_id) 
	where (cc.contract_type_id <> ch.contract_type_id) or not (cp.valid_since between cc.valid_since and cc.valid_until) and co.valid_since >= '2014-01-01'



declare @contractPeriodId bigint;
declare @oldContractConditionId bigint;
declare @newContractConditionId bigint;


open cp_cursor;

fetch next from cp_cursor 
into @contractPeriodId, @oldContractConditionId, @newContractConditionId;
    
while @@FETCH_STATUS = 0
begin
  if (@newContractConditionId is not null) begin

	select 'update' as status, ccmb.contract_period_id, cccm.car_model_id, cccm.contract_condition_car_model_id, newcccm.contract_condition_car_model_id, ccmb.bonus, cccmb.bonus as old_default_bonus, case when ccmb.bonus = cccmb.bonus then newcccmb.bonus else ccmb.bonus end as new_bonus
	from dcu_contract_car_model_bonus ccmb
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.discount_from and cccmb.discount_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.discount_from and newcccmb.discount_to)
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is not null;

	update ccmb
	set 
	  ccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id,
	  ccmb.bonus = case when ccmb.bonus = cccmb.bonus then newcccmb.bonus else ccmb.bonus end
	from dcu_contract_car_model_bonus ccmb
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.discount_from and cccmb.discount_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.discount_from and newcccmb.discount_to)
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is not null;

	select 'deleted' as status, ccmb.contract_period_id, ct.contract_type_name, cm.car_model_name, cccm.contract_condition_car_model_id, newcccm.contract_condition_car_model_id, ccmb.bonus
	from dcu_contract_car_model_bonus ccmb
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 join lcu_contract_condition cc on (cccm.contract_condition_id = cc.contract_condition_id)
		 join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
		 join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.discount_from and cccmb.discount_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.discount_from and newcccmb.discount_to)
	where ccmb.contract_period_id = @contractPeriodId and newcccm.contract_condition_car_model_id is null;
	
	delete from ccmb
	from dcu_contract_car_model_bonus ccmb
		 join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus cccmb on (cccmb.contract_condition_car_model_id = cccm.contract_condition_car_model_id and ccmb.discount between cccmb.discount_from and cccmb.discount_to)
		 
		 left outer join lcu_contract_condition_car_model newcccm on (newcccm.contract_condition_id = @newContractConditionId and cccm.car_model_id = newcccm.car_model_id)
		 left outer join lcu_contract_condition_car_model_bonus newcccmb on (newcccmb.contract_condition_car_model_id = newcccm.contract_condition_car_model_id and ccmb.discount between newcccmb.discount_from and newcccmb.discount_to)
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





--commit
rollback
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
