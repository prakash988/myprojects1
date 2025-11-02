/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE ONLY dpr_profitability_study_message_parameter DROP CONSTRAINT check_dpr_profitability_study_message_parameter_1;

ALTER TABLE dpr_profitability_study_message_parameter ADD CONSTRAINT check_dpr_profitability_study_message_parameter_1 CHECK ((string_value is not null and integer_value is null and date_value is null) or
(string_value is null and integer_value is not null and date_value is null) or
(string_value is null and integer_value is null and date_value is not null))
;
