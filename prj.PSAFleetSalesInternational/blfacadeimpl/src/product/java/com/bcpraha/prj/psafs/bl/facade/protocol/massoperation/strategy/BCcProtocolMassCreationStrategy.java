package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDescriptorMessageCodeType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassOperationExecutionMode;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionPromoCodeEO;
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
 * Title: {@link BCcProtocolMassCreationStrategy}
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
public class BCcProtocolMassCreationStrategy extends BCcAbstractProtocolMassCreationStrategy implements BCiProtocolMassCreationStrategy {

	private static final String EXECUTION_PROTOCOL_CREATION_MESSAGE_CODE = "EPCMC";

	@Override
	protected BCnProtocolMassOperationType getProtocolMassOperationType() {
		return BCnProtocolMassOperationType.PROTOCOL_CREATION;
	}

	@Override
	public List<BCnProtocolMassOperationExecutionMode> resolveAvailableExecutionModeList(BCcProtocolMassOperationEO aProtocolMassOperationEO) {
		return List.of(BCnProtocolMassOperationExecutionMode.IMMEDIATE);
	}

	@Override
	public BCiProtocolMassOperationExecutionResultOTO resolveProtocolMassOperationExecutionResult(
			BCcProtocolMassOperationEO aProtocolMassOperationEO, BCnProtocolMassOperationExecutionMode aExecutionMode,
			List<String> aConfirmedMessageCodeList) {

		String message = null;
		String messageCode = null;
		if (!BCsCommonUtils.resolveIsMessageConfirmed(aConfirmedMessageCodeList, EXECUTION_PROTOCOL_CREATION_MESSAGE_CODE)) {
			boolean protocolBaseConditionCarModelWithoutDiscountExist = aProtocolMassOperationEO.getProtocolBaseCondition().getProtocolBaseConditionCarModelCollection()
					.stream().anyMatch(protocolBaseConditionCarModel -> protocolBaseConditionCarModel.getDefaultDiscount() == null);
			if (protocolBaseConditionCarModelWithoutDiscountExist) {
				message = BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLMASSOPERATION_MSG_MODELSWITHOUTDISCOUNT);
				messageCode = EXECUTION_PROTOCOL_CREATION_MESSAGE_CODE;
			}
		}

		BCiProtocolMassOperationExecutionResultOTO protocolMassOperationExecutionResultOTO = resolveProtocolMassOperationExecutionResult(
				message,
				messageCode,
				null);

		return protocolMassOperationExecutionResultOTO;
	}

	@Override
	public String getForceExecutionMessageCode() {
		return EXECUTION_PROTOCOL_CREATION_MESSAGE_CODE;
	}

	@Override
	public BCiProtocolMassCreationContext resolveProtocolMassCreationContext(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCcProtocolMassOperationEO protocolMassOperationEO = aProtocolCreationDescriptorEO.getProtocolMassOperation();
		BCcCustomerEO customerEO = aProtocolCreationDescriptorEO.getCustomer();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolMassOperationEO.getProtocolBaseCondition();
		if (customerEO != null) {
			return new BCcProtocolMassCreationContext(
					protocolMassOperationEO.getProtocolMassOperationId(),
					protocolBaseConditionEO.getMarketMandantId(),
					customerEO.getCustomerId(),
					customerEO.getCustomerNationalIdent(),
					protocolBaseConditionEO.getProtocolType().getProtocolTypeId());

		}

		return new BCcProtocolMassCreationContext(
				protocolMassOperationEO.getProtocolMassOperationId(),
				protocolBaseConditionEO.getMarketMandantId(),
				null,
				aProtocolCreationDescriptorEO.getCustomerNationalIdent(),
				protocolBaseConditionEO.getProtocolType().getProtocolTypeId());
	}

	@Override
	protected void validateProtocolCreationDescriptorList(
			BCiProtocolMassCreationContext aProtocolMassCreationContext,
			List<BCcProtocolCreationDescriptorEO> aProtocolCreationDescriptorList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();


		/* HPTASK simon.kohout 24.09.2024 14:01  */
		if (StringUtils.isNotEmpty(aProtocolMassCreationContext.getCustomerNationalIdent())) {

			List<BCcProtocolCreationDescriptorEO> protocolCreationDescriptorList = protocolDAO.getProtocolCreationDescriptorList(
					aProtocolMassCreationContext.getProtocolMassOperationId(),
					null,
					aProtocolMassCreationContext.getCustomerNationalIdent(),
					null,
					null);

			if (!CollectionUtils.isEqualCollection(protocolCreationDescriptorList, aProtocolCreationDescriptorList)) {
				throw new IllegalArgumentException("All protocol descriptors of one customer and mandant must be validated as a whole!");
			}
		}
	}

	@Override
	protected BCcProtocolBaseConditionEO resolveProtocolBaseCondition(BCiProtocolMassCreationContext aProtocolMassCreationContext) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolMassOperationEO protocolMassOperationEO = protocolDAO.getProtocolMassOperation(
				aProtocolMassCreationContext.getProtocolMassOperationId(),
				LockMode.NONE);
		return protocolMassOperationEO.getProtocolBaseCondition();
	}

	@Override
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

		List<String> missingFieldNameList = resolveProtocolOperationMissingFieldNameList(aProtocolCreationDescriptorEO);
		if (!missingFieldNameList.isEmpty()) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.MISSING_FIELDS, String.join("<br>", missingFieldNameList));
		}
	}

	@Override
	protected BCcProtocolTypeEO recalculateProtocolType(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolCreationDescriptorEO.getProtocolMassOperation().getProtocolBaseCondition();
		return protocolBaseConditionEO.getProtocolType();
	}

	@Override
	protected Date resolveMinimalValidSince(BCiProtocolMassCreationContext aProtocolMassCreationContext) {
		return normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
	}

	@Override
	protected BCcCustomerEO recalculateCustomer(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = aProtocolCreationDescriptorEO.getCustomer();
		BCcMarketEO marketEO = aProtocolCreationDescriptorEO.getProtocolMassOperation().getMarket();
		if (customerEO == null && StringUtils.isNotEmpty(aProtocolCreationDescriptorEO.getCustomerNationalIdent())) {
			customerEO = customerDAO.findCustomerByNationalIdent(
					marketEO.getMarketId(),
					aProtocolCreationDescriptorEO.getCustomerNationalIdent());
		}
		return customerEO;
	}

	@Override
	protected Date recalculateValidSince(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		return aProtocolCreationDescriptorEO.getValidSince();
	}

	@Override
	protected Date recalculateValidUntil(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		return aProtocolCreationDescriptorEO.getValidUntil();
	}

	@Override
	protected BCnProtocolState recalculateProtocolState(
			BCiSessionUser aSessionUser,
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		return aProtocolCreationDescriptorEO.getProtocolState();
	}

	@Override
	protected BCcKamDistrictEO recalculateKamDistrict(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = aProtocolCreationDescriptorEO.getCustomer();
		BCcProtocolTypeEO protocolTypeEO = aProtocolCreationDescriptorEO.getProtocolType();

		if (aProtocolCreationDescriptorEO.getProtocolType() == null) {
			return null;
		}

		BCnCustomerCareType customerCareType = BCnCustomerCareType.resolveCustomerCareType(protocolTypeEO.getProtocolLevel());
		String ownerAreaName = aProtocolCreationDescriptorEO.getOwnerAreaName();

		BCcKamDistrictEO kamDistrictEO = null;
		if (StringUtils.isNotEmpty(ownerAreaName)) {
			if (aProtocolCreationDescriptorEO.getKamDistrict() != null) {
				kamDistrictEO = aProtocolCreationDescriptorEO.getKamDistrict();
			}
			else if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
				kamDistrictEO = systemDAO.findKamDistrictByName(protocolTypeEO.getMarketId(), ownerAreaName);
			}
		}
		else if (customerEO != null) {
			if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
				kamDistrictEO = customerEO.getFinalKamDistrict();
			}
		}

		return kamDistrictEO;
	}

	@Override
	protected BCcSalesAreaEO recalculateSalesArea(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = aProtocolCreationDescriptorEO.getCustomer();
		BCcProtocolTypeEO protocolTypeEO = aProtocolCreationDescriptorEO.getProtocolType();

		if (protocolTypeEO == null) {
			return null;
		}

		BCnCustomerCareType customerCareType = BCnCustomerCareType.resolveCustomerCareType(protocolTypeEO.getProtocolLevel());
		String ownerAreaName = aProtocolCreationDescriptorEO.getOwnerAreaName();

		BCcSalesAreaEO salesAreaEO = null;
		if (StringUtils.isNotEmpty(ownerAreaName)) {
			if (aProtocolCreationDescriptorEO.getSalesArea() != null) {
				salesAreaEO = aProtocolCreationDescriptorEO.getSalesArea();
			}
			else if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
				List<BCcSalesAreaEO> salesAreaList = systemDAO.getSalesAreaList(
						null,
						List.of(protocolTypeEO.getMarketMandantId()),
						null,
						null,
						BCnSalesAreaType.ZONE_MANAGER,
						ownerAreaName,
						null,
						null,
						null);
				salesAreaEO = salesAreaList.stream().findFirst().orElse(null);
			}
		}
		else if (customerEO != null) {
			if (BCnCustomerCareType.DEALER.equals(customerCareType)) {
				BCcCustomerSalesAreaEO customerSalesAreaEO = customerEO.getCustomerSalesAreaCollection().stream()
						.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant().getMandant(), protocolTypeEO.getMandant()))
						.findFirst()
						.orElse(null);

				salesAreaEO = customerSalesAreaEO == null ? null : customerSalesAreaEO.getFinalSalesArea();
			}
		}

		return salesAreaEO;
	}

	@Override
	protected boolean updateProtocolCreationDescriptorPromoCodeCollection(
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolCreationDescriptorEO.getProtocolMassOperation().getProtocolBaseCondition();
		Map<String, BCcPromoCodeEO> promoCodeMap = protocolBaseConditionEO.getProtocolBaseConditionPromoCodeCollection().stream().map(
						BCcProtocolBaseConditionPromoCodeEO::getPromoCode)
				.collect(Collectors.toMap(BCcPromoCodeEO::getPromoCode, e -> e));

		boolean dataChanged = false;
		for (BCcProtocolCreationDescriptorPromoCodeEO protocolCreationDescriptorPromoCodeEO
				: aProtocolCreationDescriptorEO.getProtocolCreationDescriptorPromoCodeCollection()) {

			BCcPromoCodeEO promoCodeEO = promoCodeMap.get(protocolCreationDescriptorPromoCodeEO.getPromoCodeValue());
			dataChanged = updateValue(
					promoCodeEO,
					protocolCreationDescriptorPromoCodeEO.getPromoCode(),
					protocolCreationDescriptorPromoCodeEO::setPromoCode,
					dataChanged);
		}

		return dataChanged;
	}

	@Override
	protected boolean updateProtocolCreationDescriptorDealerCollection(
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCiDealerCoreService dealerCoreService = getDealerCoreService();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolCreationDescriptorEO.getProtocolMassOperation().getProtocolBaseCondition();

		boolean dataChanged = false;
		for (BCcProtocolCreationDescriptorDealerEO protocolCreationDescriptorDealerEO
				: aProtocolCreationDescriptorEO.getProtocolCreationDescriptorDealerCollection()) {

			BCcDealerEO dealerEO = protocolCreationDescriptorDealerEO.getDealer();
			if (dealerEO == null) {
				BCcDataId dealerId = dealerCoreService.findDealer(
						protocolBaseConditionEO.getMarketMandant().getMarketMandantId(),
						protocolCreationDescriptorDealerEO.getDealerNumber(),
						null,
						true);
				dealerEO = dealerId != null ? dealerDAO.getDealer(dealerId, LockMode.NONE) : null;
			}
			if (!BCsObjectUtils.objectsEqual(protocolCreationDescriptorDealerEO.getDealer(), dealerEO)) {
				protocolCreationDescriptorDealerEO.setDealer(dealerEO);
				dataChanged = true;
			}
		}

		return dataChanged;
	}

	@Override
	protected BCnProtocolDealerAccessType recalculateProtocolDealerAccessType(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		return aProtocolCreationDescriptorEO.getProtocolDealerAccessType();
	}

	@Override
	protected boolean updateProtocolCreationDescriptorLeaserCollection(
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolCreationDescriptorEO.getProtocolMassOperation().getProtocolBaseCondition();

		boolean dataChanged = false;
		for (BCcProtocolCreationDescriptorLeaserEO protocolCreationDescriptorLeaserEO
				: aProtocolCreationDescriptorEO.getProtocolCreationDescriptorLeaserCollection()) {

			BCcCustomerEO leaserCustomerEO = protocolCreationDescriptorLeaserEO.getCustomer();
			if (leaserCustomerEO == null) {
				leaserCustomerEO = customerDAO.findCustomerByNationalIdent(
						protocolBaseConditionEO.getMarketId(),
						protocolCreationDescriptorLeaserEO.getCustomerNationalIdent());
			}
			if (leaserCustomerEO == null || !leaserCustomerEO.isLeaser()) {
				leaserCustomerEO = null;
			}

			if (!BCsObjectUtils.objectsEqual(protocolCreationDescriptorLeaserEO.getCustomer(), leaserCustomerEO)) {
				protocolCreationDescriptorLeaserEO.setCustomer(leaserCustomerEO);
				dataChanged = true;
			}
		}

		return dataChanged;
	}

	@Override
	protected boolean resolveIsProtocolOverlappingSupported() {
		return true;
	}

	private List<String> resolveProtocolOperationMissingFieldNameList(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO) {
		List<String> fieldNameList = new ArrayList<>();
		if (StringUtils.isEmpty(aProtocolCreationDescriptorEO.getCustomerNationalIdent())) {
			fieldNameList.add(BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_MASSOPERATION_FIELD_CUSTOMERNATIONAIDENT));
		}
		if (aProtocolCreationDescriptorEO.getProtocolCreationDescriptorPromoCodeCollection().isEmpty()) {
			fieldNameList.add(BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_MASSOPERATION_FIELD_PROCODES));
		}
		if (aProtocolCreationDescriptorEO.getValidSince() == null) {
			fieldNameList.add(BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_MASSOPERATION_FIELD_PROTOCOLVALIDSINCE));
		}
		if (aProtocolCreationDescriptorEO.getValidUntil() == null) {
			fieldNameList.add(BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_MASSOPERATION_FIELD_PROTOCOLVALIDUNTIL));
		}
		if (aProtocolCreationDescriptorEO.getProtocolState() == null) {
			fieldNameList.add(BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_MASSOPERATION_FIELD_PROTOCOLSTATE));
		}
		if (aProtocolCreationDescriptorEO.getProtocolDealerAccessType() == null) {
			fieldNameList.add(BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOL_MASSOPERATION_FIELD_PROTOCOLDEALERACCESSTYPE));
		}
		return fieldNameList;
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
					&& Objects.equals(getProtocolTypeId(), that.getProtocolTypeId())
					&& Objects.equals(getCustomerNationalIdent(), that.getCustomerNationalIdent());
		}

		@Override
		public int hashCode() {
			return Objects.hash(getProtocolMassOperationId(), getProtocolTypeId(), getCustomerNationalIdent());
		}

	}

}
