package com.bcpraha.prj.psafs.bl.core.sales;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.sales.BCnSalesType;
import com.bcpraha.prj.psafs.bl.core.bonus.BCcBonusPaymentProvider;
import com.bcpraha.prj.psafs.bl.core.bonus.BCiBonusSaleEvaluatorResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCcCustomerHelper;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.isis.BCiIsisDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.sales.BCiSalesDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCf5xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcExternalCronosSaleEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.isis.BCcIsisEfftEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcSalesCoreService}
 * </p>
 * <p>
 * Description: Sales core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.03.2021 16:39
 */
@Service
public class BCcSalesCoreService extends BCcCommonCoreService implements BCiSalesCoreService {

	@Autowired
	private BCcCustomerHelper customerHelper;

	@Autowired
	private BCcBonusPaymentProvider bonusPaymentProvider;

	@Override
	public void updateSale(BCcDataId aSaleId, boolean aForceBonusEvaluation) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesDAO salesDAO = daoManager.getSalesDAO();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();

		BCcSaleEO saleEO = salesDAO.getSale(aSaleId, LockMode.PESSIMISTIC_WRITE);

		BCcExternalCronosSaleEO externalCronosSaleEO = cronosDAO.findExternalCronosSale(saleEO.getMarketMandantId(), saleEO.getOrderNumber());
		if (externalCronosSaleEO == null) {
			getLog().warn("The external cronos sale does not exist! Order number[" + saleEO.getOrderNumber() + "]");
			return;
		}

		insertOrUpdateSale(saleEO, externalCronosSaleEO, null, null, aForceBonusEvaluation, false);
	}

	@Override
	public BCcDataId updateSales(
			BCcDataId aMarketMandantId,
			Boolean aOrderDateIsNull,
			boolean aForceBonusEvaluation,
			BCcDataId aLastSaleId,
			Integer aRecordCount,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesDAO salesDAO = daoManager.getSalesDAO();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();

		BCiSalesUpdateDataResolver salesUpdateDataResolver = new BCcCachedSalesUpdateDataResolver(daoManager);
		BCiBonusSaleEvaluatorResolver bonusSaleEvaluatorResolver = getApplicationContext().getBean(BCiBonusSaleEvaluatorResolver.class);

		List<BCcSaleEO> saleList = BCsCommonUtils.logExecutionTime(
				() -> salesDAO.getSaleList(
						aMarketMandantId,
						aOrderDateIsNull,
						null,
						null,
						null,
						null,
						null,
						aLastSaleId,
						aRecordCount),
				"salesDAO.getSaleList",
				getLog());

		Set<String> orderNumberSet = saleList.stream().map(BCcSaleEO::getOrderNumber).collect(Collectors.toSet());
		List<BCcExternalCronosSaleEO> externalCronosSaleList = BCsCommonUtils.logExecutionTime(() -> cronosDAO.getExternalCronosSaleList(
				aMarketMandantId,
				orderNumberSet), "cronosDAO.getExternalCronosSaleList", getLog());

		Map<String, BCcExternalCronosSaleEO> externalCronosSaleMap = externalCronosSaleList.stream().collect(Collectors.toMap(
				BCcExternalCronosSaleEO::getOrderNumber,
				e -> e));

		BCcDataId lastSaleId = null;
		for (BCcSaleEO saleEO : saleList) {

			BCcExternalCronosSaleEO externalCronosSaleEO = externalCronosSaleMap.get(saleEO.getOrderNumber());
			if (externalCronosSaleEO == null) {
				String msg = "The external cronos sale does not exist! Order number[" + saleEO.getOrderNumber() + "]";
				if (aViolationCollector == null) {
					throw new IllegalStateException(msg);
				}
				aViolationCollector.append(msg);
				continue;
			}

			try {
				insertOrUpdateSale(saleEO, externalCronosSaleEO, salesUpdateDataResolver, bonusSaleEvaluatorResolver, aForceBonusEvaluation, false);
			}
			catch (Throwable ex) {
				if (aViolationCollector == null) {
					throw ex;
				}

				String msg = "The sale entity [" + saleEO.getSaleId() + "] update failed!";
				aViolationCollector.append(msg).append(ex.getMessage());
				return saleEO.getSaleId();
			}

			lastSaleId = saleEO.getSaleId();
		}

		if (aRecordCount == null || aRecordCount == 0 || saleList.size() < aRecordCount) {
			lastSaleId = null;
		}

		return lastSaleId;
	}

	@Override
	public void updateSale(BCcDataId aCronosCf1xId, BCcDataId aExternalSystemLogId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();

		BCcExternalCronosSaleEO externalCronosSaleEO = cronosDAO.getExternalCronosSale(aCronosCf1xId);

		insertOrUpdateSale(externalCronosSaleEO, null, false, false);
	}

	@Override
	public BCcDataId updateSales(
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			BCcDataId aLastCronosCf1xId,
			Integer aRecordCount,
			StringBuilder aViolationCollector) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();

		List<BCcExternalCronosSaleEO> externalCronosSaleList = BCsCommonUtils.logExecutionTime(
				() -> cronosDAO.getExternalCronosSaleList(
						aMarketMandantId,
						aExternalSystemLogIdCollection,
						true,
						null,
						null,
						null,
						aLastCronosCf1xId,
						aRecordCount),
				"cronosDAO.getExternalCronosSaleList",
				getLog());

		BCiSalesUpdateDataResolver salesUpdateDataResolver = new BCcCachedSalesUpdateDataResolver(daoManager);

		BCcDataId lastCronosCf1xId = null;
		for (BCcExternalCronosSaleEO externalCronosSaleEO : externalCronosSaleList) {
			try {
				insertOrUpdateSale(externalCronosSaleEO, salesUpdateDataResolver, false, true);
			}
			catch (Throwable ex) {
				if (aViolationCollector == null) {
					throw ex;
				}

				String msg = "External Cronos sale entity [" + externalCronosSaleEO.getCronosCf1xId() + "] update failed!";
				aViolationCollector.append(msg);
				if (StringUtils.isNotEmpty(ex.getMessage())) {
					aViolationCollector.append(ex.getMessage());
				}
				else {
					aViolationCollector.append(ExceptionUtils.getStackTrace(ex));
				}
				return externalCronosSaleEO.getCronosCf1xId();
			}

			lastCronosCf1xId = externalCronosSaleEO.getCronosCf1xId();
		}

		if (aRecordCount == null || aRecordCount == 0 || externalCronosSaleList.size() < aRecordCount) {
			lastCronosCf1xId = null;
		}

		return lastCronosCf1xId;
	}

	private void insertOrUpdateSale(
			BCcExternalCronosSaleEO aExternalCronosSaleEO,
			BCiSalesUpdateDataResolver aSalesUpdateDataResolver,
			boolean aForceBonusEvaluation,
			boolean aForceFlushAfterInsert) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesDAO salesDAO = daoManager.getSalesDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSaleEO saleEO = salesDAO.findSale(
				aExternalCronosSaleEO.getMarketMandantId(),
				aExternalCronosSaleEO.getOrderNumber(),
				LockMode.PESSIMISTIC_WRITE);
		if (saleEO == null) {
			BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aExternalCronosSaleEO.getMarketMandantId());

			saleEO = new BCcSaleEO();
			saleEO.setMarketMandant(marketMandantEO);
			saleEO.setOrderNumber(aExternalCronosSaleEO.getOrderNumber());
		}

		insertOrUpdateSale(saleEO, aExternalCronosSaleEO, aSalesUpdateDataResolver, null, aForceBonusEvaluation, aForceFlushAfterInsert);

	}

	private void insertOrUpdateSale(
			BCcSaleEO aSaleEO,
			BCcExternalCronosSaleEO aExternalCronosSaleEO,
			BCiSalesUpdateDataResolver aSalesUpdateDataResolver,
			BCiBonusSaleEvaluatorResolver aBonusSaleEvaluatorResolver,
			boolean aForceBonusEvaluation,
			boolean aForceFlushAfterInsert) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSalesDAO salesDAO = daoManager.getSalesDAO();
		BCiIsisDAO isisDAO = daoManager.getIsisDAO();
		BCiCronosDAO cronosDAO = daoManager.getCronosDAO();

		BCcMarketMandantEO marketMandantEO = aSaleEO.getMarketMandant();

		BCnSalesType salesType = resolveSalesType(aExternalCronosSaleEO.getSalesType());
		BCiSalesUpdateDataResolver salesUpdateDataResolver =
				aSalesUpdateDataResolver != null ? aSalesUpdateDataResolver : new BCcSalesUpdateDataResolver(daoManager);
		BCcDealerEO dealerEO = null;
		if (aExternalCronosSaleEO.getDealerNumber() != null) {
			dealerEO = salesUpdateDataResolver.resolveDealer(
					marketMandantEO.getMarketId(),
					marketMandantEO.getMandantId(),
					aExternalCronosSaleEO.getDealerNumber());
		}

		BCcProtocolEO protocolEO = null;
		if (aExternalCronosSaleEO.getProtocolCode() != null) {
			protocolEO = protocolDAO.findProtocol(marketMandantEO.getMarketMandantId(), aExternalCronosSaleEO.getProtocolCode());
		}

		BCcProtocolCarModelEO protocolCarModelEO = resolveProtocolCarModel(
				protocolEO,
				aExternalCronosSaleEO.getOrderDate(),
				aExternalCronosSaleEO.getCarModelVersionCode(),
				salesUpdateDataResolver);

		List<BCcDataId> promoCodeList = resolvePromoCodeList(
				marketMandantEO.getMarketMandantId(),
				aExternalCronosSaleEO.getPromoCode1(),
				aExternalCronosSaleEO.getPromoCode2(),
				aExternalCronosSaleEO.getOrderDate(),
				salesUpdateDataResolver);

		BCcSaleData contactSaleData = resolveSalesData(
				marketMandantEO,
				salesType,
				null,
				aExternalCronosSaleEO.getContactTva(),
				protocolEO,
				aExternalCronosSaleEO.getOrderDate(),
				promoCodeList,
				aExternalCronosSaleEO.getCarModelVersionCode(),
				salesUpdateDataResolver);
		BCcSaleData rContactSaleData = resolveSalesData(
				marketMandantEO,
				salesType,
				null,
				aExternalCronosSaleEO.getRContactTva(),
				protocolEO,
				aExternalCronosSaleEO.getOrderDate(),
				promoCodeList,
				aExternalCronosSaleEO.getCarModelVersionCode(),
				salesUpdateDataResolver);
		BCcSaleData directSaleData = resolveSalesData(
				marketMandantEO,
				salesType,
				aExternalCronosSaleEO.getDirectCustomerRrdi(),
				null,
				protocolEO,
				aExternalCronosSaleEO.getOrderDate(),
				promoCodeList,
				aExternalCronosSaleEO.getCarModelVersionCode(),
				salesUpdateDataResolver);
		BCcSaleData directLeaserSaleData = resolveSalesData(
				marketMandantEO,
				salesType,
				aExternalCronosSaleEO.getDirectLeaserCustomerRrdi(),
				null,
				protocolEO,
				aExternalCronosSaleEO.getOrderDate(),
				promoCodeList,
				aExternalCronosSaleEO.getCarModelVersionCode(),
				salesUpdateDataResolver);
		BCcSaleData subscriberDirectSaleData = resolveSalesData(
				marketMandantEO,
				salesType,
				aExternalCronosSaleEO.getSubscriberDirectCustomerRrdi(),
				null,
				protocolEO,
				aExternalCronosSaleEO.getOrderDate(),
				promoCodeList,
				aExternalCronosSaleEO.getCarModelVersionCode(),
				salesUpdateDataResolver);

		BCcProtocolEO effectiveProtocolEO;
		BCcCustomerEO effectiveCustomerEO;
		BCcCustomerEO effectiveLeaserCustomerEO;

		List<BCcCronosCf5xEO> saleCarModelOptionCronosCf5xList;
		List<BCcIsisEfftEO> saleCarModelOptionIsisEfftList;

		BigDecimal carDiscount = null;
		BigDecimal cataloguePrice = null;
		BigDecimal cataloguePriceIncludingVat = null;
		BigDecimal invoiceAmount = null;
		BigDecimal invoiceAmountIncludingVat = null;

		if (BCnSalesType.INDIRECT.equals(salesType)) {
			effectiveProtocolEO = BCsCommonUtils.coalesce(rContactSaleData.getProtocol(), contactSaleData.getProtocol());

			BCcCustomerEO contactCustomerEO = contactSaleData.getCustomer();
			BCcCustomerEO rContactCustomerEO = rContactSaleData.getCustomer();

			if (contactCustomerEO != null && rContactCustomerEO != null && !BCsObjectUtils.objectsEqual(contactCustomerEO, rContactCustomerEO)) {
				effectiveCustomerEO = rContactCustomerEO;
				effectiveLeaserCustomerEO = contactCustomerEO;
			}
			else {
				effectiveCustomerEO = contactCustomerEO;
				effectiveLeaserCustomerEO = null;
			}

			List<BCcCronosCf5xEO> cronosCf5xList = cronosDAO.getCronosCf5xList(
					aSaleEO.getMarketMandant().getMarketMandantId(),
					aSaleEO.getOrderNumber(),
					null);

			saleCarModelOptionCronosCf5xList = new ArrayList<>();
			for (BCcCronosCf5xEO cronosCf5x : cronosCf5xList) {
				String code = cronosCf5x.getLcdvCode();
				if (code.length() == 16) {
					if (aExternalCronosSaleEO.getCarModelVersionCode().equals(code)) {
						carDiscount = cronosCf5x.getDiscountPercentage();
						cataloguePrice = cronosCf5x.getOriginalPriceWithoutVat();
						cataloguePriceIncludingVat = cronosCf5x.getOriginalPriceWithVat();
					}
				}
				else if (code.length() <= 4) {
					saleCarModelOptionCronosCf5xList.add(cronosCf5x);
				}
				else {
					getLog().warn("The CRONOS Cf5x [" + cronosCf5x.getCronosCf5xId() + "] is skipped! Unsupported code length [" + code + "]!");
				}
			}
			saleCarModelOptionIsisEfftList = null;
		}
		else if (BCnSalesType.DIRECT.equals(salesType)) {
			if (protocolEO != null && BCsCommonUtils.resolveIsInDateRange(
					BCcDateRange.of(protocolEO.getValidSince(), protocolEO.getValidUntil()),
					aExternalCronosSaleEO.getOrderDate())) {
				effectiveProtocolEO = protocolEO;
			}
			else {
				effectiveProtocolEO = null;
			}

			effectiveCustomerEO = directSaleData.getCustomer();
			effectiveLeaserCustomerEO = directLeaserSaleData.getCustomer();

			List<BCcIsisEfftEO> isisEfftList = isisDAO.getIsisEfftList(
					aSaleEO.getMarketMandant().getMarketMandantId(),
					aSaleEO.getOrderNumber(),
					null);

			saleCarModelOptionIsisEfftList = new ArrayList<>();
			for (BCcIsisEfftEO isisEfftEO : isisEfftList) {
				String code = isisEfftEO.getCeElementCode();
				if (code.length() == 16) {
					if (aExternalCronosSaleEO.getCarModelVersionCode().equals(code)) {
						carDiscount = isisEfftEO.getCeDiscountPercentage();
						cataloguePrice = isisEfftEO.getCeBtCatalogAmount();
						invoiceAmount = isisEfftEO.getCeBtAmount();
					}
				}
				else if (code.length() <= 4) {
					saleCarModelOptionIsisEfftList.add(isisEfftEO);
				}
				else {
					getLog().warn("The ISIS EFFT [" + isisEfftEO.getIsisEfftId() + "] is skipped! Unsupported code length [" + code + "]!");
				}
			}
			saleCarModelOptionCronosCf5xList = null;
		}
		else {
			effectiveProtocolEO = null;
			effectiveCustomerEO = null;
			effectiveLeaserCustomerEO = null;
			saleCarModelOptionCronosCf5xList = null;
			saleCarModelOptionIsisEfftList = null;
		}

		BCcProtocolCarModelEO effectiveProtocolCarModelEO;
		if (!BCsObjectUtils.objectsEqual(protocolEO, effectiveProtocolEO)) {
			effectiveProtocolCarModelEO = resolveProtocolCarModel(
					effectiveProtocolEO,
					aExternalCronosSaleEO.getOrderDate(),
					aExternalCronosSaleEO.getCarModelVersionCode(),
					salesUpdateDataResolver);
		}
		else {
			effectiveProtocolCarModelEO = protocolCarModelEO;
		}

		aSaleEO.setCustomer(null);
		aSaleEO.setLeaserCustomer(null);
		aSaleEO.setProtocol(protocolEO);
		aSaleEO.setProtocolCarModel(protocolCarModelEO);
		aSaleEO.setDealer(dealerEO);
		aSaleEO.setLeaserOrderNumber(aExternalCronosSaleEO.getLeaserOrderNumber());
		aSaleEO.setOrderDate(aExternalCronosSaleEO.getOrderDate());
		aSaleEO.setProtocolCode(aExternalCronosSaleEO.getProtocolCode());
		aSaleEO.setDealerNumber(aExternalCronosSaleEO.getDealerNumber());
		aSaleEO.setPromoCode1(aExternalCronosSaleEO.getPromoCode1());
		aSaleEO.setPromoCode2(aExternalCronosSaleEO.getPromoCode2());
		aSaleEO.setC1stChannel(aExternalCronosSaleEO.getC1stChannel());
		aSaleEO.setChannel(aExternalCronosSaleEO.getChannel());
		aSaleEO.setSubChannel(aExternalCronosSaleEO.getSubChannel());
		aSaleEO.setSubSubChannel(aExternalCronosSaleEO.getSubSubChannel());
		aSaleEO.setDealNumber(aExternalCronosSaleEO.getDealNumber());
		aSaleEO.setDealLineNumber(aExternalCronosSaleEO.getDealLineNumber());
		aSaleEO.setDealLineIdent(aExternalCronosSaleEO.getDealLineIdent());
		aSaleEO.setBuybackType(aExternalCronosSaleEO.getBuybackType());
		aSaleEO.setBuybackTypeName(aExternalCronosSaleEO.getBuybackTypeName());
		aSaleEO.setFleetCode(aExternalCronosSaleEO.getFleetCode());
		aSaleEO.setPaymentMethodCode(aExternalCronosSaleEO.getPaymentMethodCode());
		aSaleEO.setPromotionalOperation1(aExternalCronosSaleEO.getPromotionalOperation1());
		aSaleEO.setPromotionalOperation2(aExternalCronosSaleEO.getPromotionalOperation2());
		aSaleEO.setPromotionalOperation3(aExternalCronosSaleEO.getPromotionalOperation3());
		aSaleEO.setPromotionalOperation4(aExternalCronosSaleEO.getPromotionalOperation4());
		aSaleEO.setPromotionalOperation5(aExternalCronosSaleEO.getPromotionalOperation5());
		aSaleEO.setFinancingCompanyCode(aExternalCronosSaleEO.getFinancingCompanyCode());
		aSaleEO.setNetPriceWithoutTaxes(aExternalCronosSaleEO.getNetPriceWithoutTaxes());
		aSaleEO.setNetPriceIncludingTaxes(aExternalCronosSaleEO.getNetPriceIncludingTaxes());
		aSaleEO.setPriceWithoutTaxes(aExternalCronosSaleEO.getPriceWithoutTaxes());
		aSaleEO.setPriceIncludingTaxes(aExternalCronosSaleEO.getPriceIncludingTaxes());
		aSaleEO.setB2bDiscount(aExternalCronosSaleEO.getB2bDiscount());
		aSaleEO.setB2bDiscountWithoutTaxes(aExternalCronosSaleEO.getB2bDiscountWithoutTaxes());
		aSaleEO.setB2bDiscountIncludingTaxes(aExternalCronosSaleEO.getB2bDiscountIncludingTaxes());
		aSaleEO.setGlobalDiscount(aExternalCronosSaleEO.getGlobalDiscount());
		aSaleEO.setGlobalDiscountWithoutTaxes(aExternalCronosSaleEO.getGlobalDiscountWithoutTaxes());
		aSaleEO.setGlobalDiscountIncludingTaxes(aExternalCronosSaleEO.getGlobalDiscountIncludingTaxes());
		aSaleEO.setBenefits(aExternalCronosSaleEO.getBenefits());

		aSaleEO.setCarDiscount(carDiscount);
		aSaleEO.setCataloguePrice(cataloguePrice);
		aSaleEO.setCataloguePriceIncludingVat(cataloguePriceIncludingVat);
		aSaleEO.setInvoiceAmount(invoiceAmount);
		aSaleEO.setInvoiceAmountIncludingVat(invoiceAmountIncludingVat);

		aSaleEO.setCar(aExternalCronosSaleEO.getCar());
		aSaleEO.setCaf(aExternalCronosSaleEO.getCaf());
		aSaleEO.setVin(aExternalCronosSaleEO.getVin());
		aSaleEO.setVehicleStatus(aExternalCronosSaleEO.getVehicleStatus());
		aSaleEO.setCarModelVersionCode(aExternalCronosSaleEO.getCarModelVersionCode());
		aSaleEO.setRegistrationNumber(aExternalCronosSaleEO.getRegistrationNumber());
		aSaleEO.setRegistrationDate(aExternalCronosSaleEO.getRegistrationDate());
		aSaleEO.setSalesDate(aExternalCronosSaleEO.getSalesDate());
		aSaleEO.setSalesCancellationDate(aExternalCronosSaleEO.getSalesCancellationDate());
		aSaleEO.setExpectedDeliveryDate(aExternalCronosSaleEO.getExpectedDeliveryDate());
		aSaleEO.setAnnouncedDeliveryDate(aExternalCronosSaleEO.getAnnouncedDeliveryDate());

		aSaleEO.setDealCreateDate(aExternalCronosSaleEO.getDealCreateDate());
		aSaleEO.setWarrantyValidSince(aExternalCronosSaleEO.getWarrantyValidSince());

		aSaleEO.setArcadActorCode(aExternalCronosSaleEO.getArcadActorCode());
		aSaleEO.setC1stCustomerIdent(aExternalCronosSaleEO.getC1stCustomerIdent());
		aSaleEO.setBusinessCustomerNumber(aExternalCronosSaleEO.getBusinessCustomerNumber());
		aSaleEO.setSalesmanIdent(aExternalCronosSaleEO.getSalesmanIdent());
		aSaleEO.setCountermark(aExternalCronosSaleEO.getCountermark());
		aSaleEO.setTenantType(aExternalCronosSaleEO.getTenantType());

		aSaleEO.setContactCompanyName(aExternalCronosSaleEO.getContactCompanyName());
		aSaleEO.setContactTva(aExternalCronosSaleEO.getContactTva());
		aSaleEO.setContactCustomer(contactSaleData.getCustomer());
		aSaleEO.setContactProtocol(contactSaleData.getProtocol());
		aSaleEO.setContactProtocolCarModel(contactSaleData.getProtocolCarModel());

		aSaleEO.setRContactCompanyName(aExternalCronosSaleEO.getRContactCompanyName());
		aSaleEO.setRContactTva(aExternalCronosSaleEO.getRContactTva());
		aSaleEO.setRContactCustomer(rContactSaleData.getCustomer());
		aSaleEO.setRContactProtocol(rContactSaleData.getProtocol());
		aSaleEO.setRContactProtocolCarModel(rContactSaleData.getProtocolCarModel());

		aSaleEO.setDirectCustomerRrdi(aExternalCronosSaleEO.getDirectCustomerRrdi());
		aSaleEO.setDirectCustomer(directSaleData.getCustomer());
		aSaleEO.setDirectProtocol(directSaleData.getProtocol());
		aSaleEO.setDirectProtocolCarModel(directSaleData.getProtocolCarModel());

		aSaleEO.setDirectLeaserCustomerRrdi(aExternalCronosSaleEO.getDirectLeaserCustomerRrdi());
		aSaleEO.setDirectLeaserCustomer(directLeaserSaleData.getCustomer());
		aSaleEO.setDirectLeaserProtocol(directLeaserSaleData.getProtocol());
		aSaleEO.setDirectLeaserProtocolCarModel(directLeaserSaleData.getProtocolCarModel());

		aSaleEO.setSubscriberDirectCustomerRrdi(aExternalCronosSaleEO.getSubscriberDirectCustomerRrdi());
		aSaleEO.setSubscriberDirectCustomer(subscriberDirectSaleData.getCustomer());
		aSaleEO.setSubscriberDirectProtocol(subscriberDirectSaleData.getProtocol());
		aSaleEO.setSubscriberDirectProtocolCarModel(subscriberDirectSaleData.getProtocolCarModel());

		aSaleEO.setEffectiveCustomer(effectiveCustomerEO);
		aSaleEO.setEffectiveLeaserCustomer(effectiveLeaserCustomerEO);

		aSaleEO.setEffectiveProtocol(effectiveProtocolEO);
		aSaleEO.setEffectiveProtocolCarModel(effectiveProtocolCarModelEO);

		boolean effectiveDeliveryDateChanged = updateValue(
				aExternalCronosSaleEO.getSalesDate(),
				aSaleEO.getEffectiveDeliveryDate(),
				aSaleEO::setEffectiveDeliveryDate,
				false);

		aSaleEO.setEffectiveCataloguePrice(aExternalCronosSaleEO.getNetPriceWithoutTaxes());
		aSaleEO.setEffectiveInvoiceAmount(aExternalCronosSaleEO.getPriceWithoutTaxes());

		boolean flushNeeded = false;
		if (aSaleEO.getSaleId() == null) {
			salesDAO.insertSale(aSaleEO);
			flushNeeded = aForceFlushAfterInsert;
		}

		insertOrUpdateSaleCarModelOptions(aSaleEO, saleCarModelOptionCronosCf5xList, saleCarModelOptionIsisEfftList);

		if ((effectiveDeliveryDateChanged || aForceBonusEvaluation) && aSaleEO.getEffectiveDeliveryDate() != null) {
			bonusPaymentProvider.evaluateSale(aSaleEO, aBonusSaleEvaluatorResolver, aForceBonusEvaluation);
		}

		if (flushNeeded) {
			salesDAO.flush();
		}
	}

	private void insertOrUpdateSaleCarModelOptions(
			BCcSaleEO aSaleEO,
			List<BCcCronosCf5xEO> aCronosCf5xList,
			List<BCcIsisEfftEO> aIsisEfftList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiSalesDAO salesDAO = daoManager.getSalesDAO();

		Map<String, BCcSaleCarModelOptionEO> saleCarModelOptionMap = aSaleEO.getSaleCarModelOptionCollection().stream()
				.collect(Collectors.toMap(
						e -> e.getExternalCarModelOption() != null ? e.getExternalCarModelOption().getCarModelOptionCode() : e.getCarModelOptionCode(),
						Function.identity()));

		if (aCronosCf5xList != null) {
			for (BCcCronosCf5xEO cronosCf5xEO : aCronosCf5xList) {

				BCcSaleCarModelOptionEO saleCarModelOptionEO = saleCarModelOptionMap.remove(cronosCf5xEO.getLcdvCode());

				if (saleCarModelOptionEO == null) {
					saleCarModelOptionEO = new BCcSaleCarModelOptionEO();
					saleCarModelOptionEO.setSale(aSaleEO);

					BCcExternalCarModelOptionEO externalCarModelOptionEO = carModelDAO.findExternalCarModelOption(
							aSaleEO.getMarketMandantId(),
							cronosCf5xEO.getLcdvCode());
					if (externalCarModelOptionEO != null) {
						saleCarModelOptionEO.setExternalCarModelOption(externalCarModelOptionEO);
						saleCarModelOptionEO.setCarModelOptionCode(null);
					}
					else {
						saleCarModelOptionEO.setExternalCarModelOption(null);
						saleCarModelOptionEO.setCarModelOptionCode(cronosCf5xEO.getLcdvCode());
					}
				}

				saleCarModelOptionEO.setCataloguePrice(cronosCf5xEO.getOriginalPriceWithoutVat());
				saleCarModelOptionEO.setCataloguePriceIncludingVat(cronosCf5xEO.getOriginalPriceWithVat());
				saleCarModelOptionEO.setInvoiceAmount(null);
				saleCarModelOptionEO.setInvoiceAmountIncludingVat(null);
				saleCarModelOptionEO.setDiscount(cronosCf5xEO.getDiscountPercentage());
				saleCarModelOptionEO.setDiscountAmount(cronosCf5xEO.getDiscountAmountWithoutVat());
				saleCarModelOptionEO.setDiscountAmountIncludingVat(cronosCf5xEO.getDiscountAmountWithVat());

				if (saleCarModelOptionEO.getSaleCarModelOptionId() == null) {
					salesDAO.insertSaleCarModelOption(saleCarModelOptionEO);
				}

			}
		}

		if (aIsisEfftList != null) {
			for (BCcIsisEfftEO isisEfftEO : aIsisEfftList) {

				BCcSaleCarModelOptionEO saleCarModelOptionEO = saleCarModelOptionMap.remove(isisEfftEO.getCeElementCode());

				if (saleCarModelOptionEO == null) {
					saleCarModelOptionEO = new BCcSaleCarModelOptionEO();
					saleCarModelOptionEO.setSale(aSaleEO);

					BCcExternalCarModelOptionEO externalCarModelOptionEO = carModelDAO.findExternalCarModelOption(
							aSaleEO.getMarketMandantId(),
							isisEfftEO.getCeElementCode());
					if (externalCarModelOptionEO != null) {
						saleCarModelOptionEO.setExternalCarModelOption(externalCarModelOptionEO);
						saleCarModelOptionEO.setCarModelOptionCode(null);
					}
					else {
						saleCarModelOptionEO.setExternalCarModelOption(null);
						saleCarModelOptionEO.setCarModelOptionCode(isisEfftEO.getCeElementCode());
					}
				}

				saleCarModelOptionEO.setCataloguePrice(isisEfftEO.getCeBtCatalogAmount());
				saleCarModelOptionEO.setCataloguePriceIncludingVat(null);
				saleCarModelOptionEO.setInvoiceAmount(isisEfftEO.getCeBtAmount());
				saleCarModelOptionEO.setInvoiceAmountIncludingVat(null);
				saleCarModelOptionEO.setDiscount(isisEfftEO.getCeDiscountPercentage());
				saleCarModelOptionEO.setDiscountAmount(isisEfftEO.getCeDiscountAmount());
				saleCarModelOptionEO.setDiscountAmountIncludingVat(null);

				if (saleCarModelOptionEO.getSaleCarModelOptionId() == null) {
					salesDAO.insertSaleCarModelOption(saleCarModelOptionEO);
				}

			}
		}

		saleCarModelOptionMap.forEach((key, e) -> salesDAO.deleteSaleCarModelOption(e));
	}

	private BCnSalesType resolveSalesType(String aSalesTypeCode) {
		BCnSalesType salesType = BCnSalesType.findItem(aSalesTypeCode);
		return salesType;
	}

	private BCcSaleData resolveSalesData(
			BCcMarketMandantEO aMarketMandantEO,
			BCnSalesType aSalesType,
			String aCustomerRrdi,
			String aCustomerNationalIdent,
			BCcProtocolEO aDirectProtocolEO,
			Date aOrderDate,
			List<BCcDataId> aPromoCodeIdList,
			String aCarModelVersionCode,
			BCiSalesUpdateDataResolver aSalesUpdateDataResolver) {

		if (aCustomerRrdi != null && aCustomerNationalIdent != null) {
			throw new IllegalArgumentException("Only one customer ident can be not null!");
		}

		BCiDaoManager daoManager = getDaoManager();

		BCcCustomerEO customerEO;
		if (aCustomerRrdi != null) {
			customerEO = aSalesUpdateDataResolver.resolveCustomer(aMarketMandantEO.getMarketMandantId(), aCustomerRrdi, aOrderDate);
		}
		else if (aCustomerNationalIdent != null) {
			String customerNationalIdent = customerHelper.normalizeCustomerNationalIdent(aCustomerNationalIdent);
			customerEO = aSalesUpdateDataResolver.resolveCustomer(aMarketMandantEO.getMarketId(), customerNationalIdent);
		}
		else {
			customerEO = null;
		}

		if (customerEO == null || aOrderDate == null || aPromoCodeIdList == null || aPromoCodeIdList.isEmpty()) {
			return new BCcSaleData(customerEO, null, null);
		}

		BCcProtocolEO protocolEO;
		if (BCnSalesType.DIRECT.equals(aSalesType)) {
			if (aDirectProtocolEO != null && BCsObjectUtils.objectsEqual(customerEO, aDirectProtocolEO.getCustomer())
					&& BCsCommonUtils.resolveIsInDateRange(
					BCcDateRange.of(aDirectProtocolEO.getValidSince(), aDirectProtocolEO.getValidUntil()),
					aOrderDate)) {
				protocolEO = aDirectProtocolEO;
			}
			else {
				protocolEO = null;
			}
		}
		else {
			BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
			List<BCcProtocolEO> protocolList = protocolDAO.getProtocolList(
					null,
					aMarketMandantEO.getMarketMandantId(),
					null,
					customerEO.getCustomerId(),
					null,
					true,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					BCcDateRange.of(null, aOrderDate),
					BCcDateRange.of(aOrderDate, null),
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					aPromoCodeIdList,
					null,
					null,
					null,
					null,
					null,
					BCnProtocolState.getValidStates());
			if (protocolList.isEmpty()) {
				protocolEO = null;
			}
			else if (protocolList.size() == 1) {
				protocolEO = protocolList.get(0);
			}
			else {
				protocolEO = aPromoCodeIdList.stream().map(promoCodeId -> resolveProtocol(
						promoCodeId,
						protocolList)).filter(Objects::nonNull).findFirst().orElse(null);
			}
		}

		if (protocolEO == null || aCarModelVersionCode == null) {
			return new BCcSaleData(customerEO, protocolEO, null);
		}

		BCcProtocolCarModelEO protocolCarModelEO = resolveProtocolCarModel(
				protocolEO,
				aOrderDate,
				aCarModelVersionCode,
				aSalesUpdateDataResolver);
		return new BCcSaleData(customerEO, protocolEO, protocolCarModelEO);
	}

	private BCcProtocolEO resolveProtocol(BCcDataId aPromoCodeId, List<BCcProtocolEO> aProtocolList) {
		List<BCcProtocolEO> protocolList = aProtocolList.stream().filter(e -> e.getProtocolPromoCodeCollection().stream().anyMatch(
				aProtocolPromoCodeEO -> BCsObjectUtils.objectsEqual(
						aProtocolPromoCodeEO.getPromoCode().getPromoCodeId(),
						aPromoCodeId))).collect(Collectors.toList());
		if (protocolList.size() == 1) {
			return protocolList.get(0);
		}
		return null;
	}

	private List<BCcDataId> resolvePromoCodeList(
			BCcDataId aMarketMandantId,
			String aPromoCode1,
			String aPromoCode2,
			Date aReferenceDate,
			BCiSalesUpdateDataResolver aSalesUpdateDataResolver) {

		if (aReferenceDate == null) {
			return Collections.emptyList();
		}

		List<BCcDataId> promoCodeList = new ArrayList<>();
		if (StringUtils.isNotEmpty(aPromoCode1)) {
			BCcPromoCodeEO promoCodeEO = aSalesUpdateDataResolver.resolvePromoCode(aMarketMandantId, aPromoCode1, aReferenceDate);
			if (promoCodeEO != null) {
				promoCodeList.add(promoCodeEO.getPromoCodeId());
			}
		}
		if (StringUtils.isNotEmpty(aPromoCode2)) {
			BCcPromoCodeEO promoCodeEO = aSalesUpdateDataResolver.resolvePromoCode(aMarketMandantId, aPromoCode2, aReferenceDate);
			if (promoCodeEO != null) {
				promoCodeList.add(promoCodeEO.getPromoCodeId());
			}
		}

		return promoCodeList;
	}

	private BCcProtocolCarModelEO resolveProtocolCarModel(
			BCcProtocolEO aProtocolEO,
			Date aReferenceDate,
			String aCarModelVersionCode,
			BCiSalesUpdateDataResolver aSalesUpdateDataResolver) {

		if (aProtocolEO == null || aReferenceDate == null || aCarModelVersionCode == null) {
			return null;
		}

		BCcProtocolCarModelEO protocolCarModelEO = aSalesUpdateDataResolver.resolveProtocolCarModel(
				aProtocolEO.getProtocolId(),
				aCarModelVersionCode,
				aReferenceDate);
		return protocolCarModelEO;
	}

	private static final class BCcSaleData {

		private final BCcCustomerEO customer;
		private final BCcProtocolEO protocol;
		private final BCcProtocolCarModelEO protocolCarModel;

		private BCcSaleData(
				BCcCustomerEO aCustomerEO,
				BCcProtocolEO aProtocolEO,
				BCcProtocolCarModelEO aProtocolCarModelEO) {
			customer = aCustomerEO;
			protocol = aProtocolEO;
			protocolCarModel = aProtocolCarModelEO;
		}

		public BCcCustomerEO getCustomer() {
			return customer;
		}

		public BCcProtocolEO getProtocol() {
			return protocol;
		}

		public BCcProtocolCarModelEO getProtocolCarModel() {
			return protocolCarModel;
		}
	}

}
