package com.bcpraha.prj.sdbp.pl.resource;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCcByteArrayOutputStream;
import com.bcpraha.lib.icapavgw.BCiIcapAvGwClientBusinessFacade;
import com.bcpraha.lib.icapavgw.BCnIcapAvGwScanningResult;
import com.bcpraha.lib.icapavgw.input.BCcgdIcapAvGwClientRequestTO;
import com.bcpraha.lib.icapavgw.output.BCiIcapAvGwClientResponseTO;
import com.bcpraha.lib.ws.BCcWsStreamingDataTemporaryByteStream;
import com.bcpraha.lib.ws.BCxWsClientCommunicationException;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.resource.BCiVirusScannerProvider;
import com.bcpraha.prj.sdbp.bl.common.resource.BCnVirusScanResultType;

/**
 * <p>
 * Title: {@link BCcVirusScannerProvider}
 * </p>
 * <p>
 * Description: Virs scanner provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2022 13:17
 */
public class BCcVirusScannerProvider implements BCiVirusScannerProvider, ApplicationContextAware {

	private BCiIcapAvGwClientBusinessFacade icapAvGwClientFacade;
	private ApplicationContext applicationContext;

	private final Logger log = LoggerFactory.getLogger(BCcVirusScannerProvider.class);

	/**
	 *
	 */
	public BCcVirusScannerProvider() {
	}

	@PostConstruct
	protected void initialize() {
		icapAvGwClientFacade = applicationContext.getBean(BCiIcapAvGwClientBusinessFacade.class);
	}

	@Override
	public void setApplicationContext(ApplicationContext aApplicationContext) throws BeansException {
		applicationContext = aApplicationContext;
	}

	@Override
	public BCiVirusScannerResult scanData(byte[] aBinaryData) {

		BCcByteArrayOutputStream outputStream = new BCcByteArrayOutputStream();
		try {
			outputStream.loadFromBytes(aBinaryData);
		}
		catch (Exception ex) {
			throw localizableException(
					BCsLocalizator.getText(BCrgSDBPBundle.VIRUSSCAN_WEBCLIENT_ICAPCOMMUNICATIONEXCEPTION),
					ex,
					BCnMessageType.ERROR);
		}

		BCcgdIcapAvGwClientRequestTO icapAvGwClientRequestTO = new BCcgdIcapAvGwClientRequestTO();
		icapAvGwClientRequestTO.setDataForScanningSupplier(() -> new BCcWsStreamingDataTemporaryByteStream(
				outputStream));

		BCiIcapAvGwClientResponseTO icapAvGwClientResponseTO;
		try {
			icapAvGwClientResponseTO = icapAvGwClientFacade.scanData(icapAvGwClientRequestTO);
		}
		catch (BCxWsClientCommunicationException aException) {
			throw localizableException(
					BCsLocalizator.getText(BCrgSDBPBundle.VIRUSSCAN_WEBCLIENT_ICAPCOMMUNICATIONEXCEPTION),
					aException,
					BCnMessageType.ERROR);

		}

		BCnIcapAvGwScanningResult scanningResult = icapAvGwClientResponseTO.getScanningResult();

		BCnVirusScanResultType resultType;
		if (BCnIcapAvGwScanningResult.DATA_OK.equals(scanningResult)) {
			resultType = BCnVirusScanResultType.OK;
		}
		else if (BCnIcapAvGwScanningResult.DATA_INFECTED.equals(scanningResult)) {
			resultType = BCnVirusScanResultType.INFECTED;
			log.error("Infected file detected! [" + icapAvGwClientResponseTO.getScanningResultTextInfo() + "]!");
		}
		else {
			resultType = BCnVirusScanResultType.UNKNOWN;
		}

		BCcVirusScannerResult virusScannerResult = new BCcVirusScannerResult(
				resultType,
				icapAvGwClientResponseTO.getCurrentScanDatabaseVersion());
		return virusScannerResult;
	}

	private static final class BCcVirusScannerResult implements BCiVirusScannerResult {

		private final BCnVirusScanResultType resultType;
		private final String virusScanVersion;

		private BCcVirusScannerResult(BCnVirusScanResultType aResultType, String aVirusScanVersion) {
			resultType = aResultType;
			virusScanVersion = aVirusScanVersion;
		}

		@Override
		public BCnVirusScanResultType getResultType() {
			return resultType;
		}

		@Override
		public String getVirusScanVersion() {
			return virusScanVersion;
		}
	}
}