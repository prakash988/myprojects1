package com.bcpraha.prj.psafs.bl.facade.dealer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.ArrayUtils;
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
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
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
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerPersonItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.contact.BCiContactSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdOtherMandantDataLinkOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinkOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdDealerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiChangedDealerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiChangedDealerITO;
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
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcJobEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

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

	@Autowired
	private BCiDealerSecurityResolver dealerSecurityResolver;

	@Autowired
	private BCiContactSecurityResolver contactSecurityResolver;

	@Autowired
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Autowired
	private BCcDealerTOHelper dealerTOHelper;

	@Autowired
	private BCiDealerTOResolver dealerTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findDealers(String aSearchPattern) {
		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> dealerList = findDealers(sessionUser.getCurrentMandant(), aSearchPattern);
		return dealerList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findDealers(BCnMandant aMandant, String aSearchPattern) {
		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> dealerList = dealerTOResolver.findDealers(
				sessionUser,
				aMandant,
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
		BCcDataId[] dealerIds = dealerSecurityCondition.getDealerIds();

		if (dealerIds != null) {
			if (!ArrayUtils.contains(dealerIds, aDealerId)) {
				throw new AccessDeniedException("The dealer [" + aDealerId + "] is not accessible for the user!");
			}
		}

		BCiDealerItemOTO dealerItemOTO = daoManager.getDealerDAO().getDealerItem(
				sessionUser.getCurrentMandantId(),
				aDealerId,
				dealerSecurityCondition.getIsDealerBroker());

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
				sessionUser.getCurrentMandantId(),
				dealerSecurityCondition.getDealerIds(),
				dealerSecurityCondition.getIsDealerBroker(),
				aDataFilter);
		Long dealerCount = dealerDAO.getDealerCount(
				sessionUser.getCurrentMandantId(),
				dealerSecurityCondition.getDealerIds(),
				dealerSecurityCondition.getIsDealerBroker(),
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

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();

		if (BCnDealerGridViewType.DEFAULT.equals(aViewType)) {
			BCcFilterBinaryCondition<Boolean> activeCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_ACTIVE,
					BCnComparisonOperator.EQUALS,
					true);
			logicalNode.getChildList().add(activeCondition);
		}

		modifyGridConfiguration(aGridConfiguration, createDealerGridFieldNameSet(getSessionUser()), null, null);

		return aGridConfiguration;
	}

	private Set<String> createDealerGridFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> fields = Stream.of(
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.IS_ACTIVE,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NUMBER,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.DEALER_NAME,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.ZIP,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.ZIP,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.CITY,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.KAM_SALES_AREA_NAME,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.SALES_AREA_NAME,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.KAM_SALES_AREA_NAME,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.SALES_AREA_NAME,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME,
				BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME)
				.collect(Collectors.toSet());

		BCnPermissionLevel usedCarDealerTypeNameViewingPermissionLevel = dealerSecurityResolver.resolveUsedCarDealerTypeNameViewingPermissionLevel(
				aSessionUser,
				null);
		if (BCnPermissionLevel.ENABLED.equals(usedCarDealerTypeNameViewingPermissionLevel)) {
			fields.add(BCcgTOMetadata.DEALER_DEALER_ITEM_OTO.USED_CAR_DEALER_TYPE_NAME);
		}

		return fields;

	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.EXPORT_DEALER_LIST)
	public String getDealerBrowseExportAsyncProcess(final BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createDealerBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.EXPORT_DEALER_LIST)
	public BCcDataId getDealerBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createDealerBrowseExport(aFilter, null);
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
							sessionUser.getCurrentMandantId(),
							dealerSecurityCondition.getDealerIds(),
							dealerSecurityCondition.getIsDealerBroker(),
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

		BCcUserEO salesAreaResponsibleKamUserEO = dealerTOResolver.findSalesAreaResponsibleKamUser(dealerEO);
		BCcUserEO salesAreaResponsibleB2bUserEO = dealerTOResolver.findSalesAreaResponsibleB2bUser(dealerEO);

		BCnPermissionLevel usedCarDealerTypeNameViewingPermissionLevel = dealerSecurityResolver.resolveUsedCarDealerTypeNameViewingPermissionLevel(
				sessionUser,
				aDealerId);

		BCiDealerInfoOTO dealerInfoOTO = dealerTOHelper.fillDealerInfoOTO(
				new BCcgdDealerInfoOTO(),
				dealerEO,
				salesAreaResponsibleKamUserEO,
				salesAreaResponsibleB2bUserEO,
				usedCarDealerTypeNameViewingPermissionLevel);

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
		BCcUserEO salesAreaResponsibleKamUserEO = dealerTOResolver.findSalesAreaResponsibleKamUser(dealerEO);
		BCcUserEO salesAreaResponsibleB2bUserEO = dealerTOResolver.findSalesAreaResponsibleB2bUser(dealerEO);

		BCnPermissionLevel dealerOtherMandantViewingPermissionLevel = dealerSecurityResolver.resolveDealerOtherMandantViewingPermissionLevel(
				sessionUser,
				aDealerId);

		List<BCiOtherMandantDataLinkOTO<BCiDealerInfoOTO>> otherMandantDealerLinkList = new ArrayList<>();
		if (BCnPermissionLevel.ENABLED.equals(dealerOtherMandantViewingPermissionLevel)) {

			List<BCcDealerEO> linkedDealerList = dealerDAO.getLinkedDealerList(aDealerId);
			if (linkedDealerList.isEmpty()) {
				throw new BCxDataNotFoundException("The linked dealer was not found!");
			}

			for (BCcDealerEO linkedDealerEO : linkedDealerList) {

				BCcDataId linkedDealerId = linkedDealerEO.getDealerId();
				String linkedDealerLabel = BCsCommonUtils.resolveDealerNameAndNumber(
						linkedDealerEO.getDealerName(),
						linkedDealerEO.getDealerNumber());
				BCnMandant linkedMandant = linkedDealerEO.getMandant().getMandant();

				BCcUserEO linkedSalesAreaResponsibleKamUserEO = dealerTOResolver.findSalesAreaResponsibleKamUser(linkedDealerEO);
				BCcUserEO linkedSalesAreaResponsibleB2bUserEO = dealerTOResolver.findSalesAreaResponsibleB2bUser(linkedDealerEO);

				BCnPermissionLevel usedCarDealerTypeNameViewingPermissionLevel = dealerSecurityResolver.resolveUsedCarDealerTypeNameViewingPermissionLevel(
						sessionUser,
						linkedDealerId);

				BCiDealerInfoOTO linkedDealerInfoOTO = dealerTOHelper.fillDealerInfoOTO(
						new BCcgdDealerInfoOTO(),
						linkedDealerEO,
						linkedSalesAreaResponsibleKamUserEO,
						linkedSalesAreaResponsibleB2bUserEO,
						usedCarDealerTypeNameViewingPermissionLevel);

				BCiOtherMandantDataLinkOTO<BCiDealerInfoOTO> otherMandantDealerLinkOTO = dealerTOHelper.fillOtherMandantDataLinkOTO(
						new BCcgdOtherMandantDataLinkOTO<>(),
						sessionUser,
						linkedDealerId,
						linkedDealerLabel,
						linkedDealerInfoOTO,
						linkedMandant,
						dealerOtherMandantViewingPermissionLevel);

				otherMandantDealerLinkList.add(otherMandantDealerLinkOTO);
			}
		}

		BCiOtherMandantDataLinksOTO<BCiDealerInfoOTO> otherMandantDealerLinksOTO = dealerTOHelper.fillOtherMandantDataLinksOTO(
				new BCcgdOtherMandantDataLinksOTO<>(),
				otherMandantDealerLinkList,
				dealerOtherMandantViewingPermissionLevel);

		BCnPermissionLevel dealerModificationPermissionLevel = dealerSecurityResolver.resolveDealerModificationPermissionLevel(
				sessionUser,
				aDealerId);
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

		BCnPermissionLevel usedCarDealerTypeNameViewingPermissionLevel = dealerSecurityResolver.resolveUsedCarDealerTypeNameViewingPermissionLevel(
				sessionUser,
				aDealerId);

		BCiDealerDetailOTO dealerDetailOTO = dealerTOHelper.fillDealerDetailOTO(
				new BCcgdDealerDetailOTO(),
				dealerEO,
				salesAreaResponsibleKamUserEO,
				salesAreaResponsibleB2bUserEO,
				otherMandantDealerLinksOTO,
				dealerModificationPermissionLevel,
				dealerContactListViewingPermissionLevel,
				dealerPersonViewingPermissionLevel,
				dealerDocumentListViewingPermissionLevel,
				dealerCareDateViewingPermissionLevel,
				usedCarDealerTypeNameViewingPermissionLevel);

		return dealerDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.MODIFY_DEALER, paramName = "aChangedDealerITO.dealerId")
	public void modifyDealer(BCiChangedDealerITO aChangedDealerITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		/* Data loading */
		BCcDataId dealerId = aChangedDealerITO.getDealerId();
		BCcDealerEO dealerEO = dealerDAO.getDealer(dealerId, LockMode.PESSIMISTIC_WRITE);

		/* Fill dealer EO */
		dealerEO.setChangeTimestamp(aChangedDealerITO.getChangeTimestamp());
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

		BCcUserEO salesAreaResponsibleKamUserEO = dealerTOResolver.findSalesAreaResponsibleKamUser(aDealerEO);
		BCcUserEO salesAreaResponsibleB2bUserEO = dealerTOResolver.findSalesAreaResponsibleB2bUser(aDealerEO);

		BCcDataId dealerId = aDealerEO.getDealerId();

		BCnPermissionLevel dealerCareDataModificationPermissionLevel = dealerSecurityResolver.resolveDealerCareDataModificationPermissionLevel(
				aSessionUser,
				dealerId);
		BCnPermissionLevel kamSalesAreaGenerationReportPermissionLevel = systemSecurityResolver.resolveKamSalesAreaReportGenerationPermissionLevel(
				aSessionUser);

		BCiDealerCareDataOTO dealerCareDataOTO = dealerTOHelper.fillDealerCareDataOTO(
				new BCcgdDealerCareDataOTO(),
				aDealerEO,
				salesAreaResponsibleKamUserEO,
				salesAreaResponsibleB2bUserEO,
				dealerCareDataModificationPermissionLevel,
				kamSalesAreaGenerationReportPermissionLevel);
		return dealerCareDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.MODIFY_DEALER_CARE_DATA, paramName = "aChangedDealerCareDataITO.dealerId")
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
			preferredSalesAreaEO = systemDAO.getSalesArea(aDealerCareDataITO.getPreferredSalesAreaId());
		}

		BCcSalesAreaEO preferredKamSalesAreaEO;
		if (aDealerCareDataITO.getPreferredKamSalesAreaId() == null) {
			preferredKamSalesAreaEO = null;
		}
		else {
			preferredKamSalesAreaEO = systemDAO.getSalesArea(aDealerCareDataITO.getPreferredKamSalesAreaId());
		}

		/* Data validation */
		validatePreferredSalesArea(preferredSalesAreaEO, aDealerEO.getPreferredSalesArea(), aDealerEO, false, BCnPermissionLevel.ENABLED);
		validatePreferredSalesArea(preferredKamSalesAreaEO, aDealerEO.getPreferredKamSalesArea(), aDealerEO, true, BCnPermissionLevel.ENABLED);

		/* Fill dealer EO */
		aDealerEO.setPreferredSalesArea(preferredSalesAreaEO);
		aDealerEO.setPreferredKamSalesArea(preferredKamSalesAreaEO);
	}

	/**
	 * Validates preferred sales area
	 *
	 * @param aNewSalesAreaEO New sales area EO
	 * @param aOldSalesAreaEO Old sales area EO
	 * @param aDealerEO Dealer EO
	 * @param aIsKamSalesArea is sales KAM area expected
	 * @param aPreferredSalesAreaPermissionLevel The permission level for modification of the preferred sales area
	 */
	private void validatePreferredSalesArea(
			BCcSalesAreaEO aNewSalesAreaEO,
			BCcSalesAreaEO aOldSalesAreaEO,
			BCcDealerEO aDealerEO,
			boolean aIsKamSalesArea,
			BCnPermissionLevel aPreferredSalesAreaPermissionLevel) {
		if (!BCnPermissionLevel.ENABLED.equals(aPreferredSalesAreaPermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aNewSalesAreaEO, aOldSalesAreaEO)) {
				throw new AccessDeniedException("The preferred" + (aIsKamSalesArea ? " KAM " : " ") + "sales area can't be changed!");
			}
		}

		if (aNewSalesAreaEO == null) {
			return;
		}

		if (!BCsObjectUtils.objectsEqual(aNewSalesAreaEO.getMandant(), aDealerEO.getMandant())) {
			throw new BCxInvalidDataException(
					"Invalid preferred" + (aIsKamSalesArea ? " KAM " : " ") + "sales area [" + aNewSalesAreaEO.getSalesAreaId()
							+ "]. It doesn't belong to the mandant [" + aDealerEO.getMandant().getMandant() + "]!");
		}

		if (aNewSalesAreaEO.isKamSalesArea() != aIsKamSalesArea) {
			throw new BCxInvalidDataException(
					"Invalid preferred" + (aIsKamSalesArea ? " KAM " : " ") + "sales area [" + aNewSalesAreaEO.getSalesAreaId()
							+ "]. It " + (aIsKamSalesArea ? "isn't" : "is") + " KAM sales area!");
		}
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
			BCcDataId aDealerId, BCnDealerPersonGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {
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

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.EXPORT_DEALER_PERSON_LIST, paramName = DEALER_ID_PARAM_NAME)
	public BCcDataId getDealerPersonBrowseExport(final BCcDataId aDealerId, BCiExportDataFilterITO<?> aFilter) {
		return createDealerPersonBrowseExport(aDealerId, aFilter, null);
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
			BCcDataId aDealerId, BCnDealerDocumentGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {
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

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEALER_SECURITY_ACTION.EXPORT_DEALER_DOCUMENT_LIST, paramName = DEALER_ID_PARAM_NAME)
	public BCcDataId getDealerDocumentBrowseExport(BCcDataId aDealerId, BCiExportDataFilterITO<?> aFilter) {
		return createDealerDocumentBrowseExport(aDealerId, aFilter, null);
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
	public BCcDataId createDealerDocument(BCiNewDataDocumentITO aNewDealerDocumentITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(aNewDealerDocumentITO.getDataId(), LockMode.NONE);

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
	public void deleteDealerDocument(BCcDataId aDealerDocumentId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDealerDocumentEO dealerDocumentEO = dealerDAO.getDealerDocument(aDealerDocumentId, LockMode.PESSIMISTIC_WRITE);

		dealerDAO.deleteDealerDocument(dealerDocumentEO);
	}

}
