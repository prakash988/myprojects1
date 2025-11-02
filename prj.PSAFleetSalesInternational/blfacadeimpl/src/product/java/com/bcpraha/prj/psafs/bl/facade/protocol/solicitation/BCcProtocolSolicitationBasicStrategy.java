package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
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
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationBasicStrategy}
 * </p>
 * <p>
 * Description: Protocol solicitation basic strategy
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
public class BCcProtocolSolicitationBasicStrategy extends BCcProtocolSolicitationCommonStrategy implements BCiProtocolSolicitationStrategy {

	@Override
	protected Date resolveReferenceDate() {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale());
		calendar.add(Calendar.DATE, 1);
		return BCsCommonUtils.normalizeValidSince(calendar.getTime());
	}

	@Override
	public boolean isMultiMandantProtocolCreationSupported(BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		return false;
	}

	@Override
	public boolean isProtocolTypeSelectionSupported() {
		return true;
	}

	@Override
	public boolean isScoringGroupSelectionSupported() {
		return false;
	}

	@Override
	public BCiProtocolSolicitationBaseData resolveDefaultProtocolSolicitationBaseData(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO) {

		Date referenceDate = resolveReferenceDate();
		Pair<BCcProtocolEO, BCcProtocolBaseConditionEO> pair = resolveDefaultProtocol(
				aCustomerEO,
				aMarketMandantEO,
				referenceDate);
		if (pair == null) {
			return createProtocolSolicitationBaseData(aMarketMandantEO, referenceDate, null, null, null, null);
		}
		BCcPromoCodeEO promoCodeEO = resolveDefaultPromoCode(pair.getKey(), pair.getValue());
		return createProtocolSolicitationBaseData(
				aMarketMandantEO,
				referenceDate,
				pair.getValue() != null ? pair.getValue().getProtocolType() : null,
				pair.getValue(), pair.getKey(), promoCodeEO);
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

		BCcPromoCodeEO promoCodeEO = resolveDefaultPromoCode(aProtocolEO, protocolBaseConditionEO);

		return createProtocolSolicitationBaseData(
				aProtocolEO.getMarketMandant(),
				aReferenceDate,
				protocolTypeEO,
				protocolBaseConditionEO,
				aProtocolEO,
				promoCodeEO);
	}

	@Override
	public BCiProtocolSolicitationBaseData resolveProtocolSolicitationBaseDataForMultiMandantProtocol(
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		return null;
	}

	@Override
	public BCiProtocolSolicitationBaseData resolveProtocolSolicitationBaseData(
			BCcProtocolSolicitationTransactionEO aProtocolSolicitationTransactionEO,
			BCcDataId aProtocolTypeId,
			BCcDataId aScoringGroupId,
			BCcDataId aPromoCodeId) {

		if (aScoringGroupId != null) {
			throw new IllegalArgumentException("Scoring group is not supported!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Date referenceDate = resolveReferenceDate();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
				aProtocolTypeId,
				referenceDate);

		if (protocolBaseConditionEO == null) {
			/* HPTASK simon.kohout 11.09.2023 13:07 can this really happen? */
			throw new IllegalArgumentException("No base condition found!");
		}

		if (aPromoCodeId == null) {
			throw new IllegalArgumentException("Promocode can not be null");
		}

		BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
		BCcPromoCodeEO promoCodeEO = protocolDAO.getPromoCode(aPromoCodeId, LockMode.NONE);

		List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
				null,
				aProtocolSolicitationTransactionEO.getProtocolSolicitation().getMarketMandantId(),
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
				Set.of(promoCodeEO.getPromoCodeId()),
				Set.of(protocolTypeEO.getProtocolTypeId()),
				null,
				null,
				null,
				null,
				BCnProtocolState.getOpenStates());

		if (protocolList.size() > 1) {
			throw new IllegalArgumentException("Protocol overlapping!");
		}

		BCcProtocolEO protocolEO = protocolList.size() == 1 ? protocolList.get(0) : null;
		return createProtocolSolicitationBaseData(
				protocolTypeEO.getMarketMandant(),
				referenceDate,
				protocolBaseConditionEO.getProtocolType(),
				protocolBaseConditionEO, protocolEO, promoCodeEO);
	}

	private Pair<BCcProtocolEO, BCcProtocolBaseConditionEO> resolveDefaultProtocol(
			BCcCustomerEO aCustomerEO,
			BCcMarketMandantEO aMarketMandantEO,
			Date aReferenceDate) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcProtocolEO> protocolList = resolveProtocolList(
				aMarketMandantEO.getMarketMandantId(),
				aCustomerEO.getCustomerId(),
				aReferenceDate);

		Pair<BCcProtocolEO, BCcProtocolBaseConditionEO> defaultProtocolData = protocolList.stream().map(e -> {
					BCcProtocolTypeEO protocolTypeEO = e.getProtocolBaseCondition().getProtocolType();

					BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolDAO.findProtocolBaseCondition(
							protocolTypeEO.getProtocolTypeId(),
							aReferenceDate);

					return Pair.of(e, protocolBaseConditionEO);
				}).filter(e -> e.getRight() != null)
				.min(Comparator.comparing(e -> {

					BCcProtocolBaseConditionEO protocolBaseConditionEO = e.getRight();
					BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();
					if (BCnProtocolCarModelSetType.STANDARD.equals(protocolTypeEO.getCarModelSetType())) {
						return 1;
					}
					else {
						return 2;
					}

				})).orElse(null);
		return defaultProtocolData;
	}

	private BCcPromoCodeEO resolveDefaultPromoCode(BCcProtocolEO aProtocolEO, BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {
		if (aProtocolEO != null) {
			return aProtocolEO.getProtocolPromoCodeCollection().stream().map(BCcProtocolPromoCodeEO::getPromoCode).findFirst().orElse(null);
		}
		if (aProtocolBaseConditionEO != null) {
			return aProtocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream()
					.filter(BCcProtocolBaseConditionPromoCodeEO::isDefault)
					.map(BCcProtocolBaseConditionPromoCodeEO::getPromoCode).findFirst().orElse(null);
		}
		return null;
	}

	@Override
	public List<BCnProtocolSolicitationCarPoolType> resolveAvailableCarPoolTypeList(BCcDataId aMarketMandantId) {
		return List.of(BCnProtocolSolicitationCarPoolType.LAST_SOLICITATION);
	}

	@Override
	public BCnProtocolSolicitationCarPoolType resolveComparisonCarPoolType(
			BCcDataId aMarketMandantId,
			BCnProtocolSolicitationCarPoolType aCarPoolType) {
		return BCnProtocolSolicitationCarPoolType.LAST_SOLICITATION;
	}

	@Override
	public BCiProtocolSolicitationCarPoolData resolveCarPoolData(
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			BCnProtocolSolicitationCarPoolType aCarPoolType) {
		if (!BCnProtocolSolicitationCarPoolType.LAST_SOLICITATION.equals(aCarPoolType)) {
			throw new IllegalArgumentException("Unsupported car pool type");
		}

		BCiProtocolSolicitationCarPoolData carPoolData = resolveLastSolicitationCarPoolData(aProtocolSolicitationEO);
		return carPoolData;
	}

	@Override
	public boolean isCarPoolConfirmationNeeded() {
		return false;
	}

	@Override
	public List<Pair<String, String>> resolveCarPoolConfirmationMessageList(
			BCcProtocolSolicitationEO aProtocolSolicitationEO,
			List<String> aConfirmedMessageList) {
		return Collections.emptyList();
	}

	@Override
	public boolean isOtherCarModelsSupported() {
		return false;
	}

	@Override
	public List<Pair<BCcCarModelEO, BCcProtocolBaseConditionCarModelEO>> resolveRelevantCarModelList(BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		return resolveRelevantCarModelList(aProtocolSolicitationEO.getProtocolBaseCondition(), aProtocolSolicitationEO.getProtocol());
	}

	@Override
	public String resolveProtocolSolicitationCarModelMessage(BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		return null;
	}

	@Override
	public Date resolvePreferredNewProtocolValidUntil(BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		return aProtocolSolicitationEO.getProtocolBaseCondition().getValidUntil();
	}

	@Override
	public List<BCcDataId> resolveNewProtocolPromoCodeIdList(BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		return List.of(aProtocolSolicitationEO.getPromoCode().getPromoCodeId());
	}

	@Override
	public String validateDefaultProtocolSolicitationSubmit(BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		return null;
	}

	@Override
	public String validateProtocolSolicitationSubmit(BCcProtocolSolicitationEO aProtocolSolicitationEO) {
		return null;
	}

	@Override
	public Consumer<BCcProtocolSolicitationCarModelEO> resolveDefaultCarModelDataUpdater(BCcProtocolSolicitationEO aProtocolSolicitationEO) {

		if (!aProtocolSolicitationEO.getMarket().isDefaultDiscountGeneratedInProtocolSolicitation()) {
			return null;
		}

		return aProtocolSolicitationCarModelEO -> {

			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO
					= aProtocolSolicitationCarModelEO.getProtocolBaseConditionCarModel();

			if (aProtocolSolicitationCarModelEO.getRequestedDiscount() != null
					|| aProtocolSolicitationCarModelEO.getProtocolCarModel() != null
					|| protocolBaseConditionCarModelEO == null) {
				return;
			}

			aProtocolSolicitationCarModelEO.setRequestedDiscount(protocolBaseConditionCarModelEO.getDefaultDiscount());

			BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionCarModelEO.getProtocolBaseCondition().getProtocolType();

			if (protocolBaseConditionCarModelEO.getDefaultDiscount() != null
					&& aProtocolSolicitationCarModelEO.getRequestedCarCount() == null
					&& protocolTypeEO.isCarCountRequired()) {

				aProtocolSolicitationCarModelEO.setRequestedCarCount(1);
			}
		};
	}

	private BCcProtocolSolicitationBaseData createProtocolSolicitationBaseData(
			BCcMarketMandantEO aMarketMandantEO, Date aReferenceDate,
			BCcProtocolTypeEO aProtocolType,
			BCcProtocolBaseConditionEO aProtocolBaseCondition,
			BCcProtocolEO aProtocol,
			BCcPromoCodeEO aPromoCode) {

		return new BCcProtocolSolicitationBaseData(
				aMarketMandantEO,
				BCnProtocolSolicitationType.PROTOCOL_TYPE_BASED,
				aReferenceDate,
				aProtocolType,
				null,
				aProtocolBaseCondition,
				aProtocol,
				aPromoCode,
				true,
				false);
	}
}
