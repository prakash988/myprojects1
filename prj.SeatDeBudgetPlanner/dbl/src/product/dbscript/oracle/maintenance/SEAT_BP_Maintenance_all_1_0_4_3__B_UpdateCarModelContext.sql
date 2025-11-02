/**
 * Updates car model contexts
 * (c) 2010 Baader Computer, Roman Kunovsky
 */


declare
  type TEXT_ARRAY is table of varchar2(250);
  type CAR_MODEL_CONTEXT_LIST_TYPE is table of TEXT_ARRAY; 
  
  locCarModelContextList CAR_MODEL_CONTEXT_LIST_TYPE;

  procedure insertCarModelContext(
                aCarModelContextId IN int,
                aCarModelId IN int,
                aYear IN int,
                aPlanningInstrumentType IN nvarchar2,
                aActive IN int) is
  begin
    delete from LCA_CAR_MODEL_CONTEXT where CAR_MODEL_CONTEXT_ID = aCarModelContextId;
    
    insert into LCA_CAR_MODEL_CONTEXT (
        CAR_MODEL_CONTEXT_ID,
        CAR_MODEL_ID,
        YEAR,
        PLANNING_INSTRUMENT_TYPE,
        ACTIVE
      )
      values (
        aCarModelContextId,
        aCarModelId,
        aYear,
        aPlanningInstrumentType,
        aActive
      );
  end;

begin
  locCarModelContextList := CAR_MODEL_CONTEXT_LIST_TYPE(
    /* Active models in 2010, they are active in 2011 */
    TEXT_ARRAY('1302', '13', '2011', null, '1'),
    TEXT_ARRAY('1402', '14', '2011', null, '1'),
    
    /* New models, active in 2011 */
    TEXT_ARRAY('1501', '15', '2011', null, '1'),
    TEXT_ARRAY('1601', '16', '2011', null, '1'),
    
    TEXT_ARRAY('1701', '17', '2011', 'VPR', '1'),
    TEXT_ARRAY('1801', '18', '2011', 'VPR', '1'),
    TEXT_ARRAY('1901', '19', '2011', 'VPR', '1'),
    TEXT_ARRAY('2001', '20', '2011', 'VPR', '1'),
    TEXT_ARRAY('2101', '21', '2011', 'VPR', '1'),
    TEXT_ARRAY('2201', '22', '2011', 'VPR', '1'),
    TEXT_ARRAY('2301', '23', '2011', 'VPR', '1'),
    TEXT_ARRAY('2401', '24', '2011', 'VPR', '1'),
    
    /* Inactive models in 2010, they are inactive in 2011 */
    TEXT_ARRAY('402', '4', '2011', null, '0'),

    /* Inactive models in 2011 */
    TEXT_ARRAY('701', '7', '2011', null, '0'),
    TEXT_ARRAY('101', '1', '2011', 'VPR', '0')
  );

  for i in locCarModelContextList.first..locCarModelContextList.last loop
    insertCarModelContext(
        to_number(locCarModelContextList(i)(1), 9999), 
        to_number(locCarModelContextList(i)(2), 99), 
        to_number(locCarModelContextList(i)(3), 9999),
        locCarModelContextList(i)(4),
        to_number(locCarModelContextList(i)(5), 9));
  end loop;

  commit;
end;

