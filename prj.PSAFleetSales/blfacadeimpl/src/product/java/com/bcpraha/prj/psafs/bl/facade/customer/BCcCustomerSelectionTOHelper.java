package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSelectionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSelectionMemberItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionFilterStatisticOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionMemberBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCigdCustomerSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCigdCustomerSelectionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCigdCustomerSelectionFilterStatisticOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCigdCustomerSelectionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCigdCustomerSelectionMemberBrowseViewOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSelectionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCustomerSelectionTOHelper}
 * </p>
 * <p>
 * Description: Customer selection TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 14.8.2013 9:23:58
 */
@Service
public class BCcCustomerSelectionTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiCustomerSelectionBrowseViewOTO}
	 *
	 * @param aCustomerSelectionBrowseViewOTO customer selection browse view OTO
	 * @param aCustomerSelectionItemList customer selection browse data
	 * @param aCustomerSelectionItemCount total count
	 * @param aCustomerSelectionCreationPermissionLevel customer selection creation permission level
	 * @param aCustomerSelectionListExportPermissionLevel customer selection list export permission
	 * 		level
	 * @return filled customer selection OTO
	 */
	public BCigdCustomerSelectionBrowseViewOTO fillCustomerSelectionBrowseViewOTO(
			BCigdCustomerSelectionBrowseViewOTO aCustomerSelectionBrowseViewOTO,
			List<BCiCustomerSelectionItemOTO> aCustomerSelectionItemList,
			Long aCustomerSelectionItemCount, BCnPermissionLevel aCustomerSelectionCreationPermissionLevel,
			BCnPermissionLevel aCustomerSelectionListExportPermissionLevel) {

		fillBaseDataList(aCustomerSelectionBrowseViewOTO, aCustomerSelectionItemList, aCustomerSelectionItemCount);

		aCustomerSelectionBrowseViewOTO.setCustomerSelectionCreationPermissionLevel(aCustomerSelectionCreationPermissionLevel);
		aCustomerSelectionBrowseViewOTO.setCustomerSelectionListExportPermissionLevel(aCustomerSelectionListExportPermissionLevel);

		return aCustomerSelectionBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerSelectionItemOTO}
	 *
	 * @param aCustomerSelectionInfoOTO TO to fill
	 * @param aCustomerSelectionEO Source data
	 * @return Filled TO
	 */
	public BCigdCustomerSelectionInfoOTO fillCustomerSelectionInfoOTO(
			BCigdCustomerSelectionInfoOTO aCustomerSelectionInfoOTO,
			BCcCustomerSelectionEO aCustomerSelectionEO) {

		aCustomerSelectionInfoOTO.setCustomerSelectionId(aCustomerSelectionEO.getCustomerSelectionId());
		aCustomerSelectionInfoOTO.setCustomerSelectionName(aCustomerSelectionEO.getCustomerSelectionName());

		return aCustomerSelectionInfoOTO;
	}

	/**
	 * Fills {@link BCiCustomerSelectionDetailOTO}
	 *
	 * @param aCustomerSelectionDetailOTO TO to fill
	 * @param aCustomerSelectionEO Source data
	 * @param aCreatedByUserEO created by user EO
	 * @param aChangedByUserEO changed by user EO
	 * @param aCustomerCount The number of selected customers
	 * @param aCustomerPersonCount The number of selected customer persons
	 * @param aCustomerSelectionModificationPermissionLevel Permission level
	 * @param aCustomerSelectionDeletionPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdCustomerSelectionDetailOTO fillCustomerSelectionDetailOTO(
			BCigdCustomerSelectionDetailOTO aCustomerSelectionDetailOTO,
			BCcCustomerSelectionEO aCustomerSelectionEO,
			BCcUserEO aCreatedByUserEO,
			BCcUserEO aChangedByUserEO,
			Integer aCustomerCount,
			Integer aCustomerPersonCount,
			BCnPermissionLevel aCustomerSelectionModificationPermissionLevel,
			BCnPermissionLevel aCustomerSelectionDeletionPermissionLevel) {

		fillCustomerSelectionInfoOTO(aCustomerSelectionDetailOTO, aCustomerSelectionEO);

		aCustomerSelectionDetailOTO.setCustomerCount(aCustomerCount);
		aCustomerSelectionDetailOTO.setCustomerPersonCount(aCustomerPersonCount);

		aCustomerSelectionDetailOTO.setCreatedByUserName(resolveDisplayName(aCreatedByUserEO));
		aCustomerSelectionDetailOTO.setCreatedAt(aCustomerSelectionEO.getCreateDate());
		aCustomerSelectionDetailOTO.setChangedByUserName(resolveDisplayName(aChangedByUserEO));
		aCustomerSelectionDetailOTO.setChangedAt(aCustomerSelectionEO.getChangeDate());
		aCustomerSelectionDetailOTO.setExportedByUserName(resolveDisplayName(aCustomerSelectionEO.getExportedBy()));
		aCustomerSelectionDetailOTO.setExportedAt(aCustomerSelectionEO.getExportedAt());

		aCustomerSelectionDetailOTO.setChangeTimestamp(aCustomerSelectionEO.getChangeTimestamp());

		aCustomerSelectionDetailOTO.setCustomerSelectionModificationPermissionLevel(aCustomerSelectionModificationPermissionLevel);
		aCustomerSelectionDetailOTO.setCustomerSelectionDeletionPermissionLevel(aCustomerSelectionDeletionPermissionLevel);

		return aCustomerSelectionDetailOTO;
	}

	/**
	 * Fills {@link BCiCustomerSelectionMemberBrowseViewOTO}
	 *
	 * @param aCustomerSelectionMemberBrowseViewOTO customer selection member browse view OTO
	 * @param aCustomerSelectionMemberItemList customer selection item list
	 * @param aCustomerSelectionItemCount item count
	 * @param aAddMemberPermissionLevel Permission level
	 * @param aAddMembersPermissionLevel Permission level
	 * @param aRemoveMemberPermissionLevel Permission level
	 * @param aRemoveMembersPermissionLevel Permission level
	 * @param aRemoveAllMembersPermissionLevel Permission level
	 * @param aCustomerSelectionMemberListExportPermissionLevel customer selection list export
	 * 		permission level
	 * @return filled customer selection member OTO
	 */
	public BCigdCustomerSelectionMemberBrowseViewOTO fillCustomerSelectionMemberBrowseViewOTO(
			BCigdCustomerSelectionMemberBrowseViewOTO aCustomerSelectionMemberBrowseViewOTO,
			List<BCiCustomerSelectionMemberItemOTO> aCustomerSelectionMemberItemList,
			Long aCustomerSelectionItemCount,
			BCnPermissionLevel aAddMemberPermissionLevel,
			BCnPermissionLevel aAddMembersPermissionLevel,
			BCnPermissionLevel aRemoveMemberPermissionLevel,
			BCnPermissionLevel aRemoveMembersPermissionLevel,
			BCnPermissionLevel aRemoveAllMembersPermissionLevel,
			BCnPermissionLevel aCustomerSelectionMemberListExportPermissionLevel) {

		fillBaseDataList(aCustomerSelectionMemberBrowseViewOTO, aCustomerSelectionMemberItemList, aCustomerSelectionItemCount);

		aCustomerSelectionMemberBrowseViewOTO.setAddMemberPermissionLevel(aAddMemberPermissionLevel);
		aCustomerSelectionMemberBrowseViewOTO.setAddMembersPermissionLevel(aAddMembersPermissionLevel);
		aCustomerSelectionMemberBrowseViewOTO.setRemoveMemberPermissionLevel(aRemoveMemberPermissionLevel);
		aCustomerSelectionMemberBrowseViewOTO.setRemoveMembersPermissionLevel(aRemoveMembersPermissionLevel);
		aCustomerSelectionMemberBrowseViewOTO.setRemoveAllMembersPermissionLevel(aRemoveAllMembersPermissionLevel);
		aCustomerSelectionMemberBrowseViewOTO.setCustomerSelectionMemberListExportPermissionLevel(
				aCustomerSelectionMemberListExportPermissionLevel);

		return aCustomerSelectionMemberBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiCustomerSelectionFilterStatisticOTO}
	 *
	 * @param aCustomerSelectionFilterStatisticOTO TO to fill
	 * @param aTotalCount total number of all dealers
	 * @param aAlreadySelectedCount number of already selected members in the customer selection
	 * @param aFilteredCount number of members which fulfill the current filter criteria
	 * @param aNewSelectedCount number of selected members if the current filter criteria is applied
	 * @return Filled TO
	 */
	public BCigdCustomerSelectionFilterStatisticOTO fillCustomerSelectionFilterStatisticOTO(
			BCigdCustomerSelectionFilterStatisticOTO aCustomerSelectionFilterStatisticOTO,
			Integer aTotalCount,
			Integer aAlreadySelectedCount,
			Integer aFilteredCount,
			Integer aNewSelectedCount) {

		aCustomerSelectionFilterStatisticOTO.setTotalCount(aTotalCount);
		aCustomerSelectionFilterStatisticOTO.setAlreadySelectedCount(aAlreadySelectedCount);
		aCustomerSelectionFilterStatisticOTO.setFilteredCount(aFilteredCount);
		aCustomerSelectionFilterStatisticOTO.setNewSelectedCount(aNewSelectedCount);

		return aCustomerSelectionFilterStatisticOTO;
	}

}
