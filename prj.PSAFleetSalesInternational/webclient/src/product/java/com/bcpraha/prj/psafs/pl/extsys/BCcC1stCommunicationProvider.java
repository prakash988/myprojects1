package com.bcpraha.prj.psafs.pl.extsys;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.lib.customer.psa.ws.c1st.BCiC1stErrorDetail;
import com.bcpraha.lib.customer.psa.ws.c1st.BCiC1stFailure;
import com.bcpraha.lib.customer.psa.ws.c1st.BCxC1stCommunicationException;
import com.bcpraha.lib.customer.psa.ws.c1st.BCxC1stEntityException;
import com.bcpraha.lib.customer.psa.ws.c1st.BCxC1stRecordNotFoundException;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.BCiC1stCustomerClientBusinessFacade;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.b2b.output.BCiC1stB2bCustomerDataOTO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.common.BCiC1stCommonAddressDataTO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.common.input.BCcgdC1stCommonCustomerDataITO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.common.input.BCcgdC1stCommonRequestDataITO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.common.input.BCiC1stCommonCustomerDataITO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.common.input.BCiC1stCommonRequestDataITO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.common.input.BCigdC1stCommonCustomerDataITO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.common.input.BCigdC1stCommonRequestDataITO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.common.output.BCiC1stCommonCustomerContactPersonOTO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.update.input.BCcgdC1stCustomerUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.update.input.BCcgdC1stProtocolUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.update.input.BCiC1stCustomerUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.update.input.BCiC1stProtocolUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.update.input.BCigdC1stCustomerUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.update.input.BCigdC1stProtocolUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.c1st.customer.update.output.BCiC1stProtocolUpdateResponseTO;
import com.bcpraha.lib.customer.psa.ws.common.BCcgdStellantisBrandDataTO;
import com.bcpraha.lib.customer.psa.ws.common.BCiStellantisBrandDataTO;
import com.bcpraha.lib.customer.psa.ws.data.BCnPmsCustomerCareType;
import com.bcpraha.lib.customer.psa.ws.data.BCnPmsCustomerLeaserType;
import com.bcpraha.lib.customer.psa.ws.data.BCnPmsCustomerRelationType;
import com.bcpraha.lib.customer.psa.ws.data.BCnPmsProtocolBehavior;
import com.bcpraha.lib.customer.psa.ws.data.BCnPmsProtocolLevel;
import com.bcpraha.lib.customer.psa.ws.data.BCnPmsProtocolRequestType;
import com.bcpraha.lib.customer.psa.ws.data.BCnPmsProtocolSalesType;
import com.bcpraha.lib.customer.psa.ws.data.BCnPmsProtocolState;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdC1stProtocolUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdC1stRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdC1stUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdExternalC1stCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCcgdExternalC1stCustomerPersonDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stCommonUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stCustomerRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stCustomerUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stProtocolUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stProtocolUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiExternalC1stCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiExternalC1stCustomerPersonDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCigdC1stProtocolUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCigdC1stRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCigdC1stUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCigdExternalC1stCustomerDataOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCnExternalC1stError;
import com.bcpraha.prj.psafs.cml.c1st.BCiC1stCommunicationProvider;

/**
 * <p>
 * Title: {@link BCcC1stCommunicationProvider}
 * </p>
 * <p>
 * Description: The C1st customer data provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.01.2021 18:09
 */
public class BCcC1stCommunicationProvider implements BCiC1stCommunicationProvider {

	private final Logger log = LoggerFactory.getLogger(BCcC1stCommunicationProvider.class);

	@Autowired
	private BCiC1stCustomerClientBusinessFacade customerClientBusinessFacade;

	@Override
	public BCiC1stRequestResultOTO<BCiExternalC1stCustomerDataOTO> getCustomerData(BCiC1stCustomerRequestITO aRequestITO) {

		BCiC1stB2bCustomerDataOTO[] b2bCustomerDataOTO = null;
		Throwable exception = null;
		BCnExternalC1stError error = null;
		try {
			b2bCustomerDataOTO = customerClientBusinessFacade.resolveB2bCustomerData(resolveCustomerRequestData(aRequestITO));
		}
		catch (BCxC1stEntityException aException) {
			exception = aException;
			if (aException instanceof BCxC1stRecordNotFoundException) {
				error = BCnExternalC1stError.RECORD_NOT_FOUND;
			}
			else {
				error = BCnExternalC1stError.ENTITY_EXCEPTION;
			}
		}
		catch (BCxC1stCommunicationException aException) {
			exception = aException;
			error = resolveC1stError(aException);
		}
		catch (Throwable aException) {
			exception = aException;
			error = BCnExternalC1stError.UNKNOWN;
		}

		if (exception != null) {
			log.error("C1st communication error [" + error + "]:", exception);
			return fillC1stRequestResult(new BCcgdC1stRequestResultOTO<>(), null, exception, error);
		}

		BCiExternalC1stCustomerDataOTO externalC1stCustomerDataOTO = resolveExternalC1stCustomerDataOTO(
				b2bCustomerDataOTO,
				aRequestITO.getExternalCustomerIdent());
		if (externalC1stCustomerDataOTO == null) {
			return fillC1stRequestResult(new BCcgdC1stRequestResultOTO<>(), null, null, BCnExternalC1stError.RECORD_NOT_FOUND);
		}

		return fillC1stRequestResult(new BCcgdC1stRequestResultOTO<>(), externalC1stCustomerDataOTO, null, null);
	}

	private BCiC1stCommonCustomerDataITO resolveCustomerRequestData(BCiC1stCustomerRequestITO aRequestITO) {

		BCnStellantisBrand psaBrand = BCnStellantisBrand.findByCode(aRequestITO.getBrandCode());

		BCigdC1stCommonCustomerDataITO c1stCommonCustomerDataITO = new BCcgdC1stCommonCustomerDataITO();
		c1stCommonCustomerDataITO.setBrand(psaBrand);
		c1stCommonCustomerDataITO.setC1stCustomerAccountIds(new String[] { aRequestITO.getExternalCustomerIdent() });
		c1stCommonCustomerDataITO.setUserIdent(aRequestITO.getUserIdent());
		c1stCommonCustomerDataITO.setCountryIso2Code(aRequestITO.getCountryIso2Code());

		return c1stCommonCustomerDataITO;

	}

	private BCiExternalC1stCustomerDataOTO resolveExternalC1stCustomerDataOTO(
			BCiC1stB2bCustomerDataOTO[] aCustomerDataArray,
			String aCustomerCode) {

		if (aCustomerDataArray == null || aCustomerDataArray.length < 1) {
			return null;
		}

		BCiC1stB2bCustomerDataOTO customerDataOTO = Stream.of(aCustomerDataArray)
				.filter(e -> BCsObjectUtils.objectsEqual(e.getC1stCustomerId(), aCustomerCode))
				.findFirst()
				.orElse(null);
		if (customerDataOTO == null) {
			return null;
		}

		List<BCiExternalC1stCustomerPersonDataOTO> customerPersonList = resolveCustomerPersonList(customerDataOTO.getContactPersons());
		BCiC1stCommonAddressDataTO billingAddressTO = customerDataOTO.getBillingAddress();

		BCigdExternalC1stCustomerDataOTO externalC1stCustomerDataOTO = new BCcgdExternalC1stCustomerDataOTO();
		externalC1stCustomerDataOTO.setExternalCustomerIdent(customerDataOTO.getC1stCustomerId());
		externalC1stCustomerDataOTO.setMarketCode(customerDataOTO.getCustomerCountry());
		externalC1stCustomerDataOTO.setCustomerNationalIdent(customerDataOTO.getCustomerTechNonUniqueFiscalId());
		externalC1stCustomerDataOTO.setCustomerVatIdent(customerDataOTO.getCustomerTechVatId());
		externalC1stCustomerDataOTO.setCustomerLegalName(customerDataOTO.getCustomerName());
		externalC1stCustomerDataOTO.setCustomerCommercialName(customerDataOTO.getCustomerCorporateName());
		externalC1stCustomerDataOTO.setWww(customerDataOTO.getCustomerWebsiteUrl());
		externalC1stCustomerDataOTO.setEmail(customerDataOTO.getCustomerEmail());
		externalC1stCustomerDataOTO.setPhone(customerDataOTO.getCustomerPhone());
		externalC1stCustomerDataOTO.setFax(customerDataOTO.getCustomerFax());

		externalC1stCustomerDataOTO.setCity(billingAddressTO != null ? billingAddressTO.getCity() : null);
		externalC1stCustomerDataOTO.setStreetAndNumber(billingAddressTO != null ? billingAddressTO.getStreetAndNumber() : null);
		externalC1stCustomerDataOTO.setZip(billingAddressTO != null ? billingAddressTO.getZipCode() : null);
		externalC1stCustomerDataOTO.setProvince(billingAddressTO != null ? billingAddressTO.getProvince() : null);
		externalC1stCustomerDataOTO.setCountryIso2Code(billingAddressTO != null ? billingAddressTO.getCountry() : null);
		externalC1stCustomerDataOTO.setCustomerPersonList(customerPersonList);

		return externalC1stCustomerDataOTO;
	}

	private List<BCiExternalC1stCustomerPersonDataOTO> resolveCustomerPersonList(List<BCiC1stCommonCustomerContactPersonOTO> aContactPersons) {
		if (aContactPersons == null) {
			return Collections.emptyList();
		}
		List<BCiExternalC1stCustomerPersonDataOTO> customerPersonList = aContactPersons.stream().map(e -> {

			BCcgdExternalC1stCustomerPersonDataOTO customerPersonDataOTO = new BCcgdExternalC1stCustomerPersonDataOTO();
			customerPersonDataOTO.setExternalPersonIdent(e.getC1stContactPersonId());
			customerPersonDataOTO.setSalutation(e.getSalutation());
			customerPersonDataOTO.setTitle(e.getTitle());
			customerPersonDataOTO.setFirstName(e.getFirstName());
			customerPersonDataOTO.setLastName(e.getLastName());
			customerPersonDataOTO.setMobile(e.getMobileBusinessPhone());
			customerPersonDataOTO.setPrivatePhone(e.getMobilePersonalPhone());
			customerPersonDataOTO.setBusinessPhone(e.getGeneralPurposePhone());
			customerPersonDataOTO.setEmail(e.getBusinessEmail());
			customerPersonDataOTO.setJobName(e.getPosition());
			customerPersonDataOTO.setActive(e.isActive());
			customerPersonDataOTO.setMain(e.isMainContactPersonOfCustomerAccount());

			BCiC1stCommonAddressDataTO mailingAddress = e.getMailingAddress();

			customerPersonDataOTO.setStreetAndNumber(mailingAddress != null ? mailingAddress.getStreetAndNumber() : null);
			customerPersonDataOTO.setCity(mailingAddress != null ? mailingAddress.getCity() : null);
			customerPersonDataOTO.setZip(mailingAddress != null ? mailingAddress.getZipCode() : null);
			customerPersonDataOTO.setProvince(mailingAddress != null ? mailingAddress.getProvince() : null);
			customerPersonDataOTO.setCountryIso2Code(mailingAddress != null ? mailingAddress.getCountry() : null);

			return customerPersonDataOTO;
		}).collect(Collectors.toList());

		return customerPersonList;
	}

	private <T extends BCiOutputDataObject> BCiC1stRequestResultOTO<T> fillC1stRequestResult(
			BCigdC1stRequestResultOTO<T> aRequestResultOTO,
			T aData,
			Throwable aException,
			BCnExternalC1stError aError) {

		aRequestResultOTO.setData(aData);
		aRequestResultOTO.setError(aError);
		aRequestResultOTO.setErrorMessage(aException != null ? aException.getMessage() : null);

		return aRequestResultOTO;
	}

	@Override
	public BCiC1stUpdateRequestResultOTO updateCustomer(BCiC1stCustomerUpdateRequestITO aC1stCustomerUpdateRequestITO) {

		Throwable exception = null;
		BCnExternalC1stError error = null;
		try {
			customerClientBusinessFacade.updateCustomer(
					resolveCustomerUpdateRequestData(aC1stCustomerUpdateRequestITO),
					resolveCommonUpdateRequestData(aC1stCustomerUpdateRequestITO));
		}
		catch (BCxC1stCommunicationException aException) {
			exception = aException;
			error = resolveC1stError(aException);
		}
		catch (Throwable aException) {
			exception = aException;
			error = BCnExternalC1stError.UNKNOWN;
		}

		if (exception != null) {
			log.error("C1st communication error [" + error + "]:", exception);
			return fillC1stUpdateRequestResult(new BCcgdC1stUpdateRequestResultOTO(), exception, error);
		}

		return fillC1stUpdateRequestResult(new BCcgdC1stUpdateRequestResultOTO(), null, null);
	}

	@Override
	public BCiC1stProtocolUpdateRequestResultOTO updateProtocol(BCiC1stProtocolUpdateRequestITO aC1stProtocolUpdateRequestITO) {

		BCiC1stProtocolUpdateResponseTO c1stProtocolUpdateResponseTO = null;
		Throwable exception = null;
		BCnExternalC1stError error = null;
		try {
			c1stProtocolUpdateResponseTO = customerClientBusinessFacade.updateProtocol(
					resolveProtocolUpdateRequestData(aC1stProtocolUpdateRequestITO),
					resolveCommonUpdateRequestData(aC1stProtocolUpdateRequestITO));
		}
		catch (BCxC1stCommunicationException aException) {
			exception = aException;
			error = resolveC1stError(aException);
		}
		catch (Throwable aException) {
			exception = aException;
			error = BCnExternalC1stError.UNKNOWN;
		}
		if (exception != null) {
			log.error("C1st communication error [" + error + "]:", exception);
			return fillC1stProtocolUpdateRequestResult(new BCcgdC1stProtocolUpdateRequestResultOTO(), null, exception, error);
		}

		return fillC1stProtocolUpdateRequestResult(new BCcgdC1stProtocolUpdateRequestResultOTO(), c1stProtocolUpdateResponseTO, null, null);
	}

	private BCiC1stProtocolUpdateRequestResultOTO fillC1stProtocolUpdateRequestResult(
			BCigdC1stProtocolUpdateRequestResultOTO aRequestResultOTO,
			BCiC1stProtocolUpdateResponseTO aC1stProtocolUpdateResponseTO,
			Throwable aException,
			BCnExternalC1stError aError) {

		fillC1stUpdateRequestResult(
				aRequestResultOTO,
				aException,
				aError);

		aRequestResultOTO.setC1stProtocolId(aC1stProtocolUpdateResponseTO == null ? null : aC1stProtocolUpdateResponseTO.getC1stProtocolId());

		return aRequestResultOTO;
	}

	private BCiC1stUpdateRequestResultOTO fillC1stUpdateRequestResult(
			BCigdC1stUpdateRequestResultOTO aRequestResultOTO,
			Throwable aException,
			BCnExternalC1stError aError) {

		aRequestResultOTO.setError(aError);
		aRequestResultOTO.setErrorMessage(aException != null ? aException.getMessage() : null);

		return aRequestResultOTO;
	}

	private BCiC1stProtocolUpdateRequestTO resolveProtocolUpdateRequestData(BCiC1stProtocolUpdateRequestITO aRequestITO) {

		BCigdC1stProtocolUpdateRequestTO c1stProtocolUpdateRequestITO = new BCcgdC1stProtocolUpdateRequestTO();
		c1stProtocolUpdateRequestITO.setProtocolBrandCode(aRequestITO.getMandantCode());
		c1stProtocolUpdateRequestITO.setPmsProtocolPortfolioData(aRequestITO.getProtocolPortfolioData());
		c1stProtocolUpdateRequestITO.setPmsProtocolPortfolioOwner(aRequestITO.getProtocolPortfolioOwner());
		c1stProtocolUpdateRequestITO.setPmsProtocolValidSince(aRequestITO.getProtocolValidSince()
				.toInstant()
				.atZone(BCsLocaleContextHolder.getTimeZone().toZoneId())
				.toLocalDate());
		c1stProtocolUpdateRequestITO.setPmsProtocolValidUntil(aRequestITO.getProtocolValidUntil()
				.toInstant()
				.atZone(BCsLocaleContextHolder.getTimeZone().toZoneId())
				.toLocalDate());
		c1stProtocolUpdateRequestITO.setPmsProtocolState(resolvePmsProtocolState(aRequestITO.getProtocolState()));
		c1stProtocolUpdateRequestITO.setProtocolMarketCode(aRequestITO.getMarketCode());
		c1stProtocolUpdateRequestITO.setC1stProtocolId(aRequestITO.getC1stProtocolCode());
		c1stProtocolUpdateRequestITO.setPmsProtocolId(aRequestITO.getProtocolCode());
		c1stProtocolUpdateRequestITO.setC1stCustomerAccountId(aRequestITO.getC1stCustomerCode());
		c1stProtocolUpdateRequestITO.setPmsProtocolTypeName(aRequestITO.getProtocolTypeName());
		c1stProtocolUpdateRequestITO.setPmsProtocolPromoCodes(aRequestITO.getProtocolPromoCodeList().toArray(new String[0]));
		c1stProtocolUpdateRequestITO.setPmsProtocolSalesType(resolvePmsProtocolSalesType(aRequestITO.getProtocolSalesType()));
		c1stProtocolUpdateRequestITO.setPmsProtocolBehavior(resolvePmsProtocolBehavior(aRequestITO.getProtocolBehavior()));
		c1stProtocolUpdateRequestITO.setPmsProtocolAccessibleByDealerRrdiCodes(aRequestITO.getProtocolAccessibleByDealerRrdiCodeList().toArray(
				new String[0]));
		c1stProtocolUpdateRequestITO.setC1stOpportunityId(aRequestITO.getC1stOpportunityCode());
		c1stProtocolUpdateRequestITO.setPmsProtocolStateChangedOn(aRequestITO.getProtocolStateChangedAt()
				.toInstant()
				.atZone(BCsLocaleContextHolder.getTimeZone().toZoneId())
				.toLocalDate());
		c1stProtocolUpdateRequestITO.setPmsProtocolComment__Clob(aRequestITO.getProtocolComment());
		c1stProtocolUpdateRequestITO.setPmsProtocolCreatedBy(aRequestITO.getProtocolCreatedBy());
		c1stProtocolUpdateRequestITO.setPmsProtocolChangedBy(aRequestITO.getProtocolChangedBy());
		c1stProtocolUpdateRequestITO.setPmsProtocolRequestId(aRequestITO.getProtocolRequestCode());
		c1stProtocolUpdateRequestITO.setPmsProtocolRequestType(resolvePmsProtocolRequestType(aRequestITO.getProtocolRequestType()));
		c1stProtocolUpdateRequestITO.setPmsOpportunityDealerRrdiCode(aRequestITO.getOpportunityDealerRrdiCode());
		c1stProtocolUpdateRequestITO.setPmsProtocolRequestDealerRrdiCode(aRequestITO.getProtocolRequestDealerRrdiCode());
		c1stProtocolUpdateRequestITO.setPmsProtocolAllActiveDiscountLineCarCount(aRequestITO.getProtocolAllActiveDiscountLineCarCount());
		c1stProtocolUpdateRequestITO.setPmsProtocolLevel(resolvePmsProtocolLevel(aRequestITO.getProtocolLevel()));

		return c1stProtocolUpdateRequestITO;
	}

	private BCiC1stCustomerUpdateRequestTO resolveCustomerUpdateRequestData(BCiC1stCustomerUpdateRequestITO aRequestITO) {

		BCigdC1stCustomerUpdateRequestTO c1stCustomerUpdateRequestITO = new BCcgdC1stCustomerUpdateRequestTO();
		c1stCustomerUpdateRequestITO.setCustomerMarketCode(aRequestITO.getMarketCode());
		c1stCustomerUpdateRequestITO.setPmsCustomerId(aRequestITO.getCustomerCode());
		c1stCustomerUpdateRequestITO.setCustomerNationalIdent(aRequestITO.getCustomerNationalIdent());
		c1stCustomerUpdateRequestITO.setCustomerLegalName(aRequestITO.getCustomerLegalName());
		c1stCustomerUpdateRequestITO.setCustomerCommercialName(aRequestITO.getCustomerCommercialName());

		c1stCustomerUpdateRequestITO.setPmsBrandLastProtocolRemainingDays(resolvePmsBrandDataMap(aRequestITO.getBrandLastProtocolRemainingDays()));
		c1stCustomerUpdateRequestITO.setCustomerBrandRrdiCodes(resolvePmsBrandDataMap(aRequestITO.getCustomerBrandRrdiCodes()));

		c1stCustomerUpdateRequestITO.setPmsNationalTurnover(BCsCommonUtils.coalesce(
				aRequestITO.getNationalTurnover(),
				0).intValue()); /* HPTASK vojtech.foret 05.10.2022 10:14  */
		c1stCustomerUpdateRequestITO.setPmsCustomerPortfolioData(aRequestITO.getCustomerPortfolioData());
		c1stCustomerUpdateRequestITO.setPmsSlaveCustomerIds(aRequestITO.getSlaveCustomerCodeList().toArray(new String[0]));
		c1stCustomerUpdateRequestITO.setPmsCustomerRelationType(resolvePmsCustomerRelationType(aRequestITO.getCustomerRelationType()));
		c1stCustomerUpdateRequestITO.setPmsCustomerBusinessType(aRequestITO.getCustomerBusinessType());
		c1stCustomerUpdateRequestITO.setPmsCustomerPortfolioName(aRequestITO.getCustomerPortfolioName());
		c1stCustomerUpdateRequestITO.setC1stCustomerAccountId(aRequestITO.getC1stCustomerCode());
		c1stCustomerUpdateRequestITO.setPmsCustomerLeaserType(resolvePmsCustomerLeaserType(aRequestITO.getCustomerLeaserType()));
		c1stCustomerUpdateRequestITO.setPmsIsLeaser(aRequestITO.isLeaser());
		c1stCustomerUpdateRequestITO.setPmsCustomerCareType(resolvePmsCustomerCareType(aRequestITO.getCustomerCareType()));
		c1stCustomerUpdateRequestITO.setPmsMasterCustomerId(aRequestITO.getMasterCustomerCode());

		return c1stCustomerUpdateRequestITO;
	}

	private <T> Map<BCnStellantisBrand, BCiStellantisBrandDataTO<T>> resolvePmsBrandDataMap(Map<BCnMandant, T> aDataMap) {
		Map<BCnStellantisBrand, BCiStellantisBrandDataTO<T>> ret = new HashMap<>();
		aDataMap.forEach((k, v) -> {
			BCnStellantisBrand stellantisBrand = resolveStellantisPsaBrand(k);
			ret.put(stellantisBrand, createStellantisBrandDataTO(stellantisBrand, v));
		});
		return ret;
	}

	private <T> BCiStellantisBrandDataTO<T> createStellantisBrandDataTO(BCnStellantisBrand aStellantisBrand, T aData) {
		BCcgdStellantisBrandDataTO<T> stellantisBrandDataTO = new BCcgdStellantisBrandDataTO<>();

		stellantisBrandDataTO.setBrand(aStellantisBrand);
		stellantisBrandDataTO.setBrandData(aData);

		return stellantisBrandDataTO;
	}

	private BCiC1stCommonRequestDataITO resolveCommonUpdateRequestData(BCiC1stCommonUpdateRequestITO aRequestITO) {

		BCigdC1stCommonRequestDataITO c1stCommonRequestDataITO = new BCcgdC1stCommonRequestDataITO();
		c1stCommonRequestDataITO.setCountryIso2Code(aRequestITO.getCountryCode());
		c1stCommonRequestDataITO.setUserIdent(aRequestITO.getUserIdent());
		c1stCommonRequestDataITO.setBrand(resolveStellantisPsaBrand(aRequestITO.getMandant()));

		return c1stCommonRequestDataITO;
	}

	private BCnPmsCustomerCareType resolvePmsCustomerCareType(BCnCustomerCareType aCustomerCareType) {
		if (aCustomerCareType == null) {
			return null;
		}
		switch (aCustomerCareType) {
		case DEALER:
			return BCnPmsCustomerCareType.DEALER;
		case KEY_ACCOUNT_MANAGER:
			return BCnPmsCustomerCareType.KEY_ACCOUNT_MANAGER;
		default:
			throw new IllegalStateException("Unexpected value: " + aCustomerCareType);
		}
	}

	private BCnPmsCustomerLeaserType resolvePmsCustomerLeaserType(BCnCustomerLeaserType aCustomerLeaserType) {
		if (aCustomerLeaserType == null) {
			return null;
		}
		switch (aCustomerLeaserType) {
		case CAPTIVE:
			return BCnPmsCustomerLeaserType.CAPTIVE;
		case EXTERNAL:
			return BCnPmsCustomerLeaserType.EXTERNAL;
		default:
			throw new IllegalStateException("Unexpected value: " + aCustomerLeaserType);
		}
	}

	private BCnPmsCustomerRelationType resolvePmsCustomerRelationType(BCnCustomerRelationType aCustomerRelationType) {
		if (aCustomerRelationType == null) {
			return null;
		}
		switch (aCustomerRelationType) {
		case NONE:
			return BCnPmsCustomerRelationType.NONE;
		case MASTER:
			return BCnPmsCustomerRelationType.MASTER;
		case SLAVE:
			return BCnPmsCustomerRelationType.SLAVE;
		default:
			throw new IllegalStateException("Unexpected value: " + aCustomerRelationType);
		}
	}


	private BCnStellantisBrand resolveStellantisPsaBrand(BCnMandant aMandant) {
		if (aMandant == null) {
			return null;
		}
		switch (aMandant) {
		case PEUGEOT:
			return BCnStellantisBrand.PEUGEOT;
		case CITROEN:
			return BCnStellantisBrand.CITROEN;
		case OPEL:
		case VAUXHALL:
			return BCnStellantisBrand.OPEL_VAUXHALL;
		case DS:
			return BCnStellantisBrand.DS;
		case FIAT:
			return BCnStellantisBrand.FIAT;
		case FIAT_PRO:
			return BCnStellantisBrand.FIAT_PROFESSIONAL;
		case ABARTH:
			return BCnStellantisBrand.ABARTH;
		case JEEP:
			return BCnStellantisBrand.JEEP;
		case ALFA_ROMEO:
			return BCnStellantisBrand.ALFA_ROMEO;
		case LANCIA:
			return BCnStellantisBrand.LANCIA;
		default:
			throw new IllegalStateException("Unexpected value: " + aMandant);
		}
	}

	private BCnPmsProtocolLevel resolvePmsProtocolLevel(BCnProtocolLevel aProtocolLevel) {
		if (aProtocolLevel == null) {
			return null;
		}
		switch (aProtocolLevel) {
		case NATIONAL:
			return BCnPmsProtocolLevel.NATIONAL;
		case LOCAL:
			return BCnPmsProtocolLevel.LOCAL;
		case DELEGATION_GRID:
			return BCnPmsProtocolLevel.DELEGATION_GRID;
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolLevel);
		}
	}

	private BCnPmsProtocolState resolvePmsProtocolState(BCnProtocolState aProtocolState) {
		if (aProtocolState == null) {
			return null;
		}
		switch (aProtocolState) {
		case CREATING:
			return BCnPmsProtocolState.CREATING;
		case IN_PROCESS:
			return BCnPmsProtocolState.IN_PROCESS;
		case WAITING_FOR_FINANCE:
			return BCnPmsProtocolState.WAITING_FOR_FINANCE;
		case WAITING_FOR_CUSTOMER:
			return BCnPmsProtocolState.WAITING_FOR_CUSTOMER;
		case RELEASED:
			return BCnPmsProtocolState.RELEASED;
		case ACTIVE:
			return BCnPmsProtocolState.ACTIVE;
		case EXPIRED:
			return BCnPmsProtocolState.EXPIRED;
		case REFUSED:
			return BCnPmsProtocolState.REFUSED;
		case CANCELED:
			return BCnPmsProtocolState.CANCELED;
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolState);
		}
	}

	private BCnPmsProtocolBehavior resolvePmsProtocolBehavior(BCnProtocolBehavior aProtocolBehavior) {
		if (aProtocolBehavior == null) {
			return null;
		}
		switch (aProtocolBehavior) {
		case STANDARD:
			return BCnPmsProtocolBehavior.STANDARD;
		case TENDER:
			return BCnPmsProtocolBehavior.TENDER;
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolBehavior);
		}
	}

	private BCnPmsProtocolSalesType resolvePmsProtocolSalesType(BCnProtocolSalesType aProtocolSalesType) {
		if (aProtocolSalesType == null) {
			return null;
		}
		switch (aProtocolSalesType) {
		case DIRECT:
			return BCnPmsProtocolSalesType.DIRECT;
		case INDIRECT:
			return BCnPmsProtocolSalesType.INDIRECT;
		case CENTRALIZED:
			return BCnPmsProtocolSalesType.CENTRALIZED;
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolSalesType);
		}
	}

	private BCnPmsProtocolRequestType resolvePmsProtocolRequestType(BCnProtocolRequestType aProtocolRequestType) {
		if (aProtocolRequestType == null) {
			return null;
		}
		switch (aProtocolRequestType) {
		case REQUEST_FOR_DISCOUNT:
		case REQUEST_FOR_CANCELLATION:
			return BCnPmsProtocolRequestType.REQUEST_FOR_DISCOUNT;
		case SOLICITATION:
			return BCnPmsProtocolRequestType.SOLICITATION;
		default:
			throw new IllegalStateException("Unexpected value: " + aProtocolRequestType);
		}
	}

	private BCnExternalC1stError resolveC1stError(BCxC1stCommunicationException aException) {

		BCiC1stFailure c1stFailure = aException.getError();

		if (c1stFailure != null) {
			BCiC1stErrorDetail failureDetail = c1stFailure.getFailureDetail();
			if (failureDetail != null) {
				int httpStatusCode = failureDetail.getHttpStatusCode();
				log.debug("C1st error detail - http status code: " + httpStatusCode);
				if (httpStatusCode == 500) {
					return BCnExternalC1stError.GENERAL_BUSINESS_EXCEPTION;
				}
				String errorCode = failureDetail.getErrorCode();
				log.debug("C1st error detail - code: " + errorCode);
				if ("500".equals(errorCode)) {
					return BCnExternalC1stError.GENERAL_BUSINESS_EXCEPTION;
				}
				String errorDescription = failureDetail.getErrorDescription();
				log.debug("C1st error detail - description: " + errorDescription);
				if (StringUtils.containsIgnoreCase(errorDescription, "BAD_REQUEST")) {
					return BCnExternalC1stError.GENERAL_BUSINESS_EXCEPTION;
				}
			}
			else {
				log.debug("C1st error detail - failure detail is missing!");
			}
		}
		else {
			log.debug("C1st error detail - failure is missing!", aException);
		}

		return BCnExternalC1stError.COMMUNICATION_EXCEPTION;
	}

}
