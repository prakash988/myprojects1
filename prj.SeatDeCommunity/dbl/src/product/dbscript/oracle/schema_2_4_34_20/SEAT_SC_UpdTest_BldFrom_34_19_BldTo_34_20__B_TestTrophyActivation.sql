/*
  (c) 2019 Baader Computer, Simon Kohout
*/

/*
    Prolonging the periods so that they will be usable as ongoing in tests
 */

    update dsc_trophy_se_group
    set sale_registration_end_date=to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
      trophy_evaluation_end_date=to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
    where sale_evaluation_group_id in (52001,52002);

    commit;