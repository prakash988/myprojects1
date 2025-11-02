declare 

locForecastStockSheetId int;
locStockBudgetPlanningSheetId int;
locVolumeBasisId int;
locForecastVersionId int;
locVersionId int;

begin

locForecastStockSheetId := 5906;
locForecastVersionId := 33401;
locStockBudgetPlanningSheetId := 5909; 
locVersionId := 33101;
locVolumeBasisId := 33601;

  update DPL_PLANNING_SHEET set STATE = 'I' where PLANNING_SHEET_ID = locForecastStockSheetId;

  delete from DPL_PS_SB_MARKET_VALUE where PLANNING_SHEET_ID = locStockBudgetPlanningSheetId;
  delete from DPL_PS_SB_VALUE where PLANNING_SHEET_ID = locStockBudgetPlanningSheetId;
  delete from DPL_SB_PLANNING_SHEET where PLANNING_SHEET_ID = locStockBudgetPlanningSheetId;
  delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = locStockBudgetPlanningSheetId;

  insert into DPL_PLANNING_SHEET(PLANNING_SHEET_ID, PI_VERSION_ID, STATE, DATA_SOURCE_TYPE, CC_STRUCTURE_ID) 
    values (locStockBudgetPlanningSheetId, locVersionId, 'D', 'AK', 3000);
  
  insert into DPL_SB_PLANNING_SHEET (PLANNING_SHEET_ID, VOLUME_BASIS_VERSION_ID, FORECAST_SB_PLANNING_SHEET_ID, SEASONAL_CURVE_ID, STOCK_BALANCING_NAME, STOCK_BALANCING_MODE)
    values(locStockBudgetPlanningSheetId, locVolumeBasisId, locForecastStockSheetId, 3, 'Budget Stock Balancing Production Mode', 'P');  
    
  locStockBudgetPlanningSheetId := 5910; 
    
  delete from DPL_PS_SB_MARKET_VALUE where PLANNING_SHEET_ID = locStockBudgetPlanningSheetId;
  delete from DPL_PS_SB_VALUE where PLANNING_SHEET_ID = locStockBudgetPlanningSheetId;
  delete from DPL_SB_PLANNING_SHEET where PLANNING_SHEET_ID = locStockBudgetPlanningSheetId;
  delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = locStockBudgetPlanningSheetId;

  insert into DPL_PLANNING_SHEET(PLANNING_SHEET_ID, PI_VERSION_ID, STATE, DATA_SOURCE_TYPE, CC_STRUCTURE_ID) 
    values (locStockBudgetPlanningSheetId, locVersionId, 'D', 'WS', 3000);
  
  insert into DPL_SB_PLANNING_SHEET (PLANNING_SHEET_ID, VOLUME_BASIS_VERSION_ID, FORECAST_SB_PLANNING_SHEET_ID, SEASONAL_CURVE_ID, STOCK_BALANCING_NAME, STOCK_BALANCING_MODE)
    values(locStockBudgetPlanningSheetId, locVolumeBasisId, locForecastStockSheetId, 3, 'Budget Stock Balancing Stock Index Mode', 'I');  
    
   commit;
   --rollback;
end;
/