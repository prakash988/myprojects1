/*
  Generation of empty stock balancing sheet
  (c) 2011 Baader Computer, Eric Massague
*/

declare
locStockBalancingMode char(1);
locPlanningSheetId int;
locVersionId int;
locBasisVersionId int;
locStockBalancingName nvarchar2(50);
locSeasonalCurveId int;

begin
locStockBalancingMode := 'P';

locPlanningSheetId := 5801;
locVersionId := 33201;
locBasisVersionId := 33401;
locStockBalancingName := 'Budget basis Stock Balancing Planning Sheet';

-- Forecast stock balancing sheet with next year's budget basis
delete from DPL_PS_SB_MARKET_VALUE where PLANNING_SHEET_ID = locPlanningSheetId;
delete from DPL_PS_SB_VALUE where PLANNING_SHEET_ID = locPlanningSheetId;
delete from DPL_SB_PLANNING_SHEET where PLANNING_SHEET_ID = locPlanningSheetId;
delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = locPlanningSheetId;

insert into DPL_PLANNING_SHEET(PLANNING_SHEET_ID, PI_VERSION_ID, STATE, DATA_SOURCE_TYPE, CC_STRUCTURE_ID) 
  values (locPlanningSheetId, locVersionId, 'D', 'AK', 3000);

insert into DPL_SB_PLANNING_SHEET (PLANNING_SHEET_ID, VOLUME_BASIS_VERSION_ID, FORECAST_SB_PLANNING_SHEET_ID, STOCK_BALANCING_NAME, STOCK_BALANCING_MODE)
  values(locPlanningSheetId, locBasisVersionid, null, locStockBalancingName, locStockBalancingMode);
  
locPlanningSheetId := 5901;
locBasisVersionId := 33601;
locSeasonalCurveId := 1;
locStockBalancingName := 'PR basis Stock Balancing Planning Sheet';

-- Forecast stock balancing sheet with next year's planning round basis
delete from DPL_PS_SB_MARKET_VALUE where PLANNING_SHEET_ID = locPlanningSheetId;
delete from DPL_PS_SB_VALUE where PLANNING_SHEET_ID = locPlanningSheetId;
delete from DPL_SB_PLANNING_SHEET where PLANNING_SHEET_ID = locPlanningSheetId;
delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = locPlanningSheetId;

insert into DPL_PLANNING_SHEET(PLANNING_SHEET_ID, PI_VERSION_ID, STATE, DATA_SOURCE_TYPE, CC_STRUCTURE_ID) 
  values (locPlanningSheetId, locVersionId, 'D', 'AK', 3000);

insert into DPL_SB_PLANNING_SHEET (PLANNING_SHEET_ID, VOLUME_BASIS_VERSION_ID, FORECAST_SB_PLANNING_SHEET_ID, SEASONAL_CURVE_ID, STOCK_BALANCING_NAME, STOCK_BALANCING_MODE)
  values(locPlanningSheetId, locBasisVersionid, null, locSeasonalCurveId, locStockBalancingName, locStockBalancingMode);

  --rollback;
  commit;
  
end;
/