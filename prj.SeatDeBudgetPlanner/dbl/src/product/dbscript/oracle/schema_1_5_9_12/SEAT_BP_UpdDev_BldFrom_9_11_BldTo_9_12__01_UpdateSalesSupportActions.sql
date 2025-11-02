/*
	Updates sales support actions

	(c) 2012 Baader Computer, Roman Kunovsky
*/

update DPL_PS_SS_ACTION
set INCENTIVE_TYPE = (case when mod(PS_SS_ACTION_ID, 2) = 0 then 'S' else 'T' end);

commit;