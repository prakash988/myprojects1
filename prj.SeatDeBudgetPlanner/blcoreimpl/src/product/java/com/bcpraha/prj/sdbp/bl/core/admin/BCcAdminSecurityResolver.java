package com.bcpraha.prj.sdbp.bl.core.admin;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.common.BCiGeneralCarBrandSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdbp.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiTocTextBlockDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.parameter.BCiPlanningParameterDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterEO;

/**
 * <p>
 * Title: {@link BCcAdminSecurityResolver}
 * </p>
 * <p>
 * Description: Admin security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 12:17
 */
@Service
public class BCcAdminSecurityResolver extends BCcCommonSecurityResolver<BCnAdminSecurityAction> implements BCiAdminSecurityResolver {

	@Override
	public Class<BCnAdminSecurityAction> getSecurityActionClass() {
		return BCnAdminSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId, BCnAdminSecurityAction aSecurityAction) {

		if (aDataId == null) {
			return resolvePermissionLevel(aSessionUser, aSecurityAction);
		}

		if (BCnAdminSecurityAction.VIEW_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_TRANSPORT_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveTransportPlanningParameterViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.CREATE_TRANSPORT_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveTransportPlanningParameterCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_TRANSPORT_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveTransportPlanningParameterModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_TRANSPORT_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveTransportPlanningParameterDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_STOCK_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveStockPlanningParameterViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.CREATE_STOCK_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveStockPlanningParameterCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_STOCK_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveStockPlanningParameterModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_STOCK_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveStockPlanningParameterDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CORRECTION_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveCorrectionPlanningParameterViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.CREATE_CORRECTION_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveCorrectionPlanningParameterCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CORRECTION_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveCorrectionPlanningParameterModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CORRECTION_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveCorrectionPlanningParameterDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_TOC_TEXT_BLOCK.equals(aSecurityAction)) {
			return resolveTocTextBlockViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_TOC_TEXT_BLOCK.equals(aSecurityAction)) {
			return resolveTocTextBlockModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.CREATE_TOC_TEXT_BLOCK.equals(aSecurityAction)) {
			return resolveTocTextBlockCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_TOC_TEXT_BLOCK.equals(aSecurityAction)) {
			return resolveTocTextBlockDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_TOC_TEXT_BLOCK_PROMOTE_ACTION_LIST.equals(aSecurityAction)) {
			return resolveTocTextBlockPromoteActionListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.EXPORT_TOC_TEXT_BLOCK_PROMOTE_ACTION_LIST.equals(aSecurityAction)) {
			return resolveTocTextBlockPromoteActionListExportPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.VIEW_CUSTOMER_CATEGORY_STRUCTURE.equals(aSecurityAction)) {
			return resolveCustomerCategoryStructureViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CUSTOMER_CATEGORY_STRUCTURE.equals(aSecurityAction)) {
			return resolveCustomerCategoryStructureModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.DELETE_CUSTOMER_CATEGORY_STRUCTURE.equals(aSecurityAction)) {
			return resolveCustomerCategoryStructureDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.COPY_CUSTOMER_CATEGORY_STRUCTURE.equals(aSecurityAction)) {
			return resolveCustomerCategoryStructureCopyingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnAdminSecurityAction.MODIFY_CUSTOMER_CATEGORY_STRUCTURE_PLANNING_LEVELS.equals(aSecurityAction)) {
			return resolveCustomerCategoryStructurePlanningLevelsModificationPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}

	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnAdminSecurityAction aSecurityAction) {

		if (BCnAdminSecurityAction.VIEW_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveCarModelListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CAR_MODEL_LIST.equals(aSecurityAction)) {
			return resolveCarModelListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_MODEL.equals(aSecurityAction)) {
			return resolveCarModelCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_CAR_MODEL_SET_LIST.equals(aSecurityAction)) {
			return resolveCarModelSetListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CAR_MODEL_SET_LIST.equals(aSecurityAction)) {
			return resolveCarModelSetListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CAR_MODEL_SET.equals(aSecurityAction)) {
			return resolveCarModelSetCreationPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_TRANSPORT_PLANNING_PARAMETER_LIST.equals(aSecurityAction)) {
			return resolveTransportPlanningParameterListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_TRANSPORT_PLANNING_PARAMETER_LIST.equals(aSecurityAction)) {
			return resolveTransportPlanningParameterListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_TRANSPORT_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveTransportPlanningParameterCreationPermissionLevel(aSessionUser, null);
		}
		else if (BCnAdminSecurityAction.VIEW_STOCK_PLANNING_PARAMETER_LIST.equals(aSecurityAction)) {
			return resolveStockPlanningParameterListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_STOCK_PLANNING_PARAMETER_LIST.equals(aSecurityAction)) {
			return resolveStockPlanningParameterListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_STOCK_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveStockPlanningParameterCreationPermissionLevel(aSessionUser, null);
		}
		if (BCnAdminSecurityAction.VIEW_CORRECTION_PLANNING_PARAMETER_LIST.equals(aSecurityAction)) {
			return resolveCorrectionPlanningParameterListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CORRECTION_PLANNING_PARAMETER_LIST.equals(aSecurityAction)) {
			return resolveCorrectionPlanningParameterListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CORRECTION_PLANNING_PARAMETER.equals(aSecurityAction)) {
			return resolveCorrectionPlanningParameterCreationPermissionLevel(aSessionUser, null);
		}
		else if (BCnAdminSecurityAction.VIEW_PLANNING_PARAMETERS_STATISTICS.equals(aSecurityAction)) {
			return resolvePlanningParametersStatisticsViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.VIEW_TOC_TEXT_BLOCK_LIST.equals(aSecurityAction)) {
			return resolveTocTextBlockListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_TOC_TEXT_BLOCK_LIST.equals(aSecurityAction)) {
			return resolveTocTextBlockListExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_TOC_TEXT_BLOCK.equals(aSecurityAction)) {
			return resolveTocTextBlockCreationPermissionLevel(aSessionUser, null);
		}
		else if (BCnAdminSecurityAction.VIEW_TOC_TEXT_BLOCK_PROMOTE_ACTION_LIST.equals(aSecurityAction)) {
			return resolveTocTextBlockPromoteActionListViewingPermissionLevel(aSessionUser, null);
		}
		else if (BCnAdminSecurityAction.VIEW_CUSTOMER_CATEGORY_STRUCTURE_LIST.equals(aSecurityAction)) {
			return resolveCustomerCategoryStructureListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.EXPORT_CUSTOMER_CATEGORY_STRUCTURE_LIST.equals(aSecurityAction)) {
			return resolveCustomerCategoryStructureExportPermissionLevel(aSessionUser);
		}
		else if (BCnAdminSecurityAction.CREATE_CUSTOMER_CATEGORY_STRUCTURE.equals(aSecurityAction)) {
			return resolveCustomerCategoryStructureCreationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}

	}

	@Override
	public BCnPermissionLevel resolveCarModelListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_MODEL_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CAR_MODEL_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_MODEL);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CAR_MODEL);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CAR_MODEL);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);
		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelDeletionPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aCarModelId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_CAR_MODEL);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCarModelEO carModelEO = resolveCarModel(aCarModelId);

		permissionLevel = validateCarModelAccess(aSessionUser, carModelEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		boolean referenced = carDAO.resolveIsCarModelReferenced(aCarModelId);
		if (referenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelCodeFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveCarModelFieldPermissionLevel(aSessionUser, aCarModelId, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveCarModelFieldPermissionLevel(aSessionUser, aCarModelId, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelCarBrandFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveCarModelFieldPermissionLevel(aSessionUser, aCarModelId, true);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveCarModelFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelId,
			boolean aTestReference) {

		BCnPermissionLevel permissionLevel;
		if (aCarModelId != null) {
			permissionLevel = resolveCarModelModificationPermissionLevel(aSessionUser, aCarModelId);
		}
		else {
			permissionLevel = resolveCarModelCreationPermissionLevel(aSessionUser);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aCarModelId == null) {
			return permissionLevel;
		}

		if (aTestReference) {
			BCiCarDAO carDAO = getDaoManager().getCarDAO();
			boolean referenced = carDAO.resolveIsCarModelReferenced(aCarModelId);
			if (referenced) {
				return BCnPermissionLevel.DISABLED;
			}
		}
		return permissionLevel;
	}

	@Override
	public BCiGeneralCarBrandSecurityCondition resolveCarModelSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {
		return resolveGeneralCarBrandSecurityCondition(aSessionUser, aWriteableAccess);
	}

	/* Car model set */

	@Override
	public BCnPermissionLevel resolveCarModelSetListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_MODEL_SET_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_CAR_MODEL_SET_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_CAR_MODEL_SET);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_CAR_MODEL_SET);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_CAR_MODEL_SET);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCadModelSetId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.DELETE_CAR_MODEL_SET);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetCarModelAddingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		BCnPermissionLevel permissionLevel = resolveCarModelSetFieldPermissionLevel(aSessionUser, aCarModelSetId, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetCarModelRemovingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelSetId,
			BCcDataId aCarModelId) {
		BCnPermissionLevel permissionLevel = resolveCarModelSetFieldPermissionLevel(aSessionUser, aCarModelSetId, true);
		/* HPTASK simon.kohout 17.07.2023 13:04 check if the carModelContext is used ?*/

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetPlanningInstrumentTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelSetId) {
		BCnPermissionLevel permissionLevel = resolveCarModelSetFieldPermissionLevel(aSessionUser, aCarModelSetId, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetActiveFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		BCnPermissionLevel permissionLevel = resolveCarModelSetFieldPermissionLevel(aSessionUser, aCarModelSetId, true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCarModelSetYearFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCarModelSetId) {
		BCnPermissionLevel permissionLevel = resolveCarModelSetFieldPermissionLevel(aSessionUser, aCarModelSetId, true);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveCarModelSetFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCarModelSetId,
			boolean aTestReferences) {

		BCnPermissionLevel permissionLevel;
		if (aCarModelSetId != null) {
			permissionLevel = resolveCarModelSetModificationPermissionLevel(aSessionUser, aCarModelSetId);
		}
		else {
			permissionLevel = resolveCarModelCreationPermissionLevel(aSessionUser);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aCarModelSetId == null) {
			return BCnPermissionLevel.ENABLED;
		}

		if (aTestReferences) {
			BCiCarDAO carDAO = getDaoManager().getCarDAO();
			boolean referenced = carDAO.resolveIsCarModelSetReferenced(aCarModelSetId);
			if (referenced) {
				return BCnPermissionLevel.DISABLED;
			}
		}
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_CUSTOMER_CATEGORY_STRUCTURE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_CUSTOMER_CATEGORY_STRUCTURE_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId) {

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructurePermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_CUSTOMER_CATEGORY_STRUCTURE,
				aCustomerCategoryStructureId,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId) {

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructurePermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_CUSTOMER_CATEGORY_STRUCTURE,
				aCustomerCategoryStructureId,
				Set.of(BCnCustomerCategoryStructureState.IN_PROCESS),
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureCreationPermissionLevel(
			BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_CUSTOMER_CATEGORY_STRUCTURE);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId) {

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructurePermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_CUSTOMER_CATEGORY_STRUCTURE,
				aCustomerCategoryStructureId,
				Set.of(BCnCustomerCategoryStructureState.IN_PROCESS, BCnCustomerCategoryStructureState.CANCELED),
				true);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureCopyingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId) {

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructurePermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.COPY_CUSTOMER_CATEGORY_STRUCTURE,
				aCustomerCategoryStructureId,
				Set.of(BCnCustomerCategoryStructureState.ACTIVE),
				true);
//		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
//			return permissionLevel;
//		}
//
//		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
//		List<BCcCustomerCategoryStructureEO> customerCategoryStructureList = customerDAO.getCustomerCategoryStructureList(
//				null,
//				List.of(BCnCustomerCategoryStructureState.IN_PROCESS));
//		if (!customerCategoryStructureList.isEmpty()) {
//			return BCnPermissionLevel.DISABLED;
//		}

		return permissionLevel;
	}

	private BCnPermissionLevel resolveCustomerCategoryStructurePermissionLevel(
			BCiSessionUser aSessionUser,
			BCnAdminSecurityAction aSecurityAction,
			BCcDataId aCustomerCategoryStructureId,
			Set<BCnCustomerCategoryStructureState> aCustomerCategoryStructureStateSet,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = resolveCustomerCategoryStructureParameter(aCustomerCategoryStructureId);
		permissionLevel = validateCustomerCategoryStructureAccess(aSessionUser, customerCategoryStructureEO, aWritableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerCategoryStructureStateSet != null) {
			BCnCustomerCategoryStructureState customerCategoryStructureState = customerCategoryStructureEO.getCustomerCategoryStructureState();
			if (!aCustomerCategoryStructureStateSet.contains(customerCategoryStructureState)) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId) {

		return resolveCustomerCategoryStructureMemberPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_CUSTOMER_CATEGORY_STRUCTURE_MEMBER,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				false,
				false);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId, BCcDataId aTransactionId) {
		return resolveCustomerCategoryStructureMemberPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_CUSTOMER_CATEGORY_STRUCTURE_MEMBER,
				null,
				aCustomerCategoryStructureId,
				aTransactionId,
				false,
				true);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId, BCcDataId aCustomerCategoryStructureId, BCcDataId aTransactionId) {
		return resolveCustomerCategoryStructureMemberPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_CUSTOMER_CATEGORY_STRUCTURE_MEMBER,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				true,
				true);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId) {
		return resolveCustomerCategoryStructureMemberPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_CUSTOMER_CATEGORY_STRUCTURE_MEMBER,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				true,
				true);
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberOrderPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId) {
		return resolveCustomerCategoryStructureMemberPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.ORDER_CUSTOMER_CATEGORY_STRUCTURE_MEMBERS,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				false,
				true);
	}

	private BCnPermissionLevel resolveCustomerCategoryStructureMemberPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnAdminSecurityAction aAdminSecurityAction,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			boolean aTransactionNeeded,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aAdminSecurityAction);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aCustomerCategoryStructureId != null) {
			if (aWritableAccess) {
				permissionLevel = resolveCustomerCategoryStructureModificationPermissionLevel(aSessionUser, aCustomerCategoryStructureId);
			}
			else {
				permissionLevel = resolveCustomerCategoryStructureViewingPermissionLevel(aSessionUser, aCustomerCategoryStructureId);
			}

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}
		}

		if (aCustomerCategoryId != null) {
			BCcCustomerCategoryEO customerCategoryEO = resolveCustomerCategoryParameter(aCustomerCategoryId);
			permissionLevel = validateCustomerCategoryAccess(aSessionUser, customerCategoryEO, aWritableAccess);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aTransactionNeeded && aTransactionId == null) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberCustomerCategoryCodeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId, Boolean aIsCustomerCategoryChannel) {

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructureMemberFieldPermissionLevel(
				aSessionUser,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				aIsCustomerCategoryChannel,
				false);
		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberCustomerCategoryNameFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructureMemberFieldPermissionLevel(
				aSessionUser,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberParentCustomerCategoryFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId) {
		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructureMemberFieldPermissionLevel(
				aSessionUser,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null,
				null);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberCustomerClusterFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			Boolean aIsCustomerCategoryChannel) {

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructureMemberFieldPermissionLevel(
				aSessionUser,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				aIsCustomerCategoryChannel,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberCustomerCategoryKpiFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			Boolean aIsCustomerCategoryChannel) {

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructureMemberFieldPermissionLevel(
				aSessionUser,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				aIsCustomerCategoryChannel,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberIsDemoCustomerCategoryFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			Boolean aIsCustomerCategoryChannel) {

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructureMemberFieldPermissionLevel(
				aSessionUser,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				aIsCustomerCategoryChannel,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberIncentiveTypeFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			Boolean aIsCustomerCategoryChannel) {

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructureMemberFieldPermissionLevel(
				aSessionUser,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				aIsCustomerCategoryChannel,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructureMemberActivityFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId) {

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructureMemberFieldPermissionLevel(
				aSessionUser,
				aCustomerCategoryId,
				aCustomerCategoryStructureId,
				aTransactionId,
				null,
				null);
		return permissionLevel;
	}

	private BCnPermissionLevel resolveCustomerCategoryStructureMemberFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			Boolean aIsCustomerCategoryChannel,
			Boolean aExpectedCustomerCategoryChannel) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		if (aExpectedCustomerCategoryChannel != null) {
			Boolean isChannel = aIsCustomerCategoryChannel;
			if (aCustomerCategoryId != null) {
				BCcCustomerCategoryEO customerCategoryEO = customerDAO.getCustomerCategory(aCustomerCategoryId, LockMode.NONE);
				if (aIsCustomerCategoryChannel != null && !BCsObjectUtils.objectsEqual(
						customerCategoryEO.isChannel(),
						aIsCustomerCategoryChannel)) {
					throw new IllegalArgumentException("Invalid customer category!");
				}
				isChannel = customerCategoryEO.isChannel();
			}
			if (!BCsObjectUtils.objectsEqual(isChannel, aExpectedCustomerCategoryChannel)) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		BCnPermissionLevel permissionLevel;
		if (aCustomerCategoryId != null) {
			permissionLevel = resolveCustomerCategoryStructureMemberModificationPermissionLevel(
					aSessionUser,
					aCustomerCategoryId,
					aCustomerCategoryStructureId,
					aTransactionId);

		}
		else {
			permissionLevel = resolveCustomerCategoryStructureMemberCreationPermissionLevel(
					aSessionUser,
					aCustomerCategoryStructureId,
					aTransactionId);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCustomerCategoryStructurePlanningLevelsModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerCategoryStructureId) {

		BCnPermissionLevel permissionLevel = resolveCustomerCategoryStructurePermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_CUSTOMER_CATEGORY_STRUCTURE_PLANNING_LEVELS,
				aCustomerCategoryStructureId,
				Set.of(BCnCustomerCategoryStructureState.ACTIVE),
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePlanningParameterManagementViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveTransportPlanningParameterListViewingPermissionLevel(aSessionUser);
		if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		permissionLevel = resolveStockPlanningParameterListViewingPermissionLevel(aSessionUser);
		if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		permissionLevel = resolveCorrectionPlanningParameterListViewingPermissionLevel(aSessionUser);

		return BCnPermissionLevel.ENABLED.equals(permissionLevel) ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.HIDDEN;
	}

	@Override
	public BCnPermissionLevel resolveTransportPlanningParameterListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_TRANSPORT_PLANNING_PARAMETER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTransportPlanningParameterListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_TRANSPORT_PLANNING_PARAMETER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTransportPlanningParameterViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aTransportPlanningParameterId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_TRANSPORT_PLANNING_PARAMETER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcTransportPlanningParameterEO transportPlanningParameterEO = resolveTransportPlanningParameter(aTransportPlanningParameterId);
		permissionLevel = validateTransportPlanningParameterAccess(aSessionUser, transportPlanningParameterEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTransportPlanningParameterCreationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aTransportPlanningParameterId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_TRANSPORT_PLANNING_PARAMETER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aTransportPlanningParameterId != null) {
			BCcTransportPlanningParameterEO transportPlanningParameterEO = resolveTransportPlanningParameter(aTransportPlanningParameterId);
			permissionLevel = validateTransportPlanningParameterAccess(aSessionUser, transportPlanningParameterEO, true);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

			if (transportPlanningParameterEO.isDefault()) {
				permissionLevel = BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTransportPlanningParameterModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aTransportPlanningParameterId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_TRANSPORT_PLANNING_PARAMETER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcTransportPlanningParameterEO transportPlanningParameterEO = resolveTransportPlanningParameter(aTransportPlanningParameterId);
		permissionLevel = validateTransportPlanningParameterAccess(aSessionUser, transportPlanningParameterEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTransportPlanningParameterDeletionPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aTransportPlanningParameterId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_TRANSPORT_PLANNING_PARAMETER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcTransportPlanningParameterEO transportPlanningParameterEO = resolveTransportPlanningParameter(aTransportPlanningParameterId);
		permissionLevel = validateTransportPlanningParameterAccess(aSessionUser, transportPlanningParameterEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (transportPlanningParameterEO.isDefault()) {
			permissionLevel = BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTransportPlanningParameterCarModelListFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId) {
		return resolveTransportPlanningParameterFieldPermissionLevel(aSessionUser, aTransportPlanningParameterId);
	}

	@Override
	public BCnPermissionLevel resolveTransportPlanningParameterTransshipPointFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aTransportPlanningParameterId) {
		return resolveTransportPlanningParameterFieldPermissionLevel(aSessionUser, aTransportPlanningParameterId);
	}

	@Override
	public BCnPermissionLevel resolveTransportPlanningParameterValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aTransportPlanningParameterId) {
		return resolveTransportPlanningParameterFieldPermissionLevel(aSessionUser, aTransportPlanningParameterId);
	}

	@Override
	public BCnPermissionLevel resolveTransportPlanningParameterValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aTransportPlanningParameterId) {
		return resolveTransportPlanningParameterFieldPermissionLevel(aSessionUser, aTransportPlanningParameterId);
	}

	@Override
	public BCnPermissionLevel resolveTransportPlanningParameterActiveFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aTransportPlanningParameterId) {
		return resolveTransportPlanningParameterFieldPermissionLevel(aSessionUser, aTransportPlanningParameterId);
	}

	@Override
	public BCiTransportPlanningParameterFieldSecurityCondition resolveTransportPlanningParameterFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId) {

		boolean isDefaultPlanningParameter;
		if (aTransportPlanningParameterId == null) {
			isDefaultPlanningParameter = false;
		}
		else {
			BCcTransportPlanningParameterEO transportPlanningParameterEO = resolveTransportPlanningParameter(aTransportPlanningParameterId);
			isDefaultPlanningParameter = transportPlanningParameterEO.isDefault();
		}

		List<BCnTransportPlanningParameterField> mandatoryFieldList;
		if (isDefaultPlanningParameter) {
			mandatoryFieldList = Collections.emptyList();
		}
		else {
			mandatoryFieldList = Stream.of(BCnTransportPlanningParameterField.CAR_MODEL_LIST, BCnTransportPlanningParameterField.VALID_SINCE)
					.collect(Collectors.toList());
		}

		return new BCcTransportPlanningParameterFieldSecurityCondition(mandatoryFieldList, Collections.emptyList(), Collections.emptyList());

	}

	private BCnPermissionLevel resolveTransportPlanningParameterFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTransportPlanningParameterId) {

		BCnPermissionLevel permissionLevel;
		if (aTransportPlanningParameterId != null) {
			permissionLevel = resolveTransportPlanningParameterModificationPermissionLevel(aSessionUser, aTransportPlanningParameterId);

		}
		else {
			permissionLevel = resolveTransportPlanningParameterCreationPermissionLevel(aSessionUser, null);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aTransportPlanningParameterId == null) {
			return BCnPermissionLevel.ENABLED;
		}

		BCcTransportPlanningParameterEO transportPlanningParameterEO = resolveTransportPlanningParameter(aTransportPlanningParameterId);
		if (transportPlanningParameterEO.isDefault()) {
			return BCnPermissionLevel.DISABLED;
		}
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveStockPlanningParameterListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_STOCK_PLANNING_PARAMETER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveStockPlanningParameterListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_STOCK_PLANNING_PARAMETER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveStockPlanningParameterViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_STOCK_PLANNING_PARAMETER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcStockPlanningParameterEO stockPlanningParameterEO = resolveStockPlanningParameter(aStockPlanningParameterId);
		permissionLevel = validateStockPlanningParameterAccess(aSessionUser, stockPlanningParameterEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveStockPlanningParameterCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_STOCK_PLANNING_PARAMETER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aStockPlanningParameterId != null) {
			BCcStockPlanningParameterEO stockPlanningParameterEO = resolveStockPlanningParameter(aStockPlanningParameterId);
			permissionLevel = validateStockPlanningParameterAccess(aSessionUser, stockPlanningParameterEO, true);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

			if (stockPlanningParameterEO.isDefault()) {
				permissionLevel = BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveStockPlanningParameterModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aStockPlanningParameterId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_STOCK_PLANNING_PARAMETER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcStockPlanningParameterEO stockPlanningParameterEO = resolveStockPlanningParameter(aStockPlanningParameterId);
		permissionLevel = validateStockPlanningParameterAccess(aSessionUser, stockPlanningParameterEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveStockPlanningParameterDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_STOCK_PLANNING_PARAMETER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcStockPlanningParameterEO stockPlanningParameterEO = resolveStockPlanningParameter(aStockPlanningParameterId);
		permissionLevel = validateStockPlanningParameterAccess(aSessionUser, stockPlanningParameterEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (stockPlanningParameterEO.isDefault()) {
			permissionLevel = BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveStockPlanningParameterCarModelListFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId) {
		return resolveStockPlanningParameterFieldPermissionLevel(aSessionUser, aStockPlanningParameterId);
	}

	@Override
	public BCnPermissionLevel resolveStockPlanningParameterCustomerCategoryListFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aStockPlanningParameterId) {
		return resolveStockPlanningParameterFieldPermissionLevel(aSessionUser, aStockPlanningParameterId);
	}

	@Override
	public BCnPermissionLevel resolveStockPlanningParameterValidSinceFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aStockPlanningParameterId) {
		return resolveStockPlanningParameterFieldPermissionLevel(aSessionUser, aStockPlanningParameterId);
	}

	@Override
	public BCnPermissionLevel resolveStockPlanningParameterValidUntilFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aStockPlanningParameterId) {
		return resolveStockPlanningParameterFieldPermissionLevel(aSessionUser, aStockPlanningParameterId);
	}

	@Override
	public BCnPermissionLevel resolveStockPlanningParameterActiveFieldPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aStockPlanningParameterId) {
		return resolveStockPlanningParameterFieldPermissionLevel(aSessionUser, aStockPlanningParameterId);
	}

	private BCnPermissionLevel resolveStockPlanningParameterFieldPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId) {

		BCnPermissionLevel permissionLevel;
		if (aStockPlanningParameterId != null) {
			permissionLevel = resolveStockPlanningParameterModificationPermissionLevel(aSessionUser, aStockPlanningParameterId);

		}
		else {
			permissionLevel = resolveStockPlanningParameterCreationPermissionLevel(aSessionUser, null);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		if (aStockPlanningParameterId == null) {
			return BCnPermissionLevel.ENABLED;
		}

		BCcStockPlanningParameterEO stockPlanningParameterEO = resolveStockPlanningParameter(aStockPlanningParameterId);
		if (stockPlanningParameterEO.isDefault()) {
			return BCnPermissionLevel.DISABLED;
		}
		return permissionLevel;
	}

	@Override
	public BCiStockPlanningParameterFieldSecurityCondition resolveStockPlanningParameterFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aStockPlanningParameterId) {

		boolean isDefaultPlanningParameter;
		if (aStockPlanningParameterId == null) {
			isDefaultPlanningParameter = false;
		}
		else {
			BCcStockPlanningParameterEO stockPlanningParameterEO = resolveStockPlanningParameter(aStockPlanningParameterId);
			isDefaultPlanningParameter = stockPlanningParameterEO.isDefault();
		}

		List<BCnStockPlanningParameterField> mandatoryFieldList;
		if (isDefaultPlanningParameter) {
			mandatoryFieldList = Collections.emptyList();
		}
		else {
			mandatoryFieldList = Stream.of(BCnStockPlanningParameterField.CUSTOMER_CATEGORY_LIST, BCnStockPlanningParameterField.VALID_SINCE)
					.collect(Collectors.toList());
		}

		return new BCcStockPlanningParameterFieldSecurityCondition(mandatoryFieldList, Collections.emptyList(), Collections.emptyList());

	}

	@Override
	public BCnPermissionLevel resolveCorrectionPlanningParameterListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_CORRECTION_PLANNING_PARAMETER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCorrectionPlanningParameterListExportPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_CORRECTION_PLANNING_PARAMETER_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCorrectionPlanningParameterViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCorrectionPlanningParameterId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_CORRECTION_PLANNING_PARAMETER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = resolveCorrectionPlanningParameter(aCorrectionPlanningParameterId);
		permissionLevel = validateCorrectionPlanningParameterAccess(aSessionUser, correctionPlanningParameterEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCorrectionPlanningParameterCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCorrectionPlanningParameterId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.CREATE_CORRECTION_PLANNING_PARAMETER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}
		if (aCorrectionPlanningParameterId != null) {
			BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = resolveCorrectionPlanningParameter(aCorrectionPlanningParameterId);
			permissionLevel = validateCorrectionPlanningParameterAccess(aSessionUser, correctionPlanningParameterEO, true);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				return permissionLevel;
			}

			if (correctionPlanningParameterEO.isDefault()) {
				permissionLevel = BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCorrectionPlanningParameterModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCorrectionPlanningParameterId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_CORRECTION_PLANNING_PARAMETER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = resolveCorrectionPlanningParameter(aCorrectionPlanningParameterId);
		permissionLevel = validateCorrectionPlanningParameterAccess(aSessionUser, correctionPlanningParameterEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveCorrectionPlanningParameterDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCorrectionPlanningParameterId) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_CORRECTION_PLANNING_PARAMETER);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = resolveCorrectionPlanningParameter(aCorrectionPlanningParameterId);
		permissionLevel = validateCorrectionPlanningParameterAccess(aSessionUser, correctionPlanningParameterEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (correctionPlanningParameterEO.isDefault()) {
			permissionLevel = BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCiCorrectionPlanningParameterFieldSecurityCondition resolveCorrectionPlanningParameterFieldSecurityCondition(
			BCiSessionUser aSessionUser,
			BCcDataId aCorrectionPlanningParameterId) {

		BCcCorrectionPlanningParameterFieldSecurityCondition correctionPlanningParameterFieldSecurityCondition = new BCcCorrectionPlanningParameterFieldSecurityCondition(
				List.of(BCnCorrectionPlanningParameterField.VALID_SINCE),
				Collections.emptyList(),
				Collections.emptyList());

		return correctionPlanningParameterFieldSecurityCondition;
	}

	@Override
	public BCnPermissionLevel resolvePlanningParametersStatisticsViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_PLANNING_PARAMETERS_STATISTICS);

		return permissionLevel;
	}

	@Override
	public BCiGeneralCarBrandSecurityCondition resolvePlanningParameterSecurityCondition(
			BCiSessionUser aSessionUser,
			boolean aWriteableAccess) {
		return resolveGeneralCarBrandSecurityCondition(aSessionUser, aWriteableAccess);
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_TOC_TEXT_BLOCK_LIST);
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockListExportPermissionLevel(BCiSessionUser aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_TOC_TEXT_BLOCK_LIST);
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId) {
		return resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_TOC_TEXT_BLOCK);
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId) {
		return resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_TOC_TEXT_BLOCK);
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId) {
		return resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.CREATE_TOC_TEXT_BLOCK);
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId) {
		return resolveTocTextBlockPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.DELETE_TOC_TEXT_BLOCK,
				aTocTextBlockId,
				false);
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockTocCategoryFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId) {
		return resolveTocTextBlockFieldsPermissionLevel(
				aSessionUser,
				aTocTextBlockId,
				false);
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockIsForInternalFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId) {
		return resolveTocTextBlockFieldsPermissionLevel(
				aSessionUser,
				aTocTextBlockId,
				false);
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockIsForDealerFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId) {
		return resolveTocTextBlockFieldsPermissionLevel(
				aSessionUser,
				aTocTextBlockId,
				false);
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockIsForCustomerFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId) {
		return resolveTocTextBlockFieldsPermissionLevel(
				aSessionUser,
				aTocTextBlockId,
				false);
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockIsImportantFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId) {
		return resolveTocTextBlockFieldsPermissionLevel(
				aSessionUser,
				aTocTextBlockId,
				false);
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockFormattedTextFieldPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aTocTextBlockId) {
		return resolveTocTextBlockFieldsPermissionLevel(
				aSessionUser,
				aTocTextBlockId,
				false);
	}

	private BCnPermissionLevel resolveTocTextBlockPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnAdminSecurityAction aSecurityAction,
			BCcDataId aTocTextBlockId,
			boolean aCanBeReferenced) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!aCanBeReferenced && aTocTextBlockId != null) {
			BCiTocTextBlockDAO tocTextBlockDAO = getDaoManager().getTocTextBlockDAO();
			boolean isTocTextBlockReferenced = tocTextBlockDAO.resolveIsTocTextBlockReferenced(aTocTextBlockId);
			if (isTocTextBlockReferenced) {
				return BCnPermissionLevel.DISABLED;
			}
		}
		return permissionLevel;
	}

	private BCnPermissionLevel resolveTocTextBlockFieldsPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTocTextBlockId,
			boolean aCanBeReferenced) {

		BCnPermissionLevel permissionLevel = resolveTocTextBlockPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.MODIFY_TOC_TEXT_BLOCK, aTocTextBlockId,
				aCanBeReferenced);

		if (BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		return BCnPermissionLevel.DISABLED;
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockPromoteActionListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTocTextBlockId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.VIEW_TOC_TEXT_BLOCK_PROMOTE_ACTION_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveTocTextBlockPromoteActionListExportPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aTocTextBlockId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnAdminSecurityAction.EXPORT_TOC_TEXT_BLOCK_PROMOTE_ACTION_LIST);
		return permissionLevel;
	}

	/**
	 * Resolves car model
	 *
	 * @param aCarModelId Car model identifier
	 * @return car model set EO
	 */
	private BCcCarModelEO resolveCarModel(BCcDataId aCarModelId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carModelDAO = daoManager.getCarDAO();

		BCcCarModelEO carModelEO = carModelDAO.getCarModel(aCarModelId, LockMode.NONE);

		return carModelEO;
	}

	private BCcTransportPlanningParameterEO resolveTransportPlanningParameter(BCcDataId aTransportPlanningParameterId) {
		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();
		BCcTransportPlanningParameterEO transportPlanningParameterEO = planningParameterDAO.getTransportPlanningParameter(
				aTransportPlanningParameterId,
				LockMode.NONE);

		return transportPlanningParameterEO;
	}

	private BCcStockPlanningParameterEO resolveStockPlanningParameter(BCcDataId aStockPlanningParameterId) {
		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();
		BCcStockPlanningParameterEO stockPlanningParameterEO = planningParameterDAO.getStockPlanningParameter(
				aStockPlanningParameterId,
				LockMode.NONE);

		return stockPlanningParameterEO;
	}

	private BCcCorrectionPlanningParameterEO resolveCorrectionPlanningParameter(BCcDataId aCorrectionPlanningParameterId) {
		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();
		BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = planningParameterDAO.getCorrectionPlanningParameter(
				aCorrectionPlanningParameterId,
				LockMode.NONE);

		return correctionPlanningParameterEO;
	}

	private BCcCustomerCategoryStructureEO resolveCustomerCategoryStructureParameter(BCcDataId aCustomerCategoryStructureId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				LockMode.NONE);
		return customerCategoryStructureEO;
	}

	private BCcCustomerCategoryEO resolveCustomerCategoryParameter(
			BCcDataId aCustomerCategoryId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerCategoryEO customerCategoryEO = customerDAO.getCustomerCategory(aCustomerCategoryId, LockMode.NONE);
		return customerCategoryEO;
	}

	/**
	 * Validates whether the car model is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aCarModelEO Tested car model
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCarModelAccess(
			BCiSessionUser aSessionUser,
			BCcCarModelEO aCarModelEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateCarBrandDependentDataAccess(aSessionUser, aCarModelEO);
		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Validates transport planning parameter access
	 *
	 * @param aSessionUser Session user
	 * @param aTransportPlanningParameterEO planning parameter
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateTransportPlanningParameterAccess(
			BCiSessionUser aSessionUser,
			BCcTransportPlanningParameterEO aTransportPlanningParameterEO,
			boolean aWritableAccess) {

		return resolvePermissionLevel(BCnSecurityAccessType.WRITABLE, aWritableAccess);
	}

	/**
	 * Validates stock planning parameter access
	 *
	 * @param aSessionUser Session user
	 * @param aStockPlanningParameterEO planning parameter
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateStockPlanningParameterAccess(
			BCiSessionUser aSessionUser,
			BCcStockPlanningParameterEO aStockPlanningParameterEO,
			boolean aWritableAccess) {

		return resolvePermissionLevel(BCnSecurityAccessType.WRITABLE, aWritableAccess);
	}

	/**
	 * Validates correction planning parameter access
	 *
	 * @param aSessionUser Session user
	 * @param aCorrectionPlanningParameterEO planning parameter
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCorrectionPlanningParameterAccess(
			BCiSessionUser aSessionUser,
			BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO,
			boolean aWritableAccess) {

		return resolvePermissionLevel(BCnSecurityAccessType.WRITABLE, aWritableAccess);
	}

	/**
	 * Validates customer category structure parameter access
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerCategoryStructureEO customer category structure (parameter)
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerCategoryStructureAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			boolean aWritableAccess) {

		return resolvePermissionLevel(BCnSecurityAccessType.WRITABLE, aWritableAccess);
	}

	/**
	 * Validates customer category parameter access
	 *
	 * @param aSessionUser Session user
	 * @param aCustomerCategoryEO customer category (parameter)
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateCustomerCategoryAccess(
			BCiSessionUser aSessionUser,
			BCcCustomerCategoryEO aCustomerCategoryEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType;
		if (aCustomerCategoryEO.isSystem()) {
			securityAccessType = BCnSecurityAccessType.NONE;
		}
		else {
			securityAccessType = BCnSecurityAccessType.WRITABLE;
		}

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

}
