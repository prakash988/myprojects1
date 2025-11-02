package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.lib.customer.psa.ws.common.BCcgdUserBrandMarketDealerContextTO;
import com.bcpraha.lib.customer.psa.ws.common.BCiUserBrandMarketDealerContextTO;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdCustomerNationalIdType;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdPmsCustomerIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCigdCustomerNationalIdType;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.BCiPmsProtocolManagementServerBusinessEndpoint;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.BCcgdPmsProtocolChangesOfCustomerForDealerRequestTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.BCiPmsProtocolChangesOfCustomerForDealerRequestTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.BCiPmsProtocolChangesOfCustomerForDealerResponseTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.BCigdPmsProtocolChangesOfCustomerForDealerRequestTO;
import com.bcpraha.lib.customer.psa.ws.protocol.mgmt.dealer.output.BCiPmsProtocolChangeDataTO;
import com.bcpraha.lib.ws.BCxWsServerBcBusinessException;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWsFacadeTest;

/**
 * <p>
 * Title: {@link BCtcProtocolManagementFacadeTest}
 * </p>
 * <p>
 * Description: PMS Protocol Management Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 21.02.2022 14:58
 */
public class BCtcProtocolManagementFacadeTest extends BCcAbstractCommonTransactionalWsFacadeTest {

	@Autowired
	private BCiPmsProtocolManagementServerBusinessEndpoint protocolManagementFacade;

	private final BCiProtocolManagementFacadeTestParameter testParameter;

	/**
	 * Constructs {@link BCtcProtocolManagementFacadeTest}
	 *
	 * @param aTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolManagementFacadeTestParameterProvider.class)
	public BCtcProtocolManagementFacadeTest(BCiProtocolManagementFacadeTestParameter aTestParameter) {
		super();
		testParameter = aTestParameter;
	}

	/**
	 * Tests {@link BCcPmsProtocolManagementServerBusinessEndpoint#queryProtocolChangesOfCustomerForDealer(BCiUserBrandMarketDealerContextTO, BCiPmsProtocolChangesOfCustomerForDealerRequestTO)}
	 */
	@Test
	public void testQueryProtocolChangesOfCustomerForDealer() {
		ZonedDateTime zonedDateTime = ZonedDateTime.now();

		BCiQueryProtocolChangesOfCustomerForDealerTestParameter queryProtocolChangesOfCustomerForDealerTestParameter =
				testParameter.getQueryProtocolChangesOfCustomerForDealerTestParameter();

		BCiUserBrandMarketDealerContextTO contextTO = createContext(queryProtocolChangesOfCustomerForDealerTestParameter);

		BCiPmsProtocolChangesOfCustomerForDealerRequestTO pmsProtocolChangesOfCustomerForDealerRequestTO =
				createProtocolChangesOfCustomerForDealerRequest(zonedDateTime);

		BCiMethodCallResult<BCiPmsProtocolChangesOfCustomerForDealerResponseTO> result = BCsAssert.assertMethodCall(
				() -> {
					BCiPmsProtocolChangesOfCustomerForDealerResponseTO protocolChangesOfCustomerForDealerResponseTO;
					try {
						protocolChangesOfCustomerForDealerResponseTO = protocolManagementFacade.queryProtocolChangesOfCustomerForDealer(
								contextTO,
								pmsProtocolChangesOfCustomerForDealerRequestTO);
					}
					catch (BCxWsServerBcBusinessException ex) {
						throw new IllegalStateException(ex);
					}
					return protocolChangesOfCustomerForDealerResponseTO;
				},
				queryProtocolChangesOfCustomerForDealerTestParameter.getExpectedException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiPmsProtocolChangesOfCustomerForDealerResponseTO pmsProtocolChangesOfCustomerForDealerResponseTO = result.getResult();
		Assert.assertNotNull(pmsProtocolChangesOfCustomerForDealerResponseTO);

		Assert.assertEquals(pmsProtocolChangesOfCustomerForDealerResponseTO.getProtocolChangesFromTimestamp(), zonedDateTime);

		List<BCiPmsProtocolChangeDataTO> protocolChangeDataList = pmsProtocolChangesOfCustomerForDealerResponseTO.getProtocolChangeDataList();
		Assert.assertEquals(
				protocolChangeDataList.size(),
				queryProtocolChangesOfCustomerForDealerTestParameter.getExpectedProtocolChangeDataCount());
	}

	private BCiUserBrandMarketDealerContextTO createContext(BCiQueryProtocolChangesOfCustomerForDealerTestParameter aTestParameter) {
		BCcgdUserBrandMarketDealerContextTO contextTO = new BCcgdUserBrandMarketDealerContextTO();
		contextTO.setPsaUserCode(aTestParameter.getUserIdent());
		contextTO.setRrdi7DealerCode(aTestParameter.getDealerRrdi7Code());
		contextTO.setMarketCode(aTestParameter.getMarketCode());
		contextTO.setBrand(aTestParameter.getBrand());
		return contextTO;
	}

	private BCiPmsProtocolChangesOfCustomerForDealerRequestTO createProtocolChangesOfCustomerForDealerRequest(ZonedDateTime aZonedDateTime) {

		BCiQueryProtocolChangesOfCustomerForDealerTestParameter queryProtocolChangesOfCustomerForDealerTestParameter = testParameter.getQueryProtocolChangesOfCustomerForDealerTestParameter();

		BCcgdPmsCustomerIdentification customerIdentification = new BCcgdPmsCustomerIdentification();
		BCigdCustomerNationalIdType customerNationalIdType = null;
		if (queryProtocolChangesOfCustomerForDealerTestParameter.getCustomerNationalIdent() != null) {
			customerNationalIdType = new BCcgdCustomerNationalIdType();
			customerNationalIdType.setCustomerNationalId(queryProtocolChangesOfCustomerForDealerTestParameter.getCustomerNationalIdent());
			customerNationalIdType.setCountryCode(queryProtocolChangesOfCustomerForDealerTestParameter.getMarketCode());
		}

		customerIdentification.setFleetSalesCustomerCode(queryProtocolChangesOfCustomerForDealerTestParameter.getCustomerCode());
		customerIdentification.setCustomerNationalIdType(customerNationalIdType);
		customerIdentification.setRrdiIdList(Collections.emptyList());

		BCigdPmsProtocolChangesOfCustomerForDealerRequestTO protocolChangesOfCustomerForDealerRequestTO = new BCcgdPmsProtocolChangesOfCustomerForDealerRequestTO();
		protocolChangesOfCustomerForDealerRequestTO.setProtocolChangesFromTimestamp(aZonedDateTime);
		protocolChangesOfCustomerForDealerRequestTO.setCustomerIdentification(customerIdentification);

		return protocolChangesOfCustomerForDealerRequestTO;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return testParameter;
	}
}