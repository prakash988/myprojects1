/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

CREATE OR REPLACE FUNCTION resolveProtocolProfitabilityStudyState(aProfitabilityStudyId Integer,
aProfitabilityStudyState Character(1))
RETURNS Character(1)
 LANGUAGE plpgsql
 STABLE
AS
$$
BEGIN
  if (aProfitabilityStudyId is null) then
    return 'N';
  elsif (aProfitabilityStudyState in ('C', 'P')) then
    if (exists (select 1 from dpr_profitability_study_message where profitability_study_id = aProfitabilityStudyId)) then
      return 'E';
    else   
      return 'P';
    end if;
  elsif (aProfitabilityStudyState = 'V') then
    return 'V';  
  elsif (aProfitabilityStudyState = 'R') then
    return 'N';  
  else 
    return null;  
  end if;
END
$$
;


ALTER TABLE dbo_bonus_exclusion DROP CONSTRAINT bonus_exclusion_condition_type_check;
ALTER TABLE dbo_bonus_exclusion ADD CONSTRAINT bonus_exclusion_condition_type_check CHECK (bonus_exclusion_condition_type in ('T', 'S', 'L', 'C', 'U'));
