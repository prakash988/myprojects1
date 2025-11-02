/*
  Insert of the budget analysis test data

  (c) 2022 Baader Computer, Roman Kunovsky
*/

insert into DBU_BASELINE_BUDGET(baseline_budget_id,planning_year_id,car_brand,baseline_budget_name,description,version_number,created_by,created_at,changed_by,changed_at,cc_structure_id,car_model_set_id,document_id)
values(192,19,'C','Final','Final budget 2019 (CUPRA)',1,1,to_date('2019-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),1,to_date('2019-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),10000,18,null);

commit;