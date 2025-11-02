package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionDocumentItemOTO;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.resource.BCcDocumentTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCiPromoteActionDocumentBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCiPromoteActionDocumentDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCigdPromoteActionDocumentBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCigdPromoteActionDocumentDetailOTO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionDocumentTOHelper}
 * </p>
 * <p>
 * Description: Promote action document TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 1:50 PM
 */
@Service
public class BCcPromoteActionDocumentTOHelper extends BCcCommonTOHelper {

	@Autowired
	private BCcDocumentTOHelper documentTOHelper;

	/**
	 * Fills {@link BCiPromoteActionDocumentBrowseViewOTO}
	 *
	 * @param aPromoteActionDocumentBrowseViewOTO OTO to fill
	 * @param aData data
	 * @param aTotalCount total count
	 * @param aPromoteActionDocumentCreationPermissionLevel creation permission level
	 * @param aPromoteActionDocumentListExportPermissionLevel export permission level
	 * @return filled OTO
	 */
	public BCigdPromoteActionDocumentBrowseViewOTO fillPromoteActionDocumentBrowseViewOTO(
			BCigdPromoteActionDocumentBrowseViewOTO aPromoteActionDocumentBrowseViewOTO,
			List<BCiPromoteActionDocumentItemOTO> aData,
			Long aTotalCount,
			BCnPermissionLevel aPromoteActionDocumentCreationPermissionLevel,
			BCnPermissionLevel aPromoteActionDocumentListExportPermissionLevel) {

		fillBaseDataList(aPromoteActionDocumentBrowseViewOTO, aData, aTotalCount);
		aPromoteActionDocumentBrowseViewOTO.setDataDocumentCreationPermissionLevel(aPromoteActionDocumentCreationPermissionLevel);
		aPromoteActionDocumentBrowseViewOTO.setDataDocumentListExportPermissionLevel(aPromoteActionDocumentListExportPermissionLevel);

		return aPromoteActionDocumentBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionDocumentDetailOTO}
	 *
	 * @param aPromoteActionDocumentDetailOTO OTO to fill
	 * @param aPromoteActionDocumentEO promote action document EO
	 * @param aPromoteActionDocumentModificationPermissionLevel modification permission level
	 * @param aPromoteActionDocumentDeletionPermissionLevel deletion permission level
	 * @return filled OTO
	 */
	public BCigdPromoteActionDocumentDetailOTO fillPromoteActionDocumentDetailOTO(
			BCigdPromoteActionDocumentDetailOTO aPromoteActionDocumentDetailOTO,
			BCcPromoteActionDocumentEO aPromoteActionDocumentEO,
			BCnPermissionLevel aPromoteActionDocumentModificationPermissionLevel,
			BCnPermissionLevel aPromoteActionDocumentDeletionPermissionLevel) {

		documentTOHelper.fillDataDocumentDetailOTO(
				aPromoteActionDocumentDetailOTO,
				aPromoteActionDocumentEO,
				aPromoteActionDocumentModificationPermissionLevel,
				aPromoteActionDocumentDeletionPermissionLevel);

		BCcUserEO createUserEO = aPromoteActionDocumentEO.getCreateUser();
		String displayName = resolveDisplayName(createUserEO);
		BCcPromoteActionVersionEO promoteActionVersionEO = aPromoteActionDocumentEO.getPromoteActionVersion();
		BCcPromoteActionEO promoteActionEO = promoteActionVersionEO.getPromoteAction();
		BCigdKeyValueOTO<BCcDataId, String> promoteActionVersion = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				promoteActionVersionEO.getPromoteActionVersionId(),
				promoteActionVersionEO.getVersionNumber().toString());

		aPromoteActionDocumentDetailOTO.setChangeTimestamp(aPromoteActionDocumentEO.getChangeTimestamp());
		aPromoteActionDocumentDetailOTO.setPromoteActionId(promoteActionEO.getPromoteActionId());
		aPromoteActionDocumentDetailOTO.setPromoteActionVersion(promoteActionVersion);
		aPromoteActionDocumentDetailOTO.setCreateDate(aPromoteActionDocumentEO.getCreateDate());
		aPromoteActionDocumentDetailOTO.setCreateUserName(displayName);

		return aPromoteActionDocumentDetailOTO;
	}

	/**
	 * Fills {@link BCiPromoteActionDocumentDetailOTO}
	 *
	 * @param aPromoteActionDocumentDetailOTO TO to fill
	 * @param aSessionUser Session user
	 * @param aPromoteActionVersionEO promote action version
	 * @param aPromoteActionDocumentModificationPermissionLevel Permission level
	 * @param aPromoteActionDocumentDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdPromoteActionDocumentDetailOTO fillPromoteActionDocumentDetailOTOForNewCarDocument(
			BCigdPromoteActionDocumentDetailOTO aPromoteActionDocumentDetailOTO,
			BCiSessionUser aSessionUser,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCnPermissionLevel aPromoteActionDocumentModificationPermissionLevel,
			BCnPermissionLevel aPromoteActionDocumentDeletionPermissionLevel) {

		documentTOHelper.fillDataDocumentDetailOTOForNewDataDocument(
				aPromoteActionDocumentDetailOTO,
				aPromoteActionDocumentModificationPermissionLevel,
				aPromoteActionDocumentDeletionPermissionLevel);

		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();

		BCigdKeyValueOTO<BCcDataId, String> promoteActionVersion = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				aPromoteActionVersionEO.getPromoteActionVersionId(),
				aPromoteActionVersionEO.getVersionNumber().toString());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		aPromoteActionDocumentDetailOTO.setCreateDate(currentDate);
		aPromoteActionDocumentDetailOTO.setCreateUserName(aSessionUser.getUserDisplayName());
		aPromoteActionDocumentDetailOTO.setPromoteActionVersion(promoteActionVersion);
		aPromoteActionDocumentDetailOTO.setPromoteActionId(promoteActionEO.getPromoteActionId());

		return aPromoteActionDocumentDetailOTO;
	}

}
