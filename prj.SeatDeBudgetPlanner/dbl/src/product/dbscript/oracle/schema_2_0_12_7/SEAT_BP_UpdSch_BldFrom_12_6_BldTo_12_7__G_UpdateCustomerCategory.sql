/*
  Update of the customer category structure XII.

  (c) 2021 Baader Computer, Simon Kohout
*/
update lcu_cc_structure_item
set customer_category_name='VFW - HDL Eigengeschäft'
where cc_structure_item_id = 13003;

--rollback;
commit;

