
--where valid_since > '2015-06-30 00:00:00.000' and create_date < '2015-07-07 13:00:00.000'
--order by valid_since

create procedure dbo.resolveSwitchingContractPeriod(@ContractPeriodId bigint, @ContractConditionValidSince datetime2(3), @ContractConditionValidUntil datetime2(3))
as
begin

	declare @ContractTypeId bigint;
	declare @CarModelId bigint;
	declare @ContractCarModelBonusId bigint;
	declare @CarModelName nvarchar(100);
	declare @Discount numeric(4,2);
	declare @NewContractConditionId bigint;
	declare @NewContractConditionCarModelId bigint;

	declare original_contract_period_data cursor for 
	select 
		cm.car_model_id, ct.contract_type_id, ccmb.contract_car_model_bonus_id, cm.car_model_name, ccmb.discount
		from dcu_contract_period cp
		
		join lcu_contract_condition cc
		on cc.contract_condition_id = cp.contract_condition_id

		join lcu_contract_type ct
		on ct.contract_type_id = cc.contract_type_id

		join lcu_contract_condition_car_model cccm
		on cc.contract_condition_id = cccm.contract_condition_id

		join lca_car_model cm
		on cm.car_model_id = cccm.car_model_id
		
		left outer join dcu_contract_car_model_bonus ccmb
		on cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id and ccmb.contract_period_id = cp.contract_period_id

	where cp.contract_period_id = @ContractPeriodId;
	
	open original_contract_period_data;
	
	fetch next from original_contract_period_data
    into @CarModelId, @ContractTypeId, @ContractCarModelBonusId, @CarModelName, @Discount;
    
    select @NewContractConditionId = cc.contract_condition_id
									 from lcu_contract_condition cc
									where cc.contract_type_id = @ContractTypeId and cc.valid_since = @ContractConditionValidSince and cc.valid_until = @ContractConditionValidUntil;
									
	if(@NewContractConditionId is null)
	begin
		print 'A contract condition for contract type ' + cast(@ContractTypeId as nvarchar(100)) + ' hasn''t been found!';	
		close original_contract_period_data;
		deallocate original_contract_period_data;
		return;
	end;
		
	while @@FETCH_STATUS = 0
    begin
    
  -- print 'data: ' + @CarModelName + ' discount: ' + cast(@Discount as nvarchar(100));
     
		select @NewContractConditionCarModelId = cccm.contract_condition_car_model_id 
		from lcu_contract_condition_car_model cccm
		where cccm.contract_condition_id = @NewContractConditionId and cccm.car_model_id = @CarModelId;
		
		if(@NewContractConditionCarModelId is null)
		begin
			 print 'A new contract condition car model for car model id: ' + cast(@CarModelId as nvarchar(100)) + ' and contract condition id:' +  cast(@NewContractConditionId as nvarchar(100));
		end else
		begin
		
			declare @NewDiscount numeric(4,2);
			declare @NewBonus numeric(4,2);
			declare @NewActionBonus numeric(4,2);
			declare @NewActionCode varchar(30);
			
			select @NewDiscount = cccmb.discount_from, @NewBonus = cccmb.bonus, @NewActionBonus = cccmb.action_bonus 
			from lcu_contract_condition_car_model_bonus cccmb
			
				join lcu_contract_condition_car_model cccm 
				on cccmb.contract_condition_car_model_id = cccmb.contract_condition_car_model_id
			
			where cccmb.is_default = 1 and cccmb.contract_condition_car_model_id = @NewContractConditionCarModelId and cccm.car_model_id = @CarModelId;	
			
			--print 'ccmb ' + cast(@ContractCarModelBonusId as nvarchar(100))  + ' ';
			
			update dcu_contract_car_model_bonus
			set contract_condition_car_model_id = @NewContractConditionCarModelId, discount = @NewDiscount, bonus = @NewBonus, action_bonus = @NewActionBonus, action_code = @NewActionCode
			where contract_car_model_bonus_id = @ContractCarModelBonusId;
    
		end;
			     
		fetch next from original_contract_period_data
		into @CarModelId, @ContractTypeId, @ContractCarModelBonusId, @CarModelName, @Discount
    
    end;
	
	update dcu_contract_period
	set contract_condition_id = @NewContractConditionId
	where contract_period_id = @ContractPeriodId;

	close original_contract_period_data;
	deallocate original_contract_period_data;

end

go
begin transaction
/*
	select 
		ct.contract_type_name, cp.contract_period_id, cc.contract_condition_id, cm.car_model_name, ccmb.discount, ccmb.bonus, cccm.action_code
		from dcu_contract_period cp

		join lcu_contract_condition cc
		on cc.contract_condition_id = cp.contract_condition_id

		join lcu_contract_type ct
		on ct.contract_type_id = cc.contract_type_id

		join lcu_contract_condition_car_model cccm
		on cc.contract_condition_id = cccm.contract_condition_id

		join lcu_contract_condition_car_model_bonus lccmb
		on cccm.contract_condition_car_model_id = lccmb.contract_condition_car_model_id and lccmb.is_default = 1

		join lca_car_model cm
		on cm.car_model_id = cccm.car_model_id


		left outer join dcu_contract_car_model_bonus ccmb
		on cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id and ccmb.contract_period_id = cp.contract_period_id

	where cp.contract_period_id = 1512627
	order by cccm.sort_order;
*/
execute dbo.resolveSwitchingContractPeriod 1512627, '2015-07-01 00:00:00.000', '2015-12-31 23:59:59.999'; 

	/*select 
		lccmb.contract_condition_car_model_bonus_id, ct.contract_type_name, cp.contract_period_id, cc.contract_condition_id, cm.car_model_name, ccmb.discount, ccmb.bonus, cccm.action_code
		from dcu_contract_period cp

		join lcu_contract_condition cc
		on cc.contract_condition_id = cp.contract_condition_id

		join lcu_contract_type ct
		on ct.contract_type_id = cc.contract_type_id

		join lcu_contract_condition_car_model cccm
		on cc.contract_condition_id = cccm.contract_condition_id

		join lcu_contract_condition_car_model_bonus lccmb
		on cccm.contract_condition_car_model_id = lccmb.contract_condition_car_model_id and lccmb.is_default = 1

		join lca_car_model cm
		on cm.car_model_id = cccm.car_model_id


		left outer join dcu_contract_car_model_bonus ccmb
		on cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id and ccmb.contract_period_id = cp.contract_period_id

	where cp.contract_period_id = 1512627
	order by cccm.sort_order;

*/

rollback;

drop procedure dbo.resolveSwitchingContractPeriod;

/*
select 
		cm.mandant_id, ct.contract_type_name, cu.customer_name, cp.contract_period_id, cc.contract_condition_id, ct.contract_type_name, cm.car_model_name, lccmb.contract_condition_car_model_id as 'lccm_id', ccmb.contract_car_model_bonus_id, lccmb.discount_from as 'Default discount', ccmb.discount as 'Defined discount'
		from dcu_contract_period cp

		join lcu_contract_condition cc
		on cc.contract_condition_id = cp.contract_condition_id

		join lcu_contract_type ct
		on ct.contract_type_id = cc.contract_type_id

		join lcu_contract_condition_car_model cccm
		on cc.contract_condition_id = cccm.contract_condition_id

		join lcu_contract_condition_car_model_bonus lccmb
		on cccm.contract_condition_car_model_id = lccmb.contract_condition_car_model_id and lccmb.is_default = 1

		join lca_car_model cm
		on cm.car_model_id = cccm.car_model_id


		left outer join dcu_contract_car_model_bonus ccmb
		on cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id and ccmb.contract_period_id = cp.contract_period_id

		join dcu_contract c
		on c.contract_id = cp.contract_id

		join dcu_customer cu
		on cu.customer_id = c.customer_id
		
		join dsy_dealer d
		on d.dealer_id = c.dealer_id

	where cp.contract_period_id = 1512627;
*/
