declare 

locForecastStockSheetId int;
locPrStockSheetId int;

locForecastVersionId int;
locPrVersionId int;

begin

locForecastStockSheetId := 5906;
locForecastVersionId := 320002;

  -- Creating basis stock balancing forecast
  delete from DPL_PS_SB_MARKET_VALUE where PLANNING_SHEET_ID = locForecastStockSheetId;
  delete from DPL_PS_SB_VALUE where PLANNING_SHEET_ID = locForecastStockSheetId;
  delete from DPL_SB_PLANNING_SHEET where PLANNING_SHEET_ID = locForecastStockSheetId;
  delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = locForecastStockSheetId;
  
  insert into DPL_PLANNING_SHEET(PLANNING_SHEET_ID, PI_VERSION_ID, STATE, DATA_SOURCE_TYPE, CC_STRUCTURE_ID) 
    values (locForecastStockSheetId, locForecastVersionId, 'D', 'AK', 3000);
  
  insert into DPL_SB_PLANNING_SHEET (PLANNING_SHEET_ID, VOLUME_BASIS_VERSION_ID, FORECAST_SB_PLANNING_SHEET_ID, STOCK_BALANCING_NAME, STOCK_BALANCING_MODE)
    values(locForecastStockSheetId, 33401, null, 'Stock Balancing based on Budget', 'P');
    
  locPrStockSheetId := 5907;
  locPrVersionId := 33601;

  -- Creating PR stock balancing sheet
  delete from DPL_PS_SB_MARKET_VALUE where PLANNING_SHEET_ID = locPrStockSheetId;
  delete from DPL_PS_SB_VALUE where PLANNING_SHEET_ID = locPrStockSheetId;
  delete from DPL_SB_PLANNING_SHEET where PLANNING_SHEET_ID = locPrStockSheetId;
  delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = locPrStockSheetId;
    
  insert into DPL_PLANNING_SHEET(PLANNING_SHEET_ID, PI_VERSION_ID, STATE, DATA_SOURCE_TYPE, CC_STRUCTURE_ID) 
    values (locPrStockSheetId, locPrVersionId, 'D', 'AK', 3000);
    
  insert into DPL_SB_PLANNING_SHEET (PLANNING_SHEET_ID, FORECAST_SB_PLANNING_SHEET_ID, SEASONAL_CURVE_ID, STOCK_BALANCING_NAME, STOCK_BALANCING_MODE)
    Values(locPrStockSheetId, locForecastStockSheetId, 1, 'PR Stock Balancing I', 'P');  
  
  locPrStockSheetId := 5908; 
  
  delete from DPL_PS_SB_MARKET_VALUE where PLANNING_SHEET_ID = locPrStockSheetId;
  delete from DPL_PS_SB_VALUE where PLANNING_SHEET_ID = locPrStockSheetId;
  delete from DPL_SB_PLANNING_SHEET where PLANNING_SHEET_ID = locPrStockSheetId;
  delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = locPrStockSheetId;

  insert into DPL_PLANNING_SHEET(PLANNING_SHEET_ID, PI_VERSION_ID, STATE, DATA_SOURCE_TYPE, CC_STRUCTURE_ID) 
    values (locPrStockSheetId, locPrVersionId, 'D', 'WS', 3000);
  
  insert into DPL_SB_PLANNING_SHEET (PLANNING_SHEET_ID, FORECAST_SB_PLANNING_SHEET_ID, SEASONAL_CURVE_ID, STOCK_BALANCING_NAME, STOCK_BALANCING_MODE)
    values(locPrStockSheetId, locForecastStockSheetId, 3, 'PR Stock Balancing II', 'P');  
    
    commit;
    -- rollback;
end;
/