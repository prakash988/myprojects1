/*
  Inserts Netherlands "market" 

  (c) 2022 Baader Computer, Marketa Jarkovska

*/


begin transaction;

insert into dfa_financial_approval_tooltip (
	financial_approval_tooltip_id,
	financial_approval_field_type,
	tooltip,
	created_by,
	created_at,
	changed_by,
	changed_at
)
values (
	1,
	'FAS',
	'Test financial approval state',
	1,
	'2022-10-06 00:00:00.000',	
	1,
	'2022-10-06 00:00:00.000'
);

insert into dfa_financial_approval_tooltip (
	financial_approval_tooltip_id,
	financial_approval_field_type,
	tooltip,
	created_by,
	created_at,
	changed_by,
	changed_at
)
values (
	2,
	'RU',
	'Test responsible user',
	1,
	'2022-10-06 00:00:00.000',	
	1,
	'2022-10-06 00:00:00.000'
);

insert into dfa_financial_approval_tooltip (
	financial_approval_tooltip_id,
	financial_approval_field_type,
	tooltip,
	created_by,
	created_at,
	changed_by,
	changed_at
)
values (
	3,
	'PSC',
	'Test profitability study code',
	1,
	'2022-10-06 00:00:00.000',	
	1,
	'2022-10-06 00:00:00.000'
);

insert into dfa_financial_approval_tooltip (financial_approval_tooltip_id,
                                            financial_approval_field_type,
                                            tooltip,
                                            created_by,
                                            created_at,
                                            changed_by,
                                            changed_at)
values (4,
        'TCC',
        'Test total car count',
        1,
        '2022-10-06 00:00:00.000',
        1,
        '2022-10-06 00:00:00.000');

commit;