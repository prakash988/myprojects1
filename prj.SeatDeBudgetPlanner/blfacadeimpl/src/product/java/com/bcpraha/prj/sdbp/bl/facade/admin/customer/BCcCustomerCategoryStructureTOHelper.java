package com.bcpraha.prj.sdbp.bl.facade.admin.customer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiEffectiveCustomerCategoryStructureInfo;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryIncentiveType;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCcgdCustomerCategoryStructureItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCiCustomerCategoryStructureItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryKpiDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryStructureBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryStructureDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryStructureMemberDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryStructureMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryStructureMemberModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerCategoryStructurePlanningLevelTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdCustomerClusterDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCcgdProcessingTypeDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryKpiDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerCategoryStructureMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiCustomerClusterDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCiProcessingTypeDescriptionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCigdCustomerCategoryStructureMemberItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.customer.BCigdCustomerCategoryStructurePlanningLevelTreeItemOTO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryKpiEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerClusterEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcProcessingTypeEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryStructureTOHelper}
 * </p>
 * <p>
 * Description: Customer category structure TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/27/2023 2:10 PM
 */
@Service
public class BCcCustomerCategoryStructureTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills customer category structure browse view OTO
	 *
	 * @param aCustomerCategoryStructureBrowseViewOTO customer category structure browse view OTO
	 * @param aCustomerCategoryStructureItemList customer category structure item list
	 * @param aCustomerCategoryStructureItemCount customer category structure item count
	 * @param aCustomerCategoryStructureExportPermissionLevel customer category structure export permission level
	 * @return filled customer category structure browse view OTO
	 */
	public BCiCustomerCategoryStructureBrowseViewOTO fillCustomerCategoryStructureBrowseViewOTO(
			BCcgdCustomerCategoryStructureBrowseViewOTO aCustomerCategoryStructureBrowseViewOTO,
			List<BCiCustomerCategoryStructureItemOTO> aCustomerCategoryStructureItemList,
			Long aCustomerCategoryStructureItemCount,
			BCnPermissionLevel aCustomerCategoryStructureExportPermissionLevel) {

		aCustomerCategoryStructureBrowseViewOTO.setData(aCustomerCategoryStructureItemList);
		aCustomerCategoryStructureBrowseViewOTO.setTotalCount(aCustomerCategoryStructureItemCount);
		aCustomerCategoryStructureBrowseViewOTO.setCustomerCategoryStructureExportPermissionLevel(
				aCustomerCategoryStructureExportPermissionLevel);

		return aCustomerCategoryStructureBrowseViewOTO;
	}

	/**
	 * Fills customer category structure detail OTO
	 *
	 * @param aCustomerCategoryStructureDetailOTO customer category structure detail OTO to fill
	 * @param aCustomerCategoryStructureEO customer category structure EO
	 * @param aCustomerCategoryKpiDescriptionList customer category group description list
	 * @param aProcessingTypeDescriptionList processing type description list
	 * @param aCustomerCategoryStructureItemList customer category structure item list
	 * @param aCustomerCategoryStructureCopyingPermissionLevel customer category structure copying permission level
	 * @param aCustomerCategoryStructureModificationPermissionLevel customer category structure modification permission level
	 * @param aCustomerCategoryStructureDeletionPermissionLevel customer category structure deletion permission level
	 * @param aCustomerCategoryStructurePlanningLevelModificationPermissionLevel customer category structure planning level modification permission level
	 * @return filled customer category structure detail OTO
	 */
	public BCiCustomerCategoryStructureDetailOTO fillCustomerCategoryStructureDetailOTO(
			BCcgdCustomerCategoryStructureDetailOTO aCustomerCategoryStructureDetailOTO,
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			List<BCiCustomerCategoryKpiDescriptionOTO> aCustomerCategoryKpiDescriptionList,
			List<BCiProcessingTypeDescriptionOTO> aProcessingTypeDescriptionList,
			List<BCiCustomerCategoryStructureMemberItemOTO> aCustomerCategoryStructureItemList,
			BCnPermissionLevel aCustomerCategoryStructureCopyingPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureModificationPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureDeletionPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructurePlanningLevelModificationPermissionLevel) {

		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructureId(aCustomerCategoryStructureEO.getCustomerCategoryStructureId());
		aCustomerCategoryStructureDetailOTO.setTransactionId(null);
		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructureState(aCustomerCategoryStructureEO.getCustomerCategoryStructureState());
		aCustomerCategoryStructureDetailOTO.setCustomerStructureName(aCustomerCategoryStructureEO.getCustomerCategoryStructureName());
		aCustomerCategoryStructureDetailOTO.setCustomerStructureVersion(aCustomerCategoryStructureEO.getCustomerCategoryStructureVersion());
		aCustomerCategoryStructureDetailOTO.setCustomerCategoryKpiDescriptionList(aCustomerCategoryKpiDescriptionList);
		aCustomerCategoryStructureDetailOTO.setProcessingTypeDescriptionList(aProcessingTypeDescriptionList);
		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructureMemberList(aCustomerCategoryStructureItemList);

		aCustomerCategoryStructureDetailOTO.setChangeTimestamp(aCustomerCategoryStructureEO.getChangeTimestamp());

		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructureCopyingPermissionLevel(aCustomerCategoryStructureCopyingPermissionLevel);
		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructureModificationPermissionLevel(
				aCustomerCategoryStructureModificationPermissionLevel);
		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructureDeletionPermissionLevel(
				aCustomerCategoryStructureDeletionPermissionLevel);
		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructurePlanningLevelModificationPermissionLevel(
				aCustomerCategoryStructurePlanningLevelModificationPermissionLevel);

		return aCustomerCategoryStructureDetailOTO;

	}

	/**
	 * Fills customer category structure detail OTO
	 *
	 * @param aCustomerCategoryStructureDetailOTO customer category structure detail OTO to fill
	 * @param aTransactionEO transaction EO
	 * @param aCustomerCategoryKpiDescriptionList customer category group description list
	 * @param aProcessingTypeDescriptionList processing type description list
	 * @param aCustomerCategoryStructureItemList customer category structure item list
	 * @param aCustomerCategoryStructureCopyingPermissionLevel customer category structure copying permission level
	 * @param aCustomerCategoryStructureModificationPermissionLevel customer category structure modification permission level
	 * @param aCustomerCategoryStructureDeletionPermissionLevel customer category structure deletion permission level
	 * @param aCustomerCategoryStructurePlanningLevelModificationPermissionLevel customer category structure planning level modification permission level
	 * @return filled customer category structure detail OTO
	 */
	public BCiCustomerCategoryStructureDetailOTO fillCustomerCategoryStructureDetailOTOForNew(
			BCcgdCustomerCategoryStructureDetailOTO aCustomerCategoryStructureDetailOTO,
			BCcTransactionEO aTransactionEO,
			List<BCiCustomerCategoryKpiDescriptionOTO> aCustomerCategoryKpiDescriptionList,
			List<BCiProcessingTypeDescriptionOTO> aProcessingTypeDescriptionList,
			List<BCiCustomerCategoryStructureMemberItemOTO> aCustomerCategoryStructureItemList,
			BCnPermissionLevel aCustomerCategoryStructureCopyingPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureModificationPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureDeletionPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructurePlanningLevelModificationPermissionLevel) {

		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructureId(null);
		aCustomerCategoryStructureDetailOTO.setTransactionId(aTransactionEO.getTransactionId());
		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructureState(BCnCustomerCategoryStructureState.IN_PROCESS);
		aCustomerCategoryStructureDetailOTO.setCustomerStructureName(null);
		aCustomerCategoryStructureDetailOTO.setCustomerStructureVersion(null);
		aCustomerCategoryStructureDetailOTO.setCustomerCategoryKpiDescriptionList(aCustomerCategoryKpiDescriptionList);
		aCustomerCategoryStructureDetailOTO.setProcessingTypeDescriptionList(aProcessingTypeDescriptionList);
		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructureMemberList(aCustomerCategoryStructureItemList);

		aCustomerCategoryStructureDetailOTO.setChangeTimestamp(null);

		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructureCopyingPermissionLevel(aCustomerCategoryStructureCopyingPermissionLevel);
		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructureModificationPermissionLevel(
				aCustomerCategoryStructureModificationPermissionLevel);
		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructureDeletionPermissionLevel(
				aCustomerCategoryStructureDeletionPermissionLevel);
		aCustomerCategoryStructureDetailOTO.setCustomerCategoryStructurePlanningLevelModificationPermissionLevel(
				aCustomerCategoryStructurePlanningLevelModificationPermissionLevel);

		return aCustomerCategoryStructureDetailOTO;
	}

	/**
	 * Fills Customer Category Structure Item
	 *
	 * @param aCustomerCategoryStructureItemOTO Customer Category Structure Item OTO
	 * @param aCustomerCategoryStructureEO customer category structure EO
	 * @return Filled Customer Category Structure Item
	 */
	public BCcgdCustomerCategoryStructureItemOTO fillCustomerCategoryStructureItemOTO(
			BCcgdCustomerCategoryStructureItemOTO aCustomerCategoryStructureItemOTO,
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO
	) {
		aCustomerCategoryStructureItemOTO.setCustomerCategoryStructureId(aCustomerCategoryStructureEO.getCustomerCategoryStructureId());
		aCustomerCategoryStructureItemOTO.setCustomerCategoryStructureCode(aCustomerCategoryStructureEO.getCustomerCategoryStructureCode());
		aCustomerCategoryStructureItemOTO.setCustomerCategoryStructureName(aCustomerCategoryStructureEO.getCustomerCategoryStructureName());

		return aCustomerCategoryStructureItemOTO;
	}

	/**
	 * Fills Customer Category Structure Item
	 *
	 * @param aCustomerCategoryStructureItemOTO Customer Category Structure Item OTO
	 * @param aEffectiveCustomerCategoryStructureInfo Effective Customer Category Structure Info
	 * @param aSortOrder sort order
	 * @param aCustomerCategoryStructureState customer category structure state
	 * @return Filled Customer Category Structure Item
	 */
	public BCiCustomerCategoryStructureItemOTO fillCustomerCategoryStructureItemOTO(
			BCcgdCustomerCategoryStructureItemOTO aCustomerCategoryStructureItemOTO,
			BCiEffectiveCustomerCategoryStructureInfo aEffectiveCustomerCategoryStructureInfo,
			Integer aSortOrder,
			BCnCustomerCategoryStructureState aCustomerCategoryStructureState
	) {
		aCustomerCategoryStructureItemOTO.setCustomerCategoryStructureState(aCustomerCategoryStructureState);
		aCustomerCategoryStructureItemOTO.setActive(aEffectiveCustomerCategoryStructureInfo.isActive());
		aCustomerCategoryStructureItemOTO.setValidSince(aEffectiveCustomerCategoryStructureInfo.getValidSince());
		aCustomerCategoryStructureItemOTO.setValidUntil(aEffectiveCustomerCategoryStructureInfo.getValidUntil());
		aCustomerCategoryStructureItemOTO.setCreatedByUserName(aEffectiveCustomerCategoryStructureInfo.getCreatedByUserName());
		aCustomerCategoryStructureItemOTO.setCreatedAt(aEffectiveCustomerCategoryStructureInfo.getCreatedAt());
		aCustomerCategoryStructureItemOTO.setChangedByUserName(aEffectiveCustomerCategoryStructureInfo.getChangedByUserName());
		aCustomerCategoryStructureItemOTO.setChangedAt(aEffectiveCustomerCategoryStructureInfo.getChangedAt());

		return aCustomerCategoryStructureItemOTO;
	}

	/**
	 * Fills customer category structure member item OTO
	 *
	 * @param aCustomerCategoryStructureMemberItemOTO customer category structure item OTO
	 * @param aCustomerCategoryId customer category structure identifier
	 * @param aCustomerCategoryStructureMemberItemOTOList customer category Structure children list
	 * @param aIsLeaf is leaf
	 * @return filled customer category structure item OTO
	 */
	public BCigdCustomerCategoryStructureMemberItemOTO fillCustomerCategoryStructureMemberItemOTO(
			BCcgdCustomerCategoryStructureMemberItemOTO aCustomerCategoryStructureMemberItemOTO,
			BCcDataId aCustomerCategoryId,
			List<BCiCustomerCategoryStructureMemberItemOTO> aCustomerCategoryStructureMemberItemOTOList,
			Boolean aIsLeaf) {

		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryId(aCustomerCategoryId);
		aCustomerCategoryStructureMemberItemOTO.setChildren(aCustomerCategoryStructureMemberItemOTOList);
		aCustomerCategoryStructureMemberItemOTO.setLeaf(aIsLeaf);

		return aCustomerCategoryStructureMemberItemOTO;
	}

	/**
	 * Fills customer category structure member item OTO from BCiEffectiveCustomerCategoryStructureInfo
	 *
	 * @param aCustomerCategoryStructureMemberItemOTO customer category structure member item OTO to fill
	 * @param aEffectiveCustomerCategoryStructureInfo effective customer category structure info
	 * @param aIsExpanded is expanded
	 * @param aCustomerCategoryKpiValueMap customer category kpi data map
	 * @param aCustomerClusterValueMap customer cluster data map
	 * @param aCustomerCategoryCodeFieldPermissionLevel field permission
	 * @param aCustomerClusterFieldPermissionLevel field permission
	 * @param aCustomerCategoryKpiFieldPermissionLevel field permission
	 * @param aIsDemoCustomerCategoryFieldPermissionLevel field permission
	 * @param aIncentiveTypeFieldPermissionLevel field permission
	 * @param aCustomerCategoryStructureMemberCreationPermissionLevel customer category structure member creation permission level
	 * @param aCustomerCategoryStructureMemberModificationPermissionLevel customer category structure member modification permission level
	 * @param aCustomerCategoryStructureMemberDeletionPermissionLevel customer category structure member deletion permission level
	 * @return Filled customer category structure member item OTO
	 */
	public BCigdCustomerCategoryStructureMemberItemOTO fillCustomerCategoryStructureMemberItemOTO(
			BCigdCustomerCategoryStructureMemberItemOTO aCustomerCategoryStructureMemberItemOTO,
			BCiEffectiveCustomerCategoryStructureInfo aEffectiveCustomerCategoryStructureInfo,
			Boolean aIsExpanded,
			Map<String, Boolean> aCustomerCategoryKpiValueMap,
			Map<String, Boolean> aCustomerClusterValueMap,
			BCnPermissionLevel aCustomerCategoryCodeFieldPermissionLevel,
			BCnPermissionLevel aCustomerClusterFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryKpiFieldPermissionLevel,
			BCnPermissionLevel aIsDemoCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aIncentiveTypeFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureMemberCreationPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureMemberModificationPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureMemberDeletionPermissionLevel) {

		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryId(aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryId());
		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryName(aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryName());
		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryCode(validateFieldValue(
				aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryCode(),
				null,
				aCustomerCategoryCodeFieldPermissionLevel));
		aCustomerCategoryStructureMemberItemOTO.setDescription(aEffectiveCustomerCategoryStructureInfo.getDescription());
		aCustomerCategoryStructureMemberItemOTO.setCreatedByUserName(aEffectiveCustomerCategoryStructureInfo.getCreatedByUserName());
		aCustomerCategoryStructureMemberItemOTO.setCreatedAt(aEffectiveCustomerCategoryStructureInfo.getCreatedAt());
		aCustomerCategoryStructureMemberItemOTO.setChangedByUserName(aEffectiveCustomerCategoryStructureInfo.getChangedByUserName());
		aCustomerCategoryStructureMemberItemOTO.setChangedAt(aEffectiveCustomerCategoryStructureInfo.getChangedAt());
		aCustomerCategoryStructureMemberItemOTO.setExpanded(aIsExpanded);
		aCustomerCategoryStructureMemberItemOTO.setIsDemoCarCustomerCategory(validateFieldValue(
				aEffectiveCustomerCategoryStructureInfo.isDemoCarCustomerCategory(),
				null,
				aIsDemoCustomerCategoryFieldPermissionLevel));
		aCustomerCategoryStructureMemberItemOTO.setIncentiveType(validateFieldValue(
				aEffectiveCustomerCategoryStructureInfo.getIncentiveType(),
				null,
				aIncentiveTypeFieldPermissionLevel));
		aCustomerCategoryStructureMemberItemOTO.setChannel(aEffectiveCustomerCategoryStructureInfo.isChannel());
		aCustomerCategoryStructureMemberItemOTO.setValidSince(aEffectiveCustomerCategoryStructureInfo.getValidSince());
		aCustomerCategoryStructureMemberItemOTO.setValidUntil(aEffectiveCustomerCategoryStructureInfo.getValidUntil());

		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryKpiValueMap(validateFieldValue(
				aCustomerCategoryKpiValueMap,
				Collections.emptyMap(),
				aCustomerClusterFieldPermissionLevel));
		aCustomerCategoryStructureMemberItemOTO.setCustomerClusterValueMap(validateFieldValue(
				aCustomerClusterValueMap,
				Collections.emptyMap(),
				aCustomerClusterFieldPermissionLevel));

		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryStructureMemberCreationPermissionLevel(
				aCustomerCategoryStructureMemberCreationPermissionLevel);
		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryStructureMemberModificationPermissionLevel(
				aCustomerCategoryStructureMemberModificationPermissionLevel);
		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryStructureMemberDeletionPermissionLevel(
				aCustomerCategoryStructureMemberDeletionPermissionLevel);

		return aCustomerCategoryStructureMemberItemOTO;
	}

	private <T> T validateFieldValue(T aValue, T aHiddenValue, BCnPermissionLevel aFieldPermissionLevel) {
		if (BCnPermissionLevel.CENSORED.equals(aFieldPermissionLevel) || BCnPermissionLevel.HIDDEN.equals(aFieldPermissionLevel)) {
			return aHiddenValue;
		}

		return aValue;
	}

	/**
	 * Fills customer category structure member item OTO
	 *
	 * @param aCustomerCategoryStructureMemberItemOTO customer category structure member item OTO to fill
	 * @param aIsExpanded is expanded
	 * @param aCustomerCategoryCodeFieldPermissionLevel field permission
	 * @param aCustomerClusterFieldPermissionLevel field permission
	 * @param aCustomerCategoryKpiFieldPermissionLevel field permission
	 * @param aIsDemoCustomerCategoryFieldPermissionLevel field permission
	 * @param aIncentiveTypeFieldPermissionLevel field permission
	 * @param aCustomerCategoryStructureMemberCreationPermissionLevel customer category structure member creation permission level
	 * @param aCustomerCategoryStructureMemberModificationPermissionLevel customer category structure member modification permission level
	 * @param aCustomerCategoryStructureMemberDeletionPermissionLevel customer category structure member deletion permission level
	 * @return Filled customer category structure member item OTO
	 */
	public BCigdCustomerCategoryStructureMemberItemOTO fillCustomerCategoryStructureMemberRootItemOTO(
			BCigdCustomerCategoryStructureMemberItemOTO aCustomerCategoryStructureMemberItemOTO,
			Boolean aIsExpanded,
			BCnPermissionLevel aCustomerCategoryCodeFieldPermissionLevel,
			BCnPermissionLevel aCustomerClusterFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryKpiFieldPermissionLevel,
			BCnPermissionLevel aIsDemoCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aIncentiveTypeFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureMemberCreationPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureMemberModificationPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureMemberDeletionPermissionLevel) {

		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryId(null);
		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryName(BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey(
				"$$customer.facade.rootcustomercategoryname|||Kanalstruktur##")));
		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryCode(null);
		aCustomerCategoryStructureMemberItemOTO.setDescription(null);
		aCustomerCategoryStructureMemberItemOTO.setCreatedByUserName(null);
		aCustomerCategoryStructureMemberItemOTO.setCreatedAt(null);
		aCustomerCategoryStructureMemberItemOTO.setChangedByUserName(null);
		aCustomerCategoryStructureMemberItemOTO.setChangedAt(null);
		aCustomerCategoryStructureMemberItemOTO.setExpanded(aIsExpanded);
		aCustomerCategoryStructureMemberItemOTO.setIsDemoCarCustomerCategory(null);
		aCustomerCategoryStructureMemberItemOTO.setIncentiveType(null);
		aCustomerCategoryStructureMemberItemOTO.setChannel(true);
		aCustomerCategoryStructureMemberItemOTO.setValidSince(null);
		aCustomerCategoryStructureMemberItemOTO.setValidUntil(null);

		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryKpiValueMap(Collections.emptyMap());
		aCustomerCategoryStructureMemberItemOTO.setCustomerClusterValueMap(Collections.emptyMap());

		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryStructureMemberCreationPermissionLevel(
				aCustomerCategoryStructureMemberCreationPermissionLevel);
		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryStructureMemberModificationPermissionLevel(
				aCustomerCategoryStructureMemberModificationPermissionLevel);
		aCustomerCategoryStructureMemberItemOTO.setCustomerCategoryStructureMemberDeletionPermissionLevel(
				aCustomerCategoryStructureMemberDeletionPermissionLevel);

		return aCustomerCategoryStructureMemberItemOTO;
	}

	/**
	 * Fills customer cluster description OTO
	 *
	 * @param aCustomerClusterDescriptionOTO customer cluster description OTO
	 * @param aCustomerClusterItem customer cluster EO
	 * @return filled customer cluster description OTO
	 */
	public BCcgdCustomerClusterDescriptionOTO fillCustomerClusterDescriptionOTO(
			BCcgdCustomerClusterDescriptionOTO aCustomerClusterDescriptionOTO,
			BCcCustomerClusterEO aCustomerClusterItem) {

		aCustomerClusterDescriptionOTO.setCustomerClusterCode(aCustomerClusterItem.getCustomerClusterCode());
		aCustomerClusterDescriptionOTO.setCustomerClusterName(aCustomerClusterItem.getCustomerClusterName());

		return aCustomerClusterDescriptionOTO;
	}

	/**
	 * Fills processing type description OTO
	 *
	 * @param aProcessingTypeDescriptionOTO processing type description OTO
	 * @param aProcessingTypeEO processing type EO
	 * @param aCustomerClusterDescriptionList customer cluster description OTO list
	 * @return filled processing type description OTO
	 */
	public BCcgdProcessingTypeDescriptionOTO fillProcessingTypeDescriptionOTO(
			BCcgdProcessingTypeDescriptionOTO aProcessingTypeDescriptionOTO,
			BCcProcessingTypeEO aProcessingTypeEO,
			List<BCiCustomerClusterDescriptionOTO> aCustomerClusterDescriptionList) {

		aProcessingTypeDescriptionOTO.setProcessingTypeName(aProcessingTypeEO.getProcessingTypeName());
		aProcessingTypeDescriptionOTO.setCustomerClusterDescriptionList(aCustomerClusterDescriptionList);

		return aProcessingTypeDescriptionOTO;
	}

	/**
	 * Fills customer category KPI description OTO
	 *
	 * @param aCustomerCategoryKpiDescriptionOTO customer category kpi description OTO
	 * @param aCustomerCategoryKpiEO customer category kpi EO
	 * @return filled customer category KPI description OTO
	 */
	public BCcgdCustomerCategoryKpiDescriptionOTO fillCustomerCategoryKpiDescriptionOTO(
			BCcgdCustomerCategoryKpiDescriptionOTO aCustomerCategoryKpiDescriptionOTO,
			BCcCustomerCategoryKpiEO aCustomerCategoryKpiEO) {

		aCustomerCategoryKpiDescriptionOTO.setCustomerCategoryKpiCode(aCustomerCategoryKpiEO.getKpiCode());
		aCustomerCategoryKpiDescriptionOTO.setCustomerCategoryKpiName(aCustomerCategoryKpiEO.getKpiName());

		return aCustomerCategoryKpiDescriptionOTO;
	}

	/**
	 * Fills Customer Category Structure Planning Level Tree Item OTO
	 *
	 * @param aCustomerCategoryStructurePlanningLevelTreeItemOTO Customer Category Structure Planning Level Tree Item OTO
	 * @param aCustomerCategoryId customer category id
	 * @param aIsSelectable is selectable
	 * @param aIsDefaultPlanningCustomerCategory is default planning customer category
	 * @return Filled Customer Category Structure Planning Level Tree Item OTO
	 */
	public BCigdCustomerCategoryStructurePlanningLevelTreeItemOTO fillCustomerCategoryStructurePlanningLevelTreeItemOTO(
			BCcgdCustomerCategoryStructurePlanningLevelTreeItemOTO aCustomerCategoryStructurePlanningLevelTreeItemOTO,
			BCcDataId aCustomerCategoryId,
			boolean aIsSelectable,
			boolean aIsDefaultPlanningCustomerCategory) {

		aCustomerCategoryStructurePlanningLevelTreeItemOTO.setPlanningLevel(aIsDefaultPlanningCustomerCategory);
		aCustomerCategoryStructurePlanningLevelTreeItemOTO.setCustomerCategoryId(aCustomerCategoryId);
		aCustomerCategoryStructurePlanningLevelTreeItemOTO.setExpanded(true);
		aCustomerCategoryStructurePlanningLevelTreeItemOTO.setLeaf(true);
		aCustomerCategoryStructurePlanningLevelTreeItemOTO.setItemName(null);
		aCustomerCategoryStructurePlanningLevelTreeItemOTO.setSelectable(aIsSelectable);
		aCustomerCategoryStructurePlanningLevelTreeItemOTO.setChildren(new ArrayList<>());

		return aCustomerCategoryStructurePlanningLevelTreeItemOTO;
	}

	/**
	 * Fills customer category structure member detail OTO
	 *
	 * @param aCustomerCategoryStructureMemberDetailOTO customer category structure member detail OTO to fill
	 * @param aEffectiveCustomerCategoryStructureInfo effective customer category structure info
	 * @param aCustomerCategoryCodeFieldPermissionLevel field permission
	 * @param aCustomerCategoryNameFieldPermissionLevel field permission
	 * @param aParentCustomerCategoryFieldPermissionLevel field permission
	 * @param aCustomerClusterFieldPermissionLevel field permission
	 * @param aCustomerCategoryKpiFieldPermissionLevel field permission
	 * @param aIsDemoCustomerCategoryFieldPermissionLevel field permission
	 * @param aIncentiveTypeFieldPermissionLevel field permission
	 * @param aActivityFieldPermissionLevel field permission
	 * @param aCustomerCategoryStructureMemberModificationPermissionLevel customer category structure member modification permission level
	 * @param aCustomerCategoryStructureMemberDeletionPermissionLevel customer category structure member deletion permission level
	 * @return filled customer category structure member detail OTO
	 */
	public BCcgdCustomerCategoryStructureMemberDetailOTO fillCustomerCategoryStructureMemberDetailOTO(
			BCcgdCustomerCategoryStructureMemberDetailOTO aCustomerCategoryStructureMemberDetailOTO,
			BCiEffectiveCustomerCategoryStructureInfo aEffectiveCustomerCategoryStructureInfo,
			BCnPermissionLevel aCustomerCategoryCodeFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryNameFieldPermissionLevel,
			BCnPermissionLevel aParentCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aCustomerClusterFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryKpiFieldPermissionLevel,
			BCnPermissionLevel aIsDemoCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aIncentiveTypeFieldPermissionLevel,
			BCnPermissionLevel aActivityFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureMemberModificationPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureMemberDeletionPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> parentCustomerCategory = null;
		BCiKeyValueOTO<BCcDataId, String> customerCluster = null;
		BCiKeyValueOTO<BCcDataId, String> customerCategoryKpi = null;

		if (aEffectiveCustomerCategoryStructureInfo.getParentCustomerCategoryId() != null) {
			parentCustomerCategory = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aEffectiveCustomerCategoryStructureInfo.getParentCustomerCategoryId(),
					aEffectiveCustomerCategoryStructureInfo.getParentCustomerCategoryName());
		}
		if (aEffectiveCustomerCategoryStructureInfo.getCustomerClusterId() != null) {
			customerCluster = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aEffectiveCustomerCategoryStructureInfo.getCustomerClusterId(),
					aEffectiveCustomerCategoryStructureInfo.getCustomerClusterName());
		}
		if (aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryKpiId() != null) {
			customerCategoryKpi = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryKpiId(),
					aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryKpiName());
		}

		fillCustomerCategoryStructureMemberDetailOTO(
				aCustomerCategoryStructureMemberDetailOTO,
				aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryId(),
				aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryCode(),
				aEffectiveCustomerCategoryStructureInfo.getCustomerCategoryName(),
				aEffectiveCustomerCategoryStructureInfo.isChannel(),
				aEffectiveCustomerCategoryStructureInfo.getDescription(),
				aEffectiveCustomerCategoryStructureInfo.isDemoCarCustomerCategory(),
				aEffectiveCustomerCategoryStructureInfo.getIncentiveType(),
				aEffectiveCustomerCategoryStructureInfo.isActive(),
				aEffectiveCustomerCategoryStructureInfo.getCreatedByUserName(),
				aEffectiveCustomerCategoryStructureInfo.getCreatedAt(),
				aEffectiveCustomerCategoryStructureInfo.getChangedByUserName(),
				aEffectiveCustomerCategoryStructureInfo.getChangedAt(),
				parentCustomerCategory,
				customerCluster,
				customerCategoryKpi,
				aCustomerCategoryCodeFieldPermissionLevel,
				aCustomerCategoryNameFieldPermissionLevel,
				aParentCustomerCategoryFieldPermissionLevel,
				aCustomerClusterFieldPermissionLevel,
				aCustomerCategoryKpiFieldPermissionLevel,
				aIsDemoCustomerCategoryFieldPermissionLevel,
				aIncentiveTypeFieldPermissionLevel,
				aActivityFieldPermissionLevel,
				aCustomerCategoryStructureMemberModificationPermissionLevel,
				aCustomerCategoryStructureMemberDeletionPermissionLevel);

		return aCustomerCategoryStructureMemberDetailOTO;
	}

	/**
	 * Fills customer category structure member detail OTO For new
	 *
	 * @param aCustomerCategoryStructureMemberDetailOTO customer category structure member detail OTO to fill
	 * @param aParentCustomerCategoryEO parent customer category
	 * @param aCustomerCategoryStructureItemTransactionEO customer category structure item transaction EO
	 * @param aIsChannel is channel
	 * @param aDefaultCustomerCategoryCode default customer category code
	 * @param aCustomerCategoryCodeFieldPermissionLevel field permission
	 * @param aCustomerCategoryNameFieldPermissionLevel field permission
	 * @param aParentCustomerCategoryFieldPermissionLevel field permission
	 * @param aCustomerClusterFieldPermissionLevel field permission
	 * @param aCustomerCategoryKpiFieldPermissionLevel field permission
	 * @param aIsDemoCustomerCategoryFieldPermissionLevel field permission
	 * @param aIncentiveTypeFieldPermissionLevel field permission
	 * @param aActivityFieldPermissionLevel field permission
	 * @param aCustomerCategoryStructureMemberModificationPermissionLevel customer category structure member modification permission level
	 * @param aCustomerCategoryStructureMemberDeletionPermissionLevel customer category structure member deletion permission level
	 * @return filled customer category structure member detail OTO
	 */
	public BCiCustomerCategoryStructureMemberDetailOTO fillCustomerCategoryStructureMemberDetailOTOForNew(
			BCcgdCustomerCategoryStructureMemberDetailOTO aCustomerCategoryStructureMemberDetailOTO,
			BCcCustomerCategoryEO aParentCustomerCategoryEO,
			BCcCustomerCategoryStructureItemTransactionEO aCustomerCategoryStructureItemTransactionEO,
			boolean aIsChannel,
			String aDefaultCustomerCategoryCode,
			BCnPermissionLevel aCustomerCategoryCodeFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryNameFieldPermissionLevel,
			BCnPermissionLevel aParentCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aCustomerClusterFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryKpiFieldPermissionLevel,
			BCnPermissionLevel aIsDemoCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aIncentiveTypeFieldPermissionLevel,
			BCnPermissionLevel aActivityFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureMemberModificationPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureMemberDeletionPermissionLevel) {

		fillCustomerCategoryStructureMemberDetailOTO(
				aCustomerCategoryStructureMemberDetailOTO,
				null,
				aDefaultCustomerCategoryCode,
				null,
				aIsChannel,
				aCustomerCategoryStructureItemTransactionEO.getDescription(),
				aCustomerCategoryStructureItemTransactionEO.getDemoCarCustomerCategory(),
				aCustomerCategoryStructureItemTransactionEO.getIncentiveType(),
				aCustomerCategoryStructureItemTransactionEO.getActive(),
				null,
				null,
				null,
				null,
				aParentCustomerCategoryEO != null ? fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						aParentCustomerCategoryEO.getCustomerCategoryId(),
						aParentCustomerCategoryEO.getCustomerCategoryName()) : null,
				null,
				null,
				aCustomerCategoryCodeFieldPermissionLevel,
				aCustomerCategoryNameFieldPermissionLevel,
				aParentCustomerCategoryFieldPermissionLevel,
				aCustomerClusterFieldPermissionLevel,
				aCustomerCategoryKpiFieldPermissionLevel,
				aIsDemoCustomerCategoryFieldPermissionLevel,
				aIncentiveTypeFieldPermissionLevel,
				aActivityFieldPermissionLevel,
				aCustomerCategoryStructureMemberModificationPermissionLevel,
				aCustomerCategoryStructureMemberDeletionPermissionLevel);

		return aCustomerCategoryStructureMemberDetailOTO;

	}

	private BCcgdCustomerCategoryStructureMemberDetailOTO fillCustomerCategoryStructureMemberDetailOTO(
			BCcgdCustomerCategoryStructureMemberDetailOTO aCustomerCategoryStructureMemberDetailOTO,
			BCcDataId aCustomerCategoryId,
			String aCustomerCategoryCode,
			String aCustomerCategoryName,
			boolean aIsChannel,
			String aDescription,
			boolean aIsDemoCarCustomerCategory,
			BCnCustomerCategoryIncentiveType aIncentiveType,
			boolean aIsActive,
			String aCreatedByUserName,
			Date aCreatedAt,
			String aChangedByUserName,
			Date aChangedAt,
			BCiKeyValueOTO<BCcDataId, String> aParentCustomerCategory,
			BCiKeyValueOTO<BCcDataId, String> aCustomerCluster,
			BCiKeyValueOTO<BCcDataId, String> aCustomerCategoryKpi,
			BCnPermissionLevel aCustomerCategoryCodeFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryNameFieldPermissionLevel,
			BCnPermissionLevel aParentCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aCustomerClusterFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryKpiFieldPermissionLevel,
			BCnPermissionLevel aIsDemoCustomerCategoryFieldPermissionLevel,
			BCnPermissionLevel aIncentiveTypeFieldPermissionLevel,
			BCnPermissionLevel aActivityFieldPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureMemberModificationPermissionLevel,
			BCnPermissionLevel aCustomerCategoryStructureMemberDeletionPermissionLevel) {

		aCustomerCategoryStructureMemberDetailOTO.setCustomerCategoryId(aCustomerCategoryId);
		aCustomerCategoryStructureMemberDetailOTO.setCustomerCategoryCode(aCustomerCategoryCode);
		aCustomerCategoryStructureMemberDetailOTO.setCustomerCategoryName(aCustomerCategoryName);
		aCustomerCategoryStructureMemberDetailOTO.setChannel(aIsChannel);

		aCustomerCategoryStructureMemberDetailOTO.setParentCustomerCategory(aParentCustomerCategory);
		aCustomerCategoryStructureMemberDetailOTO.setCustomerCluster(aCustomerCluster);
		aCustomerCategoryStructureMemberDetailOTO.setCustomerCategoryKpi(aCustomerCategoryKpi);

		aCustomerCategoryStructureMemberDetailOTO.setDescription(aDescription);
		aCustomerCategoryStructureMemberDetailOTO.setDemoCarCustomerCategory(aIsDemoCarCustomerCategory);
		aCustomerCategoryStructureMemberDetailOTO.setIncentiveType(aIncentiveType);
		aCustomerCategoryStructureMemberDetailOTO.setActive(aIsActive);

		aCustomerCategoryStructureMemberDetailOTO.setCreatedByUserName(aCreatedByUserName);
		aCustomerCategoryStructureMemberDetailOTO.setCreatedAt(aCreatedAt);
		aCustomerCategoryStructureMemberDetailOTO.setChangedByUserName(aChangedByUserName);
		aCustomerCategoryStructureMemberDetailOTO.setChangedAt(aChangedAt);

		aCustomerCategoryStructureMemberDetailOTO.setCustomerCategoryCodeFieldPermissionLevel(aCustomerCategoryCodeFieldPermissionLevel);
		aCustomerCategoryStructureMemberDetailOTO.setCustomerCategoryNameFieldPermissionLevel(aCustomerCategoryNameFieldPermissionLevel);
		aCustomerCategoryStructureMemberDetailOTO.setParentCustomerCategoryFieldPermissionLevel(aParentCustomerCategoryFieldPermissionLevel);
		aCustomerCategoryStructureMemberDetailOTO.setCustomerClusterFieldPermissionLevel(aCustomerClusterFieldPermissionLevel);
		aCustomerCategoryStructureMemberDetailOTO.setCustomerCategoryKpiFieldPermissionLevel(aCustomerCategoryKpiFieldPermissionLevel);
		aCustomerCategoryStructureMemberDetailOTO.setIsDemoCarCustomerCategoryFieldPermissionLevel(aIsDemoCustomerCategoryFieldPermissionLevel);
		aCustomerCategoryStructureMemberDetailOTO.setIncentiveTypeFieldPermissionLevel(aIncentiveTypeFieldPermissionLevel);
		aCustomerCategoryStructureMemberDetailOTO.setActivityFieldPermissionLevel(aActivityFieldPermissionLevel);

		aCustomerCategoryStructureMemberDetailOTO.setCustomerCategoryStructureMemberModificationPermissionLevel(
				aCustomerCategoryStructureMemberModificationPermissionLevel);
		aCustomerCategoryStructureMemberDetailOTO.setCustomerCategoryStructureMemberDeletionPermissionLevel(
				aCustomerCategoryStructureMemberDeletionPermissionLevel);

		return aCustomerCategoryStructureMemberDetailOTO;
	}

	/**
	 * Fills {@link BCcgdCustomerCategoryStructureMemberModificationResultOTO}
	 *
	 * @param aCustomerCategoryStructureMemberModificationResultOTO customer category structure member modification result OTO
	 * @param aIsSuccess success
	 * @param aMessageOTO message OTO
	 * @param aCustomerCategoryId parent customer category ID
	 * @param aCategoryStructureMemberList customer category structure member item OTO
	 * @return filled customer category structure member modification result
	 */
	public BCcgdCustomerCategoryStructureMemberModificationResultOTO fillCustomerCategoryStructureMemberModificationResult(
			BCcgdCustomerCategoryStructureMemberModificationResultOTO aCustomerCategoryStructureMemberModificationResultOTO,
			boolean aIsSuccess,
			BCiMessageOTO aMessageOTO,
			BCcDataId aCustomerCategoryId,
			List<BCiCustomerCategoryStructureMemberItemOTO> aCategoryStructureMemberList) {

		fillModificationResultOTO(aCustomerCategoryStructureMemberModificationResultOTO, aIsSuccess, aMessageOTO);

		aCustomerCategoryStructureMemberModificationResultOTO.setCustomerCategoryId(aCustomerCategoryId);
		aCustomerCategoryStructureMemberModificationResultOTO.setCustomerCategoryStructureMemberList(aCategoryStructureMemberList);

		return aCustomerCategoryStructureMemberModificationResultOTO;
	}
}
