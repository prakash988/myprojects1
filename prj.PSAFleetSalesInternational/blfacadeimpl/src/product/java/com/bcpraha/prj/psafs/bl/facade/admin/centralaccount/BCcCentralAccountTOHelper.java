package com.bcpraha.prj.psafs.bl.facade.admin.centralaccount;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.to.admin.centralaccount.BCiCentralAccountItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCiCentralAccountRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCigdCentralAccountBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCigdCentralAccountDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount.BCigdCentralAccountRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountProtocolSalesTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcCentralAccountTOHelper}
 * </p>
 * <p>
 * Description: Central account TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.07.2024 12:54
 */
@Service
public class BCcCentralAccountTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills central account browse view OTO
	 *
	 * @param aCentralAccountBrowseViewOTO browse view OTO to fill
	 * @param aDataList item list
	 * @param aItemCount item count
	 * @param aCentralAccountCreationPermissionLevel list permission level
	 * @param aCentralAccountExportListPermissionLevel list permission level
	 * @return filled browse view OTO
	 */
	public BCigdCentralAccountBrowseViewOTO fillCentralAccountBrowseViewOTO(
			BCigdCentralAccountBrowseViewOTO aCentralAccountBrowseViewOTO,
			List<BCiCentralAccountItemOTO> aDataList,
			Long aItemCount,
			BCnPermissionLevel aCentralAccountCreationPermissionLevel,
			BCnPermissionLevel aCentralAccountExportListPermissionLevel) {
		aCentralAccountBrowseViewOTO.setData(aDataList);
		aCentralAccountBrowseViewOTO.setTotalCount(aItemCount);

		aCentralAccountBrowseViewOTO.setCentralAccountCreationPermissionLevel(aCentralAccountCreationPermissionLevel);
		aCentralAccountBrowseViewOTO.setCentralAccountExportListPermissionLevel(aCentralAccountExportListPermissionLevel);

		return aCentralAccountBrowseViewOTO;
	}

	/**
	 * Fills central account detail oto
	 *
	 * @param aCentralAccountDetailOTO central account detail oto
	 * @param aCentralAccountEO central account EO
	 * @param aAvailableProtocolSalesTypeList available protocol sales type list
	 * @param aCentralAccountModificationPermissionLevel permission level
	 * @param aCentralAccountDeletionPermissionLevel permission level
	 * @param aCentralAccountMarketFieldPermissionLevel permission level
	 * @param aCentralAccountMandantFieldPermissionLevel permission level
	 * @return filled central account detail oto
	 */
	public BCigdCentralAccountDetailOTO fillCentralAccountDetailOTO(
			BCigdCentralAccountDetailOTO aCentralAccountDetailOTO,
			BCcCentralAccountEO aCentralAccountEO,
			List<BCnProtocolSalesType> aAvailableProtocolSalesTypeList,
			BCnPermissionLevel aCentralAccountModificationPermissionLevel,
			BCnPermissionLevel aCentralAccountDeletionPermissionLevel,
			BCnPermissionLevel aCentralAccountMarketFieldPermissionLevel,
			BCnPermissionLevel aCentralAccountMandantFieldPermissionLevel) {

		aCentralAccountDetailOTO.setCentralAccountId(aCentralAccountEO.getCentralAccountId());

		fillMarketMandantContextAwareOTO(
				aCentralAccountDetailOTO,
				aCentralAccountEO,
				aCentralAccountMarketFieldPermissionLevel,
				aCentralAccountMandantFieldPermissionLevel);

		aCentralAccountDetailOTO.setRrdiNumber(aCentralAccountEO.getRrdiNumber());
		aCentralAccountDetailOTO.setWebdacNumber(aCentralAccountEO.getWebdacNumber());
		aCentralAccountDetailOTO.setAccountName(aCentralAccountEO.getAccountName());

		aCentralAccountDetailOTO.setChangeTimestamp(aCentralAccountEO.getChangeTimestamp());

		List<BCnProtocolSalesType> protocolSalesTypes = aCentralAccountEO.getCentralAccountProtocolSalesTypeCollection().stream()
				.map(BCcCentralAccountProtocolSalesTypeEO::getProtocolSalesType)
				.collect(Collectors.toList());

		aCentralAccountDetailOTO.setProtocolSalesTypeList(protocolSalesTypes);
		aCentralAccountDetailOTO.setAvailableProtocolSalesTypeList(aAvailableProtocolSalesTypeList);

		aCentralAccountDetailOTO.setCentralAccountModificationPermissionLevel(aCentralAccountModificationPermissionLevel);
		aCentralAccountDetailOTO.setCentralAccountDeletionPermissionLevel(aCentralAccountDeletionPermissionLevel);

		return aCentralAccountDetailOTO;
	}

	/**
	 * Fills central account detail oto
	 *
	 * @param aCentralAccountDetailOTO central account detail oto
	 * @param aMarketEO marketEO
	 * @param aMandantEO mandantEO
	 * @param aProtocolSalesTypeList list
	 * @param aAvailableProtocolSalesTypeList list
	 * @param aCentralAccountModificationPermissionLevel permission level
	 * @param aCentralAccountDeletionPermissionLevel permission level
	 * @param aCentralAccountMarketFieldPermissionLevel permission level
	 * @param aCentralAccountMandantFieldPermissionLevel permission level
	 * @return filled central account detail oto
	 */
	public BCigdCentralAccountDetailOTO fillCentralAccountDetailOTOForNew(
			BCigdCentralAccountDetailOTO aCentralAccountDetailOTO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			List<BCnProtocolSalesType> aProtocolSalesTypeList,
			List<BCnProtocolSalesType> aAvailableProtocolSalesTypeList,
			BCnPermissionLevel aCentralAccountModificationPermissionLevel,
			BCnPermissionLevel aCentralAccountDeletionPermissionLevel,
			BCnPermissionLevel aCentralAccountMarketFieldPermissionLevel,
			BCnPermissionLevel aCentralAccountMandantFieldPermissionLevel
	) {

		aCentralAccountDetailOTO.setCentralAccountId(null);

		fillMarketMandantContextAwareOTO(
				aCentralAccountDetailOTO,
				aMarketEO,
				aMandantEO,
				aCentralAccountMarketFieldPermissionLevel,
				aCentralAccountMandantFieldPermissionLevel);

		aCentralAccountDetailOTO.setRrdiNumber(null);
		aCentralAccountDetailOTO.setWebdacNumber(null);
		aCentralAccountDetailOTO.setAccountName(null);

		aCentralAccountDetailOTO.setChangeTimestamp(null);

		aCentralAccountDetailOTO.setProtocolSalesTypeList(aProtocolSalesTypeList);
		aCentralAccountDetailOTO.setAvailableProtocolSalesTypeList(aAvailableProtocolSalesTypeList);

		aCentralAccountDetailOTO.setCentralAccountModificationPermissionLevel(aCentralAccountModificationPermissionLevel);
		aCentralAccountDetailOTO.setCentralAccountDeletionPermissionLevel(aCentralAccountDeletionPermissionLevel);

		return aCentralAccountDetailOTO;
	}

	/**
	 * Fills central account rrdi number key value OTO
	 *
	 * @param aCentralAccountRrdiNumberKeyValueOTO key value OTO
	 * @param aRrdiNumber rrdi number
	 * @param aText text
	 * @param aWebDacNumber webdac number
	 * @param aAccountName account name
	 * @param aIsRrdiNumberUsed is rrdi number used
	 * @return central account rrdi number key value OTO
	 */
	public BCiCentralAccountRrdiNumberKeyValueOTO fillCentralAccountRrdiNumberKeyValueOTO(
			BCigdCentralAccountRrdiNumberKeyValueOTO aCentralAccountRrdiNumberKeyValueOTO,
			String aRrdiNumber,
			String aText,
			String aWebDacNumber,
			String aAccountName,
			Boolean aIsRrdiNumberUsed) {

		fillKeyValueOTO(aCentralAccountRrdiNumberKeyValueOTO, aRrdiNumber, aText);

		aCentralAccountRrdiNumberKeyValueOTO.setRrdiNumberUsed(aIsRrdiNumberUsed);
		aCentralAccountRrdiNumberKeyValueOTO.setWebdacNumber(aWebDacNumber);
		aCentralAccountRrdiNumberKeyValueOTO.setAccountName(aAccountName);

		return aCentralAccountRrdiNumberKeyValueOTO;
	}
}
