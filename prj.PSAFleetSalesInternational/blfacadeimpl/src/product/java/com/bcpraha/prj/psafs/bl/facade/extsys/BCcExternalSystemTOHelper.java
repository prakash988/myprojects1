package com.bcpraha.prj.psafs.bl.facade.extsys;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiExternalSystemLogItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stRequestDataTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stWorkflowDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportStatisticsItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemExportSchedulerOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemLogBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCigdC1stLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCigdC1stRequestDataTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCigdC1stWorkflowDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCigdExternalSystemDataExportInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCigdExternalSystemDataExportStatisticsItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCigdExternalSystemDataExportStatisticsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCigdExternalSystemExportSchedulerOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCigdExternalSystemLogBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCnC1stRequestType;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCnC1stWorkflowType;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCnExternalSystemExportType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdMandantKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemDataLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcExternalSystemTOHelper}
 * </p>
 * <p>
 * Description: External system TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 939 $
 * @date 17.3.2014 13:44:50
 */
@Service
public class BCcExternalSystemTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiC1stRequestDataTO}
	 *
	 * @param aC1stRequestDataTO TO to fill
	 * @param aRequestType request type
	 * @param aMarketEO market EO
	 * @param aMandantEO mandant EO
	 * @param aExternalCustomerIdent the external customer identification
	 * @param aCustomerTypeCode customer type
	 * @param aProtocolCode the protocol code
	 * @param aOpportunityCode the opportunity code
	 * @param aOpportunityName the opportunity name
	 * @param aDealerNumber dealer number
	 * @param aWebDacOic the WebdacOic
	 * @param aIsLogoutNeeded is logout needed
	 * @return filled TO
	 */
	public BCigdC1stRequestDataTO fillC1stRequestDataTO(
			BCigdC1stRequestDataTO aC1stRequestDataTO,
			BCnC1stRequestType aRequestType,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			String aExternalCustomerIdent,
			String aCustomerTypeCode,
			String aProtocolCode,
			String aOpportunityCode,
			String aOpportunityName,
			String aDealerNumber,
			String aWebDacOic,
			boolean aIsLogoutNeeded) {

		aC1stRequestDataTO.setRequestType(aRequestType);
		aC1stRequestDataTO.setMarketId(aMarketEO != null ? aMarketEO.getMarketId() : null);
		aC1stRequestDataTO.setMandantId(aMandantEO != null ? aMandantEO.getMandantId() : null);
		aC1stRequestDataTO.setExternalCustomerIdent(aExternalCustomerIdent);
		aC1stRequestDataTO.setCustomerTypeCode(aCustomerTypeCode);
		aC1stRequestDataTO.setProtocolCode(aProtocolCode);
		aC1stRequestDataTO.setOpportunityCode(aOpportunityCode);
		aC1stRequestDataTO.setOpportunityName(aOpportunityName);
		aC1stRequestDataTO.setDealerNumber(aDealerNumber);
		aC1stRequestDataTO.setWebdacOic(aWebDacOic);
		aC1stRequestDataTO.setLogoutNeeded(aIsLogoutNeeded);

		return aC1stRequestDataTO;
	}

	/**
	 * Fills {@link BCiC1stLoginDataOTO}
	 *
	 * @param aC1stLoginDataTO TO to fill
	 * @param aMarketEO market EO
	 * @param aMandantEO mandant EO
	 * @param aDealerId dealer id
	 * @return filled TO
	 */
	public BCigdC1stLoginDataOTO fillC1stLoginDataOTO(
			BCigdC1stLoginDataOTO aC1stLoginDataTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCcDataId aDealerId) {

		aC1stLoginDataTO.setMarketId(aMarketEO != null ? aMarketEO.getMarketId() : null);
		aC1stLoginDataTO.setMandantId(aMandantEO != null ? aMandantEO.getMandantId() : null);
		aC1stLoginDataTO.setDealerId(aDealerId);

		return aC1stLoginDataTO;
	}

	/**
	 * Fills {@link BCiC1stWorkflowDataOTO}
	 *
	 * @param aC1stWorkflowDataOTO TO to fill
	 * @param aWorkflowType workflow type
	 * @param aCustomerEO customer EO
	 * @param aProtocolEO protocol EO
	 * @param aDealerEO dealer EO
	 * @param aMessageOTO message
	 * @return filled TO
	 */
	public BCigdC1stWorkflowDataOTO fillC1stWorkflowDataOTO(
			BCigdC1stWorkflowDataOTO aC1stWorkflowDataOTO,
			BCnC1stWorkflowType aWorkflowType,
			BCcCustomerEO aCustomerEO,
			BCcProtocolEO aProtocolEO,
			BCcDealerEO aDealerEO,
			BCiMessageOTO aMessageOTO) {

		aC1stWorkflowDataOTO.setWorkflowType(aWorkflowType);
		aC1stWorkflowDataOTO.setCustomerId(aCustomerEO != null ? aCustomerEO.getCustomerId() : null);
		aC1stWorkflowDataOTO.setProtocolId(aProtocolEO != null ? aProtocolEO.getProtocolId() : null);
		aC1stWorkflowDataOTO.setDealerId(aDealerEO != null ? aDealerEO.getDealerId() : null);
		aC1stWorkflowDataOTO.setMessage(aMessageOTO);
		return aC1stWorkflowDataOTO;
	}

	/**
	 * Fills {@link BCiExternalSystemExportSchedulerOTO}
	 *
	 * @param aExternalSystemExportSchedulerOTO TO to fill
	 * @param aMarketEO market EO
	 * @param aMandantEO mandant EO
	 * @param aMarketFieldPermissionLevel market field permission level
	 * @param aMandantFieldPermissionLevel mandant field permission level
	 * @return filled TO
	 */
	public BCigdExternalSystemExportSchedulerOTO fillExternalSystemExportSchedulerOTO(
			BCigdExternalSystemExportSchedulerOTO aExternalSystemExportSchedulerOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCnPermissionLevel aMarketFieldPermissionLevel,
			BCnPermissionLevel aMandantFieldPermissionLevel) {

		List<BCiMandantKeyValueOTO> mandantList = new ArrayList<>();
		if (aMandantEO != null) {
			mandantList.add(fillMandantKeyValueOTO(new BCcgdMandantKeyValueOTO(), aMandantEO));
		}

		aExternalSystemExportSchedulerOTO.setExportType(null);
		aExternalSystemExportSchedulerOTO.setMarket(createLibraryItemOTO(aMarketEO));
		aExternalSystemExportSchedulerOTO.setMandantList(mandantList);
		aExternalSystemExportSchedulerOTO.setOnlyActiveOrApprovedProtocolsIncluded(false);
		aExternalSystemExportSchedulerOTO.setExportFullCustomerHierarchy(false);
		aExternalSystemExportSchedulerOTO.setIncludeHistoricCustomerRelations(false);
		aExternalSystemExportSchedulerOTO.setMarketFieldPermissionLevel(aMarketFieldPermissionLevel);
		aExternalSystemExportSchedulerOTO.setMandantFieldPermissionLevel(aMandantFieldPermissionLevel);

		return aExternalSystemExportSchedulerOTO;
	}

	/**
	 * Fills {@link BCiExternalSystemLogBrowseViewOTO}
	 *
	 * @param aExternalSystemLogBrowseViewOTO TO to fill
	 * @param aExternalSystemItemList item list
	 * @param aExternalSystemItemCount item count
	 * @param aExternalSystemLogListExportPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdExternalSystemLogBrowseViewOTO fillExternalSystemLogBrowseViewOTO(
			BCigdExternalSystemLogBrowseViewOTO aExternalSystemLogBrowseViewOTO,
			List<BCiExternalSystemLogItemOTO> aExternalSystemItemList,
			Long aExternalSystemItemCount,
			BCnPermissionLevel aExternalSystemLogListExportPermissionLevel) {

		fillBaseDataList(aExternalSystemLogBrowseViewOTO, aExternalSystemItemList, aExternalSystemItemCount);
		aExternalSystemLogBrowseViewOTO.setExternalSystemLogListExportPermissionLevel(aExternalSystemLogListExportPermissionLevel);

		return aExternalSystemLogBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiExternalSystemDataExportStatisticsOTO}
	 *
	 * @param aExternalSystemDataExportStatisticsOTO TO to fill
	 * @param aStatisticsItemList statistics item list
	 * @param aScheduleExternalSystemDataExportPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdExternalSystemDataExportStatisticsOTO fillExternalSystemDataExportStatisticsOTO(
			BCigdExternalSystemDataExportStatisticsOTO aExternalSystemDataExportStatisticsOTO,
			List<BCiExternalSystemDataExportStatisticsItemOTO> aStatisticsItemList,
			BCnPermissionLevel aScheduleExternalSystemDataExportPermissionLevel) {

		aExternalSystemDataExportStatisticsOTO.setStatisticsItemList(aStatisticsItemList);
		aExternalSystemDataExportStatisticsOTO.setScheduleExternalSystemDataExportPermissionLevel(
				aScheduleExternalSystemDataExportPermissionLevel);

		return aExternalSystemDataExportStatisticsOTO;
	}

	/**
	 * Fills {@link BCiExternalSystemDataExportStatisticsItemOTO}
	 *
	 * @param aExternalSystemDataExportStatisticsItemOTO TO to fill
	 * @param aExternalSystemDataExportInfoList data export info list
	 * @param aExportType export type
	 * @return filled TO
	 */
	public BCigdExternalSystemDataExportStatisticsItemOTO fillExternalSystemDataExportStatisticsItemOTO(
			BCigdExternalSystemDataExportStatisticsItemOTO aExternalSystemDataExportStatisticsItemOTO,
			List<BCiExternalSystemDataExportInfoOTO> aExternalSystemDataExportInfoList,
			BCnExternalSystemExportType aExportType) {

		aExternalSystemDataExportStatisticsItemOTO.setExternalSystemDataExportInfoList(aExternalSystemDataExportInfoList);
		boolean isExportRequired = aExternalSystemDataExportInfoList.stream().anyMatch(BCiExternalSystemDataExportInfoOTO::isExportRequired);

		aExternalSystemDataExportStatisticsItemOTO.setExportRequired(isExportRequired);
		aExternalSystemDataExportStatisticsItemOTO.setExportType(aExportType);

		return aExternalSystemDataExportStatisticsItemOTO;
	}

	/**
	 * Fills {@link BCiExternalSystemDataExportInfoOTO}
	 *
	 * @param aExternalSystemDataExportInfoOTO TO to fill
	 * @param aMandantEO mandant EO
	 * @param aExternalSystemExportableDataEO external system exportable data EO (can be null)
	 * @param <U> type of external system data log
	 * @return filled TO
	 */
	public <U extends BCiExternalSystemDataLogEO> BCigdExternalSystemDataExportInfoOTO fillExternalSystemDataExportInfoOTO(
			BCigdExternalSystemDataExportInfoOTO aExternalSystemDataExportInfoOTO,
			BCcMandantEO aMandantEO,
			BCiExternalSystemExportableDataEO<U> aExternalSystemExportableDataEO) {

		BCiMandantKeyValueOTO mandantKeyValueOTO = fillMandantKeyValueOTO(new BCcgdMandantKeyValueOTO(), aMandantEO);

		Date firstExportPerformedAt = null;
		Date lastExportPerformedAt = null;
		boolean isExportRequired = false;
		if (aExternalSystemExportableDataEO != null) {
			firstExportPerformedAt = aExternalSystemExportableDataEO.getExternalLogCollection().stream()
					.map(e -> e.getExternalSystemLog().getPerformedAt())
					.sorted()
					.findFirst().orElse(null);

			BCiExternalSystemDataLogEO lastExternalExportLogEO = aExternalSystemExportableDataEO.getLastExternalExportLog();
			if (lastExternalExportLogEO != null) {
				lastExportPerformedAt = lastExternalExportLogEO.getExternalSystemLog().getPerformedAt();
			}

			isExportRequired = aExternalSystemExportableDataEO.isExportRequired();
		}

		aExternalSystemDataExportInfoOTO.setMandant(mandantKeyValueOTO);
		aExternalSystemDataExportInfoOTO.setFirstExportPerformedAt(firstExportPerformedAt);
		aExternalSystemDataExportInfoOTO.setLastExportPerformedAt(lastExportPerformedAt);
		aExternalSystemDataExportInfoOTO.setExportRequired(isExportRequired);

		return aExternalSystemDataExportInfoOTO;
	}
}
