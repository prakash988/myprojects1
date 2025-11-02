/*
  Generates AV data source data, copied from already AE imported data.

  (c) 2011 Baader Computer, Eric Massague
*/

declare

  cursor AE_FIGURES_CURSOR is 
    select MONTH, YEAR, CAR_MODEL_CODE, CAR_MODEL_NAME, CUSTOMER_CATEGORY_CODE,  SERIAL_MODEL_PORTION, SPECIAL_MODEL_PORTION, VALUE 
        from TPL_DWH_VOLUME_FIGURE where DATA_SOURCE_TYPE = 'AE';
  
  locCursor AE_FIGURES_CURSOR%rowtype;

begin

  for locCursor in AE_FIGURES_CURSOR
    loop
      insert into TPL_DWH_VOLUME_FIGURE(DWH_VOLUME_FIGURE_ID, MONTH, YEAR, CAR_MODEL_CODE, CAR_MODEL_NAME, CUSTOMER_CATEGORY_CODE,
        SERIAL_MODEL_PORTION,SPECIAL_MODEL_PORTION, VALUE, DATA_SOURCE_TYPE) values
          ((select max(DWH_VOLUME_FIGURE_ID)+1 from TPL_DWH_VOLUME_FIGURE), locCursor.MONTH, locCursor.YEAR, locCursor.CAR_MODEL_CODE,
            locCursor.CAR_MODEL_NAME, locCursor.CUSTOMER_CATEGORY_CODE, locCursor.SERIAL_MODEL_PORTION, locCursor.SPECIAL_MODEL_PORTION,
              locCursor.VALUE, 'VA');
    end loop;
  
  commit;
  -- rollback;

end;
/

