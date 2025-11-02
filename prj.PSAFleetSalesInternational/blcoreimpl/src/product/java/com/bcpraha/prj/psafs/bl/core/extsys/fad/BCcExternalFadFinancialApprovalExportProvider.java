package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import java.io.OutputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCcCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvTypeSerializer;
import com.bcpraha.common.util.datamng.parser.csv.io.BCcCsvSimpleWriter;
import com.bcpraha.common.util.datamng.parser.csv.mapping.BCcCsvAnnotationTranslateMappingStrategy;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalMarketType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalPropertyType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonNotificationBasedExportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonExportMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalLogEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationRankingGroupEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCarSegmentRelationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalPropertyEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalFadFinancialApprovalExportProvider}
 * </p>
 * <p>
 * Description: FAD financial approval export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.02.2023 15:47
 */
@Service
public class BCcExternalFadFinancialApprovalExportProvider extends
		BCcExternalCommonNotificationBasedExportProvider<BCiFadFinancialApproval, BCcExternalFinancialApprovalEO, BCiExternalFadExportContextHolder, BCiExternalCommonExportMetadata> {

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalFadExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		List<BCcDataId> externalFinancialApprovalIdList = financeDAO.getExternalFinancialApprovalIdList(
				aMarketMandantId,
				BCnExternalSystemType.FINANCIAL_APPROVAL_DATALAKE.getItemCode(),
				aIsExportRequired,
				aLastExportLogId);
		return externalFinancialApprovalIdList;
	}

	@Override
	protected BCcExternalFinancialApprovalEO loadExportedData(BCcDataId aDataId) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcExternalFinancialApprovalEO externalFinancialApprovalEO = financeDAO.getExternalFinancialApproval(
				aDataId,
				LockMode.PESSIMISTIC_WRITE);
		return externalFinancialApprovalEO;
	}

	@Override
	protected BCiExternalCommonExportMetadata resolveExportMetadata(
			BCiSessionUser aSessionUser,
			BCiExternalFadExportContextHolder aContextHolder,
			int aRecordCount) {

		return new BCcExternalCommonExportMetadata(aRecordCount);
	}

	@Override
	protected void serializeData(
			BCcDataId aMarketMandantId,
			OutputStream aOutputStream,
			BCiCsvSerializer<BCiFadFinancialApproval> aCsvSerializer,
			BCiExternalFadExportContextHolder aExportContextHolder,
			List<BCcDataId> aBuffer,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			AtomicInteger aCounter) throws Exception {

		aCsvSerializer.serializeDataSource(aOutputStream, aBuffer, aDataId -> {

			BCcExternalFinancialApprovalEO externalFinancialApprovalEO = loadExportedData(aDataId);
			if (!externalFinancialApprovalEO.isExportRequired()) {
				return Collections.emptyList();
			}

			BCcFinancialApprovalEO financialApprovalEO = externalFinancialApprovalEO.getFinancialApproval();

			BCiDaoManager daoManager = getDaoManager();
			BCiSystemDAO systemDAO = daoManager.getSystemDAO();

			List<BCiFadFinancialApproval> ftFinancialApprovalList = new ArrayList<>();

			BCcMarketEO marketEO = financialApprovalEO.getMarket();
			BCcMandantEO mandantEO = financialApprovalEO.getMandant();

			String countryCode = marketEO == null ? null : marketEO.getMarketCountryCollection().stream()
					.map(e -> e.getCountry().getIso2Code())
					.findFirst()
					.orElse(marketEO.getMarketCode());

			BCcProtocolEO protocolEO = financialApprovalEO.getProtocol();
			BCcCustomerEO customerEO = protocolEO == null ? financialApprovalEO.getCustomer() : protocolEO.getCustomer();

			BCcUserEO responsibleUserEO = financialApprovalEO.getResponsibleUser();

			BCcFinancialApprovalCustomerCategoryEO financialApprovalCustomerCategoryEO = financialApprovalEO.getFinancialApprovalCustomerCategory();

			BCcFinancialApprovalTypeVersionEO financialApprovalTypeVersionEO = financialApprovalEO.getFinancialApprovalTypeVersion();
			BCcFinancialApprovalTypeEO financialApprovalTypeEO =
					financialApprovalTypeVersionEO == null ? null : financialApprovalTypeVersionEO.getFinancialApprovalType();
			String authorizationRuleNames = financialApprovalEO.getFinancialApprovalAuthorizationRuleRelationCollection().stream()
					.filter(e -> e.getFinancialApprovalAuthorizationRuleVersion() != null)
					.filter(e -> e.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRule() != null)
					.filter(e -> e.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRule().getAuthorizationRuleName()
							!= null)
					.map(e -> e.getFinancialApprovalAuthorizationRuleVersion().getFinancialApprovalAuthorizationRule().getAuthorizationRuleName())
					.collect(Collectors.joining(","));
			String financialApprovalCarSegmentNames = financialApprovalEO.getFinancialApprovalCarSegmentRelationCollection().stream()
					.map(BCcFinancialApprovalCarSegmentRelationEO::getFinancialApprovalCarSegment)
					.filter(Objects::nonNull)
					.map(BCcFinancialApprovalCarSegmentEO::getCarSegmentName)
					.filter(Objects::nonNull)
					.collect(Collectors.joining(", "));
			Map<BCnFinancialApprovalPropertyType, BCcFinancialApprovalPropertyEO> propertyMap = financialApprovalEO.getFinancialApprovalPropertyCollection().stream()
					.collect(Collectors.toMap(
							BCcFinancialApprovalPropertyEO::getPropertyCode,
							financialApprovalProperty -> financialApprovalProperty));

			String historicAttributes = null;
			if (financialApprovalEO.getOriginType().isMigration()) {
				BCiCsvTypeSerializer<BigDecimal> bigDecimalSerializer = createBigDecimalSerializer();
				BCiCsvTypeSerializer<Boolean> booleanSerializer = createBooleanSerializer();

				historicAttributes = Arrays.stream(BCnFinancialApprovalPropertyType.values())
						.map(aFinancialApprovalPropertyType -> {

							String result = aFinancialApprovalPropertyType.getPropertyName() + ": ";
							BCcFinancialApprovalPropertyEO financialApprovalPropertyEO = propertyMap.get(aFinancialApprovalPropertyType);
							if (financialApprovalPropertyEO == null) {
								return result + "null";
							}

							String effectiveValue;
							if (financialApprovalPropertyEO.getDecimalValue() != null) {
								effectiveValue = bigDecimalSerializer.serialize(
										financialApprovalPropertyEO.getDecimalValue(),
										new String[] { BCiFadFinancialApproval.BIG_DECIMAL_METADATA });
							}
							else if (financialApprovalPropertyEO.getLogicalValue() != null) {
								effectiveValue = booleanSerializer.serialize(financialApprovalPropertyEO.getLogicalValue(), null);
							}
							else if (financialApprovalPropertyEO.getIntegerValue() != null) {
								effectiveValue = financialApprovalPropertyEO.getIntegerValue().toString();
							}
							else if (financialApprovalPropertyEO.getStringValue() != null) {
								effectiveValue = financialApprovalPropertyEO.getStringValue();
							}
							else {
								effectiveValue = "null";
							}

							return effectiveValue;
						})
						.reduce("", (a, b) -> a + ", " + b);
			}
			String financialApprovalCreationTypeCode;
			if (financialApprovalEO.getProfitabilityStudy() != null) {
				financialApprovalCreationTypeCode = "With PM and Contrib";
			}
			else if (financialApprovalEO.getProtocol() != null) {
				financialApprovalCreationTypeCode = "With PM";
			}
			else {
				financialApprovalCreationTypeCode = "Without PM";
			}

			String financialApprovalUrl = applicationLinkProvider.getFinancialApprovalUrl(financialApprovalEO.getFinancialApprovalId(), false);

			BCcUserEO ownerUserEO;
			if (protocolEO != null) {
				BCcDataId ownerUserId = protocolCoreService.resolveProtocolOwner(protocolEO.getProtocolId());
				ownerUserEO = ownerUserId != null ? systemDAO.getUser(ownerUserId, LockMode.NONE) : null;
			}
			else {
				ownerUserEO = null;
			}

			List<BCcFinancialApprovalAuthorizationEO> financialApprovalAuthorizationList = financialApprovalEO.getFinancialApprovalAuthorizationRankingGroupCollection().stream()
					.flatMap(aFinancialApprovalAuthorizationRankingGroupEO -> aFinancialApprovalAuthorizationRankingGroupEO.getFinancialApprovalAuthorizationCollection().stream())
					.collect(Collectors.toList());

			if (financialApprovalAuthorizationList.isEmpty()) {
				aCounter.incrementAndGet();
				ftFinancialApprovalList.add(convertFtFinancialApproval(
						financialApprovalEO,
						null,
						marketEO,
						mandantEO,
						customerEO,
						protocolEO,
						ownerUserEO,
						responsibleUserEO,
						financialApprovalTypeEO,
						financialApprovalCustomerCategoryEO,
						countryCode,
						financialApprovalUrl,
						authorizationRuleNames,
						financialApprovalCarSegmentNames,
						historicAttributes,
						financialApprovalCreationTypeCode,
						1));
			}
			else {
				for (int i = 0; i < financialApprovalAuthorizationList.size(); i++) {
					aCounter.incrementAndGet();
					ftFinancialApprovalList.add(convertFtFinancialApproval(
							financialApprovalEO,
							financialApprovalAuthorizationList.get(i),
							marketEO,
							mandantEO,
							customerEO,
							protocolEO,
							ownerUserEO,
							responsibleUserEO,
							financialApprovalTypeEO,
							financialApprovalCustomerCategoryEO,
							countryCode,
							financialApprovalUrl,
							authorizationRuleNames,
							financialApprovalCarSegmentNames,
							historicAttributes,
							financialApprovalCreationTypeCode,
							i + 1));
				}
			}

			processExportedEntity(externalFinancialApprovalEO, aExternalSystemLogEO, aExportContextHolder);

			return ftFinancialApprovalList;
		});
		aExportContextHolder.incrementExportedDataCount(aCounter.get());
	}

	@Override
	protected BCiFadFinancialApproval convertRecord(
			BCcExternalFinancialApprovalEO aDataEO, BCcDataId aMarketMandantId, BCiExternalFadExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException();
	}

	private BCiFadFinancialApproval convertFtFinancialApproval(
			BCcFinancialApprovalEO aFinancialApprovalEO,
			BCcFinancialApprovalAuthorizationEO aFinancialApprovalAuthorizationEO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCcCustomerEO aCustomerEO,
			BCcProtocolEO aProtocolEO,
			BCcUserEO aOwnerUserEO,
			BCcUserEO aResponsibleUserEO,
			BCcFinancialApprovalTypeEO aFinancialApprovalTypeEO,
			BCcFinancialApprovalCustomerCategoryEO aFinancialApprovalCustomerCategoryEO,
			String aCountryIso2Code,
			String aFinancialApprovalUrl,
			String aAuthorizationRuleNames,
			String aFinancialApprovalCarSegmentNames,
			String aHistoricAttributes,
			String aFinancialApprovalCreationTypeCode,
			Integer aRoleNumber) {

		BCcFadFinancialApproval ftFinancialApproval = new BCcFadFinancialApproval();
		ftFinancialApproval.setFinancialApprovalCodeAndRoleNumber(aFinancialApprovalEO.getFinancialApprovalCode() + "Role" + aRoleNumber);
		ftFinancialApproval.setFinancialApprovalCode(aFinancialApprovalEO.getFinancialApprovalCode());
		ftFinancialApproval.setFinancialApprovalUrl(aFinancialApprovalUrl);
		ftFinancialApproval.setCustomerCode(aCustomerEO == null ? null : aCustomerEO.getCustomerCode());
		ftFinancialApproval.setCustomerNationalIdent(aCustomerEO == null ? null : aCustomerEO.getCustomerNationalIdent());
		ftFinancialApproval.setCreatedAt(aFinancialApprovalEO.getCreatedAt());
		ftFinancialApproval.setCountryIso2Code(aCountryIso2Code);
		ftFinancialApproval.setMandantName(
				aMandantEO != null ? aMandantEO.getMandantName() : aFinancialApprovalEO.getExternalMarketMandantCode());
		ftFinancialApproval.setFinancialApprovalState(aFinancialApprovalEO.getFinancialApprovalState());
		ftFinancialApproval.setProtocolCode(aProtocolEO == null ? null : aProtocolEO.getProtocolCode());
		ftFinancialApproval.setProfitabilityStudyCreateAt(
				aFinancialApprovalEO.getProfitabilityStudy() == null ? null : aFinancialApprovalEO.getProfitabilityStudy().getCreatedAt());
		ftFinancialApproval.setProtocolOwnerName(aOwnerUserEO == null ? null
				: BCsCommonUtils.resolveDisplayName(aOwnerUserEO.getFirstName(), aOwnerUserEO.getLastName(), null));
		ftFinancialApproval.setRequesterName(BCsCommonUtils.resolveDisplayName(
				aResponsibleUserEO.getFirstName(),
				aResponsibleUserEO.getLastName(),
				null));
		ftFinancialApproval.setCarUtilizationType(aFinancialApprovalEO.getCarUtilizationType());
		ftFinancialApproval.setFinancialApprovalTypeName(aFinancialApprovalTypeEO == null ? null
				: aFinancialApprovalTypeEO.getFinancialApprovalTypeName());
		ftFinancialApproval.setFinancialApprovalAuthorizationRuleNames(aAuthorizationRuleNames);
		ftFinancialApproval.setRequesterCompanyDepartment(null);
		ftFinancialApproval.setRequesterTelephone(aResponsibleUserEO.getEffectivePhone());
		ftFinancialApproval.setRequesterSite(null);
		ftFinancialApproval.setProfitabilityStudyCode(aFinancialApprovalEO.getProfitabilityStudyCode());
		ftFinancialApproval.setTotalCarCount(aFinancialApprovalEO.getTotalCarCount());
		ftFinancialApproval.setRequestedTotalCarCount(aFinancialApprovalEO.getRequestedTotalCarCount());
		ftFinancialApproval.setIceCarCount(aFinancialApprovalEO.getIceCarCount());
		ftFinancialApproval.setBevPercentage(aFinancialApprovalEO.getBevPercentage());
		ftFinancialApproval.setBevCarCount(aFinancialApprovalEO.getBevCarCount());
		ftFinancialApproval.setPhevPercentage(aFinancialApprovalEO.getPhevPercentage());
		ftFinancialApproval.setPhevCarCount(aFinancialApprovalEO.getPhevCarCount());
		ftFinancialApproval.setGrossProfitPerCar(aFinancialApprovalEO.getGrossProfitPerCar());
		ftFinancialApproval.setProfitRatio(aFinancialApprovalEO.getGrossProfitGap());
		ftFinancialApproval.setGrossProfitGap(aFinancialApprovalEO.getGrossProfitRatio());
		ftFinancialApproval.setCo2Ice(aFinancialApprovalEO.getCo2Ice());
		ftFinancialApproval.setMarketType(aFinancialApprovalEO.getMarketType());
		ftFinancialApproval.setSalesType(aFinancialApprovalEO.getSalesType());
		ftFinancialApproval.setCustomerName(aCustomerEO == null ? null : aCustomerEO.getCustomerLegalName());
		ftFinancialApproval.setZipAndCity(BCsCommonUtils.resolveZipAndCity(
				aCustomerEO == null ? null : aCustomerEO.getZip(),
				aCustomerEO == null ? null : aCustomerEO.getCity()));
		ftFinancialApproval.setFinancialApprovalCustomerCategoryName(
				aFinancialApprovalCustomerCategoryEO == null ? null : aFinancialApprovalCustomerCategoryEO.getCustomerCategoryName());
		ftFinancialApproval.setFinancingType(aFinancialApprovalEO.getFinancingType());
		ftFinancialApproval.setAdditionalF2mMargin(aFinancialApprovalEO.getAdditionalF2mMargin());
		ftFinancialApproval.setBuybackType(aFinancialApprovalEO.getBuybackType());
		ftFinancialApproval.setMaximalMileage(aFinancialApprovalEO.getMaximalMileage());
		ftFinancialApproval.setMinimalRetention(aFinancialApprovalEO.getMinimalRetentionInMonths());
		ftFinancialApproval.setScheduledDeliverySince(aFinancialApprovalEO.getScheduledDeliverySince());
		ftFinancialApproval.setScheduledDeliveryUntil(aFinancialApprovalEO.getScheduledDeliveryUntil());
		ftFinancialApproval.setEnvisagedReturnSince(aFinancialApprovalEO.getEnvisagedReturnSince());
		ftFinancialApproval.setEnvisagedReturnUntil(aFinancialApprovalEO.getEnvisagedReturnUntil());
		ftFinancialApproval.setAverageMonthlyHoldingCost(aFinancialApprovalEO.getAverageMonthlyHoldingCost());
		ftFinancialApproval.setIsLatePaymentPenalty(aFinancialApprovalEO.isLatePaymentPenalty());
		ftFinancialApproval.setIsPaymentTerms(aFinancialApprovalEO.isPaymentTerms());
		ftFinancialApproval.setPaymentTermLeadTimeInDays(aFinancialApprovalEO.getPaymentTermLeadTimeInDays());
		ftFinancialApproval.setPriceGuaranteeInMonths(aFinancialApprovalEO.getPriceGuaranteeInMonths());
		ftFinancialApproval.setDiscountGuaranteeInMonths(aFinancialApprovalEO.getDiscountGuaranteeInMonths());
		ftFinancialApproval.setIsForcedInternationalValidation(aFinancialApprovalEO.isForcedInternationalValidation());
		ftFinancialApproval.setIsInternationalValidation(aFinancialApprovalEO.isInternationalValidation());
		ftFinancialApproval.setIsInternationalCorporateAccount(aFinancialApprovalEO.isInternationalCorporateCustomer());
		ftFinancialApproval.setIsInternationalLtrAccount(aFinancialApprovalEO.isInternationalLongTermLeaser());
		ftFinancialApproval.setFinancialApprovalCarSegmentNames(aFinancialApprovalCarSegmentNames);
		ftFinancialApproval.setIsDeliveredFromInventory(aFinancialApprovalEO.isDeliveredFromInventory());
		ftFinancialApproval.setIsDecreaseOfCars(aFinancialApprovalEO.isDecreaseOfCars());
		ftFinancialApproval.setTotalCustomerInventory(aFinancialApprovalEO.getTotalCustomerInventory());
		ftFinancialApproval.setBrandShareRatio(aFinancialApprovalEO.getSharePerBrandInPercentage());
		ftFinancialApproval.setComments(aFinancialApprovalEO.getComment());
		ftFinancialApproval.setHistoricAttributes(aHistoricAttributes);
		ftFinancialApproval.setFinancialApprovalCreationTypeCode(aFinancialApprovalCreationTypeCode);
		ftFinancialApproval.setRoleNumber("Role" + aRoleNumber);
		ftFinancialApproval.setExchangeRate(aFinancialApprovalEO.getExchangeRate());
		ftFinancialApproval.setCurrencyIso3Code(aFinancialApprovalEO.getCurrency().getIso3Code());
		ftFinancialApproval.setDistanceUnitType(aMarketEO == null ? null : aMarketEO.getDistanceUnitType());

		BCcFinancialApprovalAuthorizationGroupEO financialApprovalAuthorizationGroupEO = null;
		BCcFinancialApprovalAuthorizationRankingGroupEO financialApprovalAuthorizationRankingGroupEO = null;
		BCcUserEO userEO = null;
		Duration timeToConfirm = null;
		BCnFinancialApprovalAuthorizationState authorizationState = null;
		if (aFinancialApprovalAuthorizationEO != null) {
			financialApprovalAuthorizationGroupEO = aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationGroup();
			financialApprovalAuthorizationRankingGroupEO = aFinancialApprovalAuthorizationEO.getFinancialApprovalAuthorizationRankingGroup();
			authorizationState = aFinancialApprovalAuthorizationEO.getAuthorizationState();

			if (BCnFinancialApprovalAuthorizationState.ACCEPTED.equals(authorizationState)
					|| BCnFinancialApprovalAuthorizationState.REFUSED.equals(authorizationState)) {
				userEO = aFinancialApprovalAuthorizationEO.getChangedBy();
			}
			if (aFinancialApprovalAuthorizationEO.getChangedAt() != null
					&& financialApprovalAuthorizationRankingGroupEO.getValidationStartedAt() != null
					&& (BCnFinancialApprovalAuthorizationState.ACCEPTED.equals(authorizationState)
					|| BCnFinancialApprovalAuthorizationState.REFUSED.equals(authorizationState)
					|| BCnFinancialApprovalAuthorizationState.EXPIRED.equals(authorizationState))) {
				timeToConfirm = Duration.between(
						financialApprovalAuthorizationRankingGroupEO.getValidationStartedAt().toInstant(),
						aFinancialApprovalAuthorizationEO.getChangedAt().toInstant());
			}
		}

		ftFinancialApproval.setAuthorizationGroupName(
				financialApprovalAuthorizationGroupEO != null ? financialApprovalAuthorizationGroupEO.getAuthorizationGroupName() : null);
		ftFinancialApproval.setAuthorizationRanking(
				financialApprovalAuthorizationRankingGroupEO != null ? financialApprovalAuthorizationRankingGroupEO.getRanking() : null);
		ftFinancialApproval.setFirstName(userEO == null ? null : userEO.getFirstName());
		ftFinancialApproval.setLastName(userEO == null ? null : userEO.getLastName());
		ftFinancialApproval.setUserCode(userEO == null ? null : userEO.getUserIdent());
		ftFinancialApproval.setAuthorizationLevel(
				financialApprovalAuthorizationGroupEO != null ? financialApprovalAuthorizationGroupEO.getAuthorizationLevel() : null);
		ftFinancialApproval.setAuthorizationType(
				aFinancialApprovalAuthorizationEO != null ? aFinancialApprovalAuthorizationEO.getAuthorizationType() : null);
		ftFinancialApproval.setValidationStartDate(financialApprovalAuthorizationRankingGroupEO != null
				? financialApprovalAuthorizationRankingGroupEO.getValidationStartedAt()
				: null);
		ftFinancialApproval.setTimeToConfirm(timeToConfirm == null ? null
				: String.format("%d:%02d:%02d", timeToConfirm.toHours(), timeToConfirm.toMinutesPart(), timeToConfirm.toSecondsPart()));
		ftFinancialApproval.setAuthorizationState(authorizationState);
		ftFinancialApproval.setComment(aFinancialApprovalAuthorizationEO != null ? aFinancialApprovalAuthorizationEO.getComment() : null);

		return ftFinancialApproval;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalFinancialApprovalEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalFadExportContextHolder aExportContextHolder) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		aDataEO.setExportRequired(false);

		BCcExternalFinancialApprovalLogEO externalFinancialApprovalLogEO = new BCcExternalFinancialApprovalLogEO();
		externalFinancialApprovalLogEO.setExternalFinancialApproval(aDataEO);
		externalFinancialApprovalLogEO.setExternalSystemLog(aExternalSystemLogEO);

		financeDAO.insertExternalFinancialApprovalLog(externalFinancialApprovalLogEO);
		aDataEO.setLastExternalExportLog(externalFinancialApprovalLogEO);
	}

	private BCiCsvTypeSerializer<Boolean> createBooleanSerializer() {
		return (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			else {
				return aValue ? "1" : "0";
			}
		};
	}

	private BCiCsvTypeSerializer<BigDecimal> createBigDecimalSerializer() {
		DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(Locale.GERMANY);
		decimalFormatSymbols.setDecimalSeparator('.');
		return (aValue, aMetadata) -> {
			if (aMetadata == null || aMetadata.length < 1 || StringUtils.isEmpty(aMetadata[0])) {
				return StringUtils.EMPTY;
			}
			NumberFormat decimalFormat = new DecimalFormat(aMetadata[0], decimalFormatSymbols);

			String formattedValue = decimalFormat.format(aValue);
			return formattedValue;
		};
	}

	@Override
	protected BCiCsvSerializer<BCiFadFinancialApproval> createCsvSerializer() {
		BCcCsvAnnotationTranslateMappingStrategy<BCiFadFinancialApproval> strategy = new BCcCsvAnnotationTranslateMappingStrategy<>(
				BCiFadFinancialApproval.class);

		BCiCsvSerializer<BCiFadFinancialApproval> serializer = new BCcCsvSerializer<>(
				strategy,
				BCcCsvSimpleWriter.class,
				StandardCharsets.UTF_8);

		serializer.setGenerateHeader(true);
		serializer.setDelimiter('|');
		serializer.setLineBreak(StringUtils.CR + StringUtils.LF);
		serializer.setSkipLastDelimiter(true);
		serializer.setValueWrapper(aValue -> "\"" + aValue + "\"");

		DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(Locale.GERMANY);
		decimalFormatSymbols.setDecimalSeparator('.');

		serializer.registerSerializer(Boolean.class, createBooleanSerializer());

		final String[] metaCharacters = { "\"", "|" };
		serializer.registerSerializer(String.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			// remove line breaks
			String value = aValue.replace(StringUtils.CR, " ");
			value = value.replace(StringUtils.LF, " ");
			value = escapeMetaCharacters(value, metaCharacters);
			return value;
		});

		serializer.registerSerializer(BigDecimal.class, createBigDecimalSerializer());

		serializer.registerSerializer(BCnFinancialApprovalState.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			if (BCnFinancialApprovalState.IN_PROCESS.equals(aValue)) {
				return "In process";
			}
			else if (BCnFinancialApprovalState.RUNNING.equals(aValue)) {
				return "Running";
			}
			else if (BCnFinancialApprovalState.CANCELED.equals(aValue)) {
				return "Canceled";
			}
			else if (BCnFinancialApprovalState.APPROVED.equals(aValue)) {
				return "Approved";
			}
			else if (BCnFinancialApprovalState.REJECTED.equals(aValue)) {
				return "Rejected";
			}
			else if (BCnFinancialApprovalState.WON.equals(aValue)) {
				return "Won";
			}
			else if (BCnFinancialApprovalState.LOST.equals(aValue)) {
				return "Lost";
			}
			throw new IllegalArgumentException("Unsupported financial approval state [" + aValue + ")");
		});

		serializer.registerSerializer(BCnFinancialApprovalTypeCarUtilizationType.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			if (BCnFinancialApprovalTypeCarUtilizationType.ALL.equals(aValue)) {
				return "PC+LCV";
			}
			else if (BCnFinancialApprovalTypeCarUtilizationType.PASSENGER_CAR.equals(aValue)) {
				return "PC";
			}
			else if (BCnFinancialApprovalTypeCarUtilizationType.COMMERCIAL_CAR.equals(aValue)) {
				return "LCV";
			}
			throw new IllegalArgumentException("Unsupported financial approval type car utilization type [" + aValue + ")");
		});

		serializer.registerSerializer(BCnFinancialApprovalMarketType.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			if (BCnFinancialApprovalMarketType.REPLACEMENT.equals(aValue)) {
				return "Replacement";
			}
			else if (BCnFinancialApprovalMarketType.CONQUEST.equals(aValue)) {
				return "Conquest";
			}
			throw new IllegalArgumentException("Unsupported financial approval market type [" + aValue + ")");
		});

		serializer.registerSerializer(BCnFinancialApprovalSalesType.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			if (BCnFinancialApprovalSalesType.DIRECT.equals(aValue)) {
				return "Direct sales";
			}
			else if (BCnFinancialApprovalSalesType.CENTRALIZED.equals(aValue)) {
				return "Direct sales involving commission to the network";
			}
			else if (BCnFinancialApprovalSalesType.NETWORK.equals(aValue)) {
				return "Through network";
			}
			else if (BCnFinancialApprovalSalesType.OWN_NETWORK.equals(aValue)) {
				return "Through own network only";
			}
			throw new IllegalArgumentException("Unsupported financial approval sales type [" + aValue + ")");
		});

		serializer.registerSerializer(BCnProtocolFinancingType.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			if (BCnProtocolFinancingType.CASH_PROTOCOL.equals(aValue)) {
				return "Outright purchase";
			}
			else if (BCnProtocolFinancingType.CAN_BE_F2M_PROTOCOL.equals(aValue)) {
				return "F2ML/Outright purchase";
			}
			else if (BCnProtocolFinancingType.F2M_PROTOCOL.equals(aValue)) {
				return "F2ML-Protocol";
			}
			throw new IllegalArgumentException("Unsupported protocol financing type [" + aValue + ")");
		});

		serializer.registerSerializer(BCnFinancialApprovalBuybackType.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			if (BCnFinancialApprovalBuybackType.NONE.equals(aValue)) {
				return "None";
			}
			else if (BCnFinancialApprovalBuybackType.BRAND.equals(aValue)) {
				return "Brand";
			}
			else if (BCnFinancialApprovalBuybackType.NETWORK.equals(aValue)) {
				return "Network";
			}
			throw new IllegalArgumentException("Unsupported financial approval buyback type [" + aValue + ")");
		});

		serializer.registerSerializer(BCnFinancialApprovalAuthorizationLevel.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			if (BCnFinancialApprovalAuthorizationLevel.NATIONAL.equals(aValue)) {
				return "National";
			}
			else if (BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL.equals(aValue)) {
				return "International";
			}
			throw new IllegalArgumentException("Unsupported financial approval authorization level [" + aValue + ")");
		});

		serializer.registerSerializer(BCnFinancialApprovalAuthorizationType.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			if (BCnFinancialApprovalAuthorizationType.OPINION.equals(aValue)) {
				return "Opinion";
			}
			else if (BCnFinancialApprovalAuthorizationType.VALIDATION.equals(aValue)) {
				return "Validation";
			}
			throw new IllegalArgumentException("Unsupported financial approval authorization type [" + aValue + ")");
		});

		serializer.registerSerializer(BCnFinancialApprovalAuthorizationState.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			if (BCnFinancialApprovalAuthorizationState.NONE.equals(aValue)) {
				return "None";
			}
			else if (BCnFinancialApprovalAuthorizationState.PENDING.equals(aValue)) {
				return "Pending";
			}
			else if (BCnFinancialApprovalAuthorizationState.EXPIRED.equals(aValue)) {
				return "Expired";
			}
			else if (BCnFinancialApprovalAuthorizationState.ACCEPTED.equals(aValue)) {
				return "Accepted";
			}
			else if (BCnFinancialApprovalAuthorizationState.REFUSED.equals(aValue)) {
				return "Refused";
			}
			throw new IllegalArgumentException("Unsupported financial approval authorization state [" + aValue + ")");
		});

		serializer.registerSerializer(BCnDistanceUnitType.class, (aValue, aMetadata) -> {
			if (aValue == null) {
				return StringUtils.EMPTY;
			}
			if (BCnDistanceUnitType.KM.equals(aValue)) {
				return "Km";
			}
			else if (BCnDistanceUnitType.MILE.equals(aValue)) {
				return "Mile";
			}
			throw new IllegalArgumentException("Unsupported distance unit type [" + aValue + ")");
		});

		return serializer;
	}

	private String escapeMetaCharacters(String aInputString, String[] aMetaCharacters) {
		if (aMetaCharacters == null || aMetaCharacters.length < 1) {
			return aInputString;
		}

		for (String aMetaCharacter : aMetaCharacters) {
			if (aInputString.contains(aMetaCharacter)) {
				aInputString = aInputString.replace(aMetaCharacter, "\\" + aMetaCharacter);
			}
		}
		return aInputString;
	}

	@Override
	protected void rollbackExport(
			BCcExternalFinancialApprovalEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalFadExportContextHolder aExportContextHolder) {
		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getFinanceDAO().deleteExternalFinancialApprovalLog(e));
	}

	@Override
	protected String resolveExportContextCode() {
		return "FAW";
	}

	@Override
	protected Class<BCiFadFinancialApproval> getExportDataClass() {
		return BCiFadFinancialApproval.class;
	}

	@Override
	protected int getBufferSize() {
		return 1000;
	}
}
