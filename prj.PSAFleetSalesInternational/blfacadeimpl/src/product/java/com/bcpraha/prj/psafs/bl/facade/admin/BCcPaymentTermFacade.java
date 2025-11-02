package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnPaymentTermLeadTimeGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnPaymentTermLeadTimeTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCcgdPaymentTermLeadTimeTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.resource.BCiLocalizationCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.paymentterm.BCcPaymentTermTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdPaymentTermApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdPaymentTermLeadTimeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdPaymentTermLeadTimeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdPaymentTermLeadTimeRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdPaymentTermLeadTimeTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdPaymentTermLeadTimeTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCcgdPaymentTermLeadTimeTypeRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiChangedPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiChangedPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiNewPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiNewPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermApprovalTypeAuthorizationItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm.BCiPaymentTermLeadTimeTypeRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceKeyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermLeadTimeTypeRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPaymentTermFacade}
 * </p>
 * <p>
 * Description: Payment term facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.03.2023 10:38
 */
@Service
public class BCcPaymentTermFacade extends BCcCommonFacade implements BCiPaymentTermFacade {

	private static final String PAYMENT_TERM_LEAD_TIME_ID_PARAM_NAME = "aPaymentTermLeadTimeId";
	private static final String PAYMENT_TERM_LEAD_TIME_TYPE_ID_PARAM_NAME = "aPaymentTermLeadTimeTypeId";

	@Autowired
	private BCiLocalizationCoreService localizationCoreService;

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcPaymentTermTOHelper paymentTermTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_PAYMENT_TERM_LEAD_TIME_LIST)
	public BCiPaymentTermLeadTimeBrowseViewOTO getPaymentTermLeadTimeBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCiPaymentTermLeadTimeItemOTO> paymentTermLeadTimeItemList = systemDAO.getPaymentTermLeadTimeItemList(aDataFilter);
		Long paymentTermLeadTimeItemCount = systemDAO.getPaymentTermLeadTimeItemCount(aDataFilter);

		BCnPermissionLevel paymentTermLeadTimeCreationPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel paymentTermLeadTimeListExportPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeListExportPermissionLevel(
				sessionUser);

		BCiPaymentTermLeadTimeBrowseViewOTO paymentTermLeadTimeBrowseViewOTO = paymentTermTOHelper.fillPaymentTermLeadTimeBrowseViewOTO(
				new BCcgdPaymentTermLeadTimeBrowseViewOTO(),
				paymentTermLeadTimeItemList,
				paymentTermLeadTimeItemCount,
				paymentTermLeadTimeCreationPermissionLevel,
				paymentTermLeadTimeListExportPermissionLevel);

		return paymentTermLeadTimeBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_PAYMENT_TERM_LEAD_TIME_LIST)
	public BCiGridConfigurationOTO modifyPaymentTermLeadTimeConfiguration(
			BCnPaymentTermLeadTimeGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		modifyGridConfiguration(aGridConfigurationOTO, null, null, null);

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_PAYMENT_TERM_LEAD_TIME_LIST)
	public String getPaymentTermLeadTimeBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createPaymentTermLeadTimeBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createPaymentTermLeadTimeBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (systemDAO::getPaymentTermLeadTimeItemList));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_PAYMENT_TERM_LEAD_TIME, paramName = PAYMENT_TERM_LEAD_TIME_ID_PARAM_NAME)
	public BCiPaymentTermLeadTimeDetailOTO getPaymentTermLeadTimeDetail(BCcDataId aPaymentTermLeadTimeId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = systemDAO.getPaymentTermLeadTime(aPaymentTermLeadTimeId, LockMode.NONE);

		BCnPermissionLevel paymentTermLeadTimeModificationPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeModificationPermissionLevel(
				sessionUser, aPaymentTermLeadTimeId);
		BCnPermissionLevel paymentTermLeadTimeDeletionPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeDeletionPermissionLevel(
				sessionUser, aPaymentTermLeadTimeId);

		BCnPermissionLevel paymentTermLeadTimeCodeFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeCodeFieldPermissionLevel(
				sessionUser, aPaymentTermLeadTimeId);
		BCnPermissionLevel leadTimeInDaysFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeInDaysFieldPermissionLevel(
				sessionUser,
				aPaymentTermLeadTimeId);
		BCnPermissionLevel isActiveFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeIsActiveFieldPermissionLevel(
				sessionUser, aPaymentTermLeadTimeId);

		List<BCcMarketEO> marketList = systemDAO.getMarketList(null, false, true, null, true);
		Map<BCcMarketEO, BCcPaymentTermLeadTimeRestrictionEO> paymentTermLeadTimeRestrictionMap = paymentTermLeadTimeEO.getPaymentTermLeadTimeRestrictionCollection().stream()
				.collect(Collectors.toMap(BCcPaymentTermLeadTimeRestrictionEO::getMarket, e -> e));
		List<BCiPaymentTermLeadTimeRestrictionOTO> restrictionList = marketList.stream()
				.map(marketEO -> {
					BCcPaymentTermLeadTimeRestrictionEO paymentTermLeadTimeRestrictionEO = paymentTermLeadTimeRestrictionMap.get(marketEO);

					BCnPermissionLevel marketRestrictionFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeMarketRestrictionFieldPermissionLevel(
							sessionUser,
							paymentTermLeadTimeEO.getPaymentTermLeadTimeId(),
							marketEO.getMarketId());
					return paymentTermTOHelper.fillPaymentTermLeadTimeRestrictionOTO(
							new BCcgdPaymentTermLeadTimeRestrictionOTO(),
							marketEO,
							paymentTermLeadTimeRestrictionEO,
							marketRestrictionFieldPermissionLevel);
				})
				.collect(Collectors.toList());

		BCiPaymentTermLeadTimeDetailOTO paymentTermLeadTimeDetailOTO = paymentTermTOHelper.fillPaymentTermLeadTimeDetailOTO(
				new BCcgdPaymentTermLeadTimeDetailOTO(),
				paymentTermLeadTimeEO,
				restrictionList,
				paymentTermLeadTimeCodeFieldPermissionLevel,
				leadTimeInDaysFieldPermissionLevel,
				isActiveFieldPermissionLevel,
				paymentTermLeadTimeModificationPermissionLevel,
				paymentTermLeadTimeDeletionPermissionLevel);
		return paymentTermLeadTimeDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_PAYMENT_TERM_LEAD_TIME)
	public BCiPaymentTermLeadTimeDetailOTO getPaymentTermLeadTimeDetailForNew() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCnPermissionLevel paymentTermLeadTimeModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel paymentTermLeadTimeDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel paymentTermLeadTimeCodeFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel leadTimeInDaysFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel isActiveFieldPermissionLevel = BCnPermissionLevel.ENABLED;

		List<BCcMarketEO> marketList = systemDAO.getMarketList(null, false, true, null, true);
		List<BCiPaymentTermLeadTimeRestrictionOTO> restrictionList = marketList.stream()
				.map(marketEO -> {
					BCnPermissionLevel marketRestrictionFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeMarketRestrictionFieldPermissionLevel(
							sessionUser,
							null,
							marketEO.getMarketId());
					return paymentTermTOHelper.fillPaymentTermLeadTimeRestrictionOTO(
							new BCcgdPaymentTermLeadTimeRestrictionOTO(),
							marketEO,
							null,
							marketRestrictionFieldPermissionLevel);
				})
				.collect(Collectors.toList());

		BCiPaymentTermLeadTimeDetailOTO paymentTermLeadTimeDetailOTO = paymentTermTOHelper.fillPaymentTermLeadTimeDetailOTOForNew(
				new BCcgdPaymentTermLeadTimeDetailOTO(),
				restrictionList,
				paymentTermLeadTimeCodeFieldPermissionLevel,
				leadTimeInDaysFieldPermissionLevel,
				isActiveFieldPermissionLevel,
				paymentTermLeadTimeModificationPermissionLevel,
				paymentTermLeadTimeDeletionPermissionLevel);
		return paymentTermLeadTimeDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_PAYMENT_TERM_LEAD_TIME)
	public BCcDataId createPaymentTermLeadTime(BCiNewPaymentTermLeadTimeITO aNewPaymentTermLeadTimeITO) {

		BCcPaymentTermLeadTimeEO newPaymentTermLeadTimeEO = new BCcPaymentTermLeadTimeEO();

		updatePaymentTermLeadTime(
				getSessionUser(),
				newPaymentTermLeadTimeEO,
				aNewPaymentTermLeadTimeITO);

		return newPaymentTermLeadTimeEO.getPaymentTermLeadTimeId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_PAYMENT_TERM_LEAD_TIME, paramName = "aChangedPaymentTermLeadTimeITO.paymentTermLeadTimeId")
	@EntityLock(entityClass = BCcPaymentTermLeadTimeEO.class, idParamName = "aChangedPaymentTermLeadTimeITO.paymentTermLeadTimeId")
	public void modifyPaymentTermLeadTime(BCiChangedPaymentTermLeadTimeITO aChangedPaymentTermLeadTimeITO) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = systemDAO.getPaymentTermLeadTime(
				aChangedPaymentTermLeadTimeITO.getPaymentTermLeadTimeId(),
				LockMode.PESSIMISTIC_WRITE);

		paymentTermLeadTimeEO.setChangeTimestamp(aChangedPaymentTermLeadTimeITO.getChangeTimestamp());
		updatePaymentTermLeadTime(
				sessionUser,
				paymentTermLeadTimeEO,
				aChangedPaymentTermLeadTimeITO);
	}

	private void updatePaymentTermLeadTime(
			BCiSessionUser aSessionUser,
			BCcPaymentTermLeadTimeEO aPaymentTermLeadTimeEO,
			BCiPaymentTermLeadTimeITO aPaymentTermLeadTimeITO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		validatePaymentTermLeadTimeCode(aPaymentTermLeadTimeEO, aPaymentTermLeadTimeITO.getPaymentTermLeadTimeCode());
		validatePaymentTermLeadTimeInDays(aPaymentTermLeadTimeEO, aPaymentTermLeadTimeITO.getLeadTimeInDays());

		boolean changed = validateAndUpdateValue(
				aPaymentTermLeadTimeITO.getPaymentTermLeadTimeCode(),
				aPaymentTermLeadTimeEO.getPaymentTermLeadTimeCode(),
				!BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.PAYMENT_TERM_LEAD_TIME_CODE_NULLABLE,
				() -> adminSecurityResolver.resolvePaymentTermLeadTimeCodeFieldPermissionLevel(
						aSessionUser,
						aPaymentTermLeadTimeEO.getPaymentTermLeadTimeId()),
				BCcgFacadeTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_DETAIL_OTO.PAYMENT_TERM_LEAD_TIME_CODE,
				aPaymentTermLeadTimeEO::setPaymentTermLeadTimeCode,
				false);
		changed = validateAndUpdateValue(
				aPaymentTermLeadTimeITO.getLeadTimeInDays(),
				aPaymentTermLeadTimeEO.getLeadTimeInDays(),
				!BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.LEAD_TIME_IN_DAYS_NULLABLE,
				() -> adminSecurityResolver.resolvePaymentTermLeadTimeInDaysFieldPermissionLevel(
						aSessionUser,
						aPaymentTermLeadTimeEO.getPaymentTermLeadTimeId()),
				BCcgFacadeTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_DETAIL_OTO.LEAD_TIME_IN_DAYS,
				aPaymentTermLeadTimeEO::setLeadTimeInDays,
				changed);
		changed = validateAndUpdateValue(
				aPaymentTermLeadTimeITO.isActive(),
				aPaymentTermLeadTimeEO.isActive(),
				!BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_ENTITY.ACTIVE_NULLABLE,
				() -> adminSecurityResolver.resolvePaymentTermLeadTimeIsActiveFieldPermissionLevel(
						aSessionUser,
						aPaymentTermLeadTimeEO.getPaymentTermLeadTimeId()),
				BCcgFacadeTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_DETAIL_OTO.ACTIVE,
				aPaymentTermLeadTimeEO::setActive,
				changed);

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (aPaymentTermLeadTimeEO.getPaymentTermLeadTimeId() == null) {
			aPaymentTermLeadTimeEO.setCreatedBy(userEO);
			aPaymentTermLeadTimeEO.setCreatedAt(currentDate);
			aPaymentTermLeadTimeEO.setChangedBy(userEO);
			aPaymentTermLeadTimeEO.setChangedAt(currentDate);
			systemDAO.insertPaymentTermLeadTime(aPaymentTermLeadTimeEO);
		}

		changed = updatePaymentTermLeadTimeRestrictions(
				aSessionUser,
				aPaymentTermLeadTimeEO,
				aPaymentTermLeadTimeITO.getActiveMarketIdList()) || changed;

		if (changed) {
			aPaymentTermLeadTimeEO.setChangedBy(userEO);
			aPaymentTermLeadTimeEO.setChangedAt(currentDate);
		}
	}

	private void validatePaymentTermLeadTimeCode(
			BCcPaymentTermLeadTimeEO aPaymentTermLeadTimeEO,
			String aPaymentTermLeadTimeCode) {

		if (BCsObjectUtils.objectsEqual(aPaymentTermLeadTimeEO.getPaymentTermLeadTimeCode(), aPaymentTermLeadTimeCode)) {
			return;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiResourceKey resourceKey = BCrgPSAFSBundle.PAYMENTTERM_FACADE_DUPLICATEPAYMENTTERMTIMECODE;

		BCsFacadeValidationUtils.validateDuplicity(
				aPaymentTermLeadTimeEO,
				aPaymentTermLeadTimeCode,
				(aValue) -> systemDAO.getPaymentTermLeadTimeList(null, null, aValue, null),
				resourceKey,
				BCcgFacadeTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_DETAIL_OTO.PAYMENT_TERM_LEAD_TIME_CODE);
	}

	private void validatePaymentTermLeadTimeInDays(
			BCcPaymentTermLeadTimeEO aPaymentTermLeadTimeEO,
			Integer aLeadTimeInDays) {

		if (BCsObjectUtils.objectsEqual(aPaymentTermLeadTimeEO.getLeadTimeInDays(), aLeadTimeInDays)) {
			return;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiResourceKey resourceKey = BCrgPSAFSBundle.PAYMENTTERM_FACADE_DUPLICATEPAYMENTTERMTIMEINDAYS;

		BCsFacadeValidationUtils.validateDuplicity(
				aPaymentTermLeadTimeEO,
				aLeadTimeInDays,
				(aValue) -> systemDAO.getPaymentTermLeadTimeList(null, null, null, aValue),
				resourceKey,
				BCcgFacadeTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_DETAIL_OTO.LEAD_TIME_IN_DAYS);
	}

	private boolean updatePaymentTermLeadTimeRestrictions(
			BCiSessionUser aSessionUser,
			BCcPaymentTermLeadTimeEO aPaymentTermLeadTimeEO,
			List<BCcDataId> aActiveMarketIdList) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcMarketEO> marketList = systemDAO.getMarketList(
				aActiveMarketIdList,
				false,
				true,
				null,
				false);

		if (marketList.size() != aActiveMarketIdList.size()) {
			throw new IllegalStateException("Not all markets are protocol management supported!");
		}

		Map<BCcMarketEO, BCcPaymentTermLeadTimeRestrictionEO> paymentTermLeadTimeRestrictionMap =
				aPaymentTermLeadTimeEO.getPaymentTermLeadTimeRestrictionCollection().stream()
						.collect(Collectors.toMap(BCcPaymentTermLeadTimeRestrictionEO::getMarket, e -> e));

		boolean changed = false;

		for (BCcMarketEO marketEO : marketList) {
			BCcPaymentTermLeadTimeRestrictionEO paymentTermLeadTimeRestrictionEO = paymentTermLeadTimeRestrictionMap.remove(marketEO);
			if (paymentTermLeadTimeRestrictionEO == null) {
				BCnPermissionLevel marketRestrictionFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeMarketRestrictionFieldPermissionLevel(
						aSessionUser,
						aPaymentTermLeadTimeEO.getPaymentTermLeadTimeId(),
						marketEO.getMarketId());
				if (!BCnPermissionLevel.ENABLED.equals(marketRestrictionFieldPermissionLevel)) {
					throw new IllegalStateException("User can not create " + marketEO.getMarketCode() + " payment term lead time restriction!");
				}
				BCcPaymentTermLeadTimeRestrictionEO newPaymentTermLeadTimeRestrictionEO = new BCcPaymentTermLeadTimeRestrictionEO();
				newPaymentTermLeadTimeRestrictionEO.setMarket(marketEO);
				newPaymentTermLeadTimeRestrictionEO.setPaymentTermLeadTime(aPaymentTermLeadTimeEO);
				systemDAO.insertPaymentTermLeadTimeRestriction(newPaymentTermLeadTimeRestrictionEO);
				changed = true;
			}
		}

		Collection<BCcPaymentTermLeadTimeRestrictionEO> paymentTermLeadTimeRestrictionCollection = paymentTermLeadTimeRestrictionMap.values();
		if (!paymentTermLeadTimeRestrictionCollection.isEmpty()) {
			for (BCcPaymentTermLeadTimeRestrictionEO paymentTermLeadTimeRestrictionEO : paymentTermLeadTimeRestrictionCollection) {
				BCcMarketEO marketEO = paymentTermLeadTimeRestrictionEO.getMarket();
				if (marketEO.isProtocolManagementSupported()) {
					BCnPermissionLevel marketRestrictionFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeMarketRestrictionFieldPermissionLevel(
							aSessionUser,
							aPaymentTermLeadTimeEO.getPaymentTermLeadTimeId(),
							marketEO.getMarketId());
					if (!BCnPermissionLevel.ENABLED.equals(marketRestrictionFieldPermissionLevel)) {
						throw new IllegalStateException("User can not delete " + marketEO.getMarketCode() + " payment term lead time restriction!");
					}
				}
				systemDAO.deletePaymentTermLeadTimeRestriction(paymentTermLeadTimeRestrictionEO);
				changed = true;
			}
		}

		return changed;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_PAYMENT_TERM_LEAD_TIME, paramName = PAYMENT_TERM_LEAD_TIME_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcPaymentTermLeadTimeEO.class, idParamName = PAYMENT_TERM_LEAD_TIME_ID_PARAM_NAME)
	public void deletePaymentTermLeadTime(BCcDataId aPaymentTermLeadTimeId, Long aChangeTimestamp) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcPaymentTermLeadTimeEO paymentTermLeadTimeEO = systemDAO.getPaymentTermLeadTime(aPaymentTermLeadTimeId, LockMode.PESSIMISTIC_WRITE);

		paymentTermLeadTimeEO.setChangeTimestamp(aChangeTimestamp);
		systemDAO.deletePaymentTermLeadTime(paymentTermLeadTimeEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_PAYMENT_TERM_LEAD_TIME_TYPE_LIST)
	public BCiPaymentTermLeadTimeTypeBrowseViewOTO getPaymentTermLeadTimeTypeBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCiPaymentTermLeadTimeTypeFlatItemOTO> paymentTermLeadTimeTypeFlatItemList = systemDAO.getPaymentTermLeadTimeTypeItemList(
				aDataFilter);
		Long paymentTermLeadTimeTypeItemCount = systemDAO.getPaymentTermLeadTimeTypeItemCount(aDataFilter);

		List<BCiPaymentTermLeadTimeTypeItemOTO> paymentTermLeadTimeTypeItemList = paymentTermLeadTimeTypeFlatItemList.stream()
				.map(e -> convertPaymentTermLeadTimeTypeItemOTO(sessionUser, e))
				.collect(Collectors.toList());

		BCnPermissionLevel paymentTermLeadTimeTypeCreationPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel paymentTermLeadTimeTypeListExportPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeListExportPermissionLevel(
				sessionUser);

		BCiPaymentTermLeadTimeTypeBrowseViewOTO paymentTermLeadTimeTypeBrowseViewOTO = paymentTermTOHelper.fillPaymentTermLeadTimeTypeBrowseViewOTO(
				new BCcgdPaymentTermLeadTimeTypeBrowseViewOTO(),
				paymentTermLeadTimeTypeItemList,
				paymentTermLeadTimeTypeItemCount,
				paymentTermLeadTimeTypeCreationPermissionLevel,
				paymentTermLeadTimeTypeListExportPermissionLevel);

		return paymentTermLeadTimeTypeBrowseViewOTO;
	}

	private BCiPaymentTermLeadTimeTypeItemOTO convertPaymentTermLeadTimeTypeItemOTO(
			BCiSessionUser aSessionUser,
			BCiPaymentTermLeadTimeTypeFlatItemOTO aPaymentTermLeadTimeTypeFlatItemOTO) {

		BCnPermissionLevel paymentTermLeadTimeTypeLocalizationViewingPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeLocalizationViewingPermissionLevel(
				aSessionUser,
				aPaymentTermLeadTimeTypeFlatItemOTO.getPaymentTermLeadTimeTypeId(),
				aPaymentTermLeadTimeTypeFlatItemOTO.getResourceKeyId());

		return paymentTermTOHelper.fillPaymentTermLeadTimeTypeItemOTO(
				new BCcgdPaymentTermLeadTimeTypeItemOTO(),
				aPaymentTermLeadTimeTypeFlatItemOTO,
				paymentTermLeadTimeTypeLocalizationViewingPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_PAYMENT_TERM_LEAD_TIME_TYPE_LIST)
	public BCiGridConfigurationOTO modifyPaymentTermLeadTimeTypeConfiguration(
			BCnPaymentTermLeadTimeTypeGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		modifyGridConfiguration(aGridConfigurationOTO, null, null, null);

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_PAYMENT_TERM_LEAD_TIME_TYPE_LIST)
	public String getPaymentTermLeadTimeTypeBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createPaymentTermLeadTimeTypeBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}


	private BCcDataId createPaymentTermLeadTimeTypeBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (systemDAO::getPaymentTermLeadTimeTypeItemList));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_PAYMENT_TERM_LEAD_TIME_TYPE, paramName = PAYMENT_TERM_LEAD_TIME_TYPE_ID_PARAM_NAME)
	public BCiPaymentTermLeadTimeTypeDetailOTO getPaymentTermLeadTimeTypeDetail(BCcDataId aPaymentTermLeadTimeTypeId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = systemDAO.getPaymentTermLeadTimeType(
				aPaymentTermLeadTimeTypeId,
				LockMode.NONE);

		BCnPermissionLevel paymentTermLeadTimeTypeModificationPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeModificationPermissionLevel(
				sessionUser, aPaymentTermLeadTimeTypeId);
		BCnPermissionLevel paymentTermLeadTimeTypeDeletionPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeDeletionPermissionLevel(
				sessionUser, aPaymentTermLeadTimeTypeId);
		BCnPermissionLevel localizationViewingPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeLocalizationViewingPermissionLevel(
				sessionUser,
				aPaymentTermLeadTimeTypeId,
				paymentTermLeadTimeTypeEO.getResourceKey() != null ? paymentTermLeadTimeTypeEO.getResourceKey().getResourceKeyId() : null);

		BCnPermissionLevel paymentTermLeadTimeTypeCodeFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeCodeFieldPermissionLevel(
				sessionUser, aPaymentTermLeadTimeTypeId);
		BCnPermissionLevel paymentTermLeadTimeTypeNameFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeNameFieldPermissionLevel(
				sessionUser,
				aPaymentTermLeadTimeTypeId);
		BCnPermissionLevel isActiveFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeIsActiveFieldPermissionLevel(
				sessionUser, aPaymentTermLeadTimeTypeId);

		List<BCcMarketEO> marketList = systemDAO.getMarketList(null, false, true, null, true);
		Map<BCcMarketEO, BCcPaymentTermLeadTimeTypeRestrictionEO> paymentTermLeadTimeTypeRestrictionMap = paymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeRestrictionCollection().stream()
				.collect(Collectors.toMap(BCcPaymentTermLeadTimeTypeRestrictionEO::getMarket, e -> e));
		List<BCiPaymentTermLeadTimeTypeRestrictionOTO> restrictionList = marketList.stream()
				.map(marketEO -> {
					BCcPaymentTermLeadTimeTypeRestrictionEO paymentTermLeadTimeTypeRestrictionEO = paymentTermLeadTimeTypeRestrictionMap.get(marketEO);
					BCnPermissionLevel marketRestrictionFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeMarketRestrictionFieldPermissionLevel(
							sessionUser,
							paymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId(),
							marketEO.getMarketId());
					return paymentTermTOHelper.fillPaymentTermLeadTimeTypeRestrictionOTO(
							new BCcgdPaymentTermLeadTimeTypeRestrictionOTO(),
							marketEO,
							paymentTermLeadTimeTypeRestrictionEO,
							marketRestrictionFieldPermissionLevel);
				})
				.collect(Collectors.toList());

		BCiPaymentTermLeadTimeTypeDetailOTO paymentTermLeadTimeTypeDetailOTO = paymentTermTOHelper.fillPaymentTermLeadTimeTypeDetailOTO(
				new BCcgdPaymentTermLeadTimeTypeDetailOTO(),
				paymentTermLeadTimeTypeEO,
				restrictionList,
				paymentTermLeadTimeTypeCodeFieldPermissionLevel,
				paymentTermLeadTimeTypeNameFieldPermissionLevel,
				isActiveFieldPermissionLevel,
				paymentTermLeadTimeTypeModificationPermissionLevel,
				paymentTermLeadTimeTypeDeletionPermissionLevel,
				localizationViewingPermissionLevel);
		return paymentTermLeadTimeTypeDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_PAYMENT_TERM_LEAD_TIME_TYPE)
	public BCiPaymentTermLeadTimeTypeDetailOTO getPaymentTermLeadTimeTypeDetailForNew() {
		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCnPermissionLevel paymentTermLeadTimeTypeModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel paymentTermLeadTimeTypeDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel paymentTermLeadTimeTypeCodeFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel paymentTermLeadTimeTypeNameFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel isActiveFieldPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel localizationViewingPermissionLevel = BCnPermissionLevel.HIDDEN;

		List<BCcMarketEO> marketList = systemDAO.getMarketList(null, false, true, null, true);
		List<BCiPaymentTermLeadTimeTypeRestrictionOTO> restrictionList = marketList.stream()
				.map(marketEO -> {
					BCnPermissionLevel marketRestrictionFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeMarketRestrictionFieldPermissionLevel(
							sessionUser, null, marketEO.getMarketId());
					return paymentTermTOHelper.fillPaymentTermLeadTimeTypeRestrictionOTO(
							new BCcgdPaymentTermLeadTimeTypeRestrictionOTO(),
							marketEO,
							null,
							marketRestrictionFieldPermissionLevel);
				})
				.collect(Collectors.toList());

		BCiPaymentTermLeadTimeTypeDetailOTO paymentTermLeadTimeTypeDetailOTO = paymentTermTOHelper.fillPaymentTermLeadTimeTypeDetailOTOForNew(
				new BCcgdPaymentTermLeadTimeTypeDetailOTO(),
				restrictionList,
				paymentTermLeadTimeTypeCodeFieldPermissionLevel,
				paymentTermLeadTimeTypeNameFieldPermissionLevel,
				isActiveFieldPermissionLevel,
				localizationViewingPermissionLevel,
				paymentTermLeadTimeTypeModificationPermissionLevel,
				paymentTermLeadTimeTypeDeletionPermissionLevel);
		return paymentTermLeadTimeTypeDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_PAYMENT_TERM_LEAD_TIME_TYPE)
	public BCcDataId createPaymentTermLeadTimeType(BCiNewPaymentTermLeadTimeTypeITO aNewPaymentTermLeadTimeTypeITO) {

		BCcPaymentTermLeadTimeTypeEO newPaymentTermLeadTimeTypeEO = new BCcPaymentTermLeadTimeTypeEO();

		updatePaymentTermLeadTimeType(
				getSessionUser(),
				newPaymentTermLeadTimeTypeEO,
				aNewPaymentTermLeadTimeTypeITO);

		return newPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_PAYMENT_TERM_LEAD_TIME_TYPE, paramName = "aChangedPaymentTermLeadTimeTypeITO.paymentTermLeadTimeTypeId")
	@EntityLock(entityClass = BCcPaymentTermLeadTimeTypeEO.class, idParamName = "aChangedPaymentTermLeadTimeTypeITO.paymentTermLeadTimeTypeId")
	public void modifyPaymentTermLeadTimeType(BCiChangedPaymentTermLeadTimeTypeITO aChangedPaymentTermLeadTimeTypeITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = systemDAO.getPaymentTermLeadTimeType(
				aChangedPaymentTermLeadTimeTypeITO.getPaymentTermLeadTimeTypeId(),
				LockMode.PESSIMISTIC_WRITE);

		paymentTermLeadTimeTypeEO.setChangeTimestamp(aChangedPaymentTermLeadTimeTypeITO.getChangeTimestamp());
		updatePaymentTermLeadTimeType(
				sessionUser,
				paymentTermLeadTimeTypeEO,
				aChangedPaymentTermLeadTimeTypeITO);
	}

	private void updatePaymentTermLeadTimeType(
			BCiSessionUser aSessionUser,
			BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO,
			BCiPaymentTermLeadTimeTypeITO aPaymentTermLeadTimeTypeITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		validatePaymentTermLeadTimeTypeCode(aPaymentTermLeadTimeTypeEO, aPaymentTermLeadTimeTypeITO.getPaymentTermLeadTimeTypeCode());
		validatePaymentTermLeadTimeTypeName(aPaymentTermLeadTimeTypeEO, aPaymentTermLeadTimeTypeITO.getPaymentTermLeadTimeTypeName());

		boolean changed = validateAndUpdateValue(
				aPaymentTermLeadTimeTypeITO.getPaymentTermLeadTimeTypeCode(),
				aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeCode(),
				!BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_CODE_NULLABLE,
				() -> adminSecurityResolver.resolvePaymentTermLeadTimeTypeCodeFieldPermissionLevel(
						aSessionUser,
						aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId()),
				BCcgFacadeTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_DETAIL_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_CODE,
				aPaymentTermLeadTimeTypeEO::setPaymentTermLeadTimeTypeCode,
				false);
		validateAndUpdateValue(
				aPaymentTermLeadTimeTypeITO.getPaymentTermLeadTimeTypeName(),
				aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeName(),
				!BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.PAYMENT_TERM_LEAD_TIME_TYPE_NAME_NULLABLE,
				() -> adminSecurityResolver.resolvePaymentTermLeadTimeTypeNameFieldPermissionLevel(
						aSessionUser,
						aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId()),
				BCcgFacadeTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_DETAIL_OTO.ACTIVE,
				aPaymentTermLeadTimeTypeEO::setPaymentTermLeadTimeTypeName,
				changed);
		validateAndUpdateValue(
				aPaymentTermLeadTimeTypeITO.isActive(),
				aPaymentTermLeadTimeTypeEO.isActive(),
				!BCcgMetadata.LSY_PAYMENT_TERM_LEAD_TIME_TYPE_ENTITY.ACTIVE_NULLABLE,
				() -> adminSecurityResolver.resolvePaymentTermLeadTimeTypeIsActiveFieldPermissionLevel(
						aSessionUser,
						aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId()),
				BCcgFacadeTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_DETAIL_OTO.ACTIVE,
				aPaymentTermLeadTimeTypeEO::setActive,
				changed);

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId() == null) {
			aPaymentTermLeadTimeTypeEO.setCreatedBy(userEO);
			aPaymentTermLeadTimeTypeEO.setCreatedAt(currentDate);
			aPaymentTermLeadTimeTypeEO.setChangedBy(userEO);
			aPaymentTermLeadTimeTypeEO.setChangedAt(currentDate);
			systemDAO.insertPaymentTermLeadTimeType(aPaymentTermLeadTimeTypeEO);
		}

		changed = updatePaymentTermLeadTimeTypeRestrictions(
				aSessionUser,
				aPaymentTermLeadTimeTypeEO,
				aPaymentTermLeadTimeTypeITO.getActiveMarketIdList()) || changed;

		if (aPaymentTermLeadTimeTypeEO.getResourceKey() == null) {
			BCcDataId resourceKeyId = localizationCoreService.createResourceKey(
					aSessionUser,
					aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId());

			BCcResourceKeyEO resourceKeyEO = resourceDAO.getResourceKey(resourceKeyId, LockMode.NONE);
			aPaymentTermLeadTimeTypeEO.setResourceKey(resourceKeyEO);
			changed = true;
		}

		if (changed) {
			aPaymentTermLeadTimeTypeEO.setChangedBy(userEO);
			aPaymentTermLeadTimeTypeEO.setChangedAt(currentDate);
		}
	}

	private void validatePaymentTermLeadTimeTypeCode(
			BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO,
			String aPaymentTermLeadTimeTypeCode) {

		if (BCsObjectUtils.objectsEqual(aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeCode(), aPaymentTermLeadTimeTypeCode)) {
			return;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiResourceKey resourceKey = BCrgPSAFSBundle.PAYMENTTERM_FACADE_DUPLICATEPAYMENTTERMTYPECODE;

		BCsFacadeValidationUtils.validateDuplicity(
				aPaymentTermLeadTimeTypeEO,
				aPaymentTermLeadTimeTypeCode,
				(aValue) -> systemDAO.getPaymentTermLeadTimeTypeList(null, null, null, null, aValue, null),
				resourceKey,
				BCcgFacadeTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_DETAIL_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_CODE);
	}

	private void validatePaymentTermLeadTimeTypeName(
			BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO,
			String aPaymentTermLeadTimeTypeName) {

		if (BCsObjectUtils.objectsEqual(aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeName(), aPaymentTermLeadTimeTypeName)) {
			return;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiResourceKey resourceKey = BCrgPSAFSBundle.PAYMENTTERM_FACADE_DUPLICATEPAYMENTTERMTYPENAME;

		BCsFacadeValidationUtils.validateDuplicity(
				aPaymentTermLeadTimeTypeEO,
				aPaymentTermLeadTimeTypeName,
				(aValue) -> systemDAO.getPaymentTermLeadTimeTypeList(null, null, null, null, null, aValue),
				resourceKey,
				BCcgFacadeTOMetadata.ADMIN_PAYMENTTERM_PAYMENT_TERM_LEAD_TIME_TYPE_DETAIL_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_NAME);
	}

	private boolean updatePaymentTermLeadTimeTypeRestrictions(
			BCiSessionUser aSessionUser,
			BCcPaymentTermLeadTimeTypeEO aPaymentTermLeadTimeTypeEO,
			List<BCcDataId> aActiveMarketIdList) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		List<BCcMarketEO> marketList = systemDAO.getMarketList(
				aActiveMarketIdList,
				false,
				true,
				null,
				false);

		if (marketList.size() != aActiveMarketIdList.size()) {
			throw new IllegalStateException("Not all markets are protocol management supported!");
		}

		Map<BCcMarketEO, BCcPaymentTermLeadTimeTypeRestrictionEO> paymentTermLeadTimeTypeRestrictionMap =
				aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeRestrictionCollection().stream()
						.collect(Collectors.toMap(BCcPaymentTermLeadTimeTypeRestrictionEO::getMarket, e -> e));

		boolean changed = false;

		for (BCcMarketEO marketEO : marketList) {
			BCcPaymentTermLeadTimeTypeRestrictionEO paymentTermLeadTimeTypeRestrictionEO = paymentTermLeadTimeTypeRestrictionMap.remove(marketEO);
			if (paymentTermLeadTimeTypeRestrictionEO == null) {
				BCnPermissionLevel marketRestrictionFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeMarketRestrictionFieldPermissionLevel(
						aSessionUser,
						aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId(),
						marketEO.getMarketId());
				if (!BCnPermissionLevel.ENABLED.equals(marketRestrictionFieldPermissionLevel)) {
					throw new IllegalStateException("User can not create " + marketEO.getMarketCode() + " payment term lead time restriction!");
				}
				BCcPaymentTermLeadTimeTypeRestrictionEO newPaymentTermLeadTimeTypeRestrictionEO = new BCcPaymentTermLeadTimeTypeRestrictionEO();
				newPaymentTermLeadTimeTypeRestrictionEO.setMarket(marketEO);
				newPaymentTermLeadTimeTypeRestrictionEO.setPaymentTermLeadTimeType(aPaymentTermLeadTimeTypeEO);
				systemDAO.insertPaymentTermLeadTimeTypeRestriction(newPaymentTermLeadTimeTypeRestrictionEO);
				changed = true;
			}
		}

		Collection<BCcPaymentTermLeadTimeTypeRestrictionEO> paymentTermLeadTimeTypeRestrictionCollection = paymentTermLeadTimeTypeRestrictionMap.values();
		if (!paymentTermLeadTimeTypeRestrictionCollection.isEmpty()) {
			for (BCcPaymentTermLeadTimeTypeRestrictionEO paymentTermLeadTimeTypeRestrictionEO : paymentTermLeadTimeTypeRestrictionCollection) {
				BCcMarketEO marketEO = paymentTermLeadTimeTypeRestrictionEO.getMarket();
				if (marketEO.isProtocolManagementSupported()) {
					BCnPermissionLevel marketRestrictionFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeMarketRestrictionFieldPermissionLevel(
							aSessionUser,
							aPaymentTermLeadTimeTypeEO.getPaymentTermLeadTimeTypeId(),
							marketEO.getMarketId());
					if (!BCnPermissionLevel.ENABLED.equals(marketRestrictionFieldPermissionLevel)) {
						throw new IllegalStateException(
								"User can not delete " + marketEO.getMarketCode() + " payment term lead time type restriction!");
					}
				}
				systemDAO.deletePaymentTermLeadTimeTypeRestriction(paymentTermLeadTimeTypeRestrictionEO);
				changed = true;
			}
		}

		return changed;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_PAYMENT_TERM_LEAD_TIME_TYPE, paramName = PAYMENT_TERM_LEAD_TIME_TYPE_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcPaymentTermLeadTimeTypeEO.class, idParamName = PAYMENT_TERM_LEAD_TIME_TYPE_ID_PARAM_NAME)
	public void deletePaymentTermLeadTimeType(BCcDataId aPaymentTermLeadTimeTypeId, Long aChangeTimestamp) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcPaymentTermLeadTimeTypeEO paymentTermLeadTimeTypeEO = systemDAO.getPaymentTermLeadTimeType(
				aPaymentTermLeadTimeTypeId,
				LockMode.PESSIMISTIC_WRITE);

		paymentTermLeadTimeTypeEO.setChangeTimestamp(aChangeTimestamp);
		systemDAO.deletePaymentTermLeadTimeType(paymentTermLeadTimeTypeEO);
	}

	/* Payment term approval type */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_PAYMENT_TERM_APPROVAL_TYPE_DETAIL)
	public BCiPaymentTermApprovalTypeDetailOTO getPaymentTermApprovalTypeDetail() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(sessionUser.getCurrentMarketId());
		BCcPaymentTermApprovalTypeEO paymentTermApprovalTypeEO = systemDAO.findPaymentTermApprovalType(marketEO.getMarketId());

		BCnPermissionLevel paymentTermApprovalTypeModificationPermissionLevel = adminSecurityResolver.resolvePaymentTermApprovalTypeModificationPermissionLevel(
				sessionUser,
				marketEO.getMarketId());
		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolvePaymentTermApprovalTypeMarketFieldPermissionLevel(
				sessionUser,
				marketEO.getMarketId());

		BCiPaymentTermApprovalTypeDetailOTO paymentTermApprovalTypeDetailOTO;
		if (paymentTermApprovalTypeEO != null) {
			paymentTermApprovalTypeDetailOTO = paymentTermTOHelper.fillPaymentTermApprovalTypeDetailOTO(
					new BCcgdPaymentTermApprovalTypeDetailOTO(),
					paymentTermApprovalTypeEO,
					marketFieldPermissionLevel,
					paymentTermApprovalTypeModificationPermissionLevel);
		}
		else {
			paymentTermApprovalTypeDetailOTO = paymentTermTOHelper.fillPaymentTermApprovalTypeDetailOTO(
					new BCcgdPaymentTermApprovalTypeDetailOTO(),
					marketEO,
					marketFieldPermissionLevel,
					paymentTermApprovalTypeModificationPermissionLevel);
		}

		return paymentTermApprovalTypeDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_PAYMENT_TERM_APPROVAL_TYPE, paramName = "aPaymentTermApprovalTypeITO.marketId")
	public void modifyPaymentTermApprovalType(BCiPaymentTermApprovalTypeITO aPaymentTermApprovalTypeITO) {

		BCiSessionUser sessionUser = getSessionUser();
		getTransactionalModificationExecutor().executeModification(() -> updatePaymentTermApprovalType(
				sessionUser,
				aPaymentTermApprovalTypeITO), aDataChanged -> !aDataChanged);

	}

	private boolean updatePaymentTermApprovalType(BCiSessionUser aSessionUser, BCiPaymentTermApprovalTypeITO aPaymentTermApprovalTypeITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		BCcMarketEO marketEO = systemDAO.getMarket(aPaymentTermApprovalTypeITO.getMarketId());
		BCcPaymentTermApprovalTypeEO paymentTermApprovalTypeEO = systemDAO.findPaymentTermApprovalType(marketEO.getMarketId());
		if (paymentTermApprovalTypeEO == null) {
			paymentTermApprovalTypeEO = createPaymentTermApprovalType(modificationContext, marketEO);
			if (aPaymentTermApprovalTypeITO.getChangeTimestamp() != null) {
				throw new IllegalArgumentException("Change timestamp has to be null!");
			}
		}
		else {
			paymentTermApprovalTypeEO.setChangeTimestamp(aPaymentTermApprovalTypeITO.getChangeTimestamp());
		}

		if (aPaymentTermApprovalTypeITO.getAuthorizationList().isEmpty()) {
			throw new IllegalArgumentException("At least one authorization is mandatory!");
		}

		BCcPaymentTermApprovalTypeVersionEO currentPaymentTermApprovalTypeVersionEO = paymentTermApprovalTypeEO.getCurrentPaymentTermApprovalTypeVersion();
		Map<BCcPaymentTermApprovalAuthorizationGroupEO, BCcPaymentTermApprovalTypeAuthorizationEO> originalAuthorizationMap = new HashMap<>();
		if (currentPaymentTermApprovalTypeVersionEO != null) {
			originalAuthorizationMap = currentPaymentTermApprovalTypeVersionEO.getPaymentTermApprovalTypeAuthorizationCollection().stream().collect(
					Collectors.toMap(BCcPaymentTermApprovalTypeAuthorizationEO::getPaymentTermApprovalAuthorizationGroup, e -> e));
		}

		BCcPaymentTermApprovalTypeVersionEO paymentTermApprovalTypeVersionEO = createPaymentTermApprovalTypeVersion(
				modificationContext,
				paymentTermApprovalTypeEO);

		int sortOrder = 1;
		Integer lastRanking = 1;
		boolean dataChanged = false;
		for (BCiPaymentTermApprovalTypeAuthorizationItemITO paymentTermApprovalTypeAuthorizationItemITO : aPaymentTermApprovalTypeITO.getAuthorizationList()) {
			Integer ranking = paymentTermApprovalTypeAuthorizationItemITO.getRanking();
			if (lastRanking.compareTo(ranking) > 0) {
				throw new IllegalArgumentException(
						"Invalid ranking. Ranking must be incressing sequence. It is not possible to have higher ranking authorization before lower one!");
			}
			if ((ranking - lastRanking) > 1) {
				throw new IllegalArgumentException("Gap in rankings!");
			}

			BCcPaymentTermApprovalAuthorizationGroupEO paymentTermApprovalAuthorizationGroupEO = systemDAO.getPaymentTermApprovalAuthorizationGroup(
					paymentTermApprovalTypeAuthorizationItemITO.getPaymentTermApprovalAuthorizationGroupId(),
					LockMode.NONE);

			if (!dataChanged) {
				BCcPaymentTermApprovalTypeAuthorizationEO originalPaymentTermApprovalTypeAuthorizationEO = originalAuthorizationMap.remove(
						paymentTermApprovalAuthorizationGroupEO);
				if (originalPaymentTermApprovalTypeAuthorizationEO == null) {
					dataChanged = true;
				}
				else if (!BCsObjectUtils.objectsEqual(sortOrder, originalPaymentTermApprovalTypeAuthorizationEO.getSortOrder())
						|| !BCsObjectUtils.objectsEqual(ranking, originalPaymentTermApprovalTypeAuthorizationEO.getRanking())) {
					dataChanged = true;
				}
			}

			BCcPaymentTermApprovalTypeAuthorizationEO paymentTermApprovalTypeAuthorizationEO = new BCcPaymentTermApprovalTypeAuthorizationEO();
			paymentTermApprovalTypeAuthorizationEO.setPaymentTermApprovalAuthorizationGroup(paymentTermApprovalAuthorizationGroupEO);
			paymentTermApprovalTypeAuthorizationEO.setPaymentTermApprovalTypeVersion(paymentTermApprovalTypeVersionEO);
			paymentTermApprovalTypeAuthorizationEO.setRanking(ranking);
			paymentTermApprovalTypeAuthorizationEO.setSortOrder(sortOrder++);

			systemDAO.insertPaymentTermApprovalTypeAuthorization(paymentTermApprovalTypeAuthorizationEO);

			lastRanking = ranking;
		}

		if (!originalAuthorizationMap.isEmpty()) {
			dataChanged = true;
		}

		paymentTermApprovalTypeEO.setCurrentPaymentTermApprovalTypeVersion(paymentTermApprovalTypeVersionEO);

		if (dataChanged) {
			paymentTermApprovalTypeEO.setChangedBy(modificationContext.getModificationUser());
			paymentTermApprovalTypeEO.setChangedAt(modificationContext.getModificationDate());
		}

		return dataChanged;
	}

	private BCcPaymentTermApprovalTypeEO createPaymentTermApprovalType(
			BCcDataModificationContext aModificationContext,
			BCcMarketEO aMarketEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcPaymentTermApprovalTypeEO paymentTermApprovalTypeEO = new BCcPaymentTermApprovalTypeEO();
		paymentTermApprovalTypeEO.setMarket(aMarketEO);
		paymentTermApprovalTypeEO.setCreatedBy(aModificationContext.getModificationUser());
		paymentTermApprovalTypeEO.setCreatedAt(aModificationContext.getModificationDate());
		paymentTermApprovalTypeEO.setChangedBy(aModificationContext.getModificationUser());
		paymentTermApprovalTypeEO.setChangedAt(aModificationContext.getModificationDate());

		systemDAO.insertPaymentTermApprovalType(paymentTermApprovalTypeEO);

		return paymentTermApprovalTypeEO;
	}

	private BCcPaymentTermApprovalTypeVersionEO createPaymentTermApprovalTypeVersion(
			BCcDataModificationContext aModificationContext,
			BCcPaymentTermApprovalTypeEO aPaymentTermApprovalTypeEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcPaymentTermApprovalTypeVersionEO paymentTermApprovalTypeVersionEO = new BCcPaymentTermApprovalTypeVersionEO();
		paymentTermApprovalTypeVersionEO.setPaymentTermApprovalType(aPaymentTermApprovalTypeEO);
		paymentTermApprovalTypeVersionEO.setCreatedBy(aModificationContext.getModificationUser());
		paymentTermApprovalTypeVersionEO.setCreatedAt(aModificationContext.getModificationDate());
		paymentTermApprovalTypeVersionEO.setChangedBy(aModificationContext.getModificationUser());
		paymentTermApprovalTypeVersionEO.setChangedAt(aModificationContext.getModificationDate());

		systemDAO.insertPaymentTermApprovalTypeVersion(paymentTermApprovalTypeVersionEO);

		return paymentTermApprovalTypeVersionEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePaymentTermApprovalAuthorizationGroupList(List<BCcDataId> aExcludedPaymentTermApprovalAuthorizationGroupIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcPaymentTermApprovalAuthorizationGroupEO> paymentTermApprovalAuthorizationGroupList = systemDAO.getPaymentTermApprovalAuthorizationGroupList(
				aExcludedPaymentTermApprovalAuthorizationGroupIdList);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = paymentTermApprovalAuthorizationGroupList.stream()
				.map(paymentTermApprovalAuthorizationGroup -> paymentTermTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						paymentTermApprovalAuthorizationGroup.getPaymentTermApprovalAuthorizationGroupId(),
						paymentTermApprovalAuthorizationGroup.getAuthorizationGroupName()))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableFilterMarketList() {
		/* HPTASK simon.kohout 27.03.2023 15:20  */
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcMarketEO> marketList = systemDAO.getMarketList(null, false, null, true, true);
		List<BCiKeyValueOTO<BCcDataId, String>> itemList = paymentTermTOHelper.createLibraryItemList(marketList);
		return itemList;
	}
}