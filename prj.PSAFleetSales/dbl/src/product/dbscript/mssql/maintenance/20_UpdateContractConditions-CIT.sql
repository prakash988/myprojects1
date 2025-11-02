create procedure dbo.updateContractCondition(@ContractTypeName nvarchar(50), @CarModelName nvarchar(50), @ContractConditionValidSince datetime2(3), @OriginalDiscount numeric(4,2), @NewDiscount numeric(4,2), @OverrideDiscountInContractPeriods bit)
as
begin
	declare @RoundedDiscount numeric(4, 2);
	declare @TopDiscountFrom numeric(4, 2);

	-- print @ContractTypeName + ' CM ' + @CarModelName + 'Disc ' + cast(@NewDiscount as nvarchar(max));	
			
	set @RoundedDiscount = round(@NewDiscount, 0);
		
	if(@RoundedDiscount < @NewDiscount)
	begin
		set @RoundedDiscount = @RoundedDiscount + 1.0;
	end;
	
		
	select @TopDiscountFrom = discount_to + 0.01 from lcu_contract_condition_car_model_bonus
	where discount_from = @OriginalDiscount
	and
	 contract_condition_car_model_id in
		(select contract_condition_car_model_id 
		from lcu_contract_condition_car_model
		where contract_condition_id in(
			select contract_condition_id
			from lcu_contract_condition
			where valid_since = @ContractConditionValidSince
				and contract_type_id in (select contract_type_id
							from lcu_contract_type
							where contract_type_name in (@ContractTypeName)))
			and car_model_id = (select car_model_id
								from lca_car_model
								where car_model_name = @CarModelName)
							);
							
	-- updates bottom boundary
	update lcu_contract_condition_car_model_bonus
	set discount_to = @NewDiscount - 0.01
	where discount_to = @OriginalDiscount - 0.01
	and
	 contract_condition_car_model_id in
		(select contract_condition_car_model_id 
		from lcu_contract_condition_car_model
		where contract_condition_id in(
			select contract_condition_id
			from lcu_contract_condition
			where valid_since = @ContractConditionValidSince
				and contract_type_id in (select contract_type_id
							from lcu_contract_type
							where contract_type_name in (@ContractTypeName)))
			and car_model_id = (select car_model_id
								from lca_car_model
								where car_model_name = @CarModelName)
							);
							
	-- updates middle boundary
	update lcu_contract_condition_car_model_bonus
	set discount_from = @NewDiscount, discount_to = @RoundedDiscount - 0.01
	where discount_from = @OriginalDiscount
	and
	 contract_condition_car_model_id in
		(select contract_condition_car_model_id 
		from lcu_contract_condition_car_model
		where contract_condition_id in(
			select contract_condition_id
			from lcu_contract_condition
			where valid_since = @ContractConditionValidSince
				and contract_type_id in (select contract_type_id
							from lcu_contract_type
							where contract_type_name in (@ContractTypeName)))
			and car_model_id = (select car_model_id
								from lca_car_model
								where car_model_name = @CarModelName)
							);		
	
	-- updates top boundary
	update lcu_contract_condition_car_model_bonus
	set discount_from = @RoundedDiscount
	where discount_from = @TopDiscountFrom
	and
	 contract_condition_car_model_id in
		(select contract_condition_car_model_id 
		from lcu_contract_condition_car_model
		where contract_condition_id in(
			select contract_condition_id
			from lcu_contract_condition
			where valid_since = @ContractConditionValidSince
				and contract_type_id in (select contract_type_id
							from lcu_contract_type
							where contract_type_name in (@ContractTypeName)))
			and car_model_id = (select car_model_id
								from lca_car_model
								where car_model_name = @CarModelName)
							);
	
							
	if(@OverrideDiscountInContractPeriods = 1)
	--override discount in contract periods
	begin
		update dcu_contract_car_model_bonus
		set discount = @NewDiscount
		where contract_condition_car_model_id in
		(select contract_condition_car_model_id 
		from lcu_contract_condition_car_model
		where contract_condition_id in(
			select contract_condition_id
			from lcu_contract_condition
			where valid_since = @ContractConditionValidSince
				and contract_type_id in (select contract_type_id
							from lcu_contract_type
							where contract_type_name in (@ContractTypeName)))
			and car_model_id = (select car_model_id
								from lca_car_model
								where car_model_name = @CarModelName)
							);
	end;								
	
	/*
	select * from
	lcu_contract_condition_car_model_bonus
	where contract_condition_car_model_id in
		(select contract_condition_car_model_id 
		from lcu_contract_condition_car_model
		where contract_condition_id in(
			select contract_condition_id
			from lcu_contract_condition
			where valid_since = @ContractConditionValidSince
				and contract_type_id in (select contract_type_id
							from lcu_contract_type
							where contract_type_name in (@ContractTypeName)))
			and car_model_id = (select car_model_id
								from lca_car_model
								where car_model_name = @CarModelName)
							);
	select * from
	dcu_contract_car_model_bonus
	where contract_condition_car_model_id in
		(select contract_condition_car_model_id 
		from lcu_contract_condition_car_model
		where contract_condition_id in(
			select contract_condition_id
			from lcu_contract_condition
			where valid_since = @ContractConditionValidSince
				and contract_type_id in (select contract_type_id
							from lcu_contract_type
							where contract_type_name in (@ContractTypeName)))
			and car_model_id = (select car_model_id
								from lca_car_model
								where car_model_name = @CarModelName)
							);							
	*/								

end
go
begin transaction
	
	execute dbo.updateContractCondition 'Kundengruppe "X"', 'C4 Picasso', '2015-04-01 00:00:00.000', 26.0, 25.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "L"', 'C4 Picasso', '2015-04-01 00:00:00.000', 26.0, 25.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "XL"', 'C4 Picasso', '2015-04-01 00:00:00.000', 30.0, 29.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "TL"', 'C4 Picasso', '2015-04-01 00:00:00.000', 29.0, 28.5, 1;
	
	execute dbo.updateContractCondition 'Kundengruppe "X"', 'C4 (Grand) Picasso', '2015-04-01 00:00:00.000', 26.0, 25.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "L"', 'C4 (Grand) Picasso', '2015-04-01 00:00:00.000', 26.0, 25.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "XL"', 'C4 (Grand) Picasso', '2015-04-01 00:00:00.000', 30.0, 29.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "TL"', 'C4 (Grand) Picasso', '2015-04-01 00:00:00.000', 29.0, 28.5, 1;
	
	execute dbo.updateContractCondition 'Kundengruppe "X"', 'C4 Aircross', '2015-04-01 00:00:00.000', 25.0, 24.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "L"', 'C4 Aircross', '2015-04-01 00:00:00.000', 25.0, 24.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "XL"', 'C4 Aircross', '2015-04-01 00:00:00.000', 28.0, 27.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "TL"', 'C4 Aircross', '2015-04-01 00:00:00.000', 27.0, 26.5, 1;
	
	execute dbo.updateContractCondition 'Kundengruppe "X"', 'C5/C5 Cross Tourer', '2015-04-01 00:00:00.000', 30.0, 29.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "L"', 'C5/C5 Cross Tourer', '2015-04-01 00:00:00.000', 30.0, 29.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "XL"', 'C5/C5 Cross Tourer', '2015-04-01 00:00:00.000', 34.0, 33.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "TL"', 'C5/C5 Cross Tourer', '2015-04-01 00:00:00.000', 33.0, 32.5, 1;
	
	execute dbo.updateContractCondition 'Kundengruppe "X"', 'DS4', '2015-04-01 00:00:00.000', 16.0, 16.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "L"', 'DS4', '2015-04-01 00:00:00.000', 16.0, 16.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "XL"', 'DS4', '2015-04-01 00:00:00.000', 21.0, 20.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "TL"', 'DS4', '2015-04-01 00:00:00.000', 24.0, 23.5, 1;
	
	execute dbo.updateContractCondition 'Kundengruppe "X"', 'DS5', '2015-04-01 00:00:00.000', 16.0, 16.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "L"', 'DS5', '2015-04-01 00:00:00.000', 16.0, 16.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "XL"', 'DS5', '2015-04-01 00:00:00.000', 21.0, 20.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "TL"', 'DS5', '2015-04-01 00:00:00.000', 24.0, 23.5, 1;
	
	execute dbo.updateContractCondition 'Kundengruppe "X"', 'DS5 Hybrid', '2015-04-01 00:00:00.000', 16.0, 16.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "L"', 'DS5 Hybrid', '2015-04-01 00:00:00.000', 16.0, 16.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "XL"', 'DS5 Hybrid', '2015-04-01 00:00:00.000', 21.0, 20.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "TL"', 'DS5 Hybrid', '2015-04-01 00:00:00.000', 24.0, 23.5, 1;
	
	execute dbo.updateContractCondition 'Kundengruppe "X"', 'BERLINGO NFZ', '2015-04-01 00:00:00.000', 32.0, 32.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "L"', 'BERLINGO NFZ', '2015-04-01 00:00:00.000', 32.0, 32.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "XL"', 'BERLINGO NFZ', '2015-04-01 00:00:00.000', 36.0, 35.5, 1;
	execute dbo.updateContractCondition 'Kundengruppe "TL"', 'BERLINGO NFZ', '2015-04-01 00:00:00.000', 35.0, 34.5, 1;
	
					
rollback;

DROP PROCEDURE dbo.updateContractCondition;

