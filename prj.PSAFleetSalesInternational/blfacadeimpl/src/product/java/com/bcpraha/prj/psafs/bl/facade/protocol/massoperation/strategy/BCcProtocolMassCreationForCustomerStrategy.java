package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

import org.apache.commons.collections4.CollectionUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCreationStrategy;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDescriptorMessageCodeType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCcProtocolMassOperationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassOperationExecutionMode;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcCustomerProtocolMassCreationPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;

/**
 * <p>
 * Title: {@link BCcProtocolMassCreationForCustomerStrategy}
 * </p>
 * <p>
 * Description: Protocol mass creation strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.06.2024 17:05
 */
@Component
public class BCcProtocolMassCreationForCustomerStrategy extends BCcAbstractProtocolMassCreationStrategy
		implements BCiProtocolMassCreationStrategy {

	@Override
	protected String resolveProtocolMassOperationNameDataContextPart(
			BCcDataModificationContext aModificationContext,
			BCcMarketEO aMarketEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {
		return aMarketEO.getMarketCode();
	}

	/**
	 * @param aSessionUser session user
	 * @param aCustomerProtocolMassCreationEO customer protocol mass creation EO
	 * @return data
	 */
	public BCiProtocolMassCreationForCustomerDataOTO resolveProtocolMassCreationForCustomerData(
			BCiSessionUser aSessionUser,
			BCcCustomerProtocolMassCreationEO aCustomerProtocolMassCreationEO) {

		BCcProtocolMassOperationTOHelper protocolMassOperationTOHelper = getProtocolMassOperationTOHelper();
		BCiProtocolMassCreationForCustomerDataOTO protocolMassCreationForCustomerDataOTO = protocolMassOperationTOHelper.fillProtocolMassCreationForCustomerDataOTO(
				new BCcgdProtocolMassCreationForCustomerDataOTO(),
				aCustomerProtocolMassCreationEO);
		return protocolMassCreationForCustomerDataOTO;
	}

	@Override
	protected BCnProtocolMassOperationType getProtocolMassOperationType() {
		return BCnProtocolMassOperationType.PROTOCOL_CREATION_FOR_CUSTOMER;
	}

	@Override
	public List<BCnProtocolMassOperationExecutionMode> resolveAvailableExecutionModeList(BCcProtocolMassOperationEO aProtocolMassOperationEO) {
		return List.of(BCnProtocolMassOperationExecutionMode.IMMEDIATE);
	}

	@Override
	public BCiProtocolMassOperationExecutionResultOTO resolveProtocolMassOperationExecutionResult(
			BCcProtocolMassOperationEO aProtocolMassOperationEO, BCnProtocolMassOperationExecutionMode aExecutionMode,
			List<String> aConfirmedMessageCodeList) {

		BCiProtocolMassOperationExecutionResultOTO protocolMassOperationExecutionResultOTO = resolveProtocolMassOperationExecutionResult(
				null,
				(String) null,
				null);

		return protocolMassOperationExecutionResultOTO;
	}

	@Override
	public BCiProtocolMassCreationContext resolveProtocolMassCreationContext(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcCustomerProtocolMassCreationEO customerProtocolMassCreation = protocolDAO.getCustomerProtocolMassCreation(
				aProtocolCreationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId(),
				LockMode.NONE);
		BCcCustomerEO customerEO = customerProtocolMassCreation.getCustomer();
		BCcProtocolTypeEO protocolTypeEO = aProtocolCreationDescriptorEO.getProtocolType();

		return new BCcProtocolMassCreationContext(
				customerProtocolMassCreation.getProtocolMassOperationId(),
				protocolTypeEO.getMarketMandantId(),
				customerEO.getCustomerId(),
				customerEO.getCustomerNationalIdent(),
				protocolTypeEO.getProtocolTypeId());
	}

	protected void validateProtocolCreationDescriptorList(
			BCiProtocolMassCreationContext aProtocolMassCreationContext,
			List<BCcProtocolCreationDescriptorEO> aProtocolCreationDescriptorList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<BCcProtocolCreationDescriptorEO> protocolCreationDescriptorList = protocolDAO.getProtocolCreationDescriptorList(
				aProtocolMassCreationContext.getProtocolMassOperationId(),
				aProtocolMassCreationContext.getMarketMandantId(),
				null,
				null,
				null);

		if (!CollectionUtils.isEqualCollection(protocolCreationDescriptorList, aProtocolCreationDescriptorList)) {
			throw new IllegalArgumentException("All protocol descriptors of one customer and mandant must be validated as a whole!");
		}
	}

	@Override
	protected BCcProtocolTypeEO recalculateProtocolType(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCcCustomerProtocolMassCreationMarketMandantEO customerProtocolMassCreationMarketMandantEO = resolveCustomerProtocolMassCreationMarketMandantEO(
				aProtocolCreationDescriptorEO);

		return customerProtocolMassCreationMarketMandantEO.getProtocolType();
	}

	@Override
	protected Date resolveMinimalValidSince(BCiProtocolMassCreationContext aProtocolMassCreationContext) {
		return null;
	}

	@Override
	protected BCcCustomerEO recalculateCustomer(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = resolveCustomerProtocolMassCreation(aProtocolCreationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId());
		return customerProtocolMassCreationEO.getCustomer();
	}

	@Override
	protected Date recalculateValidSince(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = resolveCustomerProtocolMassCreation(
				aProtocolCreationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId());

		return customerProtocolMassCreationEO.getValidSince();
	}

	@Override
	protected Date recalculateValidUntil(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = resolveCustomerProtocolMassCreation(
				aProtocolCreationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId());

		return customerProtocolMassCreationEO.getValidUntil();
	}

	@Override
	protected BCnProtocolState recalculateProtocolState(
			BCiSessionUser aSessionUser,
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		boolean resolveProtocolBaseConditionDiscountInconsistencyExist = resolveProtocolBaseConditionDiscountInconsistencyExist(
				aSessionUser,
				aProtocolCreationDescriptorEO);
		return resolveProtocolBaseConditionDiscountInconsistencyExist ? BCnProtocolState.IN_PROCESS : BCnProtocolState.RELEASED;
	}

	private boolean resolveProtocolBaseConditionDiscountInconsistencyExist(
			BCiSessionUser aSessionUser,
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		BCiProtocolMassCreationContext protocolMassCreationContext = resolveProtocolMassCreationContext(aProtocolCreationDescriptorEO);

		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveProtocolBaseCondition(protocolMassCreationContext);
		List<BCcPromoCodeEO> promoCodeList = resolveEffectivePromoCodeList(aProtocolCreationDescriptorEO);

		if (protocolBaseConditionEO == null || promoCodeList.isEmpty()) {
			return false;
		}

		Set<BCcDataId> carModelIdSet = protocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().stream()
				.filter(e -> e.getProtocol() != null)
				.filter(e -> e.getDefaultDiscount() != null)
				.map(e -> e.getCarModel().getCarModelId())
				.collect(Collectors.toSet());
		if (carModelIdSet.isEmpty()) {
			return false;
		}

		Set<BCcDataId> promoCodeIdSet = promoCodeList.stream().map(BCcPromoCodeEO::getPromoCodeId).collect(Collectors.toSet());

		BCiProtocolCoreService protocolCoreService = getProtocolCoreService();
		BCnProtocolAuthorizationLevel protocolAuthorizationLevel = protocolCoreService.resolveProtocolAuthorizationLevel(aSessionUser.getCurrentUserRole());

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		Long protocolAuthorizationInconsistencyCount = protocolDAO.getProtocolAuthorizationInconsistencyCount(
				protocolAuthorizationLevel,
				carModelIdSet,
				promoCodeIdSet,
				protocolBaseConditionEO.getProtocolBaseConditionId());

		return protocolAuthorizationInconsistencyCount != null && protocolAuthorizationInconsistencyCount.compareTo(0L) > 0;

	}

	@Override
	protected BCcKamDistrictEO recalculateKamDistrict(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		BCcCustomerEO customerEO = aProtocolCreationDescriptorEO.getCustomer();
		return customerEO != null ? customerEO.getFinalKamDistrict() : null;
	}

	@Override
	protected BCcSalesAreaEO recalculateSalesArea(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCcCustomerEO customerEO = aProtocolCreationDescriptorEO.getCustomer();
		BCcProtocolTypeEO protocolTypeEO = aProtocolCreationDescriptorEO.getProtocolType();
		if (customerEO == null || protocolTypeEO == null) {
			return null;
		}

		BCnCustomerCareType customerCareType = BCnCustomerCareType.resolveCustomerCareType(protocolTypeEO.getProtocolLevel());
		BCcSalesAreaEO salesAreaEO = null;
		if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
			BCcCustomerSalesAreaEO customerSalesAreaEO = customerEO.getCustomerSalesAreaCollection().stream()
					.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant().getMandant(), protocolTypeEO.getMandant()))
					.findFirst()
					.orElse(null);

			salesAreaEO = customerSalesAreaEO == null ? null : customerSalesAreaEO.getFinalSalesArea();
		}

		return salesAreaEO;
	}

	@Override
	protected boolean updateProtocolCreationDescriptorPromoCodeCollection(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcCustomerProtocolMassCreationMarketMandantEO customerProtocolMassCreationMarketMandantEO = resolveCustomerProtocolMassCreationMarketMandantEO(
				aProtocolCreationDescriptorEO);

		Map<String, BCcProtocolCreationDescriptorPromoCodeEO> protocolCreationDescriptorPromoCodeMap =
				aProtocolCreationDescriptorEO.getProtocolCreationDescriptorPromoCodeCollection().stream()
						.collect(Collectors.toMap(BCcProtocolCreationDescriptorPromoCodeEO::getPromoCodeValue, e -> e));

		boolean dataChanged = false;
		for (BCcCustomerProtocolMassCreationPromoCodeEO customerProtocolMassCreationPromoCodeEO : customerProtocolMassCreationMarketMandantEO.getCustomerProtocolMassCreationPromoCodeCollection()) {

			BCcPromoCodeEO promoCodeEO = customerProtocolMassCreationPromoCodeEO.getPromoCode();
			BCcProtocolCreationDescriptorPromoCodeEO protocolCreationDescriptorPromoCodeEO = protocolCreationDescriptorPromoCodeMap.remove(
					promoCodeEO.getPromoCode());

			if (protocolCreationDescriptorPromoCodeEO != null) {
				dataChanged = updateValue(
						promoCodeEO,
						protocolCreationDescriptorPromoCodeEO.getPromoCode(),
						protocolCreationDescriptorPromoCodeEO::setPromoCode,
						dataChanged);
			}
			else {
				BCcProtocolCreationDescriptorPromoCodeEO newProtocolCreationDescriptorPromoCodeEO = new BCcProtocolCreationDescriptorPromoCodeEO();
				newProtocolCreationDescriptorPromoCodeEO.setProtocolCreationDescriptor(aProtocolCreationDescriptorEO);
				newProtocolCreationDescriptorPromoCodeEO.setPromoCode(promoCodeEO);
				newProtocolCreationDescriptorPromoCodeEO.setPromoCodeValue(promoCodeEO.getPromoCode());
				protocolDAO.insertProtocolCreationDescriptorPromoCode(newProtocolCreationDescriptorPromoCodeEO);
				dataChanged = true;
			}
		}

		if (!protocolCreationDescriptorPromoCodeMap.isEmpty()) {
			protocolCreationDescriptorPromoCodeMap.values().forEach(protocolDAO::deleteProtocolCreationDescriptorPromoCode);
			dataChanged = true;
		}

		return dataChanged;
	}

	@Override
	protected boolean updateProtocolCreationDescriptorDealerCollection(
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		boolean dataChanged = false;
		Collection<BCcProtocolCreationDescriptorDealerEO> protocolCreationDescriptorDealerCollection = aProtocolCreationDescriptorEO.getProtocolCreationDescriptorDealerCollection();
		if (!protocolCreationDescriptorDealerCollection.isEmpty()) {
			List<BCcProtocolCreationDescriptorDealerEO> protocolCreationDescriptorDealerList = new ArrayList<>(
					protocolCreationDescriptorDealerCollection);
			protocolCreationDescriptorDealerList.forEach(protocolDAO::deleteProtocolCreationDescriptorDealer);

			dataChanged = true;
		}

		return dataChanged;
	}

	@Override
	protected BCnProtocolDealerAccessType recalculateProtocolDealerAccessType(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCiProtocolTOResolver protocolTOResolver = getProtocolTOResolver();
		BCcProtocolTypeEO protocolTypeEO = aProtocolCreationDescriptorEO.getProtocolType();

		return protocolTypeEO != null ? protocolTOResolver.resolveDefaultProtocolDealerAccessType(protocolTypeEO) : null;
	}

	@Override
	protected boolean updateProtocolCreationDescriptorLeaserCollection(
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		boolean dataChanged = false;
		Collection<BCcProtocolCreationDescriptorLeaserEO> protocolCreationDescriptorLeaserCollection = aProtocolCreationDescriptorEO.getProtocolCreationDescriptorLeaserCollection();
		if (!protocolCreationDescriptorLeaserCollection.isEmpty()) {
			List<BCcProtocolCreationDescriptorLeaserEO> protocolCreationDescriptorLeaserList = new ArrayList<>(
					protocolCreationDescriptorLeaserCollection);
			protocolCreationDescriptorLeaserList
					.forEach(protocolDAO::deleteProtocolCreationDescriptorLeaser);
			dataChanged = true;
		}

		return dataChanged;
	}

	@Override
	protected boolean resolveIsProtocolOverlappingSupported() {
		return false;
	}

	private BCcCustomerProtocolMassCreationEO resolveCustomerProtocolMassCreation(BCcDataId aCustomerProtocolMassCreationId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		return protocolDAO.getCustomerProtocolMassCreation(aCustomerProtocolMassCreationId, LockMode.NONE);
	}

	private BCcCustomerProtocolMassCreationMarketMandantEO resolveCustomerProtocolMassCreationMarketMandantEO(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCcProtocolTypeEO protocolTypeEO = aProtocolCreationDescriptorEO.getProtocolType();
		BCcCustomerProtocolMassCreationEO customerProtocolMassCreationEO = resolveCustomerProtocolMassCreation(aProtocolCreationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId());

		return customerProtocolMassCreationEO.getCustomerProtocolMassCreationMarketMandantCollection().stream()
				.filter(e -> Objects.equals(protocolTypeEO.getMarketMandantId(), e.getMarketMandantId()))
				.findAny()
				.orElse(null);
	}

	@Override
	protected BCcProtocolBaseConditionEO resolveProtocolBaseCondition(BCiProtocolMassCreationContext aProtocolMassCreationContext) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcCustomerProtocolMassCreationEO customerProtocolMassCreation = protocolDAO.getCustomerProtocolMassCreation(
				aProtocolMassCreationContext.getProtocolMassOperationId(),
				LockMode.NONE);

		return protocolDAO.findProtocolBaseCondition(
				aProtocolMassCreationContext.getProtocolTypeId(),
				customerProtocolMassCreation.getValidSince());
	}

	protected void appendProtocolCreationDescriptorValidationMessages(
			BCiSessionUser aSessionUser,
			BCiProtocolMassCreationContext aProtocolMassCreationContext, BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO,
			Set<BCcCustomerEO> aCustomerSet,
			Map<BCnProtocolOperationDescriptorMessageCodeType, String> aMessageMap) {

		super.appendProtocolCreationDescriptorValidationMessages(
				aSessionUser,
				aProtocolMassCreationContext, aProtocolCreationDescriptorEO,
				aCustomerSet,
				aMessageMap);

		if (BCnProtocolState.IN_PROCESS.equals(aProtocolCreationDescriptorEO.getProtocolState())) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.PROTOCOL_CANNOT_BE_APPROVED, null);
		}

		BCcProtocolTypeEO protocolTypeEO = aProtocolCreationDescriptorEO.getProtocolType();
		if (protocolTypeEO != null
				&& !BCnProtocolCreationStrategy.GENERATE_ALL_CAR_MODELS.equals(protocolTypeEO.getProtocolCreationStrategy())) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.INVALID_PROTOCOL_TYPE_PROTOCOL_CREATION_STRATEGY, null);
		}

		BCcProtocolBaseConditionEO protocolBaseConditionEO = resolveProtocolBaseCondition(aProtocolMassCreationContext);
		if (protocolBaseConditionEO != null) {
			AtomicBoolean protocolBaseConditionCarModelWithoutDiscountExist = new AtomicBoolean();
			AtomicBoolean protocolBaseConditionCarModelWithDiscountExist = new AtomicBoolean();
			protocolBaseConditionEO.getProtocolBaseConditionCarModelCollection().stream()
					.filter(e -> e.getProtocol() == null)
					.forEach(e -> {
						if (e.getDefaultDiscount() != null) {
							protocolBaseConditionCarModelWithDiscountExist.set(true);
						}
						else {
							protocolBaseConditionCarModelWithoutDiscountExist.set(true);
						}
					});

			if (!protocolBaseConditionCarModelWithDiscountExist.get()) {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.NO_PROTOCOL_BASE_CONDITION_CAR_MODEL_WITH_DISCOUNT, null);
			}
			else if (protocolBaseConditionCarModelWithoutDiscountExist.get()) {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.PROTOCOL_BASE_CONDITION_CAR_MODEL_WITHOUT_DISCOUNT, null);
			}
		}

	}

	@Override
	public String getForceExecutionMessageCode() {
		return null;
	}

	private static class BCcProtocolMassCreationContext extends BCcAbstractProtocolMassCreationContext
			implements BCiProtocolMassCreationContext {

		protected BCcProtocolMassCreationContext(
				BCcDataId aProtocolMassOperationId,
				BCcDataId aMarketMandantId,
				BCcDataId aCustomerId,
				String aCustomerNationalIdent,
				BCcDataId aProtocolTypeId) {
			super(aProtocolMassOperationId, aMarketMandantId, aCustomerId, aCustomerNationalIdent, aProtocolTypeId);
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}

			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			BCcProtocolMassCreationContext that = (BCcProtocolMassCreationContext) aO;
			return Objects.equals(getProtocolMassOperationId(), that.getProtocolMassOperationId())
					&& Objects.equals(getCustomerId(), that.getCustomerId())
					&& Objects.equals(getProtocolTypeId(), that.getProtocolTypeId());
		}

		@Override
		public int hashCode() {
			return Objects.hash(getProtocolMassOperationId(), getCustomerId(), getProtocolTypeId());
		}

	}
}
