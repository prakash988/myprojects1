package com.bcpraha.prj.sdbp.bl.facade.customer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcAbstractDataId;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityIndependentDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.core.customer.BCiCustomerCategoryCoreService;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCcgdCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCigdCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryTOResolver}
 * </p>
 * <p>
 * Description: Customer category TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2021 16:35
 */
@Service
public class BCcCustomerCategoryTOResolver extends BCcCommonTOResolver implements BCiCustomerCategoryTOResolver {

	@Autowired
	private BCiCustomerCategoryCoreService customerCategoryCoreService;

	@Autowired
	private BCcCustomerCategoryTOHelper customerCategoryTOHelper;

	@Override
	public List<BCiCustomerCategorySelectableTreeItemOTO> getAvailableCustomerCategoryTree(
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			Set<BCcDataId> aRelevantCustomerCategoryIdSet,
			boolean aIsTopLevelSelectable,
			boolean aIncludeRoot,
			boolean aIncludeLeafCustomerCategoryCode,
			Set<BCcDataId> aAppendedCustomerCategoryIdSet) {

		Set<BCcDataId> relevantCustomerCategorySet = aRelevantCustomerCategoryIdSet == null ? null : new HashSet<>(
				aRelevantCustomerCategoryIdSet);
		Set<BCcDataId> leafCustomerCategoryIdSet = aIncludeLeafCustomerCategoryCode
				? getCurrentCustomerCategoryLeafSetId(null, null)
				: Collections.emptySet();

		BCigdCustomerCategorySelectableTreeItemOTO topCustomerCategorySelectableTreeItemOTO = customerCategoryCoreService.traverseCustomerCategoryStructure(
				aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
				(aCustomerCategoryId) -> customerCategoryTOHelper.fillCustomerCategorySelectableTreeItemOTO(
						new BCcgdCustomerCategorySelectableTreeItemOTO(),
						aCustomerCategoryId,
						null,
						false,
						true,
						new LinkedList<>()),
				(aCustomerCategorySelectableTreeItemOTO, aEffectiveCustomerCategoryStructureEO) -> {

					BCcDataId customerCategoryId = aEffectiveCustomerCategoryStructureEO.getCustomerCategoryId();
					if (customerCategoryId != null) {
						if (relevantCustomerCategorySet != null && !relevantCustomerCategorySet.contains(customerCategoryId)) {
							return false;
						}
					}

					if (relevantCustomerCategorySet != null) {
						relevantCustomerCategorySet.add(aEffectiveCustomerCategoryStructureEO.getParentCustomerCategoryId());
					}
					aCustomerCategorySelectableTreeItemOTO.setCustomerCategoryName(resolveCustomerCategoryName(
							aEffectiveCustomerCategoryStructureEO,
							leafCustomerCategoryIdSet));

					if (aIncludeRoot || aIsTopLevelSelectable || aEffectiveCustomerCategoryStructureEO.getParentCustomerCategoryId() != null) {
						aCustomerCategorySelectableTreeItemOTO.setSelectable(true);
					}
					return true;
				},
				(aParentData, aChildData) -> {
					aParentData.getChildrenList().add(0, aChildData);
					aParentData.setLeaf(false);
				}
		);

		if (aAppendedCustomerCategoryIdSet != null && !aAppendedCustomerCategoryIdSet.isEmpty()) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
			List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
					aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
					aAppendedCustomerCategoryIdSet,
					null);

			if (aAppendedCustomerCategoryIdSet.size() != effectiveCustomerCategoryStructureList.size()) {
				Set<BCcDataId> customerCategoryIdSet = new HashSet<>(aAppendedCustomerCategoryIdSet);

				effectiveCustomerCategoryStructureList.stream()
						.map(BCcEffectiveCustomerCategoryStructureEO::getCustomerCategoryId)
						.forEach(customerCategoryIdSet::remove);

				if (!customerCategoryIdSet.isEmpty()) {

					List<BCcCustomerCategoryEO> customerCategoryList = customerDAO.getCustomerCategoryList(customerCategoryIdSet, null, null);
					List<BCiCustomerCategorySelectableTreeItemOTO> unknownCustomerCategoryList = customerCategoryList.stream().map(e -> customerCategoryTOHelper.fillCustomerCategorySelectableTreeItemOTO(
							new BCcgdCustomerCategorySelectableTreeItemOTO(),
							e.getCustomerCategoryId(),
							resolveCustomerCategoryName(e, leafCustomerCategoryIdSet),
							true,
							true,
							Collections.emptyList()))
							.collect(Collectors.toList());

					topCustomerCategorySelectableTreeItemOTO.getChildrenList().add(customerCategoryTOHelper.fillCustomerCategorySelectableTreeItemOTO(
							new BCcgdCustomerCategorySelectableTreeItemOTO(),
							new BCcEntityIndependentDataId("unknown"),
							BCsLocalizator.getText(BCrgSDBPBundle.FACADE_CUSTOMER_UNKNOWNCUSTOMERCATEGORY),
							false,
							false,
							unknownCustomerCategoryList));

				}
			}
		}

		if (!aIncludeRoot) {
			return topCustomerCategorySelectableTreeItemOTO.getChildrenList();
		}

		topCustomerCategorySelectableTreeItemOTO.setCustomerCategoryName(BCsLocalizator.getText(BCrgSDBPBundle.FACADE_CUSTOMER_ROOTCUSTOMERCATEGORY));
		topCustomerCategorySelectableTreeItemOTO.setSelectable(aIsTopLevelSelectable);

		return List.of(topCustomerCategorySelectableTreeItemOTO);
	}

	private String resolveCustomerCategoryName(BCiCustomerCategoryInfo aCustomerCategoryInfo, Set<BCcDataId> aCustomerCategoryLeafIdSet) {
		if (aCustomerCategoryLeafIdSet == null || !aCustomerCategoryLeafIdSet.contains(aCustomerCategoryInfo.getCustomerCategoryId())) {
			return aCustomerCategoryInfo.getCustomerCategoryName();
		}

		return aCustomerCategoryInfo.getCustomerCategoryName() + " (" + aCustomerCategoryInfo.getCustomerCategoryCode() + ")";
	}

	@Override
	public void validateCustomerCategorySelection(
			List<BCcDataId> aCustomerCategoryIdList,
			BCcDataId aCustomerCategoryStructureId,
			boolean aRootCustomerCategorySelectable,
			boolean aLeavesOnly,
			Set<BCcDataId> aAppendedCustomerCategoryIdSet) {

		Set<BCcDataId> selectedCustomerCategoryIdSet = new HashSet<>(aCustomerCategoryIdList);
		Set<BCcDataId> parentCustomerCategoryIdSet = new HashSet<>();

		customerCategoryCoreService.traverseCustomerCategoryStructure(
				aCustomerCategoryStructureId,
				e -> e,
				(aCustomerCategoryId, aEffectiveCustomerCategoryStructureEO) -> {

					boolean isSelected = selectedCustomerCategoryIdSet.remove(aCustomerCategoryId);
					boolean isExcluded = parentCustomerCategoryIdSet.contains(aCustomerCategoryId);
					BCcDataId parentCustomerCategoryId = aEffectiveCustomerCategoryStructureEO.getParentCustomerCategoryId();

					if (isSelected && isExcluded) {
						throw new IllegalArgumentException(
								"Invalid customer category selection! - The [" + aCustomerCategoryId + "] is a parent of already selected category!");
					}
					if (!aRootCustomerCategorySelectable && isSelected && parentCustomerCategoryId == null) {
						throw new IllegalArgumentException("Parentless customer category can not be selected! [" + aCustomerCategoryId + "]");
					}
					if (isSelected || isExcluded) {
						if (parentCustomerCategoryId != null) {
							parentCustomerCategoryIdSet.add(parentCustomerCategoryId);
						}
					}
					if (aLeavesOnly && parentCustomerCategoryId != null && selectedCustomerCategoryIdSet.contains(parentCustomerCategoryId)) {
						throw new IllegalArgumentException(
								"Invalid customer category selection! - The [" + parentCustomerCategoryId + "] is not a leaf! The [" + aCustomerCategoryId
										+ "] is its child!");
					}
					return null;
				},
				(aParent, aChild) -> {
				});

		if (!selectedCustomerCategoryIdSet.isEmpty()) {
			Set<BCcDataId> invalidCustomerCategoryIdSet;
			if (aAppendedCustomerCategoryIdSet != null && !aAppendedCustomerCategoryIdSet.isEmpty()) {
				invalidCustomerCategoryIdSet = selectedCustomerCategoryIdSet.stream().
						filter(e -> !aAppendedCustomerCategoryIdSet.contains(e)).collect(Collectors.toSet());
			}
			else {
				invalidCustomerCategoryIdSet = selectedCustomerCategoryIdSet;
			}

			if (!invalidCustomerCategoryIdSet.isEmpty()) {
				String invalidIds = selectedCustomerCategoryIdSet.stream().map(BCcAbstractDataId::toString).collect(Collectors.joining(";"));
				throw new IllegalArgumentException(
						"Invalid customer category selection! Following categories are not part of the structure [" + invalidIds + "]");
			}
		}
	}

	@Override
	public <T> Set<BCcDataId> getCurrentCustomerCategoryLeafSetId(
			Collection<T> aCustomerCategoryIdSourceCollection,
			Function<T, BCcDataId> aCustomerCategoryIdExtractor) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		Set<BCcDataId> customerCategoryIdSet = null;
		if (aCustomerCategoryIdSourceCollection != null) {
			customerCategoryIdSet = aCustomerCategoryIdSourceCollection.stream().map(aCustomerCategoryIdExtractor).collect(Collectors.toSet());
		}
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getActiveCustomerCategoryStructure();

		List<BCcDataId> customerCategoryLeafIdList = customerDAO.getCustomerCategoryLeafIdList(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				customerCategoryIdSet);

		return new HashSet<>(customerCategoryLeafIdList);
	}

	@Override
	public <T> List<BCiKeyValueOTO<BCcDataId, String>> getCustomerCategoryKeyValueList(
			Collection<T> aCustomerCategoryIdSourceCollection,
			Function<T, BCiCustomerCategoryInfo> aCustomerCategoryInfoExtractor) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		Set<BCcDataId> customerCategoryIdSet = null;
		if (aCustomerCategoryIdSourceCollection != null) {
			customerCategoryIdSet = aCustomerCategoryIdSourceCollection.stream()
					.map(e -> aCustomerCategoryInfoExtractor.apply(e).getCustomerCategoryId())
					.collect(Collectors.toSet());
		}

		if (customerCategoryIdSet == null || customerCategoryIdSet.isEmpty()) {
			return Collections.emptyList();
		}

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getActiveCustomerCategoryStructure();
		List<BCcDataId> customerCategoryLeafIdList = customerDAO.getCustomerCategoryLeafIdList(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				customerCategoryIdSet);
		Set<BCcDataId> customerCategoryLeafIdSet = new HashSet<>(customerCategoryLeafIdList);

		List<BCiKeyValueOTO<BCcDataId, String>> customerCategoryKeyValueList = customerCategoryCoreService.normalizeActiveCustomerCategoryData(
				aCustomerCategoryIdSourceCollection,
				aCustomerCategoryInfoExtractor,
				(aCustomerCategoryInfo, aIsActiveCustomerCategory) -> {
					BCiKeyValueOTO<BCcDataId, String> customerKeyValueOTO;
					if (!aIsActiveCustomerCategory) {
						customerKeyValueOTO = customerCategoryTOHelper.fillCustomerCategoryKeyValueOTO(
								new BCcgdKeyValueOTO<>(),
								aCustomerCategoryInfo,
								true);
					}
					else {
						customerKeyValueOTO = customerCategoryTOHelper.fillCustomerCategoryKeyValueOTO(
								new BCcgdKeyValueOTO<>(),
								aCustomerCategoryInfo,
								customerCategoryLeafIdSet);
					}
					return customerKeyValueOTO;
				},
				ArrayList::new);

		return customerCategoryKeyValueList;
	}
}
