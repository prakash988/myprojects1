package com.bcpraha.prj.sdbp.bl.core.extsys.vkf;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator.BCnCommandType;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdbp.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalActionType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalApplicationState;
import com.bcpraha.prj.sdbp.bl.core.customer.BCiCustomerCategoryCoreService;
import com.bcpraha.prj.sdbp.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeEO;

/**
 * <p>
 * Title: {@link BCcExternalVkfProvider}
 * </p>
 * <p>
 * Description: External VKF provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2020 11:10
 */
@Service
public class BCcExternalVkfProvider extends BCcExternalCommonProvider implements BCiExternalVkfProvider {

	private static final Set<BCnExternalApplicationState> VALID_EXTERNAL_APPLICATION_STATE_SET = Set.of(
			BCnExternalApplicationState.NEW,
			BCnExternalApplicationState.VALID,
			BCnExternalApplicationState.BOOKED,
			BCnExternalApplicationState.EXPORTED);

	@Autowired
	private BCiExternalVkfIncentiveActionImportProvider incentiveActionImportProvider;

	@Autowired
	private BCiExternalVkfBankActionImportProvider bankActionImportProvider;

	@Autowired
	private BCiCustomerCategoryCoreService customerCategoryCoreService;

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.VKF;
	}

	@Override
	public void importPromoteActionData(BCiSessionUser aSessionUser, List<BCcDataId> aPromoteActionIdList) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		Throwable t = null;
		int processedActionCount = 0;
		long startMillis = System.currentTimeMillis();
		try {
			for (BCcDataId promoteActionId : aPromoteActionIdList) {
				getTransactionalConcurrencyMediator().execute(() -> {
					BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(promoteActionId, LockMode.NONE);
					executePromoteActionDataImport(aSessionUser, promoteActionEO);

				}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Promote action data import");
				processedActionCount += 1;
			}
		}
		catch (Throwable e) {
			t = e;
			throw new BCxInvalidDataException("Import failed! See inner exception for details...", e);
		}
		finally {
			long endMillis = System.currentTimeMillis();
			sendNotificationEmail(
					"Promote action data import",
					aSessionUser.getUserDisplayName(),
					null,
					t,
					processedActionCount,
					null,
					null,
					startMillis,
					endMillis,
					t != null);
		}
	}

	@Override
	public void importPromoteActionData(BCiSessionUser aSessionUser, BCcDataId aPromoteActionId) {
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		getTransactionalConcurrencyMediator().execute(() -> {
			BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.NONE);
			executePromoteActionDataImport(aSessionUser, promoteActionEO);

		}, BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Promote action data import");
	}

	private void executePromoteActionDataImport(BCiSessionUser aSessionUser, BCcPromoteActionEO aPromoteActionEO) {
		BCiExternalVkfCommonActionImportProvider commonActionImportProvider = resolveImportProvider(aPromoteActionEO);

		commonActionImportProvider.beforeExternalActionImport(aSessionUser, aPromoteActionEO);
		commonActionImportProvider.importExternalActionData(aSessionUser, aPromoteActionEO);
		commonActionImportProvider.afterExternalActionImport(aSessionUser, aPromoteActionEO);
	}

	private BCiExternalVkfCommonActionImportProvider resolveImportProvider(BCcPromoteActionEO aPromoteActionEO) {

		BCcPromoteActionTypeEO promoteActionTypeEO = aPromoteActionEO.getPromoteActionType();
		if (BCnExternalActionType.BANK_ACTION.equals(promoteActionTypeEO.getExternalActionType())) {
			return bankActionImportProvider;
		}
		else if (BCnExternalActionType.INCENTIVE_ACTION.equals(promoteActionTypeEO.getExternalActionType())) {
			return incentiveActionImportProvider;
		}
		else {
			throw new IllegalStateException("Unsupported external action type [" + promoteActionTypeEO.getExternalActionType() + "]");
		}

	}

	@Override
	public Long resolveExternalVkfCarCount(
			BCcDataId aCarModelId,
			Set<String> aCustomerCategoryLeafCodeSet,
			BCnDataSourceType aDataSourceType,
			BCcDateRange aReferenceDate,
			Boolean aUpeExists) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcExternalVkfCarDateRestrictions carDateRestrictions = BCcExternalVkfCarDateRestrictions.of(aDataSourceType, aReferenceDate);

		Long carCount = carDAO.getExternalVkfCarCount(
				carDateRestrictions.getAkStartDate(),
				carDateRestrictions.getAkEndDate(),
				carDateRestrictions.getAeStartDate(),
				carDateRestrictions.getAeEndDate(),
				carDateRestrictions.getInvoiceStartDate(),
				carDateRestrictions.getInvoiceEndDate(),
				aCarModelId,
				aCustomerCategoryLeafCodeSet,
				aUpeExists);

		return carCount;
	}

	@Override
	public Map<BCcDataId, Long> resolveExternalVkfCarCountMap(
			Collection<BCcDataId> aCarModelIdCollection,
			Set<String> aCustomerCategoryLeafCodeSet,
			BCnDataSourceType aDataSourceType,
			BCcDateRange aReferenceDate,
			Boolean aUpeExists) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcExternalVkfCarDateRestrictions carDateRestrictions = BCcExternalVkfCarDateRestrictions.of(aDataSourceType, aReferenceDate);

		Map<BCcDataId, Long> carCountMap = carDAO.getExternalVkfCarCountMap(
				carDateRestrictions.getAkStartDate(),
				carDateRestrictions.getAkEndDate(),
				carDateRestrictions.getAeStartDate(),
				carDateRestrictions.getAeEndDate(),
				carDateRestrictions.getInvoiceStartDate(),
				carDateRestrictions.getInvoiceEndDate(),
				aCarModelIdCollection,
				aCustomerCategoryLeafCodeSet,
				aUpeExists);

		return carCountMap;
	}

	@Override
	public BigDecimal resolveExternalVkfCarUpeSum(
			BCcDataId aCarModelId,
			Set<String> aCustomerCategoryLeafCodeSet,
			BCnDataSourceType aDataSourceType,
			BCcDateRange aReferenceDate) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcExternalVkfCarDateRestrictions carDateRestrictions = BCcExternalVkfCarDateRestrictions.of(aDataSourceType, aReferenceDate);

		BigDecimal sum = carDAO.getExternalVkfCarUpeSum(
				carDateRestrictions.getAkStartDate(),
				carDateRestrictions.getAkEndDate(),
				carDateRestrictions.getAeStartDate(),
				carDateRestrictions.getAeEndDate(),
				carDateRestrictions.getInvoiceStartDate(),
				carDateRestrictions.getInvoiceEndDate(),
				aCarModelId,
				aCustomerCategoryLeafCodeSet);

		return sum;
	}

	@Override
	public Map<BCcDataId, BigDecimal> resolveExternalVkfCarUpeSumMap(
			Collection<BCcDataId> aCarModelCollection,
			Set<String> aCustomerCategoryLeafCodeSet,
			BCnDataSourceType aDataSourceType,
			BCcDateRange aReferenceDate) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcExternalVkfCarDateRestrictions carDateRestrictions = BCcExternalVkfCarDateRestrictions.of(aDataSourceType, aReferenceDate);

		Map<BCcDataId, BigDecimal> sumMap = carDAO.getExternalVkfCarUpeSumMap(
				carDateRestrictions.getAkStartDate(),
				carDateRestrictions.getAkEndDate(),
				carDateRestrictions.getAeStartDate(),
				carDateRestrictions.getAeEndDate(),
				carDateRestrictions.getInvoiceStartDate(),
				carDateRestrictions.getInvoiceEndDate(),
				aCarModelCollection,
				aCustomerCategoryLeafCodeSet);

		return sumMap;
	}

	@Override
	public BigDecimal resolveExternalVkfCarApplicationAmountSum(
			BCcDataId aCarModelId,
			Set<String> aCustomerCategoryLeafCodeSet,
			BCnDataSourceType aDataSourceType,
			BCcDateRange aReferenceDate,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcExternalVkfCarDateRestrictions carDateRestrictions = BCcExternalVkfCarDateRestrictions.of(aDataSourceType, aReferenceDate);

		BigDecimal incentiveApplicationAmount = carDAO.getExternalVkfCarApplicationAmountSum(
				carDateRestrictions.getAkStartDate(),
				carDateRestrictions.getAkEndDate(),
				carDateRestrictions.getAeStartDate(),
				carDateRestrictions.getAeEndDate(),
				carDateRestrictions.getInvoiceStartDate(),
				carDateRestrictions.getInvoiceEndDate(),
				aCarModelId,
				aCustomerCategoryLeafCodeSet,
				null,
				null,
				aPromoteActionDataSourceTypeCollection,
				aPromoteActionTypeGroupIdCollection,
				VALID_EXTERNAL_APPLICATION_STATE_SET,
				true);

		BigDecimal bankSubventionAmount = carDAO.getExternalVkfCarBankSubventionAmountSum(
				carDateRestrictions.getAkStartDate(),
				carDateRestrictions.getAkEndDate(),
				carDateRestrictions.getAeStartDate(),
				carDateRestrictions.getAeEndDate(),
				carDateRestrictions.getInvoiceStartDate(),
				carDateRestrictions.getInvoiceEndDate(),
				aCarModelId,
				aCustomerCategoryLeafCodeSet,
				null,
				null,
				aPromoteActionDataSourceTypeCollection,
				aPromoteActionTypeGroupIdCollection,
				true);

		BigDecimal applicationAmount = BCsCommonUtils.sumBigDecimals(incentiveApplicationAmount, bankSubventionAmount);
		return applicationAmount;
	}

	@Override
	public Map<BCcDataId, BigDecimal> resolveExternalVkfCarApplicationAmountSumMap(
			Collection<BCcDataId> aCarModelIdCollection,
			Set<String> aCustomerCategoryLeafCodeSet,
			BCnDataSourceType aDataSourceType,
			BCcDateRange aReferenceDate,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcExternalVkfCarDateRestrictions carDateRestrictions = BCcExternalVkfCarDateRestrictions.of(aDataSourceType, aReferenceDate);

		Map<BCcDataId, BigDecimal> incentiveApplicationAmountMap =  carDAO.getExternalVkfCarApplicationAmountSumMap(
				carDateRestrictions.getAkStartDate(),
				carDateRestrictions.getAkEndDate(),
				carDateRestrictions.getAeStartDate(),
				carDateRestrictions.getAeEndDate(),
				carDateRestrictions.getInvoiceStartDate(),
				carDateRestrictions.getInvoiceEndDate(),
				aCarModelIdCollection,
				aCustomerCategoryLeafCodeSet,
				null,
				null,
				aPromoteActionDataSourceTypeCollection,
				aPromoteActionTypeGroupIdCollection,
				VALID_EXTERNAL_APPLICATION_STATE_SET,
				true);

		Map<BCcDataId, BigDecimal> bankSubventionAmountMap = carDAO.getExternalVkfCarBankSubventionAmountSumMap(
				carDateRestrictions.getAkStartDate(),
				carDateRestrictions.getAkEndDate(),
				carDateRestrictions.getAeStartDate(),
				carDateRestrictions.getAeEndDate(),
				carDateRestrictions.getInvoiceStartDate(),
				carDateRestrictions.getInvoiceEndDate(),
				aCarModelIdCollection,
				aCustomerCategoryLeafCodeSet,
				null,
				null,
				aPromoteActionDataSourceTypeCollection,
				aPromoteActionTypeGroupIdCollection,
				true);

		return aCarModelIdCollection.stream()
				.collect(Collectors.toMap(
						Function.identity(),
						e -> BCsCommonUtils.coalesce(
								BCsCommonUtils.sumBigDecimals(
										incentiveApplicationAmountMap.get(e),
										bankSubventionAmountMap.get(e)),
								BigDecimal.ZERO)));

	}

	private Set<String> resolveCustomerCategoryCodeSet(BCcDataId aCustomerCategoryStructureId, BCcDataId aCustomerCategoryId) {

		if (aCustomerCategoryId == null) {
			return null;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = aCustomerCategoryStructureId == null
				? customerDAO.getActiveCustomerCategoryStructure()
				: customerDAO.getCustomerCategoryStructure(aCustomerCategoryStructureId, LockMode.NONE);

		Map<BCcDataId, Set<String>> leafCustomerCategoryCodeMap = customerCategoryCoreService.getLeafCustomerCategoryCodeMap(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				Set.of(aCustomerCategoryId));

		return leafCustomerCategoryCodeMap.get(aCustomerCategoryId);
	}

}
