package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.resource.BCcDocumentTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiUserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdKamDistrictAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdOwnerAssignmentFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdSystemMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdUserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnOwnerAssignmentFilterType;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCiKamSalesAreaReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCiKamSalesAreaReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCigdKamSalesAreaReportDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.report.BCigdKamSalesAreaReportItemOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcSystemTOHelper}
 * </p>
 * <p>
 * Description: System TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 78 $
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcSystemTOHelper extends BCcCommonTOHelper {

	@Autowired
	private BCcDocumentTOHelper documentTOHelper;

	/**
	 * Fills (common) area assigment
	 *
	 * @param aAreaAssigmentOTO TO to fill
	 * @param aAreaId the identifier of the area
	 * @param aAreaName the name of the area
	 * @param aUserEO user EO
	 * @param aUserRole user role
	 * @return filled TO
	 */
	public BCigdAreaAssigmentOTO fillAreaAssigmentOTO(
			BCigdAreaAssigmentOTO aAreaAssigmentOTO,
			BCcDataId aAreaId,
			String aAreaName,
			BCcUserEO aUserEO,
			BCnUserRole aUserRole) {

		String displayName = resolveDisplayName(aUserEO, aUserRole);

		fillKeyValueOTO(aAreaAssigmentOTO, aAreaId, aAreaName);

		aAreaAssigmentOTO.setResponsibleUserId(aUserEO != null ? aUserEO.getUserId() : null);
		aAreaAssigmentOTO.setResponsibleUserName(displayName);

		return aAreaAssigmentOTO;
	}

	/**
	 * Fills sale area assigment
	 *
	 * @param aSalesAreaAssigmentOTO TO to fill
	 * @param aSalesAreaEO sales area
	 * @param aUserEO user EO
	 * @param aUserRole user role
	 * @return filled TO
	 */
	public BCigdSalesAreaAssigmentOTO fillSalesAreaAssigmentOTO(
			BCigdSalesAreaAssigmentOTO aSalesAreaAssigmentOTO,
			BCcSalesAreaEO aSalesAreaEO,
			BCcUserEO aUserEO,
			BCnUserRole aUserRole) {

		fillAreaAssigmentOTO(
				aSalesAreaAssigmentOTO,
				aSalesAreaEO.getSalesAreaId(),
				resolveSalesAreaName(aSalesAreaEO, true),
				aUserEO,
				aUserRole);
		aSalesAreaAssigmentOTO.setSalesAreaType(aSalesAreaEO.getSalesAreaType());

		return aSalesAreaAssigmentOTO;
	}

	/**
	 * Fills sale area assigment
	 *
	 * @param aKamDistrictAssigmentOTO TO to fill
	 * @param aKamDistrictEO kam district
	 * @param aUserEO user EO
	 * @param aUserRole user role
	 * @return filled TO
	 */
	public BCigdKamDistrictAssigmentOTO fillKamDistrictAssigmentOTO(
			BCigdKamDistrictAssigmentOTO aKamDistrictAssigmentOTO,
			BCcKamDistrictEO aKamDistrictEO,
			BCcUserEO aUserEO,
			BCnUserRole aUserRole) {

		fillAreaAssigmentOTO(
				aKamDistrictAssigmentOTO,
				aKamDistrictEO.getKamDistrictId(),
				aKamDistrictEO.getKamDistrictName(),
				aUserEO,
				aUserRole);

		return aKamDistrictAssigmentOTO;
	}

	/**
	 * Fills {@link BCiOwnerAssignmentFilterOTO}
	 *
	 * @param aOwnerAssignmentFilterOTO TO to fill
	 * @param aOwnerAssignmentFilterType filter type
	 * @param aOwnerUserOTO owner user OTO
	 * @param aOwnerAreaOTO owner area OTO
	 * @param aOwnerUserFiledPermissionLevel permission level
	 * @param aOwnerAreaFieldPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdOwnerAssignmentFilterOTO fillOwnerAssignmentFilterOTO(
			BCigdOwnerAssignmentFilterOTO aOwnerAssignmentFilterOTO,
			BCnOwnerAssignmentFilterType aOwnerAssignmentFilterType,
			BCiKeyValueOTO<BCcDataId, String> aOwnerUserOTO,
			BCiKeyValueOTO<BCcDataId, String> aOwnerAreaOTO,
			BCnPermissionLevel aOwnerUserFiledPermissionLevel,
			BCnPermissionLevel aOwnerAreaFieldPermissionLevel) {

		aOwnerAssignmentFilterOTO.setFilterType(aOwnerAssignmentFilterType);
		aOwnerAssignmentFilterOTO.setOwnerUser(aOwnerUserOTO);
		aOwnerAssignmentFilterOTO.setOwnerArea(aOwnerAreaOTO);
		aOwnerAssignmentFilterOTO.setOwnerUserFiledPermissionLevel(aOwnerUserFiledPermissionLevel);
		aOwnerAssignmentFilterOTO.setOwnerAreaFieldPermissionLevel(aOwnerAreaFieldPermissionLevel);

		return aOwnerAssignmentFilterOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aOwnerKeyValueOTO TO to fill
	 * @param aKamDistrictEO kam district EO
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillOwnerAreaKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aOwnerKeyValueOTO,
			BCcKamDistrictEO aKamDistrictEO) {
		fillLibraryItemOTO(aOwnerKeyValueOTO, aKamDistrictEO);

		return aOwnerKeyValueOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aOwnerKeyValueOTO TO to fill
	 * @param aSalesAreaEO sales area EO
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillOwnerAreaKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aOwnerKeyValueOTO,
			BCcSalesAreaEO aSalesAreaEO) {

		BCnMandant mandant = aSalesAreaEO.getMandant().getMandant();
		String text = resolveSalesAreaName(aSalesAreaEO, false) + " (" + mandant.getItemCode() + ")";
		fillKeyValueOTO(aOwnerKeyValueOTO, aSalesAreaEO.getSalesAreaId(), text);

		return aOwnerKeyValueOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aSalesAreaKeyValueOTO TO to fill
	 * @param aSalesAreaEO sales area EO
	 * @return filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillSalesAreaKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aSalesAreaKeyValueOTO,
			BCcSalesAreaEO aSalesAreaEO) {

		fillKeyValueOTO(aSalesAreaKeyValueOTO, aSalesAreaEO.getSalesAreaId(), resolveSalesAreaName(aSalesAreaEO, false));

		return aSalesAreaKeyValueOTO;
	}

	/**
	 * Fills {@link BCiUserKeyValueOTO}
	 *
	 * @param aUserKeyValueOTO TO to fill
	 * @param aUserEO User EO
	 * @param aUserRole User role
	 * @param aIncludeUserRole Indicates whether the user role is part of the display name
	 * @return Filled TO
	 */
	public BCigdUserKeyValueOTO fillUserKeyValueOTO(
			BCigdUserKeyValueOTO aUserKeyValueOTO,
			BCcUserEO aUserEO,
			BCnUserRole aUserRole,
			boolean aIncludeUserRole) {

		String displayName = resolveDisplayName(aUserEO);
		displayName = displayName + " (" + BCsLocalizator.getText(aUserRole.getLocalizationKey()) + ")";

		fillKeyValueOTO(aUserKeyValueOTO, aUserEO.getUserId(), displayName);

		aUserKeyValueOTO.setFirstName(aUserEO.getFirstName());
		aUserKeyValueOTO.setLastName(aUserEO.getLastName());
		aUserKeyValueOTO.setUserRole(aUserRole);

		return aUserKeyValueOTO;
	}

	/**
	 * Fills {@link BCiFinancingTypeOTO}
	 *
	 * @param aFinancingTypeOTO TO to fill
	 * @param aFinancingTypeEO Source data
	 * @return filled TO
	 */
	public BCigdFinancingTypeOTO fillFinancingTypeOTO(BCigdFinancingTypeOTO aFinancingTypeOTO, BCcFinancingTypeEO aFinancingTypeEO) {

		fillKeyValueOTO(aFinancingTypeOTO, aFinancingTypeEO.getFinancingTypeId(), aFinancingTypeEO.getFinancingTypeName());
		aFinancingTypeOTO.setCash(false);
		aFinancingTypeOTO.setLeasing(false);

		return aFinancingTypeOTO;
	}

	/**
	 * Fills {@link BCiSystemMessageOTO}
	 *
	 * @param aSystemMessageOTO TO to fill
	 * @param aSystemMessageEO Source data
	 * @return Filled TO
	 */
	public BCigdSystemMessageOTO fillSystemMessageOTO(BCigdSystemMessageOTO aSystemMessageOTO, BCcSystemMessageEO aSystemMessageEO) {

		aSystemMessageOTO.setSystemMessageId(aSystemMessageEO.getSystemMessageId());
		aSystemMessageOTO.setSystemMessageCode(aSystemMessageEO.getSystemMessageCode());
		aSystemMessageOTO.setSystemMessageType(aSystemMessageEO.getSystemMessageType());

		return aSystemMessageOTO;
	}

	/**
	 * Fills {@link BCiKamSalesAreaReportItemOTO}
	 *
	 * @param aKamSalesAreaReportItemOTO TO to fill
	 * @param aZipAssignmentRule zip assignment list
	 * @param aKamDistrictEO kam district EO
	 * @return Filled TO
	 */
	public BCigdKamSalesAreaReportItemOTO fillKamSalesAreaReportItemOTO(
			BCigdKamSalesAreaReportItemOTO aKamSalesAreaReportItemOTO,
			String aZipAssignmentRule,
			BCcKamDistrictEO aKamDistrictEO) {

		aKamSalesAreaReportItemOTO.setSalesAreaName(aKamDistrictEO.getKamDistrictName());
		aKamSalesAreaReportItemOTO.setZipAssignmentRule(aZipAssignmentRule);

		return aKamSalesAreaReportItemOTO;
	}

	/**
	 * Fills {@link BCiKamSalesAreaReportDataOTO}
	 *
	 * @param aKamSalesAreaReportDataOTO TO to fill
	 * @param aKamSalesAreaList kam sales area
	 * @param aCurrentDate current date
	 * @return Filled TO
	 */
	public BCigdKamSalesAreaReportDataOTO fillKamSalesAreaReportDataOTO(
			BCigdKamSalesAreaReportDataOTO aKamSalesAreaReportDataOTO,
			List<BCiKamSalesAreaReportItemOTO> aKamSalesAreaList,
			Date aCurrentDate) {

		aKamSalesAreaReportDataOTO.setMandantCode(BCnMandant.PEUGEOT.getItemCode());
		aKamSalesAreaReportDataOTO.setSalesAreaList(aKamSalesAreaList);
		aKamSalesAreaReportDataOTO.setCurrentDate(aCurrentDate);

		return aKamSalesAreaReportDataOTO;
	}

}
