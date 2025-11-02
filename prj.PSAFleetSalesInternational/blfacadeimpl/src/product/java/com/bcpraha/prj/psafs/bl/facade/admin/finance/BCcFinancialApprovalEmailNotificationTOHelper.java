package com.bcpraha.prj.psafs.bl.facade.admin.finance;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationConfidentialType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationF2mType;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCigdFinancialApprovalEmailNotificationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCigdFinancialApprovalEmailNotificationDetailOTO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEmailNotificationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalEmailNotificationTOHelper}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 10.08.2022 14:27
 */
@Service
public class BCcFinancialApprovalEmailNotificationTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiFinancialApprovalEmailNotificationBrowseViewOTO}
	 *
	 * @param aFinancialApprovalEmailNotificationBrowseViewOTO OTO to fill
	 * @param aFinancialApprovalEmailNotificationItemList The financial approval email notification item list
	 * @param aFinancialApprovalEmailNotificationItemCount the financial approval email notification total count
	 * @param aFinancialApprovalEmailNotificationCreationPermissionLevel the permission level
	 * @param aFinancialApprovalEmailNotificationListExportPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalEmailNotificationBrowseViewOTO fillFinancialApprovalEmailNotificationBrowseViewOTO(
			BCigdFinancialApprovalEmailNotificationBrowseViewOTO aFinancialApprovalEmailNotificationBrowseViewOTO,
			List<BCiFinancialApprovalEmailNotificationItemOTO> aFinancialApprovalEmailNotificationItemList,
			Long aFinancialApprovalEmailNotificationItemCount,
			BCnPermissionLevel aFinancialApprovalEmailNotificationCreationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalEmailNotificationListExportPermissionLevel) {

		fillBaseDataList(
				aFinancialApprovalEmailNotificationBrowseViewOTO,
				aFinancialApprovalEmailNotificationItemList,
				aFinancialApprovalEmailNotificationItemCount);

		aFinancialApprovalEmailNotificationBrowseViewOTO.setFinancialApprovalEmailNotificationCreationPermissionLevel(
				aFinancialApprovalEmailNotificationCreationPermissionLevel);
		aFinancialApprovalEmailNotificationBrowseViewOTO.setFinancialApprovalEmailNotificationListExportPermissionLevel(
				aFinancialApprovalEmailNotificationListExportPermissionLevel);

		return aFinancialApprovalEmailNotificationBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalEmailNotificationDetailOTO}
	 *
	 * @param aFinancialApprovalEmailNotificationDetailOTO OTO to fill
	 * @param aFinancialApprovalEmailNotificationEO the source data
	 * @param aFinancialApprovalEmailNotificationModificationPermissionLevel the permission level
	 * @param aFinancialApprovalEmailNotificationDeletionPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalEmailNotificationDetailOTO fillFinancialApprovalEmailNotificationDetailOTO(
			BCigdFinancialApprovalEmailNotificationDetailOTO aFinancialApprovalEmailNotificationDetailOTO,
			BCcFinancialApprovalEmailNotificationEO aFinancialApprovalEmailNotificationEO,
			BCnPermissionLevel aFinancialApprovalEmailNotificationModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalEmailNotificationDeletionPermissionLevel) {

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO =
				aFinancialApprovalEmailNotificationEO.getFinancialApprovalAuthorizationGroup();
		BCiKeyValueOTO<BCcDataId, String> financialApprovalAuthorizationGroupOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				financialApprovalAuthorizationGroupEO.getFinancialApprovalAuthorizationGroupId(),
				financialApprovalAuthorizationGroupEO.getAuthorizationGroupName());

		BCiKeyValueOTO<BCcDataId, String> marketOTO = createNullableKeyValueOTO(
				aFinancialApprovalEmailNotificationEO.getMarket(),
				BCcMarketEO::getMarketId,
				BCcMarketEO::getMarketName);

		BCiKeyValueOTO<BCcDataId, String> mandantOTO = createNullableKeyValueOTO(
				aFinancialApprovalEmailNotificationEO.getMandant(),
				BCcMandantEO::getMandantId,
				BCcMandantEO::getMandantName);

		BCiKeyValueOTO<BCcDataId, String> financialApprovalCustomerCategoryOTO = createNullableKeyValueOTO(
				aFinancialApprovalEmailNotificationEO.getFinancialApprovalCustomerCategory(),
				BCcFinancialApprovalCustomerCategoryEO::getFinancialApprovalCustomerCategoryId,
				BCcFinancialApprovalCustomerCategoryEO::getCustomerCategoryName);

		BCiKeyValueOTO<BCcDataId, String> financialApprovalCarSegmentOTO = createNullableKeyValueOTO(
				aFinancialApprovalEmailNotificationEO.getFinancialApprovalCarSegment(),
				BCcFinancialApprovalCarSegmentEO::getFinancialApprovalCarSegmentId,
				BCcFinancialApprovalCarSegmentEO::getCarSegmentName);

		BCnFinancialApprovalEmailNotificationBuybackType buyback = BCnFinancialApprovalEmailNotificationBuybackType.findItem(
				aFinancialApprovalEmailNotificationEO.getBuyback());
		BCnFinancialApprovalEmailNotificationF2mType f2m = BCnFinancialApprovalEmailNotificationF2mType.findItem(
				aFinancialApprovalEmailNotificationEO.getF2m());
		BCnFinancialApprovalEmailNotificationConfidentialType confidential = BCnFinancialApprovalEmailNotificationConfidentialType.findItem(
				aFinancialApprovalEmailNotificationEO.getConfidential());

		aFinancialApprovalEmailNotificationDetailOTO.setFinancialApprovalEmailNotificationId(aFinancialApprovalEmailNotificationEO.getFinancialApprovalEmailNotificationId());
		aFinancialApprovalEmailNotificationDetailOTO.setFinancialApprovalAuthorizationGroup(financialApprovalAuthorizationGroupOTO);
		aFinancialApprovalEmailNotificationDetailOTO.setMarket(marketOTO);
		aFinancialApprovalEmailNotificationDetailOTO.setMandant(mandantOTO);
		aFinancialApprovalEmailNotificationDetailOTO.setFinancialApprovalCustomerCategory(financialApprovalCustomerCategoryOTO);
		aFinancialApprovalEmailNotificationDetailOTO.setFinancialApprovalCarSegment(financialApprovalCarSegmentOTO);
		aFinancialApprovalEmailNotificationDetailOTO.setBuyback(buyback);
		aFinancialApprovalEmailNotificationDetailOTO.setF2m(f2m);
		aFinancialApprovalEmailNotificationDetailOTO.setConfidential(confidential);
		aFinancialApprovalEmailNotificationDetailOTO.setEmail(aFinancialApprovalEmailNotificationEO.getEmail());
		aFinancialApprovalEmailNotificationDetailOTO.setComment(aFinancialApprovalEmailNotificationEO.getComment());

		aFinancialApprovalEmailNotificationDetailOTO.setChangeTimestamp(aFinancialApprovalEmailNotificationEO.getChangeTimestamp());

		aFinancialApprovalEmailNotificationDetailOTO.setFinancialApprovalEmailNotificationModificationPermissionLevel(
				aFinancialApprovalEmailNotificationModificationPermissionLevel);
		aFinancialApprovalEmailNotificationDetailOTO.setFinancialApprovalEmailNotificationDeletionPermissionLevel(
				aFinancialApprovalEmailNotificationDeletionPermissionLevel);

		return aFinancialApprovalEmailNotificationDetailOTO;
	}

	/**
	 * Fills {@link BCiFinancialApprovalEmailNotificationDetailOTO}
	 *
	 * @param aFinancialApprovalEmailNotificationDetailOTO OTO to fill
	 * @param aFinancialApprovalEmailNotificationModificationPermissionLevel the permission level
	 * @param aFinancialApprovalEmailNotificationDeletionPermissionLevel the permission level
	 * @return filled OTO
	 */
	public BCigdFinancialApprovalEmailNotificationDetailOTO fillFinancialApprovalEmailNotificationDetailOTOForNew(
			BCigdFinancialApprovalEmailNotificationDetailOTO aFinancialApprovalEmailNotificationDetailOTO,
			BCnPermissionLevel aFinancialApprovalEmailNotificationModificationPermissionLevel,
			BCnPermissionLevel aFinancialApprovalEmailNotificationDeletionPermissionLevel) {

		aFinancialApprovalEmailNotificationDetailOTO.setFinancialApprovalEmailNotificationId(null);
		aFinancialApprovalEmailNotificationDetailOTO.setFinancialApprovalAuthorizationGroup(null);
		aFinancialApprovalEmailNotificationDetailOTO.setMarket(createAllItemKeyValueOTO());
		aFinancialApprovalEmailNotificationDetailOTO.setMandant(createAllItemKeyValueOTO());
		aFinancialApprovalEmailNotificationDetailOTO.setFinancialApprovalCustomerCategory(createAllItemKeyValueOTO());
		aFinancialApprovalEmailNotificationDetailOTO.setFinancialApprovalCarSegment(createAllItemKeyValueOTO());
		aFinancialApprovalEmailNotificationDetailOTO.setBuyback(BCnFinancialApprovalEmailNotificationBuybackType.ALL);
		aFinancialApprovalEmailNotificationDetailOTO.setF2m(BCnFinancialApprovalEmailNotificationF2mType.ALL);
		aFinancialApprovalEmailNotificationDetailOTO.setConfidential(BCnFinancialApprovalEmailNotificationConfidentialType.ALL);
		aFinancialApprovalEmailNotificationDetailOTO.setEmail(null);
		aFinancialApprovalEmailNotificationDetailOTO.setComment(null);

		aFinancialApprovalEmailNotificationDetailOTO.setChangeTimestamp(null);

		aFinancialApprovalEmailNotificationDetailOTO.setFinancialApprovalEmailNotificationModificationPermissionLevel(
				aFinancialApprovalEmailNotificationModificationPermissionLevel);
		aFinancialApprovalEmailNotificationDetailOTO.setFinancialApprovalEmailNotificationDeletionPermissionLevel(
				aFinancialApprovalEmailNotificationDeletionPermissionLevel);

		return aFinancialApprovalEmailNotificationDetailOTO;
	}

}
