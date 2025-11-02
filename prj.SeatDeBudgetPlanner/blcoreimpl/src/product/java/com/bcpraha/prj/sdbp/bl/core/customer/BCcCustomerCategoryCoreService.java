package com.bcpraha.prj.sdbp.bl.core.customer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiEffectiveCustomerCategoryStructureInfo;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiEffectiveCustomerCategoryStructureTransactionalInfo;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureCompatibilityEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemContextEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryCoreService}
 * </p>
 * <p>
 * Description: Customer category core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.06.2020 11:42
 */
@Service
public class BCcCustomerCategoryCoreService extends BCcCommonCoreService implements BCiCustomerCategoryCoreService {

	@Autowired
	private BCiCustomerCategoryStructureTraverser customerCategoryStructureTraverser;

	@Autowired
	private BCcCustomerCategoryHelper customerCategoryHelper;

	@Override
	public <T> T traverseCustomerCategoryStructure(
			BCcDataId aCustomerCategoryStructureId,
			Function<BCcDataId, T> aCustomerCategoryDataCreator,
			BiFunction<T, BCiEffectiveCustomerCategoryStructureInfo, Boolean> aFinalCustomerCategoryDataResolver,
			BiConsumer<T, T> aCustomerCategoryDataMerger) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				LockMode.NONE);

		T result = customerCategoryStructureTraverser.traverseCustomerCategoryStructure(
				customerCategoryStructureEO,
				aCustomerCategoryDataCreator,
				aFinalCustomerCategoryDataResolver,
				aCustomerCategoryDataMerger);
		return result;
	}

	@Override
	public <T> T traverseCustomerCategoryStructure(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionId,
			Function<BCcDataId, T> aCustomerCategoryDataCreator,
			BiFunction<T, BCiEffectiveCustomerCategoryStructureTransactionalInfo, Boolean> aFinalCustomerCategoryDataResolver,
			BiConsumer<T, T> aCustomerCategoryDataMerger) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = null;
		if (aCustomerCategoryStructureId != null) {
			customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
					aCustomerCategoryStructureId,
					LockMode.NONE);
		}
		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);

		T result = customerCategoryStructureTraverser.traverseCustomerCategoryStructure(
				customerCategoryStructureEO,
				transactionEO,
				aCustomerCategoryDataCreator,
				aFinalCustomerCategoryDataResolver,
				aCustomerCategoryDataMerger);
		return result;
	}

	@Override
	public Map<BCcDataId, Set<String>> getLeafCustomerCategoryCodeMap(
			BCcDataId aCustomerCategoryStructureId,
			Set<BCcDataId> aCustomerCategoryIdSet) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				LockMode.NONE);

		Map<BCcDataId, Set<String>> resultMap = new HashMap<>();
		Set<BCcDataId> excludedCustomerCategoryIdSet = new HashSet<>();

		customerCategoryStructureTraverser.traverseCustomerCategoryStructure(
				customerCategoryStructureEO,
				e -> new BCcCustomerCategoryLeafHolder(e, new HashSet<>()),
				(aCustomerCategoryLeafHolder, aEffectiveCustomerCategoryStructureEO) -> {
					BCcDataId customerCategoryId = aEffectiveCustomerCategoryStructureEO.getCustomerCategoryId();
					aCustomerCategoryLeafHolder.setCustomerCategoryCode(aEffectiveCustomerCategoryStructureEO.getCustomerCategoryCode());

					if (excludedCustomerCategoryIdSet.contains(customerCategoryId)) {
						excludedCustomerCategoryIdSet.add(aEffectiveCustomerCategoryStructureEO.getParentCustomerCategoryId());
						return false;
					}

					boolean isTarget = aCustomerCategoryIdSet.contains(customerCategoryId);
					if (isTarget) {
						excludedCustomerCategoryIdSet.add(aEffectiveCustomerCategoryStructureEO.getParentCustomerCategoryId());
						Set<String> customerCategoryLeafChildCodeSet = aCustomerCategoryLeafHolder.getCustomerCategoryLeafChildCodeSet();
						if (customerCategoryLeafChildCodeSet.isEmpty()) {
							resultMap.put(customerCategoryId, Set.of(aEffectiveCustomerCategoryStructureEO.getCustomerCategoryCode()));
						}
						else {
							resultMap.put(customerCategoryId, customerCategoryLeafChildCodeSet);
						}
					}
					return true;
				},
				(aParentCustomerCategoryLeafHolder, aCustomerCategoryChildLeafHolder) -> {
					Set<String> parentCustomerCategoryLeafChildCodeSet = aParentCustomerCategoryLeafHolder.getCustomerCategoryLeafChildCodeSet();
					Set<String> customerCategoryLeafChildCodeSet = aCustomerCategoryChildLeafHolder.getCustomerCategoryLeafChildCodeSet();
					if (customerCategoryLeafChildCodeSet.isEmpty()) {
						parentCustomerCategoryLeafChildCodeSet.add(aCustomerCategoryChildLeafHolder.getCustomerCategoryCode());
					}
					else {
						parentCustomerCategoryLeafChildCodeSet.addAll(customerCategoryLeafChildCodeSet);
					}

				});

		return resultMap;
	}

	@Override
	public boolean checkCustomerCategoryStructureCompatibility(Collection<BCcDataId> aCustomerCategoryStructureIdCollection) {

		if (aCustomerCategoryStructureIdCollection == null || aCustomerCategoryStructureIdCollection.size() < 2) {
			return true;
		}

		int minimalCustomerCategoryStructureCompatibilityCollectionSize = aCustomerCategoryStructureIdCollection.size() - 1;

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerCategoryStructureEO> customerCategoryStructureList = customerDAO.getCustomerCategoryStructureList(
				aCustomerCategoryStructureIdCollection, null);

		ArrayList<BCcCustomerCategoryStructureEO> customerCategoryStructureList2 = new ArrayList<>(customerCategoryStructureList);

		for (BCcCustomerCategoryStructureEO customerCategoryStructureEO : customerCategoryStructureList) {

			Collection<BCcCustomerCategoryStructureCompatibilityEO> customerCategoryStructureCompatibilityCollection = customerCategoryStructureEO.getCustomerCategoryStructureCompatibilityCollection();
			if (customerCategoryStructureCompatibilityCollection.size() < minimalCustomerCategoryStructureCompatibilityCollectionSize) {
				return false;
			}

			customerCategoryStructureList2.remove(customerCategoryStructureEO);

			List<BCcCustomerCategoryStructureEO> compatibleCustomerCategoryStructureList = customerCategoryStructureCompatibilityCollection.stream()
					.map(BCcCustomerCategoryStructureCompatibilityEO::getCompatibleCustomerCategoryStructure)
					.collect(Collectors.toList());

			boolean existsIncompatibleCustomerCategoryStructure = customerCategoryStructureList2.stream()
					.anyMatch(aCustomerCategoryStructureEO -> !compatibleCustomerCategoryStructureList.contains(aCustomerCategoryStructureEO));

			if (existsIncompatibleCustomerCategoryStructure) {
				return false;
			}
		}
		return true;
	}

	@Override
	public <T, S, R extends Collection<S>> R normalizeActiveCustomerCategoryData(
			Collection<T> aCustomerCategoryDataSourceCollection,
			Function<T, BCiCustomerCategoryInfo> aCustomerCategoryInfoExtractor,
			BCiCustomerCategoryNormalizedValueResolver<S> aValueResolver,
			Supplier<R> aCollectionCreator) {
		return customerCategoryHelper.normalizeActiveCustomerCategoryData(
				aCustomerCategoryDataSourceCollection,
				aCustomerCategoryInfoExtractor,
				aValueResolver,
				aCollectionCreator);
	}

	@Override
	public List<BCcDataId> getPlanningCustomerCategoryIdList(
			BCcDataId aCustomerCategoryStructureId,
			BCnDataSourceType aDataSourceType) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				LockMode.NONE);

		List<BCcCustomerCategoryStructureItemContextEO> customerCategoryStructureItemContextList =
				aDataSourceType != null ? customerDAO.getCustomerCategoryStructureItemContextList(
						aCustomerCategoryStructureId,
						aDataSourceType) : Collections.emptyList();

		List<BCcDataId> customerCategoryIdList;
		if (customerCategoryStructureItemContextList.isEmpty()) {
			customerCategoryIdList = customerCategoryStructureEO.getCustomerCategoryStructureItemCollection().stream()
					.filter(BCcCustomerCategoryStructureItemEO::isDefaultPlanningCustomerCategory)
					.map(e -> e.getCustomerCategory().getCustomerCategoryId())
					.collect(Collectors.toList());
		}
		else {
			customerCategoryIdList = customerCategoryStructureItemContextList.stream()
					.filter(BCcCustomerCategoryStructureItemContextEO::isDefaultPlanningCustomerCategory)
					.map(e -> e.getCustomerCategoryStructureItem().getCustomerCategory().getCustomerCategoryId())
					.collect(Collectors.toList());
		}

		return customerCategoryIdList;
	}

	private static final class BCcCustomerCategoryLeafHolder {

		private final BCcDataId customerCategoryId;
		private String customerCategoryCode;
		private final Set<String> customerCategoryLeafChildCodeSet;

		private BCcCustomerCategoryLeafHolder(
				BCcDataId aCustomerCategoryId,
				Set<String> aCustomerCategoryLeafChildCodeSet) {
			customerCategoryId = aCustomerCategoryId;
			customerCategoryLeafChildCodeSet = aCustomerCategoryLeafChildCodeSet;
		}

		/**
		 * @return the customerCategoryId
		 */
		public BCcDataId getCustomerCategoryId() {
			return customerCategoryId;
		}

		/**
		 * @return the customerCategoryCode
		 */
		public String getCustomerCategoryCode() {
			return customerCategoryCode;
		}

		/**
		 * @param aCustomerCategoryCode the customerCategoryCode
		 */
		public void setCustomerCategoryCode(String aCustomerCategoryCode) {
			customerCategoryCode = aCustomerCategoryCode;
		}

		/**
		 * @return the customerCategoryLeafChildIdSet
		 */
		public Set<String> getCustomerCategoryLeafChildCodeSet() {
			return customerCategoryLeafChildCodeSet;
		}
	}

}
