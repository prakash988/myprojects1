package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCsPromoteActionUtils;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarModelSetResolver;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCcgdPromoteActionStatisticsReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionStatisticsReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCigdPromoteActionStatisticsReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCcgdPromoteActionStatisticsItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCnPromoteActionStatisticsGroupingType;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionStatisticsItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;

/**
 * <p>
 * Title: {@link BCcPromoteActionStatisticsTOResolver}
 * </p>
 * <p>
 * Description: Promote action statistics TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 11:26 AM
 */
@Service
public class BCcPromoteActionStatisticsTOResolver extends BCcCommonTOResolver implements BCiPromoteActionStatisticsTOResolver,
		ApplicationContextAware {

	@Autowired
	private BCcPromoteActionStatisticsTOHelper promoteActionStatisticsTOHelper;

	private ApplicationContext applicationContext;

	@Override
	public void setApplicationContext(ApplicationContext aApplicationContext) throws BeansException {
		applicationContext = aApplicationContext;
	}

	@Override
	public BCiPromoteActionStatisticsReportDataOTO resolvePromoteActionStatisticsReportData(
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			Boolean aIncludeForecast,
			Boolean aIncludeForecastWithPrognosis) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);

		List<BCiPromoteActionStatisticsItemOTO> promoteActionStatisticsItemList = resolvePromoteActionStatisticsItemList(
				promoteActionVersionEO,
				aPromoteActionCarBrand,
				aPrimaryGroupingType,
				aSecondaryGroupingType,
				aIncludeForecast);

		List<BCnPromoteActionStatisticsNodeType> promoteActionStatisticsGroupingTypeChainList = resolvePromoteActionStatisticsGroupingLevelTypeList(
				aPrimaryGroupingType,
				aSecondaryGroupingType,
				aPromoteActionCarBrand);

		Integer treeHeight = promoteActionStatisticsGroupingTypeChainList.size() + 1;

		BCigdPromoteActionStatisticsReportDataOTO promoteActionStatisticsReportDataOTO = promoteActionStatisticsTOHelper.fillPromoteActionStatisticsReportDataOTO(
				new BCcgdPromoteActionStatisticsReportDataOTO(),
				promoteActionVersionEO,
				promoteActionStatisticsItemList,
				aIncludeForecast,
				aIncludeForecastWithPrognosis,
				treeHeight);

		return promoteActionStatisticsReportDataOTO;
	}

	@Override
	public List<BCiPromoteActionStatisticsItemOTO> resolvePromoteActionStatisticsItemList(
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			Boolean aIncludeForecast) {

		BCiCarModelSetResolver carModelSetResolver = applicationContext.getBean(
				BCiCarModelSetResolver.class);
		BCiPromoteActionStatisticsCache promoteActionStatisticsDataCache = new BCcPromoteActionStatisticsCache(
				getDaoManager(),
				aPromoteActionVersionEO,
				carModelSetResolver);

		List<BCnPromoteActionStatisticsNodeType> promoteActionStatisticsGroupingTypeChainList = resolvePromoteActionStatisticsGroupingLevelTypeList(
				aPrimaryGroupingType,
				aSecondaryGroupingType,
				aPromoteActionCarBrand);
		BCcPromoteActionStatisticsItemKey rootNodeKey = new BCcPromoteActionStatisticsItemKey(
				aPromoteActionCarBrand.getCarBrand(),
				null,
				null);

		List<BCcPromoteActionStatisticsNode> nodeList = resolvePromoteActionStatisticsChildNodeList(
				rootNodeKey,
				0,
				promoteActionStatisticsGroupingTypeChainList,
				promoteActionStatisticsDataCache);

		// Root node.
		BCcPromoteActionStatisticsNode rootNode = new BCcPromoteActionStatisticsNode(
				BCnPromoteActionStatisticsNodeType.TOTAL,
				BCsLocalizator.getText(BCrgSDBPBundle.PROMOTEACTION_FACADE_PLANNING_MONETARY_PROMOTEACTIONSTATIST),
				rootNodeKey);
		if (nodeList != null && !nodeList.isEmpty()) {
			rootNode.setChildrenList(nodeList);
		}

		Map<BCcPromoteActionStatisticsItemKey, BCcPromoteActionStatisticsItemEO> promoteActionStatisticsItemMap = resolvePromoteActionStatisticsItemMap(
				aPromoteActionVersionEO,
				aPromoteActionCarBrand.getCarBrand());

		BigDecimal elapsedPeriodPortion = resolvePromoteActionElapsedPortion(aPromoteActionVersionEO);

		// Creation of the root item OTO.
		BCiPromoteActionStatisticsItemOTO rootNodeOTOTree = resolvePromoteActionStatisticsItemOTO(
				rootNode,
				promoteActionStatisticsItemMap,
				aIncludeForecast,
				elapsedPeriodPortion,
				promoteActionStatisticsGroupingTypeChainList.size());

		return List.of(rootNodeOTOTree);
	}

	/**
	 * Resolves promote action elapsed portion
	 *
	 * @param aPromoteActionVersionEO promote action version EO
	 * @return {@code NULL} - when the reference date is not known or is before the validity period
	 * 		1.0 - when the whole validity period has passed (reference date is after validUntil)
	 * 		otherwise values between 0 and 1 with scale of 6
	 */
	private BigDecimal resolvePromoteActionElapsedPortion(BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		return BCsPromoteActionUtils.resolvePromoteActionElapsedPortion(
				aPromoteActionVersionEO.getActualDataReferenceDate(),
				aPromoteActionVersionEO.getValidSince(),
				aPromoteActionVersionEO.getValidUntil());
	}

	private List<BCnPromoteActionStatisticsNodeType> resolvePromoteActionStatisticsGroupingLevelTypeList(
			BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			BCnPromoteActionCarBrand aPromoteActionCarBrand) {

		List<BCnPromoteActionStatisticsNodeType> statisticsGroupingChainList = Stream.of(aPrimaryGroupingType, aSecondaryGroupingType)
				.filter(Objects::nonNull)
				.map(e -> {
					if (BCnPromoteActionStatisticsGroupingType.CUSTOMER_CATEGORY.equals(e)) {
						return BCnPromoteActionStatisticsNodeType.CUSTOMER_CATEGORY;
					}
					else if (BCnPromoteActionStatisticsGroupingType.MODEL.equals(e)) {
						return BCnPromoteActionStatisticsNodeType.CAR_MODEL;
					}
					else {
						throw new IllegalArgumentException("Unsuported grouping type [" + e.getName() + "]");
					}
				})
				.collect(Collectors.toList());

		if (BCnPromoteActionCarBrand.SEAT_CUPRA.equals(aPromoteActionCarBrand)) {
			statisticsGroupingChainList.add(0, BCnPromoteActionStatisticsNodeType.CAR_BRAND);
		}

		return statisticsGroupingChainList;
	}

	private List<BCcPromoteActionStatisticsNode> resolvePromoteActionStatisticsChildNodeList(
			BCcPromoteActionStatisticsItemKey aPromoteActionStatisticsItemKey,
			Integer aCurrentLevel,
			List<BCnPromoteActionStatisticsNodeType> aStatisticsGroupingTypeList,
			BCiPromoteActionStatisticsCache aPromoteActionStatisticsCache) {

		if (aCurrentLevel == aStatisticsGroupingTypeList.size()) {
			return null;
		}

		BCnPromoteActionStatisticsNodeType levelType = aStatisticsGroupingTypeList.get(aCurrentLevel);
		List<BCcPromoteActionStatisticsNode> promoteActionStatisticsNodeList = resolvePromoteActionStatisticsLevelNodeList(
				aPromoteActionStatisticsItemKey,
				levelType,
				aPromoteActionStatisticsCache);

		for (BCcPromoteActionStatisticsNode parentNode : promoteActionStatisticsNodeList) {

			List<BCcPromoteActionStatisticsNode> childNodeList = resolvePromoteActionStatisticsChildNodeList(
					parentNode.getPromoteActionStatisticsItemKey(),
					aCurrentLevel + 1,
					aStatisticsGroupingTypeList,
					aPromoteActionStatisticsCache);

			if (childNodeList != null) {
				parentNode.setChildrenList(childNodeList);
			}
		}

		return promoteActionStatisticsNodeList;
	}

	private List<BCcPromoteActionStatisticsNode> resolvePromoteActionStatisticsLevelNodeList(
			BCcPromoteActionStatisticsItemKey aPromoteActionStatisticsItemKey,
			BCnPromoteActionStatisticsNodeType aStatisticsGroupingType,
			BCiPromoteActionStatisticsCache aPromoteActionStatisticsCache) {

		List<BCcPromoteActionStatisticsNode> promoteActionStatisticsNodeList = new ArrayList<>();

		if (BCnPromoteActionStatisticsNodeType.CAR_BRAND.equals(aStatisticsGroupingType)) {

			promoteActionStatisticsNodeList = Stream.of(BCnCarBrand.values())
					.map(e -> {
						BCcPromoteActionStatisticsNode childNode = new BCcPromoteActionStatisticsNode(
								aStatisticsGroupingType,
								BCsLocalizator.getText(e.getLocalizationKey()),
								new BCcPromoteActionStatisticsItemKey(
										e,
										aPromoteActionStatisticsItemKey.getCarModelId(),
										aPromoteActionStatisticsItemKey.getCustomerCategoryId()));
						return childNode;
					})
					.collect(Collectors.toList());
		}
		else if (BCnPromoteActionStatisticsNodeType.CAR_MODEL.equals(aStatisticsGroupingType)) {

			List<BCcCarModelEO> carModelEOList = aPromoteActionStatisticsCache.getPromoteActionCarModelList(aPromoteActionStatisticsItemKey.getCarBrand());

			promoteActionStatisticsNodeList = carModelEOList.stream()
					.map(e -> {
						BCcPromoteActionStatisticsNode childNode = new BCcPromoteActionStatisticsNode(
								aStatisticsGroupingType,
								e.getCarModelName(),
								new BCcPromoteActionStatisticsItemKey(
										aPromoteActionStatisticsItemKey.getCarBrand(),
										e.getCarModelId(),
										aPromoteActionStatisticsItemKey.getCustomerCategoryId()
								));
						return childNode;

					}).collect(Collectors.toList());
		}
		else if (BCnPromoteActionStatisticsNodeType.CUSTOMER_CATEGORY.equals(aStatisticsGroupingType)) {

			List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = aPromoteActionStatisticsCache.getCustomerCategoryList();

			promoteActionStatisticsNodeList = effectiveCustomerCategoryStructureList.stream()
					.map(e -> {
						BCcPromoteActionStatisticsNode childNode = new BCcPromoteActionStatisticsNode(
								aStatisticsGroupingType,
								e.getCustomerCategoryName(),
								new BCcPromoteActionStatisticsItemKey(
										aPromoteActionStatisticsItemKey.getCarBrand(),
										aPromoteActionStatisticsItemKey.getCarModelId(),
										e.getCustomerCategoryId()));
						return childNode;
					})
					.collect(Collectors.toList());
		}

		return promoteActionStatisticsNodeList;
	}

	private Map<BCcPromoteActionStatisticsItemKey, BCcPromoteActionStatisticsItemEO> resolvePromoteActionStatisticsItemMap(
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCnCarBrand aCarBrand) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		List<BCcPromoteActionStatisticsItemEO> promoteActionStatisticsItemList = promoteActionDAO.getPromoteActionStatisticList(
				aPromoteActionVersionEO.getPromoteActionVersionId(),
				aCarBrand,
				true);

		Map<BCcPromoteActionStatisticsItemKey, BCcPromoteActionStatisticsItemEO> promoteActionStatisticsItemMap = promoteActionStatisticsItemList.stream()
				.collect(
						Collectors.toMap(
								k -> new BCcPromoteActionStatisticsItemKey(
										k.getCarBrand(),
										k.getCarModel() != null ? k.getCarModel().getCarModelId() : null,
										k.getCustomerCategory() != null ? k.getCustomerCategory().getCustomerCategoryId() : null),
								v -> v));

		return promoteActionStatisticsItemMap;
	}

	private BCiPromoteActionStatisticsItemOTO resolvePromoteActionStatisticsItemOTO(
			BCcPromoteActionStatisticsNode aPromoteActionStatisticsNode,
			Map<BCcPromoteActionStatisticsItemKey, BCcPromoteActionStatisticsItemEO> aPromoteActionStatisticsItemKeyMap,
			boolean aIncludeForecast,
			BigDecimal aElapsedPeriodPortion,
			Integer aItemLevel) {

		BCcPromoteActionStatisticsItemEO promoteActionStatisticsItemEO = aPromoteActionStatisticsItemKeyMap.get(aPromoteActionStatisticsNode.getPromoteActionStatisticsItemKey());
		if (promoteActionStatisticsItemEO == null) {
			promoteActionStatisticsItemEO = new BCcPromoteActionStatisticsItemEO();
		}

		List<BCiPromoteActionStatisticsItemOTO> childList = aPromoteActionStatisticsNode.getChildrenList().stream()
				.map(e -> {
					BCiPromoteActionStatisticsItemOTO childOTO = resolvePromoteActionStatisticsItemOTO(
							e,
							aPromoteActionStatisticsItemKeyMap,
							aIncludeForecast,
							aElapsedPeriodPortion,
							aItemLevel - 1);
					return childOTO;
				}).collect(Collectors.toList());

		BCiPromoteActionStatisticsItemOTO promoteActionStatisticsItemOTO = promoteActionStatisticsTOHelper.fillPromoteActionStatisticsItemOTO(
				new BCcgdPromoteActionStatisticsItemOTO(),
				aPromoteActionStatisticsNode.getNodeName(),
				aItemLevel,
				promoteActionStatisticsItemEO,
				aIncludeForecast,
				aElapsedPeriodPortion,
				childList);

		return promoteActionStatisticsItemOTO;
	}

	private static final class BCcPromoteActionStatisticsItemKey {

		private final BCnCarBrand carBrand;

		private final BCcDataId carModelId;

		private final BCcDataId customerCategoryId;

		private BCcPromoteActionStatisticsItemKey(BCnCarBrand aCarBrand, BCcDataId aCarModelId, BCcDataId aCustomerCategoryId) {
			carBrand = aCarBrand;
			carModelId = aCarModelId;
			customerCategoryId = aCustomerCategoryId;
		}

		/**
		 * @return the car brand
		 */
		public BCnCarBrand getCarBrand() {
			return carBrand;
		}

		/**
		 * @return the car model id
		 */
		public BCcDataId getCarModelId() {
			return carModelId;
		}

		/**
		 * @return the customer category id
		 */
		public BCcDataId getCustomerCategoryId() {
			return customerCategoryId;
		}

		@Override
		public boolean equals(Object aObj) {

			if (aObj == this) {
				return true;
			}
			if (aObj == null) {
				return false;
			}
			if (!(this.getClass().equals(aObj.getClass()))) {
				return false;
			}

			BCcPromoteActionStatisticsItemKey obj = (BCcPromoteActionStatisticsItemKey) aObj;
			return BCsObjectUtils.objectsEqual(carBrand, obj.getCarBrand())
					&& BCsObjectUtils.objectsEqual(carModelId, obj.getCarModelId())
					&& BCsObjectUtils.objectsEqual(customerCategoryId, obj.getCustomerCategoryId());
		}

		@Override
		public int hashCode() {
			BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
			builder.append(carBrand);
			builder.append(carModelId);
			builder.append(customerCategoryId);

			return builder.toHashCode();
		}

		@Override
		public String toString() {
			return Stream.of(carBrand, carModelId, customerCategoryId)
					.map(e -> e == null ? "null" : e.toString())
					.collect(Collectors.joining(","));
		}
	}

	private static final class BCcPromoteActionStatisticsNode {

		private final BCnPromoteActionStatisticsNodeType nodeType;

		private final String nodeName;

		private final BCcPromoteActionStatisticsItemKey promoteActionStatisticsItemKey;

		private List<BCcPromoteActionStatisticsNode> childrenList = new ArrayList<>();

		/**
		 * Constructs {@link BCcPromoteActionStatisticsNode}
		 *
		 * @param aStatisticsItemFlatMapKey statistics item flat map key
		 */
		private BCcPromoteActionStatisticsNode(
				BCnPromoteActionStatisticsNodeType aPromoteActionStatisticsNodeType,
				String aNodeName,
				BCcPromoteActionStatisticsItemKey aStatisticsItemFlatMapKey) {
			nodeType = aPromoteActionStatisticsNodeType;
			nodeName = aNodeName;
			promoteActionStatisticsItemKey = aStatisticsItemFlatMapKey;
		}

		/**
		 * @param aChildrenNodeList set aChildrenNodeList
		 */
		public void setChildrenList(List<BCcPromoteActionStatisticsNode> aChildrenNodeList) {
			this.childrenList = aChildrenNodeList;
		}

		/**
		 * @return aChildrenNodeList node
		 */
		public List<BCcPromoteActionStatisticsNode> getChildrenList() {
			return childrenList;
		}

		/**
		 * @return the nodeType
		 */
		public BCnPromoteActionStatisticsNodeType getNodeType() {
			return nodeType;
		}

		/**
		 * @return the nodeName
		 */
		public String getNodeName() {
			return nodeName;
		}

		/**
		 * @return the promoteActionStatisticsItemKey
		 */
		public BCcPromoteActionStatisticsItemKey getPromoteActionStatisticsItemKey() {
			return promoteActionStatisticsItemKey;
		}

	}

}
