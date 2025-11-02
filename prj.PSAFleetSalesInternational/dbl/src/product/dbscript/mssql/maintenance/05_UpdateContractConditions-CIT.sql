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
	  null,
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
	    
	    /* je pot¯eba kopÌrovat takÈ car_model_comment and bonus_comment - jeötÏ ovÏ¯it s Helenou */
	    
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

update lca_car_model
set car_model_name = 'JUMPY Multispace auﬂer JUMPY Westfalia'
where mandant_id = 2 and car_model_name = 'JUMPY Multispace';


declare @newValidUntil datetime2(3)
set @newValidUntil = '2014-06-30 23:59:59.999'


/* Copy and splitting of previous contract conditions */

declare @contractConditionId bigint;

declare cc_cursor cursor for 
  select cc.contract_condition_id
  from lcu_contract_condition cc
       join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
       join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
  where ctg.mandant_id = 2 and cc.valid_since = '2014-06-01' and ct.contract_type_name <> 'Kundengruppe "M"'
    
open cc_cursor;

fetch next from cc_cursor 
into @contractConditionId;
    
while @@FETCH_STATUS = 0
begin
  print @contractConditionId;

  execute dbo.splitContractCondition @contractConditionId, @newValidUntil
 
  fetch next from cc_cursor 
  into @contractConditionId;
end;

close cc_cursor;
deallocate cc_cursor;



/* Create new car model "JUMPY Westfalia" */

declare @newCarModelId bigint;
declare @newContractConditionCarModelId bigint;

execute dbo.generateNextId 'lca_car_model', @newCarModelId output; 

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_name
)
values (
  @newCarModelId,
  2,
  'JUMPY Westfalia'
);

select @contractConditionId = cc.contract_condition_id 
from lcu_contract_condition cc 
	join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
	join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
where ctg.mandant_id = 2 and ct.contract_type_name = 'Small fleet' and cc.valid_since >= '2014-07-01';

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
  @contractConditionId,
  @newCarModelId,
  1,
  null,
  157
);

execute dbo.generateContractConditionCarModelBonus @newContractConditionCarModelId, 16.00, 5.00; 



select @contractConditionId = cc.contract_condition_id 
from lcu_contract_condition cc 
	join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
	join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
where ctg.mandant_id = 2 and ct.contract_type_name = 'Kundengruppe "M"' and cc.valid_since >= '2014-07-01';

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
  @contractConditionId,
  @newCarModelId,
  1,
  'FKR0202014',
  157
);

execute dbo.generateContractConditionCarModelBonus @newContractConditionCarModelId, 19.00, 7.00; 


select @contractConditionId = cc.contract_condition_id 
from lcu_contract_condition cc 
	join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
	join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
where ctg.mandant_id = 2 and ct.contract_type_name = 'Kundengruppe "L"' and cc.valid_since >= '2014-07-01';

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
  @contractConditionId,
  @newCarModelId,
  1,
  'FKR0802014',
  157
);

execute dbo.generateContractConditionCarModelBonus @newContractConditionCarModelId, 23.00, 8.00; 


select @contractConditionId = cc.contract_condition_id 
from lcu_contract_condition cc 
	join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
	join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
where ctg.mandant_id = 2 and ct.contract_type_name = 'Kundengruppe "XL"' and cc.valid_since >= '2014-07-01';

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
  @contractConditionId,
  @newCarModelId,
  1,
  'FKR0902014',
  157
);

execute dbo.generateContractConditionCarModelBonus @newContractConditionCarModelId, 26.00, 9.00; 


select @contractConditionId = cc.contract_condition_id 
from lcu_contract_condition cc 
	join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
	join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
where ctg.mandant_id = 2 and ct.contract_type_name = 'Kundengruppe "TL"' and cc.valid_since >= '2014-06-01';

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
  @contractConditionId,
  @newCarModelId,
  1,
  'FKR0902014',
  157
);

execute dbo.generateContractConditionCarModelBonus @newContractConditionCarModelId, 22.00, 9.00; 


/* Copy and splitting of previous contract periods */

declare @contractPeriodId bigint;
declare @newContractConditionId bigint;
declare @contractTypeName nvarchar(100);

declare cp_cursor cursor for 
  select cp.contract_period_id, ncc.contract_condition_id, ct.contract_type_name
  from dcu_contract_period cp
       join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id) 
       join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
       join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
       left outer join lcu_contract_condition ncc on (ncc.contract_type_id = ct.contract_type_id and ncc.valid_since > @newValidUntil) 
  where ctg.mandant_id = 2 and cp.valid_since <= @newValidUntil and cp.valid_until > @newValidUntil;     
    
open cp_cursor;

fetch next from cp_cursor 
into @contractPeriodId, @newContractConditionId, @contractTypeName;
    
while @@FETCH_STATUS = 0
begin
  if (@newContractConditionId is not null) begin

	execute dbo.splitContractPeriod @contractPeriodId, @newValidUntil, @newContractConditionId, 1, 1; 
  end else
    print 'Skipped contract period: ' + @contractTypeName;	
 
  fetch next from cp_cursor 
  into @contractPeriodId, @newContractConditionId, @contractTypeName;
end;

close cp_cursor;
deallocate cp_cursor;




declare cp2_cursor cursor for 
  select cp.contract_period_id
  from dcu_contract_period cp
       join lcu_contract_condition cc on (cc.contract_condition_id = cp.contract_condition_id) 
       join lcu_contract_type ct on (cc.contract_type_id = ct.contract_type_id)
       join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
       left outer join lcu_contract_condition ncc on (ncc.contract_type_id = ct.contract_type_id and ncc.valid_since > @newValidUntil) 
  where ctg.mandant_id = 2 and cp.valid_since = '2014-07-01';     
    
open cp2_cursor;

fetch next from cp2_cursor 
into @contractPeriodId;
    
while @@FETCH_STATUS = 0
begin
  execute dbo.generateMissingCarModels @contractPeriodId; 
 
  fetch next from cp2_cursor 
  into @contractPeriodId;
end;

close cp2_cursor;
deallocate cp2_cursor;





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
where ctg.mandant_id = 2 and cc.valid_since >= '2014-07-01'    
order by ct.contract_type_code, cccm.sort_order, cccmb.discount_from
*/

select cp.contract_period_id, co.valid_since, cp.valid_since, cm.car_model_name, ccmb.discount, ccmb.bonus 
from dcu_contract_car_model_bonus ccmb
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     join dcu_customer c on (c.customer_id = co.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
where cp.valid_since >= '2014-07-01' and d.mandant_id = 2
order by cp.contract_period_id, cccm.sort_order    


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
