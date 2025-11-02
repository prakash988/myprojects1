/*
  Updates the system configuration

  (c) 2022 Baader Computer, Roman Kunovsky
*/
begin
update DSY_SYS_CONFIGURATION 
set IS_FORECAST_V_PLAN_SUPPORTED = 0, IS_POTENTIAL_V_PLAN_SUPPORTED = 0;
commit;
end;
/

