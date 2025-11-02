/*
  Generates test DWH orders status data

  (c) 2011 Baader Computer, Roman Kunovsky
*/

declare

  locNewOrderStatusId int;

  cursor dwhOrderStatusCursor is
    select *
    from TPL_DWH_ORDER_STATUS
    where YEAR = 2011 and MONTH = 8;
    
    
    
    
begin
  for orderStatusRec in dwhOrderStatusCursor loop
    select S_TPL_DWH_ORDER_STATUS.nextval into locNewOrderStatusId from dual;
    
    insert into TPL_DWH_ORDER_STATUS (
      DWH_ORDER_STATUS_ID,
      MONTH,
      YEAR,
      CAR_MODEL_CODE,
      CAR_MODEL_NAME,
      CUSTOMER_CATEGORY_CODE,
      ORDER_STATUS,
      SCHEDULED_WEEK_YEAR,
      IS_ASSIGNED_TO_DEALER,
      IS_SOLD,
      SERIAL_MODEL_PORTION,
      SPECIAL_MODEL_PORTION,
      VALUE
    )
    values (
      locNewOrderStatusId,
      2,
      2010,
      orderStatusRec.CAR_MODEL_CODE,
      orderStatusRec.CAR_MODEL_NAME,
      orderStatusRec.CUSTOMER_CATEGORY_CODE,
      orderStatusRec.ORDER_STATUS,
      orderStatusRec.SCHEDULED_WEEK_YEAR,
      1,
      1,
      orderStatusRec.SERIAL_MODEL_PORTION,
      orderStatusRec.SPECIAL_MODEL_PORTION,
      orderStatusRec.VALUE
    );

    select S_TPL_DWH_ORDER_STATUS.nextval into locNewOrderStatusId from dual;
    
    insert into TPL_DWH_ORDER_STATUS (
      DWH_ORDER_STATUS_ID,
      MONTH,
      YEAR,
      CAR_MODEL_CODE,
      CAR_MODEL_NAME,
      CUSTOMER_CATEGORY_CODE,
      ORDER_STATUS,
      SCHEDULED_WEEK_YEAR,
      IS_ASSIGNED_TO_DEALER,
      IS_SOLD,
      SERIAL_MODEL_PORTION,
      SPECIAL_MODEL_PORTION,
      VALUE
    )
    values (
      locNewOrderStatusId,
      4,
      2010,
      orderStatusRec.CAR_MODEL_CODE,
      orderStatusRec.CAR_MODEL_NAME,
      orderStatusRec.CUSTOMER_CATEGORY_CODE,
      orderStatusRec.ORDER_STATUS,
      orderStatusRec.SCHEDULED_WEEK_YEAR,
      1,
      1,
      orderStatusRec.SERIAL_MODEL_PORTION,
      orderStatusRec.SPECIAL_MODEL_PORTION,
      orderStatusRec.VALUE
    );

    select S_TPL_DWH_ORDER_STATUS.nextval into locNewOrderStatusId from dual;

    insert into TPL_DWH_ORDER_STATUS (
      DWH_ORDER_STATUS_ID,
      MONTH,
      YEAR,
      CAR_MODEL_CODE,
      CAR_MODEL_NAME,
      CUSTOMER_CATEGORY_CODE,
      ORDER_STATUS,
      SCHEDULED_WEEK_YEAR,
      IS_ASSIGNED_TO_DEALER,
      IS_SOLD,
      SERIAL_MODEL_PORTION,
      SPECIAL_MODEL_PORTION,
      VALUE
    )
    values (
      locNewOrderStatusId,
      5,
      2010,
      orderStatusRec.CAR_MODEL_CODE,
      orderStatusRec.CAR_MODEL_NAME,
      orderStatusRec.CUSTOMER_CATEGORY_CODE,
      orderStatusRec.ORDER_STATUS,
      orderStatusRec.SCHEDULED_WEEK_YEAR,
      1,
      1,
      orderStatusRec.SERIAL_MODEL_PORTION,
      orderStatusRec.SPECIAL_MODEL_PORTION,
      orderStatusRec.VALUE
    );

    select S_TPL_DWH_ORDER_STATUS.nextval into locNewOrderStatusId from dual;

    insert into TPL_DWH_ORDER_STATUS (
      DWH_ORDER_STATUS_ID,
      MONTH,
      YEAR,
      CAR_MODEL_CODE,
      CAR_MODEL_NAME,
      CUSTOMER_CATEGORY_CODE,
      ORDER_STATUS,
      SCHEDULED_WEEK_YEAR,
      IS_ASSIGNED_TO_DEALER,
      IS_SOLD,
      SERIAL_MODEL_PORTION,
      SPECIAL_MODEL_PORTION,
      VALUE
    )
    values (
      locNewOrderStatusId,
      6,
      2010,
      orderStatusRec.CAR_MODEL_CODE,
      orderStatusRec.CAR_MODEL_NAME,
      orderStatusRec.CUSTOMER_CATEGORY_CODE,
      orderStatusRec.ORDER_STATUS,
      orderStatusRec.SCHEDULED_WEEK_YEAR,
      1,
      1,
      orderStatusRec.SERIAL_MODEL_PORTION,
      orderStatusRec.SPECIAL_MODEL_PORTION,
      orderStatusRec.VALUE
    );
  
    select S_TPL_DWH_ORDER_STATUS.nextval into locNewOrderStatusId from dual;

    insert into TPL_DWH_ORDER_STATUS (
      DWH_ORDER_STATUS_ID,
      MONTH,
      YEAR,
      CAR_MODEL_CODE,
      CAR_MODEL_NAME,
      CUSTOMER_CATEGORY_CODE,
      ORDER_STATUS,
      SCHEDULED_WEEK_YEAR,
      IS_ASSIGNED_TO_DEALER,
      IS_SOLD,
      SERIAL_MODEL_PORTION,
      SPECIAL_MODEL_PORTION,
      VALUE
    )
    values (
      locNewOrderStatusId,
      7,
      2010,
      orderStatusRec.CAR_MODEL_CODE,
      orderStatusRec.CAR_MODEL_NAME,
      orderStatusRec.CUSTOMER_CATEGORY_CODE,
      orderStatusRec.ORDER_STATUS,
      orderStatusRec.SCHEDULED_WEEK_YEAR,
      1,
      1,
      orderStatusRec.SERIAL_MODEL_PORTION,
      orderStatusRec.SPECIAL_MODEL_PORTION,
      orderStatusRec.VALUE
    );
  
    select S_TPL_DWH_ORDER_STATUS.nextval into locNewOrderStatusId from dual;

    insert into TPL_DWH_ORDER_STATUS (
      DWH_ORDER_STATUS_ID,
      MONTH,
      YEAR,
      CAR_MODEL_CODE,
      CAR_MODEL_NAME,
      CUSTOMER_CATEGORY_CODE,
      ORDER_STATUS,
      SCHEDULED_WEEK_YEAR,
      IS_ASSIGNED_TO_DEALER,
      IS_SOLD,
      SERIAL_MODEL_PORTION,
      SPECIAL_MODEL_PORTION,
      VALUE
    )
    values (
      locNewOrderStatusId,
      9,
      2010,
      orderStatusRec.CAR_MODEL_CODE,
      orderStatusRec.CAR_MODEL_NAME,
      orderStatusRec.CUSTOMER_CATEGORY_CODE,
      orderStatusRec.ORDER_STATUS,
      orderStatusRec.SCHEDULED_WEEK_YEAR,
      1,
      1,
      orderStatusRec.SERIAL_MODEL_PORTION,
      orderStatusRec.SPECIAL_MODEL_PORTION,
      orderStatusRec.VALUE
    );
  
    select S_TPL_DWH_ORDER_STATUS.nextval into locNewOrderStatusId from dual;

    insert into TPL_DWH_ORDER_STATUS (
      DWH_ORDER_STATUS_ID,
      MONTH,
      YEAR,
      CAR_MODEL_CODE,
      CAR_MODEL_NAME,
      CUSTOMER_CATEGORY_CODE,
      ORDER_STATUS,
      SCHEDULED_WEEK_YEAR,
      IS_ASSIGNED_TO_DEALER,
      IS_SOLD,
      SERIAL_MODEL_PORTION,
      SPECIAL_MODEL_PORTION,
      VALUE
    )
    values (
      locNewOrderStatusId,
      10,
      2010,
      orderStatusRec.CAR_MODEL_CODE,
      orderStatusRec.CAR_MODEL_NAME,
      orderStatusRec.CUSTOMER_CATEGORY_CODE,
      orderStatusRec.ORDER_STATUS,
      orderStatusRec.SCHEDULED_WEEK_YEAR,
      1,
      1,
      orderStatusRec.SERIAL_MODEL_PORTION,
      orderStatusRec.SPECIAL_MODEL_PORTION,
      orderStatusRec.VALUE
    );
  
    select S_TPL_DWH_ORDER_STATUS.nextval into locNewOrderStatusId from dual;

    insert into TPL_DWH_ORDER_STATUS (
      DWH_ORDER_STATUS_ID,
      MONTH,
      YEAR,
      CAR_MODEL_CODE,
      CAR_MODEL_NAME,
      CUSTOMER_CATEGORY_CODE,
      ORDER_STATUS,
      SCHEDULED_WEEK_YEAR,
      IS_ASSIGNED_TO_DEALER,
      IS_SOLD,
      SERIAL_MODEL_PORTION,
      SPECIAL_MODEL_PORTION,
      VALUE
    )
    values (
      locNewOrderStatusId,
      11,
      2010,
      orderStatusRec.CAR_MODEL_CODE,
      orderStatusRec.CAR_MODEL_NAME,
      orderStatusRec.CUSTOMER_CATEGORY_CODE,
      orderStatusRec.ORDER_STATUS,
      orderStatusRec.SCHEDULED_WEEK_YEAR,
      1,
      1,
      orderStatusRec.SERIAL_MODEL_PORTION,
      orderStatusRec.SPECIAL_MODEL_PORTION,
      orderStatusRec.VALUE
    );
  
    select S_TPL_DWH_ORDER_STATUS.nextval into locNewOrderStatusId from dual;

    insert into TPL_DWH_ORDER_STATUS (
      DWH_ORDER_STATUS_ID,
      MONTH,
      YEAR,
      CAR_MODEL_CODE,
      CAR_MODEL_NAME,
      CUSTOMER_CATEGORY_CODE,
      ORDER_STATUS,
      SCHEDULED_WEEK_YEAR,
      IS_ASSIGNED_TO_DEALER,
      IS_SOLD,
      SERIAL_MODEL_PORTION,
      SPECIAL_MODEL_PORTION,
      VALUE
    )
    values (
      locNewOrderStatusId,
      12,
      2010,
      orderStatusRec.CAR_MODEL_CODE,
      orderStatusRec.CAR_MODEL_NAME,
      orderStatusRec.CUSTOMER_CATEGORY_CODE,
      orderStatusRec.ORDER_STATUS,
      orderStatusRec.SCHEDULED_WEEK_YEAR,
      1,
      1,
      orderStatusRec.SERIAL_MODEL_PORTION,
      orderStatusRec.SPECIAL_MODEL_PORTION,
      orderStatusRec.VALUE
    );
  
  end loop;
end;
/

select count(*) from TPL_DWH_ORDER_STATUS;

commit;
/

