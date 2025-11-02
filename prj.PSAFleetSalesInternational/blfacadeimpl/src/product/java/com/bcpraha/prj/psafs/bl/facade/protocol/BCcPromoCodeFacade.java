package com.bcpraha.prj.psafs.bl.facade.protocol;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.grid.BCnPromoCodeGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnPromoCodeGroupGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandantType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCiPromoCodeGroupItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.promocode.BCiPromoCodeItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.protocol.promocode.BCcPromoCodeTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdPromoCodeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdPromoCodeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdPromoCodeGroupBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdPromoCodeGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdPromoCodeHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdPromoCodeSubSubChannelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdPromoCodeValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiChangedPromoCodeGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiChangedPromoCodeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiNewPromoCodeGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiNewPromoCodeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeGroupBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeSubSubChannelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcSubSubChannelEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcPromoCodeFacade}
 * </p>
 * <p>
 * Description: promo code facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 8:37 AM
 */
@Service
public class BCcPromoCodeFacade extends BCcCommonFacade implements BCiPromoCodeFacade {

	private static final String PROMO_CODE_GROUP_ID_PARAM_NAME = "aPromoCodeGroupId";
	private static final String PROMO_CODE_ID_PARAM_NAME = "aPromoCodeId";

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCcPromoCodeTOHelper promoCodeTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROMO_CODE_GROUP_LIST)
	public BCiPromoCodeGroupBrowseViewOTO getPromoCodeGroupBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<BCiPromoCodeGroupItemOTO> promoCodeGroupItemList = protocolDAO.getPromoCodeGroupItemList(aDataFilter);
		Long promoCodeGroupCount = protocolDAO.getPromoCodeGroupItemCount(aDataFilter);

		BCnPermissionLevel promoCodeGroupCreationPermissionLevel = protocolSecurityResolver.resolvePromoCodeGroupCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel promoCodeGroupListExportPermissionLevel = protocolSecurityResolver.resolvePromoCodeGroupListExportPermissionLevel(
				sessionUser);

		BCiPromoCodeGroupBrowseViewOTO promoCodeGroupBrowseViewOTO = promoCodeTOHelper.fillPromoCodeGroupBrowseViewOTO(
				new BCcgdPromoCodeGroupBrowseViewOTO(),
				promoCodeGroupItemList,
				promoCodeGroupCount,
				promoCodeGroupCreationPermissionLevel,
				promoCodeGroupListExportPermissionLevel
		);

		return promoCodeGroupBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROMO_CODE_GROUP_LIST)
	public BCiGridConfigurationOTO modifyPromoCodeGroupGridConfiguration(
			BCnPromoCodeGroupGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		modifyGridConfiguration(aGridConfiguration, null, null, null);

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROMO_CODE_GROUP_LIST)
	public String getPromoCodeGroupBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createPromoCodeGroupBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createPromoCodeGroupBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (protocolDAO::getPromoCodeGroupItemList));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROMO_CODE_GROUP, paramName = PROMO_CODE_GROUP_ID_PARAM_NAME)
	public BCiPromoCodeGroupDetailOTO getPromoCodeGroupDetail(BCcDataId aPromoCodeGroupId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcPromoCodeGroupEO promoCodeGroupEO = protocolDAO.getPromoCodeGroup(aPromoCodeGroupId, LockMode.NONE);

		BCnPermissionLevel promoCodeGroupModificationPermissionLevel = protocolSecurityResolver.resolvePromoCodeGroupModificationPermissionLevel(
				sessionUser, aPromoCodeGroupId);
		BCnPermissionLevel promoCodeGroupDeletionPermissionLevel = protocolSecurityResolver.resolvePromoCodeGroupDeletionPermissionLevel(
				sessionUser, aPromoCodeGroupId);

		BCiPromoCodeGroupDetailOTO promoCodeGroupDetailOTO = promoCodeTOHelper.fillPromoCodeGroupDetailOTO(
				new BCcgdPromoCodeGroupDetailOTO(),
				promoCodeGroupEO,
				promoCodeGroupModificationPermissionLevel,
				promoCodeGroupDeletionPermissionLevel);
		return promoCodeGroupDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROMO_CODE_GROUP)
	public BCcDataId createPromoCodeGroup(BCiNewPromoCodeGroupITO aNewPromoCodeGroupITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcPromoCodeGroupEO newPromoCodeGroupEO = new BCcPromoCodeGroupEO();

		updatePromoCodeGroupData(newPromoCodeGroupEO, aNewPromoCodeGroupITO);

		newPromoCodeGroupEO = protocolDAO.insertPromoCodeGroup(newPromoCodeGroupEO);
		return newPromoCodeGroupEO.getPromoCodeGroupId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROMO_CODE_GROUP, paramName = "aChangedPromoCodeGroupITO.promoCodeGroupId")
	@EntityLock(entityClass = BCcPromoCodeGroupEO.class, idParamName= "aChangedPromoCodeGroupITO.promoCodeGroupId")
	public void modifyPromoCodeGroup(BCiChangedPromoCodeGroupITO aChangedPromoCodeGroupITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcPromoCodeGroupEO promoCodeGroupEO = protocolDAO.getPromoCodeGroup(
				aChangedPromoCodeGroupITO.getPromoCodeGroupId(),
				LockMode.PESSIMISTIC_WRITE);

		updatePromoCodeGroupData(promoCodeGroupEO, aChangedPromoCodeGroupITO);

		promoCodeGroupEO.setChangeTimestamp(aChangedPromoCodeGroupITO.getChangeTimestamp());
	}

	/**
	 * Updates promo code group
	 *
	 * @param aPromoCodeGroupEO Promo code group EO
	 * @param aPromoCodeGroupITO Input data
	 */
	private void updatePromoCodeGroupData(BCcPromoCodeGroupEO aPromoCodeGroupEO, BCiPromoCodeGroupITO aPromoCodeGroupITO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiSessionUser sessionUser = getSessionUser();

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		validatePromoCodeGroupName(aPromoCodeGroupEO, aPromoCodeGroupITO.getPromoCodeGroupName());

		if (aPromoCodeGroupEO.getPromoCodeGroupId() == null) {
			aPromoCodeGroupEO.setCreatedBy(userEO);
			aPromoCodeGroupEO.setCreatedAt(currentDate);
		}

		boolean changed = aPromoCodeGroupEO.getPromoCodeGroupId() == null;
		changed = updateValue(aPromoCodeGroupITO.isActive(), aPromoCodeGroupEO.isActive(), aPromoCodeGroupEO::setActive, changed);
		changed = updateValue(
				aPromoCodeGroupITO.getPromoCodeGroupName(),
				aPromoCodeGroupEO.getPromoCodeGroupName(),
				aPromoCodeGroupEO::setPromoCodeGroupName,
				changed);

		if (changed) {
			aPromoCodeGroupEO.setChangedBy(userEO);
			aPromoCodeGroupEO.setChangedAt(currentDate);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_PROMO_CODE_GROUP, paramName = PROMO_CODE_GROUP_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcPromoCodeGroupEO.class, idParamName= PROMO_CODE_GROUP_ID_PARAM_NAME)
	public void deletePromoCodeGroup(BCcDataId aPromoCodeGroupId, Long aChangeTimestamp) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcPromoCodeGroupEO promoCodeGroupEO = protocolDAO.getPromoCodeGroup(
				aPromoCodeGroupId,
				LockMode.PESSIMISTIC_WRITE);

		promoCodeGroupEO.setChangeTimestamp(aChangeTimestamp);

		protocolDAO.deletePromoCodeGroup(promoCodeGroupEO);
	}

	/**
	 * Validate promo code group name
	 *
	 * @param aPromoCodeGroupEO promo code group EO
	 * @param aPromoCodeGroupName Tested promo code group name
	 */
	private void validatePromoCodeGroupName(BCcPromoCodeGroupEO aPromoCodeGroupEO, String aPromoCodeGroupName) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCsFacadeValidationUtils.validateDuplicity2(
				aPromoCodeGroupEO,
				aPromoCodeGroupName,
				protocolDAO::findPromoCodeGroup,
				BCrgPSAFSBundle.PROMOCODE_FACADE_PROMOCODEGROUPNAMEALREADYEXIST,
				BCcgFacadeTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_DETAIL_OTO.PROMO_CODE_GROUP_NAME);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROMO_CODE_LIST)
	public BCiPromoCodeBrowseViewOTO getPromoCodeBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition promoCodeSecurityCondition = protocolSecurityResolver.resolvePromoCodeSecurityCondition(
				sessionUser,
				false);
		BCiMarketMandantCondition marketMandantCondition = promoCodeSecurityCondition.getMarketMandantCondition();

		List<BCiPromoCodeItemOTO> promoCodeItemList = protocolDAO.getPromoCodeItemList(
				marketMandantCondition,
				aDataFilter);
		Long promoCodeCount = protocolDAO.getPromoCodeItemCount(marketMandantCondition, aDataFilter);

		BCnPermissionLevel promoCodeCreationPermissionLevel = protocolSecurityResolver.resolvePromoCodeCreationPermissionLevel(sessionUser);
		BCnPermissionLevel promoCodeListExportPermissionLevel = protocolSecurityResolver.resolvePromoCodeListExportPermissionLevel(sessionUser);

		BCiPromoCodeBrowseViewOTO promoCodeBrowseViewOTO = promoCodeTOHelper.fillPromoCodeBrowseViewOTO(
				new BCcgdPromoCodeBrowseViewOTO(),
				promoCodeItemList,
				promoCodeCount,
				promoCodeCreationPermissionLevel,
				promoCodeListExportPermissionLevel);

		return promoCodeBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROMO_CODE_LIST)
	public BCiGridConfigurationOTO modifyPromoCodeGridConfiguration(
			BCnPromoCodeGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		Set<String> hiddenFieldNameSet = createPromoCodeGridHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	private Set<String> createPromoCodeGridHiddenFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> fields = Stream.of(
						BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.CREATED_AT,
						BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.CREATED_BY_USER_NAME)
				.collect(Collectors.toSet());

		appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				fields,
				BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.MANDANT);

		return fields;

	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_PROMO_CODE_LIST)
	public String getPromoCodeBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createPromoCodeBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createPromoCodeBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiGeneralMarketMandantSecurityCondition promoCodeSecurityCondition = protocolSecurityResolver.resolvePromoCodeSecurityCondition(
				sessionUser,
				false);
		BCiMarketMandantCondition marketMandantCondition = promoCodeSecurityCondition.getMarketMandantCondition();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> protocolDAO.getPromoCodeItemList(marketMandantCondition, dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROMO_CODE, paramName = PROMO_CODE_ID_PARAM_NAME)
	public BCiPromoCodeDetailOTO getPromoCodeDetail(BCcDataId aPromoCodeId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(aPromoCodeId, LockMode.NONE);

		Collection<BCcPromoCodeSubSubChannelEO> promoCodeSubSubChannelCollection = promoCodeEO.getPromoCodeSubSubChannelCollection();
		List<BCiPromoCodeSubSubChannelOTO> subSubChannelList = promoCodeSubSubChannelCollection.stream()
				.map(BCcPromoCodeSubSubChannelEO::getSubSubChannel)
				.map(aSubSubChannelEO -> promoCodeTOHelper.fillPromoCodeSubSubChannelOTO(
						new BCcgdPromoCodeSubSubChannelOTO(), aSubSubChannelEO))
				.collect(Collectors.toList());

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeMarketFieldPermissionLevel(
				sessionUser,
				aPromoCodeId);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeMandantFieldPermissionLevel(
				sessionUser,
				aPromoCodeId);

		BCnPermissionLevel promoCodeFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeFieldPermissionLevel(
				sessionUser,
				aPromoCodeId);
		BCnPermissionLevel validSinceFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeValidSinceFieldPermissionLevel(
				sessionUser,
				aPromoCodeId);
		BCnPermissionLevel validUntilFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeValidUntilFieldPermissionLevel(
				sessionUser,
				aPromoCodeId);
		BCnPermissionLevel subSubChannelsFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeSubSubChannelListFieldPermissionLevel(
				sessionUser,
				aPromoCodeId);

		BCnPermissionLevel promoCodeModificationPermissionLevel = protocolSecurityResolver.resolvePromoCodeModificationPermissionLevel(
				sessionUser,
				aPromoCodeId);
		BCnPermissionLevel promoCodeDeletionPermissionLevel = protocolSecurityResolver.resolvePromoCodeDeletionPermissionLevel(
				sessionUser,
				aPromoCodeId);

		Date minimalValidSince = resolveMinimalPromoCodeValidSince();
		Date maximalValidSince = resolveMaximalPromoCodeValidSince(promoCodeEO);
		Date minimalValidUntil = resolveMinimalPromoCodeValidUntil(promoCodeEO);
		Date maximalValidUntil = resolveMaximalPromoCodeValidUntil();

		BCiPromoCodeDetailOTO promoCodeDetailOTO = promoCodeTOHelper.fillPromoCodeDetailOTO(
				new BCcgdPromoCodeDetailOTO(),
				promoCodeEO,
				subSubChannelList,
				minimalValidSince,
				maximalValidSince,
				minimalValidUntil,
				maximalValidUntil,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				promoCodeFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				resolveEffectiveSubSubChannelListFieldPermissionLevel(subSubChannelsFieldPermissionLevel, promoCodeEO.getMandant()),
				promoCodeModificationPermissionLevel,
				promoCodeDeletionPermissionLevel);
		return promoCodeDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROMO_CODE, paramName = PROMO_CODE_ID_PARAM_NAME)
	public BCiPromoCodeDetailOTO getPromoCodeDetailForNew() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolvePromoCodeSecurityCondition(
				sessionUser,
				true);

		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, marketMandantSecurityCondition.getMarketMandantCondition());
		BCcMandantEO mandantEO = resolveDefaultMandant(sessionUser, marketMandantSecurityCondition.getMarketMandantCondition(), marketEO);

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeMarketFieldPermissionLevel(sessionUser, null);
		BCnPermissionLevel mandantFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeMandantFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel promoCodeFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel validSinceFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeValidSinceFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel validUntilFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeValidUntilFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel subSubChannelListFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeSubSubChannelListFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel promoCodeModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel promoCodeDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiPromoCodeDetailOTO promoCodeDetailOTO = promoCodeTOHelper.fillPromoCodeDetailOTOForNew(
				new BCcgdPromoCodeDetailOTO(),
				marketEO,
				mandantEO,
				null,
				null,
				null,
				null,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel,
				promoCodeFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				resolveEffectiveSubSubChannelListFieldPermissionLevel(subSubChannelListFieldPermissionLevel, mandantEO),
				promoCodeModificationPermissionLevel,
				promoCodeDeletionPermissionLevel);

		return promoCodeDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROMO_CODE, paramName = PROMO_CODE_ID_PARAM_NAME)
	public List<BCiPromoCodeHistoryItemOTO> getPromoCodeHistoryList(BCcDataId aPromoCodeId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(aPromoCodeId, LockMode.NONE);
		List<BCiPromoCodeHistoryItemOTO> promoCodeHistoryList = promoCodeEO.getPromoCodeHistoryCollection().stream()
				.map(e -> promoCodeTOHelper.fillPromoCodeHistoryItemOTO(new BCcgdPromoCodeHistoryItemOTO(), e))
				.collect(Collectors.toList());

		return promoCodeHistoryList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROMO_CODE)
	public BCcDataId createPromoCode(BCiNewPromoCodeITO aNewPromoCodeITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolvePromoCodeSecurityCondition(
				sessionUser,
				true);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aNewPromoCodeITO.getMarketId(), aNewPromoCodeITO.getMandantId());
		validateMarketMandant(marketMandantSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCcPromoCodeEO newPromoCodeEO = new BCcPromoCodeEO();
		newPromoCodeEO.setMarketMandant(marketMandantEO);
		newPromoCodeEO.setOriginType(BCnDataOriginType.APPLICATION);

		updatePromoCodeData(newPromoCodeEO, aNewPromoCodeITO);

		newPromoCodeEO = protocolDAO.insertPromoCode(newPromoCodeEO);

		updateSubSubChannelList(sessionUser, newPromoCodeEO, aNewPromoCodeITO);
		protocolCoreService.generatePromoCodeHistory(newPromoCodeEO.getPromoCodeId());

		return newPromoCodeEO.getPromoCodeId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROMO_CODE, paramName = "aChangedPromoCodeITO.promoCodeId")
	@EntityLock(entityClass = BCcPromoCodeEO.class, idParamName= "aChangedPromoCodeITO.promoCodeId")
	public void modifyPromoCode(BCiChangedPromoCodeITO aChangedPromoCodeITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(
				aChangedPromoCodeITO.getPromoCodeId(),
				LockMode.PESSIMISTIC_WRITE);

		boolean changed = updatePromoCodeData(promoCodeEO, aChangedPromoCodeITO);

		promoCodeEO.setChangeTimestamp(aChangedPromoCodeITO.getChangeTimestamp());

		updateSubSubChannelList(sessionUser, promoCodeEO, aChangedPromoCodeITO);
		if (changed) {
			protocolCoreService.generatePromoCodeHistory(promoCodeEO.getPromoCodeId());
		}
	}

	/**
	 * Updates promo code
	 *
	 * @param aPromoCodeEO Promo code EO
	 * @param aPromoCodeITO Input data
	 */
	private boolean updatePromoCodeData(BCcPromoCodeEO aPromoCodeEO, BCiPromoCodeITO aPromoCodeITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiSessionUser sessionUser = getSessionUser();

		Date normalizedValidSince = normalizeValidSince(aPromoCodeITO.getValidSince());
		Date normalizedValidUntil = normalizeValidUntil(aPromoCodeITO.getValidUntil());

		if (normalizedValidSince.after(normalizedValidUntil)) {
			String validSinceValue = BCsCommonUtils.formatShortDate(
					normalizedValidSince,
					sessionUser.getCurrentTimeZone(),
					sessionUser.getCurrentLocale());
			String validSinceUntil = BCsCommonUtils.formatShortDate(
					normalizedValidUntil,
					sessionUser.getCurrentTimeZone(),
					sessionUser.getCurrentLocale());

			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROMOCODE_FASADE_PROMOCODESTARTAFTER,
							validSinceValue,
							validSinceUntil),
					BCnMessageType.ERROR);
		}

		validatePromoCode(sessionUser, aPromoCodeEO, aPromoCodeITO.getPromoCode(), normalizedValidSince, normalizedValidUntil);
		validatePromoCodeName(aPromoCodeEO, aPromoCodeITO.getPromoCodeName(), normalizedValidSince, normalizedValidUntil);

		validatePromoCodeValidSince(
				sessionUser,
				aPromoCodeEO,
				normalizedValidSince
		);
		validatePromoCodeValidUntil(
				sessionUser,
				aPromoCodeEO,
				normalizedValidUntil
		);

		BCcPromoCodeGroupEO promoCodeGroupEO = null;
		if (aPromoCodeITO.getPromoCodeGroupId() != null) {
			promoCodeGroupEO = protocolDAO.getPromoCodeGroup(aPromoCodeITO.getPromoCodeGroupId(), LockMode.NONE);
		}

		boolean changed = updateValue(promoCodeGroupEO, aPromoCodeEO.getPromoCodeGroup(), aPromoCodeEO::setPromoCodeGroup, false);
		changed = updateValue(aPromoCodeITO.getPromoCode(), aPromoCodeEO.getPromoCode(), aPromoCodeEO::setPromoCode, changed);
		changed = updateValue(aPromoCodeITO.getPromoCodeName(), aPromoCodeEO.getPromoCodeName(), aPromoCodeEO::setPromoCodeName, changed);
		changed = updateValue(normalizedValidSince, aPromoCodeEO.getValidSince(), aPromoCodeEO::setValidSince, changed);
		changed = updateValue(normalizedValidUntil, aPromoCodeEO.getValidUntil(), aPromoCodeEO::setValidUntil, changed);

		if (changed) {
			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			if (aPromoCodeEO.getPromoCodeId() == null) {
				aPromoCodeEO.setCreatedBy(userEO);
				aPromoCodeEO.setCreatedAt(currentDate);
			}
			aPromoCodeEO.setChangedBy(userEO);
			aPromoCodeEO.setChangedAt(currentDate);
		}

		return changed;
	}

	private void updateSubSubChannelList(
			BCiSessionUser aSessionUser,
			BCcPromoCodeEO aPromoCodeEO,
			BCiPromoCodeITO aPromoCodeITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Map<BCcDataId, BCcPromoCodeSubSubChannelEO> map = aPromoCodeEO.getPromoCodeSubSubChannelCollection().stream()
				.collect(Collectors.toMap(
						aPromoCodeSubSubChannel -> aPromoCodeSubSubChannel.getSubSubChannel().getSubSubChannelId(),
						aPromoCodeSubSubChannel -> aPromoCodeSubSubChannel));

		BCnPermissionLevel subSubChannelsFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeSubSubChannelListFieldPermissionLevel(
				aSessionUser,
				aPromoCodeEO.getPromoCodeId());

		validateSubSubChannels(aPromoCodeEO, aPromoCodeITO);

		boolean changed = false;
		for (BCcDataId subSubChannelId : aPromoCodeITO.getSubSubChannelIdList()) {
			BCcPromoCodeSubSubChannelEO promoCodeSubSubChannelEO = map.remove(subSubChannelId);

			if (promoCodeSubSubChannelEO == null) {

				if (!BCnPermissionLevel.ENABLED.equals(subSubChannelsFieldPermissionLevel)) {
					throw new BCxInvalidDataException(
							"The \"" + BCcgFacadeTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_DETAIL_OTO.SUB_SUB_CHANNEL_LIST + "\" can't be modified!");
				}

				BCcSubSubChannelEO subSubChannelEO = protocolDAO.getSubSubChannel(subSubChannelId, LockMode.NONE);

				BCcPromoCodeSubSubChannelEO newPromoCodeSubSubChannelEO = new BCcPromoCodeSubSubChannelEO();
				newPromoCodeSubSubChannelEO.setPromoCode(aPromoCodeEO);
				newPromoCodeSubSubChannelEO.setSubSubChannel(subSubChannelEO);

				protocolDAO.insertPromoCodeSubSubChannel(newPromoCodeSubSubChannelEO);
				changed = true;
			}
		}

		Collection<BCcPromoCodeSubSubChannelEO> promoCodeSubSubChannelCollection = map.values();
		if (!promoCodeSubSubChannelCollection.isEmpty()) {
			if (!BCnPermissionLevel.ENABLED.equals(subSubChannelsFieldPermissionLevel)) {
				throw new BCxInvalidDataException(
						"The \"" + BCcgFacadeTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_DETAIL_OTO.SUB_SUB_CHANNEL_LIST + "\" can't be modified!");
			}

			for (BCcPromoCodeSubSubChannelEO promoCodeSubSubChannelEO : promoCodeSubSubChannelCollection) {
				protocolDAO.deletePromoCodeSubSubChannel(promoCodeSubSubChannelEO);
			}
			changed = true;
		}

		if (changed) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			aPromoCodeEO.setChangedBy(userEO);
			aPromoCodeEO.setChangedAt(currentDate);
		}
	}

	private boolean resolveIsSubSubChannelSupported(BCcMandantEO aMandantEO) {
		if (aMandantEO != null) {
			BCnMandantType mandantType = aMandantEO.getMandant().getMandantType();
			if (BCnMandantType.PSA.equals(mandantType)) {
				return true;
			}
		}
		return false;
	}

	private BCnPermissionLevel resolveEffectiveSubSubChannelListFieldPermissionLevel(
			BCnPermissionLevel aPermissionLevel,
			BCcMandantEO aMandantEO) {

		if (BCnPermissionLevel.HIDDEN.equals(aPermissionLevel)) {
			return aPermissionLevel;
		}

		boolean isFieldSupported = resolveIsSubSubChannelSupported(aMandantEO);
		if (!isFieldSupported) {
			return BCnPermissionLevel.HIDDEN;
		}
		return aPermissionLevel;
	}

	private void validateSubSubChannels(BCcPromoCodeEO aPromoCodeEO, BCiPromoCodeITO aPromoCodeITO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		boolean subSubChannelAvailableForPromoCode = resolveIsSubSubChannelSupported(aPromoCodeEO.getMandant());
		if (!subSubChannelAvailableForPromoCode && !aPromoCodeEO.getPromoCodeSubSubChannelCollection().isEmpty()) {
			throw new IllegalArgumentException(
					"Promo code [" + aPromoCodeEO.getPromoCodeName()
							+ "] is connected to some sub sub channels but this prome code is not allowed to be connected to them!");
		}

		List<BCcSubSubChannelEO> subSubChannelList = protocolDAO.getSubSubChannelList(
				null,
				null,
				null,
				null,
				aPromoCodeITO.getSubSubChannelIdList());

		Date validSince = aPromoCodeEO.getValidSince();
		Date validUntil = aPromoCodeEO.getValidUntil();

		Set<BCcSubSubChannelEO> subSubChannelSet = aPromoCodeEO.getPromoCodeSubSubChannelCollection().stream()
				.map(BCcPromoCodeSubSubChannelEO::getSubSubChannel).collect(Collectors.toSet());

		BCcDateRange promoCodeValidityRange = BCcDateRange.of(validSince, validUntil);
		for (BCcSubSubChannelEO subSubChannelEO : subSubChannelList) {
			validateSubSubChannel(aPromoCodeEO.getMarketMandant(), promoCodeValidityRange, subSubChannelSet, subSubChannelEO, true);
		}
	}

	private boolean validateSubSubChannel(
			BCcMarketMandantEO aMarketMandantEO,
			BCcDateRange aPromoCodeValidityRange,
			Set<BCcSubSubChannelEO> aOriginalSubSubChannelSet,
			BCcSubSubChannelEO aSubSubChannelEO,
			boolean aThrowException) {

		BCsFacadeValidationUtils.validateMarketContext(aMarketMandantEO.getMarket(), aSubSubChannelEO);
		if (aOriginalSubSubChannelSet.contains(aSubSubChannelEO)) {
			return true;
		}
		if (aPromoCodeValidityRange != null) {
			BCcDateRange validityIntersection = BCsCommonUtils.resolveIntersection(
					aPromoCodeValidityRange,
					BCcDateRange.of(aSubSubChannelEO.getValidSince(), aSubSubChannelEO.getValidUntil()));
			if (validityIntersection == null) {
				if (aThrowException) {
					throw new IllegalArgumentException(
							"Sub sub channel [" + aSubSubChannelEO.getSubSubChannelName() + "] is not available ]!");
				}
				return false;
			}
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (currentDate.after(aSubSubChannelEO.getValidUntil())) {
			if (aThrowException) {
				throw new IllegalArgumentException("Sub sub channel [" + aSubSubChannelEO.getSubSubChannelName() + "] is in the past!");
			}
			return false;
		}
		return true;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_PROMO_CODE, paramName = PROMO_CODE_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcPromoCodeEO.class, idParamName= PROMO_CODE_ID_PARAM_NAME)
	public void deletePromoCode(BCcDataId aPromoCodeId, Long aChangeTimestamp) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(
				aPromoCodeId,
				LockMode.PESSIMISTIC_WRITE);

		promoCodeEO.setChangeTimestamp(aChangeTimestamp);

		protocolDAO.deletePromoCode(promoCodeEO);
	}

	/**
	 * Validate promo code name
	 *
	 * @param aSessionUser the session user
	 * @param aPromoCodeEO promo code EO
	 * @param aPromoCode Tested promo code
	 * @param aValidSince the valid since
	 * @param aValidUntil the valid until
	 */
	private void validatePromoCode(
			BCiSessionUser aSessionUser,
			BCcPromoCodeEO aPromoCodeEO,
			String aPromoCode,
			Date aValidSince,
			Date aValidUntil) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		validateValue(
				aPromoCode,
				aPromoCodeEO.getPromoCode(),
				!BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_NULLABLE,
				() -> protocolSecurityResolver.resolvePromoCodeFieldPermissionLevel(aSessionUser, aPromoCodeEO.getPromoCodeId()),
				BCcgFacadeTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_DETAIL_OTO.PROMO_CODE);

		BCsFacadeValidationUtils.validateDuplicity(
				aPromoCodeEO,
				aPromoCode,
				(aValue) -> protocolDAO.getPromoCodeList(
						aPromoCodeEO.getMarketMandantId(),
						aValue,
						null,
						BCcDateRange.of(null, aValidUntil),
						BCcDateRange.of(aValidSince, null)),
				BCrgPSAFSBundle.PROMOCODE_FACADE_PROMOCODEALREADYEXIST,
				BCcgFacadeTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_DETAIL_OTO.PROMO_CODE);
	}

	/**
	 * Validate promo code name
	 *
	 * @param aPromoCodeEO promo code EO
	 * @param aPromoCodeName Tested promo code name
	 * @param aValidSince the valid since
	 * @param aValidUntil the valid until
	 */
	private void validatePromoCodeName(
			BCcPromoCodeEO aPromoCodeEO,
			String aPromoCodeName,
			Date aValidSince,
			Date aValidUntil) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aPromoCodeEO,
				aPromoCodeName,
				(aValue) -> protocolDAO.getPromoCodeList(
						aPromoCodeEO.getMarketMandantId(),
						null,
						aValue,
						BCcDateRange.of(null, aValidUntil),
						BCcDateRange.of(aValidSince, null)),
				BCrgPSAFSBundle.PROMOCODE_FACADE_PROMOCODENAMEALREADYEXIST,
				BCcgFacadeTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_DETAIL_OTO.PROMO_CODE_NAME);
	}

	private void validatePromoCodeValidSince(
			BCiSessionUser aSessionUser,
			BCcPromoCodeEO aPromoCodeEO,
			Date aNewValidSince) {

		validateValue(
				aNewValidSince,
				aPromoCodeEO.getValidSince(),
				!BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.VALID_SINCE_NULLABLE,
				() -> protocolSecurityResolver.resolvePromoCodeValidSinceFieldPermissionLevel(aSessionUser, aPromoCodeEO.getPromoCodeId()),
				BCcgFacadeTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_DETAIL_OTO.VALID_SINCE);

		Date minimalValidSince = resolveMinimalPromoCodeValidSince();
		Date maximalValidSince = resolveMaximalPromoCodeValidSince(aPromoCodeEO);

		if (minimalValidSince != null && aNewValidSince.before(minimalValidSince)) {
			String minimalValidSinceValue = BCsCommonUtils.formatShortDate(
					minimalValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_DETAIL_OTO.VALID_SINCE,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROMOCODE_FASADE_PROMOCODECANTSTARTBEFORE,
							minimalValidSinceValue),
					BCnMessageType.WARNING);
		}

		if (maximalValidSince != null && aNewValidSince.after(maximalValidSince)) {
			String maximalValidSinceValue = BCsCommonUtils.formatShortDate(
					maximalValidSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_DETAIL_OTO.VALID_SINCE,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROMOCODE_FASADE_PROMOCODECANTSTARTAFTER,
							maximalValidSinceValue),
					BCnMessageType.WARNING);
		}
	}

	private void validatePromoCodeValidUntil(
			BCiSessionUser aSessionUser,
			BCcPromoCodeEO aPromoCodeEO,
			Date aNewValidUntil) {

		validateValue(
				aNewValidUntil,
				aPromoCodeEO.getValidUntil(),
				!BCcgTOConstraintMetadata.DPR_PROMO_CODE_ENTITY.VALID_UNTIL_NULLABLE,
				() -> protocolSecurityResolver.resolvePromoCodeValidUntilFieldPermissionLevel(aSessionUser, aPromoCodeEO.getPromoCodeId()),
				BCcgFacadeTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_DETAIL_OTO.VALID_UNTIL);

		Date minimalValidUntil = resolveMinimalPromoCodeValidUntil(aPromoCodeEO);
		Date maximalValidUntil = resolveMaximalPromoCodeValidUntil();

		if (minimalValidUntil != null && aNewValidUntil.before(minimalValidUntil)) {
			String minimalValidUntilValue = BCsCommonUtils.formatShortDate(
					minimalValidUntil,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_DETAIL_OTO.VALID_UNTIL,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROMOCODE_FASADE_PROMOCODECANTENDBEFORE,
							minimalValidUntilValue),
					BCnMessageType.WARNING);
		}

		if (maximalValidUntil != null && aNewValidUntil.after(maximalValidUntil)) {
			String maximalValidUntilValue = BCsCommonUtils.formatShortDate(
					maximalValidUntil,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_DETAIL_OTO.VALID_UNTIL,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROMOCODE_FASADE_PROMOCODECANTENDAFTER,
							maximalValidUntilValue),
					BCnMessageType.WARNING);
		}
	}

	private Date resolveMinimalPromoCodeValidSince() {
		return null;
	}

	private Date resolveMaximalPromoCodeValidSince(BCcPromoCodeEO aPromoCodeEO) {

		if (aPromoCodeEO == null || aPromoCodeEO.getPromoCodeId() == null) {
			return null;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Date minimalProtocolValidSince = protocolDAO.getMinimalProtocolValidSince(
				aPromoCodeEO.getMarketMandantId(),
				aPromoCodeEO.getPromoCodeId());

		Date minimalProtocolBaseConditionValidSince = protocolDAO.getMinimalProtocolBaseConditionValidSince(
				aPromoCodeEO.getMarketMandantId(),
				aPromoCodeEO.getPromoCodeId());

		Date maximalValidSince = BCsCommonUtils.resolveMinValue(minimalProtocolValidSince, minimalProtocolBaseConditionValidSince);

		return maximalValidSince;
	}

	private Date resolveMinimalPromoCodeValidUntil(BCcPromoCodeEO aPromoCodeEO) {

		if (aPromoCodeEO == null || aPromoCodeEO.getPromoCodeId() == null) {
			return null;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Date maximalProtocolValidUntil = protocolDAO.getMaximalProtocolValidUntil(
				aPromoCodeEO.getMarketMandantId(),
				aPromoCodeEO.getPromoCodeId());

		Date maximalProtocolBaseConditionValidUntil = protocolDAO.getMaximalProtocolBaseConditionValidUntil(
				aPromoCodeEO.getMarketMandantId(),
				aPromoCodeEO.getPromoCodeId());

		Date minimalValidUntil = BCsCommonUtils.resolveMaxValue(maximalProtocolValidUntil, maximalProtocolBaseConditionValidUntil);
		return minimalValidUntil;
	}

	private Date resolveMaximalPromoCodeValidUntil() {
		return null;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiPromoCodeValidationResultOTO validatePromoCodeAttributes(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aPromoCodeId,
			String aPromoCode,
			Date aValidSince,
			Date aValidUntil,
			List<BCcDataId> aSubSubChannelIdList) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcPromoCodeEO promoCodeEO = aPromoCodeId != null ? protocolDAO.getPromoCode(aPromoCodeId, LockMode.NONE) : null;

		Date minimalValidSince = resolveMinimalPromoCodeValidSince();
		Date maximalValidSince = resolveMaximalPromoCodeValidSince(promoCodeEO);
		Date minimalValidUntil = resolveMinimalPromoCodeValidUntil(promoCodeEO);
		Date maximalValidUntil = resolveMaximalPromoCodeValidUntil();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);

		List<BCiPromoCodeSubSubChannelOTO> subSubChannelList = new ArrayList<>();
		boolean isSubSubChannelSupported = resolveIsSubSubChannelSupported(marketMandantEO.getMandant());
		if (isSubSubChannelSupported && aSubSubChannelIdList != null) {
			Set<BCcSubSubChannelEO> subSubChannelSet = new HashSet<>();
			if (promoCodeEO != null) {
				subSubChannelSet = promoCodeEO.getPromoCodeSubSubChannelCollection().stream()
						.map(BCcPromoCodeSubSubChannelEO::getSubSubChannel)
						.collect(Collectors.toSet());
			}

			for (BCcDataId subSubChannelId : aSubSubChannelIdList) {
				BCcSubSubChannelEO subSubChannelEO = protocolDAO.getSubSubChannel(subSubChannelId, LockMode.NONE);
				boolean isValid = validateSubSubChannel(
						marketMandantEO,
						BCcDateRange.of(aValidSince, aValidUntil),
						subSubChannelSet,
						subSubChannelEO,
						false);
				if (isValid) {
					subSubChannelList.add(promoCodeTOHelper.fillPromoCodeSubSubChannelOTO(
							new BCcgdPromoCodeSubSubChannelOTO(), subSubChannelEO));
				}
			}
		}

		BCnPermissionLevel subSubChannelsFieldPermissionLevel = protocolSecurityResolver.resolvePromoCodeSubSubChannelListFieldPermissionLevel(
				sessionUser,
				aPromoCodeId);
		BCiPromoCodeValidationResultOTO promoCodeValidationResultOTO = promoCodeTOHelper.fillPromoCodeValidationResultOTO(
				new BCcgdPromoCodeValidationResultOTO(),
				minimalValidSince,
				maximalValidSince,
				minimalValidUntil,
				maximalValidUntil,
				subSubChannelList,
				resolveEffectiveSubSubChannelListFieldPermissionLevel(subSubChannelsFieldPermissionLevel, marketMandantEO.getMandant()));

		return promoCodeValidationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailablePromoCodeGroupList(BCcDataId aPromoCodeId, String aSearchPattern) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcDataId includedPromoCodeGroupId = null;
		if (aPromoCodeId != null) {
			BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(aPromoCodeId, LockMode.NONE);
			includedPromoCodeGroupId = promoCodeEO.getPromoCodeGroupId();
		}

		List<BCcPromoCodeGroupEO> promoCodeGroupList = protocolDAO.getPromoCodeGroupList(
				true,
				includedPromoCodeGroupId,
				aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = promoCodeGroupList.stream()
				.map(e -> promoCodeTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getPromoCodeGroupId(), e.getPromoCodeGroupName()))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolvePromoCodeSecurityCondition(
				getSessionUser(),
				true);

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);
		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantList(BCcDataId aMarketId) {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolvePromoCodeSecurityCondition(
				getSessionUser(),
				true);
		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aMarketId);

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketMandantSecurityCondition promoCodeSecurityCondition = protocolSecurityResolver.resolvePromoCodeSecurityCondition(
				sessionUser,
				false);
		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				promoCodeSecurityCondition.getMarketMandantCondition(),
				true);
		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketMandantSecurityCondition promoCodeSecurityCondition = protocolSecurityResolver.resolvePromoCodeSecurityCondition(
				sessionUser,
				false);
		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				promoCodeSecurityCondition.getMarketMandantCondition(),
				null);
		return availableMandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiPromoCodeSubSubChannelOTO> getAvailableSubSubChannelList(
			BCcDataId aMarketId,
			BCcDataId aPromoCodeId,
			Date aValidSince,
			Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Date normalizedValidSince = normalizeValidSince(aValidSince);
		Date normalizedValidUntil = normalizeValidUntil(aValidUntil);

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = protocolSecurityResolver.resolvePromoCodeSecurityCondition(
				getSessionUser(),
				false);
		validateMarket(marketMandantSecurityCondition.getMarketMandantCondition(), marketEO);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Date minimalValidUntil = currentDate.after(normalizedValidSince) ? currentDate : normalizedValidSince;

		List<BCcSubSubChannelEO> subSubChannelList = protocolDAO.getSubSubChannelList(
				marketEO.getMarketId(),
				null,
				BCcDateRange.of(null, normalizedValidUntil),
				BCcDateRange.of(minimalValidUntil, null),
				null);

		if (aPromoCodeId != null) {
			BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(aPromoCodeId, LockMode.NONE);
			promoCodeEO.getPromoCodeSubSubChannelCollection().stream()
					.map(BCcPromoCodeSubSubChannelEO::getSubSubChannel)
					.forEach(subSubChannelList::add);
		}

		List<BCiPromoCodeSubSubChannelOTO> availableSubSubChannelList = subSubChannelList.stream()
				.distinct()
				.map(aSubSubChannelEO -> promoCodeTOHelper.fillPromoCodeSubSubChannelOTO(
						new BCcgdPromoCodeSubSubChannelOTO(), aSubSubChannelEO))
				.sorted(Comparator.comparing(BCiKeyValueOTO::getText))
				.collect(Collectors.toList());

		return availableSubSubChannelList;
	}
}
