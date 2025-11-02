package com.bcpraha.prj.psafs.bl.facade.dealer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.contact.BCiContactSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerCoreService;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCcSystemTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiChangedDealerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiChangedDealerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCcgdDataDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiChangedDataDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiDataDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiNewDataDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcJobEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDealerFacade}
 * </p>
 * <p>
 * Description: Dealer facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 13.2.2013 9:23:22
 */
@Service
public class BCcDealerFacade extends BCcCommonFacade implements BCiDealerFacade {

	private static final String DEALER_ID_PARAM_NAME = "aDealerId";
	private static final String DEALER_PERSON_ID_PARAM_NAME = "aDealerPersonId";
	private static final String DEALER_DOCUMENT_ID_PARAM_NAME = "aDealerDocumentId";

	private static final Set<BCnSalesAreaType> DEALER_SALES_AREA_TYPE_SET = Set.of(BCnSalesAreaType.DEALER);

	@Autowired
	private BCiDealerSecurityResolver dealerSecurityResolver;

	@Autowired
	private BCiContactSecurityResolver contactSecurityResolver;

	@Autowired
	private BCiDealerCoreService dealerCoreService;

	@Autowired
	private BCcDealerTOHelper dealerTOHelper;

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCiDealerTOResolver dealerTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findDealers(String aSearchPattern) {
		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> dealerList = dealerTOResolver.findDealers(
				sessionUser,
				null,
				null,
				null,
				null,
				null,
				null,
				aSearchPattern,
				false);

		return dealerList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.VIEW_DEALER_LIST)
	public BCiDealerItemOTO getDealerBrowseItem(BCcDataId aDealerId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiDealerSecurityCondition dealerSecurityCondition = dealerSecurityResolver.resolveDealerSecurityCondition(sessionUser, false);
		List<BCcDataId> dealerIdList = dealerSecurityCondition.getDealerIdList();

		if (dealerIdList != null) {
			if (!dealerIdList.contains(aDealerId)) {
				throw new AccessDeniedException("The dealer [" + aDealerId + "] is not accessible for the user!");
			}
		}

		BCiDealerItemOTO dealerItemOTO = daoManager.getDealerDAO().getDealerItem(
				dealerSecurityCondition.getMarketMandantCondition(),
				aDealerId);

		if (dealerItemOTO == null) {
			throw new BCxDataNotFoundException("The dealer [" + aDealerId + "] was not found!");
		}

		return dealerItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.VIEW_DEALER_LIST)
	public BCiDealerBrowseViewOTO getDealerBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCiDealerSecurityCondition dealerSecurityCondition = dealerSecurityResolver.resolveDealerSecurityCondition(sessionUser, false);

		List<BCiDealerItemOTO> dealerList = dealerDAO.getDealerItemList(
				dealerSecurityCondition.getMarketMandantCondition(),
				dealerSecurityCondition.getDealerIdList(),
				aDataFilter);
		Long dealerCount = dealerDAO.getDealerItemCount(
				dealerSecurityCondition.getMarketMandantCondition(),
				dealerSecurityCondition.getDealerIdList(),
				aDataFilter);

		BCnPermissionLevel dealerListExportPermissionLevel = dealerSecurityResolver.resolveDealerListExportPermissionLevel(sessionUser);

		BCiDealerBrowseViewOTO dealerBrowseViewOTO = dealerTOHelper.fillDealerBrowseViewOTO(
				new BCcgdDealerBrowseViewOTO(),
				dealerList,
				dealerCount,
				dealerListExportPermissionLevel);

		return dealerBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.VIEW_DEALER_LIST)
	public BCiGridConfigurationOTO modifyDealerGridConfiguration(
			BCnDealerGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		if (BCnDealerGridViewType.DEFAULT.equals(aViewType)) {
			BCcFilterBinaryCondition<Boolean> activeCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_ACTIVE,
					BCnComparisonOperator.EQUALS,
					true);
			logicalNode.getChildList().add(activeCondition);
		}

		Set<String> fieldNameSet = createDealerGridFieldNameSet();
		Set<String> hiddenFieldNameSet = createDealerGridHiddenFieldNameSet(sessionUser);
		modifyGridConfiguration(aGridConfiguration, fieldNameSet, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	private Set<String> createDealerGridFieldNameSet() {

		Set<String> fields = Stream.of(
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.MARKET_NAME,
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.MANDANT,
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_ACTIVE,
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NUMBER,
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.WEB_DAC_NUMBER,
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.WEB_DAC_OIC,
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NAME,
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.ZIP,
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.ZIP,
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.CITY,
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.SALES_AREA_NAME,
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.RESPONSIBLE_ZONE_MANAGER_USER_NAME,
						BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_SCORING_TOOL_SUPPORTED)
				.collect(Collectors.toSet());

		return fields;
	}

	private Set<String> createDealerGridHiddenFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				null,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.MANDANT);

		return hiddenFieldNameSet;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.EXPORT_DEALER_LIST)
	public String getDealerBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createDealerBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createDealerBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiSessionUser sessionUser = getSessionUser();
		final BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> {
					BCiDealerSecurityCondition dealerSecurityCondition = dealerSecurityResolver.resolveDealerSecurityCondition(sessionUser, false);

					return dealerDAO.getDealerItemList(
							dealerSecurityCondition.getMarketMandantCondition(),
							dealerSecurityCondition.getDealerIdList(),
							filter);
				}));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.VIEW_DEALER_INFO, paramName = DEALER_ID_PARAM_NAME)
	public BCiDealerInfoOTO getDealerInfo(BCcDataId aDealerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

		BCcUserEO responsibleZoneManagerUserEO = dealerTOResolver.findResponsibleZoneManagerUser(dealerEO);

		BCiKeyValueOTO<BCcDataId, String> salesAreaOTO;
		BCcSalesAreaEO salesAreaEO = dealerEO.getSalesArea();
		if (salesAreaEO == null) {
			salesAreaOTO = null;
		}
		else {
			salesAreaOTO = systemTOHelper.fillSalesAreaKeyValueOTO(new BCcgdKeyValueOTO<>(), salesAreaEO);
		}

		BCnPermissionLevel marketFieldPermissionLevel = dealerSecurityResolver.resolveDealerMarketFieldPermissionLevel(sessionUser, aDealerId);
		BCnPermissionLevel mandantFieldPermissionLevel = dealerSecurityResolver.resolveDealerMandantFieldPermissionLevel(
				sessionUser,
				aDealerId);

		BCiDealerInfoOTO dealerInfoOTO = dealerTOHelper.fillDealerInfoOTO(
				new BCcgdDealerInfoOTO(),
				dealerEO,
				responsibleZoneManagerUserEO,
				salesAreaOTO,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel);

		return dealerInfoOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.VIEW_DEALER, paramName = DEALER_ID_PARAM_NAME)
	public BCiDealerDetailOTO getDealerDetail(BCcDataId aDealerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);
		BCcUserEO responsibleZoneManagerUserEO = dealerTOResolver.findResponsibleZoneManagerUser(dealerEO);

		BCiKeyValueOTO<BCcDataId, String> salesAreaOTO;
		BCcSalesAreaEO salesAreaEO = dealerEO.getSalesArea();
		if (salesAreaEO == null) {
			salesAreaOTO = null;
		}
		else {
			salesAreaOTO = systemTOHelper.fillSalesAreaKeyValueOTO(new BCcgdKeyValueOTO<>(), salesAreaEO);
		}

		boolean isScoringToolSupported = resolveEffectiveIsScoringToolSupported(dealerEO);

		BCnPermissionLevel dealerContactListViewingPermissionLevel = contactSecurityResolver.resolveContactListViewingPermissionLevel(
				sessionUser,
				aDealerId,
				null);
		BCnPermissionLevel dealerPersonViewingPermissionLevel = dealerSecurityResolver.resolveDealerPersonListViewingPermissionLevel(
				sessionUser,
				aDealerId);
		BCnPermissionLevel dealerDocumentListViewingPermissionLevel = dealerSecurityResolver.resolveDealerDocumentListViewingPermissionLevel(
				sessionUser,
				aDealerId);
		BCnPermissionLevel dealerCareDateViewingPermissionLevel = dealerSecurityResolver.resolveDealerCareDataViewingPermissionLevel(
				sessionUser,
				aDealerId);

		BCnPermissionLevel marketFieldPermissionLevel = dealerSecurityResolver.resolveDealerMarketFieldPermissionLevel(sessionUser, aDealerId);
		BCnPermissionLevel mandantFieldPermissionLevel = dealerSecurityResolver.resolveDealerMandantFieldPermissionLevel(
				sessionUser,
				aDealerId);

		BCiDealerDetailOTO dealerDetailOTO = dealerTOHelper.fillDealerDetailOTO(
				new BCcgdDealerDetailOTO(),
				dealerEO,
				responsibleZoneManagerUserEO,
				salesAreaOTO,
				isScoringToolSupported,
				dealerContactListViewingPermissionLevel,
				dealerPersonViewingPermissionLevel,
				dealerDocumentListViewingPermissionLevel,
				dealerCareDateViewingPermissionLevel,
				marketFieldPermissionLevel,
				mandantFieldPermissionLevel);

		return dealerDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.VIEW_DEALER_CARE_DATA, paramName = DEALER_ID_PARAM_NAME)
	public BCiDealerCareDataOTO getDealerCareData(BCcDataId aDealerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

		BCiDealerCareDataOTO dealerCareDataOTO = resolveDealerCareData(sessionUser, dealerEO);
		return dealerCareDataOTO;
	}

	/**
	 * Resolves dealer care data
	 *
	 * @param aSessionUser Session user
	 * @param aDealerEO Dealer EO
	 * @return dealer care data
	 */
	private BCiDealerCareDataOTO resolveDealerCareData(BCiSessionUser aSessionUser, BCcDealerEO aDealerEO) {

		BCcSalesAreaEO salesAreaEO = aDealerEO.getSalesArea();
		BCcSalesAreaEO preferredSalesAreaEO = aDealerEO.getPreferredSalesArea();

		BCiSalesAreaAssigmentOTO salesAreaOTO = salesAreaEO != null ? systemTOResolver.getSalesAreaAssigment(salesAreaEO, true) : null;
		BCiSalesAreaAssigmentOTO preferredSalesAreaOTO =
				preferredSalesAreaEO != null ? systemTOResolver.getSalesAreaAssigment(preferredSalesAreaEO, true) : null;

		BCcUserEO responsibleZoneManagerUserEO = dealerTOResolver.findResponsibleZoneManagerUser(aDealerEO);
		BCcDataId dealerId = aDealerEO.getDealerId();

		BCnPermissionLevel isScoringToolSupportedFieldPermissionLevel =
				dealerSecurityResolver.resolveDealerIsScoringToolSupportedFieldPermissionLevel(aSessionUser, aDealerEO.getDealerId());
		BCnPermissionLevel dealerCareDataModificationPermissionLevel = dealerSecurityResolver.resolveDealerCareDataModificationPermissionLevel(
				aSessionUser,
				dealerId);

		BCiDealerCareDataOTO dealerCareDataOTO = dealerTOHelper.fillDealerCareDataOTO(
				new BCcgdDealerCareDataOTO(),
				aDealerEO,
				salesAreaOTO,
				preferredSalesAreaOTO,
				responsibleZoneManagerUserEO,
				isScoringToolSupportedFieldPermissionLevel,
				dealerCareDataModificationPermissionLevel);

		return dealerCareDataOTO;
	}

	private boolean resolveEffectiveIsScoringToolSupported(BCcDealerEO aDealerEO) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcDataId marketMandantId = aDealerEO.getMarketMandant().getMarketMandantId();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(marketMandantId);
		boolean isScoringToolSupported = systemConfigurationEO.isScoringToolSupported() &&
				(systemConfigurationEO.isScoringToolSupportedForAllDealers() || aDealerEO.isScoringToolSupported());

		return isScoringToolSupported;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.MODIFY_DEALER_CARE_DATA, paramName = "aChangedDealerCareDataITO.dealerId")
	@EntityLock(entityClass = BCcDealerEO.class, idParamName = "aChangedDealerCareDataITO.dealerId")
	public void modifyDealerCareData(BCiChangedDealerCareDataITO aChangedDealerCareDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		/* Data loading */
		BCcDataId dealerId = aChangedDealerCareDataITO.getDealerId();
		BCcDealerEO dealerEO = dealerDAO.getDealer(dealerId, LockMode.PESSIMISTIC_WRITE);

		updateDealerCareData(dealerEO, aChangedDealerCareDataITO);

		/* Fill dealer EO */
		dealerEO.setChangeTimestamp(aChangedDealerCareDataITO.getChangeTimestamp());
	}

	/**
	 * Updates dealer care data
	 *
	 * @param aDealerEO Dealer EO
	 * @param aDealerCareDataITO Source data
	 */
	private void updateDealerCareData(BCcDealerEO aDealerEO, BCiDealerCareDataITO aDealerCareDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSalesAreaEO preferredSalesAreaEO;
		if (aDealerCareDataITO.getPreferredSalesAreaId() == null) {
			preferredSalesAreaEO = null;
		}
		else {
			preferredSalesAreaEO = systemDAO.getSalesArea(aDealerCareDataITO.getPreferredSalesAreaId(), LockMode.NONE);
		}

		/* Data validation */
		validatePreferredSalesArea(preferredSalesAreaEO, aDealerEO.getPreferredSalesArea(), aDealerEO, BCnPermissionLevel.ENABLED);

		/* Fill dealer EO */
		aDealerEO.setPreferredSalesArea(preferredSalesAreaEO);

		validateAndUpdateValue(
				aDealerCareDataITO.getIsScoringToolSupported(),
				aDealerEO.isScoringToolSupported(),
				!BCcgMetadata.DSY_DEALER_ENTITY.IS_SCORING_TOOL_SUPPORTED_NULLABLE,
				() -> dealerSecurityResolver.resolveDealerIsScoringToolSupportedFieldPermissionLevel(getSessionUser(), aDealerEO.getDealerId()),
				BCcgFacadeTOMetadata.DEALER_DEALER_CARE_DATA_OTO.IS_SCORING_TOOL_SUPPORTED,
				aDealerEO::setScoringToolSupported,
				false);
	}

	/**
	 * Validates preferred sales area
	 *
	 * @param aNewSalesAreaEO New sales area EO
	 * @param aOldSalesAreaEO Old sales area EO
	 * @param aDealerEO Dealer EO
	 * @param aPreferredSalesAreaPermissionLevel The permission level for modification of the preferred sales area
	 */
	private void validatePreferredSalesArea(
			BCcSalesAreaEO aNewSalesAreaEO,
			BCcSalesAreaEO aOldSalesAreaEO,
			BCcDealerEO aDealerEO,
			BCnPermissionLevel aPreferredSalesAreaPermissionLevel) {
		if (!BCnPermissionLevel.ENABLED.equals(aPreferredSalesAreaPermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aNewSalesAreaEO, aOldSalesAreaEO)) {
				throw new AccessDeniedException("The preferred sales area can't be changed!");
			}
		}

		if (aNewSalesAreaEO == null) {
			return;
		}

		BCsFacadeValidationUtils.validateMarketMandantContext(aDealerEO.getMarketMandant(), aNewSalesAreaEO);
		BCsFacadeValidationUtils.validateSalesAreaType(aNewSalesAreaEO, DEALER_SALES_AREA_TYPE_SET);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.UPDATE_DEALERS)
	public void updateDealers() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		List<BCcMarketMandantEO> marketMandantList = systemDAO.getMarketMandantList(null, null);
		List<BCcDataId> marketMandantIdList = marketMandantList.stream().map(BCcMarketMandantEO::getMarketMandantId).collect(Collectors.toList());

		BCcDateRange dateRange = BCcDateRange.of(null, BCsDateTimeUtils.createCurrentDate());
		getParallelStreamProvider().executeParallelOperations(
				marketMandantIdList,
				aMarketMandantId -> BCsConcurrencyUtils.processedPagedBatch(
						(BCcDataId aLastId, Integer aRecordCount) -> dealerDAO.getDealerIdList(
								aMarketMandantId,
								true,
								dateRange,
								aLastId,
								aRecordCount),
						aDealerIdList -> {

							List<BCcDealerEO> dealerList = dealerDAO.getDealerList(
									null,
									null,
									null,
									null,
									aDealerIdList,
									null,
									null,
									null,
									null,
									null,
									null,
									null);

							BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

							for (BCcDealerEO dealerEO : dealerList) {
								dealerCoreService.updateDealerActivity(modificationContext, dealerEO.getDealerId());
							}

						},
						1000,
						50,
						getTransactionalConcurrencyMediator(), BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND),
				aDataId -> "Dealer update [" + aDataId + "]!");

	}


	/* Dealer persons */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findDealerPersons(BCcDataId aDealerId, String aSearchPattern, Boolean aActive) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		List<BCcDealerPersonEO> recordList = dealerDAO.resolveDealerPersonList(aDealerId, aSearchPattern, aActive, null);

		List<BCiKeyValueOTO<BCcDataId, String>> dealerPersonList = new ArrayList<>();
		for (BCcDealerPersonEO dealerPersonEO : recordList) {
			BCiKeyValueOTO<BCcDataId, String> keyValueOTO = dealerTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					dealerPersonEO.getDealerPersonId(),
					BCsCommonUtils.resolveDisplayName(dealerPersonEO.getFirstName(), dealerPersonEO.getLastName()));

			dealerPersonList.add(keyValueOTO);
		}

		return dealerPersonList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.VIEW_DEALER_PERSON_LIST, paramName = DEALER_ID_PARAM_NAME)
	public BCiDealerPersonBrowseViewOTO getDealerPersonBrowseView(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		List<BCiDealerPersonItemOTO> dealerPersonItemList = dealerDAO.getDealerPersonItemList(aDealerId, aDataFilter);
		Long dealerPersonCount = dealerDAO.getDealerPersonItemCount(aDealerId, aDataFilter);

		BCnPermissionLevel dealerPersonListExportPermissionLevel = dealerSecurityResolver.resolveDealerPersonListExportPermissionLevel(
				sessionUser,
				aDealerId);
		BCnPermissionLevel dealerPersonsModificationPermissionLevel = dealerSecurityResolver.resolveDealerPersonsModificationPermissionLevel(
				sessionUser,
				aDealerId);

		BCiDealerPersonBrowseViewOTO dealerPersonBrowseViewOTO = dealerTOHelper.fillDealerPersonBrowseViewOTO(
				new BCcgdDealerPersonBrowseViewOTO(),
				dealerPersonItemList,
				dealerPersonCount,
				dealerPersonsModificationPermissionLevel,
				dealerPersonListExportPermissionLevel);

		return dealerPersonBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.VIEW_DEALER_PERSON_LIST, paramName = DEALER_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyDealerPersonConfiguration(
			BCcDataId aDealerId,
			BCnDealerPersonGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		modifyGridConfiguration(aGridConfiguration, null, null, null);
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.EXPORT_DEALER_PERSON_LIST, paramName = DEALER_ID_PARAM_NAME)
	public String getDealerPersonBrowseExportAsyncProcess(final BCcDataId aDealerId, final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createDealerPersonBrowseExport(
				aDealerId,
				aFilter,
				aProcessTask));

		return pId;
	}

	/**
	 * @param aDealerId identifier of the dealer
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createDealerPersonBrowseExport(
			final BCcDataId aDealerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getDealerDAO().getDealerPersonItemList(aDealerId, filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.VIEW_DEALER_PERSON, paramName = DEALER_PERSON_ID_PARAM_NAME)
	public BCiDealerPersonDetailOTO getDealerPersonDetail(BCcDataId aDealerPersonId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerPersonEO dealerPersonEO = dealerDAO.getDealerPerson(aDealerPersonId, LockMode.NONE);

		BCnPermissionLevel dealerPersonModificationPermissionLevel = dealerSecurityResolver.resolveDealerPersonModificationPermissionLevel(
				sessionUser,
				aDealerPersonId);

		BCiDealerPersonDetailOTO dealerPersonDetailOTO = dealerTOHelper.fillDealerPersonDetailOTO(
				new BCcgdDealerPersonDetailOTO(),
				dealerPersonEO,
				dealerPersonModificationPermissionLevel);

		return dealerPersonDetailOTO;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.MODIFY_DEALER_PERSON, paramName = "aChangedDealerPersonITO.dealerPersonId")
	@EntityLock(entityClass = BCcDealerPersonEO.class, idParamName = "aChangedDealerPersonITO.dealerPersonId")
	public void modifyDealerPerson(BCiChangedDealerPersonITO aChangedDealerPersonITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId dealerPersonId = aChangedDealerPersonITO.getDealerPersonId();
		BCcDealerPersonEO dealerPersonEO = dealerDAO.getDealerPerson(dealerPersonId, LockMode.PESSIMISTIC_WRITE);

		BCcSalutationEO salutationEO;
		BCcDataId salutationId = aChangedDealerPersonITO.getSalutationId();
		if (salutationId == null) {
			salutationEO = null;
		}
		else {
			salutationEO = systemDAO.getSalutation(salutationId);

		}

		BCcJobEO jobEO;
		BCcDataId jobId = aChangedDealerPersonITO.getJobId();
		if (jobId == null) {
			jobEO = null;
		}
		else {
			jobEO = systemDAO.getJob(jobId);

		}

		validateDealerPersonJob(jobEO);

		/* Fill dealer person EO */
		dealerPersonEO.setSalutation(salutationEO);
		dealerPersonEO.setEmail(aChangedDealerPersonITO.getEmail());
		dealerPersonEO.setPhone(aChangedDealerPersonITO.getPhone());
		dealerPersonEO.setMobile(aChangedDealerPersonITO.getMobile());
		dealerPersonEO.setJob(jobEO);
		dealerPersonEO.setChangeTimestamp(aChangedDealerPersonITO.getChangeTimestamp());
	}

	/**
	 * Validates the dealer person job
	 *
	 * @param aJobEO Job EO
	 */
	private void validateDealerPersonJob(BCcJobEO aJobEO) {
		if (aJobEO == null) {
			return;
		}

		if (!aJobEO.isDealerJob()) {
			throw new BCxInvalidDataException("Invalid job [" + aJobEO.getJobName() + "]. Only the dealer jobs are allowed!");
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.VIEW_DEALER_DOCUMENT_LIST, paramName = DEALER_ID_PARAM_NAME)
	public BCiDealerDocumentBrowseViewOTO getDealerDocumentBrowseView(
			BCcDataId aDealerId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		List<BCiDealerDocumentItemOTO> dealerDocumentItemList = dealerDAO.getDealerDocumentItemList(aDealerId, aDataFilter);
		Long documentItemCount = dealerDAO.getDealerDocumentItemCount(aDealerId, aDataFilter);

		BCnPermissionLevel dealerDocumentCreationPermissionLevel = dealerSecurityResolver.resolveDealerDocumentCreationPermissionLevel(
				sessionUser,
				aDealerId);
		BCnPermissionLevel dealerDocumentListExportPermissionLevel = dealerSecurityResolver.resolveDealerDocumentListExportPermissionLevel(
				sessionUser,
				aDealerId);

		BCiDealerDocumentBrowseViewOTO dealerDocumentBrowseViewOTO = dealerTOHelper.fillDealerDocumentBrowseViewOTO(
				new BCcgdDealerDocumentBrowseViewOTO(),
				dealerDocumentItemList,
				documentItemCount,
				dealerDocumentCreationPermissionLevel,
				dealerDocumentListExportPermissionLevel);
		return dealerDocumentBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.VIEW_DEALER_DOCUMENT_LIST, paramName = DEALER_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyDealerDocumentConfiguration(
			BCcDataId aDealerId,
			BCnDealerDocumentGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		modifyGridConfiguration(aGridConfiguration, null, null, null);
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.EXPORT_DEALER_DOCUMENT_LIST, paramName = DEALER_ID_PARAM_NAME)
	public String getDealerDocumentBrowseExportAsyncProcess(final BCcDataId aDealerId, final BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createDealerDocumentBrowseExport(
				aDealerId,
				aFilter,
				aProcessTask));
		return pId;
	}

	/**
	 * @param aDealerId identifier of the dealer
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createDealerDocumentBrowseExport(
			final BCcDataId aDealerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {

					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
						return dealerDAO.getDealerDocumentItemList(aDealerId, aFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aFilter) {
						return 0L;
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.VIEW_DEALER_DOCUMENT, paramName = DEALER_DOCUMENT_ID_PARAM_NAME)
	public BCiDataDocumentDetailOTO getDealerDocumentDetail(BCcDataId aDealerDocumentId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerDocumentEO dealerDocumentEO = dealerDAO.getDealerDocument(aDealerDocumentId, LockMode.NONE);

		BCnPermissionLevel dealerDocumentModificationPermissionLevel = dealerSecurityResolver.resolveDealerDocumentModificationPermissionLevel(
				sessionUser,
				aDealerDocumentId);
		BCnPermissionLevel dealerDocumentDeletionPermissionLevel = dealerSecurityResolver.resolveDealerDocumentDeletionPermissionLevel(
				sessionUser,
				aDealerDocumentId);

		BCiDataDocumentDetailOTO dealerDocumentDetailOTO = dealerTOHelper.fillDealerDocumentDetailOTO(
				new BCcgdDataDocumentDetailOTO(),
				dealerDocumentEO,
				dealerDocumentModificationPermissionLevel,
				dealerDocumentDeletionPermissionLevel);
		return dealerDocumentDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.CREATE_DEALER_DOCUMENT, paramName = DEALER_ID_PARAM_NAME)
	public BCiDataDocumentDetailOTO getDealerDocumentDetailForNewDealerDocument(BCcDataId aDealerId) {

		BCnPermissionLevel dealerDocumentModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel dealerDocumentDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiDataDocumentDetailOTO dealerDocumentDetailOTO = dealerTOHelper.fillDealerDocumentDetailOTOForNewDealerDocument(
				new BCcgdDataDocumentDetailOTO(),
				dealerDocumentModificationPermissionLevel,
				dealerDocumentDeletionPermissionLevel);
		return dealerDocumentDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.CREATE_DEALER_DOCUMENT, paramName = "aNewDealerDocumentITO.dataId")
	@EntityLock(entityClass = BCcDealerEO.class, idParamName = "aNewDealerDocumentITO.dataId")
	public BCcDataId createDealerDocument(BCiNewDataDocumentITO aNewDealerDocumentITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aNewDealerDocumentITO.getDataId(), LockMode.PESSIMISTIC_WRITE);

		BCcDocumentEO documentEO;
		if (aNewDealerDocumentITO.getDocumentId() == null) {
			documentEO = null;
		}
		else {
			documentEO = resourceDAO.getDocument(aNewDealerDocumentITO.getDocumentId());
			documentEO.setTemporal(false);
		}

		Collection<BCcDealerDocumentEO> dealerDocumentCollection = dealerEO.getDealerDocumentCollection();
		int lastSortOrder = 0;
		for (BCcDealerDocumentEO dealerDocumentEO : dealerDocumentCollection) {
			if (lastSortOrder < dealerDocumentEO.getSortOrder()) {
				lastSortOrder = dealerDocumentEO.getSortOrder();
			}
		}

		BCcDealerDocumentEO newDealerDocumentEO = new BCcDealerDocumentEO();
		newDealerDocumentEO.setDealer(dealerEO);
		newDealerDocumentEO.setKeyword(aNewDealerDocumentITO.getKeyword());
		newDealerDocumentEO.setDescription(aNewDealerDocumentITO.getDescription());
		newDealerDocumentEO.setDocument(documentEO);
		newDealerDocumentEO.setSortOrder(lastSortOrder + 1);

		newDealerDocumentEO = dealerDAO.insertDealerDocument(newDealerDocumentEO);
		return newDealerDocumentEO.getDealerDocumentId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.MODIFY_DEALER_DOCUMENT, paramName = "aChangedDealerDocumentITO.dataDocumentId")
	@EntityLock(entityClass = BCcDealerDocumentEO.class, idParamName = "aChangedDealerDocumentITO.dataDocumentId")
	public void modifyDealerDocument(BCiChangedDataDocumentITO aChangedDealerDocumentITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcDealerDocumentEO dealerDocumentEO = dealerDAO.getDealerDocument(
				aChangedDealerDocumentITO.getDataDocumentId(),
				LockMode.PESSIMISTIC_WRITE);

		BCcDocumentEO documentEO;
		if (aChangedDealerDocumentITO.getDocumentId() == null) {
			documentEO = null;
		}
		else {
			documentEO = resourceDAO.getDocument(aChangedDealerDocumentITO.getDocumentId());
			documentEO.setTemporal(false);
		}

		dealerDocumentEO.setKeyword(aChangedDealerDocumentITO.getKeyword());
		dealerDocumentEO.setDescription(aChangedDealerDocumentITO.getDescription());
		dealerDocumentEO.setDocument(documentEO);
		dealerDocumentEO.setChangeTimestamp(aChangedDealerDocumentITO.getChangeTimestamp());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.DELETE_DEALER_DOCUMENT, paramName = DEALER_DOCUMENT_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcDealerDocumentEO.class, idParamName = DEALER_DOCUMENT_ID_PARAM_NAME)
	public void deleteDealerDocument(BCcDataId aDealerDocumentId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerDocumentEO dealerDocumentEO = dealerDAO.getDealerDocument(aDealerDocumentId, LockMode.PESSIMISTIC_WRITE);

		dealerDAO.deleteDealerDocument(dealerDocumentEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.MODIFY_DEALER_CARE_DATA, paramName = DEALER_ID_PARAM_NAME)
	public List<BCiSalesAreaAssigmentOTO> getAvailableSalesAreaAssigmentList(BCcDataId aDealerId, String aSearchPattern) {

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);
		BCnDealerBusinessType usedBusinessType = dealerEO.getUsedBusinessType();

		List<BCiSalesAreaAssigmentOTO> saleAreaAssigmentList = systemTOResolver.getSalesAreaAssigmentList(
				dealerEO.getMarketMandantId(),
				DEALER_SALES_AREA_TYPE_SET,
				usedBusinessType == null ? null : Set.of(usedBusinessType),
				true,
				aSearchPattern);

		return saleAreaAssigmentList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiDealerSecurityCondition dealerSecurityCondition = dealerSecurityResolver.resolveDealerSecurityCondition(getSessionUser(), false);
		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				dealerSecurityCondition.getMarketMandantCondition(),
				true);
		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiDealerSecurityCondition dealerSecurityCondition = dealerSecurityResolver.resolveDealerSecurityCondition(getSessionUser(), false);
		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				dealerSecurityCondition.getMarketMandantCondition(),
				null);
		return availableMandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterSalesAreaNameList() {

		BCiDealerSecurityCondition dealerSecurityCondition = dealerSecurityResolver.resolveDealerSecurityCondition(getSessionUser(), false);
		List<BCiKeyValueOTO<String, String>> availableSalesAreaNameList = systemTOResolver.getAvailableSalesAreaNameList(
				dealerSecurityCondition.getMarketMandantCondition(),
				DEALER_SALES_AREA_TYPE_SET);

		return availableSalesAreaNameList;
	}

}
