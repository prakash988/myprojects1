package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.to.extsys.arcad.BCiExternalArcadWebDacCentralAccountItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.arcad.BCiExternalArcadWebDacDealerItemOTO;
import com.bcpraha.prj.psafs.bl.core.common.BCiParallelStreamProvider;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemNotifier;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultItem;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.arcad.BCiArcadDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcExternalDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcExternalDealerLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemDataEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemDataLogEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemImportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadActorEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadActorZoneEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadRegionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadZoneEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCentralAccountEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalRegionLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSalesAreaLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;

/**
 * <p>
 * Title: {@link BCcExternalArcadCommonImportProvider}
 * </p>
 * <p>
 * Description: External arcad common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.10.2020 9:48
 */
public abstract class BCcExternalArcadCommonImportProvider extends BCcExternalCommonImportProvider {

	private static final int BUFFER_THRESHOLD = 200;
	private static final int LOAD_THRESHOLD = 1000;
	private static final String DEFAULT_REGION_CODE = "DEFAULT";
	private static final String DEFAULT_REGION_NAME = "Filiale";

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiDealerCoreService dealerCoreService;

	@Autowired
	private BCiExternalSystemNotifier externalSystemNotifier;

	@Autowired
	private BCiParallelStreamProvider parallelStreamProvider;

	protected final void updateDealers(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId, BCcDataId aExternalSystemLogId) {
		Map<String, BCcDataId> countryMap = new HashMap<>();
		Map<String, BCcDataId> languageMap = new HashMap<>();

		executeBatchImport(
				(aLastId, aRecordCount) -> getDaoManager().getArcadDAO().getArcadActorIdList(
						aMarketMandantId,
						BCsCommonDaoConsts.ARCAD_DEALER_ACTOR_TYPE_SET,
						true,
						aLastId,
						aRecordCount),
				(arcadActorId, externalSystemLogEO, violationCollector) -> updateDealer(
						aSessionUser,
						arcadActorId,
						externalSystemLogEO,
						violationCollector,
						countryMap,
						languageMap),
				aExternalSystemLogId,
				LOAD_THRESHOLD,
				BUFFER_THRESHOLD);
	}

	protected final void updateDealerWebDacNumbers(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId, BCcDataId aExternalSystemLogId) {

		executeBatchImport(
				(externalSystemLogId, lastId, recordCount, violationCollector) -> {

					BCiArcadDAO arcadDAO = getDaoManager().getArcadDAO();
					List<BCiExternalArcadWebDacDealerItemOTO> externalArcadWebDacDealerItemList = arcadDAO.getExternalArcadWebDacDealerItemList(
							aMarketMandantId,
							false,
							true,
							lastId, recordCount);

					BCcDataId nexLastId = null;
					for (BCiExternalArcadWebDacDealerItemOTO externalArcadWebDacDealerItemOTO : externalArcadWebDacDealerItemList) {
						updateDealerWebDacNumber(externalArcadWebDacDealerItemOTO, violationCollector);
						nexLastId = externalArcadWebDacDealerItemOTO.getArcadWebDacReferenceId();
					}

					return nexLastId;
				},
				aExternalSystemLogId,
				BUFFER_THRESHOLD);
	}

	protected final void updateCentralAccountWebDacNumber(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId, BCcDataId aExternalSystemLogId) {

		executeBatchImport(
				(externalSystemLogId, lastId, recordCount, violationCollector) -> {

					BCiArcadDAO arcadDAO = getDaoManager().getArcadDAO();
					List<BCiExternalArcadWebDacCentralAccountItemOTO> externalArcadWebDacCentralAccountItemList = arcadDAO.getExternalArcadWebDacCentralAccountItemList(
							aMarketMandantId,
							false,
							true,
							lastId, recordCount);

					BCcDataId nexLastId = null;
					for (BCiExternalArcadWebDacCentralAccountItemOTO externalArcadWebDacCentralAccountItemOTO : externalArcadWebDacCentralAccountItemList) {
						updateCentralAccountWebDacNumber(externalArcadWebDacCentralAccountItemOTO, violationCollector);
						nexLastId = externalArcadWebDacCentralAccountItemOTO.getArcadWebDacReferenceId();
					}

					return nexLastId;
				},
				aExternalSystemLogId,
				BUFFER_THRESHOLD);
	}

	protected final void updateCustomerRrdiNumbers(BCcDataId aExternalSystemLogId) {
		executeBatchImport(
				(aLastId, aRecordCount) -> getDaoManager().getCustomerDAO().getCustomerRrdiNumberIdList(
						true,
						null,
						null,
						aExternalSystemLogId,
						false,
						null,
						aLastId,
						aRecordCount),
				(customerRrdiNumberId, externalSystemLogEO, violationCollector) -> updateCustomerRrdiNumber(customerRrdiNumberId),
				aExternalSystemLogId,
				LOAD_THRESHOLD, BUFFER_THRESHOLD
		);

	}

	protected final void updateSalesAreas(BCcDataId aMarketMandantId, BCcDataId aExternalSystemLogId) {
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Set<String> businessTypeSet = resolveBusinessType();

		executeBatchImport(
				(aLastId, aRecordCount) -> getDaoManager().getArcadDAO().getArcadZoneIdList(
						aMarketMandantId,
						currentDate,
						null,
						businessTypeSet,
						true,
						aLastId,
						aRecordCount),
				this::updateSalesArea,
				aExternalSystemLogId,
				LOAD_THRESHOLD, BUFFER_THRESHOLD
		);
	}

	protected final void updateRegions(BCcDataId aMarketMandantId, BCcDataId aExternalSystemLogId) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Set<String> businessTypeSet = resolveBusinessType();

		executeBatchImport(
				(aLastId, aRecordCount) -> getDaoManager().getArcadDAO().getArcadRegionIdList(
						aMarketMandantId,
						currentDate,
						null,
						businessTypeSet,
						true, aLastId, aRecordCount),
				this::updateRegion,
				aExternalSystemLogId,
				LOAD_THRESHOLD, BUFFER_THRESHOLD
		);
	}

	protected final void updateDealerSalesAreaAssignments(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			BCcDataId aExternalSystemLogId) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Set<String> businessTypeSet = resolveBusinessType();

		executeBatchImport(
				(aLastId, aRecordCount) -> getDaoManager().getArcadDAO().getArcadActorZoneIdList(
						aMarketMandantId,
						businessTypeSet,
						currentDate,
						null,
						true,
						aLastId, aRecordCount),
				(arcadActorZoneId, externalSystemLogEO, violationCollector) -> updateDealerSalesAreaAssigment(
						aSessionUser,
						arcadActorZoneId,
						externalSystemLogEO,
						violationCollector),
				aExternalSystemLogId,
				LOAD_THRESHOLD,
				BUFFER_THRESHOLD);
	}

	protected final void updateInvalidExternalActorRelatedData(BCiSessionUser aSessionUser) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		inactivateInvalidCustomerRrdiNumbers(aSessionUser, currentDate);
	}


	private void inactivateInvalidCustomerRrdiNumbers(BCiSessionUser aSessionUser, Date aDate) {

		List<BCcDataId> customerRrdiNumberIdList = getTransactionalConcurrencyMediator().execute(
				() -> getDaoManager().getCustomerDAO().getCustomerRrdiNumberIdList(
						true,
						null,
						aDate,
						null,
						true,
						false,
						null,
						null),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Customer rrdi number deactivation");

		BCsConcurrencyUtils.executeInBatch(
				customerRrdiNumberIdList,
				aCustomerRrdiNumberIdList -> aCustomerRrdiNumberIdList.forEach(aCustomerRrdiNumberId -> invalidateCustomerRrdiNumber(
						aSessionUser,
						aCustomerRrdiNumberId)),
				BUFFER_THRESHOLD,
				getTransactionalConcurrencyMediator(),
				BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private void updateDealer(
			BCiSessionUser aSessionUser,
			BCcDataId aArcadActorId,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			StringBuilder aViolationCollector,
			Map<String, BCcDataId> aCountryCache,
			Map<String, BCcDataId> aLanguageCache) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcArcadActorEO arcadActorEO = arcadDAO.getArcadActor(aArcadActorId, LockMode.NONE);

		BCcDealerEO dealerEO = dealerDAO.findDealerByRrdiNumber(
				arcadActorEO.getMarketMandantId(),
				arcadActorEO.getRrdiNumber());

		if (dealerEO != null) {
			dealerEO = dealerDAO.getDealer(dealerEO.getDealerId(), LockMode.PESSIMISTIC_WRITE);
		}
		else {
			dealerEO = new BCcDealerEO();
			dealerEO.setMarketMandant(arcadActorEO.getMarketMandant());
			dealerEO.setRrdiNumber(arcadActorEO.getRrdiNumber());
			dealerEO.setDealerNumber(arcadActorEO.getRrdiNumber());
			dealerEO.setActive(false);
			dealerEO.setUsedBusinessType(null);
		}

		/* HPTASK simon.kohout 21.11.2023 10:19  */
		BCcCountryEO countryEO = resolveCachedLibraryEO(
				arcadActorEO.getCodePaysPrinc(),
				systemDAO::findCountryByIso2Code,
				systemDAO::getCountry,
				aCountryCache);

		BCcLanguageEO languageEO = resolveCachedLibraryEO(
				arcadActorEO.getLanguePrinc(),
				systemDAO::findLanguageByIso2Code,
				systemDAO::getLanguage,
				aLanguageCache);

		fillDealer(dealerEO, arcadActorEO, countryEO, languageEO);
		dealerEO = validateAndInsertOrUpdate(dealerEO, aArcadActorId, dealerDAO::insertDealer, aViolationCollector);
		if (dealerEO == null) {
			return;
		}

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		dealerCoreService.updateDealerActivity(modificationContext, dealerEO.getDealerId());

		BCcExternalDealerEO externalDealerEO = resolveExternalData(
				aExternalSystemLogEO,
				arcadActorEO.getMarketMandant(),
				dealerEO.getExternalDealerCollection(),
				BCcExternalDealerEO::new);

		externalDealerEO.setDealer(dealerEO);
		externalDealerEO.setExternalDataChangedAt(aExternalSystemLogEO.getPerformedAt());

		if (externalDealerEO.getExternalDealerId() == null) {
			externalDealerEO = dealerDAO.insertExternalDealer(externalDealerEO);
		}

		createExternalLog(
				externalDealerEO,
				BCsCommonUtils.coalesce(arcadActorEO.getLastExternalSystemLog(), aExternalSystemLogEO),
				(aLastExternalSystemLogEO, aExternalDealerEO) -> {

					BCcExternalDealerLogEO externalDealerLogEO = new BCcExternalDealerLogEO();
					externalDealerLogEO.setExternalDealer(aExternalDealerEO);
					externalDealerLogEO.setExternalSystemLog(aLastExternalSystemLogEO);

					externalDealerLogEO = dealerDAO.insertExternalDealerLog(externalDealerLogEO);
					aExternalDealerEO.setLastExternalImportLog(externalDealerLogEO);
				});

	}

	private void updateDealerWebDacNumber(
			BCiExternalArcadWebDacDealerItemOTO aExternalArcadWebDacDealerItemOTO,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		if (aExternalArcadWebDacDealerItemOTO.getDealerId() == null) {
			return;
		}

		BCcDealerEO dealerEO = dealerDAO.getDealer(aExternalArcadWebDacDealerItemOTO.getDealerId(), LockMode.PESSIMISTIC_WRITE);
		dealerEO.setWebDacNumber(aExternalArcadWebDacDealerItemOTO.getWebDacNumber());
		dealerEO.setWebDacOic(aExternalArcadWebDacDealerItemOTO.getOic());

		validateAndInsertOrUpdate(
				dealerEO,
				aExternalArcadWebDacDealerItemOTO.getArcadWebDacReferenceId(),
				dealerDAO::insertDealer,
				aViolationCollector);

	}

	private void updateCentralAccountWebDacNumber(
			BCiExternalArcadWebDacCentralAccountItemOTO aExternalArcadWebDacCentralAccountItemOTO,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		if (aExternalArcadWebDacCentralAccountItemOTO.getCentralAccountId() == null) {
			return;
		}

		BCcCentralAccountEO centralAccountEO = systemDAO.getCentralAccount(aExternalArcadWebDacCentralAccountItemOTO.getCentralAccountId(), LockMode.PESSIMISTIC_WRITE);
		centralAccountEO.setWebdacNumber(aExternalArcadWebDacCentralAccountItemOTO.getWebDacNumber());

		validateAndInsertOrUpdate(
				centralAccountEO,
				aExternalArcadWebDacCentralAccountItemOTO.getArcadWebDacReferenceId(),
				systemDAO::insertCentralAccount,
				aViolationCollector);

	}

	private <T extends BCcCommonPersistentEO> T resolveCachedLibraryEO(
			String aCode,
			Function<String, T> aFindFunction,
			Function<BCcDataId, T> aGetFunction,
			Map<String, BCcDataId> aCache) {

		T dataEO = null;
		if (StringUtils.isNotEmpty(aCode)) {
			BCcDataId dataId = aCache.get(aCode);
			if (dataId == null) {
				dataEO = aFindFunction.apply(aCode);
				if (dataEO != null) {
					aCache.put(aCode, dataEO.getDataId());
				}
			}
			else {
				dataEO = aGetFunction.apply(dataId);
			}
		}

		return dataEO;
	}

	private void fillDealer(
			BCcDealerEO aDealerEO,
			BCcArcadActorEO aArcadActorEO,
			BCcCountryEO aCountryEO,
			BCcLanguageEO aLanguageEO) {

		String[] streetAndNumber = BCsCommonUtils.normalizeStreetString(aArcadActorEO.getRuePrinc());

		aDealerEO.setFrrBrsNumber(aArcadActorEO.getFrrBrsNumber());
		aDealerEO.setDealerName(aArcadActorEO.getNomCommercial());
		aDealerEO.setDealerShortName(aArcadActorEO.getMotDirecteur());
		aDealerEO.setCompanyName(aArcadActorEO.getRaisonSociale());
		aDealerEO.setSirenCode(aArcadActorEO.getNumSiren());
		aDealerEO.setFiscalCode(aArcadActorEO.getCodeFiscal());
		aDealerEO.setTaxCode(aArcadActorEO.getTaxCode());
		aDealerEO.setStreet(streetAndNumber[0]);
		aDealerEO.setStreetNumber(streetAndNumber.length > 1 ? streetAndNumber[1] : null);
		aDealerEO.setLocation(aArcadActorEO.getLieuPrinc());
		aDealerEO.setCity(aArcadActorEO.getVillePrinc());
		aDealerEO.setZip(aArcadActorEO.getCodePostalPrinc());
		aDealerEO.setProvince(aArcadActorEO.getProvPrinc());
		aDealerEO.setCountry(aCountryEO);
		aDealerEO.setLanguage(aLanguageEO);
		aDealerEO.setPhone(aArcadActorEO.getTelPrinc());
		aDealerEO.setFax(aArcadActorEO.getFaxPrinc());
		aDealerEO.setEmail(aArcadActorEO.getEmailPrinc());
		aDealerEO.setNewCarsActivities(aArcadActorEO.isIndVn());
		aDealerEO.setNewCarsActivitiesValidSince(aArcadActorEO.getDateDebVn());
		aDealerEO.setNewCarsActivitiesValidUntil(aArcadActorEO.getDateFinVn());
		aDealerEO.setNewCarsActivitiesTerminatedAt(aArcadActorEO.getDatePerteVn());
		aDealerEO.setUsedCarsActivities(aArcadActorEO.isIndVo());
		aDealerEO.setUsedCarsActivitiesValidSince(aArcadActorEO.getDateDebVo());
		aDealerEO.setUsedCarsActivitiesValidUntil(aArcadActorEO.getDateFinVo());
		aDealerEO.setUsedCarsActivitiesTerminatedAt(aArcadActorEO.getDatePerteVo());
		aDealerEO.setAfterSalesActivities(aArcadActorEO.isIndApv());
		aDealerEO.setAfterSalesActivitiesValidSince(aArcadActorEO.getDateDebApv());
		aDealerEO.setAfterSalesActivitiesValidUntil(aArcadActorEO.getDateFinApv());
		aDealerEO.setAfterSalesActivitiesTerminatedAt(aArcadActorEO.getDatePerteApv());
		aDealerEO.setSparePartsActivities(aArcadActorEO.isIndPr());
		aDealerEO.setSparePartsActivitiesValidSince(aArcadActorEO.getDateDebPr());
		aDealerEO.setSparePartsActivitiesValidUntil(aArcadActorEO.getDateFinPr());
		aDealerEO.setSparePartsActivitiesTerminatedAt(aArcadActorEO.getDatePertePr());
		aDealerEO.setCommercialCarsActivities(aArcadActorEO.isIndVl());
		aDealerEO.setCommercialCarsActivitiesValidSince(aArcadActorEO.getDateDebVl());
		aDealerEO.setCommercialCarsActivitiesValidUntil(aArcadActorEO.getDateFinVl());
		aDealerEO.setCommercialCarsActivitiesTerminatedAt(aArcadActorEO.getDatePerteVl());
		aDealerEO.setArcadCreatedAt(aArcadActorEO.getDateCreAmont());
		aDealerEO.setArcadTerminatedAt(aArcadActorEO.getDateRes());
	}

	private void invalidateCustomerRrdiNumber(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerRrdiNumberId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerRrdiNumberEO customerRrdiNumberEO = customerDAO.getCustomerRrdiNumber(aCustomerRrdiNumberId, LockMode.PESSIMISTIC_WRITE);
		customerCoreService.deactivateCustomerRrdiNumberRelation(aSessionUser, customerRrdiNumberEO.getCustomerRrdiNumberId());
	}

	private void updateCustomerRrdiNumber(BCcDataId aCustomerRrdiNumberId) {
		externalSystemNotifier.notifyExternalSystem(
				BCnExternalSystemNotificationType.CUSTOMER_RRDI_NUMBER_UPDATE,
				aCustomerRrdiNumberId);
	}

	private void updateSalesArea(BCcDataId aArcadZoneId, BCcExternalSystemLogEO aExternalSystemLogEO, StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();

		BCcArcadZoneEO arcadZoneEO = arcadDAO.getArcadZone(aArcadZoneId, LockMode.NONE);
		createOrUpdateSalesArea(
				arcadZoneEO.getMarketMandant(),
				aExternalSystemLogEO,
				arcadZoneEO.getLastExternalSystemLog(),
				arcadZoneEO.getArcadZoneId(),
				arcadZoneEO.getZoneCode(),
				arcadZoneEO.getZoneName(),
				arcadZoneEO.getRegionCode(),
				arcadZoneEO.getBusinessType(),
				arcadZoneEO.getValidUntil(),
				arcadZoneEO.getChangedAt(),
				aViolationCollector,
				false);
	}

	private BCcSalesAreaEO createOrUpdateSalesArea(
			BCcMarketMandantEO aMarketMandantEO,
			BCcExternalSystemLogEO aCurrentExternalSystemLogEO,
			BCcExternalSystemLogEO aReferencedExternalSystemLogEO,
			BCcDataId aContextDataId,
			String aZoneCode,
			String aZoneName,
			String aRegionCode,
			String aBusinessType, Date aValidUntil,
			Date aExternalDataChangedAt,
			StringBuilder aViolationCollector,
			boolean aOnlyUpdateNewSaleArea) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCnDealerBusinessType businessType = BCnDealerBusinessType.resolveDealerBusinessTypeForExternalArcadCode(aBusinessType);
		String salesAreaCode = BCsCommonDaoUtils.resolveSalesAreaCode(aZoneCode, aRegionCode, businessType);

		BCcSalesAreaEO salesAreaEO = systemDAO.findSalesArea(
				aMarketMandantEO.getMarketMandantId(),
				BCnSalesAreaType.DEALER,
				salesAreaCode);
		if (salesAreaEO != null && aOnlyUpdateNewSaleArea) {
			return salesAreaEO;
		}

		if (salesAreaEO == null) {
			salesAreaEO = new BCcSalesAreaEO();
			salesAreaEO.setMarketMandant(aMarketMandantEO);
			salesAreaEO.setSalesAreaCode(salesAreaCode);
			salesAreaEO.setSalesAreaType(BCnSalesAreaType.DEALER);
			salesAreaEO.setBusinessType(businessType);
			salesAreaEO.setDefault(false);
		}

		BCcRegionEO regionEO = null;
		if (aRegionCode != null) {
			regionEO = systemDAO.findRegion(aMarketMandantEO.getMarketMandantId(), aRegionCode);
		}
		if (regionEO == null) {
			regionEO = resolveDefaultRegion(aMarketMandantEO);
		}

		String saleAreaName = BCsCommonUtils.coalesce(aZoneName, salesAreaEO.getSalesAreaName());
		if (StringUtils.isEmpty(saleAreaName)) {
			saleAreaName = aZoneCode;
			if (StringUtils.isNoneEmpty(saleAreaName)) {
				saleAreaName = BCsCommonUtils.resolveUniqueValue(
						saleAreaName,
						(aValue) -> {
							List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(
									null,
									List.of(aMarketMandantEO.getMarketMandantId()),
									null,
									null,
									BCnSalesAreaType.DEALER,
									aValue,
									null,
									null,
									null);

							return salesAreaList.stream().anyMatch(e -> !BCsObjectUtils.objectsEqual(salesAreaCode, e.getSalesAreaCode()));
						},
						(aValue, aIndex) -> aValue + "_" + BCsCommonUtils.convertIntegerToRoman(aIndex));
			}
		}

		salesAreaEO.setRegion(regionEO);
		salesAreaEO.setSalesAreaName(saleAreaName);
		salesAreaEO.setValidUntil(aValidUntil);

		salesAreaEO = validateAndInsertOrUpdate(salesAreaEO, aContextDataId, systemDAO::insertSalesArea, aViolationCollector);
		if (salesAreaEO == null) {
			return null;
		}

		BCcExternalSalesAreaEO externalSalesAreaEO = resolveExternalData(
				aCurrentExternalSystemLogEO,
				aMarketMandantEO,
				salesAreaEO.getExternalSalesAreaCollection(),
				BCcExternalSalesAreaEO::new);

		externalSalesAreaEO.setSalesArea(salesAreaEO);
		externalSalesAreaEO.setExternalDataChangedAt(aExternalDataChangedAt);

		if (externalSalesAreaEO.getExternalSalesAreaId() == null) {
			externalSalesAreaEO = systemDAO.insertExternalSalesArea(externalSalesAreaEO);
		}

		createExternalLog(
				externalSalesAreaEO,
				BCsCommonUtils.coalesce(aReferencedExternalSystemLogEO, aCurrentExternalSystemLogEO),
				(aLastExternalSystemLogEO, aExternalSalesAreaEO) -> {

					BCcExternalSalesAreaLogEO externalSalesAreaLogEO = new BCcExternalSalesAreaLogEO();
					externalSalesAreaLogEO.setExternalSalesArea(aExternalSalesAreaEO);
					externalSalesAreaLogEO.setExternalSystemLog(aLastExternalSystemLogEO);

					externalSalesAreaLogEO = systemDAO.insertExternalSalesAreaLog(externalSalesAreaLogEO);
					aExternalSalesAreaEO.setLastExternalImportLog(externalSalesAreaLogEO);
				});

		return salesAreaEO;
	}

	private BCcRegionEO resolveDefaultRegion(BCcMarketMandantEO aMarketMandantEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcRegionEO regionEO = systemDAO.findDefaultRegion(aMarketMandantEO.getMarketMandantId());
		if (regionEO != null) {
			return regionEO;
		}

		regionEO = new BCcRegionEO();
		regionEO.setMarketMandant(aMarketMandantEO);
		regionEO.setRegionCode(DEFAULT_REGION_CODE);
		regionEO.setRegionName(DEFAULT_REGION_NAME);
		regionEO.setDealerRegion(true);
		regionEO.setDefault(true);
		regionEO.setValidUntil(null);

		regionEO = systemDAO.insertRegion(regionEO);
		return regionEO;
	}

	private void updateRegion(BCcDataId aArcadRegionId, BCcExternalSystemLogEO aExternalSystemLogEO, StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcArcadRegionEO arcadRegionEO = arcadDAO.getArcadRegion(aArcadRegionId, LockMode.NONE);
		BCcRegionEO regionEO = systemDAO.findRegion(arcadRegionEO.getMarketMandantId(), arcadRegionEO.getRegionCode());

		if (regionEO == null) {
			regionEO = new BCcRegionEO();
			regionEO.setRegionCode(arcadRegionEO.getRegionCode());
			regionEO.setMarketMandant(arcadRegionEO.getMarketMandant());
		}

		regionEO.setRegionName(arcadRegionEO.getRegionName());
		regionEO.setDealerRegion(true);
		regionEO.setDefault(false);
		regionEO.setValidUntil(arcadRegionEO.getValidUntil());

		regionEO = validateAndInsertOrUpdate(regionEO, arcadRegionEO.getArcadRegionId(), systemDAO::insertRegion, aViolationCollector);

		if (regionEO == null) {
			return;
		}

		BCcExternalRegionEO externalRegionEO = resolveExternalData(
				aExternalSystemLogEO,
				arcadRegionEO.getMarketMandant(),
				regionEO.getExternalRegionCollection(),
				BCcExternalRegionEO::new);

		externalRegionEO.setRegion(regionEO);
		externalRegionEO.setExternalDataChangedAt(arcadRegionEO.getChangedAt());

		if (externalRegionEO.getExternalRegionId() == null) {
			externalRegionEO = systemDAO.insertExternalRegion(externalRegionEO);
		}

		createExternalLog(
				externalRegionEO,
				BCsCommonUtils.coalesce(arcadRegionEO.getLastExternalSystemLog(), aExternalSystemLogEO),
				(aLastExternalSystemLogEO, aExternalRegionEO) -> {

					BCcExternalRegionLogEO externalRegionLogEO = new BCcExternalRegionLogEO();
					externalRegionLogEO.setExternalRegion(aExternalRegionEO);
					externalRegionLogEO.setExternalSystemLog(aLastExternalSystemLogEO);

					externalRegionLogEO = systemDAO.insertExternalRegionLog(externalRegionLogEO);
					aExternalRegionEO.setLastExternalImportLog(externalRegionLogEO);
				});
	}

	private <T extends BCiExternalSystemDataLogEO, S extends BCiExternalSystemImportableDataEO<T>> void createExternalLog(
			S aExternalDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BiConsumer<BCcExternalSystemLogEO, S> aLogCreator) {

		T lastExternalImportLogEO = aExternalDataEO.getLastExternalImportLog();
		if (lastExternalImportLogEO != null) {
			if (BCsObjectUtils.objectsEqual(lastExternalImportLogEO.getExternalSystemLog(), aExternalSystemLogEO)) {
				return;
			}
			/* HPTASK simon.kohout 13.04.2021 11:21 possible improvement - create special find method... */
			T externalLogEO = aExternalDataEO.getExternalLogCollection().stream()
					.filter(e -> BCsObjectUtils.objectsEqual(e.getExternalSystemLog(), aExternalSystemLogEO))
					.findAny()
					.orElse(null);

			if (externalLogEO != null) {
				aExternalDataEO.setLastExternalImportLog(externalLogEO);
				return;
			}
		}

		aLogCreator.accept(aExternalSystemLogEO, aExternalDataEO);
	}

	private void updateDealerSalesAreaAssigment(
			BCiSessionUser aSessionUser,
			BCcDataId aArcadActorZoneId,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArcadDAO arcadDAO = daoManager.getArcadDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcArcadActorZoneEO arcadActorZoneEO = arcadDAO.getArcadActorZone(aArcadActorZoneId, LockMode.NONE);
		BCcSalesAreaEO salesAreaEO = createOrUpdateSalesArea(
				arcadActorZoneEO.getMarketMandant(),
				aExternalSystemLogEO,
				arcadActorZoneEO.getLastExternalSystemLog(),
				arcadActorZoneEO.getArcadActorZoneId(),
				arcadActorZoneEO.getZoneCode(),
				null,
				arcadActorZoneEO.getRegionCode(),
				arcadActorZoneEO.getBusinessType(),
				null,
				arcadActorZoneEO.getChangedAt(),
				aViolationCollector,
				true);

		if (salesAreaEO == null) {
			return;
		}

		BCcDealerEO dealerEO = dealerDAO.findDealerByRrdiNumber(
				arcadActorZoneEO.getMarketMandantId(),
				arcadActorZoneEO.getRrdiNumber());

		if (dealerEO == null) {
			return;
		}
		else {
			dealerEO = dealerDAO.getDealer(dealerEO.getDealerId(), LockMode.PESSIMISTIC_WRITE);
		}

		BCcDealerSalesAreaEO dealerSalesAreaEO = dealerEO.getDealerSalesAreaCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getSalesArea(), salesAreaEO))
				.findFirst().orElseGet(BCcDealerSalesAreaEO::new);

		dealerSalesAreaEO.setDealer(dealerEO);
		dealerSalesAreaEO.setSalesArea(salesAreaEO);
		dealerSalesAreaEO.setValidUntil(arcadActorZoneEO.getValidUntil());

		if (dealerSalesAreaEO.getDealerSalesAreaId() == null) {
			dealerDAO.insertDealerSalesArea(dealerSalesAreaEO);
		}

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		dealerCoreService.updateDealerActivity(modificationContext, dealerEO.getDealerId());

	}

	private <T extends BCiExternalSystemDataEO<?>> T resolveExternalData(
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCcMarketMandantEO aMarketMandantEO,
			Collection<T> aExternalDataCollection,
			Supplier<T> aExternalDataCreator) {

		T externalData = aExternalDataCollection.stream()
				.filter(e -> BCsObjectUtils.objectsEqual(aExternalSystemLogEO.getExternalSystem(), e.getExternalSystem()))
				.findFirst().orElseGet(aExternalDataCreator);

		externalData.setExternalSystem(aExternalSystemLogEO.getExternalSystem());
		externalData.setMarketMandant(aMarketMandantEO);

		return externalData;
	}

	protected final void executeMarketMandantDependentArcadOperation(
			BCcDataId aExternalSystemLogId,
			BCiExternalImportResult<? extends BCiExternalImportResultContext> aImportResult,
			Consumer<BCcDataId> aMarketMandantDependentOperation) {

		/* external system log optimization? */

		Set<BCcDataId> marketMandantIdSet = getTransactionalConcurrencyMediator().execute(
				() -> {
					if (aImportResult == null) {
						BCiDaoManager daoManager = getDaoManager();
						BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

						BCcExternalSystemEO externalSystemEO = externalSystemDAO.getExternalSystem(BCnExternalSystemType.ARCAD.getItemCode());
						List<BCcExternalSystemConfigurationEO> externalSystemConfigurationList = externalSystemDAO.getExternalSystemConfigurationList(
								externalSystemEO.getExternalSystemId(),
								null,
								null,
								null,
								true);
						return externalSystemConfigurationList.stream().map(e -> e.getMarketMandant().getMarketMandantId()).collect(Collectors.toSet());
					}

					Collection<? extends BCiExternalImportResultItem<? extends BCiExternalImportResultContext>> resultList = aImportResult.getResultList(
							false);
					if (resultList == null || resultList.isEmpty()) {
						return Collections.emptySet();
					}
					return resultList.stream()
							.map(BCiExternalImportResultItem::getResultContext)
							.filter(Objects::nonNull)
							.map(BCiExternalImportResultContext::getMarketMandantId)
							.filter(Objects::nonNull)
							.collect(Collectors.toSet());
				},
				BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Dealer deactivation");

		parallelStreamProvider.executeParallelOperations(
				marketMandantIdSet,
				aMarketMandantDependentOperation,
				aMarketMandantId -> "Arcad operation for [" + aMarketMandantId + "]!");

	}

	private Set<String> resolveBusinessType() {
		Set<String> businessTypeSet = Arrays.stream(BCnDealerBusinessType.values()).map(BCnDealerBusinessType::getExternalArcadCode).collect(
				Collectors.toSet());
		return businessTypeSet;
	}

}
