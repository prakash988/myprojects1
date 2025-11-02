/*
  (c) 2019 Baader Computer, Simon Kohout
*/

/*
    Prolonging the periods so that they will be usable as ongoing in tests
 */

    UPDATE DSC_SALES_COMPETITION
    SET SALE_REGISTRATION_END_DATE = to_date('2038-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SALESMAN_REG_END_DATE      = to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SELLING_END_DATE           = to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SALE_REPORTING_START_DATE  = null,
        SALE_REPORTING_END_DATE    = null
    WHERE COMPETITION_ID = 52;

    UPDATE DSC_COMPETITION
    SET DISPLAY_END_DATE    = to_date('2038-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        EVALUATION_END_DATE = to_date('2038-08-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
    WHERE COMPETITION_ID = 52;

    UPDATE DSC_SALE_EVALUATION_PERIOD
    SET SALE_REGISTRATION_END_DATE = to_date('2038-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SELLING_END_DATE           = to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SALE_REPORTING_START_DATE  = null,
        SALE_REPORTING_END_DATE    = null

    WHERE SALE_EVALUATION_PERIOD_ID = 5200101;

    UPDATE DSC_SALE_EVALUATION_PERIOD
    SET SALE_REGISTRATION_END_DATE = to_date('2038-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SELLING_END_DATE           = to_date('2038-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        SALE_REPORTING_START_DATE  = null,
        SALE_REPORTING_END_DATE    = null
    WHERE SALE_EVALUATION_PERIOD_ID = 5200201;


    commit;