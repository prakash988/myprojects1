package com.bcpraha.prj.psafs.bl.core.protocol.authorization;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolAuthorizationRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationHelper}
 * </p>
 * <p>
 * Description: Protocol authorization helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.11.2021 13:57
 */
@Component
public class BCcProtocolAuthorizationHelper {

	@Autowired
	private BCiDaoManager daoManager;

	private final Logger log = LoggerFactory.getLogger(getClass());

	/**
	 * Resolves protocol authorization level
	 *
	 * @param aUserRole user role
	 * @return authorization level
	 */
	public BCnProtocolAuthorizationLevel resolveProtocolAuthorizationLevel(BCnUserRole aUserRole) {
		switch (aUserRole) {
		case SUPERVISOR:
		case NATIONAL_FA_POA:
		case NATIONAL_POA:
			return BCnProtocolAuthorizationLevel.SUPERVISOR;
		case NATIONAL_BACK_OFFICE:
			return BCnProtocolAuthorizationLevel.BACK_OFFICE;
		case NATIONAL_HEAD_OF_KEY_ACCOUNT_MANAGER:
			return BCnProtocolAuthorizationLevel.HEAD_OF_KEY_ACCOUNT_MANAGER;
		case NATIONAL_KEY_ACCOUNT_MANAGER:
			return BCnProtocolAuthorizationLevel.KEY_ACCOUNT_MANAGER;
		case NATIONAL_HEAD_OF_ZONE_MANAGER:
			return BCnProtocolAuthorizationLevel.HEAD_OF_ZONE_MANAGER;
		case NATIONAL_ZONE_MANAGER:
		case NATIONAL_F2M_LEASER:
			return BCnProtocolAuthorizationLevel.ZONE_MANAGER;
		default:
			throw new IllegalStateException("There is no authorization level for the user role [" + aUserRole + "]!");
		}
	}

	/**
	 * Validates car model discount
	 *
	 * @param aProtocolAuthorizationLevel authorization level
	 * @param aProtocolEO protocol EO
	 * @param aCarModelEO car model EO
	 * @param aDiscount discount
	 * @return discount conflict
	 */
	public BCiProtocolAuthorizationCarModelRestrictionConflict validateCarModelDiscount(
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCcProtocolEO aProtocolEO,
			BCiCarModelEO aCarModelEO,
			BigDecimal aDiscount) {

		if (aDiscount == null) {
			return null;
		}

		Map<BCiCarModelEO, BigDecimal> carModelRequestedDiscountMap = Map.of(aCarModelEO, aDiscount);
		List<BCiProtocolAuthorizationCarModelRestrictionConflict> protocolAuthorizationCarModelDiscountConflictList = resolveProtocolAuthorizationCarModelDiscountConflictList(
				aProtocolAuthorizationLevel,
				aProtocolEO,
				carModelRequestedDiscountMap);

		if (protocolAuthorizationCarModelDiscountConflictList == null || protocolAuthorizationCarModelDiscountConflictList.isEmpty()) {
			return null;
		}

		if (protocolAuthorizationCarModelDiscountConflictList.size() == 1) {
			return protocolAuthorizationCarModelDiscountConflictList.get(0);
		}
		throw new IllegalStateException("There is multipce conflict for single model![" + aCarModelEO.getCarModelId() + "]!");
	}

	/**
	 * Resolves protocol authorization car model discount conflict list
	 *
	 * @param aProtocolAuthorizationLevel authorization level
	 * @param aProtocolEO protocol
	 * @param aCarModelRequestedDiscountMap car model requested discount map
	 * @return conflicts
	 */
	public List<BCiProtocolAuthorizationCarModelRestrictionConflict> resolveProtocolAuthorizationCarModelDiscountConflictList(
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCcProtocolEO aProtocolEO,
			Map<BCiCarModelEO, BigDecimal> aCarModelRequestedDiscountMap) {

		if (aCarModelRequestedDiscountMap == null || aCarModelRequestedDiscountMap.isEmpty()) {
			return Collections.emptyList();
		}

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCcMarketMandantEO marketMandantEO = protocolTypeEO.getMarketMandant();

		BCnProtocolBehavior protocolBehavior = resolveProtocolBehavior(protocolTypeEO.getCarModelSetType());

		BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolDAO.findProtocolAuthorization(
				marketMandantEO.getMarketMandantId(),
				BCnProtocolAuthorizationType.DISCOUNT,
				aProtocolAuthorizationLevel,
				protocolBehavior);
		Set<BCcDataId> promoCodeIdSet = aProtocolEO.getProtocolPromoCodeCollection().stream()
				.map(e -> e.getPromoCode().getPromoCodeId())
				.collect(Collectors.toSet());

		List<BCiProtocolAuthorizationCarModelRestrictionConflict> protocolAuthorizationCarModelDiscountConflicts = resolveProtocolAuthorizationCarModelRestrictionConflictList(
				protocolAuthorizationEO,
				aProtocolEO.getMarketMandant(),
				promoCodeIdSet,
				aCarModelRequestedDiscountMap,
				BinaryOperator.minBy(
						Comparator.comparing(BCcProtocolAuthorizationRestrictionEO::getRestrictionValue)
								.thenComparing(BCcProtocolAuthorizationRestrictionEO::getProtocolAuthorizationRestrictionId)));

		return protocolAuthorizationCarModelDiscountConflicts;

	}

	/**
	 * Resolves protocol authorization car model margin conflict list
	 *
	 * @param aProtocolAuthorizationLevel protocol authorization level
	 * @param aProtocolEO protocol EO
	 * @param aProtocolMargin protocol margin
	 * @param aCarModelRequestedMarginMap car model requested margin map
	 * @return restriction conflict list
	 */
	public List<BCiProtocolAuthorizationCarModelRestrictionConflict> resolveProtocolAuthorizationCarModelMarginConflictList(
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCcProtocolEO aProtocolEO,
			BigDecimal aProtocolMargin,
			Map<BCiCarModelEO, BigDecimal> aCarModelRequestedMarginMap) {

		if (aCarModelRequestedMarginMap == null || aCarModelRequestedMarginMap.isEmpty()) {
			return Collections.emptyList();
		}

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCcMarketMandantEO marketMandantEO = protocolTypeEO.getMarketMandant();

		BCnProtocolBehavior protocolBehavior = resolveProtocolBehavior(protocolTypeEO.getCarModelSetType());
		BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolDAO.findProtocolAuthorization(
				marketMandantEO.getMarketMandantId(),
				BCnProtocolAuthorizationType.MARGIN,
				aProtocolAuthorizationLevel,
				protocolBehavior);

		Set<BCcDataId> promoCodeIdSet = aProtocolEO.getProtocolPromoCodeCollection().stream()
				.map(e -> e.getPromoCode().getPromoCodeId())
				.collect(Collectors.toSet());

		List<BCiProtocolAuthorizationCarModelRestrictionConflict> protocolAuthorizationCarModelMarginConflicts = resolveProtocolAuthorizationCarModelRestrictionConflictList(
				protocolAuthorizationEO,
				aProtocolEO.getMarketMandant(),
				promoCodeIdSet,
				aCarModelRequestedMarginMap,
				BinaryOperator.maxBy(
						Comparator.comparing(BCcProtocolAuthorizationRestrictionEO::getRestrictionValue)
								.thenComparing(BCcProtocolAuthorizationRestrictionEO::getProtocolAuthorizationRestrictionId)));

		if (protocolAuthorizationEO != null) {
			List<BCcProtocolAuthorizationRestrictionEO> protocolAuthorizationRestrictionList = protocolDAO.getProtocolAuthorizationRestrictionList(
					protocolAuthorizationEO.getProtocolAuthorizationId(),
					BCnProtocolAuthorizationCarModelType.TOTAL,
					null,
					null,
					promoCodeIdSet,
					BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE);

			for (BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO : protocolAuthorizationRestrictionList) {
				validateCarModelRestrictedValue(
						null,
						aProtocolMargin,
						protocolAuthorizationRestrictionEO,
						protocolAuthorizationCarModelMarginConflicts);
			}
		}

		return protocolAuthorizationCarModelMarginConflicts;

	}

	private List<BCiProtocolAuthorizationCarModelRestrictionConflict> resolveProtocolAuthorizationCarModelRestrictionConflictList(
			BCcProtocolAuthorizationEO aProtocolAuthorizationEO,
			BCcMarketMandantEO aMarketMandantEO,
			Set<BCcDataId> aPromoCodeIdSet,
			Map<BCiCarModelEO, BigDecimal> aCarModelRequestedValueMap,
			BinaryOperator<BCcProtocolAuthorizationRestrictionEO> aMostStrictRestrictionResolver) {

		if (aProtocolAuthorizationEO == null) {
			return new ArrayList<>();
		}

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCnProtocolBehavior protocolBehavior = aProtocolAuthorizationEO.getProtocolBehavior();

		List<BCiProtocolAuthorizationCarModelRestrictionConflict> carModelRestrictionConflictList = new ArrayList<>();

		if (BCnProtocolBehavior.STANDARD.equals(protocolBehavior)) {

			Set<BCcDataId> carModelIdSet = aCarModelRequestedValueMap.keySet().stream().map(BCiCarModelEO::getCarModelId)
					.filter(Objects::nonNull)
					.collect(Collectors.toSet());

			if (carModelIdSet.size() != aCarModelRequestedValueMap.keySet().size()) {
				throw new IllegalStateException("Car model id cant be null for standard protocols!");
			}

			List<BCcProtocolAuthorizationRestrictionEO> protocolAuthorizationRestrictionList = protocolDAO.getProtocolAuthorizationRestrictionList(
					aProtocolAuthorizationEO.getProtocolAuthorizationId(),
					BCnProtocolAuthorizationCarModelType.CAR_MODEL,
					carModelIdSet,
					null,
					aPromoCodeIdSet,
					BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE);

			Map<BCiCarModelEO, BCcProtocolAuthorizationRestrictionEO> carModelProtocolAuthorizationRestrictionMap = protocolAuthorizationRestrictionList.stream()
					.filter(e -> !e.isImportError() && e.getRestrictionValue() != null)
					.collect(Collectors.toMap(
							e -> e.getProtocolAuthorizationCarModel().getCarModel(),
							Function.identity(),
							aMostStrictRestrictionResolver));

			for (Map.Entry<BCiCarModelEO, BigDecimal> entry : aCarModelRequestedValueMap.entrySet()) {
				BCiCarModelEO carModelEO = entry.getKey();
				BigDecimal requestedValue = entry.getValue();

				BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO = carModelProtocolAuthorizationRestrictionMap.get(
						carModelEO);

				validateCarModelRestrictedValue(carModelEO, requestedValue, protocolAuthorizationRestrictionEO, carModelRestrictionConflictList);
			}
		}
		else if (BCnProtocolBehavior.TENDER.equals(protocolBehavior)) {
			BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

			Map<Pair<BCcDataId, BCcDataId>, List<Pair<BCiCarModelEO, BigDecimal>>> externalCarLineAndUtilizationIdCarModelIdRequestedRestrictionMap = new HashMap<>();
			for (Map.Entry<BCiCarModelEO, BigDecimal> entry : aCarModelRequestedValueMap.entrySet()) {
				BCiCarModelEO carModelEO = entry.getKey();
				BigDecimal requestedValue = entry.getValue();

				String carLineCode = resolveCarModelAttribute(carModelEO, BCnCarModelAttributeType.CAR_LINE);
				String carUtilizationCode = resolveCarModelAttribute(carModelEO, BCnCarModelAttributeType.UTILIZATION);

				if (carLineCode == null || carUtilizationCode == null) {
					log.warn("The car model [" + carModelEO.getCarModelCode() + "] doesn't have car line code or car utilization code defined!");
					continue;
				}

				BCcExternalCarLineEO externalCarLineEO = carModelDAO.findExternalCarLine(
						aMarketMandantEO.getMarketMandantId(),
						carLineCode);
				BCcExternalCarUtilizationEO externalCarUtilizationEO = carModelDAO.findExternalCarUtilization(
						aMarketMandantEO.getMarketMandantId(),
						carUtilizationCode);

				if (externalCarLineEO == null) {
					log.warn(
							"The car model [" + carModelEO.getCarModelCode() + "] can't be validated. There is no car line for the code [" + carLineCode
									+ "]!");
					continue;
				}

				if (externalCarUtilizationEO == null) {
					log.warn(
							"The car model [" + carModelEO.getCarModelCode() + "] can't be validated. There is no car utilizaiton for the code ["
									+ carUtilizationCode + "]!");
					continue;
				}

				List<Pair<BCiCarModelEO, BigDecimal>> carModelRestrictionList = externalCarLineAndUtilizationIdCarModelIdRequestedRestrictionMap.computeIfAbsent(
						Pair.of(externalCarLineEO.getExternalCarLineId(), externalCarUtilizationEO.getExternalCarUtilizationId()),
						(e -> new ArrayList<>()));
				carModelRestrictionList.add(Pair.of(carModelEO, requestedValue));
			}

			List<BCcProtocolAuthorizationRestrictionEO> protocolAuthorizationRestrictionList = protocolDAO.getProtocolAuthorizationRestrictionList(
					aProtocolAuthorizationEO.getProtocolAuthorizationId(),
					BCnProtocolAuthorizationCarModelType.CAR_LINE,
					null,
					externalCarLineAndUtilizationIdCarModelIdRequestedRestrictionMap.keySet(),
					aPromoCodeIdSet,
					BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE);

			Map<Pair<BCcDataId, BCcDataId>, BCcProtocolAuthorizationRestrictionEO> externalCarLineAndUtilizationProtocolAuthorizationRestrictionMap =
					protocolAuthorizationRestrictionList.stream()
							.filter(e -> !e.isImportError() && e.getRestrictionValue() != null)
							.collect(Collectors.toMap(
									e -> Pair.of(
											e.getProtocolAuthorizationCarModel().getExternalCarLineId(),
											e.getProtocolAuthorizationCarModel().getExternalCarUtilizationId()),
									Function.identity(),
									aMostStrictRestrictionResolver));

			for (Map.Entry<Pair<BCcDataId, BCcDataId>, List<Pair<BCiCarModelEO, BigDecimal>>> entry
					: externalCarLineAndUtilizationIdCarModelIdRequestedRestrictionMap.entrySet()) {
				Pair<BCcDataId, BCcDataId> carLineAndUtilizationIdPair = entry.getKey();
				List<Pair<BCiCarModelEO, BigDecimal>> carModelRestrictionList = entry.getValue();

				for (Pair<BCiCarModelEO, BigDecimal> carModelIdRequestedRestrictionPair : carModelRestrictionList) {
					BCiCarModelEO carModelEO = carModelIdRequestedRestrictionPair.getLeft();
					BigDecimal requestedValue = carModelIdRequestedRestrictionPair.getRight();

					BCcProtocolAuthorizationRestrictionEO protocolAuthorizationRestrictionEO =
							externalCarLineAndUtilizationProtocolAuthorizationRestrictionMap.get(carLineAndUtilizationIdPair);

					validateCarModelRestrictedValue(
							carModelEO,
							requestedValue,
							protocolAuthorizationRestrictionEO,
							carModelRestrictionConflictList);
				}
			}
		}

		return carModelRestrictionConflictList;

	}

	private BCnProtocolBehavior resolveProtocolBehavior(BCnProtocolCarModelSetType aProtocolCarModelSetType) {
		switch (aProtocolCarModelSetType) {
		case STANDARD:
			return BCnProtocolBehavior.STANDARD;
		case CUSTOM:
			return BCnProtocolBehavior.TENDER;
		default:
			throw new IllegalStateException("Unknown protocol car model set type [" + aProtocolCarModelSetType + "]!");
		}
	}

	private String resolveCarModelAttribute(BCiCarModelEO aCarModelEO, BCnCarModelAttributeType aCarModelAttributeType) {

		String value = aCarModelEO.getCarModelAttributeCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getAttributeType(), aCarModelAttributeType))
				.map(BCcCarModelAttributeEO::getValue)
				.findFirst()
				.orElse(null);
		return value;
	}

	/**
	 * @param aCarModelIEO car model EO
	 * @param aRequestedValue requested restriction for the given car model
	 * @param aProtocolAuthorizationRestrictionEO minimal of the max protocol authorization restrictions
	 * @param aRestrictionConflictList list of fields used to construct conflict messages (on PL)
	 */
	private void validateCarModelRestrictedValue(
			BCiCarModelEO aCarModelIEO,
			BigDecimal aRequestedValue,
			BCcProtocolAuthorizationRestrictionEO aProtocolAuthorizationRestrictionEO,
			List<BCiProtocolAuthorizationCarModelRestrictionConflict> aRestrictionConflictList) {

		if (aProtocolAuthorizationRestrictionEO == null || aRequestedValue == null) {
			return;
		}

		BigDecimal restrictedValue = aProtocolAuthorizationRestrictionEO.getRestrictionValue();
		if (restrictedValue == null) {
			return;
		}

		BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModelEO = aProtocolAuthorizationRestrictionEO.getProtocolAuthorizationCarModel();
		BCcProtocolAuthorizationEO protocolAuthorizationEO = protocolAuthorizationCarModelEO.getProtocolAuthorization();
		BCnProtocolAuthorizationType protocolAuthorizationType = protocolAuthorizationEO.getProtocolAuthorizationType();

		boolean isValidValue;
		if (BCnProtocolAuthorizationType.DISCOUNT.equals(protocolAuthorizationType)) {
			isValidValue = aRequestedValue.compareTo(restrictedValue) <= 0;
		}
		else if (BCnProtocolAuthorizationType.MARGIN.equals(protocolAuthorizationType)) {
			isValidValue = aRequestedValue.compareTo(restrictedValue) >= 0;
		}
		else {
			throw new IllegalArgumentException("Unsupported restriction type [" + protocolAuthorizationType + "]!");
		}

		if (!isValidValue) {
			BCiProtocolAuthorizationCarModelRestrictionConflict restrictionConflict = new BCcProtocolAuthorizationCarModelRestrictionConflict(
					protocolAuthorizationCarModelEO.getCarModelType(),
					aCarModelIEO != null ? aCarModelIEO.getCarModelCode() : null,
					aCarModelIEO != null ? aCarModelIEO.getCarModelName() : null,
					aProtocolAuthorizationRestrictionEO.getPromoCode().getPromoCode(),
					aRequestedValue,
					restrictedValue);

			aRestrictionConflictList.add(restrictionConflict);
		}
	}

	private static final class BCcProtocolAuthorizationCarModelRestrictionConflict
			implements BCiProtocolAuthorizationCarModelRestrictionConflict {

		private final BCnProtocolAuthorizationCarModelType carModelType;
		private final String carModelCode;
		private final String carModelName;
		private final String promoCode;
		private final BigDecimal requestedValue;
		private final BigDecimal restrictionValue;

		/**
		 * @param aCarModelType car model type
		 * @param aCarModelCode car model "ID" (code)
		 * @param aCarModelName car model name
		 * @param aPromoCode promo code "code"
		 * @param aRequestedValue the requested value
		 * @param aRestrictionValue maximal discount / minimal margin
		 */
		private BCcProtocolAuthorizationCarModelRestrictionConflict(
				BCnProtocolAuthorizationCarModelType aCarModelType,
				String aCarModelCode,
				String aCarModelName,
				String aPromoCode,
				BigDecimal aRequestedValue,
				BigDecimal aRestrictionValue) {
			carModelType = aCarModelType;
			carModelCode = aCarModelCode;
			carModelName = aCarModelName;
			promoCode = aPromoCode;
			requestedValue = aRequestedValue;
			restrictionValue = aRestrictionValue;
		}

		@Override
		public BCnProtocolAuthorizationCarModelType getCarModelType() {
			return carModelType;
		}

		@Override
		public String getCarModelCode() {
			return carModelCode;
		}

		@Override
		public String getCarModelName() {
			return carModelName;
		}

		@Override
		public String getPromoCode() {
			return promoCode;
		}

		@Override
		public BigDecimal getRequestedValue() {
			return requestedValue;
		}

		@Override
		public BigDecimal getRestrictionValue() {
			return restrictionValue;
		}

	}

}
