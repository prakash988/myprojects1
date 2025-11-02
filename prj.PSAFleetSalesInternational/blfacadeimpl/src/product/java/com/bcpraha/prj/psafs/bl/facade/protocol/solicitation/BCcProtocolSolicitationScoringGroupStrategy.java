package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import java.time.LocalDate;
import java.time.temporal.IsoFields;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.commons.lang3.tuple.Triple;
import org.hibernate.LockMode;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.core.extsys.carpool.BCiExternalCarPoolData;
import com.bcpraha.prj.psafs.bl.core.extsys.carpool.BCiExternalCarPoolProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolSolicitationTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringGroupProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationScoringGroupStrategy}
 * </p>
 * <p>
 * Description: Protocol solicitation base data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.09.2023 16:43
 */
@Component
public class BCcProtocolSolicitationScoringGroupStrategy extends BCcProtocolSolicitationCommonStrategy
		implements BCiProtocolSolicitationStrategy {

	private static final String CAR_POOL_COMMIT_CONFIRMATION_MESSAGE_CODE = "CPVM01";
	private static final String CAR_POOL_CAR_COUNT_LESSER_THEN_EXTERNAL_CAR_POOL_CAR_COUNT_MESSAGE_CODE = "CPVM02";

	@Override
	protected Date resolveReferenceDate() {
		Date referenceDate = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate());
		return referenceDate;
	}

	@Override
	public boolean isMultiMandantProtocolCreationSupported(BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		BCcMarketEO marketEO = aProtocolSolicitationEO.getMarket();
		return marketEO.isMultiMandantProtocolCreationSupported();
	}

	@Override
	public boolean isProtocolTypeSelectionSupported() {
		return false;
	}

	@Override
	public boolean isScoringGroupSelectionSupported() {
		return true;
	}

	@Override
	public BCiProtocolSolicitationBaseData resolveDefaultProtocolSolicitationBaseData(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		Date referenceDate = resolveReferenceDate();

		Triple<BCcProtocolEO, BCcProtocolBaseConditionEO, BCcScoringGroupEO> triple = resolveDefaultProtocol(
				aCustomerEO,
				aMarketMandantEO,
				referenceDate);
		if (triple != null) {
			BCcPromoCodeEO promoCodeEO = resolveDefaultPromoCode(triple.getRight(), triple.getLeft());
			return createProtocolSolicitationBaseData(
					aMarketMandantEO,
					referenceDate,
					triple.getRight(),
					triple.getMiddle(),
					triple.getLeft(),
					promoCodeEO);
		}

		List<BCcScoringGroupEO> scoringGroupList = protocolDAO.getScoringGroupList(
				null,
				null,
				Set.of(aMarketMandantEO.getMarketMandantId()),
				null,
				BCcDateRange.of(null, referenceDate),
				BCcDateRange.of(referenceDate, null),
				null,
				BCnScoringGroupState.getReleasedStateSet());

		BCcScoringGroupEO scoringGroupEO = scoringGroupList.stream().min(Comparator.comparing(BCcScoringGroupEO::getSolicitationOrder)).orElse(
				null);

		return createProtocolSolicitationBaseData(aMarketMandantEO, referenceDate, scoringGroupEO, null, null, null);

	}

	private BCcPromoCodeEO resolveDefaultPromoCode(
			BCcScoringGroupEO aScoringGroupEO,
			BCcProtocolEO aProtocolEO) {
		if (!BCnScoringGroupPromoCodeSelectionType.MANUAL.equals(aScoringGroupEO.getPromoCodeSelectionType())) {
			return null;
		}

		if (aProtocolEO != null) {
			return aProtocolEO.getProtocolPromoCodeCollection().stream().map(BCcProtocolPromoCodeEO::getPromoCode).findFirst().orElse(null);
		}
		return null;
	}

	private Triple<BCcProtocolEO, BCcProtocolBaseConditionEO, BCcScoringGroupEO> resolveDefaultProtocol(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			Date aReferenceDate) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolEO> protocolList = resolveProtocolList(
				aMarketMandantEO.getMarketMandantId(),
				aCustomerEO.getCustomerId(),
				aReferenceDate);

		Triple<BCcProtocolEO, BCcProtocolBaseConditionEO, BCcScoringGroupEO> defaultProtocolData = protocolList.stream().map(
						e -> {

							BCcProtocolTypeEO protocolTypeEO = e.getProtocolBaseCondition().getProtocolType();

							BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
									protocolTypeEO.getProtocolTypeId(),
									aReferenceDate);

							if (protocolBaseConditionEO == null) {
								return null;
							}

							BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseConditionEO = protocolBaseConditionEO.getScoringGroupProtocolBaseCondition();
							if (scoringGroupProtocolBaseConditionEO == null) {
								return null;
							}

							return Triple.of(
									e,
									protocolBaseConditionEO,
									scoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType().getScoringGroup());
						}).filter(Objects::nonNull)
				.min(Comparator.comparing(e -> e.getRight().getSolicitationOrder()))
				.orElse(null);
		return defaultProtocolData;
	}

	@Override
	public BCiProtocolSolicitationBaseData resolveProtocolSolicitationBaseData(BCcProtocolEO aProtocolEO, Date aReferenceDate) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				protocolTypeEO.getProtocolTypeId(),
				aReferenceDate);

		if (protocolBaseConditionEO == null) {
			throw new IllegalArgumentException("No available base conditions!");
		}

		BCcScoringGroupProtocolBaseConditionEO scoringGroupProtocolBaseConditionEO = protocolBaseConditionEO.getScoringGroupProtocolBaseCondition();
		if (scoringGroupProtocolBaseConditionEO == null) {
			throw new IllegalArgumentException("Invalid base condition - no scoring group!");
		}

		BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = scoringGroupProtocolBaseConditionEO.getScoringGroupProtocolType();
		BCcScoringGroupEO scoringGroupEO = scoringGroupProtocolTypeEO.getScoringGroup();
		BCcPromoCodeEO promoCodeEO = resolveDefaultPromoCode(scoringGroupEO, aProtocolEO);
		return createProtocolSolicitationBaseData(
				aProtocolEO.getMarketMandant(),
				aReferenceDate,
				scoringGroupEO,
				protocolBaseConditionEO,
				aProtocolEO,
				promoCodeEO);

	}

	@Override
	public BCiProtocolSolicitationBaseData resolveProtocolSolicitationBaseDataForMultiMandantProtocol(
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Date referenceDate = aProtocolSolicitationEO.getReferenceDate();
		List<BCcScoringGroupEO> scoringGroupList = protocolDAO.getScoringGroupList(
				null,
				null,
				List.of(aMarketMandantEO.getMarketMandantId()),
				true,
				BCcDateRange.of(null, referenceDate),
				BCcDateRange.of(referenceDate, null),
				null,
				BCnScoringGroupState.getReleasedStateSet());

		if (scoringGroupList.size() != 1) {
			return null;
		}

		BCcScoringGroupEO scoringGroupEO = scoringGroupList.get(0);

		Triple<BCcProtocolEO, BCcProtocolBaseConditionEO, BCcScoringGroupEO> defaultProtocolEO = resolveDefaultProtocol(
				aProtocolSolicitationEO.getCustomer(),
				aMarketMandantEO,
				referenceDate);
		if (defaultProtocolEO != null) {
			return null;
		}

		BCcProtocolSolicitationBaseData protocolSolicitationBaseData = createProtocolSolicitationBaseData(
				aMarketMandantEO,
				referenceDate,
				scoringGroupEO,
				null,
				null,
				null);
		return protocolSolicitationBaseData;
	}

	@Override
	public BCiProtocolSolicitationBaseData resolveProtocolSolicitationBaseData(
			BCcProtocolSolicitationTransactionEO aProtocolSolicitationTransactionEO,
			BCcDataId aProtocolTypeId,
			BCcDataId aScoringGroupId,
			BCcDataId aPromoCodeId) {

		if (aProtocolTypeId != null) {
			throw new IllegalArgumentException("Protocol type is not supported!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringGroupEO scoringGroupEO = protocolDAO.getScoringGroup(aScoringGroupId, LockMode.NONE);
		if (scoringGroupEO == null) {
			throw new IllegalArgumentException("Scoring group does not exist");
		}

		BCcPromoCodeEO promoCodeEO = null;
		if (BCnScoringGroupPromoCodeSelectionType.MANUAL.equals(scoringGroupEO.getPromoCodeSelectionType())) {
			if (aPromoCodeId == null) {
				throw new IllegalArgumentException("Promocode can not be null");
			}
			promoCodeEO = protocolDAO.getPromoCode(aPromoCodeId, LockMode.NONE);
		}

		Date referenceDate = resolveReferenceDate();

		List<BCcDataId> protocolTypeIdCollection = scoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
				.map(e -> e.getProtocolType().getProtocolTypeId()).collect(Collectors.toList());

		BCcMarketMandantEO marketMandantEO = aProtocolSolicitationTransactionEO.getProtocolSolicitation().getMarketMandant();

		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				null,
				marketMandantEO.getMarketMandantId(),
				null,
				aProtocolSolicitationTransactionEO.getCustomer().getCustomerId(),
				null,
				false,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCcDateRange.of(null, referenceDate),
				BCcDateRange.of(referenceDate, null),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				promoCodeEO != null ? Set.of(promoCodeEO.getPromoCodeId()) : null,
				protocolTypeIdCollection,
				null,
				null,
				null,
				null,
				BCnProtocolState.getOpenStates());

		if (protocolList.size() > 1) {
			throw new IllegalArgumentException("Protocol overlapping!");
		}

		if (protocolList.isEmpty()) {
			return createProtocolSolicitationBaseData(
					marketMandantEO,
					referenceDate,
					scoringGroupEO,
					null,
					null, promoCodeEO);
		}

		BCcProtocolEO protocolEO = protocolList.get(0);
		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveProtocolBaseCondition(scoringGroupEO, protocolEO, referenceDate);
		if (protocolBaseConditionEO == null) {
			throw new IllegalArgumentException("No base condition found!");
		}

		return createProtocolSolicitationBaseData(
				marketMandantEO,
				referenceDate,
				scoringGroupEO,
				protocolBaseConditionEO,
				protocolEO,
				promoCodeEO);
	}

	private BCcProtocolBaseConditionEO resolveProtocolBaseCondition(
			BCcScoringGroupEO aScoringGroupEO,
			BCcProtocolEO aProtocolEO,
			Date aReferenceDate) {

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aScoringGroupEO.getScoringGroupProtocolTypeCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(protocolTypeEO, e.getProtocolType()))
				.flatMap(e -> e.getScoringGroupProtocolBaseConditionCollection().stream())
				.map(BCcScoringGroupProtocolBaseConditionEO::getProtocolBaseCondition)
				.filter(e -> BCsCommonUtils.resolveIsInDateRange(BCcDateRange.of(e.getValidSince(), e.getValidUntil()), aReferenceDate))
				.findFirst()
				.orElse(null);

		return protocolBaseConditionEO;
	}

	@Override
	public List<BCnProtocolSolicitationCarPoolType> resolveAvailableCarPoolTypeList(BCcDataId aMarketMandantId) {

		BCiExternalCarPoolProvider carPoolProvider = getExternalProviderManager().getCarPoolProvider();
		boolean isExternalSystemSupported = carPoolProvider.resolveIsExternalSystemSupported(aMarketMandantId);
		if (isExternalSystemSupported) {
			return List.of(BCnProtocolSolicitationCarPoolType.LAST_SOLICITATION, BCnProtocolSolicitationCarPoolType.EXTERNAL);
		}
		return List.of(BCnProtocolSolicitationCarPoolType.LAST_SOLICITATION);
	}

	@Override
	public BCnProtocolSolicitationCarPoolType resolveComparisonCarPoolType(
			BCcDataId aMarketMandantId,
			BCnProtocolSolicitationCarPoolType aCarPoolType) {

		List<BCnProtocolSolicitationCarPoolType> carPoolTypeList = resolveAvailableCarPoolTypeList(aMarketMandantId);
		if (!carPoolTypeList.contains(aCarPoolType)) {
			throw new IllegalArgumentException("Unsupported car pool type [" + aCarPoolType + "]");
		}

		if (BCnProtocolSolicitationCarPoolType.EXTERNAL.equals(aCarPoolType)) {
			return BCnProtocolSolicitationCarPoolType.LAST_SOLICITATION;
		}

		boolean isExternalCarPoolTypeSupported = carPoolTypeList.contains(BCnProtocolSolicitationCarPoolType.EXTERNAL);
		if (isExternalCarPoolTypeSupported) {
			return BCnProtocolSolicitationCarPoolType.EXTERNAL;
		}
		return BCnProtocolSolicitationCarPoolType.LAST_SOLICITATION;
	}

	@Override
	public BCiProtocolSolicitationCarPoolData resolveCarPoolData(
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			BCnProtocolSolicitationCarPoolType aCarPoolType) {

		List<BCnProtocolSolicitationCarPoolType> carPoolTypeList = resolveAvailableCarPoolTypeList(aProtocolSolicitationEO.getMarketMandantId());
		if (!carPoolTypeList.contains(aCarPoolType)) {
			throw new IllegalArgumentException("Unsupported car pool type [" + aCarPoolType + "]");
		}

		BCiProtocolSolicitationCarPoolData carPoolData;
		if (BCnProtocolSolicitationCarPoolType.LAST_SOLICITATION.equals(aCarPoolType)) {
			carPoolData = resolveLastSolicitationCarPoolData(aProtocolSolicitationEO);
		}
		else if (BCnProtocolSolicitationCarPoolType.EXTERNAL.equals(aCarPoolType)) {
			carPoolData = resolveExternalCarPoolData(aProtocolSolicitationEO);
		}
		else {
			throw new IllegalArgumentException("Unsupported car pool type [" + aCarPoolType + "]");
		}

		return carPoolData;
	}

	protected BCiProtocolSolicitationCarPoolData resolveExternalCarPoolData(BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCiExternalCarPoolProvider carPoolProvider = getExternalProviderManager().getCarPoolProvider();
		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCustomerEO customerEO = aProtocolSolicitationEO.getProtocolSolicitationTransaction().getCustomer();

		List<BCiExternalCarPoolData> carPoolDataList = carPoolProvider.resolveExternalCarPoolData(customerEO.getCustomerId());
		if (carPoolDataList == null) {
			BCcProtocolSolicitationCarPoolData carPoolData = new BCcProtocolSolicitationCarPoolData(
					Collections.emptySet(),
					Collections.emptySet(),
					null,
					Collections.emptyMap());
			return carPoolData;
		}

		Set<BCcCarBrandKey> carBrandKeySet = resolveDefaultCarBrandKeySet(aProtocolSolicitationEO);
		Set<BCcCarSegmentEO> carSegmentSet = resolveDefaultCarSegmentSet(aProtocolSolicitationEO);
		Map<Pair<BCcCarBrandKey, BCcCarSegmentEO>, Integer> carCountMap = new HashMap<>();

		AtomicInteger totalCarCount = new AtomicInteger();
		carPoolDataList.forEach(e -> {
			BCcCarBrandEO carBrandEO =
					e.getCarBrandId() != null ? carDAO.getCarBrand(e.getCarBrandId(), LockMode.NONE) : null;
			BCcCarSegmentEO carSegmentEO = carDAO.getCarSegment(e.getCarSegmentId(), LockMode.NONE);

			BCcCarBrandKey carBrandKey = new BCcCarBrandKey(carBrandEO, e.getCarBrandName(), e.isOtherCarBrands());

			carBrandKeySet.add(carBrandKey);
			carSegmentSet.add(carSegmentEO);

			carCountMap.put(Pair.of(carBrandKey, carSegmentEO), e.getCarCount());

			if (e.getCarCount() != null) {
				totalCarCount.addAndGet(e.getCarCount());
			}
		});

		BCcProtocolSolicitationCarPoolData carPoolData = new BCcProtocolSolicitationCarPoolData(
				carBrandKeySet,
				carSegmentSet,
				totalCarCount.get(),
				carCountMap);
		return carPoolData;
	}

	@Override
	public boolean isCarPoolConfirmationNeeded() {
		return true;
	}

	@Override
	public List<Pair<String, String>> resolveCarPoolConfirmationMessageList(
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			List<String> aConfirmedMessageList) {

		BCnProtocolSolicitationCarPoolType carPoolType = aProtocolSolicitationEO.getCarPoolType();
		List<Pair<String, String>> confirmationMessageList = new ArrayList<>();
		if (!resolveIsMessageConfirmed(aConfirmedMessageList, CAR_POOL_COMMIT_CONFIRMATION_MESSAGE_CODE)) {
			confirmationMessageList.add(Pair.of(
					CAR_POOL_COMMIT_CONFIRMATION_MESSAGE_CODE,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.SOLICITATION_FACADE_CARPOOLCONFIRMATION,
							BCsLocalizator.getText(carPoolType.getLocalizationKey()))));
		}

		return confirmationMessageList;
	}

	private boolean resolveIsMessageConfirmed(List<String> aConfirmedMessageList, String aMessageCode) {
		if (aConfirmedMessageList == null) {
			return false;
		}
		return aConfirmedMessageList.contains(aMessageCode);
	}

	@Override
	public boolean isOtherCarModelsSupported() {
		return true;
	}

	@Override
	public List<Pair<BCcCarModelEO, BCcProtocolBaseConditionCarModelEO>> resolveRelevantCarModelList(BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		if (aProtocolSolicitationEO.getProtocolBaseCondition() != null) {
			return resolveRelevantCarModelList(aProtocolSolicitationEO.getProtocolBaseCondition(), aProtocolSolicitationEO.getProtocol());
		}

		BCcScoringGroupEO scoringGroupEO = aProtocolSolicitationEO.getScoringGroup();
		if (scoringGroupEO == null) {
			return Collections.emptyList();
		}

		List<Pair<BCcCarModelEO, BCcProtocolBaseConditionCarModelEO>> carModelList = scoringGroupEO.getCarModelSet().getCarModelSetItemCollection().stream()
				.map(BCcCarModelSetItemEO::getCarModel)
				.map(e -> Pair.of(e, (BCcProtocolBaseConditionCarModelEO) null))
				.collect(Collectors.toList());
		return carModelList;
	}

	@Override
	public String resolveProtocolSolicitationCarModelMessage(BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		Date validUntil;
		if (aProtocolSolicitationEO.getProtocol() != null) {
			validUntil = aProtocolSolicitationEO.getProtocol().getValidUntil();
		}
		else if (aProtocolSolicitationEO.getProtocolBaseCondition() != null) {
			validUntil = resolvePreferredNewProtocolValidUntil(aProtocolSolicitationEO);
		}
		else {
			validUntil = null;
		}

		if (validUntil == null) {
			return null;
		}

		String message = BCsLocalizator.getText(
				BCrgPSAFSBundle.SOLICITATION_FACADE_PROTOCOLSOLICITATIONCARMODELMESSAGE,
				BCsCommonUtils.formatShortDate(
						validUntil,
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale()));
		return message;
	}

	@Override
	public Date resolvePreferredNewProtocolValidUntil(BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCnProtocolValidityType validityType = aProtocolSolicitationEO.getScoringGroup().getDefaultProtocolValidityType();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolSolicitationEO.getProtocolBaseCondition();

		LocalDate referenceDate = BCsCommonUtils.resolveLocalDate(aProtocolSolicitationEO.getReferenceDate());
		LocalDate validUntil;
		if (BCnProtocolValidityType.END_OF_MONTH.equals(validityType)) {
			validUntil = referenceDate.with(TemporalAdjusters.lastDayOfMonth());
		}
		else if (BCnProtocolValidityType.END_OF_QUARTER.equals(validityType)) {
			int quarter = referenceDate.get(IsoFields.QUARTER_OF_YEAR);
			validUntil = referenceDate.withMonth(quarter * 3).with(TemporalAdjusters.lastDayOfMonth());
		}
		else if (BCnProtocolValidityType.END_OF_YEAR.equals(validityType)) {
			validUntil = referenceDate.withMonth(12).with(TemporalAdjusters.lastDayOfMonth());
		}
		else if (BCnProtocolValidityType.END_OF_BASE_CONDITION.equals(validityType)) {
			validUntil = BCsCommonUtils.resolveLocalDate(protocolBaseConditionEO.getValidUntil());
		}
		else if (BCnProtocolValidityType.END_OF_30_DAYS.equals(validityType)) {
			validUntil = referenceDate.plusDays(30);
		}
		else if (BCnProtocolValidityType.END_OF_90_DAYS.equals(validityType)) {
			validUntil = referenceDate.plusDays(90);
		}
		else {
			throw new IllegalStateException();
		}

		Date normalizedValidUntil = BCsCommonUtils.normalizeValidUntil(validUntil);
		return normalizedValidUntil;
	}

	@Override
	public List<BCcDataId> resolveNewProtocolPromoCodeIdList(BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCcScoringGroupEO scoringGroupEO = aProtocolSolicitationEO.getScoringGroup();
		if (BCnScoringGroupPromoCodeSelectionType.MANUAL.equals(scoringGroupEO.getPromoCodeSelectionType())
				|| aProtocolSolicitationEO.getPromoCode() != null) {

			return List.of(aProtocolSolicitationEO.getPromoCode().getPromoCodeId());
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolSolicitationEO.getProtocolBaseCondition();
		List<BCcDataId> promoCodeIdList = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
				.filter(BCcProtocolBaseConditionPromoCodeEO::isDefault)
				.map(BCcProtocolBaseConditionPromoCodeEO::getPromoCode)
				.map(BCcPromoCodeEO::getPromoCodeId).collect(Collectors.toList());
		return promoCodeIdList;
	}

	@Override
	public String validateDefaultProtocolSolicitationSubmit(BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCcMarketEO marketEO = aProtocolSolicitationEO.getMarket();
		if (marketEO.isScoringToolProtocolSolicitationDocumentMandatory()
				&& aProtocolSolicitationEO.getProtocolSolicitationDocumentCollection().isEmpty()) {
			return BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey(
					"$$solicitation.facade.solicitationdocumentmandatory|||Please upload an attachment to prove your Car Pool information.##"));
		}
		return null;
	}

	@Override
	public String validateProtocolSolicitationSubmit(BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		BCcScoringGroupEO scoringGroupEO = aProtocolSolicitationEO.getScoringGroup();
		if (scoringGroupEO.isAutomaticScoringAllowed() && aProtocolSolicitationEO.getProtocolSolicitationDocumentCollection().isEmpty()
				&& StringUtils.isEmpty(aProtocolSolicitationEO.getComment())) {
			return BCsLocalizator.getText(BCrgPSAFSBundle.SOLICITATION_FACADE_SOLICITATIONCOMMENTNEEDED);
		}

		return null;
	}

	@Override
	public Consumer<BCcProtocolSolicitationCarModelEO> resolveDefaultCarModelDataUpdater(BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		return null;
	}

	private BCcProtocolSolicitationBaseData createProtocolSolicitationBaseData(
			BCcMarketMandantEO aMarketMandantEO, Date aReferenceDate,
			BCcScoringGroupEO aScoringGroupEO,
			BCcProtocolBaseConditionEO aProtocolBaseCondition,
			BCcProtocolEO aProtocol,
			BCcPromoCodeEO aPromoCode) {

		if (aScoringGroupEO == null) {
			return new BCcProtocolSolicitationBaseData(
					aMarketMandantEO,
					BCnProtocolSolicitationType.SCORING_GROUP_BASED,
					aReferenceDate,
					null,
					null,
					aProtocolBaseCondition,
					aProtocol,
					aPromoCode,
					false,
					false);
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolBaseCondition;
		if (aProtocolBaseCondition == null && !aScoringGroupEO.isAutomaticScoringAllowed()
				&& aScoringGroupEO.getScoringGroupProtocolTypeCollection().size() == 1) {
			BCcScoringGroupProtocolTypeEO scoringGroupProtocolTypeEO = aScoringGroupEO.getScoringGroupProtocolTypeCollection().stream().findFirst().orElseThrow(
					IllegalStateException::new);

			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
			protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
					scoringGroupProtocolTypeEO.getProtocolType().getProtocolTypeId(),
					aReferenceDate);
		}

		return new BCcProtocolSolicitationBaseData(
				aMarketMandantEO,
				BCnProtocolSolicitationType.SCORING_GROUP_BASED,
				aReferenceDate,
				null,
				aScoringGroupEO,
				protocolBaseConditionEO,
				aProtocol,
				aPromoCode,
				false,
				aScoringGroupEO.isAutomaticScoringAllowed() && aProtocol == null);
	}

}