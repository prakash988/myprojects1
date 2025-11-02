package com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.bcpraha.common.util.datatype.BCnMonth;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiNewVolumeForecastPlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCiVolumeForecastPlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCigdNewVolumeForecastPlanOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.BCigdVolumeForecastPlanDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.parser.BCiVolumeForecastPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.parser.BCiVolumeForecastPlanItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.parser.BCigdVolumeForecastPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.parser.BCigdVolumeForecastPlanItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanCarModelReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanCarModelTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanCustomerCategoryReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCigdVolumeForecastPlanCarModelReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCigdVolumeForecastPlanCarModelTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCigdVolumeForecastPlanCustomerCategoryReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCigdVolumeForecastPlanCustomerCategoryTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCigdVolumeForecastPlanReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCigdVolumeForecastPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetDwhTransmissionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;

/**
 * <p>
 * Title: {@link BCcVolumeForecastPlanningTOHelper}
 * </p>
 * <p>
 * Description: NewVolume forecast planning TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2022 11:37
 */
@Component
public class BCcVolumeForecastPlanningTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiNewVolumeForecastPlanOTO}
	 *
	 * @param aNewVolumeForecastPlanOTO TO to fill
	 * @param aForecastPlanningInstrumentInputEO instrument EO
	 * @param aAvailableDataSourceTypeList available data source type list
	 * @return filled TO
	 */
	public BCigdNewVolumeForecastPlanOTO fillNewVolumeForecastPlanOTO(
			BCigdNewVolumeForecastPlanOTO aNewVolumeForecastPlanOTO,
			BCcForecastPlanningInstrumentInputEO aForecastPlanningInstrumentInputEO,
			List<BCnDataSourceType> aAvailableDataSourceTypeList) {

		aNewVolumeForecastPlanOTO.setPlanningInstrumentInputId(aForecastPlanningInstrumentInputEO.getPlanningInstrumentInputId());
		aNewVolumeForecastPlanOTO.setDataSourceType(aAvailableDataSourceTypeList.get(0));
		aNewVolumeForecastPlanOTO.setAvailableDataSourceTypeList(aAvailableDataSourceTypeList);
		aNewVolumeForecastPlanOTO.setDocument(null);
		aNewVolumeForecastPlanOTO.setDescription(null);

		return aNewVolumeForecastPlanOTO;
	}

	/**
	 * Fill {@link BCiVolumeForecastPlanDetailOTO}
	 *
	 * @param aForecastPlanDetailOTO TO to fill
	 * @param aVolumePlanningSheetEO planning sheet
	 * @param aPlanName plan name
	 * @param aVolumeForecastPlanDataExportPermissionLevel permission level
	 * @param aVolumeForecastPlanPublishingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdVolumeForecastPlanDetailOTO fillVolumeForecastPlanDetailOTO(
			BCigdVolumeForecastPlanDetailOTO aForecastPlanDetailOTO,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			String aPlanName,
			BCnPermissionLevel aVolumeForecastPlanDataExportPermissionLevel,
			BCnPermissionLevel aVolumeForecastPlanPublishingPermissionLevel) {

		BCcVolumePlanningSheetDwhTransmissionEO volumePlanningSheetDwhTransmissionEO = aVolumePlanningSheetEO.getLastVolumePlanningSheetDwhTransmission();
		String publishedByUserName = null;
		Date publishedAt = null;
		if (volumePlanningSheetDwhTransmissionEO != null && volumePlanningSheetDwhTransmissionEO.isTransmitted()) {
			publishedByUserName = resolveDisplayName(volumePlanningSheetDwhTransmissionEO.getDwhTransmissionUser());
			publishedAt = volumePlanningSheetDwhTransmissionEO.getDwhTransmissionDate();
		}

		aForecastPlanDetailOTO.setVolumeForecastPlanId(aVolumePlanningSheetEO.getPlanningSheetId());
		aForecastPlanDetailOTO.setChangeTimestamp(aVolumePlanningSheetEO.getChangeTimestamp());
		aForecastPlanDetailOTO.setPlanName(aPlanName);
		aForecastPlanDetailOTO.setDescription(aVolumePlanningSheetEO.getDescription());
		aForecastPlanDetailOTO.setCreatedByUserName(resolveDisplayName(aVolumePlanningSheetEO.getCreatedBy()));
		aForecastPlanDetailOTO.setCreatedAt(aVolumePlanningSheetEO.getCreatedAt());
		aForecastPlanDetailOTO.setState(aVolumePlanningSheetEO.getState());
		aForecastPlanDetailOTO.setPublishedByUserName(publishedByUserName);
		aForecastPlanDetailOTO.setPublishedAt(publishedAt);

		aForecastPlanDetailOTO.setVolumeForecastPlanPublishingPermissionLevel(aVolumeForecastPlanPublishingPermissionLevel);
		aForecastPlanDetailOTO.setVolumeForecastPlanDataExportPermissionLevel(aVolumeForecastPlanDataExportPermissionLevel);

		return aForecastPlanDetailOTO;
	}

	/**
	 * Fills {@link BCiVolumeForecastPlanTemplateReportDataOTO}
	 *
	 * @param aVolumeForecastPlanTemplateReportDataOTO TO to fill
	 * @param aPlanName plan name
	 * @param aForecastPlanningInstrumentInputEO forecast planning instrument input EO
	 * @param aActualMonthList actual month list
	 * @param aForecastMonthList forecast month list
	 * @param aDataSourceType data source
	 * @param aCarModelList car model list
	 * @param aCustomerCategoryList customer category list
	 * @return filled TO
	 */
	public BCigdVolumeForecastPlanTemplateReportDataOTO fillVolumeForecastPlanTemplateReportDataOTO(
			BCigdVolumeForecastPlanTemplateReportDataOTO aVolumeForecastPlanTemplateReportDataOTO,
			String aPlanName,
			BCcForecastPlanningInstrumentInputEO aForecastPlanningInstrumentInputEO,
			List<BCnPlanningMonth> aActualMonthList,
			List<BCnPlanningMonth> aForecastMonthList,
			BCnDataSourceType aDataSourceType,
			List<BCiVolumeForecastPlanCarModelTemplateReportItemOTO> aCarModelList,
			List<BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO> aCustomerCategoryList) {

		BCcForecastPlanningInstrumentEO forecastPlanningInstrumentEO = aForecastPlanningInstrumentInputEO.getForecastPlanningInstrument();
		BCnForecastPeriodType forecastPeriodType = forecastPlanningInstrumentEO.getForecastPeriodType();

		aVolumeForecastPlanTemplateReportDataOTO.setForecastPeriodType(forecastPeriodType);
		aVolumeForecastPlanTemplateReportDataOTO.setPlanName(aPlanName);
		aVolumeForecastPlanTemplateReportDataOTO.setDataSourceType(aDataSourceType);
		aVolumeForecastPlanTemplateReportDataOTO.setActualMonthList(aActualMonthList);
		aVolumeForecastPlanTemplateReportDataOTO.setForecastMonthList(aForecastMonthList);
		aVolumeForecastPlanTemplateReportDataOTO.setActualDataEnabled(!aActualMonthList.isEmpty());
		aVolumeForecastPlanTemplateReportDataOTO.setCarModelReportItemList(aCarModelList);
		aVolumeForecastPlanTemplateReportDataOTO.setCustomerCategoryTemplateReportItemList(aCustomerCategoryList);

		return aVolumeForecastPlanTemplateReportDataOTO;
	}

	/**
	 * Fills {@link BCiVolumeForecastPlanCarModelTemplateReportItemOTO}
	 *
	 * @param aVolumeForecastPlanCarModelTemplateReportItemOTO TO to fill
	 * @param aCarModelEO customer category info
	 * @return Filled TO
	 */
	public BCigdVolumeForecastPlanCarModelTemplateReportItemOTO fillCarModelTemplateReportItemOTO(
			BCigdVolumeForecastPlanCarModelTemplateReportItemOTO aVolumeForecastPlanCarModelTemplateReportItemOTO,
			BCcCarModelEO aCarModelEO) {
		aVolumeForecastPlanCarModelTemplateReportItemOTO.setCarModelCode(aCarModelEO.getCarModelCode());
		aVolumeForecastPlanCarModelTemplateReportItemOTO.setCarBrand(aCarModelEO.getCarBrand());
		aVolumeForecastPlanCarModelTemplateReportItemOTO.setCarModelName(aCarModelEO.getCarModelName());

		return aVolumeForecastPlanCarModelTemplateReportItemOTO;
	}

	/**
	 * Fills {@link BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO}
	 *
	 * @param aVolumeForecastPlanCustomerCategoryTemplateReportItemOTO TO to fill
	 * @param aCustomerCategoryInfo customer category info
	 * @return Filled TO
	 */
	public BCigdVolumeForecastPlanCustomerCategoryTemplateReportItemOTO fillCustomerCategoryTemplateReportItemOTO(
			BCigdVolumeForecastPlanCustomerCategoryTemplateReportItemOTO aVolumeForecastPlanCustomerCategoryTemplateReportItemOTO,
			BCiCustomerCategoryInfo aCustomerCategoryInfo) {
		aVolumeForecastPlanCustomerCategoryTemplateReportItemOTO.setCustomerCategoryCode(aCustomerCategoryInfo.getCustomerCategoryCode());
		aVolumeForecastPlanCustomerCategoryTemplateReportItemOTO.setCustomerCategoryName(aCustomerCategoryInfo.getCustomerCategoryName());

		return aVolumeForecastPlanCustomerCategoryTemplateReportItemOTO;
	}

	/**
	 * Fills {@link BCiVolumeForecastPlanReportDataOTO}
	 *
	 * @param aVolumeForecastPlanReportDataOTO TO to fill
	 * @param aVolumePlanningSheetEO volume planning sheet EO
	 * @param aPlanningSheetName planning sheet name
	 * @param aForecastPeriodType forecast period type
	 * @param aDataSourceType data source type
	 * @param aActualMonthList actual month list
	 * @param aForecastMonthList forecast month list
	 * @param aCarModelReportList car model report list
	 * @param aTotalVolumeValueMap total volume value map
	 * @param aTotalCustomerCategoryReportItemList total customer category report item list
	 * @return filled TO
	 */
	public BCigdVolumeForecastPlanReportDataOTO fillVolumeForecastPlanReportDataOTO(
			BCigdVolumeForecastPlanReportDataOTO aVolumeForecastPlanReportDataOTO,
			BCcVolumePlanningSheetEO aVolumePlanningSheetEO,
			String aPlanningSheetName,
			BCnForecastPeriodType aForecastPeriodType,
			BCnDataSourceType aDataSourceType,
			List<BCnPlanningMonth> aActualMonthList,
			List<BCnPlanningMonth> aForecastMonthList,
			List<BCiVolumeForecastPlanCarModelReportItemOTO> aCarModelReportList,
			Map<BCnPlanningMonth, BigDecimal> aTotalVolumeValueMap,
			List<BCiVolumeForecastPlanCustomerCategoryReportItemOTO> aTotalCustomerCategoryReportItemList) {

		aVolumeForecastPlanReportDataOTO.setPlanName(aPlanningSheetName);
		aVolumeForecastPlanReportDataOTO.setForecastPeriodType(aForecastPeriodType);
		aVolumeForecastPlanReportDataOTO.setDataSourceType(aVolumePlanningSheetEO.getDataSourceType());
		aVolumeForecastPlanReportDataOTO.setActualMonthList(aActualMonthList);
		aVolumeForecastPlanReportDataOTO.setForecastMonthList(aForecastMonthList);
		aVolumeForecastPlanReportDataOTO.setCarModelReportItemList(aCarModelReportList);
		aVolumeForecastPlanReportDataOTO.setTotalVolumeValueMap(aTotalVolumeValueMap);
		aVolumeForecastPlanReportDataOTO.setTotalCustomerCategoryReportItemList(aTotalCustomerCategoryReportItemList);

		return aVolumeForecastPlanReportDataOTO;
	}

	/**
	 * Fills {@link BCiVolumeForecastPlanCarModelReportItemOTO}
	 *
	 * @param aVolumeForecastPlanCarModelReportItemOTO TO to fill
	 * @param aCarModelEO car model EO
	 * @param aValueMap volume map
	 * @param aCustomerCategoryReportItemList customer category report item list
	 * @return filled TO
	 */
	public BCigdVolumeForecastPlanCarModelReportItemOTO fillVolumeForecastPlanCarModelReportItemOTO(
			BCigdVolumeForecastPlanCarModelReportItemOTO aVolumeForecastPlanCarModelReportItemOTO,
			BCcCarModelEO aCarModelEO,
			Map<BCnPlanningMonth, BigDecimal> aValueMap,
			List<BCiVolumeForecastPlanCustomerCategoryReportItemOTO> aCustomerCategoryReportItemList) {

		aVolumeForecastPlanCarModelReportItemOTO.setCarModelName(aCarModelEO.getCarModelName());
		aVolumeForecastPlanCarModelReportItemOTO.setValueMap(aValueMap);
		aVolumeForecastPlanCarModelReportItemOTO.setCustomerCategoryReportItemList(aCustomerCategoryReportItemList);

		return aVolumeForecastPlanCarModelReportItemOTO;
	}

	/**
	 * Fills {@link BCiVolumeForecastPlanCustomerCategoryReportItemOTO}
	 *
	 * @param aVolumeForecastPlanCustomerCategoryReportItemOTO TO to fill
	 * @param aCustomerCategoryName customer category name
	 * @param aValueMap value map
	 * @param aChildCustomerCategoryReportItemList child customer category report item list
	 * @return filled TO
	 */
	public BCigdVolumeForecastPlanCustomerCategoryReportItemOTO fillVolumeForecastPlanCustomerCategoryReportItemOTO(
			BCigdVolumeForecastPlanCustomerCategoryReportItemOTO aVolumeForecastPlanCustomerCategoryReportItemOTO,
			String aCustomerCategoryName,
			Map<BCnPlanningMonth, BigDecimal> aValueMap,
			List<BCiVolumeForecastPlanCustomerCategoryReportItemOTO> aChildCustomerCategoryReportItemList) {

		aVolumeForecastPlanCustomerCategoryReportItemOTO.setCustomerCategoryName(aCustomerCategoryName);
		aVolumeForecastPlanCustomerCategoryReportItemOTO.setValueMap(aValueMap);
		aVolumeForecastPlanCustomerCategoryReportItemOTO.setChildCustomerCategoryList(aChildCustomerCategoryReportItemList);

		return aVolumeForecastPlanCustomerCategoryReportItemOTO;
	}

	/**
	 * Fills {@link BCiVolumeForecastPlanDataITO}
	 *
	 * @param aVolumeForecastPlanDataITO ITO to fill
	 * @param aPlanItemList list of plan items
	 * @return filled TO
	 */
	public BCigdVolumeForecastPlanDataITO fillVolumeForecastPlanDataITO(
			BCigdVolumeForecastPlanDataITO aVolumeForecastPlanDataITO,
			List<BCiVolumeForecastPlanItemITO> aPlanItemList) {

		aVolumeForecastPlanDataITO.setPlanItemList(aPlanItemList);

		return aVolumeForecastPlanDataITO;
	}

	/**
	 * Fills {@link BCiVolumeForecastPlanItemITO}
	 *
	 * @param aVolumeForecastPlanItemITO ITO to fill
	 * @param aCarModelCode car model code
	 * @param aCarBrand car brand
	 * @param aCustomerCategoryCode customer category
	 * @param aValueMap value map
	 * @return filled TO
	 */
	public BCigdVolumeForecastPlanItemITO fillVolumeForecastPlanItemITO(
			BCigdVolumeForecastPlanItemITO aVolumeForecastPlanItemITO,
			String aCarModelCode,
			BCnCarBrand aCarBrand,
			String aCustomerCategoryCode,
			Map<BCnMonth, BigDecimal> aValueMap) {

		aVolumeForecastPlanItemITO.setCarModelCode(aCarModelCode);
		aVolumeForecastPlanItemITO.setCarBrand(aCarBrand);
		aVolumeForecastPlanItemITO.setCustomerCategoryCode(aCustomerCategoryCode);
		aVolumeForecastPlanItemITO.setValueMap(aValueMap);

		return aVolumeForecastPlanItemITO;
	}
}
